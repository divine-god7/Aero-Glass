package defpackage;

import android.content.SharedPreferences;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o81 {
    public final wi0 a;

    public o81(wi0 wi0Var) {
        this.a = wi0Var;
    }

    public final void a(Boolean bool) {
        Boolean a;
        tn0 tn0Var = this.a.b;
        synchronized (tn0Var) {
            if (bool != null) {
                try {
                    tn0Var.f = false;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (bool != null) {
                a = bool;
            } else {
                n81 n81Var = tn0Var.b;
                n81Var.a();
                a = tn0Var.a(n81Var.a);
            }
            tn0Var.g = a;
            SharedPreferences.Editor edit = tn0Var.a.edit();
            if (bool != null) {
                edit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
            } else {
                edit.remove("firebase_crashlytics_collection_enabled");
            }
            edit.apply();
            synchronized (tn0Var.c) {
                try {
                    boolean b = tn0Var.b();
                    boolean z = tn0Var.e;
                    if (b) {
                        if (!z) {
                            tn0Var.d.b(null);
                            tn0Var.e = true;
                        }
                    } else if (z) {
                        tn0Var.d = new ms4();
                        tn0Var.e = false;
                    }
                } finally {
                }
            }
        }
    }
}
