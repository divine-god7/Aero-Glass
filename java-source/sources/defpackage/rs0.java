package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class rs0 implements qg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ float p;
    public final /* synthetic */ fu0 q;
    public final /* synthetic */ d52 r;
    public final /* synthetic */ long s;

    public /* synthetic */ rs0(float f, fu0 fu0Var, d52 d52Var, long j) {
        this.p = f;
        this.q = fu0Var;
        this.r = d52Var;
        this.s = j;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        t45 t45Var = t45.a;
        g70 g70Var = yb0.a;
        float f = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    ih1Var.X();
                    break;
                } else {
                    float f2 = this.q.a;
                    d53 d53Var = d53.a;
                    g53 k = th4.k(ux5.z(d53Var, 14.0f * f2, 17.0f * f2), 40.0f * f2);
                    long j = this.s;
                    boolean e = ih1Var.e(j);
                    Object P = ih1Var.P();
                    if (e || P == g70Var) {
                        P = new q7(j, (byte) 4);
                        ih1Var.m0(P);
                    }
                    g53 p = d7.p(k, (bg1) P);
                    i33 c = wz.c(g70.t, false);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, p);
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
                    r32.a(this.r, null, th4.k(d53Var, 22.0f * f2), b80.d, ih1Var, 3120, 0);
                    ih1Var.q(true);
                    c81 c81Var = th4.c;
                    boolean c2 = ih1Var.c(f);
                    Object P2 = ih1Var.P();
                    if (c2 || P2 == g70Var) {
                        P2 = new gl(f, (byte) 2);
                        ih1Var.m0(P2);
                    }
                    ik4.a(ih1Var, d7.p(c81Var, (bg1) P2));
                    break;
                }
            default:
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                    ih1Var2.X();
                    break;
                } else {
                    c81 c81Var2 = th4.c;
                    boolean c3 = ih1Var2.c(f);
                    Object P3 = ih1Var2.P();
                    if (c3 || P3 == g70Var) {
                        P3 = new gl(f, (byte) 3);
                        ih1Var2.m0(P3);
                    }
                    ik4.a(ih1Var2, d7.p(c81Var2, (bg1) P3));
                    mt0.d(this.q, this.r, 21.0f, 107.0f, 26.0f, null, this.s, ih1Var2, 28032, 16);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ rs0(fu0 fu0Var, long j, float f, d52 d52Var) {
        this.q = fu0Var;
        this.s = j;
        this.p = f;
        this.r = d52Var;
    }
}
