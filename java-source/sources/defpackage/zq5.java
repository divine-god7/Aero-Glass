package defpackage;

import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zq5 implements td3, kd3, hd3 {
    public final Object o = new Object();
    public final int p;
    public final t67 q;
    public int r;
    public int s;
    public int t;
    public Exception u;
    public boolean v;

    public zq5(int i, t67 t67Var) {
        this.p = i;
        this.q = t67Var;
    }

    public final void a() {
        int i = this.r;
        int i2 = this.s;
        int i3 = i + i2 + this.t;
        int i4 = this.p;
        if (i3 == i4) {
            Exception exc = this.u;
            t67 t67Var = this.q;
            if (exc == null) {
                if (this.v) {
                    t67Var.o();
                    return;
                } else {
                    t67Var.l(null);
                    return;
                }
            }
            int length = String.valueOf(i2).length();
            StringBuilder sb = new StringBuilder(String.valueOf(i4).length() + length + 8 + 24);
            sb.append(i2);
            sb.append(" out of ");
            sb.append(i4);
            sb.append(" underlying tasks failed");
            t67Var.n(new ExecutionException(sb.toString(), this.u));
        }
    }

    @Override // defpackage.hd3
    public final void g() {
        synchronized (this.o) {
            this.t++;
            this.v = true;
            a();
        }
    }

    @Override // defpackage.td3
    public final void h(Object obj) {
        synchronized (this.o) {
            this.r++;
            a();
        }
    }

    @Override // defpackage.kd3
    public final void t(Exception exc) {
        synchronized (this.o) {
            this.s++;
            this.u = exc;
            a();
        }
    }
}
