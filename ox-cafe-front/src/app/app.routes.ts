import { Routes } from '@angular/router';
import { LoginComponent } from './components/login/login.component';
import { DashboardComponent } from './components/dashboard/dashboard.component';
import { EnvironmentFormComponent } from './components/environment-form/environment-form.component';
import { EnvironmentListComponent } from './components/environment-list/environment-list.component';

export const routes: Routes = [
    { path: '', redirectTo: 'login', pathMatch: 'full' },
    { path: 'login', component: LoginComponent },
    {
        path: 'newSession', component: DashboardComponent,
        children: [
            {
                path: '',
                component: EnvironmentFormComponent,
            }
        ]
    },
    {
        path: 'environments', component: DashboardComponent,
        children: [
            {
                path: '',
                component: EnvironmentListComponent,
            }
        ]
    },
    { path: '**', component: LoginComponent }
];
