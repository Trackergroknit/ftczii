// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
import type { Metadata } from "next";
import { Shell } from "@/components/Shell";
import { MarketDetail } from "@/features/markets/MarketDetail";

export const metadata: Metadata = { title: "Market" };

export default async function MarketPage({ params }: { params: Promise<{ id: string }> }) {
  const { id } = await params;
  return (
    <Shell>
      <MarketDetail id={id} />
    </Shell>
  );
}
