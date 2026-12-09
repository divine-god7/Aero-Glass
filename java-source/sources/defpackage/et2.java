package defpackage;

import android.content.Context;
import android.os.SystemClock;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class et2 {
    public final Context a;
    public final xb3 b;
    public final u7 c;
    public final x10 d;
    public volatile Long e;
    public ai0 f;

    public et2(Context context, xb3 xb3Var, u7 u7Var, x10 x10Var) {
        xb3Var.getClass();
        x10Var.getClass();
        this.a = context;
        this.b = xb3Var;
        this.c = u7Var;
        this.d = x10Var;
        dt2 dt2Var = dt2.v;
    }

    public final void a(String str) {
        if (((Boolean) this.b.n.o.getValue()).booleanValue() || !this.c.e()) {
            return;
        }
        this.e = Long.valueOf(SystemClock.elapsedRealtime());
        if (this.d.c()) {
            this.d.d("Notification listener not connected " + str + ", with access: bound again", null);
        }
        dt2.v.k(this.a);
    }

    public final void b() {
        ai0 ai0Var = this.f;
        if (ai0Var == null) {
            return;
        }
        boolean booleanValue = ((Boolean) this.b.n.o.getValue()).booleanValue();
        Long l = this.e;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (booleanValue) {
            return;
        }
        if (l == null || elapsedRealtime - l.longValue() >= 300000) {
            lq0 lq0Var = vw0.a;
            kp0.M(ai0Var, bq0.q, new j8(this, null, (byte) 6), 2);
        }
    }

    public final void c(me0 me0Var) {
        me0Var.getClass();
        this.f = me0Var;
        lq0 lq0Var = vw0.a;
        kp0.M(me0Var, bq0.q, new ej((Object) this, (ne0) null, (byte) 11), 2);
    }
}
