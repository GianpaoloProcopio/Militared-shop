import { Component, OnInit} from "@angular/core";
import { CommonModule } from "@angular/common";
import { ActivatedRoute } from "@angular/router";
import { ProductService } from "../../core/services/product.service";


interface ProductDTO{
    id?: number;
    utente_uid?: string;
    nome?: string;
    prezzo?: number;
    descrizione?: string;
    categoria?: string;
    marca?: string;
    url?: string;
}

@Component({
    selector: "product-component",
    standalone: true,
    imports: [CommonModule],
    templateUrl: "./product.html",
    styleUrls: ["./product.scss"],
})

export class ProductComponent implements OnInit{

    product: ProductDTO = {};
    loading: boolean = true;

    constructor(private route: ActivatedRoute, private productService: ProductService){}

    async ngOnInit() {

        this.loading = true;

        try {
        
            const id = this.route.snapshot.paramMap.get('id');

            if(id){
                this.product = await this.productService.getProductById(+id);
            }else{
                console.error("ID del prodotto non trovato");
            }

        } catch (error) {
            console.error("ID del prodotto non trovato", error);
        } finally {
            this.loading = false;
        }
       
    }
}