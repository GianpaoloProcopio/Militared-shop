import { Injectable, signal } from '@angular/core';
import { auth, googleProvider } from './firebase';
import { createUserWithEmailAndPassword, signInWithEmailAndPassword, signInWithPopup, User } from "firebase/auth";
import { fetchWithTimeout } from '../utils/network.utils';
import { UserModel } from '../models/userModel';
import { environment } from '../../../environments/environment';

@Injectable({
    providedIn: 'root'
})

export class AuthService {

    constructor(){}
    
    private readonly _isLogged = signal(false);
    readonly isLogged = this._isLogged.asReadonly()
    private _user: User | null = null;

    private readonly SESSION_DURATION_MS = 2 * 60 * 60 * 1000;

    get user(){
        return this._user;
    }


    private async saveUserDto(response: Response, email: string){
        const result: UserDto = await response.json();

        localStorage.setItem('uid', result.uid);
        localStorage.setItem('email', email);
        localStorage.setItem('nome', result.nome);
        localStorage.setItem('cognome', result.cognome);
        localStorage.setItem('tokenTimestamp', Date.now().toString());
        
        return result;
    }

    async register(user: UserModel){
        try {
            const userCredential = await createUserWithEmailAndPassword(auth, user.email, user.psw);
            this._user = userCredential.user;
            this._isLogged.set(true);
            const firebaseToken = await this._user.getIdToken();

            const response = await fetchWithTimeout(`${environment.backendUrl}/api/users/register`, {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                credentials: 'include',
                body: JSON.stringify({token: firebaseToken, nome: user.nome, cognome: user.cognome})
            });

            const resultBackend = await this.saveUserDto(response, user.email);
            return resultBackend;

        } catch (error) {
            console.error("Errore durante la registrazione:", error);
            throw error;
        }
    }

    async login(email: string, password: string) {

        try {
            const userCredential = await signInWithEmailAndPassword(auth, email, password);
            this._user = userCredential.user;
            this._isLogged.set(true);
            const firebaseToken = await this._user.getIdToken();

            const response = await fetchWithTimeout(`${environment.backendUrl}/api/users/login`, {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                credentials: 'include',
                body: JSON.stringify({token: firebaseToken})
            });

            const resultBackend = await this.saveUserDto(response, email);
            return resultBackend;

        } catch (error) {
            console.error("Errore durante il login:", error);
            throw error;
        }
    }

    async loginGoogle(){
        try {
            const result = await signInWithPopup(auth, googleProvider);
            this._user = result.user;
            this._isLogged.set(true);
            const firebaseToken = await this._user.getIdToken();

            const email = this._user.email || "";
            const displayName = this._user.displayName || "";
            const nameParts = displayName.trim().split(/\s+/);
            const nome = nameParts[0] || "";
            const cognome = nameParts.slice(1).join(' ') || "";

            const response = await fetchWithTimeout(`${environment.backendUrl}/api/users/login-google`, {
                method: 'POST',
                headers: {'Content-Type': 'application/json'},
                credentials: 'include',
                body: JSON.stringify({token: firebaseToken, nome: nome, cognome: cognome})
            })

            const resultBackend = await this.saveUserDto(response, email);
            return resultBackend;
            
        } catch (error) {
            console.error("Errore durante il login:", error);
            throw error;
        }
    }

    async getCurrentUser() {

        const response = await fetchWithTimeout(`${environment.backendUrl}/api/users/me`, {
            method: 'GET',
            headers: {'Content-Type': 'application/json'},
            credentials: 'include'
        });

        if (!response.ok){
            const errorBody = await response.json();
            console.error("Errore: " + errorBody);
            throw new Error(JSON.stringify(errorBody));
        }

        return response.json();
    }

    async getFirebaseEmail(): Promise<string | null> {
        if (!this._user) return null;
        return this._user.email || null;
    }

    async logout() {
        await auth.signOut();
        this._user = null;
        this._isLogged.set(false);
        localStorage.removeItem('token');
        localStorage.removeItem('uid');
        localStorage.removeItem('email');
        localStorage.removeItem('nome');
        localStorage.removeItem('cognome');
        localStorage.removeItem('tokenTimestamp');
    }
}

interface UserDto {
    uid: string;
    email: string;
    nome: string;
    cognome: string;
    [key: string]: any;
}