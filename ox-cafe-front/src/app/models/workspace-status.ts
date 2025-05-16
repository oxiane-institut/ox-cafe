export enum WorkspaceStatus {
  Pending = 'pending',
  Starting = 'starting',
  Running = 'running',
  Stopping = 'stopping',
  Stopped = 'stopped',
  Failed = 'failed',
  Canceling = 'canceling',
  Canceled = 'canceled',
  Deleting = 'deleting',
  Deleted = 'deleted',
  NotFound = 'not_found',
  Error = 'error',
}

const WORKSPACE_STATUS_TRANSLATIONS: Record<WorkspaceStatus, string> = {
  [WorkspaceStatus.Pending]: 'En attente',
  [WorkspaceStatus.Starting]: 'Démarrage en cours',
  [WorkspaceStatus.Running]: 'En cours d’exécution',
  [WorkspaceStatus.Stopping]: 'Arrêt en cours',
  [WorkspaceStatus.Stopped]: 'Arrêté',
  [WorkspaceStatus.Failed]: 'Échec',
  [WorkspaceStatus.Canceling]: 'Annulation en cours',
  [WorkspaceStatus.Canceled]: 'Annulé',
  [WorkspaceStatus.Deleting]: 'Suppression en cours',
  [WorkspaceStatus.Deleted]: 'Supprimé',
  [WorkspaceStatus.NotFound]: 'Absent',
  [WorkspaceStatus.Error]: 'Erreur',
};

export function translateWorkspaceStatus(status?: string): string {
  const normalized = status?.toLowerCase() as WorkspaceStatus;

  return WORKSPACE_STATUS_TRANSLATIONS[normalized] ?? WorkspaceStatus.Error;
}
