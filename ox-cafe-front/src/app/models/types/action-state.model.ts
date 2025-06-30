import { ActionResponseDTO } from '../action-response.model';
import { ActionStatus } from '../enums/action-state.enum';

export type ActionState =
  | { status: ActionStatus.Empty }
  | { status: ActionStatus.Success; response: ActionResponseDTO }
  | { status: ActionStatus.Error; error: string };
