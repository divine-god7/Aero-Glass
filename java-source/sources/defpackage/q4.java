package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class q4 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ q4(jl5 jl5Var, wb0 wb0Var, ab0 ab0Var) {
        this.o = (byte) 3;
        this.p = jl5Var;
        this.q = wb0Var;
        this.r = ab0Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        byte b2 = 1;
        Object obj3 = this.r;
        Object obj4 = this.q;
        Object obj5 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                b33.c((el1) obj5, (or2) obj4, (zf1) obj3, (ih1) obj, e44.Z(455));
                break;
            case 1:
                ((Integer) obj2).getClass();
                qc0.a((wj3) obj5, (od) obj4, (ab0) obj3, (ih1) obj, e44.Z(1));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((Integer) obj2).getClass();
                rj1.b((b32) obj5, (si1) obj4, (g53) obj3, (ih1) obj, e44.Z(1));
                break;
            default:
                jl5 jl5Var = (jl5) obj5;
                wb0 wb0Var = (wb0) obj4;
                ab0 ab0Var = (ab0) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                byte b3 = 0;
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    n6 n6Var = jl5Var.o;
                    boolean h = ih1Var.h(jl5Var);
                    Object P = ih1Var.P();
                    ne0 ne0Var = null;
                    g70 g70Var = yb0.a;
                    if (h || P == g70Var) {
                        P = new il5(jl5Var, ne0Var, b3);
                        ih1Var.m0(P);
                    }
                    kp0.n((pg1) P, ih1Var, n6Var);
                    boolean h2 = ih1Var.h(jl5Var);
                    Object P2 = ih1Var.P();
                    if (h2 || P2 == g70Var) {
                        P2 = new il5(jl5Var, ne0Var, b2);
                        ih1Var.m0(P2);
                    }
                    kp0.n((pg1) P2, ih1Var, n6Var);
                    wb0Var.a(n6Var, ab0Var, ih1Var, 0);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ q4(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }
}
