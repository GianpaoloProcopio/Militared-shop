export class UserModel{
    email: string = '';
    psw: string = '';
    nome: string = '';
    cognome: string = '';

    constructor(init?: Partial<UserModel>) {
        Object.assign(this, init);
    }
}