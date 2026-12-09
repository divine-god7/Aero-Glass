package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class pu1 extends th0 implements dr0 {
    public final Handler q;
    public final String r;
    public final boolean s;
    public final pu1 t;

    public pu1(Handler handler, String str, boolean z) {
        this.q = handler;
        this.r = str;
        this.s = z;
        this.t = z ? this : new pu1(handler, str, true);
    }

    @Override // defpackage.th0
    public final void F(rh0 rh0Var, Runnable runnable) {
        if (this.q.post(runnable)) {
            return;
        }
        J(rh0Var, runnable);
    }

    @Override // defpackage.th0
    public final boolean H(rh0 rh0Var) {
        return (this.s && x92.j(Looper.myLooper(), this.q.getLooper())) ? false : true;
    }

    public final void J(rh0 rh0Var, Runnable runnable) {
        or4.h(rh0Var, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        lq0 lq0Var = vw0.a;
        bq0.q.F(rh0Var, runnable);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pu1)) {
            return false;
        }
        pu1 pu1Var = (pu1) obj;
        return pu1Var.q == this.q && pu1Var.s == this.s;
    }

    public final int hashCode() {
        return (this.s ? 1231 : 1237) ^ System.identityHashCode(this.q);
    }

    @Override // defpackage.dr0
    public final void j(long j, x30 x30Var) {
        h7 h7Var = new h7(x30Var, this, (byte) 6);
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.q.postDelayed(h7Var, j)) {
            x30Var.w(new uk5(this, h7Var, (byte) 1));
        } else {
            J(x30Var.s, h7Var);
        }
    }

    @Override // defpackage.th0
    public final String toString() {
        pu1 pu1Var;
        String str;
        lq0 lq0Var = vw0.a;
        pu1 pu1Var2 = i13.a;
        if (this == pu1Var2) {
            str = "Dispatchers.Main";
        } else {
            try {
                pu1Var = pu1Var2.t;
            } catch (UnsupportedOperationException unused) {
                pu1Var = null;
            }
            str = this == pu1Var ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String str2 = this.r;
        if (str2 == null) {
            str2 = this.q.toString();
        }
        if (!this.s) {
            return str2;
        }
        return str2 + ".immediate";
    }

    @Override // defpackage.dr0
    public final gx0 u(long j, final Runnable runnable, rh0 rh0Var) {
        if (j > 4611686018427387903L) {
            j = 4611686018427387903L;
        }
        if (this.q.postDelayed(runnable, j)) {
            return new gx0() { // from class: ou1
                @Override // defpackage.gx0
                public final void a() {
                    pu1.this.q.removeCallbacks(runnable);
                }
            };
        }
        J(rh0Var, runnable);
        return jb3.o;
    }

    public pu1(Handler handler) {
        this(handler, null, false);
    }
}
