import { ActionDTO } from './action-environment-dto.model';
import { TraineeDTO } from './trainee-dto.model';

export interface EnvironmentDTO {
  id: number;
  trainerName: string;
  requesterName: string;
  requesterEmail: string;
  requesterPassword: string;
  trainerEmail: string;
  trainerPassword: string;
  startdate: string;
  starttime: string;
  duration: number;
  durationUnit: 'days' | 'hours';
  type: string;
  name: string;
  trainees: TraineeDTO[];
  status: string;
  url: string;
  release: string;
  actions: ActionDTO[];
}
