package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cf extends td2 implements pg1 {
    public final /* synthetic */ Object p;
    public final /* synthetic */ a25 q;
    public final /* synthetic */ lo3 r;
    public final /* synthetic */ bg1 s;
    public final /* synthetic */ mf t;
    public final /* synthetic */ sj4 u;
    public final /* synthetic */ ab0 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf(Object obj, a25 a25Var, lo3 lo3Var, bg1 bg1Var, mf mfVar, sj4 sj4Var, ab0 ab0Var) {
        super(2);
        this.p = obj;
        this.q = a25Var;
        this.r = lo3Var;
        this.s = bg1Var;
        this.t = mfVar;
        this.u = sj4Var;
        this.v = ab0Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        ih1 ih1Var = (ih1) obj;
        int intValue = ((Number) obj2).intValue();
        byte b = 0;
        if (ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
            a25 a25Var = this.q;
            tm3 tm3Var = a25Var.e;
            tm3 tm3Var2 = a25Var.d;
            Object value = tm3Var.getValue();
            Object obj3 = this.p;
            boolean g = ih1Var.g(x92.j(obj3, value));
            Object P = ih1Var.P();
            bg1 bg1Var = this.s;
            lo3 lo3Var = this.r;
            g70 g70Var = yb0.a;
            mf mfVar = this.t;
            if (g || P == g70Var) {
                P = (!x92.j(obj3, tm3Var.getValue()) || lo3Var == null) ? (x92.j(obj3, a25Var.f().b()) || x92.j(obj3, a25Var.f().d())) ? (ce0) bg1Var.k(mfVar) : (ce0) bg1Var.k(new lo3(mfVar, a25Var.f().b(), obj3)) : (ce0) bg1Var.k(lo3Var);
                ih1Var.m0(P);
            }
            ce0 ce0Var = (ce0) P;
            boolean g2 = ih1Var.g(x92.j(a25Var.f().d(), obj3)) | ih1Var.g(x92.j(obj3, tm3Var.getValue()));
            Object P2 = ih1Var.P();
            if (g2 || P2 == g70Var) {
                P2 = (x92.j(a25Var.f().d(), obj3) || (x92.j(obj3, tm3Var.getValue()) && lo3Var != null)) ? u51.b : (x92.j(obj3, a25Var.f().b()) || x92.j(obj3, a25Var.f().d())) ? ((ce0) bg1Var.k(mfVar)).b : ((ce0) bg1Var.k(new lo3(mfVar, obj3, a25Var.f().b()))).b;
                ih1Var.m0(P2);
            }
            u51 u51Var = (u51) P2;
            Object P3 = ih1Var.P();
            if (P3 == g70Var) {
                P3 = new hf(x92.j(obj3, tm3Var2.getValue()));
                ih1Var.m0(P3);
            }
            hf hfVar = (hf) P3;
            t41 t41Var = ce0Var.a;
            vl5 vl5Var = new vl5(ce0Var.c.h(), obj3);
            hfVar.a.setValue(Boolean.valueOf(x92.j(obj3, tm3Var2.getValue())));
            hfVar.b.setValue(Boolean.valueOf((!x92.j(obj3, tm3Var.getValue()) || x92.j(obj3, tm3Var2.getValue()) || x92.j(obj3, a25Var.c())) ? false : true));
            g53 f = vl5Var.f(hfVar);
            boolean h = ih1Var.h(obj3);
            Object P4 = ih1Var.P();
            if (h || P4 == g70Var) {
                P4 = new ye(obj3, b);
                ih1Var.m0(P4);
            }
            bg1 bg1Var2 = (bg1) P4;
            boolean f2 = ih1Var.f(u51Var);
            Object P5 = ih1Var.P();
            if (f2 || P5 == g70Var) {
                P5 = new ze(u51Var);
                ih1Var.m0(P5);
            }
            e44.a(a25Var, bg1Var2, f, t41Var, u51Var, (pg1) P5, d7.I(1831990167, new bf(obj3, this.u, mfVar, this.v), ih1Var), ih1Var, 100663296);
        } else {
            ih1Var.X();
        }
        return t45.a;
    }
}
