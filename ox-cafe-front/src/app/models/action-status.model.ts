import { ActionStatus } from './action-state.enum';

export type ActionState =
  | { status: ActionStatus.Empty }
  | { status: ActionStatus.Success }
  | { status: ActionStatus.Error; error: string };
