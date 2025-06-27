export enum WorkspaceStatus {
  Pending = 'PENDING',
  Starting = 'STARTING',
  Running = 'RUNNING',
  Stopping = 'STOPPING',
  Stopped = 'STOPPED',
  Failed = 'FAILED',
  Canceling = 'CANCELING',
  Canceled = 'CANCELED',
  Deleting = 'DELETING',
  Deleted = 'DELETED',
  Unfound = 'UNFOUND',
  Error = 'ERROR',
  Completing = 'COMPLETING',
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
  [WorkspaceStatus.Unfound]: 'Supprimé',
  [WorkspaceStatus.Error]: 'Erreur',
  [WorkspaceStatus.Completing]: 'En cours de finalisation',
};

export function translateWorkspaceStatus(status: string): string {
  const normalized = status?.toUpperCase() as WorkspaceStatus;

  return (
    WORKSPACE_STATUS_TRANSLATIONS[normalized] ??
    WORKSPACE_STATUS_TRANSLATIONS[WorkspaceStatus.Unfound]
  );
}
