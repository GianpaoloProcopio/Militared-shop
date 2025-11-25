import { Component } from "@angular/core";
import { CommonModule} from "@angular/common";
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule, FormArray} from "@angular/forms";
import { ProductModel } from "../../core/models/productModel";
import { ProductService } from "../../core/services/product.service";

@Component({
    selector: "vendi-component",
    standalone: true,
    imports: [CommonModule, ReactiveFormsModule],
    templateUrl: "./vendi.html",
    styleUrl: "./vendi.scss"
})
export class VendiComponent{
    formProduct: FormGroup;
    formError: string = '';

    constructor(private fb: FormBuilder, private productService: ProductService){
        this.formProduct = this.fb.group({
            nome: ['', Validators.required],
            descrizione: ['', Validators.required],
            prezzo: ['', Validators.required],
            categoria: ['', Validators.required],
            marca: ['', Validators.required],
            url: ['', Validators.required],
        })
    }

    get foto(){
        return this.formProduct.get('url')?.value;
    }

    async addProduct(): Promise<void>{
        this.formProduct.markAllAsTouched();
        this.formError = '';

        const url = this.formProduct.get('url')?.value;

        if(this.formProduct.invalid){
            this.formError = 'Compila tutti i campi';
            return;
        }

        const product = new ProductModel({
            utente_uid: localStorage.getItem('uid') || undefined,
            nome: this.formProduct.get('nome')?.value,
            descrizione: this.formProduct.get('descrizione')?.value,
            prezzo: this.formProduct.get('prezzo')?.value,
            categoria: this.formProduct.get('categoria')?.value,
            marca: this.formProduct.get('marca')?.value,
        })

        try {
            await this.productService.addProduct(product, url);
            window.alert("Prodotto aggiunto con successo")
        } catch (error) {
            window.alert('Errore nell\'aggiunta del prodotto');
            console.error(error);
        }
    }
}