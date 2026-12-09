package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ne3 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ String p;
    public final /* synthetic */ long q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ ne3(String str, mj1 mj1Var, long j, si1 si1Var, xe4 xe4Var, ym4 ym4Var) {
        this.p = str;
        this.r = mj1Var;
        this.q = j;
        this.s = si1Var;
        this.t = xe4Var;
        this.u = ym4Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj3 = this.u;
        Object obj4 = this.t;
        Object obj5 = this.s;
        Object obj6 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                mj1 mj1Var = (mj1) obj6;
                si1 si1Var = (si1) obj5;
                xe4 xe4Var = (xe4) obj4;
                ym4 ym4Var = (ym4) obj3;
                ih1 ih1Var = (ih1) obj;
                int intValue = ((Integer) obj2).intValue();
                byte b2 = 1;
                if (!ih1Var.U(intValue & 1, (intValue & 3) != 2)) {
                    ih1Var.X();
                    break;
                } else {
                    c81 c81Var = th4.c;
                    i33 c = wz.c(g70.p, false);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, c81Var);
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
                    g53 z = u42.z(d53.a, new oe3(xe4Var.h, (byte) 0));
                    boolean f = ih1Var.f(ym4Var);
                    Object P = ih1Var.P();
                    if (f || P == yb0.a) {
                        P = new be3(ym4Var, b2);
                        ih1Var.m0(P);
                    }
                    jz6.a(this.p, mj1Var, this.q, si1Var, n63.C(z, (bg1) P), 0.0f, null, null, ih1Var, 0, 224);
                    ih1Var.q(true);
                    break;
                }
            default:
                ((Integer) obj2).getClass();
                b60.c(this.p, (ns3) obj6, (iw4) obj5, this.q, (g53) obj4, (bg1) obj3, (ih1) obj, e44.Z(3457));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ ne3(String str, ns3 ns3Var, iw4 iw4Var, long j, g53 g53Var, bg1 bg1Var, int i) {
        this.p = str;
        this.r = ns3Var;
        this.s = iw4Var;
        this.q = j;
        this.t = g53Var;
        this.u = bg1Var;
    }
}
