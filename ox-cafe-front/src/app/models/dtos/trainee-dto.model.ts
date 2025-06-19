import { ActionDTO } from './action-environment-dto.model';
import { TraineeEnvironmentDTO } from './trainee-environment-dto.model';

export interface TraineeDTO {
  email: string;
  password: string;
  traineeEnvironment: TraineeEnvironmentDTO;
  name: string;
  username: string;
}
