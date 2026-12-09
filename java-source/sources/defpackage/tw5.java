package defpackage;

import android.os.Handler;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class tw5 {
    public static volatile jn5 d;
    public final cm6 a;
    public final m30 b;
    public volatile long c;

    public tw5(cm6 cm6Var) {
        o35.t(cm6Var);
        this.a = cm6Var;
        this.b = new m30(this, cm6Var, false, (byte) 7);
    }

    public abstract void a();

    public final void b(long j) {
        d();
        if (j >= 0) {
            cm6 cm6Var = this.a;
            cm6Var.b().getClass();
            this.c = System.currentTimeMillis();
            if (e().postDelayed(this.b, j)) {
                return;
            }
            cm6Var.d().t.b(Long.valueOf(j), "Failed to schedule delayed post. time");
        }
    }

    public final boolean c() {
        return this.c != 0;
    }

    public final void d() {
        this.c = 0L;
        e().removeCallbacks(this.b);
    }

    public final Handler e() {
        jn5 jn5Var;
        if (d != null) {
            return d;
        }
        synchronized (tw5.class) {
            try {
                if (d == null) {
                    d = new jn5(this.a.f().getMainLooper(), (byte) 2);
                }
                jn5Var = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jn5Var;
    }
}
