// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
import { api } from "@/lib/api";

export type Compare = { today: string; yesterday: string };
export type Pair = { symbol: string; quote: string; volumeToday: string; volumeYesterday: string; tradesToday: number };
export type Dashboard = {
  asOf: string; signups: Compare; trades: Compare; volume: Compare; fees: Compare; pairs: Pair[];
};

export const fetchDashboard = () => api<Dashboard>("/admin/dashboard");
