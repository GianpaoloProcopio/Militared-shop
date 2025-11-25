import { Component, OnInit } from "@angular/core";
import { CommonModule} from "@angular/common";
import { AuthService } from "../../core/services/auth";
import { Router } from "@angular/router";
import { FormBuilder, FormGroup, ReactiveFormsModule } from "@angular/forms";

@Component({
    selector: "account-component",
    standalone: true,
    imports: [CommonModule, ReactiveFormsModule],
    templateUrl: "./account.html",
    styleUrl: "./account.scss"
})

export class AccountComponent implements OnInit{

    formUserData: FormGroup;

    constructor(private authService: AuthService, private router: Router, private fb: FormBuilder){
        this.formUserData = this.fb.group({
            nome: [''],
            cognome: [''],
            email: ['']
        })
    }

    async ngOnInit() {
        await this.getUserData();
    }

    async getUserData() {
        try {
            const nome = localStorage.getItem('nome') || '';
            const cognome = localStorage.getItem('cognome') || '';
            const email = localStorage.getItem('email') || '';
            this.formUserData.patchValue({
                nome: nome || '',
                cognome: cognome || '',
                email: email || ''
            })
        } catch (error) {
            console.error("ERRORE NEL CARICAMENTO DEI DATI: " + error)
        }
    }
    
    onLogout(){
        this.authService.logout();
        this.router.navigate(['/home']);
    }
}