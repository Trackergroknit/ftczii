// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
import type { Metadata } from "next";
import "./globals.css";
import { EXCHANGE_NAME } from "@/lib/env";

export const metadata: Metadata = {
  title: { default: `${EXCHANGE_NAME} Admin`, template: `%s · ${EXCHANGE_NAME} Admin` },
  robots: { index: false, follow: false },
};

export default function RootLayout({ children }: { children: React.ReactNode }) {
  return (
    <html lang="en" className="h-full">
      <body className="min-h-full flex flex-col bg-bg text-text">{children}</body>
    </html>
  );
}
