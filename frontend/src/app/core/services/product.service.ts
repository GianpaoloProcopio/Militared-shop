import { Injectable } from "@angular/core";
import { fetchWithTimeout } from "../utils/network.utils";
import { ProductModel } from "../models/productModel";
import { FotoModel } from "../models/fotoModel";
import { environment } from "../../../environments/environment";

@Injectable({
    providedIn: 'root'
})

export class ProductService{

    constructor(){}

    async addProduct(prodotto: ProductModel, url: string) {

        try {

            const response = await fetchWithTimeout(`${environment.backendUrl}/api/product/add`, {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                body: JSON.stringify(prodotto),
                credentials: 'include'
            });

            if (!response.ok){
                const errorBody = await response.json();
                console.error("Errore: " + errorBody);
                throw new Error(JSON.stringify(errorBody));
            }

            const savedProduct = await response.json();

            const foto = new FotoModel({
                product: savedProduct.id,
                url: url
            })

            const fotoResponse = await fetchWithTimeout(`${environment.backendUrl}/api/foto/add`, {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                body: JSON.stringify(foto),
                credentials: 'include'
            });

            if (!fotoResponse.ok) {
                const errorBody = await fotoResponse.json();
                console.error("Errore aggiunta foto: ", errorBody);
                throw new Error(JSON.stringify(errorBody));
            }

            const savedFoto = await fotoResponse.json();
            console.log("Foto salvata:", savedFoto);
            
        } catch (error) {
            console.error("Prodotto non aggiunto: ", error);
            throw error;
        }
    }

    async getAllProduct(){

        try {
            
            const response = await fetchWithTimeout(`${environment.backendUrl}/api/product/get-all`, {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                credentials: 'include'
            })

            if(!response.ok){
                const errorBody = await response.json();
                console.error("Errore nel recupero dei prodotti: ", errorBody);
                throw new Error(JSON.stringify(errorBody)); 
            }

            return await response.json();
            
        } catch (error) {
            console.error("ERRORE NEL RECUPERO DEI PRODOTTI: ", error);
            throw error;
        }
    }

    async getProductById(id: Number): Promise<any>{

        try {

            const response = await fetchWithTimeout(`${environment.backendUrl}/api/product/get-by-id/${id}`, {
                method: 'GET',
                headers: {'Content-Type': 'application/json'},
                credentials: 'include'
            })
            

            if(!response.ok){
                const errorBody = await response.json();
                console.error("Errore nel recupero dei prodotti: ", errorBody);
                throw new Error(JSON.stringify(errorBody)); 
            }

            return await response.json();
            
        } catch (error) {
            console.error("ERRORE NEL RECUPERO DEl PRODOTTO: ", error);
            throw error;
        }
    }

}