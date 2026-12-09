package defpackage;

import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yi0 {
    public static final t57 c = new t57((byte) 16);
    public final ii3 a;
    public final AtomicReference b = new AtomicReference(null);

    public yi0(ii3 ii3Var) {
        this.a = ii3Var;
        ii3Var.d(new yc(this, (byte) 3));
    }

    public final t57 a() {
        yi0 yi0Var = (yi0) this.b.get();
        return yi0Var == null ? c : yi0Var.a();
    }

    public final boolean b() {
        yi0 yi0Var = (yi0) this.b.get();
        return yi0Var != null && yi0Var.b();
    }

    public final boolean c() {
        yi0 yi0Var = (yi0) this.b.get();
        return yi0Var != null && yi0Var.c();
    }

    public final void d(String str, long j, kv kvVar) {
        String c2 = nt4.c("Deferring native open session: ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", c2, null);
        }
        this.a.d(new xi0(str, j, kvVar));
    }
}
