import { Routes } from '@angular/router';
import { SudComponent } from './components/main/sud-component/sud-component';
import { UcesnikComponent } from './components/main/ucesnik-component/ucesnik-component';
import { PredmetComponent } from './components/main/predmet-component/predmet-component';
import { RocisteComponent } from './components/main/rociste-component/rociste-component';
import { HomeComponent } from './components/utility/home-component/home-component';
import { AboutComponent } from './components/utility/about-component/about-component';
import { AuthorComponent } from './components/utility/author-component/author-component';

export const routes: Routes = [
    {path : 'sud', component :SudComponent},
    {path : 'ucesnik', component :UcesnikComponent},
    {path : 'predmet', component :PredmetComponent},
    {path : 'rociste', component :RocisteComponent},
    {path : 'home', component :HomeComponent},
    {path : 'about', component :AboutComponent},
    {path : 'author', component :AuthorComponent},
    {path : '', component :HomeComponent, pathMatch: 'full'},
];