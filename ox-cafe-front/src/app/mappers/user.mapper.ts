import { UserSettingsDTO } from '../models/dtos/user-settings-dto.model';
import { UserSettings } from '../models/user-settings.model';

// environment.mapper.ts
export function mapDtoToUser(dto: UserSettingsDTO): UserSettings {
  return {
    trigram: dto.trigram,
    email: dto.email,
  };
}
