export function generateTrigram(name: string): string {
  if (!name) return '';

  const normalized = name
    .normalize('NFD')
    .replace(/[\u0300-\u036f]/g, '')
    .toUpperCase()
    .replace(/[^A-Z\s]/g, '');

  const words = normalized
    .trim()
    .split(/\s+/)
    .filter(Boolean)
    .map((w) => w.toUpperCase());

  if (words.length === 1) {
    return words[0].substring(0, 3);
  } else if (words.length === 2) {
    return words[0][0] + words[1].substring(0, 2);
  } else {
    return words[0][0] + words[1][0] + words[2][0];
  }
}

export function equalsIgnoreCase(
  str1: string | undefined,
  str2: string,
): boolean {
  if (str1 === undefined) return false;
  return str1.toLowerCase() === str2.toLowerCase();
}
