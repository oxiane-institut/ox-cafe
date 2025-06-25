import { Component, Input } from '@angular/core';

@Component({
  selector: 'oxi-details-section',
  imports: [],
  templateUrl: './details-section.component.html',
  styleUrl: './details-section.component.css',
})
export class DetailsSectionComponent {
  @Input() title!: string;
}
