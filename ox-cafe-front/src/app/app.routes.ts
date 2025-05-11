import { Routes } from '@angular/router';
import { LoginComponent } from './components/login/login.component';
import { DashboardComponent } from './components/dashboard/dashboard.component';
import { EnvironmentFormComponent } from './components/environment-form/environment-form.component';
import { EnvironmentListComponent } from './components/environment-list/environment-list.component';
import { EnvironmentDetailsComponent } from './components/environment-details/environment-details.component';

export const routes: Routes = [
    { path: '', redirectTo: 'login', pathMatch: 'full' },
    { path: 'login', component: LoginComponent },
    {
        path: 'environments', component: DashboardComponent,
        children: [
            {
                path: '',
                component: EnvironmentListComponent,
            },
            {
                path: 'new',
                component: EnvironmentFormComponent,
            },
            {
                path: ':id',
                component: EnvironmentDetailsComponent,
            }
        ]
    },
    { path: '**', component: LoginComponent }
];
