import { Component, Input } from '@angular/core';

@Component({
  selector: 'oxi-trigram-display',
  imports: [],
  templateUrl: './trigram-display.component.html',
  styleUrl: './trigram-display.component.css',
})
export class TrigramDisplayComponent {
  @Input() trigram: string = 'OX-Cafe';
}
