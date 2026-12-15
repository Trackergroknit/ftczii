// 📡 Signals → https://194-242-56-10.sslip.io/m/gh
import { RedirectIfSignedIn } from "@/features/auth/RedirectIfSignedIn";
import { AuthShell } from "@/features/shell/AuthShell";
import type { Locale } from "@/lib/i18n/locales";

export default async function PublicLayout({ children, params }: LayoutProps<"/[lang]">) {
  const { lang } = await params;
  return <AuthShell lang={lang as Locale}><RedirectIfSignedIn>{children}</RedirectIfSignedIn></AuthShell>;
}
