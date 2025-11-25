import { Component, signal } from "@angular/core";
import { RouterModule, Router, RouterLink} from "@angular/router";
import { CommonModule } from "@angular/common";
import { AuthService } from "../../core/services/auth";
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from "@angular/forms";
import { UserModel } from "../../core/models/userModel";

@Component({
    selector: "login-component",
    standalone: true,
    imports: [RouterModule, CommonModule, RouterLink, ReactiveFormsModule],
    templateUrl: "./login.html",
    styleUrl: "./login.scss"
})

export class LoginComponent{
    active = false;
    formRegister: FormGroup;
    formLogin: FormGroup;
    formError: string = '';
    
    constructor(private router: Router, private authService: AuthService, private fb: FormBuilder){
        this.formRegister = this.fb.group({
            nome: ['', Validators.required],
            cognome: ['', Validators.required],
            email: ['', [Validators.required, Validators.email]],
            psw: ['', Validators.required],
            psw2: ['', Validators.required],
        });

        this.formLogin = this.fb.group({
            emailLog: ['', [Validators.required, Validators.email]],
            pswLog: ['', Validators.required],
        });
    }

    toggleRegister(): void {
        this.active = true;
    }

    toggleLogin(): void {
        this.active = false;
    }

    async register(): Promise<void> {
        this.formRegister.markAllAsTouched();
        this.formError = '';

        if (this.formRegister.invalid) {
            this.formError = 'Compila tutti i campi';
            return;
        }

        const psw = this.formRegister.get('psw')?.value;
        const psw2 = this.formRegister.get('psw2')?.value;

        const newUser = new UserModel({
            'email': this.formRegister.get('email')?.value,
            'psw': psw,
            'nome': this.formRegister.get('nome')?.value,
            'cognome': this.formRegister.get('cognome')?.value
        })

        if (psw !== psw2) {
            this.formError = 'Le password non coincidono';
            return;
        }

        try {
            await this.authService.register(newUser);
            this.router.navigate(['/home']);
        } catch (error) {
            alert("Errore nella registrazione: " + error);
        }
    }

    async login(): Promise<void> {

        this.formLogin.markAllAsTouched();
        this.formError = '';

        if (this.formLogin.invalid) {
            this.formError = 'Compila tutti i campi';
            return;
        }

        const email = this.formLogin.get('emailLog')?.value;
        const psw = this.formLogin.get('pswLog')?.value;

        try {
            await this.authService.login(email, psw);
            this.router.navigate(['/home']);
        } catch (error) {
            this.formError = 'Credenziali non valide';
        }
    }

    async loginGoogle(): Promise<void> {
        try {
            await this.authService.loginGoogle();
            this.router.navigate(['/home']);
        } catch (error) {
            alert("Errore login Google: " + error);
        }
    }

    async logout() {
        await this.authService.logout();
    }

    protected readonly title = signal("login");
}