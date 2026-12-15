// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
import type { Metadata } from "next";
import { Suspense } from "react";
import { Admins } from "@/features/admins/Admins";

export const metadata: Metadata = { title: "Admins" };

export default function AdminsPage() {
  return (
    <Suspense>
      <Admins />
    </Suspense>
  );
}
