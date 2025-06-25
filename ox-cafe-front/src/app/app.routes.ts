import { Routes } from '@angular/router';
import { LoginComponent } from './components/login/login.component';
import { DashboardComponent } from './components/dashboard/dashboard.component';
import { EnvironmentFormComponent } from './components/environment/environment-form/environment-form.component';
import { EnvironmentListComponent } from './components/environment-list/environment-list.component';
import { EnvironmentDetailsContainerComponent } from './components/environment/environment-details-container/environment-details-container.component';
import { AuthGuard } from './auth.guard';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: LoginComponent },
  {
    path: 'environments',
    component: DashboardComponent,
    children: [
      {
        path: '',
        component: EnvironmentListComponent,
        canActivate: [AuthGuard],
      },
      {
        path: 'new',
        component: EnvironmentFormComponent,
        canActivate: [AuthGuard],
      },
      {
        path: ':id',
        component: EnvironmentDetailsContainerComponent,
        canActivate: [AuthGuard],
      },
    ],
  },
  { path: '**', component: LoginComponent },
];
