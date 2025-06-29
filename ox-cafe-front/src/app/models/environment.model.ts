import { Action } from './action-environment.model';
import { Trainee } from './trainee.model';

export interface Environment {
  id: number;
  trainerName: string;
  requesterEmail: string;
  requesterPassword: string;
  requesterName: string;
  trainerEmail: string;
  trainerPassword: string;
  startDateTime: Date;
  duration: number;
  durationUnit: 'days' | 'hours';
  type: string;
  name: string;
  trainees: Trainee[];
  status: string;
  url: string;
  release: string;
  actions: Action[];
}
