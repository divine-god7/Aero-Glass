package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bf extends td2 implements qg1 {
    public final /* synthetic */ Object p;
    public final /* synthetic */ sj4 q;
    public final /* synthetic */ mf r;
    public final /* synthetic */ ab0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf(Object obj, sj4 sj4Var, mf mfVar, ab0 ab0Var) {
        super(3);
        this.p = obj;
        this.q = sj4Var;
        this.r = mfVar;
        this.s = ab0Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        yf yfVar = (yf) obj;
        ih1 ih1Var = (ih1) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            intValue |= (intValue & 8) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 4 : 2;
        }
        if (ih1Var.U(intValue & 1, (intValue & 19) != 18)) {
            sj4 sj4Var = this.q;
            boolean f = ih1Var.f(sj4Var);
            Object obj4 = this.p;
            boolean h = f | ih1Var.h(obj4);
            mf mfVar = this.r;
            boolean h2 = h | ih1Var.h(mfVar);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (h2 || P == g70Var) {
                P = new i41(sj4Var, obj4, mfVar, (byte) 2);
                ih1Var.m0(P);
            }
            kp0.j(yfVar, obj4, (bg1) P, ih1Var);
            q83 q83Var = mfVar.c;
            yfVar.getClass();
            q83Var.m(obj4, ((zf) yfVar).b);
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new ff(yfVar);
                ih1Var.m0(P2);
            }
            this.s.n((ff) P2, obj4, ih1Var, 0);
        } else {
            ih1Var.X();
        }
        return t45.a;
    }
}
