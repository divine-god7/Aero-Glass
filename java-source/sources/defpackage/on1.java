package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class on1 implements qg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ r35 p;
    public final /* synthetic */ long q;
    public final /* synthetic */ String r;

    public /* synthetic */ on1(r35 r35Var, long j, String str) {
        this.p = r35Var;
        this.q = j;
        this.r = str;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        ih1 ih1Var;
        ih1 ih1Var2;
        byte b = this.o;
        t45 t45Var = t45.a;
        sf2 sf2Var = gl2.g0;
        d53 d53Var = d53.a;
        long j = this.q;
        r35 r35Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                pg1 pg1Var = (pg1) obj;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                pg1Var.getClass();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var3.h(pg1Var) ? 4 : 2;
                }
                int i = intValue;
                if (!ih1Var3.U(i & 1, (i & 19) != 18)) {
                    ih1Var3.X();
                    break;
                } else {
                    i33 c = wz.c(g70.p, false);
                    int hashCode = Long.hashCode(ih1Var3.T);
                    to3 l = ih1Var3.l();
                    g53 U = w70.U(ih1Var3, d53Var);
                    sb0.d.getClass();
                    ih1Var3.g0();
                    if (ih1Var3.S) {
                        ih1Var3.k(sf2Var);
                    } else {
                        ih1Var3.p0();
                    }
                    lo4.d(c53.t, ih1Var3, c);
                    lo4.d(c53.s, ih1Var3, l);
                    lo4.d(c53.u, ih1Var3, Integer.valueOf(hashCode));
                    lo4.c(ih1Var3);
                    lo4.d(c53.r, ih1Var3, U);
                    if (r35Var.b().a.p.length() == 0) {
                        ih1Var3.d0(83883990);
                        nv4.b(this.r, null, b80.b(0.6f, j), 0L, 0L, null, 0L, 0, false, 0, 0, null, ih1Var3, 0, 0, 262138);
                        ih1Var = ih1Var3;
                    } else {
                        ih1Var = ih1Var3;
                        ih1Var.d0(-1694515554);
                    }
                    ih1Var.q(false);
                    pg1Var.f(ih1Var, Integer.valueOf(i & 14));
                    ih1Var.q(true);
                    break;
                }
            default:
                pg1 pg1Var2 = (pg1) obj;
                ih1 ih1Var4 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                pg1Var2.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var4.h(pg1Var2) ? 4 : 2;
                }
                int i2 = intValue2;
                if (!ih1Var4.U(i2 & 1, (i2 & 19) != 18)) {
                    ih1Var4.X();
                    break;
                } else {
                    float f = ip1.a;
                    g53 D = u42.D(d53Var, 16.0f, 15.0f);
                    i33 c2 = wz.c(g70.p, false);
                    int hashCode2 = Long.hashCode(ih1Var4.T);
                    to3 l2 = ih1Var4.l();
                    g53 U2 = w70.U(ih1Var4, D);
                    sb0.d.getClass();
                    ih1Var4.g0();
                    if (ih1Var4.S) {
                        ih1Var4.k(sf2Var);
                    } else {
                        ih1Var4.p0();
                    }
                    lo4.d(c53.t, ih1Var4, c2);
                    lo4.d(c53.s, ih1Var4, l2);
                    lo4.d(c53.u, ih1Var4, Integer.valueOf(hashCode2));
                    lo4.c(ih1Var4);
                    lo4.d(c53.r, ih1Var4, U2);
                    if (r35Var.b().a.p.length() == 0) {
                        ih1Var4.d0(975610853);
                        nv4.b(this.r, null, b80.b(0.3f, j), 0L, 0L, null, 0L, 0, false, 0, 0, uo.f, ih1Var4, 0, 0, 131066);
                        ih1Var2 = ih1Var4;
                        ih1Var2.q(false);
                    } else {
                        ih1Var2 = ih1Var4;
                        ih1Var2.d0(975721926);
                        ih1Var2.q(false);
                    }
                    pg1Var2.f(ih1Var2, Integer.valueOf(i2 & 14));
                    ih1Var2.q(true);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ on1(r35 r35Var, String str, long j) {
        this.p = r35Var;
        this.r = str;
        this.q = j;
    }
}
