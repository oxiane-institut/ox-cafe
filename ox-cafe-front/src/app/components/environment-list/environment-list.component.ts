import { AsyncPipe, JsonPipe } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { Observable } from 'rxjs';
import { Environment } from '../../models/environment.model';
import { LoadState } from '../../models/types/load-state.model';
import { LoadStatus } from '../../models/enums/load-status.enum';
import { EnvironmentService } from '../../services/environment.service';
import { EnvironmentSummaryComponent } from '../environment/environment-summary/environment-summary.component';
import { LoadingDisplayComponent } from '../loading-display/loading-display.component';
import { FormsModule } from '@angular/forms';
import {
  UserPreferences,
  UserLocalPreferencesService,
} from '../../services/user-local-preferences.service';

@Component({
  selector: 'oxi-environment-list',
  standalone: true,
  imports: [
    JsonPipe,
    AsyncPipe,
    EnvironmentSummaryComponent,
    LoadingDisplayComponent,
    FormsModule,
  ],
  templateUrl: './environment-list.component.html',
  styleUrl: './environment-list.component.css',
})
export class EnvironmentListComponent implements OnInit {
  state$: Observable<LoadState<Environment[]>>;
  userPreferences!: UserPreferences;
  LoadStatus = LoadStatus;
  private showDTO: boolean = false;

  constructor(
    private environmentService: EnvironmentService,
    private userPreferencesService: UserLocalPreferencesService,
  ) {
    this.state$ = this.environmentService.state$;
  }

  ngOnInit(): void {
    this.userPreferences = this.userPreferencesService.getPreferences();
    this.reloadData();
  }

  reloadData(): void {
    this.userPreferencesService.updatePreferences(this.userPreferences);
    this.environmentService.initState();
    this.environmentService.loadEnvironments(this.userPreferences.showAbsent);
  }

  showHideDto(): void {
    this.showDTO = !this.showDTO;
  }

  showDto(): boolean {
    return this.showDTO;
  }
}
