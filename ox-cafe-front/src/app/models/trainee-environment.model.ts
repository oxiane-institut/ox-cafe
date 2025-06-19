import { Action } from './action-environment.model';

export interface TraineeEnvironment {
  status: string;
  url: string;
  actions: Action[];
}
