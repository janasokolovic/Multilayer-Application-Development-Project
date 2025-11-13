import { Component, signal } from '@angular/core';
import { MatExpansionModule } from '@angular/material/expansion';
import { MatIcon } from '@angular/material/icon';
import { MatNavList } from '@angular/material/list';
import { RouterLink, RouterOutlet } from '@angular/router';
import { MatSidenav, MatSidenavContainer } from '@angular/material/sidenav';
import { MatButton } from '@angular/material/button';



@Component({
  selector: 'app-root',
  imports: [RouterOutlet,MatSidenav, MatSidenavContainer, MatExpansionModule, MatIcon, MatNavList,MatButton,RouterLink],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('IT-78-2022-RVA-FrontEnd');
}