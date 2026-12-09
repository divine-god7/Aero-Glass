package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class b60 {
    public static final w5 a = new w5((byte) 9);

    public static final void a(int i, bg1 bg1Var, bg1 bg1Var2, ih1 ih1Var, g53 g53Var) {
        int i2;
        w54 w54Var;
        boolean z;
        Object beVar;
        pk2 pk2Var;
        to3 to3Var;
        g53 g53Var2;
        tu0 tu0Var;
        ih1Var.e0(-180024211);
        if ((i & 6) == 0) {
            i2 = (ih1Var.h(bg1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(g53Var) ? 32 : 16;
        }
        int i3 = i2 | 384;
        int i4 = i & 3072;
        Object obj = a;
        if (i4 == 0) {
            i3 |= ih1Var.h(obj) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= ih1Var.h(bg1Var2) ? 16384 : 8192;
        }
        if (ih1Var.U(i3 & 1, (i3 & 9363) != 9362)) {
            int hashCode = Long.hashCode(ih1Var.T);
            g53 U = w70.U(ih1Var, g53Var.f(cc1.a).f(yc1.a).f(ad1.a).f(vc1.a));
            tu0 tu0Var2 = (tu0) ih1Var.j(qc0.h);
            pk2 pk2Var2 = (pk2) ih1Var.j(qc0.n);
            to3 l = ih1Var.l();
            br2 br2Var = (br2) ih1Var.j(vt2.a);
            i64 i64Var = (i64) ih1Var.j(au2.a);
            ih1Var.d0(1314774735);
            int i5 = i3 & 14;
            int hashCode2 = Long.hashCode(ih1Var.T);
            Context context = (Context) ih1Var.j(e7.b);
            gh1 S = kp0.S(ih1Var);
            w54 w54Var2 = (w54) ih1Var.j(y54.a);
            View view = (View) ih1Var.j(e7.f);
            boolean h = ih1Var.h(context);
            if ((((i5 & 14) ^ 6) <= 4 || !ih1Var.f(bg1Var)) && (i5 & 6) != 4) {
                w54Var = w54Var2;
                z = false;
            } else {
                w54Var = w54Var2;
                z = true;
            }
            boolean h2 = h | z | ih1Var.h(S) | ih1Var.h(w54Var) | ih1Var.d(hashCode2) | ih1Var.h(view);
            Object P = ih1Var.P();
            if (h2 || P == yb0.a) {
                pk2Var = pk2Var2;
                to3Var = l;
                g53Var2 = U;
                tu0Var = tu0Var2;
                beVar = new be(context, bg1Var, S, w54Var, hashCode2, view);
                ih1Var.m0(beVar);
            } else {
                g53Var2 = U;
                tu0Var = tu0Var2;
                pk2Var = pk2Var2;
                beVar = P;
                to3Var = l;
            }
            zf1 zf1Var = (zf1) beVar;
            ih1Var.Y(125, 1, null, null);
            ih1Var.r = true;
            if (ih1Var.S) {
                ih1Var.k(zf1Var);
            } else {
                ih1Var.p0();
            }
            sb0.d.getClass();
            lo4.d(c53.s, ih1Var, to3Var);
            lo4.d(new ce((byte) 0), ih1Var, g53Var2);
            lo4.d(new ce((byte) 1), ih1Var, tu0Var);
            lo4.d(new ce((byte) 2), ih1Var, br2Var);
            lo4.d(new ce((byte) 3), ih1Var, i64Var);
            lo4.d(new ce((byte) 4), ih1Var, pk2Var);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.d(new ce((byte) 5), ih1Var, bg1Var2);
            lo4.d(new ce((byte) 6), ih1Var, obj);
            ih1Var.q(true);
            ih1Var.q(false);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new kb((byte) 1, i, bg1Var, g53Var, bg1Var2);
        }
    }

    public static final void b(final bg1 bg1Var, final g53 g53Var, bg1 bg1Var2, ih1 ih1Var, final int i, final int i2) {
        int i3;
        int i4;
        ih1Var.e0(-1783766393);
        if ((i & 6) == 0) {
            i3 = (ih1Var.h(bg1Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i3 | (ih1Var.f(g53Var) ? 32 : 16);
        int i6 = i2 & 4;
        if (i6 != 0) {
            i4 = i5 | 384;
        } else {
            i4 = i5 | (ih1Var.h(bg1Var2) ? 256 : 128);
        }
        if (ih1Var.U(i4 & 1, (i4 & 147) != 146)) {
            if (i6 != 0) {
                bg1Var2 = a;
            }
            a(((i4 << 6) & 57344) | (i4 & 14) | 3072 | (i4 & 112), bg1Var, bg1Var2, ih1Var, g53Var);
        } else {
            ih1Var.X();
        }
        final bg1 bg1Var3 = bg1Var2;
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: de
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    b60.b(bg1.this, g53Var, bg1Var3, (ih1) obj, e44.Z(i | 1), i2);
                    return t45.a;
                }
            };
        }
    }

    public static final void c(String str, ns3 ns3Var, iw4 iw4Var, long j, g53 g53Var, bg1 bg1Var, ih1 ih1Var, int i) {
        iw4 iw4Var2;
        ns3 ns3Var2;
        g53 g53Var2;
        bg1 bg1Var2;
        iw4Var.getClass();
        ih1Var.e0(772530616);
        int i2 = i | (ih1Var.f(str) ? 4 : 2) | (ih1Var.f(ns3Var) ? 32 : 16) | 221184;
        byte b = 0;
        byte b2 = 1;
        if (ih1Var.U(i2 & 1, (74899 & i2) != 74898)) {
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (P == obj) {
                P = a60.v;
                ih1Var.m0(P);
            }
            bg1 bg1Var3 = (bg1) ((ah1) P);
            Context context = (Context) ih1Var.j(e7.b);
            w83 F = ux5.F(bg1Var3, ih1Var);
            Object P2 = ih1Var.P();
            if (P2 == obj) {
                P2 = ux5.x(null);
                ih1Var.m0(P2);
            }
            w83 w83Var = (w83) P2;
            Resources resources = (Resources) ih1Var.j(e7.c);
            boolean h = ih1Var.h(resources);
            Object P3 = ih1Var.P();
            if (h || P3 == obj) {
                P3 = new v6(resources, b2);
                ih1Var.m0(P3);
            }
            bg1 bg1Var4 = (bg1) P3;
            String d = ho4.d(2131755180, ih1Var);
            boolean h2 = ((i2 & 112) == 32) | ih1Var.h(resources) | ih1Var.f(F) | ih1Var.h(context) | ih1Var.f(d) | ih1Var.f(bg1Var4);
            Object P4 = ih1Var.P();
            if (h2 || P4 == obj) {
                Object u10Var = new u10(ns3Var, resources, context, d, bg1Var4, w83Var, F, null);
                ns3Var2 = ns3Var;
                ih1Var.m0(u10Var);
                P4 = u10Var;
            } else {
                ns3Var2 = ns3Var;
            }
            kp0.n((pg1) P4, ih1Var, ns3Var2);
            i33 c = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            d53 d53Var = d53.a;
            g53 U = w70.U(ih1Var, d53Var);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c);
            lo4.d(c53.s, ih1Var, l);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            String str2 = (String) w83Var.getValue();
            if (str2 == null) {
                str2 = str;
            }
            Object P5 = ih1Var.P();
            if (P5 == obj) {
                P5 = new mn((byte) 12);
                ih1Var.m0(P5);
            }
            iw4Var2 = iw4Var;
            gj0.b(str2, null, (bg1) P5, null, "date or charging", null, d7.I(-922948856, new z50(j, iw4Var2, b), ih1Var), ih1Var, 1597824, 42);
            ih1Var.q(true);
            g53Var2 = d53Var;
            bg1Var2 = bg1Var3;
        } else {
            iw4Var2 = iw4Var;
            ns3Var2 = ns3Var;
            ih1Var.X();
            g53Var2 = g53Var;
            bg1Var2 = bg1Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ne3(str, ns3Var2, iw4Var2, j, g53Var2, bg1Var2, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0177, code lost:
    
        r31 = r5;
        r32 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0183, code lost:
    
        if (r37.a(r12 - 1, r31 - 1) == false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0185, code lost:
    
        r12 = r12 - 1;
        r5 = r31 - 1;
        r11 = r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0190, code lost:
    
        r30[r20 + r32] = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0194, code lost:
    
        if (r28 == 0) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0196, code lost:
    
        r5 = r23 - r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0198, code lost:
    
        if (r5 < r10) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x019a, code lost:
    
        if (r5 > r4) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01a0, code lost:
    
        if (r24[r20 + r5] < r12) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01a2, code lost:
    
        r33[r17] = r12;
        r21 = 1;
        r33[1] = r31;
        r33[r16] = r26;
        r33[3] = r29;
        r33[4] = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0234, code lost:
    
        r11 = r32 + 2;
        r5 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x018c, code lost:
    
        r31 = r5;
        r32 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0167, code lost:
    
        r31 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0160, code lost:
    
        r29 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x014e, code lost:
    
        r5 = r30[(r11 + 1) + r20];
        r12 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0141, code lost:
    
        r28 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x014c, code lost:
    
        r28 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x023a, code lost:
    
        r4 = r4 + 1;
        r10 = r24;
        r5 = r25;
        r11 = r30;
        r12 = r33;
        r21 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0127, code lost:
    
        r5 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a1, code lost:
    
        if (r24[(r5 + 1) + r20] > r24[(r29 - 1) + r20]) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x011d, code lost:
    
        r30 = r11;
        r33 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0123, code lost:
    
        if ((r23 & 1) != 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0125, code lost:
    
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0129, code lost:
    
        r11 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x012a, code lost:
    
        if (r11 > r4) goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x012c, code lost:
    
        if (r11 == r10) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x012e, code lost:
    
        if (r11 == r4) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0130, code lost:
    
        r28 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x013e, code lost:
    
        if (r30[(r11 + 1) + r20] >= r30[(r11 - 1) + r20]) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0143, code lost:
    
        r5 = r30[(r11 - 1) + r20];
        r12 = r5 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0155, code lost:
    
        r26 = r6 - ((r14 - r12) - r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x015b, code lost:
    
        if (r4 == 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x015d, code lost:
    
        r29 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0162, code lost:
    
        if (r12 != r5) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0164, code lost:
    
        r31 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0169, code lost:
    
        r29 = r26 + (r29 & r31);
        r26 = r5;
        r5 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0173, code lost:
    
        if (r12 <= r13) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0175, code lost:
    
        if (r5 <= r9) goto L177;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(int r35, int r36, defpackage.ua3 r37) {
        /*
            Method dump skipped, instructions count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b60.d(int, int, ua3):void");
    }

    public static final y75 e(gl2 gl2Var) {
        y75 y75Var = gl2Var.C;
        if (y75Var != null) {
            return y75Var;
        }
        throw ru3.d("Required value was null.");
    }
}
