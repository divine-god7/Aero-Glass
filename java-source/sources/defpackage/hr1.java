package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class hr1 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ String p;
    public final /* synthetic */ String q;

    public /* synthetic */ hr1(int i, String str, String str2) {
        this.o = (byte) 2;
        this.p = str;
        this.q = str2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        sf2 sf2Var = gl2.g0;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    c81 c81Var = th4.c;
                    y80 a = w80.a(new np(2.0f, false, new jp(false)), g70.C, ih1Var, 54);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, c81Var);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(sf2Var);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(c53.t, ih1Var, a);
                    lo4.d(c53.s, ih1Var, l);
                    lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                    lo4.c(ih1Var);
                    lo4.d(c53.r, ih1Var, U);
                    nv4.b(this.p, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.a, 0L, wn4.f(72), qe1.s, null, 0L, null, 0L, null, 0, 16777209), ih1Var, 0, 0, 131070);
                    nv4.b(this.q, null, 0L, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, uo.e, ih1Var, 0, 0, 130046);
                    ih1Var.q(true);
                    break;
                }
            case 1:
                ih1 ih1Var2 = (ih1) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                    ih1Var2.X();
                    break;
                } else {
                    c81 c81Var2 = th4.c;
                    y80 a2 = w80.a(new np(0.0f, false, new jp(false)), g70.C, ih1Var2, 54);
                    int hashCode2 = Long.hashCode(ih1Var2.T);
                    to3 l2 = ih1Var2.l();
                    g53 U2 = w70.U(ih1Var2, c81Var2);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(c53.t, ih1Var2, a2);
                    lo4.d(c53.s, ih1Var2, l2);
                    lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode2));
                    lo4.c(ih1Var2);
                    lo4.d(c53.r, ih1Var2, U2);
                    nv4.b(this.p, null, 0L, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, uo.e, ih1Var2, 0, 0, 130046);
                    nv4.b(this.q, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.a, 0L, wn4.f(72), qe1.w, null, 0L, null, 0L, null, 0, 16777209), ih1Var2, 0, 0, 131070);
                    ih1Var2.q(true);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                re4.g(this.p, this.q, (ih1) obj, e44.Z(1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ hr1(String str, String str2, byte b) {
        this.o = b;
        this.p = str;
        this.q = str2;
    }
}
