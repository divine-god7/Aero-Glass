package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class sn1 {
    public static final long a = x92.c(4284111455L);

    public static final void a(final ArrayList arrayList, final int i, final bg1 bg1Var, g53 g53Var, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        g53 g53Var2;
        bg1Var.getClass();
        ih1Var.e0(940650701);
        int i3 = (ih1Var.f(arrayList) ? 4 : 2) | i2 | (ih1Var.d(i) ? 32 : 16) | (ih1Var.h(bg1Var) ? 256 : 128) | 3072;
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            final boolean z = x92.H(((b80) ih1Var.j(vd0.a)).a) > 0.5f;
            d53 d53Var = d53.a;
            ih1Var2 = ih1Var;
            ux5.a(u42.C(b33.p(d7.g(th4.e(th4.d(d53Var, 1.0f), 32.0f), q44.a), z ? ro.s : ro.r, e44.c), 2.0f), null, d7.I(-963714141, new qg1() { // from class: rn1
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    String str;
                    boolean z2;
                    rn1 rn1Var = this;
                    eb0 eb0Var = c53.r;
                    eb0 eb0Var2 = c53.u;
                    eb0 eb0Var3 = c53.s;
                    eb0 eb0Var4 = c53.t;
                    e00 e00Var = (e00) obj;
                    ih1 ih1Var3 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    e00Var.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= ih1Var3.f(e00Var) ? 4 : 2;
                    }
                    if (ih1Var3.U(intValue & 1, (intValue & 19) != 18)) {
                        float c = e00Var.c();
                        ArrayList arrayList2 = arrayList;
                        int size = arrayList2.size();
                        if (size < 1) {
                            size = 1;
                        }
                        float f = c / size;
                        int i4 = i;
                        qk0 qk0Var = to.a;
                        hn4 a2 = te.a(i4 * f, or4.c0(0.85f, 317.0f, null, 4), "thumb", ih1Var3, 384);
                        boolean f2 = ih1Var3.f(a2);
                        Object P = ih1Var3.P();
                        g70 g70Var = yb0.a;
                        if (f2 || P == g70Var) {
                            P = new dl(a2, (byte) 2);
                            ih1Var3.m0(P);
                        }
                        d53 d53Var2 = d53.a;
                        g53 b = th4.b(th4.m(ux5.y(d53Var2, (bg1) P), f), 1.0f);
                        p44 p44Var = q44.a;
                        wz.a(b33.p(q46.a(b, 2.0f, p44Var, 0L, 0L, 28), z ? sn1.a : b80.d, p44Var), ih1Var3, 0);
                        g53 b2 = va4.b(th4.b(th4.d(d53Var2, 1.0f), 1.0f), false, new c84((byte) 1));
                        u44 a3 = t44.a(x92.a, g70.y, ih1Var3, 0);
                        int hashCode = Long.hashCode(ih1Var3.T);
                        to3 l = ih1Var3.l();
                        g53 U = w70.U(ih1Var3, b2);
                        sb0.d.getClass();
                        ih1Var3.g0();
                        boolean z3 = ih1Var3.S;
                        sf2 sf2Var = gl2.g0;
                        if (z3) {
                            ih1Var3.k(sf2Var);
                        } else {
                            ih1Var3.p0();
                        }
                        lo4.d(eb0Var4, ih1Var3, a3);
                        lo4.d(eb0Var3, ih1Var3, l);
                        lo4.d(eb0Var2, ih1Var3, Integer.valueOf(hashCode));
                        lo4.c(ih1Var3);
                        lo4.d(eb0Var, ih1Var3, U);
                        ih1Var3.d0(-466517113);
                        int size2 = arrayList2.size();
                        int i5 = 0;
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj4 = arrayList2.get(i6);
                            int i7 = i6 + 1;
                            int i8 = i5 + 1;
                            if (i5 < 0) {
                                w70.g0();
                                throw null;
                            }
                            String str2 = (String) obj4;
                            int i9 = size2;
                            g53 b3 = th4.b(new wl2(1.0f, true), 1.0f);
                            boolean z4 = i5 == i4;
                            ArrayList arrayList3 = arrayList2;
                            t34 t34Var = new t34(4);
                            bg1 bg1Var2 = bg1Var;
                            boolean f3 = ih1Var3.f(bg1Var2) | ih1Var3.d(i5);
                            Object P2 = ih1Var3.P();
                            if (f3 || P2 == g70Var) {
                                str = str2;
                                z2 = false;
                                P2 = new qn1(bg1Var2, i5, (byte) 0);
                                ih1Var3.m0(P2);
                            } else {
                                str = str2;
                                z2 = false;
                            }
                            g53 c2 = if6.c(b3, z4, t34Var, (zf1) P2);
                            i33 c3 = wz.c(g70.t, z2);
                            int hashCode2 = Long.hashCode(ih1Var3.T);
                            to3 l2 = ih1Var3.l();
                            g53 U2 = w70.U(ih1Var3, c2);
                            sb0.d.getClass();
                            ih1Var3.g0();
                            if (ih1Var3.S) {
                                ih1Var3.k(sf2Var);
                            } else {
                                ih1Var3.p0();
                            }
                            lo4.d(eb0Var4, ih1Var3, c3);
                            lo4.d(eb0Var3, ih1Var3, l2);
                            lo4.d(eb0Var2, ih1Var3, Integer.valueOf(hashCode2));
                            lo4.c(ih1Var3);
                            lo4.d(eb0Var, ih1Var3, U2);
                            ih1 ih1Var4 = ih1Var3;
                            nv4.b(str, u42.E(d53Var2, 6.0f, 0.0f, 2), 0L, 0L, 0L, new vs4(3), 0L, 2, false, 1, 0, iw4.a(uo.j, 0L, 0L, i5 == i4 ? qe1.v : qe1.t, null, 0L, null, 0L, null, 0, 16777211), ih1Var4, 48, 24960, 109564);
                            ih1Var3 = ih1Var4;
                            ih1Var3.q(true);
                            rn1Var = this;
                            i4 = i4;
                            i6 = i7;
                            i5 = i8;
                            sf2Var = sf2Var;
                            g70Var = g70Var;
                            arrayList2 = arrayList3;
                            d53Var2 = d53Var2;
                            size2 = i9;
                        }
                        ih1Var3.q(false);
                        ih1Var3.q(true);
                    } else {
                        ih1Var3.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var2, 3072, 6);
            g53Var2 = d53Var;
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new kb(arrayList, i, bg1Var, g53Var2, i2, (byte) 10);
        }
    }
}
