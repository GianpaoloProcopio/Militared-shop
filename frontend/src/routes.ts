import { Routes } from '@angular/router';
import { HomeComponent } from './app/pages/home/home';
import { NotFoundPage } from './app/pages/notFound/notFound';
import { LoginComponent } from './app/pages/login/login';
import { AccountComponent } from './app/pages/account/account';
import { AuthGuard } from './app/core/guards/authGuard';
import { VendiComponent } from './app/pages/vendi/vendi';
import { ExploreComponent } from './app/pages/explore/explore';
import { SalvatiComponent } from './app/pages/salvati/salvati';
import { ProductComponent } from './app/pages/product/product';

export const routes: Routes = [
    { path: '', component: HomeComponent },
    { path: 'home', component: HomeComponent },
    { path: 'login', component: LoginComponent},
    { path: 'explore', component: ExploreComponent},
    { path: 'product/:id', component: ProductComponent},
    { path: 'account', component: AccountComponent, canActivate: [AuthGuard] },
    { path: 'vendi', component: VendiComponent, canActivate: [AuthGuard] },
    { path: 'ordini', component: VendiComponent, canActivate: [AuthGuard] },
    { path: 'carrello', component: VendiComponent, canActivate: [AuthGuard] },
    { path: 'salvati', component: SalvatiComponent, canActivate: [AuthGuard] },
    
    { path: '**', component:  NotFoundPage } 
];