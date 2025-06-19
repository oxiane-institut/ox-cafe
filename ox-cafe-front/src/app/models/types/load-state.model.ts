import { LoadStatus } from '../enums/load-status.enum';

export type LoadState<T> =
  | { status: LoadStatus.Loading }
  | { status: LoadStatus.Empty }
  | { status: LoadStatus.Success; data: T }
  | { status: LoadStatus.Error; error: string };
