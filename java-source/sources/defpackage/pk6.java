package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class pk6 implements e17 {
    public final Executor p;
    public final Object r;
    public final /* synthetic */ byte o = 0;
    public final Object q = new Object();

    public pk6(Executor executor, id3 id3Var) {
        this.p = executor;
        this.r = id3Var;
    }

    @Override // defpackage.e17
    public final void a(t67 t67Var) {
        switch (this.o) {
            case u42.s /* 0 */:
                synchronized (this.q) {
                }
                this.p.execute(new rr2(this, t67Var, (byte) 1));
                return;
            case 1:
                if (t67Var.j() || t67Var.d) {
                    return;
                }
                synchronized (this.q) {
                }
                this.p.execute(new rr2(this, t67Var, (byte) 2));
                return;
            default:
                if (t67Var.j()) {
                    synchronized (this.q) {
                    }
                    this.p.execute(new m30(this, t67Var, false, (byte) 22));
                    return;
                }
                return;
        }
    }

    public pk6(Executor executor, kd3 kd3Var) {
        this.p = executor;
        this.r = kd3Var;
    }

    public pk6(Executor executor, td3 td3Var) {
        this.p = executor;
        this.r = td3Var;
    }
}
