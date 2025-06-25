import { AfterContentInit, Component, Input, OnInit } from '@angular/core';
import { translateWorkspaceStatus } from '../../../models/workspace-status';

@Component({
  selector: 'oxi-state-display',
  standalone: true,
  imports: [],
  templateUrl: './state-display.component.html',
  styleUrl: './state-display.component.css',
})
export class StateDisplayComponent implements AfterContentInit {
  ngAfterContentInit(): void {
    this.statusLabel = translateWorkspaceStatus(this.state);
  }
  @Input() state?: string;
  statusLabel!: string;
}
