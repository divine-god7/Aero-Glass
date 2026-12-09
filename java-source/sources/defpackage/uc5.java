package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uc5 implements qg1 {
    public final /* synthetic */ fc5 o;
    public final /* synthetic */ r40 p;
    public final /* synthetic */ cu1 q;
    public final /* synthetic */ float r;
    public final /* synthetic */ si1 s;
    public final /* synthetic */ s32 t;
    public final /* synthetic */ k44 u;
    public final /* synthetic */ bg1 v;

    public uc5(fc5 fc5Var, r40 r40Var, cu1 cu1Var, float f, si1 si1Var, s32 s32Var, k44 k44Var, bg1 bg1Var) {
        this.o = fc5Var;
        this.p = r40Var;
        this.q = cu1Var;
        this.r = f;
        this.s = si1Var;
        this.t = s32Var;
        this.u = k44Var;
        this.v = bg1Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        ih1 ih1Var = (ih1) obj2;
        int intValue = ((Number) obj3).intValue();
        ((ub1) obj).getClass();
        if (ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
            fc5 fc5Var = this.o;
            for (ic5 ic5Var : fc5Var.d) {
                ld5 ld5Var = ic5Var.c;
                r40 r40Var = this.p;
                xc5.f(ic5Var, eo6.c(ld5Var, r40Var, this.q).a, fc5Var, this.r, r40Var, this.s, this.t, this.u, this.v, ih1Var, 0);
            }
        } else {
            ih1Var.X();
        }
        return t45.a;
    }
}
