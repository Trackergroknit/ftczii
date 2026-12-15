// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
import type { CopyResult, FollowStatus } from "./api";

export const statusTone = (status: FollowStatus) =>
  status === "ACTIVE" ? "text-up" : status === "CLOSING" ? "text-text" : "text-muted";

export const resultTone = (result: CopyResult) =>
  result === "FILLED" ? "text-up" : result === "FAILED" ? "text-danger" : "text-muted";
