package defpackage;

import android.content.Context;
import android.view.View;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class mj {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;

    static {
        float f = ip1.a;
        a = (12.0f * 2.0f) + 48.0f;
        b = 4.0f;
        c = 8.0f;
        d = 24.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(defpackage.bk r33, defpackage.fw3 r34, boolean r35, defpackage.s32 r36, defpackage.pg1 r37, defpackage.pg1 r38, defpackage.g53 r39, defpackage.ih1 r40, int r41, int r42) {
        /*
            Method dump skipped, instructions count: 603
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj.a(bk, fw3, boolean, s32, pg1, pg1, g53, ih1, int, int):void");
    }

    public static final void b(final s01 s01Var, final si1 si1Var, final s32 s32Var, final bg1 bg1Var, final bg1 bg1Var2, final pg1 pg1Var, final pg1 pg1Var2, final bg1 bg1Var3, g53 g53Var, final zf1 zf1Var, final bg1 bg1Var4, final bg1 bg1Var5, final bg1 bg1Var6, final bg1 bg1Var7, final bg1 bg1Var8, final pg1 pg1Var3, final boolean z, final bg1 bg1Var9, final gn gnVar, final o01 o01Var, final boolean z2, final bg1 bg1Var10, final boolean z3, ih1 ih1Var, final int i, final int i2) {
        int i3;
        int i4;
        ih1 ih1Var2;
        g53 g53Var2;
        qc1 qc1Var;
        Object obj;
        w83 w83Var;
        o01 o01Var2;
        int i5;
        boolean z4;
        boolean z5;
        i52 i52Var;
        xn1 vn1Var;
        s01Var.getClass();
        s32Var.getClass();
        bg1Var.getClass();
        bg1Var2.getClass();
        pg1Var.getClass();
        pg1Var2.getClass();
        bg1Var3.getClass();
        ih1Var.e0(1233881369);
        if ((i & 6) == 0) {
            i3 = (ih1Var.f(s01Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ih1Var.f(si1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ih1Var.f(s32Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ih1Var.h(bg1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= ih1Var.h(bg1Var2) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= ih1Var.h(pg1Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= ih1Var.h(pg1Var2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= ih1Var.h(bg1Var3) ? 8388608 : 4194304;
        }
        int i6 = i3 | 100663296;
        if ((i & 805306368) == 0) {
            i6 |= ih1Var.h(zf1Var) ? 536870912 : 268435456;
        }
        int i7 = i6;
        if ((i2 & 6) == 0) {
            i4 = i2 | (ih1Var.h(bg1Var4) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ih1Var.h(bg1Var5) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ih1Var.h(bg1Var6) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ih1Var.h(bg1Var7) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= ih1Var.h(bg1Var8) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= ih1Var.h(pg1Var3) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= ih1Var.g(z) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= ih1Var.h(bg1Var9) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= ih1Var.f(gnVar) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= ih1Var.f(o01Var) ? 536870912 : 268435456;
        }
        int i8 = '0' | (ih1Var.g(z2) ? (char) 4 : (char) 2) | (ih1Var.g(z3) ? 256 : 128);
        if (ih1Var.U(i7 & 1, ((i7 & 306783379) == 306783378 && (i4 & 306783379) == 306783378 && (i8 & 147) == 146) ? false : true)) {
            Object P = ih1Var.P();
            Object obj2 = yb0.a;
            if (P == obj2) {
                P = new qc1();
                ih1Var.m0(P);
            }
            qc1 qc1Var2 = (qc1) P;
            View view = (View) ih1Var.j(e7.f);
            boolean f = ih1Var.f(view);
            Object P2 = ih1Var.P();
            if (f || P2 == obj2) {
                P2 = new i52(view);
                ih1Var.m0(P2);
            }
            i52 i52Var2 = (i52) P2;
            boolean h = ih1Var.h(i52Var2);
            Object P3 = ih1Var.P();
            if (h || P3 == obj2) {
                P3 = new iz1(i52Var2, (byte) 3);
                ih1Var.m0(P3);
            }
            kp0.i(i52Var2, (bg1) P3, ih1Var);
            Object P4 = ih1Var.P();
            if (P4 == obj2) {
                P4 = ux5.x(Boolean.valueOf(o01Var == null));
                ih1Var.m0(P4);
            }
            w83 w83Var2 = (w83) P4;
            if (o01Var == null || !z2 || z3) {
                qc1Var = qc1Var2;
                obj = obj2;
                w83Var = w83Var2;
                o01Var2 = o01Var;
                i5 = i8;
                z4 = false;
                z5 = true;
                i52Var = i52Var2;
                ih1Var.d0(-2063224695);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-2063943523);
                boolean h2 = ((i4 & 1879048192) == 536870912) | ih1Var.h(i52Var2);
                Object P5 = ih1Var.P();
                if (h2 || P5 == obj2) {
                    w83Var = w83Var2;
                    i52Var = i52Var2;
                    qc1Var = qc1Var2;
                    obj = obj2;
                    o01Var2 = o01Var;
                    i5 = i8;
                    z4 = false;
                    z5 = true;
                    Object o9Var = new o9(o01Var2, i52Var, qc1Var, w83Var, null, (byte) 1);
                    ih1Var.m0(o9Var);
                    P5 = o9Var;
                } else {
                    qc1Var = qc1Var2;
                    obj = obj2;
                    w83Var = w83Var2;
                    o01Var2 = o01Var;
                    i5 = i8;
                    z4 = false;
                    z5 = true;
                    i52Var = i52Var2;
                }
                kp0.n((pg1) P5, ih1Var, o01Var2);
                ih1Var.q(z4);
            }
            Boolean valueOf = Boolean.valueOf(z3);
            boolean h3 = ih1Var.h(i52Var) | ((i5 & 896) == 256 ? z5 : z4);
            Object P6 = ih1Var.P();
            if (h3 || P6 == obj) {
                P6 = new ej(z3, i52Var, (ne0) null);
                ih1Var.m0(P6);
            }
            kp0.n((pg1) P6, ih1Var, valueOf);
            c81 c81Var = th4.c;
            d53 d53Var = d53.a;
            g53 f2 = c81Var.f(o01Var2 != null ? e44.O(d53Var, o01Var2.f, null) : d53Var);
            Object P7 = ih1Var.P();
            if (P7 == obj) {
                P7 = fj.b;
                ih1Var.m0(P7);
            }
            g53 a2 = tq4.a(f2, t45.a, (PointerInputEventHandler) P7);
            i33 c2 = wz.c(g70.p, z4);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, a2);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c2);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            float i9 = rm1.i(6, 0, ih1Var);
            if (ey0.a(i9, 0.0f) > 0) {
                vn1Var = new wn1(i9);
            } else {
                float f3 = ip1.a;
                vn1Var = new vn1(28.0f);
            }
            final o01 o01Var3 = o01Var2;
            g53Var2 = d53Var;
            final w83 w83Var3 = w83Var;
            final qc1 qc1Var3 = qc1Var;
            d7.b(si1Var, c81Var, vn1Var, b33.Z(ih1Var), null, null, b33.d0(ih1Var), null, d7.I(-792623780, new qg1() { // from class: bj
                @Override // defpackage.qg1
                public final Object e(Object obj3, Object obj4, Object obj5) {
                    String str;
                    sf2 sf2Var;
                    g53 g53Var3;
                    boolean z6;
                    boolean z7;
                    bj bjVar;
                    ih1 ih1Var3 = (ih1) obj4;
                    int intValue = ((Integer) obj5).intValue();
                    ((a00) obj3).getClass();
                    if (ih1Var3.U(intValue & 1, (intValue & 17) != 16)) {
                        g53 n = th4.n(th4.r(u42.G(or4.Z(th4.c), 16.0f, 12.0f, 16.0f, 0.0f, 8), 3), 0.0f, 720.0f, 1);
                        y80 a3 = w80.a(new np(12.0f, true, new kp((byte) 0)), g70.B, ih1Var3, 6);
                        int hashCode2 = Long.hashCode(ih1Var3.T);
                        to3 l2 = ih1Var3.l();
                        g53 U2 = w70.U(ih1Var3, n);
                        sb0.d.getClass();
                        ih1Var3.g0();
                        boolean z8 = ih1Var3.S;
                        sf2 sf2Var2 = gl2.g0;
                        if (z8) {
                            ih1Var3.k(sf2Var2);
                        } else {
                            ih1Var3.p0();
                        }
                        eb0 eb0Var = c53.t;
                        lo4.d(eb0Var, ih1Var3, a3);
                        eb0 eb0Var2 = c53.s;
                        lo4.d(eb0Var2, ih1Var3, l2);
                        Integer valueOf2 = Integer.valueOf(hashCode2);
                        eb0 eb0Var3 = c53.u;
                        lo4.d(eb0Var3, ih1Var3, valueOf2);
                        lo4.c(ih1Var3);
                        eb0 eb0Var4 = c53.r;
                        lo4.d(eb0Var4, ih1Var3, U2);
                        s01 s01Var2 = s01.this;
                        String str2 = s01Var2.d;
                        String d2 = ho4.d(2131755329, ih1Var3);
                        String d3 = ho4.d(2131755320, ih1Var3);
                        d53 d53Var2 = d53.a;
                        g53 F = d7.F(d53Var2, bg1Var10);
                        boolean z9 = z3;
                        boolean g = ih1Var3.g(z9);
                        Object P8 = ih1Var3.P();
                        g70 g70Var = yb0.a;
                        if (g || P8 == g70Var) {
                            str = str2;
                            P8 = new gi((byte) 0, z9);
                            ih1Var3.m0(P8);
                        } else {
                            str = str2;
                        }
                        g53 C = n63.C(F, (bg1) P8);
                        g53 V = kp0.V(d53Var2, "drawerSearch");
                        boolean f4 = ih1Var3.f(s01Var2);
                        pg1 pg1Var4 = pg1Var;
                        boolean f5 = f4 | ih1Var3.f(pg1Var4);
                        Object P9 = ih1Var3.P();
                        if (f5 || P9 == g70Var) {
                            P9 = new v5(s01Var2, pg1Var4, (byte) 4);
                            ih1Var3.m0(P9);
                        }
                        zf1 zf1Var2 = (zf1) P9;
                        o01 o01Var4 = o01Var3;
                        boolean z10 = z2;
                        if (o01Var4 == null || !z10) {
                            sf2Var = sf2Var2;
                            g53Var3 = V;
                            z6 = true;
                        } else {
                            sf2Var = sf2Var2;
                            g53Var3 = V;
                            z6 = false;
                        }
                        boolean z11 = ((Boolean) w83Var3.getValue()).booleanValue() || !z10;
                        bg1 bg1Var11 = bg1Var;
                        si1 si1Var2 = si1Var;
                        sf2 sf2Var3 = sf2Var;
                        dz6.a(str, bg1Var11, d2, d3, si1Var2, C, g53Var3, zf1Var2, true, qc1Var3, z6, z11, ih1Var3, 907542528, 0);
                        if (s01Var2.b.size() <= 1 || !ko4.C(s01Var2.d)) {
                            z7 = false;
                            bjVar = this;
                            ih1Var3.d0(-765090084);
                            ih1Var3.q(false);
                        } else {
                            ih1Var3.d0(-765151588);
                            bjVar = this;
                            z7 = false;
                            mj.j(s01Var2, bg1Var2, ih1Var3, 0);
                            ih1Var3.q(false);
                        }
                        g53 d4 = th4.d(new wl2(1.0f, true), 1.0f);
                        i33 c3 = wz.c(g70.p, z7);
                        int hashCode3 = Long.hashCode(ih1Var3.T);
                        to3 l3 = ih1Var3.l();
                        g53 U3 = w70.U(ih1Var3, d4);
                        ih1Var3.g0();
                        if (ih1Var3.S) {
                            ih1Var3.k(sf2Var3);
                        } else {
                            ih1Var3.p0();
                        }
                        lo4.d(eb0Var, ih1Var3, c3);
                        lo4.d(eb0Var2, ih1Var3, l3);
                        ru3.u(hashCode3, ih1Var3, eb0Var3, ih1Var3);
                        lo4.d(eb0Var4, ih1Var3, U3);
                        mj.e(s01Var2, si1Var2, s32Var, pg1Var4, pg1Var2, bg1Var3, z, ih1Var3, 0);
                        ih1Var3.q(true);
                        ih1Var3.q(true);
                    } else {
                        ih1Var3.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, ((i7 >> 3) & 14) | 100663344, 176);
            b33.e(gnVar, null, false, d7.I(-1439618941, new rg1() { // from class: dj
                @Override // defpackage.rg1
                public final Object n(Object obj3, Object obj4, Object obj5, Object obj6) {
                    int i10;
                    vy3 vy3Var;
                    Object obj7;
                    final byte b2;
                    Object obj8;
                    c43 c43Var;
                    byte b3;
                    String str;
                    boolean z6;
                    boolean z7;
                    Object obj9;
                    yf yfVar = (yf) obj3;
                    final gn gnVar2 = (gn) obj4;
                    ih1 ih1Var3 = (ih1) obj5;
                    int intValue = ((Integer) obj6).intValue();
                    yfVar.getClass();
                    gnVar2.getClass();
                    bk bkVar = gnVar2.a;
                    if ((intValue & 6) == 0) {
                        i10 = ((intValue & 8) == 0 ? ih1Var3.f(yfVar) : ih1Var3.h(yfVar) ? 4 : 2) | intValue;
                    } else {
                        i10 = intValue;
                    }
                    if ((intValue & 48) == 0) {
                        i10 |= ih1Var3.f(gnVar2) ? 32 : 16;
                    }
                    if (ih1Var3.U(i10 & 1, (i10 & 147) != 146)) {
                        String d2 = ho4.d(2131755318, ih1Var3);
                        String d3 = ho4.d(2131755335, ih1Var3);
                        String d4 = ho4.d(2131755230, ih1Var3);
                        String d5 = ho4.d(2131755170, ih1Var3);
                        String d6 = ho4.d(2131755158, ih1Var3);
                        Object K = w70.K(s32.this, bkVar);
                        boolean j = x92.j(bkVar.a.a, ((Context) ih1Var3.j(e7.b)).getPackageName());
                        vy3 vy3Var2 = gnVar2.b;
                        ih1Var3.d0(-494305162);
                        s52 s52Var = gnVar2.c;
                        ArrayList arrayList = new ArrayList(w70.s(s52Var, 10));
                        Iterator<E> it = s52Var.iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            zf1 zf1Var2 = null;
                            vy3Var = vy3Var2;
                            obj7 = yb0.a;
                            if (!hasNext) {
                                break;
                            }
                            sn snVar = (sn) it.next();
                            String str2 = snVar.c;
                            bg1 bg1Var11 = bg1Var9;
                            if (bg1Var11 == null) {
                                ih1Var3.d0(-1476919942);
                                ih1Var3.q(false);
                                str = d3;
                                z6 = j;
                            } else {
                                str = d3;
                                ih1Var3.d0(-1476919941);
                                boolean f4 = ih1Var3.f(bg1Var11) | ih1Var3.h(snVar);
                                Object P8 = ih1Var3.P();
                                if (f4 || P8 == obj7) {
                                    z6 = j;
                                    z7 = false;
                                    Object qiVar = new qi(bg1Var11, snVar, (byte) 0);
                                    ih1Var3.m0(qiVar);
                                    obj9 = qiVar;
                                } else {
                                    z6 = j;
                                    z7 = false;
                                    obj9 = P8;
                                }
                                zf1Var2 = (zf1) obj9;
                                ih1Var3.q(z7);
                            }
                            zf1 zf1Var3 = zf1Var2;
                            bg1 bg1Var12 = bg1Var4;
                            boolean f5 = ih1Var3.f(bg1Var12) | ih1Var3.h(snVar);
                            Object P9 = ih1Var3.P();
                            if (f5 || P9 == obj7) {
                                P9 = new qi(bg1Var12, snVar, (byte) 1);
                                ih1Var3.m0(P9);
                            }
                            arrayList.add(new c43(str2, zf1Var3, null, null, (zf1) P9, 28));
                            vy3Var2 = vy3Var;
                            d3 = str;
                            j = z6;
                        }
                        String str3 = d3;
                        boolean z8 = j;
                        ih1Var3.q(false);
                        d52 d52Var = (d52) uf2.s.getValue();
                        final bg1 bg1Var13 = bg1Var5;
                        int i11 = i10 & 112;
                        boolean f6 = ih1Var3.f(bg1Var13) | (i11 == 32);
                        Object P10 = ih1Var3.P();
                        Object obj10 = P10;
                        if (f6 || P10 == obj7) {
                            final byte b4 = 0;
                            Object obj11 = new zf1() { // from class: cj
                                @Override // defpackage.zf1
                                public final Object a() {
                                    byte b5 = b4;
                                    t45 t45Var = t45.a;
                                    gn gnVar3 = gnVar2;
                                    bg1 bg1Var14 = bg1Var13;
                                    switch (b5) {
                                        case u42.s /* 0 */:
                                            bg1Var14.k(gnVar3.a);
                                            break;
                                        case 1:
                                            bg1Var14.k(gnVar3.a);
                                            break;
                                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                            bg1Var14.k(gnVar3.a);
                                            break;
                                        default:
                                            bg1Var14.k(gnVar3.a);
                                            break;
                                    }
                                    return t45Var;
                                }
                            };
                            ih1Var3.m0(obj11);
                            obj10 = obj11;
                        }
                        ArrayList G0 = v70.G0(arrayList, new c43(d2, null, d52Var, null, (zf1) obj10, 26));
                        d52 k = uf2.k();
                        final bg1 bg1Var14 = bg1Var7;
                        boolean f7 = ih1Var3.f(bg1Var14) | (i11 == 32);
                        Object P11 = ih1Var3.P();
                        if (f7 || P11 == obj7) {
                            b2 = 1;
                            Object obj12 = new zf1() { // from class: cj
                                @Override // defpackage.zf1
                                public final Object a() {
                                    byte b5 = b2;
                                    t45 t45Var = t45.a;
                                    gn gnVar3 = gnVar2;
                                    bg1 bg1Var142 = bg1Var14;
                                    switch (b5) {
                                        case u42.s /* 0 */:
                                            bg1Var142.k(gnVar3.a);
                                            break;
                                        case 1:
                                            bg1Var142.k(gnVar3.a);
                                            break;
                                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                            bg1Var142.k(gnVar3.a);
                                            break;
                                        default:
                                            bg1Var142.k(gnVar3.a);
                                            break;
                                    }
                                    return t45Var;
                                }
                            };
                            ih1Var3.m0(obj12);
                            obj8 = obj12;
                        } else {
                            b2 = 1;
                            obj8 = P11;
                        }
                        ArrayList G02 = v70.G0(G0, new c43(d4, null, k, null, (zf1) obj8, 26));
                        if (K == null) {
                            ih1Var3.d0(1856974634);
                            b3 = 0;
                            ih1Var3.q(false);
                            c43Var = null;
                        } else {
                            ih1Var3.d0(1856974635);
                            d52 d52Var2 = (d52) uf2.E.getValue();
                            Object obj13 = pg1Var3;
                            int i12 = (ih1Var3.f(obj13) ? 1 : 0) | (i11 == 32 ? b2 : (byte) 0) | (ih1Var3.f(K) ? 1 : 0);
                            Object P12 = ih1Var3.P();
                            Object obj14 = P12;
                            if (i12 != 0 || P12 == obj7) {
                                Object cVar = new c(obj13, gnVar2, K, (byte) 2);
                                ih1Var3.m0(cVar);
                                obj14 = cVar;
                            }
                            c43Var = new c43(d6, null, d52Var2, null, (zf1) obj14, 26);
                            b3 = 0;
                            ih1Var3.q(false);
                        }
                        ArrayList F0 = v70.F0(G02, w70.S(c43Var));
                        d52 d52Var3 = (d52) uf2.F.getValue();
                        final bg1 bg1Var15 = bg1Var8;
                        int i13 = (ih1Var3.f(bg1Var15) ? 1 : 0) | (i11 == 32 ? b2 : b3);
                        Object P13 = ih1Var3.P();
                        Object obj15 = P13;
                        if (i13 != 0 || P13 == obj7) {
                            final byte b5 = 2;
                            Object obj16 = new zf1() { // from class: cj
                                @Override // defpackage.zf1
                                public final Object a() {
                                    byte b52 = b5;
                                    t45 t45Var = t45.a;
                                    gn gnVar3 = gnVar2;
                                    bg1 bg1Var142 = bg1Var15;
                                    switch (b52) {
                                        case u42.s /* 0 */:
                                            bg1Var142.k(gnVar3.a);
                                            break;
                                        case 1:
                                            bg1Var142.k(gnVar3.a);
                                            break;
                                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                            bg1Var142.k(gnVar3.a);
                                            break;
                                        default:
                                            bg1Var142.k(gnVar3.a);
                                            break;
                                    }
                                    return t45Var;
                                }
                            };
                            ih1Var3.m0(obj16);
                            obj15 = obj16;
                        }
                        c43 c43Var2 = !z8 ? new c43(d5, null, d52Var3, null, (zf1) obj15, 26) : null;
                        d52 d52Var4 = (d52) uf2.r.getValue();
                        final bg1 bg1Var16 = bg1Var6;
                        boolean f8 = ih1Var3.f(bg1Var16);
                        if (i11 == 32) {
                            b3 = b2;
                        }
                        int i14 = (f8 ? 1 : 0) | b3;
                        Object P14 = ih1Var3.P();
                        Object obj17 = P14;
                        if (i14 != 0 || P14 == obj7) {
                            final byte b6 = 3;
                            Object obj18 = new zf1() { // from class: cj
                                @Override // defpackage.zf1
                                public final Object a() {
                                    byte b52 = b6;
                                    t45 t45Var = t45.a;
                                    gn gnVar3 = gnVar2;
                                    bg1 bg1Var142 = bg1Var16;
                                    switch (b52) {
                                        case u42.s /* 0 */:
                                            bg1Var142.k(gnVar3.a);
                                            break;
                                        case 1:
                                            bg1Var142.k(gnVar3.a);
                                            break;
                                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                            bg1Var142.k(gnVar3.a);
                                            break;
                                        default:
                                            bg1Var142.k(gnVar3.a);
                                            break;
                                    }
                                    return t45Var;
                                }
                            };
                            ih1Var3.m0(obj18);
                            obj17 = obj18;
                        }
                        c43 c43Var3 = new c43(str3, null, d52Var4, null, (zf1) obj17, 18);
                        if (z8) {
                            c43Var3 = null;
                        }
                        fm1.c(vy3Var, o35.Y(v70.F0(F0, aq.u0(new c43[]{c43Var2, c43Var3}))), si1Var, zf1Var, null, kp0.V(d53.a, "drawerMenu"), 0.0f, yfVar, false, false, ih1Var3, ((i10 << 21) & 29360128) | 196608, 848);
                    } else {
                        ih1Var3.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, ((i4 >> 24) & 14) | 3072, 6);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            final g53 g53Var3 = g53Var2;
            u.d = new pg1() { // from class: aj
                @Override // defpackage.pg1
                public final Object f(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int Z = e44.Z(i | 1);
                    int Z2 = e44.Z(i2);
                    mj.b(s01.this, si1Var, s32Var, bg1Var, bg1Var2, pg1Var, pg1Var2, bg1Var3, g53Var3, zf1Var, bg1Var4, bg1Var5, bg1Var6, bg1Var7, bg1Var8, pg1Var3, z, bg1Var9, gnVar, o01Var, z2, bg1Var10, z3, (ih1) obj3, Z, Z2);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final defpackage.s52 r31, final defpackage.rp3 r32, final boolean r33, final defpackage.s32 r34, final defpackage.pg1 r35, final defpackage.pg1 r36, final boolean r37, float r38, final boolean r39, defpackage.s52 r40, defpackage.si1 r41, defpackage.ih1 r42, final int r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mj.c(s52, rp3, boolean, s32, pg1, pg1, boolean, float, boolean, s52, si1, ih1, int, int, int):void");
    }

    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r6v22 */
    public static final void d(bk bkVar, fw3 fw3Var, boolean z, s32 s32Var, pg1 pg1Var, pg1 pg1Var2, ih1 ih1Var, int i) {
        ?? r6;
        ih1Var.e0(1604334321);
        int i2 = i | (ih1Var.f(bkVar) ? 4 : 2) | (ih1Var.d(fw3Var == null ? -1 : fw3Var.ordinal()) ? 32 : 16) | (ih1Var.g(z) ? 256 : 128) | (ih1Var.f(s32Var) ? 2048 : 1024) | (ih1Var.h(pg1Var) ? 16384 : 8192) | (ih1Var.h(pg1Var2) ? 131072 : 65536);
        if (ih1Var.U(i2 & 1, (74899 & i2) != 74898)) {
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = new ae5();
                ih1Var.m0(P);
            }
            ae5 ae5Var = (ae5) P;
            Object P2 = ih1Var.P();
            if (P2 == obj) {
                P2 = ru3.e(ih1Var);
            }
            u73 u73Var = (u73) P2;
            int i3 = i2 & 14;
            String k = k(bkVar, fw3Var, ih1Var);
            final long b2 = b80.b(0.2f, ((b80) ih1Var.j(vd0.a)).a);
            tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
            final float D = tu0Var.D(65.0f);
            final float D2 = tu0Var.D(0.5f);
            d53 d53Var = d53.a;
            g53 e = th4.e(th4.d(d53Var, 1.0f), 72.0f);
            boolean e2 = ih1Var.e(b2) | ih1Var.c(D) | ih1Var.c(D2);
            Object P3 = ih1Var.P();
            if (e2 || P3 == obj) {
                P3 = new bg1() { // from class: ri
                    @Override // defpackage.bg1
                    public final Object k(Object obj2) {
                        h01 h01Var = (h01) obj2;
                        h01Var.getClass();
                        float intBitsToFloat = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L));
                        float intBitsToFloat2 = Float.intBitsToFloat((int) (h01Var.d() >> 32));
                        float intBitsToFloat3 = Float.intBitsToFloat((int) (h01Var.d() & 4294967295L));
                        h01.H0(h01Var, b2, (Float.floatToRawIntBits(D) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat2) << 32) | (4294967295L & Float.floatToRawIntBits(intBitsToFloat3)), D2, 0, null, 496);
                        return t45.a;
                    }
                };
                ih1Var.m0(P3);
            }
            g53 p = d7.p(e, (bg1) P3);
            boolean h = ((i2 & 458752) == 131072) | (i3 == 4) | ih1Var.h(ae5Var);
            Object P4 = ih1Var.P();
            if (h || P4 == obj) {
                P4 = new si(pg1Var2, bkVar, ae5Var, (byte) 0);
                ih1Var.m0(P4);
            }
            zf1 zf1Var = (zf1) P4;
            boolean h2 = ((i2 & 57344) == 16384) | (i3 == 4) | ih1Var.h(ae5Var);
            Object P5 = ih1Var.P();
            if (h2 || P5 == obj) {
                P5 = new si(pg1Var, bkVar, ae5Var, (byte) 1);
                ih1Var.m0(P5);
            }
            g53 r = e44.r(p, u73Var, false, null, zf1Var, (zf1) P5, 444);
            boolean f = ih1Var.f(k);
            Object P6 = ih1Var.P();
            if (f || P6 == obj) {
                r6 = 0;
                P6 = new ti(k, (byte) 0);
                ih1Var.m0(P6);
            } else {
                r6 = 0;
            }
            g53 b3 = va4.b(r, r6, (bg1) P6);
            u44 a2 = t44.a(new np(17.0f, true, new kp(r6)), g70.z, ih1Var, 54);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, b3);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, a2);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            boolean z2 = z || bkVar.c != un.o;
            boolean h3 = ih1Var.h(ae5Var);
            Object P7 = ih1Var.P();
            if (h3 || P7 == obj) {
                P7 = new ui(ae5Var, (byte) 0);
                ih1Var.m0(P7);
            }
            rk.a(bkVar, s32Var, o35.O(d7.F(d53Var, (bg1) P7), u73Var), 48.0f, z2, ih1Var, i3 | 3072 | ((i2 >> 6) & 112), 0);
            String str = bkVar.b;
            iw4 iw4Var = uo.f;
            Object P8 = ih1Var.P();
            if (P8 == obj) {
                P8 = new w5((byte) 15);
                ih1Var.m0(P8);
            }
            nv4.b(str, va4.a(d53Var, (bg1) P8), 0L, 0L, 0L, null, 0L, 2, false, 1, 0, iw4Var, ih1Var, 0, 24960, 110588);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new vi(bkVar, fw3Var, z, s32Var, pg1Var, pg1Var2, i);
        }
    }

    public static final void e(s01 s01Var, si1 si1Var, s32 s32Var, pg1 pg1Var, pg1 pg1Var2, bg1 bg1Var, boolean z, ih1 ih1Var, int i) {
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(1086147400);
        int i3 = i | (ih1Var2.f(s01Var) ? 4 : 2) | (ih1Var2.f(si1Var) ? 32 : 16) | (ih1Var2.f(s32Var) ? 256 : 128) | (ih1Var2.h(pg1Var) ? 2048 : 1024) | (ih1Var2.h(pg1Var2) ? 16384 : 8192) | (ih1Var2.h(bg1Var) ? 131072 : 65536) | (ih1Var2.g(z) ? 1048576 : 524288);
        if (ih1Var2.U(i3 & 1, (599187 & i3) != 599186)) {
            aw3 aw3Var = s01Var.g;
            String str = s01Var.d;
            u01 u01Var = s01Var.c;
            s52 s52Var = s01Var.f;
            if (s01Var.a) {
                ih1Var2.d0(110608448);
                f(ho4.d(2131755322, ih1Var2), ih1Var2, 0);
                ih1Var2.q(false);
            } else if (!ko4.C(str) && s52Var.isEmpty()) {
                ih1Var2.d0(110612439);
                f(ho4.e(2131755323, new Object[]{ko4.S(str).toString()}, ih1Var2), ih1Var2, 0);
                ih1Var2.q(false);
            } else if (ko4.C(str)) {
                g70 g70Var = yb0.a;
                u01 u01Var2 = u01.q;
                if (u01Var != u01Var2 || aw3Var == null || aw3Var.c) {
                    ih1Var2.d0(110638011);
                    c81 c81Var = th4.c;
                    i33 c2 = wz.c(g70.p, false);
                    int hashCode = Long.hashCode(ih1Var2.T);
                    to3 l = ih1Var2.l();
                    g53 U = w70.U(ih1Var2, c81Var);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    boolean z5 = ih1Var2.S;
                    sf2 sf2Var = gl2.g0;
                    if (z5) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    eb0 eb0Var = c53.t;
                    lo4.d(eb0Var, ih1Var2, c2);
                    eb0 eb0Var2 = c53.s;
                    lo4.d(eb0Var2, ih1Var2, l);
                    Integer valueOf = Integer.valueOf(hashCode);
                    eb0 eb0Var3 = c53.u;
                    lo4.d(eb0Var3, ih1Var2, valueOf);
                    lo4.c(ih1Var2);
                    eb0 eb0Var4 = c53.r;
                    lo4.d(eb0Var4, ih1Var2, U);
                    u01 u01Var3 = u01.p;
                    boolean z6 = (u01Var != u01Var3 || aw3Var == null || aw3Var.c) ? false : true;
                    aw3 aw3Var2 = s01Var.g;
                    Integer num = null;
                    if (aw3Var2 != null && aw3Var2.c) {
                        if (u01Var == u01Var3) {
                            num = 2131755337;
                        } else if (u01Var == u01Var2) {
                            num = 2131755326;
                        }
                    }
                    Integer num2 = num;
                    y80 a2 = w80.a(new np(12.0f, true, new kp((byte) 0)), g70.B, ih1Var2, 6);
                    int hashCode2 = Long.hashCode(ih1Var2.T);
                    to3 l2 = ih1Var2.l();
                    d53 d53Var = d53.a;
                    g53 U2 = w70.U(ih1Var2, d53Var);
                    ih1Var2.g0();
                    boolean z7 = z6;
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(eb0Var, ih1Var2, a2);
                    lo4.d(eb0Var2, ih1Var2, l2);
                    ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
                    lo4.d(eb0Var4, ih1Var2, U2);
                    if (z7) {
                        ih1Var2.d0(-686630066);
                        i2 = 131072;
                        boolean z8 = (i3 & 458752) == 131072;
                        Object P = ih1Var2.P();
                        if (z8 || P == g70Var) {
                            z4 = false;
                            P = new hi(bg1Var, (byte) 0);
                            ih1Var2.m0(P);
                        } else {
                            z4 = false;
                        }
                        z2 = true;
                        g(2131755338, 2131755339, (zf1) P, si1Var, ih1Var2, (i3 << 6) & 7168);
                        ih1Var2.q(z4);
                    } else {
                        i2 = 131072;
                        z2 = true;
                        ih1Var2.d0(-686313897);
                        ih1Var2.q(false);
                    }
                    int i4 = i3 << 3;
                    int i5 = (i4 & 458752) | (i4 & 7168) | 1572864 | (i4 & 57344) | ((i3 << 6) & 234881024);
                    int i6 = (i3 >> 3) & 14;
                    boolean z9 = z2;
                    c(s01Var.e, s01Var.h, z7, s32Var, pg1Var, pg1Var2, true, num2 != null ? a : 16.0f, z, s01Var.i, si1Var, ih1Var2, i5, i6, 0);
                    ih1Var2 = ih1Var2;
                    ih1Var2.q(z9);
                    if (num2 != null) {
                        ih1Var2.d0(-1871005081);
                        g53 G = u42.G(b00.a.a(d53Var, g70.w), 0.0f, 0.0f, 0.0f, 12.0f, 7);
                        boolean z10 = (i3 & 458752) == i2 ? z9 ? 1 : 0 : false;
                        Object P2 = ih1Var2.P();
                        if (z10 || P2 == g70Var) {
                            P2 = new hi(bg1Var, z9 ? (byte) 1 : (byte) 0);
                            ih1Var2.m0(P2);
                        }
                        hj1.c(si1Var, G, (zf1) P2, null, false, d7.I(109078761, new fr1(num2, z9 ? (byte) 1 : (byte) 0), ih1Var2), ih1Var, i6 | 196608, 24);
                        ih1Var2 = ih1Var;
                        z3 = false;
                        ih1Var2.q(false);
                    } else {
                        z3 = false;
                        ih1Var2.d0(-1870703327);
                        ih1Var2.q(false);
                    }
                    ih1Var2.q(z9);
                    ih1Var2.q(z3);
                } else {
                    ih1Var2.d0(110628499);
                    boolean z11 = (i3 & 458752) == 131072;
                    Object P3 = ih1Var2.P();
                    if (z11 || P3 == g70Var) {
                        P3 = new hi(bg1Var, (byte) 2);
                        ih1Var2.m0(P3);
                    }
                    g(2131755327, 2131755328, (zf1) P3, si1Var, ih1Var2, (i3 << 6) & 7168);
                    ih1Var2.q(false);
                }
            } else {
                ih1Var2.d0(110616128);
                int i7 = i3 << 3;
                c(o35.Y(w70.Q(new r01("", s52Var))), s01Var.h, false, s32Var, pg1Var, pg1Var2, false, 0.0f, z, null, null, ih1Var2, (i7 & 458752) | (i7 & 7168) | 1573248 | (i7 & 57344) | ((i3 << 6) & 234881024), 0, 1664);
                ih1Var2 = ih1Var2;
                ih1Var2.q(false);
            }
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new ii(s01Var, si1Var, s32Var, pg1Var, pg1Var2, bg1Var, z, i);
        }
    }

    public static final void f(String str, ih1 ih1Var, int i) {
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1991477146);
        int i2 = i | (ih1Var2.f(str) ? 4 : 2);
        if (ih1Var2.U(i2 & 1, (i2 & 3) != 2)) {
            c81 c81Var = th4.c;
            i33 c2 = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, c81Var);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, c2);
            lo4.d(c53.s, ih1Var2, l);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U);
            nv4.b(str, null, 0L, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, uo.f, ih1Var, i2 & 14, 0, 130046);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new ir1(str, i, (byte) 3);
        }
    }

    public static final void g(final int i, final int i2, final zf1 zf1Var, final si1 si1Var, ih1 ih1Var, final int i3) {
        int i4;
        ih1Var.e0(-1337497857);
        if ((i3 & 6) == 0) {
            i4 = (ih1Var.d(i) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= ih1Var.d(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= ih1Var.h(zf1Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= ih1Var.f(si1Var) ? 2048 : 1024;
        }
        if (ih1Var.U(i4 & 1, (i4 & 1171) != 1170)) {
            rm1.c(si1Var, th4.d(d53.a, 1.0f), null, null, null, d7.I(-800818635, new qg1() { // from class: mi
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    ih1 ih1Var2 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    ((z80) obj).getClass();
                    if (ih1Var2.U(intValue & 1, (intValue & 17) != 16)) {
                        nv4.b(ho4.d(i, ih1Var2), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var2, 0, 0, 131070);
                        hj1.a(zf1Var, si1Var, null, false, vi1.p, null, null, d7.I(-1035917343, new pi(i2, (byte) 0), ih1Var2), ih1Var2, 12607488, 108);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, ((i4 >> 9) & 14) | 196656, 28);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: ni
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    mj.g(i, i2, zf1Var, si1Var, (ih1) obj, e44.Z(i3 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void h(s52 s52Var, rp3 rp3Var, s32 s32Var, pg1 pg1Var, pg1 pg1Var2, boolean z, ih1 ih1Var, int i) {
        ih1Var.e0(-1580249777);
        int i2 = i | (ih1Var.f(s52Var) ? 4 : 2) | (ih1Var.f(rp3Var) ? 32 : 16) | (ih1Var.f(s32Var) ? 256 : 128) | (ih1Var.h(pg1Var) ? 2048 : 1024) | (ih1Var.h(pg1Var2) ? 16384 : 8192);
        if (ih1Var.U(i2 & 1, (74899 & i2) != 74898)) {
            ux5.a(kp0.V(u42.G(th4.d(d53.a, 1.0f), 0.0f, 0.0f, 0.0f, d, 7), "drawerSuggestions"), null, d7.I(-486017735, new wi(s52Var, z, rp3Var, s32Var, pg1Var, pg1Var2), ih1Var), ih1Var, 3078, 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new vi(s52Var, rp3Var, s32Var, pg1Var, pg1Var2, z, i, (byte) 1);
        }
    }

    public static final void i(int i, ih1 ih1Var, boolean z) {
        ih1 ih1Var2;
        ih1Var.e0(-1870436689);
        byte b2 = 0;
        if (ih1Var.U(i & 1, (i & 3) != 2)) {
            ih1Var2 = ih1Var;
            ux5.a(th4.d(d53.a, 1.0f), null, d7.I(517610245, new yi(b2, z), ih1Var), ih1Var2, 3078, 6);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new zi(z, i, b2);
        }
    }

    public static final void j(s01 s01Var, bg1 bg1Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(1350756245);
        byte b2 = 4;
        int i3 = (ih1Var.f(s01Var) ? 4 : 2) | i | (ih1Var.h(bg1Var) ? 32 : 16);
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            ih1Var.d0(996631061);
            s52 s52Var = s01Var.b;
            ArrayList arrayList = new ArrayList(w70.s(s52Var, 10));
            Iterator<E> it = s52Var.iterator();
            while (it.hasNext()) {
                int ordinal = ((u01) it.next()).ordinal();
                if (ordinal == 0) {
                    i2 = 2131755332;
                } else if (ordinal == 1) {
                    i2 = 2131755334;
                } else {
                    if (ordinal != 2) {
                        g24.c();
                        return;
                    }
                    i2 = 2131755333;
                }
                arrayList.add(ho4.d(i2, ih1Var));
            }
            ih1Var.q(false);
            int indexOf = s01Var.b.indexOf(s01Var.c);
            if (indexOf < 0) {
                indexOf = 0;
            }
            boolean z = ((i3 & 112) == 32) | ((i3 & 14) == 4);
            Object P = ih1Var.P();
            if (z || P == yb0.a) {
                P = new m(bg1Var, s01Var, b2);
                ih1Var.m0(P);
            }
            sn1.a(arrayList, indexOf, (bg1) P, null, ih1Var, 0);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new kk3(s01Var, bg1Var, i, (byte) 5);
        }
    }

    public static final String k(bk bkVar, fw3 fw3Var, ih1 ih1Var) {
        String str = bkVar.b;
        int i = fw3Var == null ? -1 : lj.a[fw3Var.ordinal()];
        if (i == 1) {
            ih1Var.d0(896226685);
            str = ho4.e(2131755336, new Object[]{str}, ih1Var);
            ih1Var.q(false);
        } else if (i != 2) {
            ih1Var.d0(896232199);
            ih1Var.q(false);
        } else {
            ih1Var.d0(896229600);
            str = ho4.e(2131755325, new Object[]{str}, ih1Var);
            ih1Var.q(false);
        }
        int ordinal = bkVar.c.ordinal();
        if (ordinal == 0) {
            ih1Var.d0(896234375);
            ih1Var.q(false);
            return str;
        }
        if (ordinal == 1) {
            ih1Var.d0(896235582);
            String e = ho4.e(2131755331, new Object[]{str}, ih1Var);
            ih1Var.q(false);
            return e;
        }
        if (ordinal == 2) {
            ih1Var.d0(896238461);
            String e2 = ho4.e(2131755319, new Object[]{str}, ih1Var);
            ih1Var.q(false);
            return e2;
        }
        if (ordinal != 3) {
            throw ge.e(896233259, ih1Var, false);
        }
        ih1Var.d0(896241375);
        String e3 = ho4.e(2131755321, new Object[]{str}, ih1Var);
        ih1Var.q(false);
        return e3;
    }
}
