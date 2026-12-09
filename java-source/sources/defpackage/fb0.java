package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class fb0 implements rg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ fb0(byte b) {
        this.o = b;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                vy4 vy4Var = (vy4) obj2;
                ih1 ih1Var = (ih1) obj3;
                int intValue = ((Integer) obj4).intValue();
                ((ff) obj).getClass();
                vy4Var.getClass();
                if ((intValue & 48) == 0) {
                    intValue |= (intValue & 64) == 0 ? ih1Var.f(vy4Var) : ih1Var.h(vy4Var) ? 32 : 16;
                }
                if (ih1Var.U(intValue & 1, (intValue & 145) != 144)) {
                    ez4.b(vy4Var.f, th4.c, false, ih1Var, 48, 4);
                } else {
                    ih1Var.X();
                }
                return t45Var;
            case 1:
                si1 si1Var = (si1) obj;
                String str = (String) obj2;
                ih1 ih1Var2 = (ih1) obj3;
                int intValue2 = ((Integer) obj4).intValue();
                si1Var.getClass();
                str.getClass();
                if ((intValue2 & 6) == 0) {
                    i = (ih1Var2.f(si1Var) ? 4 : 2) | intValue2;
                } else {
                    i = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i |= ih1Var2.f(str) ? 32 : 16;
                }
                if (ih1Var2.U(i & 1, (i & 147) != 146)) {
                    d66.a(si1Var, str, null, ih1Var2, i & 126);
                } else {
                    ih1Var2.X();
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                h01 h01Var = (h01) obj;
                float floatValue = ((Float) obj2).floatValue();
                float floatValue2 = ((Float) obj3).floatValue();
                b15 b15Var = (b15) obj4;
                h01Var.getClass();
                b15Var.getClass();
                nz5.c(h01Var, 0L, floatValue2 * 220.0f, ((1.0f - ns0.x(floatValue)) * 0.16f) / 0.5f, b15Var);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                h01 h01Var2 = (h01) obj;
                float floatValue3 = ((Float) obj2).floatValue();
                float floatValue4 = ((Float) obj3).floatValue();
                b15 b15Var2 = (b15) obj4;
                h01Var2.getClass();
                b15Var2.getClass();
                nz5.c(h01Var2, (Float.floatToRawIntBits(Float.intBitsToFloat((int) (h01Var2.d() >> 32))) << 32) | (Float.floatToRawIntBits(0.0f) & 4294967295L), floatValue4 * 220.0f, ((1.0f - ns0.x(floatValue3)) * 0.16f) / 0.5f, b15Var2);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                h01 h01Var3 = (h01) obj;
                float floatValue5 = ((Float) obj4).floatValue();
                h01Var3.getClass();
                h01.Q(h01Var3, b80.b(floatValue5, b80.d), ((qc3) obj2).a, ((rh4) obj3).a, 0.0f, null, 0, 120);
                return t45Var;
            case 5:
                dm3 dm3Var = (dm3) obj2;
                ih1 ih1Var3 = (ih1) obj3;
                int intValue3 = ((Integer) obj4).intValue();
                ((ff) obj).getClass();
                if ((intValue3 & 48) == 0) {
                    intValue3 |= ih1Var3.f(dm3Var) ? 32 : 16;
                }
                if (ih1Var3.U(intValue3 & 1, (intValue3 & 145) != 144)) {
                    d53 d53Var = d53.a;
                    g53 G = u42.G(th4.d(d53Var, 1.0f), 0.0f, 0.0f, 0.0f, rf3.v, 7);
                    boolean h = ih1Var3.h(s31.o);
                    Object P = ih1Var3.P();
                    g70 g70Var = yb0.a;
                    if (h || P == g70Var) {
                        P = new ku2((byte) 28);
                        ih1Var3.m0(P);
                    }
                    g53 b2 = va4.b(G, true, (bg1) P);
                    y80 a = w80.a(x92.b, g70.C, ih1Var3, 48);
                    int hashCode = Long.hashCode(ih1Var3.T);
                    to3 l = ih1Var3.l();
                    g53 U = w70.U(ih1Var3, b2);
                    sb0.d.getClass();
                    ih1Var3.g0();
                    if (ih1Var3.S) {
                        ih1Var3.k(gl2.g0);
                    } else {
                        ih1Var3.p0();
                    }
                    lo4.d(c53.t, ih1Var3, a);
                    lo4.d(c53.s, ih1Var3, l);
                    lo4.d(c53.u, ih1Var3, Integer.valueOf(hashCode));
                    lo4.c(ih1Var3);
                    lo4.d(c53.r, ih1Var3, U);
                    if (dm3Var != null) {
                        ih1Var3.d0(623267267);
                        String str2 = (String) dm3Var.o;
                        iw4 iw4Var = rf3.e;
                        Object P2 = ih1Var3.P();
                        if (P2 == g70Var) {
                            P2 = new ku2((byte) 29);
                            ih1Var3.m0(P2);
                        }
                        nv4.b(str2, va4.b(d53Var, false, (bg1) P2), 0L, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, iw4Var, ih1Var3, 0, 12582912, 130044);
                        String str3 = (String) dm3Var.p;
                        if (str3 == null) {
                            ih1Var3.d0(623519575);
                            ih1Var3.q(false);
                        } else {
                            ih1Var3.d0(623519576);
                            nv4.b(str3, u42.G(d53Var, 0.0f, rf3.w, 0.0f, 0.0f, 13), b80.b(0.8f, b80.d), 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, iw4.a(uo.h, 0L, 0L, null, null, 0L, rf3.d, 0L, null, 0, 16769023), ih1Var3, 432, 0, 130040);
                            ih1Var3.q(false);
                        }
                        ih1Var3.q(false);
                    } else {
                        ih1Var3.d0(623917864);
                        ih1Var3.q(false);
                    }
                    ih1Var3.q(true);
                } else {
                    ih1Var3.X();
                }
                return t45Var;
            default:
                return new rr3((rh0) obj, (Context) obj2, (ba4) obj3, (du2) obj4);
        }
    }
}
