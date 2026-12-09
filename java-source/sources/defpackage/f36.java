package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class f36 implements e17, td3, kd3, hd3 {
    public final /* synthetic */ byte o;
    public final Executor p;
    public final oe0 q;
    public final t67 r;

    public /* synthetic */ f36(Executor executor, oe0 oe0Var, t67 t67Var, byte b) {
        this.o = b;
        this.p = executor;
        this.q = oe0Var;
        this.r = t67Var;
    }

    @Override // defpackage.e17
    public final void a(t67 t67Var) {
        switch (this.o) {
            case u42.s /* 0 */:
                this.p.execute(new m30(this, t67Var, false, (byte) 9));
                break;
            default:
                this.p.execute(new m30(this, t67Var, false, (byte) 10));
                break;
        }
    }

    @Override // defpackage.hd3
    public void g() {
        this.r.o();
    }

    @Override // defpackage.td3
    public void h(Object obj) {
        this.r.l(obj);
    }

    @Override // defpackage.kd3
    public void t(Exception exc) {
        this.r.n(exc);
    }
}
