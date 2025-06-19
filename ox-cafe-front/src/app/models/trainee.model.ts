import { Action } from './action-environment.model';
import { TraineeEnvironment } from './trainee-environment.model';

export interface Trainee {
  email: string;
  password: string;
  traineeEnvironment: TraineeEnvironment;
  name: string;
  username: string;
}
