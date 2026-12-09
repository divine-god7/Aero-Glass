package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yd0 extends rq4 implements pg1 {
    public boolean s;
    public /* synthetic */ Object t;
    public final /* synthetic */ zd0 u;
    public final /* synthetic */ m55 v;
    public final /* synthetic */ s00 w;
    public final /* synthetic */ long x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd0(zd0 zd0Var, m55 m55Var, s00 s00Var, long j, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = zd0Var;
        this.v = m55Var;
        this.w = s00Var;
        this.x = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((yd0) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        yd0 yd0Var = new yd0(this.u, this.v, this.w, this.x, ne0Var);
        yd0Var.t = obj;
        return yd0Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        zd0 zd0Var = this.u;
        j00 j00Var = zd0Var.H;
        boolean z = this.s;
        try {
            try {
                if (!z) {
                    u42.R(obj);
                    yb2 w = or4.w(((ai0) this.t).j());
                    zd0Var.K = true;
                    x84 x84Var = zd0Var.D;
                    b93 b93Var = b93.o;
                    xd0 xd0Var = new xd0(this.v, zd0Var, this.w, this.x, w, null);
                    this.s = true;
                    Object g = x84Var.g(b93Var, xd0Var, this);
                    bi0 bi0Var = bi0.o;
                    if (g == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                j00Var.b();
                zd0Var.K = false;
                j00Var.a(null);
                zd0Var.I = false;
                return t45.a;
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th) {
            zd0Var.K = false;
            j00Var.a(null);
            zd0Var.I = false;
            throw th;
        }
    }
}
