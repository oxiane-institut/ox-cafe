export interface EnvironmentPayload {
  trainerName: string;
  trainerEmail: string;
  trainerPassword: string;
  startdate: string;
  starttime: string;
  duration: number;
  durationUnit: 'days' | 'hours';
  type: string;
  name: string;
  trainees: string[];
}
