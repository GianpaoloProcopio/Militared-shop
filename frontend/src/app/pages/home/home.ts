import { Component } from "@angular/core";
import { CommonModule} from "@angular/common";
import { RouterLink } from '@angular/router';

@Component({
    selector: "home-component",
    standalone: true,
    imports: [CommonModule, RouterLink],
    templateUrl: "./home.html",
    styleUrl: "./home.scss"
})
export class HomeComponent{
    categories = [
        { name: 'Abbigliamento', img: 'logo.png' },
        { name: 'Calzature', img: 'logo.png' },
        { name: 'Zaini e Borse', img: 'logo.png' },
        { name: 'Equipaggiamento', img: 'logo.png' },
        { name: 'Accessori', img: 'logo.png' },
        { name: 'Armi e Repliche', img: 'logo.png' },
        { name: 'Offerte', img: 'logo.png' },
    ];

    featuredProducts = [
        { name: 'Zaino Tattico', img: 'logo.png', price: 89.99 },
        { name: 'Giacca Militare', img: 'logo.png', price: 129.99 },
    ];

    specialOffers = [
        { name: 'Berretto Militare', img: 'logo.png', discount: 20 },
        { name: 'Guanti Tattici', img: 'logo.png', discount: 15 },
    ];
}