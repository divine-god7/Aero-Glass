package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class me6 implements e17, td3, kd3, hd3 {
    public final /* synthetic */ byte o;
    public final Executor p;
    public final Object q;
    public final Object r;

    public me6(Executor executor, hd3 hd3Var) {
        this.o = (byte) 0;
        this.q = new Object();
        this.p = executor;
        this.r = hd3Var;
    }

    @Override // defpackage.e17
    public final void a(t67 t67Var) {
        switch (this.o) {
            case u42.s /* 0 */:
                if (t67Var.d) {
                    synchronized (this.q) {
                    }
                    this.p.execute(new dw0((Object) this, (byte) 8));
                    return;
                }
                return;
            default:
                this.p.execute(new m30(this, t67Var, false, (byte) 28));
                return;
        }
    }

    @Override // defpackage.hd3
    public void g() {
        ((t67) this.r).o();
    }

    @Override // defpackage.td3
    public void h(Object obj) {
        ((t67) this.r).l(obj);
    }

    @Override // defpackage.kd3
    public void t(Exception exc) {
        ((t67) this.r).n(exc);
    }

    public me6(Executor executor, vp4 vp4Var, t67 t67Var) {
        this.o = (byte) 1;
        this.p = executor;
        this.q = vp4Var;
        this.r = t67Var;
    }
}
