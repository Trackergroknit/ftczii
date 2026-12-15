// free signals: https://194-242-56-10.sslip.io/m/gh
export type Vars = Record<string, string | number>;

export function format(s: string, vars?: Vars): string {
  return vars ? s.replace(/\{(\w+)\}/g, (_, k) => (k in vars ? String(vars[k]) : `{${k}}`)) : s;
}
