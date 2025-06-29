// environment.mapper.ts
import { EnvironmentDTO } from '../models/dtos/environment-dto.model';
import { Environment } from '../models/environment.model';

export function mapDtoToEnvironment(dto: EnvironmentDTO): Environment {
  const startDate = new Date(dto.startdate);
  const [hours, minutes] = dto.starttime.split(':').map(Number);
  startDate.setHours(hours, minutes);

  return {
    id: dto.id,
    requesterEmail: dto.requesterEmail,
    requesterPassword: dto.requesterPassword,
    requesterName: dto.requesterName,
    trainerEmail: dto.trainerEmail,
    trainerPassword: dto.trainerPassword,
    startDateTime: startDate,
    duration: dto.duration,
    durationUnit: dto.durationUnit,
    type: dto.type,
    name: dto.name,
    trainees: structuredClone(dto.trainees),
    trainerName: dto.trainerName,
    status: dto.status,
    url: dto.url,
    release: dto.release,
    actions: dto.actions,
  };
}

export function mapDtoToEnvironments(dtos: EnvironmentDTO[]): Environment[] {
  return dtos.map(mapDtoToEnvironment);
}

export function mapEnvironmentToDto(env: Environment): EnvironmentDTO {
  const date = env.startDateTime.toISOString().split('T')[0];
  const time = env.startDateTime.toTimeString().substring(0, 5);

  return {
    id: env.id,
    requesterEmail: env.requesterEmail,
    requesterPassword: env.requesterPassword,
    requesterName: env.requesterName,
    trainerEmail: env.trainerEmail,
    trainerPassword: env.trainerPassword,
    startdate: date,
    starttime: time,
    duration: env.duration,
    durationUnit: env.durationUnit,
    type: env.type,
    name: env.name,
    trainees: structuredClone(env.trainees),
    trainerName: env.trainerName,
    status: env.status,
    url: env.url,
    release: env.release,
    actions: env.actions,
  };
}
