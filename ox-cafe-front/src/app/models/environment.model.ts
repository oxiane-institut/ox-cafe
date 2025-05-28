import { Trainee } from './trainee.model';

export interface Environment {
  id: number;
  trainerName: string;
  requesterEmail: string;
  trainerEmail: string;
  trainerPassword: string;
  startDateTime: Date;
  duration: number;
  durationUnit: 'days' | 'hours';
  type: string;
  name: string;
  trainees: Trainee[];
  platformParams: Record<string, string>;
  status: string | undefined;
}
