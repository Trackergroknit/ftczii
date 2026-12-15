// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
import { useState } from "react";

export function useNow(): number {
  const [now] = useState(() => Date.now());
  return now;
}
