package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class vl1 {
    public static final t11 a = new t11(rv.q, (byte) 1);
    public static final float b = 0.5f;
    public static final float c = 6.0f;
    public static final float d = 8.0f;
    public static final float e = 12.0f;
    public static final float f = 14.0f;
    public static final float g = 17.0f;
    public static final float h = 20.0f;
    public static final float i = 8.0f;

    /* JADX WARN: Removed duplicated region for block: B:17:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final java.lang.String r15, final defpackage.zf1 r16, defpackage.g53 r17, boolean r18, boolean r19, defpackage.ih1 r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl1.a(java.lang.String, zf1, g53, boolean, boolean, ih1, int, int):void");
    }

    public static final void b(final String str, final boolean z, final zf1 zf1Var, g53 g53Var, pg1 pg1Var, ih1 ih1Var, final int i2, final int i3) {
        int i4;
        final g53 g53Var2;
        final pg1 pg1Var2;
        str.getClass();
        zf1Var.getClass();
        ih1Var.e0(301884966);
        int i5 = (ih1Var.f(str) ? 4 : 2) | i2 | (ih1Var.g(z) ? 32 : 16) | (ih1Var.h(zf1Var) ? 256 : 128);
        int i6 = i3 & 8;
        if (i6 != 0) {
            i4 = i5 | 3072;
        } else {
            i4 = i5 | (ih1Var.f(g53Var) ? 2048 : 1024);
        }
        int i7 = i3 & 16;
        if (i7 != 0) {
            i4 |= 24576;
        } else if ((i2 & 24576) == 0) {
            i4 |= ih1Var.h(pg1Var) ? 16384 : 8192;
        }
        if (ih1Var.U(i4 & 1, (i4 & 9363) != 9362)) {
            g53 g53Var3 = i6 != 0 ? d53.a : g53Var;
            pg1 pg1Var3 = i7 != 0 ? null : pg1Var;
            h(if6.c(g53Var3, z, new t34(3), zf1Var), d7.I(824198365, new xq1(pg1Var3, str, z, ml1.a(ih1Var)), ih1Var), ih1Var, 48);
            g53Var2 = g53Var3;
            pg1Var2 = pg1Var3;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
            pg1Var2 = pg1Var;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: sl1
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    vl1.b(str, z, zf1Var, g53Var2, pg1Var2, (ih1) obj, e44.Z(i2 | 1), i3);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final java.lang.String r23, defpackage.g53 r24, java.lang.String r25, defpackage.zf1 r26, boolean r27, defpackage.d52 r28, long r29, defpackage.pg1 r31, defpackage.pg1 r32, defpackage.ih1 r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl1.c(java.lang.String, g53, java.lang.String, zf1, boolean, d52, long, pg1, pg1, ih1, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0137  */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(defpackage.g53 r38, java.lang.String r39, java.lang.String r40, float r41, defpackage.ab0 r42, defpackage.ih1 r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 898
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl1.d(g53, java.lang.String, java.lang.String, float, ab0, ih1, int, int):void");
    }

    public static final void e(float f2, bg1 bg1Var, String str, String str2, g53 g53Var, ih1 ih1Var, int i2) {
        String str3;
        String str4;
        bg1 bg1Var2;
        float f3;
        bg1Var.getClass();
        str.getClass();
        str2.getClass();
        ih1Var.e0(-1799212880);
        int i3 = (ih1Var.c(f2) ? 4 : 2) | i2 | (ih1Var.h(bg1Var) ? 32 : 16) | (ih1Var.f(str) ? 256 : 128) | (ih1Var.f(str2) ? 2048 : 1024);
        if (ih1Var.U(i3 & 1, (i3 & 9363) != 9362)) {
            str3 = str2;
            sc5 sc5Var = new sc5(ml1.a(ih1Var), str, f2, bg1Var, str3);
            str4 = str;
            f3 = f2;
            bg1Var2 = bg1Var;
            h(g53Var, d7.I(-1107948633, sc5Var, ih1Var), ih1Var, 54);
        } else {
            str3 = str2;
            str4 = str;
            bg1Var2 = bg1Var;
            f3 = f2;
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new lk(f3, bg1Var2, str4, str3, g53Var, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(final java.lang.String r22, final boolean r23, final defpackage.bg1 r24, defpackage.g53 r25, boolean r26, defpackage.zf1 r27, defpackage.ih1 r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vl1.f(java.lang.String, boolean, bg1, g53, boolean, zf1, ih1, int, int):void");
    }

    public static final void g(d52 d52Var, long j, ih1 ih1Var, int i2) {
        ih1Var.e0(-392781275);
        int i3 = (ih1Var.f(d52Var) ? 4 : 2) | i2 | (ih1Var.e(j) ? 32 : 16);
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            float f2 = ml1.a;
            d53 d53Var = d53.a;
            g53 p = b33.p(th4.k(d53Var, 28.0f), j, ux5.M(new vn1(7.0f)));
            i33 c2 = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, p);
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
            r32.a(d52Var, null, th4.k(d53Var, h), b80.d, ih1Var, (i3 & 14) | 3504, 0);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new n7(d52Var, j, i2);
        }
    }

    public static final void h(g53 g53Var, ab0 ab0Var, ih1 ih1Var, int i2) {
        int i3;
        ih1Var.e0(-1438768055);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(g53Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.h(ab0Var) ? 32 : 16;
        }
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            g53 d2 = th4.d(g53Var, 1.0f);
            float f2 = ip1.a;
            g53 D = u42.D(th4.g(d2, 52.0f, 0.0f, 2), 16.0f, d);
            int i4 = ((i3 << 6) & 7168) | 432;
            u44 a2 = t44.a(new np(e, true, new kp((byte) 0)), g70.z, ih1Var, 54);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, D);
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
            ab0Var.e(x44.a, ih1Var, Integer.valueOf(((i4 >> 6) & 112) | 6));
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new sc(g53Var, ab0Var, i2, (byte) 3);
        }
    }

    public static final void i(String str, String str2, long j, g53 g53Var, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        ih1 ih1Var3 = ih1Var;
        ih1Var3.e0(1949862979);
        int i3 = i2 | (ih1Var3.f(str) ? 4 : 2) | (ih1Var3.f(str2) ? 32 : 16) | (ih1Var3.e(j) ? 256 : 128) | (ih1Var3.f(g53Var) ? 2048 : 1024);
        if (ih1Var3.U(i3 & 1, (i3 & 1171) != 1170)) {
            wv4 a2 = zi6.a(ih1Var3);
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object P = ih1Var3.P();
            g70 g70Var = yb0.a;
            Object obj = P;
            if (z || P == g70Var) {
                List K = ko4.K(str, new char[]{' '}, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : K) {
                    if (((String) obj2).length() > 0) {
                        arrayList.add(obj2);
                    }
                }
                ih1Var3.m0(arrayList);
                obj = arrayList;
            }
            List list = (List) obj;
            boolean h2 = ih1Var3.h(list) | ih1Var3.f(a2) | (i4 == 4);
            Object P2 = ih1Var3.P();
            if (h2 || P2 == g70Var) {
                P2 = new ul1(list, a2, str);
                ih1Var3.m0(P2);
            }
            i33 i33Var = (i33) P2;
            int hashCode = Long.hashCode(ih1Var3.T);
            to3 l = ih1Var3.l();
            g53 U = w70.U(ih1Var3, g53Var);
            sb0.d.getClass();
            ih1Var3.g0();
            if (ih1Var3.S) {
                ih1Var3.k(gl2.g0);
            } else {
                ih1Var3.p0();
            }
            lo4.d(c53.t, ih1Var3, i33Var);
            lo4.d(c53.s, ih1Var3, l);
            lo4.d(c53.u, ih1Var3, Integer.valueOf(hashCode));
            lo4.c(ih1Var3);
            lo4.d(c53.r, ih1Var3, U);
            iw4 iw4Var = uo.f;
            nv4.b(str, null, 0L, 0L, 0L, null, 0L, 2, false, 3, 0, iw4Var, ih1Var, i4, 24960, 110590);
            nv4.b(str2, null, j, 0L, 0L, null, 0L, 2, false, 1, 0, iw4Var, ih1Var, ((i3 >> 3) & 14) | (i3 & 896), 24960, 110586);
            ih1 ih1Var4 = ih1Var;
            ih1Var4.q(true);
            ih1Var2 = ih1Var4;
        } else {
            ih1Var3.X();
            ih1Var2 = ih1Var3;
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new jj1(str, str2, j, g53Var, i2);
        }
    }
}
