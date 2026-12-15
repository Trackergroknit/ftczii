// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
export function when(instant: string): string {
  const d = new Date(instant);
  return `${d.toLocaleDateString("sv-SE")} ${d.toLocaleTimeString([], { hour12: false })}`;
}

export function dayStart(day: string | null, plus = 0): string {
  if (!day) return "";
  const [y, m, d] = day.split("-").map(Number);
  return new Date(y, m - 1, d + plus).toISOString();
}
