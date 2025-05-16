import { Component, Input } from '@angular/core';
import { translateWorkspaceStatus } from '../../models/workspace-status';

@Component({
  selector: 'oxi-state-display',
  standalone: true,
  imports: [],
  templateUrl: './state-display.component.html',
  styleUrl: './state-display.component.css',
})
export class StateDisplayComponent {
  @Input() state!: string | undefined;
  translateWorkspaceStatus = translateWorkspaceStatus;
}
