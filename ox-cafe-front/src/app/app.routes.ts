import { Routes } from '@angular/router';
import { LoginComponent } from './content/login/login.component';
import { DashboardComponent } from './layout/dashboard/dashboard.component';
import { SessionEnvironmentFormComponent } from './session-environment-form/session-environment-form.component';

export const routes: Routes = [
    { path: '', redirectTo: 'newSession', pathMatch: 'full' },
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
