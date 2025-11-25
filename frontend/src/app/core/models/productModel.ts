import { FotoModel } from "./fotoModel";

export class ProductModel{
    utente_uid?: string;
    nome?: string;
    prezzo?: number;
    descrizione?: string;
    categoria?: string;
    marca?: string;

    constructor(init?: Partial<ProductModel>) {
        Object.assign(this, init);
    }
}