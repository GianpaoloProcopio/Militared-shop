
export class FotoModel {
    product?: number;
    url?: string;
    
    constructor(init?: Partial<FotoModel>) {
        Object.assign(this, init);
    }
}