package defpackage;

import android.graphics.Bitmap;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class oh6 {
    public static final void a(x41 x41Var, int i, bg1 bg1Var, g53 g53Var, ih1 ih1Var, int i2) {
        bg1 bg1Var2;
        Object yl0Var;
        int i3;
        g53 g53Var2;
        String str;
        Integer num;
        Integer num2;
        int i4 = i;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(1611005569);
        int i5 = i2 | (ih1Var2.f(x41Var) ? 4 : 2) | (ih1Var2.d(i4) ? 32 : 16) | (ih1Var2.f(g53Var) ? 2048 : 1024);
        if (ih1Var2.U(i5 & 1, (i5 & 1171) != 1170)) {
            float D = ((tu0) ih1Var2.j(qc0.h)).D(40.0f);
            Object P = ih1Var2.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = new pm3(0.0f);
                ih1Var2.m0(P);
            }
            pm3 pm3Var = (pm3) P;
            String d = ho4.d(2131755304, ih1Var2);
            String d2 = ho4.d(((jb5) x41Var.get(i)).o, ih1Var2);
            g53 d3 = th4.d(g53Var, 1.0f);
            int i6 = i5 & 112;
            int i7 = i5 & 14;
            boolean f = ih1Var2.f(d) | ih1Var2.f(d2) | (i6 == 32) | (i7 == 4);
            Object P2 = ih1Var2.P();
            if (f || P2 == obj) {
                i3 = i7;
                g53Var2 = d3;
                yl0Var = new yl0(d, d2, i4, x41Var, bg1Var);
                str = d2;
                ih1Var2.m0(yl0Var);
            } else {
                i3 = i7;
                str = d2;
                yl0Var = P2;
                g53Var2 = d3;
            }
            g53 b = va4.b(g53Var2, false, (bg1) yl0Var);
            Integer valueOf = Integer.valueOf(x41Var.b());
            Integer valueOf2 = Integer.valueOf(i);
            boolean c = ih1Var2.c(D) | (i6 == 32) | (i3 == 4);
            Object P3 = ih1Var2.P();
            if (c || P3 == obj) {
                num = valueOf2;
                num2 = valueOf;
                i4 = i;
                t95 t95Var = new t95(D, i4, x41Var, bg1Var, pm3Var);
                ih1Var2.m0(t95Var);
                P3 = t95Var;
            } else {
                i4 = i;
                num2 = valueOf;
                num = valueOf2;
            }
            g53 b2 = tq4.b(b, num2, num, (PointerInputEventHandler) P3);
            y80 a = w80.a(new np(17.0f, true, new kp((byte) 0)), g70.C, ih1Var2, 54);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, b2);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z = ih1Var2.S;
            sf2 sf2Var = gl2.g0;
            if (z) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, a);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l);
            Integer valueOf3 = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf3);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            iw4 iw4Var = uo.e;
            long j = b80.d;
            d53 d53Var = d53.a;
            g53 V = kp0.V(d53Var, "wallpaperStyle");
            Object P4 = ih1Var2.P();
            if (P4 == obj) {
                P4 = new gv4((byte) 22);
                ih1Var2.m0(P4);
            }
            Object obj2 = obj;
            nv4.b(str, va4.b(V, false, (bg1) P4), j, 0L, 0L, null, 0L, 0, false, 0, 0, iw4Var, ih1Var, 384, 0, 131064);
            ih1Var2 = ih1Var;
            u44 a2 = t44.a(new np(10.0f, true, new kp((byte) 0)), g70.y, ih1Var2, 6);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, d53Var);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, a2);
            lo4.d(eb0Var2, ih1Var2, l2);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U2);
            ih1Var2.d0(134540970);
            Iterator it = w70.F(x41Var).iterator();
            while (true) {
                v82 v82Var = (v82) it;
                if (!v82Var.q) {
                    break;
                }
                int nextInt = v82Var.nextInt();
                g53 p = b33.p(th4.k(d53Var, 7.0f), b80.b(nextInt == i4 ? 1.0f : 0.35f, b80.d), q44.a);
                Object P5 = ih1Var2.P();
                Object obj3 = obj2;
                if (P5 == obj3) {
                    P5 = new gv4((byte) 23);
                    ih1Var2.m0(P5);
                }
                g53 a3 = va4.a(p, (bg1) P5);
                boolean d4 = ih1Var2.d(nextInt);
                Object P6 = ih1Var2.P();
                if (d4 || P6 == obj3) {
                    P6 = new qn1(bg1Var, nextInt, (byte) 3);
                    ih1Var2.m0(P6);
                }
                wz.a(e44.p(a3, false, null, null, (zf1) P6, 15), ih1Var2, 0);
                obj2 = obj3;
            }
            bg1Var2 = bg1Var;
            ge.n(ih1Var2, false, true, true);
        } else {
            bg1Var2 = bg1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new kb(x41Var, i4, bg1Var2, g53Var, i2, (byte) 17);
        }
    }

    public static final void b(final z8 z8Var, final si1 si1Var, final zf1 zf1Var, final bg1 bg1Var, g53 g53Var, o95 o95Var, ih1 ih1Var, int i) {
        g53 g53Var2;
        o95 o95Var2;
        zf1Var.getClass();
        bg1Var.getClass();
        ih1Var.e0(1997154654);
        int i2 = i | (ih1Var.f(z8Var) ? 4 : 2) | (ih1Var.f(si1Var) ? 32 : 16) | (ih1Var.h(bg1Var) ? 2048 : 1024) | 221184;
        if (ih1Var.U(i2 & 1, (74899 & i2) != 74898)) {
            o95 o95Var3 = new o95();
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (z || P == g70Var) {
                P = new pm3(1.0f);
                ih1Var.m0(P);
            }
            final pm3 pm3Var = (pm3) P;
            boolean z2 = i3 == 4;
            Object P2 = ih1Var.P();
            if (z2 || P2 == g70Var) {
                P2 = new pm3(0.5f);
                ih1Var.m0(P2);
            }
            final pm3 pm3Var2 = (pm3) P2;
            boolean z3 = i3 == 4;
            Object P3 = ih1Var.P();
            if (z3 || P3 == g70Var) {
                P3 = new pm3(0.5f);
                ih1Var.m0(P3);
            }
            final pm3 pm3Var3 = (pm3) P3;
            Object P4 = ih1Var.P();
            if (P4 == g70Var) {
                P4 = ru3.f(jb5.q.ordinal(), ih1Var);
            }
            final qm3 qm3Var = (qm3) P4;
            int h = qm3Var.h();
            final x41 x41Var = jb5.t;
            final jb5 jb5Var = (jb5) x41Var.get(h);
            nb2.a(6, ih1Var, true);
            WeakHashMap weakHashMap = lf5.w;
            final float max = Math.max(n63.i(wn4.c(ih1Var).e, ih1Var).c() + 10.0f, 44.0f);
            ux5.a(kp0.V(b33.p(th4.c, b80.b, e44.c), "wallpaperEditor"), null, d7.I(-1049631820, new qg1() { // from class: r95
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    z8 z8Var2;
                    Object obj4;
                    Object obj5;
                    Object obj6;
                    jb5 jb5Var2;
                    boolean z4;
                    pm3 pm3Var4;
                    pm3 pm3Var5;
                    e00 e00Var = (e00) obj;
                    ih1 ih1Var2 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    e00Var.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= ih1Var2.f(e00Var) ? 4 : 2;
                    }
                    if (ih1Var2.U(intValue & 1, (intValue & 19) != 18)) {
                        tu0 tu0Var = (tu0) ih1Var2.j(qc0.h);
                        long floatToRawIntBits = (Float.floatToRawIntBits(tu0Var.D(e00Var.c())) << 32) | (Float.floatToRawIntBits(tu0Var.D(e00Var.b())) & 4294967295L);
                        z8 z8Var3 = z8.this;
                        pm3 pm3Var6 = pm3Var;
                        pm3 pm3Var7 = pm3Var2;
                        pm3 pm3Var8 = pm3Var3;
                        jb5 jb5Var3 = jb5Var;
                        Object obj7 = yb0.a;
                        if (z8Var3 != null) {
                            ih1Var2.d0(2075511335);
                            float intBitsToFloat = Float.intBitsToFloat((int) (floatToRawIntBits >> 32));
                            Bitmap bitmap = z8Var3.a;
                            float max2 = Math.max(intBitsToFloat / bitmap.getWidth(), Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) / bitmap.getHeight());
                            float h2 = pm3Var6.h() * bitmap.getWidth() * max2;
                            long floatToRawIntBits2 = (Float.floatToRawIntBits(pm3Var6.h() * bitmap.getHeight() * max2) & 4294967295L) | (Float.floatToRawIntBits(h2) << 32);
                            Object P5 = ih1Var2.P();
                            if (P5 == obj7) {
                                P5 = new db0((byte) 26);
                                ih1Var2.m0(P5);
                            }
                            qg1 qg1Var = (qg1) P5;
                            c81 c81Var = th4.c;
                            boolean f = ih1Var2.f(pm3Var6) | ih1Var2.h(z8Var3) | ih1Var2.c(max2) | ih1Var2.f(pm3Var7) | ih1Var2.e(floatToRawIntBits) | ih1Var2.f(pm3Var8);
                            Object P6 = ih1Var2.P();
                            if (f || P6 == obj7) {
                                P6 = new v95(z8Var3, max2, qg1Var, floatToRawIntBits, pm3Var6, pm3Var7, pm3Var8);
                                obj4 = pm3Var6;
                                pm3Var4 = pm3Var7;
                                pm3Var5 = pm3Var8;
                                ih1Var2.m0(P6);
                            } else {
                                obj4 = pm3Var6;
                                pm3Var4 = pm3Var7;
                                pm3Var5 = pm3Var8;
                            }
                            g53 a = tq4.a(c81Var, z8Var3, (PointerInputEventHandler) P6);
                            boolean e = ih1Var2.e(floatToRawIntBits) | ih1Var2.f(pm3Var4) | ih1Var2.e(floatToRawIntBits2) | ih1Var2.f(pm3Var5) | ih1Var2.h(z8Var3) | ih1Var2.d(jb5Var3.ordinal());
                            Object P7 = ih1Var2.P();
                            if (e || P7 == obj7) {
                                pm3 pm3Var9 = pm3Var4;
                                pm3 pm3Var10 = pm3Var5;
                                P7 = new p95(floatToRawIntBits, qg1Var, floatToRawIntBits2, z8Var3, jb5Var3, pm3Var9, pm3Var10);
                                jb5Var2 = jb5Var3;
                                obj5 = pm3Var9;
                                obj6 = pm3Var10;
                                z8Var2 = z8Var3;
                                ih1Var2.m0(P7);
                            } else {
                                z8Var2 = z8Var3;
                                obj5 = pm3Var4;
                                obj6 = pm3Var5;
                                jb5Var2 = jb5Var3;
                            }
                            z4 = false;
                            n63.b(a, (bg1) P7, ih1Var2, 0);
                            ih1Var2.q(false);
                        } else {
                            z8Var2 = z8Var3;
                            obj4 = pm3Var6;
                            obj5 = pm3Var7;
                            obj6 = pm3Var8;
                            jb5Var2 = jb5Var3;
                            z4 = false;
                            ih1Var2.d0(2077332430);
                            ih1Var2.q(false);
                        }
                        d53 d53Var = d53.a;
                        g53 D = u42.D(or4.e0(th4.d(d53Var, 1.0f)), 39.0f, 10.0f);
                        u44 a2 = t44.a(x92.f, g70.y, ih1Var2, 6);
                        int hashCode = Long.hashCode(ih1Var2.T);
                        to3 l = ih1Var2.l();
                        g53 U = w70.U(ih1Var2, D);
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
                        g53 n = th4.n(d53Var, 68.0f, 0.0f, 2);
                        zf1 zf1Var2 = zf1Var;
                        boolean z5 = z4;
                        si1 si1Var2 = si1Var;
                        wi1 wi1Var = wi1.Small;
                        Object obj8 = obj5;
                        Object obj9 = obj6;
                        hj1.a(zf1Var2, si1Var2, n, false, null, wi1Var, null, ez5.a, ih1Var2, 12779904, 88);
                        Object obj10 = bg1Var;
                        boolean f2 = ih1Var2.f(obj10) | ih1Var2.f(obj4) | ih1Var2.f(obj8) | ih1Var2.f(obj9) | ih1Var2.d(jb5Var2.ordinal());
                        Object P8 = ih1Var2.P();
                        if (f2 || P8 == obj7) {
                            P8 = new sa(obj10, jb5Var2, obj4, obj8, obj9, (byte) 10);
                            ih1Var2.m0(P8);
                        }
                        hj1.a((zf1) P8, si1Var2, th4.n(d53Var, 68.0f, 0.0f, 2), z8Var2 != null ? true : z5, null, wi1Var, null, ez5.b, ih1Var2, 12779904, 80);
                        ih1Var2.q(true);
                        qm3 qm3Var2 = qm3Var;
                        int h3 = qm3Var2.h();
                        Object P9 = ih1Var2.P();
                        if (P9 == obj7) {
                            P9 = new hl(qm3Var2, (byte) 6);
                            ih1Var2.m0(P9);
                        }
                        oh6.a(x41Var, h3, (bg1) P9, u42.G(e00Var.a(d53Var, g70.w), 0.0f, 0.0f, 0.0f, max, 7), ih1Var2, 384);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, 3072, 6);
            g53Var2 = d53.a;
            o95Var2 = o95Var3;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
            o95Var2 = o95Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new vf0(z8Var, si1Var, zf1Var, bg1Var, g53Var2, o95Var2, i);
        }
    }

    public static final gt4 c(fr0 fr0Var) {
        tt4 tt4Var;
        et4 et4Var = new et4();
        im4.e(fr0Var, it4.a, new fa4(new fa4((Object) et4Var, (byte) 7), new qt4(1, et4Var, et4.class, "addFilter", "addFilter$foundation(Lkotlin/jvm/functions/Function1;)V", 0, (byte) 0)));
        h83 h83Var = new h83();
        h83 h83Var2 = et4Var.a;
        Object[] objArr = h83Var2.a;
        int i = h83Var2.b;
        int i2 = 0;
        boolean z = true;
        ft4 ft4Var = null;
        while (true) {
            tt4Var = tt4.b;
            if (i2 >= i) {
                break;
            }
            ft4 ft4Var2 = (ft4) objArr[i2];
            if (!z || ft4Var2 != tt4Var) {
                if (ft4Var2 != tt4Var || ft4Var != tt4Var) {
                    if (ft4Var2 != tt4Var) {
                        h83 h83Var3 = et4Var.b;
                        Object[] objArr2 = h83Var3.a;
                        int i3 = h83Var3.b;
                        for (int i4 = 0; i4 < i3; i4++) {
                            if (((Boolean) ((bg1) objArr2[i4]).k(ft4Var2)).booleanValue()) {
                            }
                        }
                    }
                    h83Var.a(ft4Var2);
                    z = false;
                    ft4Var = ft4Var2;
                }
                z = false;
                break;
            }
            i2++;
        }
        if (((ft4) (h83Var.i() ? null : h83Var.a[h83Var.b - 1])) == tt4Var) {
            h83Var.l(h83Var.b - 1);
        }
        f83 f83Var = h83Var.c;
        if (f83Var == null) {
            f83Var = new f83(h83Var);
            h83Var.c = f83Var;
        }
        return new gt4(f83Var);
    }
}
