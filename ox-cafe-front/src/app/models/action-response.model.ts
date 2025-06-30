export interface ActionResponseDTO {
  environmentId: string;
  requestedAction: string;
  accepted: boolean;
  subWorkspacesAcknowledged: boolean;
  status: string;
  message: string;
}
