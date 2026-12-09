package defpackage;

import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class as1 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ long p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ as1(byte b, long j, Object obj, Object obj2) {
        this.o = b;
        this.q = obj;
        this.p = j;
        this.r = obj2;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        int i;
        long j;
        ih1 ih1Var;
        d53 d53Var;
        byte b = this.o;
        t45 t45Var = t45.a;
        g70 g70Var = yb0.a;
        Object obj4 = this.r;
        Object obj5 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                u04 u04Var = (u04) obj5;
                x33 x33Var = (x33) obj4;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                ih1 ih1Var2 = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var2.g(booleanValue) ? 4 : 2;
                }
                if (!ih1Var2.U(intValue & 1, (intValue & 19) != 18)) {
                    ih1Var2.X();
                    break;
                } else {
                    d52 d52Var = booleanValue ? (d52) uf2.N.getValue() : (d52) uf2.M.getValue();
                    int ordinal = u04Var.ordinal();
                    if (ordinal == 0) {
                        i = 2131755235;
                    } else if (ordinal == 1) {
                        i = 2131755234;
                    } else if (ordinal != 2) {
                        g24.c();
                        break;
                    } else {
                        i = 2131755236;
                    }
                    String d = ho4.d(i, ih1Var2);
                    float f = ps1.V;
                    if (u04Var == u04.o) {
                        ih1Var2.d0(-960233825);
                        ih1Var2.q(false);
                        j = this.p;
                    } else {
                        ih1Var2.d0(-960232771);
                        j = ((b80) ih1Var2.j(vd0.a)).a;
                        ih1Var2.q(false);
                    }
                    boolean h = ih1Var2.h(x33Var);
                    Object P = ih1Var2.P();
                    if (h || P == g70Var) {
                        P = new zr1(x33Var, (byte) 6);
                        ih1Var2.m0(P);
                    }
                    ps1.z(d52Var, d, f, j, u04Var, (zf1) P, ih1Var2, 384, 0);
                    break;
                }
            default:
                vy4 vy4Var = (vy4) obj5;
                uz4 uz4Var = (uz4) obj4;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (!ih1Var3.U(1 & intValue2, (intValue2 & 17) != 16)) {
                    ih1Var3.X();
                    break;
                } else {
                    boolean z = vy4Var.h;
                    d53 d53Var2 = d53.a;
                    if (z) {
                        ih1Var3.d0(-551683167);
                        String upperCase = ho4.d(2131755888, ih1Var3).toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                        d53Var = d53Var2;
                        nv4.b(upperCase, u42.G(d53Var2, 0.0f, 24.0f, 0.0f, 0.0f, 13), this.p, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.j, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var3, 48, 0, 131064);
                        ih1Var = ih1Var3;
                        ih1Var.q(false);
                    } else {
                        ih1Var = ih1Var3;
                        d53Var = d53Var2;
                        ih1Var.d0(-551388667);
                        ih1Var.q(false);
                    }
                    String d2 = ho4.d(vy4Var.c, ih1Var);
                    iw4 a = iw4.a(uo.b, 0L, 0L, qe1.w, null, 0L, null, 0L, null, 0, 16777211);
                    g53 G = u42.G(d53Var, 0.0f, vy4Var.h ? 4.0f : 24.0f, 0.0f, 0.0f, 13);
                    Object P2 = ih1Var.P();
                    if (P2 == g70Var) {
                        P2 = new gv4((byte) 11);
                        ih1Var.m0(P2);
                    }
                    ih1 ih1Var4 = ih1Var;
                    nv4.b(d2, va4.b(G, false, (bg1) P2), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, a, ih1Var4, 0, 0, 131068);
                    nv4.b(ho4.d(vy4Var.d, ih1Var), u42.G(d53Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), uz4Var.f, 0L, 0L, null, 0L, 0, false, 0, 0, uo.f, ih1Var4, 48, 0, 131064);
                    break;
                }
        }
        return t45Var;
    }
}
