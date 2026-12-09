package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class da5 {
    public static final List a = w70.R(new dm3(ra5.p, 2131756265), new dm3(ra5.q, 2131756262), new dm3(ra5.r, 2131756264), new dm3(ra5.s, 2131756261), new dm3(ra5.t, 2131756266));
    public static final float b = 196.0f;
    public static final float c = 92.0f;
    public static final float d = 12.0f;
    public static final float e = 26.0f;
    public static final float f = 16.0f;
    public static final float g = 40.0f;
    public static final float h = 22.0f;
    public static final float i = 8.0f;
    public static final float j = 40.0f;
    public static final float k = 2.0f;

    public static final void a(si1 si1Var, bg1 bg1Var, zf1 zf1Var, g53 g53Var, yf yfVar, ih1 ih1Var, int i2) {
        si1 si1Var2;
        int i3;
        g53 g53Var2;
        bg1Var.getClass();
        zf1Var.getClass();
        ih1Var.e0(1398815033);
        if ((i2 & 6) == 0) {
            si1Var2 = si1Var;
            i3 = (ih1Var.f(si1Var2) ? 4 : 2) | i2;
        } else {
            si1Var2 = si1Var;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.h(bg1Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.h(zf1Var) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        if ((i2 & 24576) == 0) {
            i4 |= (32768 & i2) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 16384 : 8192;
        }
        if (ih1Var.U(i4 & 1, (i4 & 9363) != 9362)) {
            String d2 = ho4.d(2131756291, ih1Var);
            String d3 = ho4.d(2131756289, ih1Var);
            int i5 = i4 & 112;
            boolean z = i5 == 32;
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (z || P == g70Var) {
                P = new hi(bg1Var, (byte) 13);
                ih1Var.m0(P);
            }
            g4 g4Var = new g4(d3, false, (zf1) P, 6);
            String d4 = ho4.d(2131756290, ih1Var);
            boolean z2 = i5 == 32;
            Object P2 = ih1Var.P();
            if (z2 || P2 == g70Var) {
                P2 = new hi(bg1Var, (byte) 14);
                ih1Var.m0(P2);
            }
            g4 g4Var2 = new g4(d4, false, (zf1) P2, 6);
            String d5 = ho4.d(2131756288, ih1Var);
            boolean z3 = i5 == 32;
            Object P3 = ih1Var.P();
            if (z3 || P3 == g70Var) {
                P3 = new hi(bg1Var, (byte) 15);
                ih1Var.m0(P3);
            }
            List R = w70.R(g4Var, g4Var2, new g4(d5, false, (zf1) P3, 6), new g4(ho4.d(2131756285, ih1Var), false, zf1Var, 4));
            d53 d53Var = d53.a;
            int i6 = i4 << 6;
            b26.b(d2, R, si1Var2, zf1Var, kp0.V(d53Var, "setWallpaper"), null, yfVar, ih1Var, ((i4 << 3) & 7168) | (i6 & 896) | (i6 & 3670016), 32);
            g53Var2 = d53Var;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ya0((Object) si1Var, (Object) bg1Var, (Object) zf1Var, (Object) g53Var2, (Object) yfVar, i2, (byte) 8);
        }
    }

    public static final void b(final ea5 ea5Var, z8 z8Var, bg1 bg1Var, zf1 zf1Var, final bg1 bg1Var2, bg1 bg1Var3, bg1 bg1Var4, bg1 bg1Var5, ih1 ih1Var, int i2) {
        final bg1 bg1Var6;
        int i3;
        final bg1 bg1Var7 = bg1Var3;
        final bg1 bg1Var8 = bg1Var5;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1035612414);
        int i4 = i2 | (ih1Var2.f(ea5Var) ? 4 : 2) | (ih1Var2.f(z8Var) ? 32 : 16) | (ih1Var2.h(bg1Var) ? 256 : 128) | (ih1Var2.h(zf1Var) ? 2048 : 1024) | (ih1Var2.h(bg1Var2) ? 16384 : 8192) | (ih1Var2.h(bg1Var7) ? 131072 : 65536) | (ih1Var2.h(bg1Var4) ? 1048576 : 524288) | (ih1Var2.h(bg1Var8) ? 8388608 : 4194304);
        if (ih1Var2.U(i4 & 1, (4793491 & i4) != 4793490)) {
            boolean z = ea5Var.b;
            d20 d20Var = ea5Var.a;
            if (z) {
                i3 = 2131756248;
            } else {
                z95 z95Var = ea5Var.c;
                i3 = z95Var == z95.o ? 2131756257 : z95Var == z95.p ? 2131756259 : z95Var != null ? 2131756258 : 2131756286;
            }
            float f2 = ml1.a;
            d53 d53Var = d53.a;
            g53 G = u42.G(d53Var, 0.0f, 13.0f, 0.0f, 0.0f, 13);
            float f3 = ip1.a;
            y80 a2 = w80.a(new np(5.0f, true, new kp((byte) 0)), g70.B, ih1Var2, 0);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, G);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z2 = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z2) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, a2);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            int i5 = i3;
            np npVar = new np(d, true, new kp((byte) 0));
            g53 C = u42.C(ef6.c(b33.p(d7.g(th4.d(d53Var, 1.0f), ux5.M(new vn1(e))), ml1.a(ih1Var2).a, e44.c), ef6.b(ih1Var2), false), f);
            u44 a3 = t44.a(npVar, g70.y, ih1Var2, 6);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, C);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, a3);
            lo4.d(eb0Var2, ih1Var2, l2);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U2);
            final byte b2 = 1;
            boolean z3 = !z;
            e(z8Var, z8Var != null && d20Var == null, z3, zf1Var, ih1Var2, ((i4 >> 3) & 14) | (i4 & 7168));
            ih1Var2.d0(-1294006);
            d20.u.getClass();
            ArrayList d2 = za6.d();
            int size = d2.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = d2.get(i6);
                i6++;
                d20 d20Var2 = (d20) obj;
                boolean z4 = d20Var2 == d20Var;
                boolean d3 = ((i4 & 896) == 256) | ih1Var2.d(d20Var2.ordinal());
                Object P = ih1Var2.P();
                if (d3 || P == yb0.a) {
                    P = new qq3((Object) bg1Var, (Object) d20Var2, (byte) 18);
                    ih1Var2.m0(P);
                }
                int i7 = i4;
                boolean z5 = z3;
                ih1 ih1Var3 = ih1Var2;
                c(d20Var2, z4, z5, (zf1) P, th4.m(d53Var, c), ih1Var3, 24576);
                i4 = i7;
                z3 = z5;
                i5 = i5;
                ih1Var2 = ih1Var3;
            }
            ih1 ih1Var4 = ih1Var2;
            final byte b3 = 0;
            ih1Var4.q(false);
            ih1Var4.q(true);
            String d4 = ho4.d(i5, ih1Var4);
            iw4 iw4Var = uo.j;
            long j2 = ml1.a(ih1Var4).b;
            float f4 = ip1.a;
            nv4.b(d4, u42.E(d53Var, 16.0f, 0.0f, 2), j2, 0L, 0L, null, 0L, 0, false, 0, 0, iw4Var, ih1Var4, 0, 0, 131064);
            ih1Var4.q(true);
            vl1.d(null, null, ho4.d(2131756254, ih1Var4), 0.0f, d7.I(-89635418, new pg1() { // from class: ca5
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    byte b4 = b3;
                    t45 t45Var = t45.a;
                    ea5 ea5Var2 = ea5Var;
                    switch (b4) {
                        case u42.s /* 0 */:
                            ih1 ih1Var5 = (ih1) obj2;
                            int intValue = ((Integer) obj3).intValue();
                            if (ih1Var5.U(intValue & 1, (intValue & 3) != 2)) {
                                vl1.f(ho4.d(2131756253, ih1Var5), ea5Var2.d, bg1Var2, null, false, null, ih1Var5, 0, 56);
                                break;
                            } else {
                                ih1Var5.X();
                                break;
                            }
                        case 1:
                            ih1 ih1Var6 = (ih1) obj2;
                            int intValue2 = ((Integer) obj3).intValue();
                            if (ih1Var6.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                                vl1.f(ho4.d(2131756250, ih1Var6), ea5Var2.f, bg1Var2, null, false, null, ih1Var6, 0, 56);
                                break;
                            } else {
                                ih1Var6.X();
                                break;
                            }
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            ih1 ih1Var7 = (ih1) obj2;
                            int intValue3 = ((Integer) obj3).intValue();
                            if (ih1Var7.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                                vl1.f(ho4.d(2131756255, ih1Var7), ea5Var2.h, bg1Var2, null, false, null, ih1Var7, 0, 56);
                                break;
                            } else {
                                ih1Var7.X();
                                break;
                            }
                        default:
                            ih1 ih1Var8 = (ih1) obj2;
                            int intValue4 = ((Integer) obj3).intValue();
                            if (ih1Var8.U(intValue4 & 1, (intValue4 & 3) != 2)) {
                                for (dm3 dm3Var : da5.a) {
                                    ra5 ra5Var = (ra5) dm3Var.o;
                                    String d5 = ho4.d(((Number) dm3Var.p).intValue(), ih1Var8);
                                    boolean z6 = ea5Var2.e == ra5Var;
                                    bg1 bg1Var9 = bg1Var2;
                                    boolean f5 = ih1Var8.f(bg1Var9) | ih1Var8.d(ra5Var.ordinal());
                                    Object P2 = ih1Var8.P();
                                    if (f5 || P2 == yb0.a) {
                                        P2 = new qq3(bg1Var9, ra5Var, (byte) 17);
                                        ih1Var8.m0(P2);
                                    }
                                    vl1.b(d5, z6, (zf1) P2, null, null, ih1Var8, 0, 24);
                                }
                                break;
                            } else {
                                ih1Var8.X();
                                break;
                            }
                            break;
                    }
                    return t45Var;
                }
            }, ih1Var4), ih1Var4, 24576, 11);
            bg1Var6 = bg1Var4;
            vl1.d(null, null, ho4.d(ea5Var.g ? 2131756252 : 2131756251, ih1Var4), 0.0f, d7.I(1457879247, new pg1() { // from class: ca5
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    byte b4 = b2;
                    t45 t45Var = t45.a;
                    ea5 ea5Var2 = ea5Var;
                    switch (b4) {
                        case u42.s /* 0 */:
                            ih1 ih1Var5 = (ih1) obj2;
                            int intValue = ((Integer) obj3).intValue();
                            if (ih1Var5.U(intValue & 1, (intValue & 3) != 2)) {
                                vl1.f(ho4.d(2131756253, ih1Var5), ea5Var2.d, bg1Var6, null, false, null, ih1Var5, 0, 56);
                                break;
                            } else {
                                ih1Var5.X();
                                break;
                            }
                        case 1:
                            ih1 ih1Var6 = (ih1) obj2;
                            int intValue2 = ((Integer) obj3).intValue();
                            if (ih1Var6.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                                vl1.f(ho4.d(2131756250, ih1Var6), ea5Var2.f, bg1Var6, null, false, null, ih1Var6, 0, 56);
                                break;
                            } else {
                                ih1Var6.X();
                                break;
                            }
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            ih1 ih1Var7 = (ih1) obj2;
                            int intValue3 = ((Integer) obj3).intValue();
                            if (ih1Var7.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                                vl1.f(ho4.d(2131756255, ih1Var7), ea5Var2.h, bg1Var6, null, false, null, ih1Var7, 0, 56);
                                break;
                            } else {
                                ih1Var7.X();
                                break;
                            }
                        default:
                            ih1 ih1Var8 = (ih1) obj2;
                            int intValue4 = ((Integer) obj3).intValue();
                            if (ih1Var8.U(intValue4 & 1, (intValue4 & 3) != 2)) {
                                for (dm3 dm3Var : da5.a) {
                                    ra5 ra5Var = (ra5) dm3Var.o;
                                    String d5 = ho4.d(((Number) dm3Var.p).intValue(), ih1Var8);
                                    boolean z6 = ea5Var2.e == ra5Var;
                                    bg1 bg1Var9 = bg1Var6;
                                    boolean f5 = ih1Var8.f(bg1Var9) | ih1Var8.d(ra5Var.ordinal());
                                    Object P2 = ih1Var8.P();
                                    if (f5 || P2 == yb0.a) {
                                        P2 = new qq3(bg1Var9, ra5Var, (byte) 17);
                                        ih1Var8.m0(P2);
                                    }
                                    vl1.b(d5, z6, (zf1) P2, null, null, ih1Var8, 0, 24);
                                }
                                break;
                            } else {
                                ih1Var8.X();
                                break;
                            }
                            break;
                    }
                    return t45Var;
                }
            }, ih1Var4), ih1Var4, 24576, 11);
            bg1Var8 = bg1Var5;
            final byte b4 = 2;
            vl1.d(null, null, ho4.d(2131756256, ih1Var4), 0.0f, d7.I(773648942, new pg1() { // from class: ca5
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    byte b42 = b4;
                    t45 t45Var = t45.a;
                    ea5 ea5Var2 = ea5Var;
                    switch (b42) {
                        case u42.s /* 0 */:
                            ih1 ih1Var5 = (ih1) obj2;
                            int intValue = ((Integer) obj3).intValue();
                            if (ih1Var5.U(intValue & 1, (intValue & 3) != 2)) {
                                vl1.f(ho4.d(2131756253, ih1Var5), ea5Var2.d, bg1Var8, null, false, null, ih1Var5, 0, 56);
                                break;
                            } else {
                                ih1Var5.X();
                                break;
                            }
                        case 1:
                            ih1 ih1Var6 = (ih1) obj2;
                            int intValue2 = ((Integer) obj3).intValue();
                            if (ih1Var6.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                                vl1.f(ho4.d(2131756250, ih1Var6), ea5Var2.f, bg1Var8, null, false, null, ih1Var6, 0, 56);
                                break;
                            } else {
                                ih1Var6.X();
                                break;
                            }
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            ih1 ih1Var7 = (ih1) obj2;
                            int intValue3 = ((Integer) obj3).intValue();
                            if (ih1Var7.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                                vl1.f(ho4.d(2131756255, ih1Var7), ea5Var2.h, bg1Var8, null, false, null, ih1Var7, 0, 56);
                                break;
                            } else {
                                ih1Var7.X();
                                break;
                            }
                        default:
                            ih1 ih1Var8 = (ih1) obj2;
                            int intValue4 = ((Integer) obj3).intValue();
                            if (ih1Var8.U(intValue4 & 1, (intValue4 & 3) != 2)) {
                                for (dm3 dm3Var : da5.a) {
                                    ra5 ra5Var = (ra5) dm3Var.o;
                                    String d5 = ho4.d(((Number) dm3Var.p).intValue(), ih1Var8);
                                    boolean z6 = ea5Var2.e == ra5Var;
                                    bg1 bg1Var9 = bg1Var8;
                                    boolean f5 = ih1Var8.f(bg1Var9) | ih1Var8.d(ra5Var.ordinal());
                                    Object P2 = ih1Var8.P();
                                    if (f5 || P2 == yb0.a) {
                                        P2 = new qq3(bg1Var9, ra5Var, (byte) 17);
                                        ih1Var8.m0(P2);
                                    }
                                    vl1.b(d5, z6, (zf1) P2, null, null, ih1Var8, 0, 24);
                                }
                                break;
                            } else {
                                ih1Var8.X();
                                break;
                            }
                            break;
                    }
                    return t45Var;
                }
            }, ih1Var4), ih1Var4, 24576, 11);
            final byte b5 = 3;
            bg1Var7 = bg1Var3;
            vl1.d(null, ho4.d(2131756260, ih1Var4), ho4.d(2131756263, ih1Var4), 0.0f, d7.I(89418637, new pg1() { // from class: ca5
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    byte b42 = b5;
                    t45 t45Var = t45.a;
                    ea5 ea5Var2 = ea5Var;
                    switch (b42) {
                        case u42.s /* 0 */:
                            ih1 ih1Var5 = (ih1) obj2;
                            int intValue = ((Integer) obj3).intValue();
                            if (ih1Var5.U(intValue & 1, (intValue & 3) != 2)) {
                                vl1.f(ho4.d(2131756253, ih1Var5), ea5Var2.d, bg1Var7, null, false, null, ih1Var5, 0, 56);
                                break;
                            } else {
                                ih1Var5.X();
                                break;
                            }
                        case 1:
                            ih1 ih1Var6 = (ih1) obj2;
                            int intValue2 = ((Integer) obj3).intValue();
                            if (ih1Var6.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                                vl1.f(ho4.d(2131756250, ih1Var6), ea5Var2.f, bg1Var7, null, false, null, ih1Var6, 0, 56);
                                break;
                            } else {
                                ih1Var6.X();
                                break;
                            }
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            ih1 ih1Var7 = (ih1) obj2;
                            int intValue3 = ((Integer) obj3).intValue();
                            if (ih1Var7.U(intValue3 & 1, (intValue3 & 3) != 2)) {
                                vl1.f(ho4.d(2131756255, ih1Var7), ea5Var2.h, bg1Var7, null, false, null, ih1Var7, 0, 56);
                                break;
                            } else {
                                ih1Var7.X();
                                break;
                            }
                        default:
                            ih1 ih1Var8 = (ih1) obj2;
                            int intValue4 = ((Integer) obj3).intValue();
                            if (ih1Var8.U(intValue4 & 1, (intValue4 & 3) != 2)) {
                                for (dm3 dm3Var : da5.a) {
                                    ra5 ra5Var = (ra5) dm3Var.o;
                                    String d5 = ho4.d(((Number) dm3Var.p).intValue(), ih1Var8);
                                    boolean z6 = ea5Var2.e == ra5Var;
                                    bg1 bg1Var9 = bg1Var7;
                                    boolean f5 = ih1Var8.f(bg1Var9) | ih1Var8.d(ra5Var.ordinal());
                                    Object P2 = ih1Var8.P();
                                    if (f5 || P2 == yb0.a) {
                                        P2 = new qq3(bg1Var9, ra5Var, (byte) 17);
                                        ih1Var8.m0(P2);
                                    }
                                    vl1.b(d5, z6, (zf1) P2, null, null, ih1Var8, 0, 24);
                                }
                                break;
                            } else {
                                ih1Var8.X();
                                break;
                            }
                            break;
                    }
                    return t45Var;
                }
            }, ih1Var4), ih1Var4, 24576, 9);
        } else {
            bg1Var6 = bg1Var4;
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new uj1(ea5Var, z8Var, bg1Var, zf1Var, bg1Var2, bg1Var7, bg1Var6, bg1Var8, i2);
        }
    }

    public static final void c(d20 d20Var, boolean z, boolean z2, zf1 zf1Var, g53 g53Var, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        String str;
        boolean z3;
        ih1Var.e0(2018455625);
        int i3 = i2 | (ih1Var.d(d20Var.ordinal()) ? 4 : 2) | (ih1Var.g(z) ? 32 : 16) | (ih1Var.g(z2) ? 256 : 128) | (ih1Var.h(zf1Var) ? 2048 : 1024);
        if (ih1Var.U(i3 & 1, (i3 & 9363) != 9362)) {
            float f2 = ip1.a;
            pf4 M = ux5.M(new vn1(12.0f));
            String d2 = ho4.d(d20Var.o, ih1Var);
            String d3 = ho4.d(2131756249, ih1Var);
            y80 a2 = w80.a(x92.b, g70.C, ih1Var, 48);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, g53Var);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z4 = ih1Var.S;
            zf1 zf1Var2 = gl2.g0;
            if (z4) {
                ih1Var.k(zf1Var2);
            } else {
                ih1Var.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var, a2);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var, valueOf);
            lo4.c(ih1Var);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var, U);
            g53 g53Var2 = d53.a;
            g53 g2 = d7.g(th4.e(th4.d(g53Var2, 1.0f), b), M);
            if (z) {
                ih1Var.d0(-949241781);
                str = d3;
                g53Var2 = zo6.a(g53Var2, k, ((b80) ih1Var.j(vd0.a)).a, M);
                z3 = false;
            } else {
                str = d3;
                z3 = false;
                ih1Var.d0(-949239845);
            }
            ih1Var.q(z3);
            String str2 = str;
            g53 p = e44.p(g2.f(g53Var2), z2, null, new t34(3), zf1Var, 10);
            boolean f3 = ((i3 & 112) == 32) | ih1Var.f(d2) | ih1Var.f(str2);
            Object P = ih1Var.P();
            if (f3 || P == yb0.a) {
                P = new ok3(z, d2, str2, (byte) 2);
                ih1Var.m0(P);
            }
            g53 b2 = va4.b(p, false, (bg1) P);
            i33 c2 = wz.c(g70.p, false);
            int hashCode2 = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, b2);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(zf1Var2);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var, ih1Var, c2);
            lo4.d(eb0Var2, ih1Var, l2);
            ru3.u(hashCode2, ih1Var, eb0Var3, ih1Var);
            lo4.d(eb0Var4, ih1Var, U2);
            e20.a(d20Var, th4.c, ih1Var, (i3 & 14) | 48);
            ih1Var.q(true);
            nv4.b(d2, null, 0L, 0L, 0L, null, 0L, 0, false, 1, 0, uo.k, ih1Var, 0, 24576, 114686);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new zv1(d20Var, z, z2, zf1Var, g53Var, i2);
        }
    }

    public static final void d(final ea5 ea5Var, final bg1 bg1Var, final zf1 zf1Var, final bg1 bg1Var2, g53 g53Var, final z8 z8Var, final bg1 bg1Var3, final bg1 bg1Var4, final bg1 bg1Var5, ih1 ih1Var, int i2) {
        g53 g53Var2;
        bg1Var.getClass();
        zf1Var.getClass();
        bg1Var2.getClass();
        ih1Var.e0(-129392445);
        int i3 = i2 | (ih1Var.f(ea5Var) ? 4 : 2) | (ih1Var.h(zf1Var) ? 256 : 128) | (ih1Var.h(bg1Var2) ? 2048 : 1024) | 24576 | (ih1Var.f(z8Var) ? 131072 : 65536) | (ih1Var.h(bg1Var3) ? 1048576 : 524288) | (ih1Var.h(bg1Var4) ? 8388608 : 4194304) | (ih1Var.h(bg1Var5) ? 67108864 : 33554432);
        if (ih1Var.U(i3 & 1, (38347923 & i3) != 38347922)) {
            final String d2 = ho4.d(2131756292, ih1Var);
            final d84 b2 = ef6.b(ih1Var);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = ux5.x(Boolean.FALSE);
                ih1Var.m0(P);
            }
            w83 w83Var = (w83) P;
            tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
            float f2 = ik.e;
            float D = tu0Var.D(41.0f);
            boolean f3 = ih1Var.f(b2) | ih1Var.c(D);
            Object P2 = ih1Var.P();
            if (f3 || P2 == obj) {
                Object qe4Var = new qe4(b2, D, w83Var, null, (byte) 1);
                ih1Var.m0(qe4Var);
                P2 = qe4Var;
            }
            kp0.n((pg1) P2, ih1Var, b2);
            Object P3 = ih1Var.P();
            if (P3 == obj) {
                P3 = mj4.b(new b84(b2, (byte) 4));
                ih1Var.m0(P3);
            }
            boolean booleanValue = ((Boolean) w83Var.getValue()).booleanValue();
            d53 d53Var = d53.a;
            ik.a(d2, booleanValue, null, kp0.V(d53Var, "wallpaperStudio"), ((Boolean) ((hn4) P3).getValue()).booleanValue(), d7.I(185461861, new pg1() { // from class: ba5
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ih1 ih1Var2 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    if (ih1Var2.U(intValue & 1, (intValue & 3) != 2)) {
                        g53 c2 = ef6.c(th4.c, d84.this, true);
                        float f4 = ik.e;
                        c2.getClass();
                        g53 e0 = or4.e0(c2);
                        float f5 = ik.h + ik.t;
                        float f6 = ik.i;
                        g53 G = u42.G(e0, f6, f5, f6, 0.0f, 8);
                        float f7 = ip1.a;
                        g53 G2 = u42.G(G, 0.0f, 5.0f, 0.0f, da5.j, 5);
                        y80 a2 = w80.a(new np(22.0f, true, new kp((byte) 0)), g70.B, ih1Var2, 0);
                        int hashCode = Long.hashCode(ih1Var2.T);
                        to3 l = ih1Var2.l();
                        g53 U = w70.U(ih1Var2, G2);
                        sb0.d.getClass();
                        ih1Var2.g0();
                        if (ih1Var2.S) {
                            ih1Var2.k(gl2.g0);
                        } else {
                            ih1Var2.p0();
                        }
                        lo4.d(c53.t, ih1Var2, a2);
                        lo4.d(c53.s, ih1Var2, l);
                        lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
                        lo4.c(ih1Var2);
                        lo4.d(c53.r, ih1Var2, U);
                        ik.b(d2, null, ih1Var2, 0);
                        da5.b(ea5Var, z8Var, bg1Var, zf1Var, bg1Var2, bg1Var3, bg1Var4, bg1Var5, ih1Var2, 0);
                        ih1Var2.q(true);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, 196992);
            g53Var2 = d53Var;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new q01(ea5Var, bg1Var, zf1Var, bg1Var2, g53Var2, z8Var, bg1Var3, bg1Var4, bg1Var5, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r5v21, types: [ih1] */
    public static final void e(z8 z8Var, boolean z, boolean z2, zf1 zf1Var, ih1 ih1Var, int i2) {
        int i3;
        ih1 ih1Var2;
        boolean z3;
        g53 g53Var;
        boolean z4;
        Object lbVar;
        eb0 eb0Var;
        eb0 eb0Var2;
        ?? r13;
        sf2 sf2Var;
        eb0 eb0Var3;
        eb0 eb0Var4;
        String str;
        String str2;
        sf2 sf2Var2;
        boolean z5;
        ih1 ih1Var3;
        ih1Var.e0(-5505625);
        if ((i2 & 6) == 0) {
            i3 = i2 | ((i2 & 8) == 0 ? ih1Var.f(z8Var) : ih1Var.h(z8Var) ? 4 : 2);
        } else {
            i3 = i2;
        }
        int i4 = i3 | (ih1Var.g(z) ? 32 : 16) | (ih1Var.g(z2) ? 256 : 128) | (ih1Var.h(zf1Var) ? 2048 : 1024);
        if (ih1Var.U(i4 & 1, (i4 & 1171) != 1170)) {
            float f2 = ip1.a;
            pf4 M = ux5.M(new vn1(12.0f));
            String d2 = ho4.d(2131756293, ih1Var);
            String d3 = ho4.d(2131756284, ih1Var);
            String d4 = ho4.d(2131756249, ih1Var);
            float H = x92.H(((o80) ih1Var.j(p80.a)).n);
            ri1 ri1Var = ri1.q;
            boolean z6 = ((H > 0.5f ? 1 : (H == 0.5f ? 0 : -1)) < 0 ? ri1Var : ri1.p) == ri1Var;
            float f3 = c;
            d53 d53Var = d53.a;
            g53 m = th4.m(d53Var, f3);
            fy fyVar = g70.C;
            y80 a2 = w80.a(x92.b, fyVar, ih1Var, 48);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, m);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z7 = ih1Var.S;
            sf2 sf2Var3 = gl2.g0;
            if (z7) {
                ih1Var.k(sf2Var3);
            } else {
                ih1Var.p0();
            }
            eb0 eb0Var5 = c53.t;
            lo4.d(eb0Var5, ih1Var, a2);
            eb0 eb0Var6 = c53.s;
            lo4.d(eb0Var6, ih1Var, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var7 = c53.u;
            lo4.d(eb0Var7, ih1Var, valueOf);
            lo4.c(ih1Var);
            eb0 eb0Var8 = c53.r;
            lo4.d(eb0Var8, ih1Var, U);
            g53 p = b33.p(d7.g(th4.e(th4.d(d53Var, 1.0f), b), M), z6 ? ro.s : ro.r, e44.c);
            if (z) {
                ih1Var.d0(1509833353);
                g53Var = zo6.a(d53Var, k, ((b80) ih1Var.j(vd0.a)).a, M);
                z3 = 0;
                ih1Var.q(false);
            } else {
                z3 = 0;
                ih1Var.d0(1509835289);
                ih1Var.q(false);
                g53Var = d53Var;
            }
            boolean z8 = z6;
            g53 p2 = e44.p(p.f(g53Var), z2, null, new t34(z3), zf1Var, 10);
            boolean f4 = ((i4 & 112) == 32 ? true : z3) | ih1Var.f(d2) | ih1Var.f(d4) | ih1Var.f(d3);
            Object P = ih1Var.P();
            if (f4 || P == yb0.a) {
                z4 = z8;
                eb0Var = eb0Var5;
                eb0Var2 = eb0Var7;
                r13 = z3;
                sf2Var = sf2Var3;
                eb0Var3 = eb0Var6;
                eb0Var4 = eb0Var8;
                lbVar = new lb((byte) 5, (Object) d2, (Object) d4, (Object) d3, z);
                str = d2;
                str2 = d3;
                ih1Var.m0(lbVar);
            } else {
                str2 = d3;
                z4 = z8;
                r13 = z3;
                eb0Var = eb0Var5;
                eb0Var2 = eb0Var7;
                lbVar = P;
                sf2Var = sf2Var3;
                eb0Var3 = eb0Var6;
                eb0Var4 = eb0Var8;
                str = d2;
            }
            g53 V = kp0.V(va4.b(p2, r13, (bg1) lbVar), "studioYourPhoto");
            hy hyVar = g70.t;
            i33 c2 = wz.c(hyVar, r13);
            int hashCode2 = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, V);
            ih1Var.g0();
            if (ih1Var.S) {
                sf2Var2 = sf2Var;
                ih1Var.k(sf2Var2);
            } else {
                sf2Var2 = sf2Var;
                ih1Var.p0();
            }
            lo4.d(eb0Var, ih1Var, c2);
            lo4.d(eb0Var3, ih1Var, l2);
            ru3.u(hashCode2, ih1Var, eb0Var2, ih1Var);
            lo4.d(eb0Var4, ih1Var, U2);
            if (z8Var != null) {
                ih1Var.d0(1829943336);
                ?? r5 = ih1Var;
                o35.e(z8Var, th4.c, ae0.a, 0.0f, null, r5, (i4 & 14) | 25008, 232);
                r5.q(r13);
                z5 = true;
                ih1Var3 = r5;
            } else {
                ih1Var.d0(1830208169);
                y80 a3 = w80.a(new np(i, true, new kp(r13)), fyVar, ih1Var, 54);
                int hashCode3 = Long.hashCode(ih1Var.T);
                to3 l3 = ih1Var.l();
                g53 U3 = w70.U(ih1Var, d53Var);
                ih1Var.g0();
                if (ih1Var.S) {
                    ih1Var.k(sf2Var2);
                } else {
                    ih1Var.p0();
                }
                lo4.d(eb0Var, ih1Var, a3);
                lo4.d(eb0Var3, ih1Var, l3);
                ru3.u(hashCode3, ih1Var, eb0Var2, ih1Var);
                lo4.d(eb0Var4, ih1Var, U3);
                g53 p3 = b33.p(th4.k(d53Var, g), tw4.b(z4, ih1Var), q44.a);
                i33 c3 = wz.c(hyVar, r13);
                int hashCode4 = Long.hashCode(ih1Var.T);
                to3 l4 = ih1Var.l();
                g53 U4 = w70.U(ih1Var, p3);
                ih1Var.g0();
                if (ih1Var.S) {
                    ih1Var.k(sf2Var2);
                } else {
                    ih1Var.p0();
                }
                lo4.d(eb0Var, ih1Var, c3);
                lo4.d(eb0Var3, ih1Var, l4);
                ru3.u(hashCode4, ih1Var, eb0Var2, ih1Var);
                lo4.d(eb0Var4, ih1Var, U4);
                r32.a(uf2.l(), null, th4.k(d53Var, h), b80.d, ih1Var, 3504, 0);
                ih1Var.q(true);
                nv4.b(str2, null, 0L, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, iw4.a(uo.j, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var, 0, 0, 130046);
                ih1 ih1Var4 = ih1Var;
                z5 = true;
                ih1Var4.q(true);
                ih1Var4.q(false);
                ih1Var3 = ih1Var4;
            }
            ih1Var3.q(z5);
            nv4.b(str, null, 0L, 0L, 0L, null, 0L, 0, false, 1, 0, uo.k, ih1Var, 0, 24576, 114686);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new yi3(z8Var, z, z2, zf1Var, i2);
        }
    }
}
