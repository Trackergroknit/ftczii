// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
import { AppFooter } from "@/features/shell/AppFooter";
import { AppHeader } from "@/features/shell/AppHeader";

export default function CopyLayout({ children }: { children: React.ReactNode }) {
  return (
    <div className="flex min-h-dvh flex-col">
      <AppHeader />
      <main className="mx-auto w-full min-w-0 max-w-7xl flex-1 px-5 py-8">{children}</main>
      <AppFooter />
    </div>
  );
}
