import { Component, OnInit } from "@angular/core";
import { CommonModule } from "@angular/common";
import { ProductService } from "../../core/services/product.service";
import { DomSanitizer, SafeUrl } from '@angular/platform-browser';
import { Router } from "@angular/router";

interface Product {
    id: string;
    name: string;
    category: string;
    price: string;
    description: string;
    image: string;
}

@Component({
    selector: "explore-component",
    standalone: true,
    imports: [CommonModule],
    templateUrl: "./explore.html",
    styleUrls: ["./explore.scss"],
})

export class ExploreComponent implements OnInit{
    products: any[] = [];
    classCardProduct = ['xs', 'xl', 'md', 'sm', 'lg'];
    loading: boolean = true;

    constructor(private productService: ProductService, private sanitizer: DomSanitizer, private router: Router){}

    ngOnInit(): void {
        this.getProducts();
    }

    async getProducts(){
        this.loading = true;

        try {
            this.products = await this.productService.getAllProduct();
            this.loading = false;
        } catch (error) {
            console.error("Errore durante il caricamento", error);
            this.loading = true;
        } 
    }

    getClassCardProduct(index: number) : string {
        return this.classCardProduct[index % this.classCardProduct.length];
    }

    getSafeUrl(url: string): SafeUrl {
        return this.sanitizer.bypassSecurityTrustUrl(url);
    }

    goToProduct(id: number){
        this.router.navigate(['/product', id]);
    }
}