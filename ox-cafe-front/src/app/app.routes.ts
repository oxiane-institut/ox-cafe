import { Routes } from '@angular/router';
import { LoginComponent } from './components/login/login.component';
import { DashboardComponent } from './components/dashboard/dashboard.component';
import { SessionEnvironmentFormComponent } from './components/session-environment-form/session-environment-form.component';

export const routes: Routes = [
    { path: '', redirectTo: 'login', pathMatch: 'full' },
    { path: 'login', component: LoginComponent },
    {
        path: 'newSession', component: DashboardComponent,
        children: [
            {
                path: '',
                component: SessionEnvironmentFormComponent,
            }
        ]
    },
    { path: '**', component: LoginComponent }
];
