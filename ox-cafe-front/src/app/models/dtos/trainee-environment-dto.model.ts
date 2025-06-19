import { ActionDTO } from './action-environment-dto.model';

export interface TraineeEnvironmentDTO {
  status: string;
  url: string;
  actions: ActionDTO[];
}
