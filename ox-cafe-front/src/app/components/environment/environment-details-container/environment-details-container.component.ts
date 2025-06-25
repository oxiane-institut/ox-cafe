import { AsyncPipe } from '@angular/common';
import { Component, input, OnInit } from '@angular/core';
import { Observable } from 'rxjs';
import { Environment } from '../../../models/environment.model';
import { LoadState } from '../../../models/types/load-state.model';
import { LoadStatus } from '../../../models/enums/load-status.enum';
import { EnvironmentService } from '../../../services/environment.service';
import { LoadingDisplayComponent } from '../../loading-display/loading-display.component';
import { EnvironmentDetailsComponent } from '../environment-details/environment-details.component';

@Component({
  selector: 'oxi-environment-details-container',
  standalone: true,
  imports: [EnvironmentDetailsComponent, AsyncPipe, LoadingDisplayComponent],
  templateUrl: './environment-details-container.component.html',
  styleUrl: './environment-details-container.component.css',
})
export class EnvironmentDetailsContainerComponent implements OnInit {
  state$: Observable<LoadState<Environment>>;
  LoadStatus = LoadStatus;

  id = input<number>(0);

  constructor(private environmentService: EnvironmentService) {
    this.state$ = environmentService.state$;
  }

  ngOnInit(): void {
    this.loadData();
  }

  loadData(): void {
    this.environmentService.loadEnvironment(this.id());
  }
}
