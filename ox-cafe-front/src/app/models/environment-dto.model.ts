export interface EnvironmentDTO {
  id: number;
  trainerName: string;
  requesterEmail: string;
  trainerEmail: string;
  trainerPassword: string;
  startdate: string;
  starttime: string;
  duration: number;
  durationUnit: 'days' | 'hours';
  type: string;
  name: string;
  trainees: string[];
  status: string | undefined;
}
