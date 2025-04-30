export interface EnvironmentPayload {
    requesterEmail: string;
    trainerEmail: string;
    password: string;
    startdate: string;
    starttime: string;
    duration: number;
    durationUnit: 'days' | 'hours';
    environmentType: string;
    environmentName: string;
    trainees: string[];
}