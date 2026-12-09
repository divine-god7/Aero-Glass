package defpackage;

import android.view.View;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class rm1 {
    public static final float a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;
    public static final float i;
    public static final float j;
    public static final float k;
    public static final float l;
    public static final float m;
    public static final float n;

    static {
        float f2 = ip1.a;
        a = 19.5f;
        b = 600.0f;
        c = 580.0f;
        d = 650.0f;
        e = 24.0f;
        f = 40.0f;
        g = 20.0f;
        h = 32.0f;
        i = 16.0f;
        j = 10.0f;
        k = 20.0f;
        l = 12.0f;
        m = 18.0f;
        n = 8.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final java.lang.String r19, final java.lang.String r20, final defpackage.zf1 r21, final defpackage.si1 r22, final defpackage.zf1 r23, defpackage.g53 r24, final java.lang.String r25, final java.lang.String r26, defpackage.zf1 r27, final defpackage.yf r28, final defpackage.pg1 r29, defpackage.ih1 r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm1.a(java.lang.String, java.lang.String, zf1, si1, zf1, g53, java.lang.String, java.lang.String, zf1, yf, pg1, ih1, int, int):void");
    }

    public static final void b(final si1 si1Var, final g53 g53Var, fo1 fo1Var, final boolean z, final float f2, final float f3, final boolean z2, final ab0 ab0Var, ih1 ih1Var, final int i2) {
        si1 si1Var2;
        int i3;
        final fo1 fo1Var2;
        int i4;
        fo1 c0;
        float f4;
        g53 d2;
        ih1Var.e0(1128261764);
        if ((i2 & 6) == 0) {
            si1Var2 = si1Var;
            i3 = (ih1Var.f(si1Var2) ? 4 : 2) | i2;
        } else {
            si1Var2 = si1Var;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(g53Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.g(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ih1Var.c(f2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ih1Var.c(f3) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= ih1Var.g(z2) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= ih1Var.h(ab0Var) ? 8388608 : 4194304;
        }
        if (ih1Var.U(i3 & 1, (4793491 & i3) != 4793490)) {
            ih1Var.Z();
            if ((i2 & 1) == 0 || ih1Var.B()) {
                i4 = i3 & (-897);
                c0 = b33.c0(ip1.b, ip1.d, ip1.e * 1.1f, ip1.l, ih1Var);
            } else {
                ih1Var.X();
                i4 = i3 & (-897);
                c0 = fo1Var;
            }
            ih1Var.r();
            d53 d53Var = d53.a;
            if (z) {
                f4 = 2.0f;
                d2 = th4.n(d53Var, f3 * 2.0f, 0.0f, 2);
            } else {
                f4 = 2.0f;
                d2 = th4.d(d53Var, 1.0f);
            }
            ab0 I = d7.I(-1814958463, new dk(d2, z, ab0Var), ih1Var);
            if (z2) {
                ih1Var.d0(-366969374);
                g53 e2 = th4.e(g53Var.f(d2), f3);
                ey0 ey0Var = new ey0(f2);
                ey0 ey0Var2 = new ey0(f3 / f4);
                if (ey0Var.compareTo(ey0Var2) > 0) {
                    ey0Var = ey0Var2;
                }
                d7.b(si1Var2, e2, new vn1(ey0Var.o), c0, null, null, null, null, d7.I(1130099612, new pm1(I, (byte) 0), ih1Var), ih1Var, (i4 & 14) | 100663296, 240);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-366657638);
                g53 e3 = th4.e(g53Var.f(d2), f3);
                i33 c2 = wz.c(g70.p, false);
                int hashCode = Long.hashCode(ih1Var.T);
                to3 l2 = ih1Var.l();
                g53 U = w70.U(ih1Var, e3);
                sb0.d.getClass();
                ih1Var.g0();
                if (ih1Var.S) {
                    ih1Var.k(gl2.g0);
                } else {
                    ih1Var.p0();
                }
                lo4.d(c53.t, ih1Var, c2);
                lo4.d(c53.s, ih1Var, l2);
                lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                lo4.c(ih1Var);
                lo4.d(c53.r, ih1Var, U);
                I.f(ih1Var, 6);
                ih1Var.q(true);
                ih1Var.q(false);
            }
            fo1Var2 = c0;
        } else {
            ih1Var.X();
            fo1Var2 = fo1Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: qm1
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rm1.b(si1.this, g53Var, fo1Var2, z, f2, f3, z2, ab0Var, (ih1) obj, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void c(si1 si1Var, g53 g53Var, xn1 xn1Var, fo1 fo1Var, ek3 ek3Var, ab0 ab0Var, ih1 ih1Var, int i2, int i3) {
        int i4;
        xn1 xn1Var2;
        fo1 fo1Var2;
        ek3 ek3Var2;
        int i5;
        int i6;
        int i7;
        ih1Var.e0(-370994819);
        if ((i2 & 6) == 0) {
            i4 = (ih1Var.f(si1Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ih1Var.f(g53Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            if ((i3 & 4) == 0) {
                xn1Var2 = xn1Var;
                if (ih1Var.f(xn1Var2)) {
                    i7 = 256;
                    i4 |= i7;
                }
            } else {
                xn1Var2 = xn1Var;
            }
            i7 = 128;
            i4 |= i7;
        } else {
            xn1Var2 = xn1Var;
        }
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                fo1Var2 = fo1Var;
                if (ih1Var.f(fo1Var2)) {
                    i6 = 2048;
                    i4 |= i6;
                }
            } else {
                fo1Var2 = fo1Var;
            }
            i6 = 1024;
            i4 |= i6;
        } else {
            fo1Var2 = fo1Var;
        }
        if ((i2 & 24576) == 0) {
            i4 |= 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= ih1Var.h(ab0Var) ? 131072 : 65536;
        }
        if (ih1Var.U(i4 & 1, (74899 & i4) != 74898)) {
            ih1Var.Z();
            if ((i2 & 1) == 0 || ih1Var.B()) {
                if ((i3 & 4) != 0) {
                    float f2 = ip1.a;
                    xn1Var2 = new vn1(28.0f);
                    i4 &= -897;
                }
                if ((i3 & 8) != 0) {
                    fo1Var2 = b33.S(ih1Var);
                    i4 &= -7169;
                }
                float f3 = ip1.a;
                ek3Var2 = new gk3(24.0f, 24.0f, 24.0f, 24.0f);
                i5 = i4 & (-57345);
            } else {
                ih1Var.X();
                if ((i3 & 4) != 0) {
                    i4 &= -897;
                }
                if ((i3 & 8) != 0) {
                    i4 &= -7169;
                }
                i5 = i4 & (-57345);
                ek3Var2 = ek3Var;
            }
            xn1 xn1Var3 = xn1Var2;
            fo1 fo1Var3 = fo1Var2;
            ih1Var.r();
            d7.b(si1Var, g53Var, xn1Var3, fo1Var3, null, null, null, null, d7.I(704320890, new my2(ek3Var2, ab0Var, (byte) 12), ih1Var), ih1Var, (i5 & 14) | 100663296 | (i5 & 112) | (i5 & 896) | (i5 & 7168), 240);
            xn1Var2 = xn1Var3;
            fo1Var2 = fo1Var3;
        } else {
            ih1Var.X();
            ek3Var2 = ek3Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new gt0(si1Var, g53Var, xn1Var2, fo1Var2, ek3Var2, ab0Var, i2, i3, (byte) 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(defpackage.si1 r22, defpackage.g53 r23, java.lang.String r24, defpackage.zf1 r25, defpackage.zf1 r26, boolean r27, defpackage.fo1 r28, defpackage.yf r29, defpackage.zf1 r30, defpackage.ab0 r31, defpackage.ih1 r32, int r33, int r34) {
        /*
            Method dump skipped, instructions count: 830
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rm1.d(si1, g53, java.lang.String, zf1, zf1, boolean, fo1, yf, zf1, ab0, ih1, int, int):void");
    }

    public static final void e(g53 g53Var, ih1 ih1Var, int i2) {
        g53 g53Var2;
        ih1Var.e0(1450980429);
        int i3 = (ih1Var.f(g53Var) ? 4 : 2) | i2;
        byte b2 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            float f2 = ip1.a;
            g53Var2 = g53Var;
            wz.a(b33.p(th4.l(u42.G(g53Var2, 0.0f, 6.0f, 0.0f, 0.0f, 13), 58.0f, 4.0f), b80.b(0.3f, ((b80) ih1Var.j(vd0.a)).a), q44.a), ih1Var, 0);
        } else {
            g53Var2 = g53Var;
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new q61(g53Var2, i2, b2);
        }
    }

    public static final void f(String str, zf1 zf1Var, zf1 zf1Var2, zf1 zf1Var3, ih1 ih1Var, int i2) {
        float f2;
        int i3;
        int i4;
        float f3;
        d53 d53Var;
        boolean z;
        b00 b00Var;
        int i5;
        d53 d53Var2;
        ih1 ih1Var2 = ih1Var;
        hy hyVar = g70.s;
        ih1Var2.e0(1807639422);
        int i6 = i2 | (ih1Var2.f(str) ? 4 : 2) | (ih1Var2.h(zf1Var) ? 32 : 16) | (ih1Var2.h(zf1Var2) ? 256 : 128) | (ih1Var2.h(zf1Var3) ? 2048 : 1024);
        if (ih1Var2.U(i6 & 1, (i6 & 1171) != 1170)) {
            d53 d53Var3 = d53.a;
            g53 d2 = th4.d(d53Var3, 1.0f);
            float f4 = ip1.a;
            g53 E = u42.E(th4.e(u42.G(d2, 0.0f, 15.0f, 0.0f, 9.0f, 5), 42.0f), 15.0f, 0.0f, 2);
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U = w70.U(ih1Var2, E);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, c2);
            lo4.d(c53.s, ih1Var2, l2);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U);
            b00 b00Var2 = b00.a;
            if (zf1Var3 != null) {
                ih1Var2.d0(-526616221);
                f2 = 42.0f;
                g((d52) uf2.k.getValue(), ho4.d(2131755140, ih1Var2), zf1Var3, false, b00Var2.a(d53Var3, hyVar), ih1Var2, ((i6 >> 3) & 896) | 3072);
                ih1Var2.q(false);
                i3 = i6;
                i4 = 2;
                f3 = 0.0f;
                d53Var = d53Var3;
                z = false;
            } else {
                f2 = 42.0f;
                if (zf1Var != null) {
                    ih1Var2.d0(-526277112);
                    i3 = i6;
                    i4 = 2;
                    f3 = 0.0f;
                    z = false;
                    d53Var = d53Var3;
                    g(uf2.f(), ho4.d(2131755141, ih1Var2), zf1Var, false, b00Var2.a(d53Var3, hyVar), ih1Var2, ((i6 << 3) & 896) | 3072);
                    ih1Var2.q(false);
                } else {
                    i3 = i6;
                    i4 = 2;
                    f3 = 0.0f;
                    d53Var = d53Var3;
                    z = false;
                    ih1Var2.d0(-525979202);
                    ih1Var2.q(false);
                }
            }
            if (str != null) {
                ih1Var2.d0(-525924456);
                iw4 iw4Var = uo.e;
                g53 E2 = u42.E(b00Var2.a(d53Var, g70.t), f2 + n, f3, i4);
                Object P = ih1Var2.P();
                if (P == yb0.a) {
                    P = new b71((byte) 14);
                    ih1Var2.m0(P);
                }
                b00Var = b00Var2;
                i5 = i3;
                d53Var2 = d53Var;
                nv4.b(str, va4.b(E2, z, (bg1) P), 0L, 0L, 0L, new vs4(3), 0L, 2, false, 1, 0, iw4Var, ih1Var, i3 & 14, 24960, 109564);
                ih1Var2 = ih1Var;
                z = false;
                ih1Var2.q(false);
            } else {
                b00Var = b00Var2;
                i5 = i3;
                d53Var2 = d53Var;
                ih1Var2.d0(-525508994);
                ih1Var2.q(z);
            }
            if (zf1Var2 != null) {
                ih1Var2.d0(-525470771);
                g(uf2.e(), ho4.d(2131755142, ih1Var2), zf1Var2, true, b00Var.a(d53Var2, g70.u), ih1Var2, (i5 & 896) | 3072);
                ih1Var2.q(z);
            } else {
                ih1Var2.d0(-525177666);
                ih1Var2.q(z);
            }
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new b(str, zf1Var, zf1Var2, zf1Var3, i2, (byte) 11);
        }
    }

    public static final void g(d52 d52Var, String str, zf1 zf1Var, boolean z, g53 g53Var, ih1 ih1Var, int i2) {
        d52 d52Var2;
        int i3;
        zf1 zf1Var2;
        long b2;
        ih1 ih1Var2;
        ih1 ih1Var3 = ih1Var;
        ih1Var3.e0(-968474598);
        if ((i2 & 6) == 0) {
            d52Var2 = d52Var;
            i3 = (ih1Var3.f(d52Var2) ? 4 : 2) | i2;
        } else {
            d52Var2 = d52Var;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var3.f(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            zf1Var2 = zf1Var;
            i3 |= ih1Var3.h(zf1Var2) ? 256 : 128;
        } else {
            zf1Var2 = zf1Var;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var3.g(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ih1Var3.f(g53Var) ? 16384 : 8192;
        }
        if (ih1Var3.U(i3 & 1, (i3 & 9363) != 9362)) {
            float H = x92.H(((o80) ih1Var3.j(p80.a)).n);
            ri1 ri1Var = ri1.q;
            boolean z2 = ((H > 0.5f ? 1 : (H == 0.5f ? 0 : -1)) < 0 ? ri1Var : ri1.p) == ri1Var;
            if (z) {
                ih1Var3.d0(1303823115);
                b2 = tw4.b(z2, ih1Var3);
                ih1Var3.q(false);
            } else if (z2) {
                ih1Var3.d0(1303824599);
                ih1Var3.q(false);
                b2 = b80.b(0.25f, b80.b);
            } else {
                ih1Var3.d0(1303826456);
                ih1Var3.q(false);
                b2 = b80.b(0.5f, b80.d);
            }
            float f2 = ip1.a;
            g53 k2 = th4.k(g53Var, 42.0f);
            p44 p44Var = q44.a;
            g53 p = b33.p(d7.g(k2, p44Var), b2, e44.c);
            long j2 = b80.d;
            g53 p2 = e44.p(zo6.a(p, 1.0f, b80.b(0.3f, j2), p44Var), false, null, new t34(0), zf1Var2, 9);
            boolean z3 = (i3 & 112) == 32;
            Object P = ih1Var.P();
            if (z3 || P == yb0.a) {
                P = new ti(str, (byte) 19);
                ih1Var2 = ih1Var;
                ih1Var2.m0(P);
            } else {
                ih1Var2 = ih1Var;
            }
            g53 b3 = va4.b(p2, false, (bg1) P);
            i33 c2 = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U = w70.U(ih1Var2, b3);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(gl2.g0);
            } else {
                ih1Var2.p0();
            }
            lo4.d(c53.t, ih1Var2, c2);
            lo4.d(c53.s, ih1Var2, l2);
            lo4.d(c53.u, ih1Var2, Integer.valueOf(hashCode));
            lo4.c(ih1Var2);
            lo4.d(c53.r, ih1Var2, U);
            if (z) {
                ih1Var2.d0(321875013);
            } else {
                ih1Var2.d0(321875943);
                j2 = ((b80) ih1Var2.j(vd0.a)).a;
            }
            ih1Var2.q(false);
            ih1Var3 = ih1Var2;
            r32.a(d52Var2, null, th4.k(d53.a, m), j2, ih1Var3, (i3 & 14) | 432, 0);
            ih1Var3.q(true);
        } else {
            ih1Var3.X();
        }
        ey3 u = ih1Var3.u();
        if (u != null) {
            u.d = new om1(d52Var, str, zf1Var, z, g53Var, i2);
        }
    }

    public static final void h(si1 si1Var, final String str, final zf1 zf1Var, final zf1 zf1Var2, final boolean z, final float f2, final vn1 vn1Var, final float f3, final fo1 fo1Var, final yf yfVar, final zf1 zf1Var3, final g53 g53Var, final ab0 ab0Var, ih1 ih1Var, final int i2, final int i3) {
        int i4;
        String str2;
        final zf1 zf1Var4;
        zf1 zf1Var5;
        boolean z2;
        zf1 zf1Var6;
        int i5;
        ab0 ab0Var2;
        final si1 si1Var2;
        ih1 ih1Var2;
        ih1Var.e0(-2050799073);
        if ((i2 & 6) == 0) {
            i4 = (ih1Var.f(si1Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            str2 = str;
            i4 |= ih1Var.f(str2) ? 32 : 16;
        } else {
            str2 = str;
        }
        if ((i2 & 384) == 0) {
            zf1Var4 = zf1Var;
            i4 |= ih1Var.h(zf1Var4) ? 256 : 128;
        } else {
            zf1Var4 = zf1Var;
        }
        if ((i2 & 3072) == 0) {
            zf1Var5 = zf1Var2;
            i4 |= ih1Var.h(zf1Var5) ? 2048 : 1024;
        } else {
            zf1Var5 = zf1Var2;
        }
        if ((i2 & 24576) == 0) {
            z2 = z;
            i4 |= ih1Var.g(z2) ? 16384 : 8192;
        } else {
            z2 = z;
        }
        if ((i2 & 196608) == 0) {
            i4 |= ih1Var.c(f2) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= ih1Var.f(vn1Var) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= ih1Var.c(f3) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= ih1Var.f(fo1Var) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= (i2 & 1073741824) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 536870912 : 268435456;
        }
        int i6 = i4;
        if ((i3 & 6) == 0) {
            zf1Var6 = zf1Var3;
            i5 = i3 | (ih1Var.h(zf1Var6) ? 4 : 2);
        } else {
            zf1Var6 = zf1Var3;
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= ih1Var.f(g53Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            ab0Var2 = ab0Var;
            i5 |= ih1Var.h(ab0Var2) ? 256 : 128;
        } else {
            ab0Var2 = ab0Var;
        }
        if (ih1Var.U(i6 & 1, ((i6 & 306783379) == 306783378 && (i5 & 147) == 146) ? false : true)) {
            WeakHashMap weakHashMap = lf5.w;
            float c2 = n63.i(wn4.c(ih1Var).e, ih1Var).c();
            float f4 = ey0.a(c2, h) > 0 ? c2 : 0.0f;
            float c3 = n63.i(wn4.c(ih1Var).c, ih1Var).c();
            boolean z3 = ey0.a(c3, c2) > 0;
            float f5 = z3 ? c3 + f2 : f2 + f4;
            float f6 = i;
            if (!z3) {
                f6 = ((ey0) or4.I(new ey0(f6), new ey0((c2 - f4) - f2))).o;
            }
            final String str3 = str2;
            final boolean z4 = z2;
            final float f7 = f5;
            final zf1 zf1Var7 = zf1Var5;
            final ab0 ab0Var3 = ab0Var2;
            final zf1 zf1Var8 = zf1Var6;
            final float f8 = f6;
            si1Var2 = si1Var;
            ih1Var2 = ih1Var;
            a56.a(si1Var2, d7.I(-499086179, new pg1() { // from class: im1
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ih1 ih1Var3 = (ih1) obj;
                    int intValue = ((Integer) obj2).intValue();
                    boolean U = ih1Var3.U(intValue & 1, (intValue & 3) != 2);
                    t45 t45Var = t45.a;
                    if (!U) {
                        ih1Var3.X();
                        return t45Var;
                    }
                    g53 d2 = th4.d(b33.Y(g53Var, yfVar, ((Boolean) ih1Var3.j(zy3.a)).booleanValue()), 1.0f);
                    float f9 = f2;
                    g53 G = u42.G(d2, f9, 0.0f, f9, f7, 2);
                    final float f10 = f3;
                    g53 A = ux5.A(G, 0.0f, f10, 1);
                    Object P = ih1Var3.P();
                    if (P == yb0.a) {
                        P = fj.k;
                        ih1Var3.m0(P);
                    }
                    g53 a2 = tq4.a(A, t45Var, (PointerInputEventHandler) P);
                    ri1 ri1Var = x92.H(((o80) ih1Var3.j(p80.a)).n) < 0.5f ? ri1.q : ri1.p;
                    final boolean z5 = z4;
                    final float f11 = f8;
                    final String str4 = str3;
                    final zf1 zf1Var9 = zf1Var4;
                    final zf1 zf1Var10 = zf1Var7;
                    final zf1 zf1Var11 = zf1Var8;
                    final ab0 ab0Var4 = ab0Var3;
                    d7.b(si1.this, a2, vn1Var, fo1Var, null, null, ri1Var, null, d7.I(-935036928, new qg1() { // from class: km1
                        @Override // defpackage.qg1
                        public final Object e(Object obj3, Object obj4, Object obj5) {
                            eb0 eb0Var;
                            ih1 ih1Var4 = (ih1) obj4;
                            int intValue2 = ((Integer) obj5).intValue();
                            ((a00) obj3).getClass();
                            if (ih1Var4.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                                g53 g53Var2 = d53.a;
                                g53 d3 = th4.d(g53Var2, 1.0f);
                                boolean z6 = z5;
                                g53 G2 = u42.G(d3.f(z6 ? th4.b(g53Var2, 1.0f) : g53Var2), 0.0f, 0.0f, 0.0f, f10 + f11, 7);
                                lp lpVar = x92.b;
                                fy fyVar = g70.B;
                                y80 a3 = w80.a(lpVar, fyVar, ih1Var4, 0);
                                int hashCode = Long.hashCode(ih1Var4.T);
                                to3 l2 = ih1Var4.l();
                                g53 U2 = w70.U(ih1Var4, G2);
                                sb0.d.getClass();
                                ih1Var4.g0();
                                boolean z7 = ih1Var4.S;
                                sf2 sf2Var = gl2.g0;
                                if (z7) {
                                    ih1Var4.k(sf2Var);
                                } else {
                                    ih1Var4.p0();
                                }
                                eb0 eb0Var2 = c53.t;
                                lo4.d(eb0Var2, ih1Var4, a3);
                                eb0 eb0Var3 = c53.s;
                                lo4.d(eb0Var3, ih1Var4, l2);
                                Integer valueOf = Integer.valueOf(hashCode);
                                eb0 eb0Var4 = c53.u;
                                lo4.d(eb0Var4, ih1Var4, valueOf);
                                lo4.c(ih1Var4);
                                eb0 eb0Var5 = c53.r;
                                lo4.d(eb0Var5, ih1Var4, U2);
                                String str5 = str4;
                                zf1 zf1Var12 = zf1Var9;
                                zf1 zf1Var13 = zf1Var10;
                                zf1 zf1Var14 = zf1Var11;
                                boolean z8 = (str5 == null && zf1Var12 == null && zf1Var13 == null && zf1Var14 == null) ? false : true;
                                g53 d4 = th4.d(g53Var2, 1.0f);
                                i33 c4 = wz.c(g70.p, false);
                                int hashCode2 = Long.hashCode(ih1Var4.T);
                                to3 l3 = ih1Var4.l();
                                g53 U3 = w70.U(ih1Var4, d4);
                                ih1Var4.g0();
                                if (ih1Var4.S) {
                                    ih1Var4.k(sf2Var);
                                } else {
                                    ih1Var4.p0();
                                }
                                lo4.d(eb0Var2, ih1Var4, c4);
                                lo4.d(eb0Var3, ih1Var4, l3);
                                ru3.u(hashCode2, ih1Var4, eb0Var4, ih1Var4);
                                lo4.d(eb0Var5, ih1Var4, U3);
                                rm1.e(b00.a.a(g53Var2, g70.q), ih1Var4, 0);
                                if (z8) {
                                    ih1Var4.d0(899323300);
                                    eb0Var = eb0Var5;
                                    rm1.f(str5, zf1Var12, zf1Var13, zf1Var14, ih1Var4, 0);
                                } else {
                                    eb0Var = eb0Var5;
                                    ih1Var4.d0(2109256966);
                                }
                                ih1Var4.q(false);
                                ih1Var4.q(true);
                                z80 z80Var = z80.a;
                                if (z6) {
                                    g53Var2 = z80Var.a(g53Var2, true);
                                }
                                g53 g53Var3 = g53Var2;
                                float f12 = ip1.a;
                                g53 G3 = u42.G(g53Var3, 16.0f, z8 ? rm1.j : rm1.k, 16.0f, 0.0f, 8);
                                y80 a4 = w80.a(new np(rm1.l, true, new kp((byte) 0)), fyVar, ih1Var4, 6);
                                int hashCode3 = Long.hashCode(ih1Var4.T);
                                to3 l4 = ih1Var4.l();
                                g53 U4 = w70.U(ih1Var4, G3);
                                ih1Var4.g0();
                                if (ih1Var4.S) {
                                    ih1Var4.k(sf2Var);
                                } else {
                                    ih1Var4.p0();
                                }
                                lo4.d(eb0Var2, ih1Var4, a4);
                                lo4.d(eb0Var3, ih1Var4, l4);
                                ru3.u(hashCode3, ih1Var4, eb0Var4, ih1Var4);
                                lo4.d(eb0Var, ih1Var4, U4);
                                ab0Var4.e(z80Var, ih1Var4, 6);
                                ih1Var4.q(true);
                                ih1Var4.q(true);
                            } else {
                                ih1Var4.X();
                            }
                            return t45.a;
                        }
                    }, ih1Var3), ih1Var3, 100663296, 176);
                    return t45Var;
                }
            }, ih1Var2), ih1Var2, (i6 & 14) | 48);
        } else {
            si1Var2 = si1Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new pg1() { // from class: jm1
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(i2 | 1);
                    int Z2 = e44.Z(i3);
                    rm1.h(si1.this, str, zf1Var, zf1Var2, z, f2, vn1Var, f3, fo1Var, yfVar, zf1Var3, g53Var, ab0Var, (ih1) obj, Z, Z2);
                    return t45.a;
                }
            };
        }
    }

    public static final float i(int i2, int i3, ih1 ih1Var) {
        boolean z = true;
        boolean z2 = (i3 & 1) == 0;
        Object obj = (View) ih1Var.j(e7.f);
        tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
        int i4 = (i2 & 14) ^ 6;
        boolean h2 = ((i4 > 4 && ih1Var.g(z2)) || (i2 & 6) == 4) | ih1Var.h(obj);
        Object P = ih1Var.P();
        Object obj2 = yb0.a;
        if (h2 || P == obj2) {
            P = new bd0(z2, obj, (byte) 3);
            ih1Var.m0(P);
        }
        zf1 zf1Var = (zf1) P;
        boolean f2 = ih1Var.f(obj);
        if ((i4 <= 4 || !ih1Var.g(z2)) && (i2 & 6) != 4) {
            z = false;
        }
        boolean z3 = f2 | z;
        Object P2 = ih1Var.P();
        if (z3 || P2 == obj2) {
            P2 = ru3.f(((Number) zf1Var.a()).intValue(), ih1Var);
        }
        qm3 qm3Var = (qm3) P2;
        Boolean valueOf = Boolean.valueOf(z2);
        boolean f3 = ih1Var.f(qm3Var) | ih1Var.f(zf1Var);
        Object P3 = ih1Var.P();
        if (f3 || P3 == obj2) {
            P3 = new n((Object) zf1Var, (Object) qm3Var, (ne0) null, (byte) 24);
            ih1Var.m0(P3);
        }
        kp0.o(obj, valueOf, (pg1) P3, ih1Var);
        return tu0Var.L0(qm3Var.h());
    }
}
