package defpackage;

import com.siddastic.launcher.HomeActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qi1 implements rg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ qi1(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj5 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                si1 si1Var = (si1) obj5;
                g4 g4Var = (g4) obj;
                g53 g53Var = (g53) obj2;
                ih1 ih1Var = (ih1) obj3;
                int intValue = ((Integer) obj4).intValue();
                g4Var.getClass();
                g53Var.getClass();
                if ((intValue & 6) == 0) {
                    i = (ih1Var.f(g4Var) ? 4 : 2) | intValue;
                } else {
                    i = intValue;
                }
                if ((intValue & 48) == 0) {
                    i |= ih1Var.f(g53Var) ? 32 : 16;
                }
                if (!ih1Var.U(i & 1, (i & 147) != 146)) {
                    ih1Var.X();
                    break;
                } else {
                    zf1 zf1Var = g4Var.d;
                    float f = ip1.a;
                    hj1.a(zf1Var, si1Var, th4.e(g53Var, 48.0f), false, vi1.q, null, null, d7.I(405516831, new fr1(g4Var, (byte) 5), ih1Var), ih1Var, 12607488, 104);
                    break;
                }
            case 1:
                HomeActivity homeActivity = (HomeActivity) obj5;
                vy3 vy3Var = (vy3) obj;
                qb2 qb2Var = (qb2) obj2;
                ih1 ih1Var2 = (ih1) obj3;
                int intValue2 = ((Integer) obj4).intValue();
                int i4 = HomeActivity.J0;
                vy3Var.getClass();
                qb2Var.getClass();
                if ((intValue2 & 6) == 0) {
                    i2 = (ih1Var2.f(vy3Var) ? 4 : 2) | intValue2;
                } else {
                    i2 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    i2 |= ih1Var2.d(qb2Var.ordinal()) ? 32 : 16;
                }
                if (!ih1Var2.U(i2 & 1, (i2 & 147) != 146)) {
                    ih1Var2.X();
                    break;
                } else {
                    Object P = ih1Var2.P();
                    g70 g70Var = yb0.a;
                    if (P == g70Var) {
                        P = Long.valueOf(System.currentTimeMillis());
                        ih1Var2.m0(P);
                    }
                    long longValue = ((Number) P).longValue();
                    int ordinal = qb2Var.ordinal();
                    ra2 ra2Var = null;
                    if (ordinal != 0) {
                        if (ordinal == 1) {
                            String packageName = homeActivity.getPackageName();
                            packageName.getClass();
                            ra2Var = new pa2(packageName, null, qy1.f, true, 0, false);
                        } else if (ordinal == 2) {
                            ra2Var = new qa2(qy1.g, longValue + 300000);
                        } else if (ordinal != 3) {
                            g24.c();
                            break;
                        } else {
                            ra2Var = new na2(qy1.g, Long.valueOf(longValue - 42000));
                        }
                    }
                    Object P2 = ih1Var2.P();
                    if (P2 == g70Var) {
                        P2 = new jq1((byte) 4);
                        ih1Var2.m0(P2);
                    }
                    bg1 bg1Var = (bg1) P2;
                    Object P3 = ih1Var2.P();
                    if (P3 == g70Var) {
                        P3 = new uv0((byte) 23);
                        ih1Var2.m0(P3);
                    }
                    eb2.d(vy3Var, ra2Var, bg1Var, (zf1) P3, null, null, null, false, null, false, null, ih1Var2, (i2 & 14) | 3456, 2032);
                    break;
                }
            default:
                s32 s32Var = (s32) obj5;
                bk bkVar = (bk) obj;
                ey0 ey0Var = (ey0) obj2;
                ih1 ih1Var3 = (ih1) obj3;
                int intValue3 = ((Integer) obj4).intValue();
                bkVar.getClass();
                if ((intValue3 & 6) == 0) {
                    i3 = (ih1Var3.f(bkVar) ? 4 : 2) | intValue3;
                } else {
                    i3 = intValue3;
                }
                if ((intValue3 & 48) == 0) {
                    i3 |= ih1Var3.c(ey0Var.o) ? 32 : 16;
                }
                if (!ih1Var3.U(i3 & 1, (i3 & 147) != 146)) {
                    ih1Var3.X();
                    break;
                } else {
                    rk.a(bkVar, s32Var, null, ey0Var.o, false, ih1Var3, (i3 & 14) | ((i3 << 6) & 7168), 20);
                    break;
                }
        }
        return t45Var;
    }
}
