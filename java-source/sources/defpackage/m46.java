package defpackage;

import android.widget.RemoteViews;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class m46 {
    public static final void a(final ic5 ic5Var, final z8 z8Var, final RemoteViews remoteViews, final r40 r40Var, final cu1 cu1Var, final si1 si1Var, final zf1 zf1Var, final zf1 zf1Var2, g53 g53Var, final yf yfVar, ih1 ih1Var, final int i) {
        int i2;
        final si1 si1Var2;
        final zf1 zf1Var3;
        g53 g53Var2;
        ih1 ih1Var2 = ih1Var;
        r40Var.getClass();
        cu1Var.getClass();
        si1Var.getClass();
        zf1Var.getClass();
        zf1Var2.getClass();
        ih1Var2.e0(469721626);
        if ((i & 6) == 0) {
            i2 = (ih1Var2.f(ic5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ih1Var2.f(z8Var) : ih1Var2.h(z8Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var2.h(remoteViews) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var2.f(r40Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ih1Var2.f(cu1Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            si1Var2 = si1Var;
            i2 |= ih1Var2.f(si1Var2) ? 131072 : 65536;
        } else {
            si1Var2 = si1Var;
        }
        if ((1572864 & i) == 0) {
            zf1Var3 = zf1Var;
            i2 |= ih1Var2.h(zf1Var3) ? 1048576 : 524288;
        } else {
            zf1Var3 = zf1Var;
        }
        if ((12582912 & i) == 0) {
            i2 |= ih1Var2.h(zf1Var2) ? 8388608 : 4194304;
        }
        int i3 = i2 | 100663296;
        if ((i & 805306368) == 0) {
            i3 |= (1073741824 & i) == 0 ? ih1Var2.f(yfVar) : ih1Var2.h(yfVar) ? 536870912 : 268435456;
        }
        int i4 = i3;
        if (ih1Var2.U(i4 & 1, (306783379 & i4) != 306783378)) {
            c81 c81Var = th4.c;
            boolean z = (i4 & 29360128) == 8388608;
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (z || P == g70Var) {
                P = new om(zf1Var2, (byte) 20);
                ih1Var2.m0(P);
            }
            t45 t45Var = t45.a;
            g53 a = tq4.a(c81Var, t45Var, (PointerInputEventHandler) P);
            i33 c = wz.c(g70.w, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, a);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, c);
            lo4.d(c53.s, ih1Var2, l);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U);
            b33.d(yfVar, null, ih1Var2, (i4 >> 27) & 14);
            d53 d53Var = d53.a;
            g53 V = kp0.V(d53Var, "pinWidget");
            Object P2 = ih1Var2.P();
            if (P2 == g70Var) {
                P2 = fj.q;
                ih1Var2.m0(P2);
            }
            g53Var2 = d53Var;
            rm1.d(si1Var, tq4.a(V, t45Var, (PointerInputEventHandler) P2), ho4.d(2131756090, ih1Var2), null, null, false, null, yfVar, null, d7.I(1614776969, new qg1() { // from class: uq3
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    eb0 eb0Var;
                    eb0 eb0Var2;
                    d53 d53Var2;
                    eb0 eb0Var3;
                    eb0 eb0Var4;
                    si1 si1Var3;
                    boolean z2;
                    ih1 ih1Var3 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    ((z80) obj).getClass();
                    if (ih1Var3.U(intValue & 1, (intValue & 17) != 16)) {
                        ic5 ic5Var2 = ic5.this;
                        ld5 ld5Var = ic5Var2.c;
                        r40 r40Var2 = r40Var;
                        jk4 jk4Var = eo6.c(ld5Var, r40Var2, cu1Var).a;
                        long a2 = or4.a(r40Var2.a * jk4Var.a, r40Var2.b * jk4Var.b);
                        float min = Math.min(1.0f, 280.0f / iy0.b(a2));
                        float f = ip1.a;
                        vn1 vn1Var = new vn1(20.0f);
                        d53 d53Var3 = d53.a;
                        g53 d = th4.d(d53Var3, 1.0f);
                        y80 a3 = w80.a(new np(12.0f, true, new kp((byte) 0)), g70.C, ih1Var3, 54);
                        int hashCode2 = Long.hashCode(ih1Var3.T);
                        to3 l2 = ih1Var3.l();
                        g53 U2 = w70.U(ih1Var3, d);
                        sb0.d.getClass();
                        ih1Var3.g0();
                        boolean z3 = ih1Var3.S;
                        sf2 sf2Var = gl2.g0;
                        if (z3) {
                            ih1Var3.k(sf2Var);
                        } else {
                            ih1Var3.p0();
                        }
                        eb0 eb0Var5 = c53.t;
                        lo4.d(eb0Var5, ih1Var3, a3);
                        eb0 eb0Var6 = c53.s;
                        lo4.d(eb0Var6, ih1Var3, l2);
                        Integer valueOf = Integer.valueOf(hashCode2);
                        eb0 eb0Var7 = c53.u;
                        lo4.d(eb0Var7, ih1Var3, valueOf);
                        lo4.c(ih1Var3);
                        eb0 eb0Var8 = c53.r;
                        lo4.d(eb0Var8, ih1Var3, U2);
                        g53 l3 = th4.l(d53Var3, iy0.b(a2) * min, iy0.a(a2) * min);
                        RemoteViews remoteViews2 = remoteViews;
                        si1 si1Var4 = si1Var2;
                        if (remoteViews2 != null) {
                            ih1Var3.d0(-1012056070);
                            eb0Var = eb0Var6;
                            xc5.d(remoteViews2, a2, min, d7.g(l3, ux5.M(vn1Var)), ih1Var3, 0);
                            ih1Var3.q(false);
                            eb0Var2 = eb0Var8;
                            z2 = false;
                            si1Var3 = si1Var4;
                            d53Var2 = d53Var3;
                            eb0Var3 = eb0Var7;
                            eb0Var4 = eb0Var5;
                        } else {
                            eb0Var = eb0Var6;
                            z8 z8Var2 = z8Var;
                            if (z8Var2 != null) {
                                ih1Var3.d0(-1012052946);
                                o35.e(z8Var2, d7.g(l3, ux5.M(vn1Var)), ae0.b, 0.0f, null, ih1Var3, 24624, 232);
                                ih1Var3.q(false);
                                z2 = false;
                                eb0Var2 = eb0Var8;
                                d53Var2 = d53Var3;
                                eb0Var3 = eb0Var7;
                                eb0Var4 = eb0Var5;
                                si1Var3 = si1Var4;
                            } else {
                                ih1Var3.d0(-1012049502);
                                eb0Var2 = eb0Var8;
                                d53Var2 = d53Var3;
                                eb0Var3 = eb0Var7;
                                eb0Var4 = eb0Var5;
                                d7.b(si1Var4, l3, vn1Var, b33.S(ih1Var3), null, null, null, null, oy5.a, ih1Var3, 100663296, 240);
                                si1Var3 = si1Var4;
                                ih1Var3 = ih1Var3;
                                ih1Var3.q(false);
                                z2 = false;
                            }
                        }
                        ih1 ih1Var4 = ih1Var3;
                        eb0 eb0Var9 = eb0Var;
                        boolean z4 = z2;
                        nv4.b(ic5Var2.b, null, 0L, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, uo.e, ih1Var4, 0, 0, 130046);
                        ih1 ih1Var5 = ih1Var4;
                        String str = ic5Var2.d;
                        if (str == null) {
                            ih1Var5.d0(-1308542800);
                            ih1Var5.q(z4);
                        } else {
                            ih1Var5.d0(-1308542799);
                            nv4.b(str, null, b80.b(0.6f, ((b80) ih1Var5.j(vd0.a)).a), 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, uo.j, ih1Var5, 0, 0, 130042);
                            ih1Var5 = ih1Var5;
                            ih1Var5.q(z4);
                        }
                        u44 a4 = t44.a(new np(8.0f, true, new kp(z4 ? (byte) 1 : (byte) 0)), g70.y, ih1Var5, 6);
                        int hashCode3 = Long.hashCode(ih1Var5.T);
                        to3 l4 = ih1Var5.l();
                        g53 U3 = w70.U(ih1Var5, d53Var2);
                        ih1Var5.g0();
                        if (ih1Var5.S) {
                            ih1Var5.k(sf2Var);
                        } else {
                            ih1Var5.p0();
                        }
                        lo4.d(eb0Var4, ih1Var5, a4);
                        lo4.d(eb0Var9, ih1Var5, l4);
                        ru3.u(hashCode3, ih1Var5, eb0Var3, ih1Var5);
                        lo4.d(eb0Var2, ih1Var5, U3);
                        wl2 wl2Var = new wl2(1.0f, true);
                        zf1 zf1Var4 = zf1Var2;
                        vi1 vi1Var = vi1.q;
                        ih1 ih1Var6 = ih1Var5;
                        wi1 wi1Var = wi1.Large;
                        si1 si1Var5 = si1Var3;
                        hj1.a(zf1Var4, si1Var5, wl2Var, false, vi1Var, wi1Var, null, oy5.b, ih1Var6, 12804096, 72);
                        hj1.a(zf1Var3, si1Var5, new wl2(1.0f, true), false, vi1.p, wi1Var, null, oy5.c, ih1Var6, 12804096, 72);
                        ih1Var6.q(true);
                        ih1Var6.q(true);
                    } else {
                        ih1Var3.X();
                    }
                    return t45.a;
                }
            }, ih1Var2), ih1Var2, ((i4 >> 15) & 14) | 805306368 | ((i4 >> 6) & 29360128), 376);
            ih1Var2 = ih1Var2;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            final g53 g53Var3 = g53Var2;
            u.d = new pg1() { // from class: vq3
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    m46.a(ic5.this, z8Var, remoteViews, r40Var, cu1Var, si1Var, zf1Var, zf1Var2, g53Var3, yfVar, (ih1) obj, e44.Z(i | 1));
                    return t45.a;
                }
            };
        }
    }

    public static int b(Set set) {
        Iterator it = set.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i = ~(~(i + (next != null ? next.hashCode() : 0)));
        }
        return i;
    }

    public static HashSet c(int i) {
        int ceil;
        if (i < 3) {
            er6.a(i, "expectedSize");
            ceil = i + 1;
        } else {
            ceil = i < 1073741824 ? (int) Math.ceil(i / 0.75d) : Integer.MAX_VALUE;
        }
        return new HashSet(ceil);
    }
}
