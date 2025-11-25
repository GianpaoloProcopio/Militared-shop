import { Component, computed } from '@angular/core';
import { RouterLink } from '@angular/router';
import { CommonModule} from '@angular/common';
import { AuthService } from '../../core/services/auth';

@Component({
    selector: 'app-navbar',
    standalone: true,
    imports: [RouterLink, CommonModule],
    templateUrl: './navbar.html',
    styleUrl: './navbar.scss'
})
export class NavbarComponent {
    constructor(private readonly authService: AuthService){}
    readonly isLogged = computed( () => this.authService.isLogged());
}
