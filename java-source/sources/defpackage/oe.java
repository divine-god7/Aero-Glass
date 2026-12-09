package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class oe extends rq4 implements bg1 {
    public gg s;
    public az3 t;
    public boolean u;
    public final /* synthetic */ re v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ ag x;
    public final /* synthetic */ long y;
    public final /* synthetic */ bg1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oe(re reVar, Object obj, ag agVar, long j, bg1 bg1Var, ne0 ne0Var) {
        super(1, ne0Var);
        this.v = reVar;
        this.w = obj;
        this.x = agVar;
        this.y = j;
        this.z = bg1Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        long j = this.y;
        bg1 bg1Var = this.z;
        return new oe(this.v, this.w, this.x, j, bg1Var, (ne0) obj).t(t45.a);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        gg ggVar;
        az3 az3Var;
        ag agVar = this.x;
        re reVar = this.v;
        gg ggVar2 = reVar.c;
        boolean z = this.u;
        try {
            if (!z) {
                u42.R(obj);
                ggVar2.q = (lg) reVar.a.a.k(this.w);
                reVar.e.setValue(agVar.e());
                reVar.d.setValue(Boolean.TRUE);
                gg ggVar3 = new gg(ggVar2.o, ggVar2.p.getValue(), ux5.m(ggVar2.q), ggVar2.r, Long.MIN_VALUE, ggVar2.t);
                az3 az3Var2 = new az3();
                long j = this.y;
                ne neVar = new ne((Object) reVar, (Object) ggVar3, (Object) this.z, (Object) az3Var2, (byte) 0);
                this.s = ggVar3;
                this.t = az3Var2;
                this.u = true;
                Object b = ig6.b(ggVar3, agVar, j, neVar, this);
                bi0 bi0Var = bi0.o;
                if (b == bi0Var) {
                    return bi0Var;
                }
                ggVar = ggVar3;
                az3Var = az3Var2;
            } else {
                if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                az3Var = this.t;
                ggVar = this.s;
                u42.R(obj);
            }
            bg bgVar = az3Var.o ? bg.o : bg.p;
            reVar.c();
            return new dg(ggVar, bgVar);
        } catch (CancellationException e) {
            reVar.c();
            throw e;
        }
    }
}
