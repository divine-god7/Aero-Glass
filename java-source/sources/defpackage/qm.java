package defpackage;

import android.os.Build;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class qm {
    public static final float[] a = {0.0f, 0.25f, 0.5f, 0.75f, 1.0f};
    public static final float[] b = {0.0f, 0.4f, 0.68f, 0.9f, 1.0f};
    public static final s52 c;
    public static final lm4 d;
    public static final lm4 e;
    public static final lm4 f;
    public static final lm4 g;

    static {
        m50 m50Var = new m50('A', 'Z');
        ArrayList arrayList = new ArrayList(w70.s(m50Var, 10));
        Iterator it = m50Var.iterator();
        while (true) {
            l50 l50Var = (l50) it;
            boolean z = l50Var.p;
            if (!z) {
                c = o35.Y(v70.G0(arrayList, "#"));
                d = or4.c0(1.0f, 180.0f, null, 4);
                e = or4.c0(1.0f, 200.0f, null, 4);
                f = or4.c0(1.0f, 160.0f, null, 4);
                g = or4.c0(1.0f, 640.0f, null, 4);
                return;
            }
            int i = l50Var.q;
            if (i != l50Var.o) {
                l50Var.q = i + 1;
            } else {
                if (!z) {
                    kp.u();
                    return;
                }
                l50Var.p = false;
            }
            arrayList.add(String.valueOf((char) i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final um umVar, final si1 si1Var, final s32 s32Var, final bg1 bg1Var, final pg1 pg1Var, final g53 g53Var, final boolean z, final bg1 bg1Var2, final bg1 bg1Var3, final zf1 zf1Var, final pg1 pg1Var2, final bg1 bg1Var4, ih1 ih1Var, final int i, final int i2) {
        int i3;
        int i4;
        w83 w83Var;
        float f2;
        w83 w83Var2;
        int i5;
        int i6;
        w83 w83Var3;
        jk2 jk2Var;
        c81 c81Var;
        int i7;
        eb0 eb0Var;
        boolean z2;
        eb0 eb0Var2;
        re reVar;
        zf1 zf1Var2;
        boolean z3;
        g53 g53Var2;
        ih1 ih1Var2 = ih1Var;
        umVar.getClass();
        s32Var.getClass();
        bg1Var.getClass();
        pg1Var.getClass();
        ih1Var2.e0(220952408);
        if ((i & 6) == 0) {
            i3 = (ih1Var2.f(umVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ih1Var2.f(si1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ih1Var2.f(s32Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ih1Var2.h(bg1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= ih1Var2.h(pg1Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= ih1Var2.f(g53Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= ih1Var2.g(z) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= ih1Var2.h(bg1Var2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= ih1Var2.h(bg1Var3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= ih1Var2.h(zf1Var) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (ih1Var2.h(pg1Var2) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ih1Var2.h(bg1Var4) ? 32 : 16;
        }
        if (ih1Var2.U(i3 & 1, ((306783379 & i3) == 306783378 && (i4 & 19) == 18) ? false : true)) {
            Object P = ih1Var2.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = ux5.x(null);
                ih1Var2.m0(P);
            }
            final w83 w83Var4 = (w83) P;
            Object P2 = ih1Var2.P();
            if (P2 == obj) {
                P2 = ux5.x(Boolean.FALSE);
                ih1Var2.m0(P2);
            }
            w83 w83Var5 = (w83) P2;
            Object P3 = ih1Var2.P();
            if (P3 == obj) {
                P3 = ux5.x(null);
                ih1Var2.m0(P3);
            }
            final w83 w83Var6 = (w83) P3;
            Object P4 = ih1Var2.P();
            if (P4 == obj) {
                P4 = ux5.x(vy3.e);
                ih1Var2.m0(P4);
            }
            final w83 w83Var7 = (w83) P4;
            Object P5 = ih1Var2.P();
            if (P5 == obj) {
                P5 = u42.a(0.0f);
                ih1Var2.m0(P5);
            }
            re reVar2 = (re) P5;
            Object P6 = ih1Var2.P();
            if (P6 == obj) {
                P6 = kp0.y(ih1Var2);
                ih1Var2.m0(P6);
            }
            Object obj2 = (ai0) P6;
            final ym2 a2 = an2.a(ih1Var2);
            if (((Boolean) w83Var5.getValue()).booleanValue()) {
                w83Var = w83Var5;
                f2 = 1.0f;
            } else {
                w83Var = w83Var5;
                f2 = 0.0f;
            }
            boolean booleanValue = ((Boolean) w83Var.getValue()).booleanValue();
            lm4 lm4Var = e;
            ne0 ne0Var = null;
            byte b2 = 0;
            hn4 b3 = te.b(f2, booleanValue ? lm4Var : f, "list", ih1Var2, 3072, 20);
            float f3 = ((Boolean) w83Var.getValue()).booleanValue() ? 1.0f : 0.0f;
            if (!((Boolean) w83Var.getValue()).booleanValue()) {
                lm4Var = g;
            }
            final hn4 b4 = te.b(f3, lm4Var, "content", ih1Var, 3072, 20);
            boolean booleanValue2 = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
            gq2 gq2Var = (gq2) w83Var6.getValue();
            boolean h = ih1Var.h(reVar2);
            Object P7 = ih1Var.P();
            if (h || P7 == obj) {
                P7 = new gm(reVar2, w83Var6, ne0Var, b2);
                ih1Var.m0(P7);
            }
            kp0.n((pg1) P7, ih1Var, gq2Var);
            boolean h2 = ih1Var.h(obj2) | ih1Var.h(reVar2);
            Object P8 = ih1Var.P();
            if (h2 || P8 == obj) {
                P8 = new c(obj2, (Object) reVar2, (Object) w83Var6, (byte) 5);
                ih1Var.m0(P8);
            }
            final zf1 zf1Var3 = (zf1) P8;
            boolean z4 = (i3 & 7168) == 2048;
            Object P9 = ih1Var.P();
            if (z4 || P9 == obj) {
                w83Var2 = w83Var;
                P9 = new uj(bg1Var, w83Var2, (byte) 2);
                ih1Var.m0(P9);
            } else {
                w83Var2 = w83Var;
            }
            final zf1 zf1Var4 = (zf1) P9;
            boolean z5 = z && (((Boolean) w83Var2.getValue()).booleanValue() || ((gq2) w83Var6.getValue()) != null);
            boolean f4 = ih1Var.f(zf1Var3) | ih1Var.f(zf1Var4);
            Object P10 = ih1Var.P();
            if (f4 || P10 == obj) {
                i5 = 0;
                P10 = new fm(zf1Var3, zf1Var4, w83Var6, (byte) 0);
                ih1Var.m0(P10);
            } else {
                i5 = 0;
            }
            n63.a(z5, (zf1) P10, ih1Var, i5, i5);
            int i8 = ih1Var.j(qc0.n) == pk2.p ? 1 : i5;
            Object P11 = ih1Var.P();
            if (P11 == obj) {
                P11 = ru3.f(i5, ih1Var);
            }
            qm3 qm3Var = (qm3) P11;
            c81 c81Var2 = th4.c;
            g53 f5 = g53Var.f(c81Var2);
            Object P12 = ih1Var.P();
            if (P12 == obj) {
                i6 = i3;
                P12 = new hl(qm3Var, (byte) 1);
                ih1Var.m0(P12);
            } else {
                i6 = i3;
            }
            g53 V = kp0.V(d7.F(f5, (bg1) P12), "appLibrary");
            hy hyVar = g70.p;
            i33 c2 = wz.c(hyVar, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, V);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z6 = ih1Var.S;
            zf1 zf1Var5 = gl2.g0;
            if (z6) {
                ih1Var.k(zf1Var5);
            } else {
                ih1Var.p0();
            }
            eb0 eb0Var3 = c53.t;
            lo4.d(eb0Var3, ih1Var, c2);
            eb0 eb0Var4 = c53.s;
            lo4.d(eb0Var4, ih1Var, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var5 = c53.u;
            lo4.d(eb0Var5, ih1Var, valueOf);
            lo4.c(ih1Var);
            eb0 eb0Var6 = c53.r;
            lo4.d(eb0Var6, ih1Var, U);
            Object P13 = ih1Var.P();
            if (P13 == obj) {
                w83Var3 = w83Var2;
                P13 = new zk(qm3Var, (byte) 0);
                ih1Var.m0(P13);
            } else {
                w83Var3 = w83Var2;
            }
            zf1 zf1Var6 = (zf1) P13;
            c81Var2.getClass();
            zf1Var6.getClass();
            g53 z7 = u42.z(c81Var2, new ft0(zf1Var6, (byte) 1));
            i33 c3 = wz.c(hyVar, false);
            boolean z8 = i8;
            int hashCode2 = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, z7);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(zf1Var5);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var3, ih1Var, c3);
            lo4.d(eb0Var4, ih1Var, l2);
            ru3.u(hashCode2, ih1Var, eb0Var5, ih1Var);
            lo4.d(eb0Var6, ih1Var, U2);
            WeakHashMap weakHashMap = lf5.w;
            final float d2 = n63.i(wn4.c(ih1Var).f, ih1Var).d();
            mo1 a3 = ((xi1) ih1Var.j(kl1.a)).a();
            int i9 = Build.VERSION.SDK_INT;
            a3.getClass();
            boolean z9 = i9 >= 31 && (a3 == mo1.r || a3 == mo1.q);
            int i10 = (i6 >> 3) & 14;
            jk2 c4 = e26.c(si1Var, ih1Var, i10, 0);
            boolean h3 = ((i6 & 1879048192) == 536870912) | ih1Var.h(reVar2) | ih1Var.g(booleanValue2) | ih1Var.g(z8);
            Object P14 = ih1Var.P();
            if (h3 || P14 == obj) {
                jk2Var = c4;
                c81Var = c81Var2;
                i7 = i10;
                eb0Var = eb0Var6;
                z2 = z9;
                eb0Var2 = eb0Var4;
                P14 = new yk(reVar2, booleanValue2, zf1Var, z8, (byte) 0);
                reVar = reVar2;
                zf1Var2 = zf1Var;
                ih1Var.m0(P14);
            } else {
                reVar = reVar2;
                jk2Var = c4;
                c81Var = c81Var2;
                zf1Var2 = zf1Var;
                i7 = i10;
                eb0Var = eb0Var6;
                z2 = z9;
                eb0Var2 = eb0Var4;
            }
            g53 g53Var3 = d53.a;
            g53 C = n63.C(g53Var3, (bg1) P14);
            if (((gq2) w83Var6.getValue()) != null) {
                ih1Var.d0(456220611);
                Object P15 = ih1Var.P();
                if (P15 == obj) {
                    P15 = new w5((byte) 20);
                    ih1Var.m0(P15);
                }
                g53Var2 = va4.a(g53Var3, (bg1) P15);
                z3 = false;
                ih1Var.q(false);
            } else {
                z3 = false;
                ih1Var.d0(456221524);
                ih1Var.q(false);
                g53Var2 = g53Var3;
            }
            final g53 f6 = C.f(g53Var2);
            if (z2) {
                g53Var3 = e26.b(g53Var3, jk2Var);
            }
            g53 f7 = c81Var.f(g53Var3);
            i33 c5 = wz.c(hyVar, z3);
            int hashCode3 = Long.hashCode(ih1Var.T);
            to3 l3 = ih1Var.l();
            g53 U3 = w70.U(ih1Var, f7);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(zf1Var5);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var3, ih1Var, c5);
            lo4.d(eb0Var2, ih1Var, l3);
            ru3.u(hashCode3, ih1Var, eb0Var5, ih1Var);
            lo4.d(eb0Var, ih1Var, U3);
            a56.a(si1Var, d7.I(752418052, new kl((Object) si1Var, (Object) zf1Var2, (Object) b3, (byte) 0), ih1Var), ih1Var, i7 | 48);
            t11 t11Var = vd0.a;
            long j = b80.d;
            final jk2 jk2Var2 = jk2Var;
            final boolean z10 = z2;
            b33.a(t11Var.a(new b80(j)), d7.I(612485702, new pg1() { // from class: ql
                @Override // defpackage.pg1
                public final Object f(Object obj3, Object obj4) {
                    um umVar2;
                    g70 g70Var;
                    hn4 hn4Var;
                    s32 s32Var2;
                    hn4 hn4Var2;
                    ih1 ih1Var3 = (ih1) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    byte b5 = 0;
                    if (ih1Var3.U(intValue & 1, (intValue & 3) != 2)) {
                        float f8 = d2 + 28.0f;
                        float f9 = 48.0f + f8 + 22.0f;
                        g53 f10 = th4.c.f(f6);
                        i33 c6 = wz.c(g70.p, false);
                        int hashCode4 = Long.hashCode(ih1Var3.T);
                        to3 l4 = ih1Var3.l();
                        g53 U4 = w70.U(ih1Var3, f10);
                        sb0.d.getClass();
                        ih1Var3.g0();
                        if (ih1Var3.S) {
                            ih1Var3.k(gl2.g0);
                        } else {
                            ih1Var3.p0();
                        }
                        lo4.d(c53.t, ih1Var3, c6);
                        lo4.d(c53.s, ih1Var3, l4);
                        lo4.d(c53.u, ih1Var3, Integer.valueOf(hashCode4));
                        lo4.c(ih1Var3);
                        lo4.d(c53.r, ih1Var3, U4);
                        hn4 hn4Var3 = b4;
                        float floatValue = ((Number) hn4Var3.getValue()).floatValue();
                        um umVar3 = umVar;
                        si1 si1Var2 = si1Var;
                        s32 s32Var3 = s32Var;
                        pg1 pg1Var3 = pg1Var;
                        g70 g70Var2 = yb0.a;
                        d53 d53Var = d53.a;
                        if (floatValue < 1.0f) {
                            ih1Var3.d0(105244631);
                            s52 s52Var = umVar3.a;
                            boolean f11 = ih1Var3.f(umVar3);
                            Object P16 = ih1Var3.P();
                            if (f11 || P16 == g70Var2) {
                                P16 = new kk3((Object) umVar3, (Object) w83Var4, (byte) 8);
                                ih1Var3.m0(P16);
                            }
                            q72 q72Var = new q72(pg1Var2, (pg1) P16);
                            g53 G = u42.G(d53Var, 0.0f, f8, 0.0f, 0.0f, 13);
                            boolean f12 = ih1Var3.f(hn4Var3);
                            Object P17 = ih1Var3.P();
                            if (f12 || P17 == g70Var2) {
                                P17 = new dl(hn4Var3, b5);
                                ih1Var3.m0(P17);
                            }
                            g53 r = d7.r(n63.C(n63.C(G, (bg1) P17), new w5((byte) 21)), new gl(z10 ? 0.5f : 0.0f, b5));
                            bg1 bg1Var5 = bg1Var2;
                            boolean f13 = ih1Var3.f(bg1Var5);
                            Object P18 = ih1Var3.P();
                            if (f13 || P18 == g70Var2) {
                                hn4Var2 = hn4Var3;
                                P18 = new kl((Object) bg1Var5, (Object) w83Var7, (Object) w83Var6, (byte) 3);
                                ih1Var3.m0(P18);
                            } else {
                                hn4Var2 = hn4Var3;
                            }
                            umVar2 = umVar3;
                            g70Var = g70Var2;
                            hn4Var = hn4Var2;
                            qm.f(s52Var, a2, si1Var2, s32Var3, pg1Var3, (pg1) P18, r, 70.0f, q72Var, ih1Var3, 12582912);
                            s32Var2 = s32Var3;
                            ih1Var3 = ih1Var3;
                            ih1Var3.q(false);
                        } else {
                            umVar2 = umVar3;
                            g70Var = g70Var2;
                            hn4Var = hn4Var3;
                            s32Var2 = s32Var3;
                            ih1Var3.d0(107310626);
                            ih1Var3.q(false);
                        }
                        if (((Number) hn4Var.getValue()).floatValue() > 0.0f) {
                            ih1Var3.d0(107364442);
                            s52 s52Var2 = umVar2.c;
                            g53 G2 = u42.G(d53Var, 0.0f, f9, 0.0f, 0.0f, 13);
                            boolean f14 = ih1Var3.f(hn4Var);
                            Object P19 = ih1Var3.P();
                            if (f14 || P19 == g70Var) {
                                P19 = new dl(hn4Var, (byte) 1);
                                ih1Var3.m0(P19);
                            }
                            qm.g(s52Var2, s32Var2, pg1Var3, si1Var2, n63.C(G2, (bg1) P19), ih1Var3, 0);
                            ih1Var3.q(false);
                        } else {
                            ih1Var3.d0(107710402);
                            ih1Var3.q(false);
                        }
                        ih1Var3.q(true);
                    } else {
                        ih1Var3.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, 56);
            ih1Var.q(true);
            final w83 w83Var8 = w83Var3;
            final re reVar3 = reVar;
            ih1Var2 = ih1Var;
            b33.a(t11Var.a(new b80(j)), d7.I(85424780, new pg1() { // from class: ul
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.pg1
                public final Object f(Object obj3, Object obj4) {
                    ne0 ne0Var2;
                    Object obj5;
                    ih1 ih1Var3 = (ih1) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    byte b5 = 0;
                    if (ih1Var3.U(intValue & 1, (intValue & 3) != 2)) {
                        d53 d53Var = d53.a;
                        boolean z11 = z10;
                        float f8 = d2;
                        jk2 jk2Var3 = jk2Var2;
                        g70 g70Var = yb0.a;
                        if (z11 && ((Number) b4.getValue()).floatValue() < 1.0f && a2.a()) {
                            ih1Var3.d0(-2025622195);
                            g53 G = u42.G(th4.d(d53Var, 1.0f), 0.0f, f8 + 28.0f, 0.0f, 0.0f, 13);
                            float f9 = 48.0f + ip1.p;
                            g53 e2 = th4.e(G, f9);
                            zf1 zf1Var7 = zf1Var;
                            boolean f10 = ih1Var3.f(zf1Var7);
                            Object P16 = ih1Var3.P();
                            if (f10 || P16 == g70Var) {
                                P16 = new al(zf1Var7, (byte) 0);
                                ih1Var3.m0(P16);
                            }
                            g53 C2 = n63.C(e2, (bg1) P16);
                            float f11 = ip1.m;
                            C2.getClass();
                            jk2Var3.getClass();
                            wz.a(C2.f(new s74(jk2Var3, f11, f9)), ih1Var3, 0);
                            ih1Var3.q(false);
                        } else {
                            ih1Var3.d0(-2024937002);
                            ih1Var3.q(false);
                        }
                        g53 f12 = th4.c.f(f6);
                        i33 c6 = wz.c(g70.p, false);
                        int hashCode4 = Long.hashCode(ih1Var3.T);
                        to3 l4 = ih1Var3.l();
                        g53 U4 = w70.U(ih1Var3, f12);
                        sb0.d.getClass();
                        ih1Var3.g0();
                        if (ih1Var3.S) {
                            ih1Var3.k(gl2.g0);
                        } else {
                            ih1Var3.p0();
                        }
                        lo4.d(c53.t, ih1Var3, c6);
                        lo4.d(c53.s, ih1Var3, l4);
                        lo4.d(c53.u, ih1Var3, Integer.valueOf(hashCode4));
                        lo4.c(ih1Var3);
                        lo4.d(c53.r, ih1Var3, U4);
                        um umVar2 = umVar;
                        String str = umVar2.b;
                        w83 w83Var9 = w83Var8;
                        boolean booleanValue3 = ((Boolean) w83Var9.getValue()).booleanValue();
                        si1 si1Var2 = si1Var;
                        if (!z11) {
                            jk2Var3 = si1Var2;
                        }
                        Object P17 = ih1Var3.P();
                        if (P17 == g70Var) {
                            P17 = new tc(w83Var9, (byte) 1);
                            ih1Var3.m0(P17);
                        }
                        ih1 ih1Var4 = ih1Var3;
                        qm.d(str, booleanValue3, jk2Var3, (zf1) P17, bg1Var, zf1Var4, u42.G(d53Var, 0.0f, f8, 0.0f, 0.0f, 13), ih1Var4, 3072);
                        ih1Var4.q(true);
                        gq2 gq2Var2 = (gq2) w83Var6.getValue();
                        if (gq2Var2 == null) {
                            ih1Var4.d0(-2024384087);
                            ih1Var4.q(false);
                        } else {
                            ih1Var4.d0(-2024384086);
                            Iterator<E> it = umVar2.a.iterator();
                            while (true) {
                                ne0Var2 = null;
                                if (!it.hasNext()) {
                                    obj5 = null;
                                    break;
                                }
                                obj5 = it.next();
                                if (x92.j(((gq2) obj5).a, gq2Var2.a)) {
                                    break;
                                }
                            }
                            gq2 gq2Var3 = (gq2) obj5;
                            Boolean valueOf2 = Boolean.valueOf(gq2Var3 == null);
                            boolean f13 = ih1Var4.f(gq2Var3);
                            zf1 zf1Var8 = zf1Var3;
                            boolean f14 = f13 | ih1Var4.f(zf1Var8);
                            Object P18 = ih1Var4.P();
                            if (f14 || P18 == g70Var) {
                                P18 = new hm(gq2Var3, zf1Var8, ne0Var2, b5);
                                ih1Var4.m0(P18);
                            }
                            kp0.n((pg1) P18, ih1Var4, valueOf2);
                            if (gq2Var3 != null) {
                                gq2Var2 = gq2Var3;
                            }
                            vy3 vy3Var = (vy3) w83Var7.getValue();
                            re reVar4 = reVar3;
                            boolean h4 = ih1Var4.h(reVar4);
                            Object P19 = ih1Var4.P();
                            if (h4 || P19 == g70Var) {
                                P19 = new bl(reVar4, (byte) 0);
                                ih1Var4.m0(P19);
                            }
                            qm.h(gq2Var2, s32Var, pg1Var, vy3Var, (zf1) P19, zf1Var8, si1Var2, bg1Var3, ih1Var4, 0);
                            ih1Var4 = ih1Var4;
                            ih1Var4.q(false);
                        }
                        w83 w83Var10 = w83Var4;
                        b33.e((dm3) w83Var10.getValue(), null, false, d7.I(1364046490, new cl(bg1Var4, si1Var2, w83Var10, b5), ih1Var4), ih1Var4, 3072, 6);
                    } else {
                        ih1Var3.X();
                    }
                    return t45.a;
                }
            }, ih1Var2), ih1Var2, 56);
            ih1Var2.q(true);
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new pg1() { // from class: xl
                @Override // defpackage.pg1
                public final Object f(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int Z = e44.Z(i | 1);
                    int Z2 = e44.Z(i2);
                    qm.a(um.this, si1Var, s32Var, bg1Var, pg1Var, g53Var, z, bg1Var2, bg1Var3, zf1Var, pg1Var2, bg1Var4, (ih1) obj3, Z, Z2);
                    return t45.a;
                }
            };
        }
    }

    public static final void b(List list, s32 s32Var, float f2, final q72 q72Var, ih1 ih1Var, int i) {
        eb0 eb0Var;
        zf1 zf1Var;
        char c2;
        eb0 eb0Var2 = c53.r;
        eb0 eb0Var3 = c53.u;
        eb0 eb0Var4 = c53.s;
        eb0 eb0Var5 = c53.t;
        ih1Var.e0(685501713);
        s32 s32Var2 = s32Var;
        int i2 = i | (ih1Var.f(list) ? 4 : 2) | (ih1Var.f(s32Var2) ? 32 : 16) | (ih1Var.c(f2) ? 256 : 128) | (ih1Var.f(q72Var) ? 2048 : 1024);
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            y80 a2 = w80.a(new np(12.0f, true, new kp((byte) 0)), g70.B, ih1Var, 6);
            int i3 = i2;
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            d53 d53Var = d53.a;
            g53 U = w70.U(ih1Var, d53Var);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z = ih1Var.S;
            zf1 zf1Var2 = gl2.g0;
            if (z) {
                ih1Var.k(zf1Var2);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var5, ih1Var, a2);
            lo4.d(eb0Var4, ih1Var, l);
            ru3.u(hashCode, ih1Var, eb0Var3, ih1Var);
            lo4.d(eb0Var2, ih1Var, U);
            ih1Var.d0(1966549320);
            ArrayList o0 = v70.o0(v70.K0(list, 4), 2);
            int size = o0.size();
            int i4 = 0;
            while (i4 < size) {
                int i5 = i4 + 1;
                List list2 = (List) o0.get(i4);
                u44 a3 = t44.a(new np(12.0f, true, new kp((byte) 0)), g70.y, ih1Var, 6);
                eb0 eb0Var6 = eb0Var3;
                int hashCode2 = Long.hashCode(ih1Var.T);
                to3 l2 = ih1Var.l();
                g53 U2 = w70.U(ih1Var, d53Var);
                sb0.d.getClass();
                ih1Var.g0();
                if (ih1Var.S) {
                    ih1Var.k(zf1Var2);
                } else {
                    ih1Var.p0();
                }
                lo4.d(eb0Var5, ih1Var, a3);
                lo4.d(eb0Var4, ih1Var, l2);
                eb0 eb0Var7 = eb0Var6;
                ru3.u(hashCode2, ih1Var, eb0Var7, ih1Var);
                lo4.d(eb0Var2, ih1Var, U2);
                ih1Var.d0(795313832);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    final kf2 kf2Var = (kf2) it.next();
                    Object P = ih1Var.P();
                    Object obj = yb0.a;
                    if (P == obj) {
                        P = ux5.x(vy3.e);
                        ih1Var.m0(P);
                    }
                    final w83 w83Var = (w83) P;
                    eb0 eb0Var8 = eb0Var2;
                    Object P2 = ih1Var.P();
                    if (P2 == obj) {
                        P2 = ru3.e(ih1Var);
                    }
                    u73 u73Var = (u73) P2;
                    Iterator it2 = it;
                    String b2 = lw6.b(kf2Var, ih1Var);
                    eb0 eb0Var9 = eb0Var7;
                    Object P3 = ih1Var.P();
                    if (P3 == obj) {
                        eb0Var = eb0Var4;
                        P3 = new uc(w83Var, (byte) 7);
                        ih1Var.m0(P3);
                    } else {
                        eb0Var = eb0Var4;
                    }
                    g53 O = o35.O(d7.F(d53Var, (bg1) P3), u73Var);
                    t34 t34Var = new t34(0);
                    int i6 = i3;
                    int i7 = i6 & 7168;
                    boolean d2 = (i7 == 2048) | ih1Var.d(kf2Var.ordinal());
                    Object P4 = ih1Var.P();
                    if (d2 || P4 == obj) {
                        zf1Var = zf1Var2;
                        final byte b3 = 0;
                        P4 = new zf1() { // from class: bm
                            @Override // defpackage.zf1
                            public final Object a() {
                                byte b4 = b3;
                                t45 t45Var = t45.a;
                                w83 w83Var2 = w83Var;
                                kf2 kf2Var2 = kf2Var;
                                q72 q72Var2 = q72Var;
                                switch (b4) {
                                    case u42.s /* 0 */:
                                        ((pg1) q72Var2.q).f(kf2Var2, (vy3) w83Var2.getValue());
                                        break;
                                    default:
                                        ((pg1) q72Var2.p).f(kf2Var2, (vy3) w83Var2.getValue());
                                        break;
                                }
                                return t45Var;
                            }
                        };
                        ih1Var.m0(P4);
                    } else {
                        zf1Var = zf1Var2;
                    }
                    zf1 zf1Var3 = (zf1) P4;
                    boolean d3 = (i7 == 2048) | ih1Var.d(kf2Var.ordinal());
                    Object P5 = ih1Var.P();
                    if (d3 || P5 == obj) {
                        final byte b4 = 1;
                        P5 = new zf1() { // from class: bm
                            @Override // defpackage.zf1
                            public final Object a() {
                                byte b42 = b4;
                                t45 t45Var = t45.a;
                                w83 w83Var2 = w83Var;
                                kf2 kf2Var2 = kf2Var;
                                q72 q72Var2 = q72Var;
                                switch (b42) {
                                    case u42.s /* 0 */:
                                        ((pg1) q72Var2.q).f(kf2Var2, (vy3) w83Var2.getValue());
                                        break;
                                    default:
                                        ((pg1) q72Var2.p).f(kf2Var2, (vy3) w83Var2.getValue());
                                        break;
                                }
                                return t45Var;
                            }
                        };
                        ih1Var.m0(P5);
                    }
                    g53 r = e44.r(O, u73Var, false, t34Var, zf1Var3, (zf1) P5, 428);
                    boolean f3 = ih1Var.f(b2);
                    Object P6 = ih1Var.P();
                    if (f3 || P6 == obj) {
                        c2 = 6;
                        P6 = new ti(b2, (byte) 6);
                        ih1Var.m0(P6);
                    } else {
                        c2 = 6;
                    }
                    rk.b(kf2Var, s32Var2, f2, kp0.V(va4.b(r, false, (bg1) P6), "libraryFeature_" + kf2Var.name()), ih1Var, i6 & 1008, 0);
                    s32Var2 = s32Var;
                    zf1Var2 = zf1Var;
                    eb0Var2 = eb0Var8;
                    it = it2;
                    eb0Var7 = eb0Var9;
                    i3 = i6;
                    eb0Var4 = eb0Var;
                }
                ih1Var.q(false);
                ih1Var.q(true);
                s32Var2 = s32Var;
                eb0Var2 = eb0Var2;
                i4 = i5;
                eb0Var3 = eb0Var7;
                i3 = i3;
                eb0Var4 = eb0Var4;
            }
            ih1Var.q(false);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new cm(list, s32Var, f2, q72Var, i);
        }
    }

    public static final void c(String str, si1 si1Var, bg1 bg1Var, ih1 ih1Var, int i) {
        boolean z;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(410943540);
        int i2 = i | (ih1Var2.f(str) ? 4 : 2) | (ih1Var2.f(si1Var) ? 32 : 16) | (ih1Var2.h(bg1Var) ? 256 : 128);
        if (ih1Var2.U(i2 & 1, (i2 & 147) != 146)) {
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ux5.x(vy3.e);
                ih1Var2.m0(P);
            }
            w83 w83Var = (w83) P;
            Object P2 = ih1Var2.P();
            if (P2 == g70Var) {
                P2 = ru3.e(ih1Var2);
            }
            u73 u73Var = (u73) P2;
            y80 a2 = w80.a(new np(8.0f, true, new kp((byte) 0)), g70.C, ih1Var2, 54);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            d53 d53Var = d53.a;
            g53 U = w70.U(ih1Var2, d53Var);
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
            g53 b2 = sv0.b(th4.d(d53Var, 1.0f), 1.0f);
            Object P3 = ih1Var2.P();
            byte b3 = 5;
            if (P3 == g70Var) {
                P3 = new uc(w83Var, b3);
                ih1Var2.m0(P3);
            }
            g53 O = o35.O(d7.F(b2, (bg1) P3), u73Var);
            t34 t34Var = new t34(0);
            boolean z2 = (i2 & 896) == 256;
            Object P4 = ih1Var2.P();
            if (z2 || P4 == g70Var) {
                z = true;
                P4 = new uj(bg1Var, w83Var, (byte) 1);
                ih1Var2.m0(P4);
            } else {
                z = true;
            }
            g53 o = e44.o(O, u73Var, false, t34Var, (zf1) P4, 12);
            int i3 = i2 & 14;
            boolean z3 = i3 == 4 ? z : false;
            Object P5 = ih1Var2.P();
            if (z3 || P5 == g70Var) {
                P5 = new ti(str, (byte) 5);
                ih1Var2.m0(P5);
            }
            d7.b(si1Var, kp0.V(va4.b(o, false, (bg1) P5), "appLibraryHidden"), new vn1(30.0f), b33.P(ih1Var2), g70.t, null, null, new b80(b80.d), kw5.b, ih1Var2, ((i2 >> 3) & 14) | 113270784, 96);
            iw4 a3 = iw4.a(uo.k, 0L, 0L, null, null, 0L, li5.s, 0L, null, 0, 16769023);
            Object P6 = ih1Var2.P();
            if (P6 == g70Var) {
                P6 = new w5((byte) 27);
                ih1Var2.m0(P6);
            }
            nv4.b(str, va4.a(d53Var, (bg1) P6), 0L, 0L, 0L, null, 0L, 0, false, 1, 0, a3, ih1Var, i3, 24576, 114684);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new kl((byte) 4, i, str, si1Var, bg1Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(String str, boolean z, si1 si1Var, zf1 zf1Var, bg1 bg1Var, zf1 zf1Var2, g53 g53Var, ih1 ih1Var, int i) {
        ih1 ih1Var2;
        int i2;
        byte b2;
        float f2;
        ih1Var.e0(1577268446);
        int i3 = i | (ih1Var.f(str) ? 4 : 2) | (ih1Var.g(z) ? 32 : 16) | (ih1Var.f(si1Var) ? 256 : 128) | (ih1Var.h(bg1Var) ? 16384 : 8192) | (ih1Var.h(zf1Var2) ? 131072 : 65536) | (ih1Var.f(g53Var) ? 1048576 : 524288);
        if (ih1Var.U(i3 & 1, (599187 & i3) != 599186)) {
            String d2 = ho4.d(2131755477, ih1Var);
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = new qc1();
                ih1Var.m0(P);
            }
            qc1 qc1Var = (qc1) P;
            Object P2 = ih1Var.P();
            if (P2 == obj) {
                P2 = ru3.e(ih1Var);
            }
            u73 u73Var = (u73) P2;
            dn1 T = or4.T(u73Var, ih1Var);
            Boolean valueOf = Boolean.valueOf(z);
            boolean z2 = (i3 & 112) == 32;
            Object P3 = ih1Var.P();
            ne0 ne0Var = null;
            if (z2 || P3 == obj) {
                P3 = new im(z, qc1Var, ne0Var, (byte) 0);
                ih1Var.m0(P3);
            }
            kp0.n((pg1) P3, ih1Var, valueOf);
            float f3 = z ? 1.0f : 0.0f;
            qk0 qk0Var = to.a;
            hn4 b3 = te.b(f3, or4.c0(1.0f, 354.0f, null, 4), "field", ih1Var, 3072, 20);
            boolean z3 = ih1Var.j(qc0.n) == pk2.p;
            Object P4 = ih1Var.P();
            if (P4 == obj) {
                i2 = 0;
                P4 = ru3.f(0, ih1Var);
            } else {
                i2 = 0;
            }
            qm3 qm3Var = (qm3) P4;
            Object P5 = ih1Var.P();
            if (P5 == obj) {
                P5 = ru3.f(i2, ih1Var);
            }
            qm3 qm3Var2 = (qm3) P5;
            g53 F = u42.F(th4.d(g53Var, 1.0f), 26.0f, 28.0f, 26.0f, 22.0f);
            u44 a2 = t44.a(x92.a, g70.z, ih1Var, 48);
            boolean z4 = z3;
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, F);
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
            g53 e2 = th4.e(new wl2(1.0f, true), 48.0f);
            Object P6 = ih1Var.P();
            if (P6 == obj) {
                b2 = 0;
                P6 = new hl(qm3Var, b2);
                ih1Var.m0(P6);
            } else {
                b2 = 0;
            }
            g53 Q = kp0.Q(e2, (bg1) P6);
            d53 d53Var = d53.a;
            boolean z5 = b2;
            ih1 ih1Var3 = ih1Var;
            d7.b(si1Var, kp0.V(Q.f(z ? d53Var : e44.o(or4.A(d53Var, T), u73Var, false, new t34(b2), zf1Var, 12)), "appLibraryField"), un1.a, fo1.a(b33.i0(0.0f, ih1Var, 48, 1), b80.d, 0.08f, ip1.m, ip1.n, ip1.o, 0.0f, 0.0f, 0.0f, 0.5f, 0.0f, 0.0f, 0.0f, 0.0f, ip1.u, ip1.t, null, 0.0f, 0.0f, null, 0L, 1019616), z ? g70.s : g70.t, T, null, null, d7.I(947972637, new qf0(z, b3, z4, qm3Var2, qm3Var, str, d2, qc1Var, bg1Var), ih1Var3), ih1Var3, ((i3 >> 6) & 14) | 100663680, 192);
            if (z) {
                f2 = 0.0f;
            } else {
                f2 = 0.0f;
                if (((Number) b3.getValue()).floatValue() <= 0.0f) {
                    ih1Var3.d0(-1250608248);
                    ih1Var3.q(z5);
                    ih1Var3.q(true);
                    ih1Var2 = ih1Var3;
                }
            }
            ih1Var3.d0(-1251921935);
            Object P7 = ih1Var3.P();
            if (P7 == obj) {
                P7 = ru3.e(ih1Var3);
            }
            u73 u73Var2 = (u73) P7;
            w83 a3 = az5.a(u73Var2, ih1Var3);
            String d3 = ho4.d(2131755479, ih1Var3);
            iw4 a4 = iw4.a(uo.f, 0L, 0L, null, null, 0L, li5.s, 0L, null, 0, 16769023);
            boolean f4 = ih1Var3.f(b3);
            Object P8 = ih1Var3.P();
            if (f4 || P8 == obj) {
                P8 = new il(b3, z5 ? (byte) 1 : (byte) 0);
                ih1Var3.m0(P8);
            }
            g53 g53Var2 = d53Var;
            g53 z6 = u42.z(g53Var2, (qg1) P8);
            boolean f5 = ih1Var3.f(b3) | ih1Var3.f(a3);
            Object P9 = ih1Var3.P();
            if (f5 || P9 == obj) {
                P9 = new jl(b3, a3, z5 ? (byte) 1 : (byte) 0);
                ih1Var3.m0(P9);
            }
            g53 C = n63.C(z6, (bg1) P9);
            if (z) {
                g53Var2 = e44.o(g53Var2, u73Var2, false, new t34(z5 ? 1 : 0), zf1Var2, 12);
            }
            nv4.b(d3, u42.E(C.f(g53Var2), f2, 12.0f, 1), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, a4, ih1Var3, 0, 0, 131068);
            ih1Var3.q(z5);
            ih1Var3.q(true);
            ih1Var2 = ih1Var3;
        } else {
            ih1 ih1Var4 = ih1Var;
            ih1Var4.X();
            ih1Var2 = ih1Var4;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new ii(str, z, si1Var, zf1Var, bg1Var, zf1Var2, g53Var, i);
        }
    }

    public static final void e(final gq2 gq2Var, final si1 si1Var, final s32 s32Var, final pg1 pg1Var, final pg1 pg1Var2, final q72 q72Var, ih1 ih1Var, final int i) {
        ey3 u;
        pg1 pg1Var3;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-680993228);
        int i2 = (ih1Var2.f(q72Var) ? 131072 : 65536) | i | (ih1Var2.f(gq2Var) ? 4 : 2) | (ih1Var2.f(si1Var) ? 32 : 16) | (ih1Var2.f(s32Var) ? 256 : 128) | (ih1Var2.h(pg1Var) ? 2048 : 1024) | (ih1Var2.h(pg1Var2) ? 16384 : 8192);
        if (ih1Var2.U(i2 & 1, (74899 & i2) != 74898)) {
            String l = l(gq2Var.a, ih1Var2);
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ux5.x(vy3.e);
                ih1Var2.m0(P);
            }
            w83 w83Var = (w83) P;
            if (x92.j(gq2Var.a, iq2.a)) {
                ih1Var2.d0(1956611705);
                boolean z = ((57344 & i2) == 16384) | ((i2 & 14) == 4);
                Object P2 = ih1Var2.P();
                if (z || P2 == g70Var) {
                    P2 = new m(pg1Var2, gq2Var, (byte) 5);
                    ih1Var2.m0(P2);
                }
                c(l, si1Var, (bg1) P2, ih1Var2, i2 & 112);
                ih1Var2.q(false);
                u = ih1Var2.u();
                if (u != null) {
                    final byte b2 = 0;
                    pg1Var3 = new pg1(gq2Var, si1Var, s32Var, pg1Var, pg1Var2, q72Var, i, b2) { // from class: vl
                        public final /* synthetic */ byte o;
                        public final /* synthetic */ gq2 p;
                        public final /* synthetic */ si1 q;
                        public final /* synthetic */ s32 r;
                        public final /* synthetic */ pg1 s;
                        public final /* synthetic */ pg1 t;
                        public final /* synthetic */ q72 u;

                        {
                            this.o = b2;
                        }

                        @Override // defpackage.pg1
                        public final Object f(Object obj, Object obj2) {
                            byte b3 = this.o;
                            t45 t45Var = t45.a;
                            switch (b3) {
                                case u42.s /* 0 */:
                                    ((Integer) obj2).getClass();
                                    int Z = e44.Z(1);
                                    qm.e(this.p, this.q, this.r, this.s, this.t, this.u, (ih1) obj, Z);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int Z2 = e44.Z(1);
                                    qm.e(this.p, this.q, this.r, this.s, this.t, this.u, (ih1) obj, Z2);
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    u.d = pg1Var3;
                }
                return;
            }
            ih1Var2.d0(1956693390);
            ih1Var2.q(false);
            y80 a2 = w80.a(new np(8.0f, true, new kp((byte) 0)), g70.C, ih1Var2, 54);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            d53 d53Var = d53.a;
            g53 U = w70.U(ih1Var2, d53Var);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, a2);
            lo4.d(c53.s, ih1Var2, l2);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U);
            g53 b3 = sv0.b(th4.d(d53Var, 1.0f), 1.0f);
            Object P3 = ih1Var2.P();
            byte b4 = 3;
            if (P3 == g70Var) {
                P3 = new uc(w83Var, b4);
                ih1Var2.m0(P3);
            }
            g53 F = d7.F(b3, (bg1) P3);
            boolean f2 = ih1Var2.f(l);
            Object P4 = ih1Var2.P();
            if (f2 || P4 == g70Var) {
                P4 = new ti(l, (byte) 4);
                ih1Var2.m0(P4);
            }
            d7.b(si1Var, va4.b(F, false, (bg1) P4), new vn1(30.0f), b33.P(ih1Var2), null, null, null, new b80(b80.d), d7.I(-1063623321, new wl(gq2Var, s32Var, q72Var, pg1Var, l, pg1Var2, w83Var, (byte) 0), ih1Var2), ih1Var2, ((i2 >> 3) & 14) | 113246208, 112);
            iw4 a3 = iw4.a(uo.k, 0L, 0L, null, null, 0L, li5.s, 0L, null, 0, 16769023);
            Object P5 = ih1Var2.P();
            if (P5 == g70Var) {
                P5 = new w5((byte) 25);
                ih1Var2.m0(P5);
            }
            nv4.b(l, va4.a(d53Var, (bg1) P5), 0L, 0L, 0L, null, 0L, 2, false, 1, 0, a3, ih1Var, 0, 24960, 110588);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        u = ih1Var2.u();
        if (u != null) {
            final byte b5 = 1;
            pg1Var3 = new pg1(gq2Var, si1Var, s32Var, pg1Var, pg1Var2, q72Var, i, b5) { // from class: vl
                public final /* synthetic */ byte o;
                public final /* synthetic */ gq2 p;
                public final /* synthetic */ si1 q;
                public final /* synthetic */ s32 r;
                public final /* synthetic */ pg1 s;
                public final /* synthetic */ pg1 t;
                public final /* synthetic */ q72 u;

                {
                    this.o = b5;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    byte b32 = this.o;
                    t45 t45Var = t45.a;
                    switch (b32) {
                        case u42.s /* 0 */:
                            ((Integer) obj2).getClass();
                            int Z = e44.Z(1);
                            qm.e(this.p, this.q, this.r, this.s, this.t, this.u, (ih1) obj, Z);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int Z2 = e44.Z(1);
                            qm.e(this.p, this.q, this.r, this.s, this.t, this.u, (ih1) obj, Z2);
                            break;
                    }
                    return t45Var;
                }
            };
            u.d = pg1Var3;
        }
    }

    public static final void f(List list, ym2 ym2Var, si1 si1Var, s32 s32Var, pg1 pg1Var, pg1 pg1Var2, g53 g53Var, float f2, q72 q72Var, ih1 ih1Var, int i) {
        Object olVar;
        gk3 gk3Var;
        zt1 zt1Var;
        ih1Var.e0(1703234428);
        int i2 = i | (ih1Var.f(list) ? 4 : 2) | (ih1Var.f(ym2Var) ? 32 : 16) | (ih1Var.f(si1Var) ? 256 : 128) | (ih1Var.f(s32Var) ? 2048 : 1024) | (ih1Var.h(pg1Var) ? 16384 : 8192) | (ih1Var.h(pg1Var2) ? 131072 : 65536) | (ih1Var.f(g53Var) ? 1048576 : 524288) | (ih1Var.f(q72Var) ? 67108864 : 33554432);
        if (ih1Var.U(i2 & 1, (i2 & 38347923) != 38347922)) {
            zt1 zt1Var2 = new zt1(2);
            g53 V = kp0.V(g53Var.f(th4.c), "appLibraryGrid");
            gk3 gk3Var2 = new gk3(26.0f, f2, 26.0f, 120.0f);
            np npVar = new np(21.0f, true, new kp((byte) 0));
            np npVar2 = new np(16.0f, true, new kp((byte) 0));
            boolean z = ((i2 & 896) == 256) | ((i2 & 14) == 4) | ((i2 & 7168) == 2048) | ((57344 & i2) == 16384) | ((458752 & i2) == 131072) | ((234881024 & i2) == 67108864);
            Object P = ih1Var.P();
            if (z || P == yb0.a) {
                gk3Var = gk3Var2;
                zt1Var = zt1Var2;
                olVar = new ol(list, si1Var, s32Var, pg1Var, pg1Var2, q72Var, (byte) 0);
                ih1Var.m0(olVar);
            } else {
                olVar = P;
                zt1Var = zt1Var2;
                gk3Var = gk3Var2;
            }
            h27.a(zt1Var, V, ym2Var, gk3Var, npVar2, npVar, null, false, null, (bg1) olVar, ih1Var, ((i2 << 3) & 896) | 1769472, 912);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pl(list, ym2Var, si1Var, s32Var, pg1Var, pg1Var2, g53Var, f2, q72Var, i);
        }
    }

    public static final void g(final List list, final s32 s32Var, final pg1 pg1Var, si1 si1Var, g53 g53Var, ih1 ih1Var, int i) {
        int G;
        char upperCase;
        Object obj;
        ih1Var.e0(-520167744);
        int i2 = i | (ih1Var.f(list) ? 4 : 2) | (ih1Var.f(s32Var) ? 32 : 16) | (ih1Var.h(pg1Var) ? 256 : 128) | (ih1Var.f(si1Var) ? 2048 : 1024) | (ih1Var.f(g53Var) ? 16384 : 8192);
        if (ih1Var.U(i2 & 1, (i2 & 9363) != 9362)) {
            bp2 a2 = dp2.a(0, 3, ih1Var);
            Object P = ih1Var.P();
            Object obj2 = yb0.a;
            if (P == obj2) {
                P = kp0.y(ih1Var);
                ih1Var.m0(P);
            }
            Object obj3 = (ai0) P;
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object P2 = ih1Var.P();
            Object obj4 = P2;
            if (z || P2 == obj2) {
                List list2 = list;
                ArrayList arrayList = new ArrayList(w70.s(list2, 10));
                Iterator it = list2.iterator();
                while (true) {
                    Character ch = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    String str = ((bk) it.next()).b;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= str.length()) {
                            break;
                        }
                        char charAt = str.charAt(i4);
                        if (!or4.H(charAt)) {
                            ch = Character.valueOf(charAt);
                            break;
                        }
                        i4++;
                    }
                    String str2 = "#";
                    if (ch != null && 'A' <= (upperCase = Character.toUpperCase(ch.charValue())) && upperCase < '[') {
                        str2 = String.valueOf(upperCase);
                    }
                    arrayList.add(str2);
                }
                s52 s52Var = c;
                ArrayList arrayList2 = new ArrayList(w70.s(s52Var, 10));
                Iterator<E> it2 = s52Var.iterator();
                while (it2.hasNext()) {
                    int indexOf = s52Var.indexOf((String) it2.next());
                    int size = arrayList.size();
                    int i5 = 0;
                    int i6 = 0;
                    while (true) {
                        if (i5 >= size) {
                            i6 = -1;
                            break;
                        }
                        Object obj5 = arrayList.get(i5);
                        i5++;
                        int i7 = size;
                        if (s52Var.indexOf((String) obj5) >= indexOf) {
                            break;
                        }
                        i6++;
                        size = i7;
                    }
                    Integer valueOf = Integer.valueOf(i6);
                    if (i6 < 0) {
                        valueOf = null;
                    }
                    if (valueOf != null) {
                        G = valueOf.intValue();
                    } else {
                        G = w70.G(list);
                        if (G < 0) {
                            G = 0;
                        }
                    }
                    arrayList2.add(Integer.valueOf(G));
                }
                ih1Var.m0(arrayList2);
                obj4 = arrayList2;
            }
            Object obj6 = (List) obj4;
            boolean h = ih1Var.h(obj3) | ih1Var.f(a2) | ih1Var.h(obj6);
            Object P3 = ih1Var.P();
            if (h || P3 == obj2) {
                P3 = new rd(obj3, (Object) a2, obj6, (byte) 1);
                ih1Var.m0(P3);
            }
            bg1 bg1Var = (bg1) P3;
            final long b2 = b80.b(0.14f, b80.d);
            ww3 ww3Var = qc0.h;
            final float D = ((tu0) ih1Var.j(ww3Var)).D(65.0f);
            final float D2 = ((tu0) ih1Var.j(ww3Var)).D(1.0f);
            c81 c81Var = th4.c;
            g53 C = or4.C(g53Var.f(c81Var));
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, C);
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
            g53 V = kp0.V(c81Var, "appLibraryList");
            gk3 c3 = u42.c(26.0f, 0.0f, 10);
            boolean c4 = (i3 == 4) | ih1Var.c(D) | ih1Var.c(D2) | ((i2 & 896) == 256) | ((i2 & 112) == 32);
            Object P4 = ih1Var.P();
            if (c4 || P4 == obj2) {
                obj = obj2;
                Object obj7 = new bg1() { // from class: ll
                    @Override // defpackage.bg1
                    public final Object k(Object obj8) {
                        ro2 ro2Var = (ro2) obj8;
                        ro2Var.getClass();
                        w5 w5Var = new w5((byte) 24);
                        List list3 = list;
                        ro2Var.d0(list3.size(), new na(w5Var, list3, (byte) 5), new jj(list3, (byte) 3), new ab0(802480018, true, new nm(list3, D, D2, pg1Var, b2, s32Var)));
                        return t45.a;
                    }
                };
                ih1Var.m0(obj7);
                P4 = obj7;
            } else {
                obj = obj2;
            }
            Object obj8 = obj;
            byte b3 = 0;
            f27.a(390, 504, null, null, null, (bg1) P4, ih1Var, a2, V, null, c3, false);
            if (list.isEmpty()) {
                ih1Var.d0(1260352168);
                ih1Var.q(false);
            } else {
                ih1Var.d0(1259953353);
                boolean f2 = ih1Var.f(bg1Var);
                Object P5 = ih1Var.P();
                if (f2 || P5 == obj8) {
                    P5 = new ml(bg1Var, b3);
                    ih1Var.m0(P5);
                }
                s52 s52Var2 = c;
                l37.a(s52Var2, (bg1) P5, si1Var, s52Var2, b00.a.a(d53.a, g70.u), ih1Var, ((i2 >> 3) & 896) | 3078, 0);
                ih1Var.q(false);
            }
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new nl(list, s32Var, pg1Var, si1Var, g53Var, i, (byte) 0);
        }
    }

    public static final void h(final gq2 gq2Var, final s32 s32Var, final pg1 pg1Var, final vy3 vy3Var, final zf1 zf1Var, zf1 zf1Var2, final si1 si1Var, final bg1 bg1Var, ih1 ih1Var, int i) {
        boolean z;
        ih1Var.e0(-249000362);
        int i2 = i | (ih1Var.f(gq2Var) ? 4 : 2) | (ih1Var.f(s32Var) ? 32 : 16) | (ih1Var.h(pg1Var) ? 256 : 128) | (ih1Var.f(vy3Var) ? 2048 : 1024) | (ih1Var.h(zf1Var) ? 16384 : 8192) | (ih1Var.h(zf1Var2) ? 131072 : 65536) | (ih1Var.f(si1Var) ? 1048576 : 524288) | (ih1Var.h(bg1Var) ? 8388608 : 4194304);
        if (ih1Var.U(i2 & 1, (4793491 & i2) != 4793490)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ux5.x(vy3.e);
                ih1Var.m0(P);
            }
            final w83 w83Var = (w83) P;
            final boolean booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
            Object P2 = ih1Var.P();
            pg1 pg1Var2 = null;
            if (P2 == g70Var) {
                P2 = ux5.x(null);
                ih1Var.m0(P2);
            }
            final w83 w83Var2 = (w83) P2;
            if (x92.j(gq2Var.a, iq2.a)) {
                ih1Var.d0(-560680511);
                Object P3 = ih1Var.P();
                if (P3 == g70Var) {
                    z = false;
                    P3 = new el(w83Var2, (byte) 0);
                    ih1Var.m0(P3);
                } else {
                    z = false;
                }
                pg1Var2 = (pg1) P3;
            } else {
                z = false;
                ih1Var.d0(-560633113);
            }
            ih1Var.q(z);
            WeakHashMap weakHashMap = lf5.w;
            final float d2 = n63.i(wn4.c(ih1Var).f, ih1Var).d();
            c81 c81Var = th4.c;
            Object P4 = ih1Var.P();
            if (P4 == g70Var) {
                P4 = new uc(w83Var, (byte) 2);
                ih1Var.m0(P4);
            }
            g53 F = d7.F(c81Var, (bg1) P4);
            boolean z2 = (i2 & 458752) == 131072;
            Object P5 = ih1Var.P();
            if (z2 || P5 == g70Var) {
                P5 = new om(zf1Var2, (byte) 0);
                ih1Var.m0(P5);
            }
            final pg1 pg1Var3 = pg1Var2;
            ux5.a(kp0.V(tq4.a(F, zf1Var2, (PointerInputEventHandler) P5), "appLibraryShelf"), null, d7.I(516650924, new qg1() { // from class: fl
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    e00 e00Var = (e00) obj;
                    ih1 ih1Var2 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    e00Var.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= ih1Var2.f(e00Var) ? 4 : 2;
                    }
                    if (ih1Var2.U(intValue & 1, (intValue & 19) != 18)) {
                        gq2 gq2Var2 = gq2.this;
                        float b2 = e00Var.b();
                        float f2 = d2;
                        float f3 = ((ey0) or4.I(new ey0(((b2 + f2) / 2.0f) - ((((100.0f * (((gq2Var2.b.size() + 3) / 4) - 1)) + 87.0f) + 64.0f) / 2.0f)), new ey0(f2 + 28.0f))).o;
                        c81 c81Var2 = th4.c;
                        zf1 zf1Var3 = zf1Var;
                        boolean f4 = ih1Var2.f(zf1Var3);
                        boolean z3 = booleanValue;
                        boolean g2 = f4 | ih1Var2.g(z3);
                        vy3 vy3Var2 = vy3Var;
                        boolean f5 = g2 | ih1Var2.f(vy3Var2);
                        Object P6 = ih1Var2.P();
                        g70 g70Var2 = yb0.a;
                        if (f5 || P6 == g70Var2) {
                            P6 = new lb(zf1Var3, z3, (Object) vy3Var2, (Object) w83Var, (byte) 1);
                            ih1Var2.m0(P6);
                        }
                        g53 G = u42.G(n63.C(c81Var2, (bg1) P6), 16.0f, f3, 16.0f, 0.0f, 8);
                        y80 a2 = w80.a(x92.b, g70.B, ih1Var2, 0);
                        int hashCode = Long.hashCode(ih1Var2.T);
                        to3 l = ih1Var2.l();
                        g53 U = w70.U(ih1Var2, G);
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
                        String l2 = qm.l(gq2Var2.a, ih1Var2);
                        iw4 a3 = iw4.a(uo.a, 0L, 0L, qe1.w, null, 0L, li5.s, 0L, null, 0, 16769019);
                        g53 G2 = u42.G(d53.a, 14.0f, 0.0f, 0.0f, 38.0f, 6);
                        Object P7 = ih1Var2.P();
                        if (P7 == g70Var2) {
                            P7 = new w5((byte) 23);
                            ih1Var2.m0(P7);
                        }
                        nv4.b(l2, va4.b(G2, false, (bg1) P7), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, a3, ih1Var2, 0, 0, 131068);
                        WeakHashMap weakHashMap2 = lf5.w;
                        float c2 = n63.i(wn4.c(ih1Var2).e, ih1Var2).c() + 24.0f;
                        zt1 zt1Var = new zt1(4);
                        byte b3 = 1;
                        np npVar = new np(12.0f, true, new kp((byte) 0));
                        gk3 c3 = u42.c(0.0f, c2, 7);
                        boolean f6 = ih1Var2.f(gq2Var2);
                        s32 s32Var2 = s32Var;
                        boolean f7 = f6 | ih1Var2.f(s32Var2);
                        pg1 pg1Var4 = pg1Var;
                        boolean f8 = f7 | ih1Var2.f(pg1Var4);
                        pg1 pg1Var5 = pg1Var3;
                        boolean f9 = f8 | ih1Var2.f(pg1Var5);
                        Object P8 = ih1Var2.P();
                        if (f9 || P8 == g70Var2) {
                            ne neVar = new ne((Object) gq2Var2, (Object) s32Var2, (Object) pg1Var4, (Object) pg1Var5, (byte) 1);
                            ih1Var2.m0(neVar);
                            P8 = neVar;
                        }
                        h27.a(zt1Var, null, null, c3, npVar, null, null, false, null, (bg1) P8, ih1Var2, 196608, 982);
                        ih1Var2.q(true);
                        w83 w83Var3 = w83Var2;
                        b33.e((dm3) w83Var3.getValue(), null, false, d7.I(-1178235042, new cl(bg1Var, si1Var, w83Var3, b3), ih1Var2), ih1Var2, 3072, 6);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, 3072, 6);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new uj1(gq2Var, s32Var, pg1Var, vy3Var, zf1Var, zf1Var2, si1Var, bg1Var, i, (byte) 1);
        }
    }

    public static final void i(bk bkVar, s32 s32Var, pg1 pg1Var, pg1 pg1Var2, ih1 ih1Var, int i) {
        ih1 ih1Var2;
        zf1 zf1Var;
        d53 d53Var;
        ih1Var.e0(-2142476882);
        int i2 = i | (ih1Var.f(bkVar) ? 4 : 2) | (ih1Var.f(s32Var) ? 32 : 16) | (ih1Var.h(pg1Var) ? 256 : 128) | (ih1Var.h(pg1Var2) ? 2048 : 1024);
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ux5.x(vy3.e);
                ih1Var.m0(P);
            }
            w83 w83Var = (w83) P;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = ru3.e(ih1Var);
            }
            u73 u73Var = (u73) P2;
            t34 t34Var = new t34(0);
            if (pg1Var2 == null) {
                ih1Var.d0(980696364);
                ih1Var.q(false);
                zf1Var = null;
            } else {
                ih1Var.d0(980696365);
                boolean f2 = ((i2 & 14) == 4) | ih1Var.f(pg1Var2);
                Object P3 = ih1Var.P();
                if (f2 || P3 == g70Var) {
                    P3 = new yl(pg1Var2, bkVar, w83Var, (byte) 0);
                    ih1Var.m0(P3);
                }
                zf1Var = (zf1) P3;
                ih1Var.q(false);
            }
            zf1 zf1Var2 = zf1Var;
            int i3 = i2 & 896;
            int i4 = i2 & 14;
            boolean z = (i3 == 256) | (i4 == 4);
            Object P4 = ih1Var.P();
            if (z || P4 == g70Var) {
                P4 = new yl(pg1Var, bkVar, w83Var, (byte) 1);
                ih1Var.m0(P4);
            }
            d53 d53Var2 = d53.a;
            g53 r = e44.r(d53Var2, u73Var, false, t34Var, zf1Var2, (zf1) P4, 428);
            boolean z2 = (i4 == 4) | (i3 == 256) | ((i2 & 7168) == 2048);
            Object P5 = ih1Var.P();
            if (z2 || P5 == g70Var) {
                d53Var = d53Var2;
                ne neVar = new ne((Object) bkVar, (Object) pg1Var2, (Object) pg1Var, (Object) w83Var, (byte) 2);
                ih1Var.m0(neVar);
                P5 = neVar;
            } else {
                d53Var = d53Var2;
            }
            g53 a2 = va4.a(r, (bg1) P5);
            y80 a3 = w80.a(new np(8.0f, true, new kp((byte) 0)), g70.C, ih1Var, 54);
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
            lo4.d(c53.t, ih1Var, a3);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            Object P6 = ih1Var.P();
            if (P6 == g70Var) {
                P6 = new uc(w83Var, (byte) 4);
                ih1Var.m0(P6);
            }
            rk.a(bkVar, s32Var, o35.O(d7.F(d53Var, (bg1) P6), u73Var), 64.0f, false, ih1Var, i4 | 3072 | (i2 & 112), 16);
            nv4.b(bkVar.b, u42.E(d53Var, 4.0f, 0.0f, 2), 0L, 0L, 0L, new vs4(3), 0L, 2, false, 1, 0, iw4.a(uo.k, 0L, 0L, null, null, 0L, li5.s, 0L, null, 0, 16769023), ih1Var, 48, 24960, 109564);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new b(bkVar, s32Var, pg1Var, pg1Var2, i, (byte) 1);
        }
    }

    public static final void j(bk bkVar, s32 s32Var, float f2, pg1 pg1Var, ih1 ih1Var, int i) {
        ih1Var.e0(1116855733);
        int i2 = i | (ih1Var.f(bkVar) ? 4 : 2) | (ih1Var.f(s32Var) ? 32 : 16) | (ih1Var.c(f2) ? 256 : 128) | (ih1Var.h(pg1Var) ? 2048 : 1024);
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ux5.x(vy3.e);
                ih1Var.m0(P);
            }
            w83 w83Var = (w83) P;
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = ru3.e(ih1Var);
            }
            u73 u73Var = (u73) P2;
            Object P3 = ih1Var.P();
            if (P3 == g70Var) {
                P3 = new uc(w83Var, (byte) 6);
                ih1Var.m0(P3);
            }
            g53 O = o35.O(d7.F(d53.a, (bg1) P3), u73Var);
            t34 t34Var = new t34(0);
            int i3 = i2 & 14;
            boolean z = ((i2 & 7168) == 2048) | (i3 == 4);
            Object P4 = ih1Var.P();
            if (z || P4 == g70Var) {
                P4 = new yl(pg1Var, bkVar, w83Var, (byte) 4);
                ih1Var.m0(P4);
            }
            g53 o = e44.o(O, u73Var, false, t34Var, (zf1) P4, 12);
            boolean z2 = i3 == 4;
            Object P5 = ih1Var.P();
            if (z2 || P5 == g70Var) {
                P5 = new zl(bkVar, (byte) 0);
                ih1Var.m0(P5);
            }
            rk.a(bkVar, s32Var, va4.b(o, false, (bg1) P5), f2, false, ih1Var, (i2 & 126) | ((i2 << 3) & 7168), 16);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new am(bkVar, s32Var, f2, pg1Var, i, (byte) 0);
        }
    }

    public static final void k(List list, s32 s32Var, float f2, String str, zf1 zf1Var, ih1 ih1Var, int i) {
        ih1 ih1Var2;
        boolean z;
        ih1 ih1Var3 = ih1Var;
        eb0 eb0Var = c53.r;
        eb0 eb0Var2 = c53.u;
        eb0 eb0Var3 = c53.s;
        eb0 eb0Var4 = c53.t;
        ih1Var3.e0(-50418724);
        int i2 = i | (ih1Var3.f(list) ? 4 : 2) | (ih1Var3.f(s32Var) ? 32 : 16) | (ih1Var3.c(f2) ? 256 : 128) | (ih1Var3.f(str) ? 2048 : 1024) | (ih1Var3.h(zf1Var) ? 16384 : 8192);
        if (ih1Var3.U(i2 & 1, (i2 & 9363) != 9362)) {
            String e2 = ho4.e(2131755483, new Object[]{str}, ih1Var3);
            float f3 = f2 * 0.40625f;
            float f4 = 0.09375f * f2;
            Object P = ih1Var3.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ru3.e(ih1Var3);
            }
            u73 u73Var = (u73) P;
            d53 d53Var = d53.a;
            float f5 = f4;
            g53 o = e44.o(o35.O(th4.k(d53Var, f2), u73Var), u73Var, false, new t34(0), zf1Var, 12);
            boolean f6 = ih1Var3.f(e2) | ((i2 & 57344) == 16384);
            Object P2 = ih1Var3.P();
            if (f6 || P2 == g70Var) {
                z = false;
                P2 = new dm(e2, zf1Var, (byte) 0);
                ih1Var3.m0(P2);
            } else {
                z = false;
            }
            g53 a2 = va4.a(o, (bg1) P2);
            i33 c2 = wz.c(g70.t, z);
            int hashCode = Long.hashCode(ih1Var3.T);
            to3 l = ih1Var3.l();
            g53 U = w70.U(ih1Var3, a2);
            sb0.d.getClass();
            ih1Var3.g0();
            boolean z2 = ih1Var3.S;
            sf2 sf2Var = gl2.g0;
            if (z2) {
                ih1Var3.k(sf2Var);
            } else {
                ih1Var3.p0();
            }
            lo4.d(eb0Var4, ih1Var3, c2);
            lo4.d(eb0Var3, ih1Var3, l);
            ru3.u(hashCode, ih1Var3, eb0Var2, ih1Var3);
            lo4.d(eb0Var, ih1Var3, U);
            g53 k = th4.k(d53Var, (2.0f * f3) + f5);
            y80 a3 = w80.a(new np(f5, true, new kp((byte) 0)), g70.B, ih1Var3, 0);
            int hashCode2 = Long.hashCode(ih1Var3.T);
            to3 l2 = ih1Var3.l();
            g53 U2 = w70.U(ih1Var3, k);
            ih1Var3.g0();
            if (ih1Var3.S) {
                ih1Var3.k(sf2Var);
            } else {
                ih1Var3.p0();
            }
            lo4.d(eb0Var4, ih1Var3, a3);
            lo4.d(eb0Var3, ih1Var3, l2);
            ru3.u(hashCode2, ih1Var3, eb0Var2, ih1Var3);
            lo4.d(eb0Var, ih1Var3, U2);
            ih1Var3.d0(1576980502);
            ArrayList o0 = v70.o0(v70.K0(list, 4), 2);
            int size = o0.size();
            int i3 = 0;
            while (i3 < size) {
                int i4 = i3 + 1;
                List list2 = (List) o0.get(i3);
                u44 a4 = t44.a(new np(f5, true, new kp((byte) 0)), g70.y, ih1Var3, 0);
                int hashCode3 = Long.hashCode(ih1Var3.T);
                to3 l3 = ih1Var3.l();
                g53 U3 = w70.U(ih1Var3, d53Var);
                sb0.d.getClass();
                ih1Var3.g0();
                float f7 = f5;
                if (ih1Var3.S) {
                    ih1Var3.k(sf2Var);
                } else {
                    ih1Var3.p0();
                }
                lo4.d(eb0Var4, ih1Var3, a4);
                lo4.d(eb0Var3, ih1Var3, l3);
                ru3.u(hashCode3, ih1Var3, eb0Var2, ih1Var3);
                lo4.d(eb0Var, ih1Var3, U3);
                ih1Var3.d0(-175429059);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    float f8 = f3;
                    ih1 ih1Var4 = ih1Var3;
                    rk.a((bk) it.next(), s32Var, null, f8, false, ih1Var4, i2 & 112, 20);
                    ih1Var3 = ih1Var4;
                    size = size;
                    o0 = o0;
                    f3 = f8;
                }
                ih1 ih1Var5 = ih1Var3;
                ih1Var5.q(false);
                ih1Var5.q(true);
                ih1Var3 = ih1Var5;
                f5 = f7;
                f3 = f3;
                i3 = i4;
            }
            ih1Var2 = ih1Var3;
            ge.n(ih1Var2, false, true, true);
        } else {
            ih1Var2 = ih1Var3;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new lk(list, s32Var, f2, str, zf1Var, i);
        }
    }

    public static final String l(mq2 mq2Var, ih1 ih1Var) {
        String d2;
        if (x92.j(mq2Var, lq2.a)) {
            return ru3.l(ih1Var, -331503190, 2131755484, ih1Var, false);
        }
        if (x92.j(mq2Var, kq2.a)) {
            return ru3.l(ih1Var, -331500219, 2131755482, ih1Var, false);
        }
        if (!(mq2Var instanceof hq2)) {
            if (x92.j(mq2Var, iq2.a)) {
                return ru3.l(ih1Var, -331492923, 2131755480, ih1Var, false);
            }
            if (!x92.j(mq2Var, jq2.a)) {
                throw ge.e(-331504204, ih1Var, false);
            }
            ih1Var.d0(1650985934);
            ih1Var.q(false);
            return "Liquid OS";
        }
        ih1Var.d0(-1686484992);
        ph phVar = ((hq2) mq2Var).a;
        if (phVar == null) {
            ih1Var.d0(-1686471570);
            ih1Var.q(false);
            d2 = null;
        } else {
            ih1Var.d0(-1686471569);
            d2 = ho4.d(ux5.L(phVar), ih1Var);
            ih1Var.q(false);
        }
        if (d2 == null) {
            d2 = ru3.l(ih1Var, -331495484, 2131755481, ih1Var, false);
        } else {
            ih1Var.d0(-331497406);
            ih1Var.q(false);
        }
        ih1Var.q(false);
        return d2;
    }
}
