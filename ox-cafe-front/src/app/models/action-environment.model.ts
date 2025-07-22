export interface Action {
  rel: string;
  href: string;
  method: string;
  enabled: boolean;
  category: string;
  shouldBeConfirmed: boolean;
  content?: any;
}
