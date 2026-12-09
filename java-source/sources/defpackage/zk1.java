package defpackage;

import android.R;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class zk1 {
    public static final int[] a = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};
    public static final int[] b = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};
    public static final int[] c = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};
    public static final int[] d = {R.attr.name, R.attr.pathData};

    public static final void a(si1 si1Var, al1 al1Var, mo1 mo1Var, if1 if1Var, boolean z, bg1 bg1Var, wl1 wl1Var, bg1 bg1Var2, zf1 zf1Var, g53 g53Var, ih1 ih1Var, int i) {
        g53 g53Var2;
        ih1 ih1Var2 = ih1Var;
        bg1Var.getClass();
        bg1Var2.getClass();
        zf1Var.getClass();
        ih1Var2.e0(865789441);
        int i2 = i | (ih1Var2.f(si1Var) ? 4 : 2) | (ih1Var2.d(mo1Var.ordinal()) ? 256 : 128) | (ih1Var2.f(if1Var) ? 2048 : 1024) | (ih1Var2.g(z) ? 16384 : 8192) | (ih1Var2.h(bg1Var) ? 131072 : 65536) | (ih1Var2.d(wl1Var.ordinal()) ? 1048576 : 524288) | (ih1Var2.h(bg1Var2) ? 8388608 : 4194304) | (ih1Var2.h(zf1Var) ? 67108864 : 33554432) | 805306368;
        if (ih1Var2.U(i2 & 1, (306783379 & i2) != 306783378)) {
            fo1 S = b33.S(ih1Var2);
            c81 c81Var = th4.c;
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new b71((byte) 11);
                ih1Var2.m0(P);
            }
            g53 b2 = va4.b(c81Var, false, (bg1) P);
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            g53 U = w70.U(ih1Var2, b2);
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
            lo4.d(eb0Var, ih1Var2, c2);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            g53 D = u42.D(or4.Z(c81Var), 16.0f, 8.0f);
            y80 a2 = w80.a(new np(16.0f, true, new kp((byte) 0)), g70.B, ih1Var2, 6);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, D);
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
            np npVar = new np(8.0f, true, new kp((byte) 0));
            gy gyVar = g70.z;
            u44 a3 = t44.a(npVar, gyVar, ih1Var2, 54);
            int hashCode3 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            d53 d53Var = d53.a;
            g53 U3 = w70.U(ih1Var2, d53Var);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, a3);
            lo4.d(eb0Var2, ih1Var2, l3);
            ru3.u(hashCode3, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U3);
            int i3 = (i2 << 3) & 112;
            hj1.b(zf1Var, si1Var, ho4.d(2131756121, ih1Var2), null, false, null, qx5.a, ih1Var, ((i2 >> 24) & 14) | 1572864 | i3, 56);
            int i4 = i2 & 14;
            hj1.c(si1Var, new wl2(1.0f, true), null, null, false, d7.I(1771185662, new fr1(if1Var, (byte) 7), ih1Var), ih1Var, i4 | 196608, 28);
            ih1Var.q(true);
            rm1.c(si1Var, th4.d(d53Var, 1.0f), new vn1(al1Var.l.h(), al1Var.m.h()), S, null, qx5.b, ih1Var, i4 | 196656, 16);
            d(si1Var, al1Var, null, ih1Var, i2 & 126);
            u44 a4 = t44.a(new np(12.0f, true, new kp((byte) 0)), gyVar, ih1Var, 54);
            int hashCode4 = Long.hashCode(ih1Var.T);
            to3 l4 = ih1Var.l();
            g53 U4 = w70.U(ih1Var, d53Var);
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var, ih1Var, a4);
            lo4.d(eb0Var2, ih1Var, l4);
            ru3.u(hashCode4, ih1Var, eb0Var3, ih1Var);
            lo4.d(eb0Var4, ih1Var, U4);
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new uv0((byte) 15);
                ih1Var.m0(P2);
            }
            hj1.a((zf1) P2, si1Var, null, false, null, null, null, qx5.c, ih1Var, i3 | 12582918, 124);
            Object P3 = ih1Var.P();
            if (P3 == g70Var) {
                P3 = new uv0((byte) 16);
                ih1Var.m0(P3);
            }
            hj1.b((zf1) P3, si1Var, ho4.d(2131756144, ih1Var), null, false, null, qx5.d, ih1Var, i3 | 1572870, 56);
            ih1Var.q(true);
            ih1Var.q(true);
            rm1.d(si1Var, th4.b(b00.a.a(d53Var, g70.w), 0.5f), null, null, null, false, null, null, null, d7.I(-1571136528, new fk1(bg1Var, bg1Var2, si1Var, al1Var, wl1Var, mo1Var, z), ih1Var), ih1Var, i4 | 805306368, 508);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
            g53Var2 = d53Var;
        } else {
            ih1Var2.X();
            g53Var2 = g53Var;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new i12(si1Var, al1Var, mo1Var, if1Var, z, bg1Var, wl1Var, bg1Var2, zf1Var, g53Var2, i);
        }
    }

    public static final void b(al1 al1Var, mo1 mo1Var, boolean z, bg1 bg1Var, wl1 wl1Var, bg1 bg1Var2, si1 si1Var, g53 g53Var, ih1 ih1Var, int i) {
        ih1Var.e0(733207632);
        int i2 = i | (ih1Var.f(al1Var) ? 4 : 2) | (ih1Var.d(mo1Var.ordinal()) ? 32 : 16) | (ih1Var.g(z) ? 256 : 128) | (ih1Var.h(bg1Var) ? 2048 : 1024) | (ih1Var.d(wl1Var.ordinal()) ? 16384 : 8192) | (ih1Var.h(bg1Var2) ? 131072 : 65536) | (ih1Var.f(si1Var) ? 1048576 : 524288) | (ih1Var.f(g53Var) ? 8388608 : 4194304);
        if (ih1Var.U(i2 & 1, (4793491 & i2) != 4793490)) {
            g53 V = kp0.V(g53Var, "glassLabControls");
            np npVar = new np(4.0f, true, new kp((byte) 0));
            boolean z2 = ((i2 & 14) == 4) | ((57344 & i2) == 16384) | ((458752 & i2) == 131072) | ((3670016 & i2) == 1048576) | ((i2 & 112) == 32) | ((i2 & 896) == 256) | ((i2 & 7168) == 2048);
            Object P = ih1Var.P();
            if (z2 || P == yb0.a) {
                P = new ji(bg1Var2, bg1Var, si1Var, al1Var, wl1Var, mo1Var, z);
                ih1Var.m0(P);
            }
            f27.a(24576, 494, npVar, null, null, (bg1) P, ih1Var, null, V, null, null, false);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new gk1(al1Var, mo1Var, z, bg1Var, wl1Var, bg1Var2, si1Var, g53Var, i);
        }
    }

    public static final void c(final int i, final float f, final j70 j70Var, final bg1 bg1Var, final bg1 bg1Var2, g53 g53Var, int i2, ih1 ih1Var, final int i3, final int i4) {
        int i5;
        int i6;
        final g53 g53Var2;
        final int i7;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1383042391);
        int i8 = (ih1Var2.d(i) ? 4 : 2) | i3 | (ih1Var2.c(f) ? 32 : 16) | (ih1Var2.f(j70Var) ? 256 : 128);
        if ((i3 & 3072) == 0) {
            i8 |= ih1Var2.h(bg1Var) ? 2048 : 1024;
        }
        int i9 = i8 | (ih1Var2.h(bg1Var2) ? 16384 : 8192);
        int i10 = 196608 | i9;
        int i11 = i4 & 64;
        if (i11 != 0) {
            i6 = i9 | 1769472;
            i5 = i2;
        } else {
            i5 = i2;
            i6 = i10 | (ih1Var2.d(i5) ? 1048576 : 524288);
        }
        if (ih1Var2.U(i6 & 1, (i6 & 599187) != 599186)) {
            if (i11 != 0) {
                i5 = 0;
            }
            String d2 = ho4.d(i, ih1Var2);
            String str = (String) bg1Var.k(Float.valueOf(f));
            y80 a2 = w80.a(x92.b, g70.B, ih1Var2, 0);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l = ih1Var2.l();
            d53 d53Var = d53.a;
            g53 U = w70.U(ih1Var2, d53Var);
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
            lo4.d(eb0Var, ih1Var2, a2);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U);
            Object P = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = new b71((byte) 12);
                ih1Var2.m0(P);
            }
            g53 a3 = va4.a(d53Var, (bg1) P);
            int i12 = i5;
            u44 a4 = t44.a(x92.a, g70.y, ih1Var2, 0);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, a3);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var, ih1Var2, a4);
            lo4.d(eb0Var2, ih1Var2, l2);
            ru3.u(hashCode2, ih1Var2, eb0Var3, ih1Var2);
            lo4.d(eb0Var4, ih1Var2, U2);
            iw4 iw4Var = uo.i;
            nv4.b(d2, new wl2(1.0f, true), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4Var, ih1Var, 0, 0, 131068);
            nv4.b(str, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4Var, ih1Var, 0, 0, 131070);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
            boolean f2 = ih1Var2.f(d2) | ih1Var2.f(str);
            Object P2 = ih1Var2.P();
            if (f2 || P2 == g70Var) {
                P2 = new m(d2, str, (byte) 26);
                ih1Var2.m0(P2);
            }
            ez6.a(f, bg1Var2, va4.b(d53Var, false, (bg1) P2), j70Var, i12, false, ih1Var2, ((i6 >> 3) & 14) | ((i6 >> 9) & 112) | ((i6 << 3) & 7168) | (57344 & (i6 >> 6)), 32);
            ih1Var2.q(true);
            g53Var2 = d53Var;
            i7 = i12;
        } else {
            ih1Var2.X();
            g53Var2 = g53Var;
            i7 = i5;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new pg1() { // from class: dk1
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    zk1.c(i, f, j70Var, bg1Var, bg1Var2, g53Var2, i7, (ih1) obj, e44.Z(i3 | 1), i4);
                    return t45.a;
                }
            };
        }
    }

    public static final void d(si1 si1Var, al1 al1Var, g53 g53Var, ih1 ih1Var, int i) {
        int i2;
        ih1 ih1Var2;
        ih1Var.e0(1693068526);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(si1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(al1Var) ? 32 : 16;
        }
        int i3 = i2 | 384;
        byte b2 = 0;
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = u42.a(0.0f);
                ih1Var.m0(P);
            }
            re reVar = (re) P;
            Boolean valueOf = Boolean.valueOf(al1Var.a());
            boolean h = ih1Var.h(reVar) | ((i3 & 112) == 32);
            Object P2 = ih1Var.P();
            if (h || P2 == g70Var) {
                P2 = new x7(al1Var, reVar, null, (byte) 6);
                ih1Var.m0(P2);
            }
            kp0.n((pg1) P2, ih1Var, valueOf);
            tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
            d53 d53Var = d53.a;
            ih1Var2 = ih1Var;
            ux5.a(th4.e(th4.d(d53Var, 1.0f), 56.0f), null, d7.I(876698180, new hk1(tu0Var, si1Var, reVar, b2), ih1Var), ih1Var2, 3072, 6);
            g53Var = d53Var;
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new kb((byte) 9, i, si1Var, al1Var, g53Var);
        }
    }

    public static final void e(final int i, final int i2, ih1 ih1Var, final int i3) {
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1172273696);
        int i4 = i3 | (ih1Var2.d(i) ? 4 : 2) | (ih1Var2.d(i2) ? 32 : 16);
        if (ih1Var2.U(i4 & 1, (i4 & 19) != 18)) {
            g53 G = u42.G(d53.a, 0.0f, 12.0f, 0.0f, 4.0f, 5);
            y80 a2 = w80.a(new np(2.0f, true, new kp((byte) 0)), g70.B, ih1Var2, 6);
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
            nv4.b(ho4.d(i, ih1Var2), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var, 0, 0, 131070);
            nv4.b(ho4.d(i2, ih1Var), null, b80.b(0.6f, ((b80) ih1Var.j(vd0.a)).a), 0L, 0L, null, 0L, 0, false, 0, 0, uo.j, ih1Var, 0, 0, 131066);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new pg1(i, i2, i3) { // from class: ek1
                public final /* synthetic */ int o;
                public final /* synthetic */ int p;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(1);
                    zk1.e(this.o, this.p, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    public static final void f(si1 si1Var, String str, boolean z, zf1 zf1Var, ih1 ih1Var, int i) {
        ih1Var.e0(-816363320);
        byte b2 = 4;
        int i2 = i | (ih1Var.f(si1Var) ? 4 : 2) | (ih1Var.f(str) ? 32 : 16) | (ih1Var.g(z) ? 256 : 128) | (ih1Var.h(zf1Var) ? 2048 : 1024);
        byte b3 = 1;
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z2 = (i2 & 896) == 256;
            Object P = ih1Var.P();
            if (z2 || P == yb0.a) {
                P = new gi(b2, z);
                ih1Var.m0(P);
            }
            hj1.c(si1Var, va4.b(d53.a, false, (bg1) P), zf1Var, null, false, d7.I(-864346997, new qj1(b3, str, z), ih1Var), ih1Var, (i2 & 14) | 196608 | ((i2 >> 3) & 896), 24);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ll0((Object) si1Var, (Object) str, z, (Object) zf1Var, i, (byte) 2);
        }
    }

    public static final String g(float f) {
        return String.format(Locale.ROOT, "%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
    }

    public static final String h(float f) {
        return String.format(Locale.ROOT, "%.0f dp", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
    }

    public static final boolean i(float f) {
        return Float.isNaN(f) || Math.abs(f) < 0.5f;
    }

    public static final String j(float f) {
        return String.format(Locale.ROOT, "%.0f%%", Arrays.copyOf(new Object[]{Float.valueOf(f * 100.0f)}, 1));
    }

    public static final void k(ro2 ro2Var, String str, final int i, final int i2, final ab0 ab0Var) {
        ro2.c0(ro2Var, str, new ab0(639312271, true, new qg1() { // from class: ck1
            @Override // defpackage.qg1
            public final Object e(Object obj, Object obj2, Object obj3) {
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    zk1.e(i, i2, ih1Var, 0);
                    ab0Var.f(ih1Var, 0);
                } else {
                    ih1Var.X();
                }
                return t45.a;
            }
        }), 2);
    }

    public static final void l(ro2 ro2Var, String str, final int i, final jk1 jk1Var, final j70 j70Var, final bg1 bg1Var) {
        ro2.c0(ro2Var, str, new ab0(-1294793185, true, new qg1() { // from class: zj1
            @Override // defpackage.qg1
            public final Object e(Object obj, Object obj2, Object obj3) {
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((cn2) obj).getClass();
                if (ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    jk1 jk1Var2 = jk1Var;
                    float floatValue = ((Number) jk1Var2.get()).floatValue();
                    boolean h = ih1Var.h(jk1Var2);
                    Object P = ih1Var.P();
                    if (h || P == yb0.a) {
                        ql0 ql0Var = new ql0(1, jk1Var2, jk1.class, "set", "set(Ljava/lang/Object;)V", 0, (byte) 14);
                        ih1Var.m0(ql0Var);
                        P = ql0Var;
                    }
                    zk1.c(i, floatValue, j70Var, bg1Var, (bg1) ((ah1) P), null, 0, ih1Var, 0, 96);
                } else {
                    ih1Var.X();
                }
                return t45.a;
            }
        }), 2);
    }
}
