package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class n7 implements pg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ long p;
    public final /* synthetic */ Object q;

    public /* synthetic */ n7(long j, bg1 bg1Var) {
        this.q = bg1Var;
        this.p = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        long j = this.p;
        Object obj3 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                g53 g53Var = (g53) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else if (j == 9205357640488583168L) {
                    ih1Var.d0(-1243644858);
                    s7.b(g53Var, ih1Var, 0, 0);
                    ih1Var.q(false);
                    break;
                } else {
                    ih1Var.d0(-1244013944);
                    g53 j2 = th4.j(g53Var, iy0.b(j), iy0.a(j), 0.0f, 0.0f, 12);
                    i33 c = wz.c(g70.q, false);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, j2);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(gl2.g0);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(c53.t, ih1Var, c);
                    lo4.d(c53.s, ih1Var, l);
                    lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                    lo4.c(ih1Var);
                    lo4.d(c53.r, ih1Var, U);
                    s7.b(null, ih1Var, 0, 1);
                    ih1Var.q(true);
                    ih1Var.q(false);
                    break;
                }
            case 1:
                t24 t24Var = (t24) obj;
                Float f = (Float) obj2;
                f.getClass();
                t24Var.getClass();
                float floatValue = ((Number) ((bg1) obj3).k(f)).floatValue();
                float f2 = (0.8f * floatValue) + 0.2f;
                t24Var.p(f2);
                t24Var.q(f2);
                t24Var.c(b33.x(floatValue, 0.0f, 1.0f));
                int i = o15.c;
                t24Var.F(ok4.a(((Float.intBitsToFloat((int) (j >> 32)) * 310.0f) + 46.0f) / 402.0f, ((Float.intBitsToFloat((int) (4294967295L & j)) * 310.0f) + 200.0f) / 874.0f));
                break;
            default:
                ((Integer) obj2).getClass();
                vl1.g((d52) obj3, j, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ n7(long j, g53 g53Var) {
        this.p = j;
        this.q = g53Var;
    }

    public /* synthetic */ n7(d52 d52Var, long j, int i) {
        this.q = d52Var;
        this.p = j;
    }
}
