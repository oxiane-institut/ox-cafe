export function extractErrorMessage(err: any): string {
    console.log("err: ", err);

    if (typeof err === 'string') return err;
    if (err?.message) return err.message;
    if (err?.error?.message) return err.error.message;

    try {
        return JSON.stringify(err);
    } catch {
        return 'Erreur lors du traitement de l\'erreur';
    }
}