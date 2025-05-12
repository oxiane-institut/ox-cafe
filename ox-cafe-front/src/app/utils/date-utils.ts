export function convertDateToString(date: Date) {
  return date.toISOString().split('T')[0];
}
