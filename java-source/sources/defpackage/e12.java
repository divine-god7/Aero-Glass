package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class e12 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ zf1 p;
    public final /* synthetic */ si1 q;
    public final /* synthetic */ zf1 r;

    public /* synthetic */ e12(zf1 zf1Var, zf1 zf1Var2, si1 si1Var) {
        this.o = (byte) 2;
        this.p = zf1Var;
        this.r = zf1Var2;
        this.q = si1Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        sf2 sf2Var = gl2.g0;
        d53 d53Var = d53.a;
        g70 g70Var = yb0.a;
        zf1 zf1Var = this.r;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((z80) obj).getClass();
                if (!ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    ih1Var.X();
                    break;
                } else {
                    nv4.b(ho4.d(2131755313, ih1Var), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.g, ih1Var, 0, 0, 131070);
                    u44 a = t44.a(new np(8.0f, true, new kp((byte) 0)), g70.y, ih1Var, 6);
                    int hashCode = Long.hashCode(ih1Var.T);
                    to3 l = ih1Var.l();
                    g53 U = w70.U(ih1Var, d53Var);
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
                    zf1 zf1Var2 = this.p;
                    si1 si1Var = this.q;
                    hj1.a(zf1Var2, si1Var, null, false, vi1.p, null, null, dy5.a, ih1Var, 12607488, 108);
                    hj1.a(this.r, si1Var, null, false, vi1.q, null, null, dy5.b, ih1Var, 12607488, 108);
                    ih1Var.q(true);
                    break;
                }
            case 1:
                z80 z80Var = (z80) obj;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                float f = rf3.T;
                z80Var.getClass();
                if ((intValue2 & 6) == 0) {
                    intValue2 |= ih1Var2.f(z80Var) ? 4 : 2;
                }
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 19) != 18)) {
                    ih1Var2.X();
                    break;
                } else {
                    String d = ho4.d(2131756005, ih1Var2);
                    iw4 a2 = iw4.a(uo.b, 0L, 0L, qe1.w, null, 0L, null, 0L, null, 0, 16777211);
                    g53 E = u42.E(u42.G(th4.d(d53Var, 1.0f), 0.0f, rf3.S, 0.0f, 0.0f, 13), f, 0.0f, 2);
                    Object P = ih1Var2.P();
                    if (P == g70Var) {
                        P = new zd3((byte) 11);
                        ih1Var2.m0(P);
                    }
                    nv4.b(d, va4.b(E, false, (bg1) P), 0L, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, a2, ih1Var2, 0, 0, 130044);
                    g53 E2 = u42.E(ef6.c(z80Var.a(d53Var, false), ef6.b(ih1Var2), true), f, 0.0f, 2);
                    y80 a3 = w80.a(x92.b, g70.C, ih1Var2, 48);
                    int hashCode2 = Long.hashCode(ih1Var2.T);
                    to3 l2 = ih1Var2.l();
                    g53 U2 = w70.U(ih1Var2, E2);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(c53.t, ih1Var2, a3);
                    lo4.d(c53.s, ih1Var2, l2);
                    lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode2));
                    lo4.c(ih1Var2);
                    lo4.d(c53.r, ih1Var2, U2);
                    ih1Var2.d0(1941834844);
                    Iterator it = w70.R(2131756001, 2131756002).iterator();
                    while (it.hasNext()) {
                        nv4.b(ho4.d(((Number) it.next()).intValue(), ih1Var2), u42.G(th4.d(d53Var, 1.0f), 0.0f, rf3.V, 0.0f, 0.0f, 13), b80.b(0.74f, b80.d), 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, uo.f, ih1Var2, 432, 0, 130040);
                    }
                    ih1Var2.q(false);
                    ih1Var2.q(true);
                    hj1.a(this.p, this.q, th4.g(u42.G(u42.E(th4.d(d53Var, 1.0f), f, 0.0f, 2), 0.0f, rf3.X, 0.0f, 0.0f, 13), rf3.y, 0.0f, 2), false, vi1.p, wi1.Large, null, jy5.b, ih1Var2, 12804480, 72);
                    rf3.q(0, zf1Var, ih1Var2, ho4.d(2131756003, ih1Var2), false);
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                yf yfVar = (yf) obj;
                ih1 ih1Var3 = (ih1) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                yfVar.getClass();
                if ((intValue3 & 6) == 0) {
                    intValue3 |= (intValue3 & 8) == 0 ? ih1Var3.f(yfVar) : ih1Var3.h(yfVar) ? 4 : 2;
                }
                if (!ih1Var3.U(intValue3 & 1, (intValue3 & 19) != 18)) {
                    ih1Var3.X();
                    break;
                } else {
                    String d2 = ho4.d(2131756276, ih1Var3);
                    String d3 = ho4.d(2131756273, ih1Var3);
                    String d4 = ho4.d(2131756274, ih1Var3);
                    zf1 zf1Var3 = this.p;
                    g4 g4Var = new g4(d4, false, zf1Var3, 4);
                    String d5 = ho4.d(2131756275, ih1Var3);
                    boolean f2 = ih1Var3.f(zf1Var) | ih1Var3.f(zf1Var3);
                    Object P2 = ih1Var3.P();
                    if (f2 || P2 == g70Var) {
                        P2 = new f24(zf1Var, zf1Var3, (byte) 0);
                        ih1Var3.m0(P2);
                    }
                    b26.b(d2, w70.R(g4Var, new g4(d5, false, (zf1) P2, 6)), this.q, zf1Var3, null, d3, yfVar, ih1Var3, (intValue3 << 18) & 3670016, 16);
                    break;
                }
            default:
                yf yfVar2 = (yf) obj;
                ih1 ih1Var4 = (ih1) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                yfVar2.getClass();
                if ((intValue4 & 6) == 0) {
                    intValue4 |= (intValue4 & 8) == 0 ? ih1Var4.f(yfVar2) : ih1Var4.h(yfVar2) ? 4 : 2;
                }
                if (!ih1Var4.U(intValue4 & 1, (intValue4 & 19) != 18)) {
                    ih1Var4.X();
                    break;
                } else {
                    String d6 = ho4.d(2131756305, ih1Var4);
                    String d7 = ho4.d(2131756304, ih1Var4);
                    String d8 = ho4.d(2131756309, ih1Var4);
                    String d9 = ho4.d(2131756308, ih1Var4);
                    int i = (intValue4 << 27) & 1879048192;
                    zf1 zf1Var4 = this.p;
                    si1 si1Var2 = this.q;
                    zf1 zf1Var5 = this.r;
                    rm1.a(d6, d8, zf1Var4, si1Var2, zf1Var5, null, d7, d9, zf1Var5, yfVar2, az5.a, ih1Var4, i, 32);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ e12(zf1 zf1Var, si1 si1Var, zf1 zf1Var2, byte b) {
        this.o = b;
        this.p = zf1Var;
        this.q = si1Var;
        this.r = zf1Var2;
    }
}
