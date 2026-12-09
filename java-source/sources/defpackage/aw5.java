package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class aw5 extends ur5 {
    public Boolean p;
    public String q;
    public hv5 r;
    public Boolean s;

    public static final long U() {
        return Math.max(0L, ((Long) xc6.V.a(null)).longValue());
    }

    public final boolean S(String str) {
        return "1".equals(this.r.c(str, "measurement.event_sampling_enabled"));
    }

    public final boolean T() {
        Boolean bool = this.p;
        if (bool == null) {
            bool = d0("app_measurement_lite");
            this.p = bool;
            if (bool == null) {
                bool = Boolean.FALSE;
                this.p = bool;
            }
        }
        return bool.booleanValue() || !((ui6) this.o).p;
    }

    public final String V(String str) {
        ui6 ui6Var = (ui6) this.o;
        try {
            String str2 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, "");
            o35.t(str2);
            return str2;
        } catch (ClassNotFoundException e) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.b(e, "Could not find SystemProperties class");
            return "";
        } catch (IllegalAccessException e2) {
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.t.b(e2, "Could not access SystemProperties.get()");
            return "";
        } catch (NoSuchMethodException e3) {
            gf6 gf6Var3 = ui6Var.t;
            ui6.m(gf6Var3);
            gf6Var3.t.b(e3, "Could not find SystemProperties.get() method");
            return "";
        } catch (InvocationTargetException e4) {
            gf6 gf6Var4 = ui6Var.t;
            ui6.m(gf6Var4);
            gf6Var4.t.b(e4, "SystemProperties.get() threw an exception");
            return "";
        }
    }

    public final int W(String str, boolean z) {
        return Math.max(z ? Math.max(Math.min(Z(str, xc6.q0), 500), 100) : 500, 256);
    }

    public final void X() {
        ((ui6) this.o).getClass();
    }

    public final long Y(String str, tc6 tc6Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Long) tc6Var.a(null)).longValue();
        }
        String c = this.r.c(str, tc6Var.a);
        if (TextUtils.isEmpty(c)) {
            return ((Long) tc6Var.a(null)).longValue();
        }
        try {
            return ((Long) tc6Var.a(Long.valueOf(Long.parseLong(c)))).longValue();
        } catch (NumberFormatException unused) {
            return ((Long) tc6Var.a(null)).longValue();
        }
    }

    public final int Z(String str, tc6 tc6Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Integer) tc6Var.a(null)).intValue();
        }
        String c = this.r.c(str, tc6Var.a);
        if (TextUtils.isEmpty(c)) {
            return ((Integer) tc6Var.a(null)).intValue();
        }
        try {
            return ((Integer) tc6Var.a(Integer.valueOf(Integer.parseInt(c)))).intValue();
        } catch (NumberFormatException unused) {
            return ((Integer) tc6Var.a(null)).intValue();
        }
    }

    public final double a0(String str, tc6 tc6Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Double) tc6Var.a(null)).doubleValue();
        }
        String c = this.r.c(str, tc6Var.a);
        if (TextUtils.isEmpty(c)) {
            return ((Double) tc6Var.a(null)).doubleValue();
        }
        try {
            return ((Double) tc6Var.a(Double.valueOf(Double.parseDouble(c)))).doubleValue();
        } catch (NumberFormatException unused) {
            return ((Double) tc6Var.a(null)).doubleValue();
        }
    }

    public final boolean b0(String str, tc6 tc6Var) {
        if (TextUtils.isEmpty(str)) {
            return ((Boolean) tc6Var.a(null)).booleanValue();
        }
        String c = this.r.c(str, tc6Var.a);
        return TextUtils.isEmpty(c) ? ((Boolean) tc6Var.a(null)).booleanValue() : "1".equals(c);
    }

    public final Bundle c0() {
        ui6 ui6Var = (ui6) this.o;
        try {
            Context context = ui6Var.o;
            gf6 gf6Var = ui6Var.t;
            if (context.getPackageManager() == null) {
                ui6.m(gf6Var);
                gf6Var.t.a("Failed to load metadata: PackageManager is null");
                return null;
            }
            qn0 a = nl5.a(context);
            ApplicationInfo applicationInfo = a.o.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo != null) {
                return applicationInfo.metaData;
            }
            ui6.m(gf6Var);
            gf6Var.t.a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            gf6 gf6Var2 = ui6Var.t;
            ui6.m(gf6Var2);
            gf6Var2.t.b(e, "Failed to load metadata: Package name not found");
            return null;
        }
    }

    public final Boolean d0(String str) {
        o35.q(str);
        Bundle c0 = c0();
        if (c0 != null) {
            if (c0.containsKey(str)) {
                return Boolean.valueOf(c0.getBoolean(str));
            }
            return null;
        }
        gf6 gf6Var = ((ui6) this.o).t;
        ui6.m(gf6Var);
        gf6Var.t.a("Failed to load metadata: Metadata bundle is null");
        return null;
    }

    public final boolean e0() {
        ((ui6) this.o).getClass();
        Boolean d0 = d0("firebase_analytics_collection_deactivated");
        return d0 != null && d0.booleanValue();
    }

    public final boolean f0() {
        Boolean d0 = d0("google_analytics_automatic_screen_reporting_enabled");
        return d0 == null || d0.booleanValue();
    }

    public final t86 g0(String str, boolean z) {
        Object obj;
        o35.q(str);
        ui6 ui6Var = (ui6) this.o;
        Bundle c0 = c0();
        if (c0 == null) {
            gf6 gf6Var = ui6Var.t;
            ui6.m(gf6Var);
            gf6Var.t.a("Failed to load metadata: Metadata bundle is null");
            obj = null;
        } else {
            obj = c0.get(str);
        }
        t86 t86Var = t86.p;
        if (obj == null) {
            return t86Var;
        }
        if (Boolean.TRUE.equals(obj)) {
            return t86.s;
        }
        if (Boolean.FALSE.equals(obj)) {
            return t86.r;
        }
        if (z && "eu_consent_policy".equals(obj)) {
            return t86.q;
        }
        gf6 gf6Var2 = ui6Var.t;
        ui6.m(gf6Var2);
        gf6Var2.w.b(str, "Invalid manifest metadata for");
        return t86Var;
    }
}
