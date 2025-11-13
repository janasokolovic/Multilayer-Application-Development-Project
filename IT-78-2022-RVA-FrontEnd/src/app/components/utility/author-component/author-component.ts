import { Component } from '@angular/core';
import { MatIconModule } from '@angular/material/icon';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-author-component',
  imports: [MatIconModule, RouterLink],
  templateUrl: './author-component.html',
  styleUrl: './author-component.css'
})
export class AuthorComponent {

}
