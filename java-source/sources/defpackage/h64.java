package defpackage;

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class h64 {
    public final i64 a;
    public final e9 b;
    public boolean e;
    public Bundle f;
    public boolean g;
    public final c53 c = new c53(22);
    public final LinkedHashMap d = new LinkedHashMap();
    public boolean h = true;

    public h64(i64 i64Var, e9 e9Var) {
        this.a = i64Var;
        this.b = e9Var;
    }

    public final void a() {
        i64 i64Var = this.a;
        if (i64Var.h().i != rq2.p) {
            kp.w("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.e) {
                kp.w("SavedStateRegistry was already attached.");
                return;
            }
            this.b.a();
            i64Var.h().a(new da0(this, (byte) 2));
            this.e = true;
        }
    }
}
