package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.text.format.DateFormat;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class bz2 {
    public static final float A;
    public static final float B;
    public static final float C;
    public static final float D;
    public static final float E;
    public static final iw4 F;
    public static final iw4 G;
    public static final float H;
    public static final float I;
    public static final float J;
    public static final float K;
    public static final float L;
    public static final float M;
    public static final float N;
    public static final float O;
    public static final float P;
    public static final float Q;
    public static final float R;
    public static final float S;
    public static final float T;
    public static final fo1 U;
    public static final iw4 a;
    public static final float b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;
    public static final float i;
    public static final Duration j;
    public static final float k;
    public static final float l;
    public static final float m;
    public static final float n;
    public static final float o;
    public static final float p;
    public static final float q;
    public static final float r;
    public static final float s;
    public static final float t;
    public static final float u;
    public static final float v;
    public static final float w;
    public static final float x;
    public static final float y;
    public static final float z;

    static {
        td1 td1Var = p35.a;
        a = new iw4(0L, wn4.f(22), qe1.v, td1Var, 0L, 0, wn4.f(28), 16646105);
        b = 10.0f;
        c = 14.0f;
        d = 94.0f;
        e = 11.0f;
        f = 22.0f;
        g = 31.0f;
        h = 20.0f;
        i = 85.0f;
        j = Duration.ofDays(2L);
        k = 64.0f;
        l = 14.0f;
        m = 12.0f;
        n = 13.0f;
        o = 4.0f;
        p = 4.0f;
        q = 4.0f;
        r = 6.0f;
        s = 4.0f;
        t = 18.0f;
        u = 15.0f;
        v = 560.0f;
        w = 8.0f;
        x = 65.0f;
        y = 22.0f;
        z = 14.0f;
        A = 18.0f;
        B = 13.0f;
        C = 38.0f;
        D = 9.0f;
        E = 8.0f;
        F = iw4.a(uo.i, 0L, 0L, null, null, 0L, null, wn4.f(18), null, 0, 16646143);
        G = iw4.a(uo.h, 0L, 0L, null, null, 0L, null, wn4.f(18), null, 0, 16646143);
        H = 11.0f;
        I = 6.0f;
        J = 48.0f;
        K = 8.0f;
        L = 44.0f;
        M = 24.0f;
        N = 50.0f;
        O = 22.0f;
        P = 14.0f;
        Q = 26.0f;
        R = 55.0f;
        S = 44.0f;
        T = 24.0f;
        U = new fo1(0.03f, 0.0f, 44.0f, 34.0f, 1.0f, 0.7f, 0.8f, 0.0f, 0L, 0L, 1047713);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final defpackage.si1 r16, final defpackage.d52 r17, final java.lang.String r18, final java.lang.Float r19, java.lang.String r20, final boolean r21, final java.lang.String r22, defpackage.ih1 r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz2.a(si1, d52, java.lang.String, java.lang.Float, java.lang.String, boolean, java.lang.String, ih1, int, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0284  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [pg1] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v5, types: [ih1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(final defpackage.si1 r36, final java.util.List r37, final defpackage.zb3 r38, final boolean r39, final boolean r40, final defpackage.mw2 r41, defpackage.cz2 r42, final defpackage.lz2 r43, final defpackage.bv2 r44, final defpackage.lu2 r45, final boolean r46, defpackage.ih1 r47, final int r48) {
        /*
            Method dump skipped, instructions count: 1291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz2.b(si1, java.util.List, zb3, boolean, boolean, mw2, cz2, lz2, bv2, lu2, boolean, ih1, int):void");
    }

    public static final void c(g53 g53Var, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        ih1Var.e0(352259654);
        byte b2 = 2;
        int i3 = (ih1Var.f(g53Var) ? 4 : 2) | i2;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            Object P2 = ih1Var.P();
            if (P2 == yb0.a) {
                P2 = new ku2((byte) 16);
                ih1Var.m0(P2);
            }
            g53 p2 = d7.p(g53Var, (bg1) P2);
            i33 c2 = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, p2);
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
            lo4.d(c53.r, ih1Var, U2);
            ih1Var2 = ih1Var;
            r32.a(uf2.d(), null, th4.k(d53.a, S), b80.b(0.7f, b80.d), ih1Var2, 3504, 0);
            ih1Var2.q(true);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new q61(g53Var, i2, b2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(defpackage.si1 r21, final defpackage.ju2 r22, boolean r23, defpackage.mw2 r24, defpackage.lu2 r25, boolean r26, defpackage.ih1 r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 713
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz2.d(si1, ju2, boolean, mw2, lu2, boolean, ih1, int, int):void");
    }

    public static final void e(d52 d52Var, String str, zf1 zf1Var, ih1 ih1Var, int i2) {
        ih1Var.e0(-985655379);
        int i3 = (ih1Var.f(d52Var) ? 4 : 2) | i2 | (ih1Var.f(str) ? 32 : 16) | (ih1Var.h(zf1Var) ? 256 : 128);
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            w83 F2 = ux5.F(zf1Var, ih1Var);
            float f2 = L;
            d53 d53Var = d53.a;
            g53 k2 = th4.k(d53Var, f2);
            boolean z2 = ((i3 & 112) == 32) | ((i3 & 896) == 256);
            Object P2 = ih1Var.P();
            Object obj = yb0.a;
            if (z2 || P2 == obj) {
                P2 = new dm(str, zf1Var, (byte) 4);
                ih1Var.m0(P2);
            }
            g53 b2 = va4.b(k2, false, (bg1) P2);
            boolean f3 = ih1Var.f(F2);
            Object P3 = ih1Var.P();
            if (f3 || P3 == obj) {
                P3 = new aq1(F2, (byte) 6);
                ih1Var.m0(P3);
            }
            g53 a2 = tq4.a(b2, t45.a, (PointerInputEventHandler) P3);
            i33 c2 = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, a2);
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
            lo4.d(c53.r, ih1Var, U2);
            r32.a(d52Var, null, th4.k(d53Var, M), 0L, ih1Var, (i3 & 14) | 432, 8);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new kl(d52Var, str, zf1Var, i2);
        }
    }

    public static final void f(si1 si1Var, cv2 cv2Var, boolean z2, ZonedDateTime zonedDateTime, zf1 zf1Var, g53 g53Var, ih1 ih1Var, int i2) {
        int i3;
        String str;
        String str2 = cv2Var.b;
        ih1Var.e0(-1791170548);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(si1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.h(cv2Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.g(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.f(zonedDateTime) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ih1Var.h(zf1Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ih1Var.f(g53Var) ? 131072 : 65536;
        }
        int i4 = i3;
        if (ih1Var.U(i4 & 1, (74899 & i4) != 74898)) {
            Context context = (Context) ih1Var.j(e7.b);
            dm3 q2 = q(str2, ih1Var);
            boolean z3 = z2 && cv2Var.g;
            if (z3) {
                String str3 = (String) q2.o;
                if (str3 != null) {
                    str2 = str3;
                }
            } else {
                str2 = cv2Var.d;
                if (str2 == null) {
                    str2 = (String) q2.o;
                }
            }
            if (z3) {
                str = ru3.l(ih1Var, 967003678, 2131755205, ih1Var, false);
            } else {
                ih1Var.d0(967005840);
                ih1Var.q(false);
                str = cv2Var.e;
            }
            g40 r2 = r(ih1Var);
            String str4 = str2;
            g53 g2 = th4.g(th4.d(g53Var, 1.0f), x, 0.0f, 2);
            int i5 = 57344 & i4;
            boolean z4 = i5 == 16384;
            Object P2 = ih1Var.P();
            boolean z5 = z4;
            g70 g70Var = yb0.a;
            if (z5 || P2 == g70Var) {
                P2 = new al(zf1Var, (byte) 27);
                ih1Var.m0(P2);
            }
            g53 b2 = va4.b(g2, true, (bg1) P2);
            boolean z6 = i5 == 16384;
            Object P3 = ih1Var.P();
            if (z6 || P3 == g70Var) {
                P3 = new om(zf1Var, (byte) 16);
                ih1Var.m0(P3);
            }
            d7.b(si1Var, kp0.V(tq4.a(b2, cv2Var, (PointerInputEventHandler) P3), "lockNotification"), new vn1(y), r2.a, null, null, null, new b80(r2.b), d7.I(-1228008247, new ay2(q2, str, str4, cv2Var, zonedDateTime, context, r2), ih1Var), ih1Var, (i4 & 14) | 100663296, 112);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new rm(si1Var, cv2Var, z2, zonedDateTime, zf1Var, g53Var, i2);
        }
    }

    public static final void g(si1 si1Var, zb3 zb3Var, mw2 mw2Var, g53 g53Var, ih1 ih1Var, int i2) {
        si1 si1Var2;
        int i3;
        ih1Var.e0(-1933561720);
        if ((i2 & 6) == 0) {
            si1Var2 = si1Var;
            i3 = (ih1Var.f(si1Var2) ? 4 : 2) | i2;
        } else {
            si1Var2 = si1Var;
            i3 = i2;
        }
        byte b2 = 16;
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.h(zb3Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.f(mw2Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.f(g53Var) ? 2048 : 1024;
        }
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            d7.b(si1Var2, kp0.V(th4.d(g53Var, 1.0f), "lockPlayer"), new vn1(y), null, null, null, null, new b80(b80.d), d7.I(723583621, new my2(zb3Var, mw2Var, b2), ih1Var), ih1Var, (i3 & 14) | 113246208, 120);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new xa0((Object) si1Var, (Object) zb3Var, (Object) mw2Var, (Object) g53Var, i2, (byte) 1);
        }
    }

    public static final void h(final si1 si1Var, final List list, final zb3 zb3Var, final boolean z2, final boolean z3, final mw2 mw2Var, g53 g53Var, final long j2, final gv0 gv0Var, final cz2 cz2Var, qg1 qg1Var, lu2 lu2Var, int i2, int i3, boolean z4, boolean z5, ih1 ih1Var, final int i4, final int i5, final int i6) {
        int i7;
        boolean z6;
        qg1 qg1Var2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        final g53 g53Var2;
        final lu2 lu2Var2;
        final int i16;
        final int i17;
        final boolean z7;
        final boolean z8;
        final qg1 qg1Var3;
        int i18;
        final boolean z9;
        int i19;
        int i20;
        qg1 qg1Var4;
        lu2 lu2Var3;
        g53 g53Var3;
        final boolean z10;
        hn4 hn4Var;
        bv2 bv2Var;
        list.getClass();
        ih1Var.e0(-1758822798);
        if ((i4 & 6) == 0) {
            i7 = (ih1Var.f(si1Var) ? 4 : 2) | i4;
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= (i4 & 64) == 0 ? ih1Var.f(list) : ih1Var.h(list) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i7 |= ih1Var.h(zb3Var) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i7 |= ih1Var.g(z2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            z6 = z3;
            i7 |= ih1Var.g(z6) ? 16384 : 8192;
        } else {
            z6 = z3;
        }
        if ((i4 & 196608) == 0) {
            i7 |= ih1Var.f(mw2Var) ? 131072 : 65536;
        }
        int i21 = i7 | 1572864;
        if ((i4 & 12582912) == 0) {
            i21 |= ih1Var.e(j2) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i21 |= (i4 & 134217728) == 0 ? ih1Var.f(gv0Var) : ih1Var.h(gv0Var) ? 67108864 : 33554432;
        }
        int i22 = i21 | 805306368;
        int i23 = i5 | (ih1Var.h(cz2Var) ? 4 : 2);
        int i24 = i6 & 2048;
        if (i24 != 0) {
            i23 |= 48;
            qg1Var2 = qg1Var;
        } else {
            qg1Var2 = qg1Var;
            if ((i5 & 48) == 0) {
                i23 |= ih1Var.h(qg1Var2) ? 32 : 16;
            }
        }
        int i25 = i23;
        int i26 = i6 & 4096;
        if (i26 != 0) {
            i9 = i25 | 384;
            i8 = i26;
        } else {
            i8 = i26;
            i9 = i25 | (ih1Var.f(lu2Var) ? 256 : 128);
        }
        int i27 = i6 & 8192;
        if (i27 != 0) {
            i11 = i9 | 3072;
            i10 = i27;
        } else {
            i10 = i27;
            i11 = i9 | (ih1Var.d(i2) ? 2048 : 1024);
        }
        int i28 = i6 & 16384;
        if (i28 != 0) {
            i13 = i11 | 24576;
            i12 = i28;
        } else {
            i12 = i28;
            i13 = i11 | (ih1Var.d(i3) ? 16384 : 8192);
        }
        int i29 = i6 & 32768;
        if (i29 != 0) {
            i14 = i13 | 196608;
        } else {
            i14 = i13 | (ih1Var.g(z4) ? 131072 : 65536);
        }
        int i30 = i6 & 65536;
        if (i30 != 0) {
            i15 = i14 | 1572864;
        } else {
            i15 = i14 | (ih1Var.g(z5) ? 1048576 : 524288);
        }
        if (ih1Var.U(i22 & 1, ((i22 & 306783379) == 306783378 && (599187 & i15) == 599186) ? false : true)) {
            ih1Var.Z();
            if ((i4 & 1) == 0 || ih1Var.B()) {
                if (i24 != 0) {
                    qg1Var2 = null;
                }
                lu2 lu2Var4 = i8 != 0 ? null : lu2Var;
                i18 = i10 != 0 ? 0 : i2;
                int i31 = i12 != 0 ? 0 : i3;
                boolean z11 = i29 != 0 ? true : z4;
                d53 d53Var = d53.a;
                if (i30 != 0) {
                    i19 = i31;
                    z9 = true;
                } else {
                    z9 = z5;
                    i19 = i31;
                }
                i20 = i22;
                qg1Var4 = qg1Var2;
                lu2Var3 = lu2Var4;
                g53Var3 = d53Var;
                z10 = z11;
            } else {
                ih1Var.X();
                g53Var3 = g53Var;
                i18 = i2;
                i19 = i3;
                z10 = z4;
                z9 = z5;
                i20 = i22;
                qg1Var4 = qg1Var2;
                lu2Var3 = lu2Var;
            }
            ih1Var.r();
            Object P2 = ih1Var.P();
            Object obj = yb0.a;
            if (P2 == obj) {
                P2 = kp0.y(ih1Var);
                ih1Var.m0(P2);
            }
            final ai0 ai0Var = (ai0) P2;
            final w83 F2 = ux5.F(mw2Var, ih1Var);
            final lu2 lu2Var5 = lu2Var3;
            boolean z12 = (i15 & 57344) == 16384;
            Object P3 = ih1Var.P();
            if (z12 || P3 == obj) {
                P3 = u42.a(0.0f);
                ih1Var.m0(P3);
            }
            final re reVar = (re) P3;
            Object P4 = ih1Var.P();
            if (P4 == obj) {
                P4 = u42.a(0.0f);
                ih1Var.m0(P4);
            }
            final re reVar2 = (re) P4;
            final vu1 vu1Var = (vu1) ih1Var.j(qc0.l);
            final boolean booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
            final float i32 = rm1.i(0, 1, ih1Var);
            Object P5 = ih1Var.P();
            if (P5 == obj) {
                P5 = mj4.b(new bl(reVar, (byte) 4));
                ih1Var.m0(P5);
            }
            hn4 hn4Var2 = (hn4) P5;
            Object P6 = ih1Var.P();
            if (P6 == obj) {
                hn4Var = hn4Var2;
                P6 = mj4.b(new ti1(reVar, reVar2, (byte) 22));
                ih1Var.m0(P6);
            } else {
                hn4Var = hn4Var2;
            }
            final hn4 hn4Var3 = (hn4) P6;
            Object P7 = ih1Var.P();
            if (P7 == obj) {
                P7 = mj4.b(new bl(reVar2, (byte) 5));
                ih1Var.m0(P7);
            }
            final hn4 hn4Var4 = (hn4) P7;
            Object P8 = ih1Var.P();
            if (P8 == obj) {
                P8 = mj4.b(new bl(reVar2, (byte) 6));
                ih1Var.m0(P8);
            }
            final hn4 hn4Var5 = (hn4) P8;
            Object P9 = ih1Var.P();
            if (P9 == obj) {
                P9 = new lz2();
                ih1Var.m0(P9);
            }
            final lz2 lz2Var = (lz2) P9;
            tu0 tu0Var = (tu0) ih1Var.j(qc0.h);
            Object P10 = ih1Var.P();
            if (P10 == obj) {
                P10 = new bv2();
                ih1Var.m0(P10);
            }
            bv2 bv2Var2 = (bv2) P10;
            lm4 lm4Var = mv2.a;
            final qg1 qg1Var5 = qg1Var4;
            bv2Var2.h = tu0Var.D(97.0f);
            WeakHashMap weakHashMap = lf5.w;
            bv2Var2.i = tu0Var.D(18.0f) + wn4.c(ih1Var).f.e().b;
            boolean z13 = (i20 & 112) == 32 || ((i20 & 64) != 0 && ih1Var.h(list));
            Object P11 = ih1Var.P();
            if (z13 || P11 == obj) {
                bv2Var = bv2Var2;
                P11 = new fj2(list, lz2Var, null, (byte) 6);
                ih1Var.m0(P11);
            } else {
                bv2Var = bv2Var2;
            }
            kp0.n((pg1) P11, ih1Var, list);
            Integer valueOf = Integer.valueOf(i18);
            boolean h2 = ((i15 & 7168) == 2048) | ih1Var.h(reVar);
            Object P12 = ih1Var.P();
            if (h2 || P12 == obj) {
                P12 = new w50(i18, reVar, (ne0) null);
                ih1Var.m0(P12);
            }
            kp0.n((pg1) P12, ih1Var, valueOf);
            final hn4 hn4Var6 = hn4Var;
            final bv2 bv2Var3 = bv2Var;
            final boolean z14 = z6;
            ux5.a(kp0.V(g53Var3.f(th4.c), "lockScreen"), null, d7.I(900932700, new qg1() { // from class: gy2
                /* JADX WARN: Code restructure failed: missing block: B:64:0x0386, code lost:
                
                    if (r3 == r2) goto L86;
                 */
                @Override // defpackage.qg1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object e(java.lang.Object r45, java.lang.Object r46, java.lang.Object r47) {
                    /*
                        Method dump skipped, instructions count: 1157
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.gy2.e(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }
            }, ih1Var), ih1Var, 3072, 6);
            lu2Var2 = lu2Var5;
            qg1Var3 = qg1Var5;
            z7 = z10;
            z8 = z9;
            i16 = i18;
            i17 = i19;
            g53Var2 = g53Var3;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
            lu2Var2 = lu2Var;
            i16 = i2;
            i17 = i3;
            z7 = z4;
            z8 = z5;
            qg1Var3 = qg1Var2;
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: hy2
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int Z = e44.Z(i4 | 1);
                    int Z2 = e44.Z(i5);
                    bz2.h(si1.this, list, zb3Var, z2, z3, mw2Var, g53Var2, j2, gv0Var, cz2Var, qg1Var3, lu2Var2, i16, i17, z7, z8, (ih1) obj2, Z, Z2, i6);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b7, code lost:
    
        if (r4 == defpackage.yb0.a) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [ne0] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r21v0, types: [ih1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(defpackage.si1 r17, defpackage.sz2 r18, java.time.ZonedDateTime r19, boolean r20, defpackage.ih1 r21, int r22) {
        /*
            Method dump skipped, instructions count: 596
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz2.i(si1, sz2, java.time.ZonedDateTime, boolean, ih1, int):void");
    }

    public static final void j(final si1 si1Var, final ZonedDateTime zonedDateTime, final cz2 cz2Var, final g53 g53Var, final lu2 lu2Var, ih1 ih1Var, final int i2) {
        int i3;
        Object obj;
        ey3 ey3Var;
        pg1 pg1Var;
        g53 g53Var2;
        boolean z2;
        ih1 ih1Var2 = ih1Var;
        eb0 eb0Var = c53.r;
        eb0 eb0Var2 = c53.u;
        eb0 eb0Var3 = c53.s;
        eb0 eb0Var4 = c53.t;
        hy hyVar = g70.t;
        ih1Var2.e0(-1132010552);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var2.f(si1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            obj = zonedDateTime;
            i3 |= ih1Var2.f(obj) ? 32 : 16;
        } else {
            obj = zonedDateTime;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var2.h(cz2Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var2.f(g53Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? ih1Var2.f(lu2Var) : ih1Var2.h(lu2Var) ? 16384 : 8192;
        }
        if (ih1Var2.U(i3 & 1, (i3 & 9363) != 9362)) {
            ab0 I2 = d7.I(1516722918, new b(cz2Var, lu2Var, si1Var, obj, (byte) 18), ih1Var2);
            sf2 sf2Var = gl2.g0;
            float f2 = d;
            if (lu2Var == null || lu2Var.b) {
                boolean z3 = false;
                ih1Var2.d0(358369121);
                if (cz2Var.g.isEmpty()) {
                    g53Var2 = g53Var;
                    ih1Var2.d0(358618330);
                    ih1Var2.q(false);
                } else {
                    ih1Var2.d0(358496283);
                    g53Var2 = g53Var;
                    g53 g2 = th4.g(th4.d(g53Var2, 1.0f), f2, 0.0f, 2);
                    i33 c2 = wz.c(hyVar, false);
                    int hashCode = Long.hashCode(ih1Var2.T);
                    to3 l2 = ih1Var2.l();
                    g53 U2 = w70.U(ih1Var2, g2);
                    sb0.d.getClass();
                    ih1Var2.g0();
                    if (ih1Var2.S) {
                        ih1Var2.k(sf2Var);
                    } else {
                        ih1Var2.p0();
                    }
                    lo4.d(eb0Var4, ih1Var2, c2);
                    lo4.d(eb0Var3, ih1Var2, l2);
                    ru3.u(hashCode, ih1Var2, eb0Var2, ih1Var2);
                    lo4.d(eb0Var, ih1Var2, U2);
                    I2.f(ih1Var2, 6);
                    ih1Var2.q(true);
                    z3 = false;
                    ih1Var2.q(false);
                }
                ih1Var2.q(z3);
                ey3Var = ih1Var2.u();
                if (ey3Var != null) {
                    final byte b2 = 0;
                    final g53 g53Var3 = g53Var2;
                    pg1Var = new pg1() { // from class: tx2
                        @Override // defpackage.pg1
                        public final Object f(Object obj2, Object obj3) {
                            byte b3 = b2;
                            t45 t45Var = t45.a;
                            int i4 = i2;
                            switch (b3) {
                                case u42.s /* 0 */:
                                    ((Integer) obj3).getClass();
                                    int Z = e44.Z(i4 | 1);
                                    bz2.j(si1Var, zonedDateTime, cz2Var, g53Var3, lu2Var, (ih1) obj2, Z);
                                    break;
                                default:
                                    ((Integer) obj3).getClass();
                                    int Z2 = e44.Z(i4 | 1);
                                    bz2.j(si1Var, zonedDateTime, cz2Var, g53Var3, lu2Var, (ih1) obj2, Z2);
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    ey3Var.d = pg1Var;
                }
                return;
            }
            ih1Var2.d0(358639162);
            ih1Var2.q(false);
            String d2 = ho4.d(2131755177, ih1Var2);
            g53 g3 = th4.g(th4.d(u42.E(g53Var, e, 0.0f, 2), 1.0f), f2, 0.0f, 2);
            int i4 = ou2.b;
            g53 d3 = ou2.d(g3, lu2Var.e, d2);
            i33 c3 = wz.c(hyVar, false);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U3 = w70.U(ih1Var2, d3);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var4, ih1Var2, c3);
            lo4.d(eb0Var3, ih1Var2, l3);
            ru3.u(hashCode2, ih1Var2, eb0Var2, ih1Var2);
            lo4.d(eb0Var, ih1Var2, U3);
            boolean isEmpty = cz2Var.g.isEmpty();
            d53 d53Var = d53.a;
            if (isEmpty) {
                ih1Var2.d0(212867496);
                u44 a2 = t44.a(x92.a, g70.z, ih1Var2, 48);
                int hashCode3 = Long.hashCode(ih1Var2.T);
                to3 l4 = ih1Var2.l();
                g53 U4 = w70.U(ih1Var2, d53Var);
                ih1Var2.g0();
                if (ih1Var2.S) {
                    ih1Var2.k(sf2Var);
                } else {
                    ih1Var2.p0();
                }
                lo4.d(eb0Var4, ih1Var2, a2);
                lo4.d(eb0Var3, ih1Var2, l4);
                ru3.u(hashCode3, ih1Var2, eb0Var2, ih1Var2);
                lo4.d(eb0Var, ih1Var2, U4);
                d52 l5 = uf2.l();
                g53 k2 = th4.k(d53Var, t);
                long j2 = b80.d;
                r32.a(l5, null, k2, j2, ih1Var2, 3504, 0);
                Locale locale = ((Configuration) ih1Var2.j(e7.a)).getLocales().get(0);
                locale.getClass();
                String upperCase = d2.toUpperCase(locale);
                upperCase.getClass();
                z2 = true;
                nv4.b(upperCase, u42.G(d53Var, w, 0.0f, 0.0f, 0.0f, 14), j2, 0L, 0L, null, 0L, 0, false, 0, 0, uo.i, ih1Var, 432, 0, 131064);
                ih1Var2 = ih1Var;
                ih1Var2.q(true);
                ih1Var2.q(false);
            } else {
                z2 = true;
                ih1Var2.d0(213329737);
                g53 E2 = u42.E(d53Var, 0.0f, 12.0f, 1);
                i33 c4 = wz.c(g70.p, false);
                int hashCode4 = Long.hashCode(ih1Var2.T);
                to3 l6 = ih1Var2.l();
                g53 U5 = w70.U(ih1Var2, E2);
                ih1Var2.g0();
                if (ih1Var2.S) {
                    ih1Var2.k(sf2Var);
                } else {
                    ih1Var2.p0();
                }
                lo4.d(eb0Var4, ih1Var2, c4);
                lo4.d(eb0Var3, ih1Var2, l6);
                ru3.u(hashCode4, ih1Var2, eb0Var2, ih1Var2);
                lo4.d(eb0Var, ih1Var2, U5);
                I2.f(ih1Var2, 6);
                ih1Var2.q(true);
                ih1Var2.q(false);
            }
            ih1Var2.q(z2);
        } else {
            ih1Var2.X();
        }
        ey3Var = ih1Var2.u();
        if (ey3Var != null) {
            final byte b3 = 1;
            pg1Var = new pg1() { // from class: tx2
                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj3) {
                    byte b32 = b3;
                    t45 t45Var = t45.a;
                    int i42 = i2;
                    switch (b32) {
                        case u42.s /* 0 */:
                            ((Integer) obj3).getClass();
                            int Z = e44.Z(i42 | 1);
                            bz2.j(si1Var, zonedDateTime, cz2Var, g53Var, lu2Var, (ih1) obj2, Z);
                            break;
                        default:
                            ((Integer) obj3).getClass();
                            int Z2 = e44.Z(i42 | 1);
                            bz2.j(si1Var, zonedDateTime, cz2Var, g53Var, lu2Var, (ih1) obj2, Z2);
                            break;
                    }
                    return t45Var;
                }
            };
            ey3Var.d = pg1Var;
        }
    }

    public static final void k(si1 si1Var, cv2 cv2Var, boolean z2, ZonedDateTime zonedDateTime, ih1 ih1Var, int i2) {
        String str;
        String str2;
        ih1Var.e0(1513287135);
        int i3 = i2 | (ih1Var.f(si1Var) ? 4 : 2) | (ih1Var.h(cv2Var) ? 32 : 16) | (ih1Var.g(z2) ? 256 : 128) | (ih1Var.f(zonedDateTime) ? 2048 : 1024);
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            Context context = (Context) ih1Var.j(e7.b);
            dm3 q2 = q(cv2Var.b, ih1Var);
            boolean z3 = z2 && cv2Var.g;
            if (z3) {
                str = (String) q2.o;
                if (str == null) {
                    str = cv2Var.b;
                }
            } else {
                str = cv2Var.d;
                if (str == null) {
                    str = (String) q2.o;
                }
            }
            if (z3) {
                str2 = ru3.l(ih1Var, -1724964591, 2131755205, ih1Var, false);
            } else {
                ih1Var.d0(-1724962429);
                ih1Var.q(false);
                str2 = cv2Var.e;
            }
            String str3 = str2;
            g40 r2 = r(ih1Var);
            d7.b(si1Var, th4.c, new vn1(y), r2.a, null, null, null, new b80(r2.b), d7.I(1953239490, new ay2(q2, cv2Var, zonedDateTime, context, r2, str, str3), ih1Var), ih1Var, (i3 & 14) | 100663344, 112);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new ll0((Object) si1Var, (Object) cv2Var, z2, (Object) zonedDateTime, i2, (byte) 5);
        }
    }

    public static final void l(si1 si1Var, d52 d52Var, String str, boolean z2, zf1 zf1Var, zf1 zf1Var2, ih1 ih1Var, int i2) {
        int i3;
        ih1Var.e0(1445359662);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(si1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(d52Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.f(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.g(z2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ih1Var.h(zf1Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ih1Var.h(zf1Var2) ? 131072 : 65536;
        }
        if (ih1Var.U(i3 & 1, (74899 & i3) != 74898)) {
            Object P2 = ih1Var.P();
            Object obj = yb0.a;
            if (P2 == obj) {
                P2 = kp0.y(ih1Var);
                ih1Var.m0(P2);
            }
            ai0 ai0Var = (ai0) P2;
            vu1 vu1Var = (vu1) ih1Var.j(qc0.l);
            Object P3 = ih1Var.P();
            if (P3 == obj) {
                P3 = u42.a(1.0f);
                ih1Var.m0(P3);
            }
            re reVar = (re) P3;
            w83 F2 = ux5.F(zf1Var, ih1Var);
            w83 F3 = ux5.F(zf1Var2, ih1Var);
            g53 k2 = th4.k(d53.a, N);
            boolean h2 = ih1Var.h(reVar);
            Object P4 = ih1Var.P();
            if (h2 || P4 == obj) {
                P4 = new jo(reVar, (byte) 4);
                ih1Var.m0(P4);
            }
            g53 C2 = n63.C(k2, (bg1) P4);
            boolean z3 = ((i3 & 896) == 256) | ((57344 & i3) == 16384);
            Object P5 = ih1Var.P();
            if (z3 || P5 == obj) {
                P5 = new dm(str, zf1Var, (byte) 5);
                ih1Var.m0(P5);
            }
            g53 b2 = va4.b(C2, false, (bg1) P5);
            boolean h3 = ih1Var.h(vu1Var) | ih1Var.f(F2) | ih1Var.h(ai0Var) | ih1Var.h(reVar) | ih1Var.f(F3);
            Object P6 = ih1Var.P();
            if (h3 || P6 == obj) {
                P6 = new bg0(vu1Var, F2, ai0Var, reVar, F3);
                ih1Var.m0(P6);
            }
            d7.b(si1Var, tq4.a(b2, t45.a, (PointerInputEventHandler) P6), un1.a, null, g70.t, null, null, new b80(z2 ? b80.b : b80.d), d7.I(1484433899, new zx2(z2, d52Var), ih1Var), ih1Var, (i3 & 14) | 100688256, 104);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new rm(si1Var, d52Var, str, z2, zf1Var, zf1Var2, i2);
        }
    }

    public static final void m(si1 si1Var, List list, ih1 ih1Var, int i2) {
        String c2;
        ih1Var.e0(325415677);
        byte b2 = 4;
        int i3 = (ih1Var.f(si1Var) ? 4 : 2) | i2 | (ih1Var.f(list) ? 32 : 16);
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(w70.s(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((cv2) it.next()).b);
            }
            List q0 = v70.q0(arrayList);
            ih1Var.d0(-808141952);
            List<String> K0 = v70.K0(q0, 2);
            ArrayList arrayList2 = new ArrayList(w70.s(K0, 10));
            for (String str : K0) {
                String str2 = (String) q(str, ih1Var).o;
                if (str2 != null) {
                    str = str2;
                }
                arrayList2.add(str);
            }
            ih1Var.q(false);
            int size = q0.size();
            if (size == 1) {
                ih1Var.d0(-808139244);
                c2 = ho4.c(2131623943, list.size(), new Object[]{Integer.valueOf(list.size()), arrayList2.get(0)}, ih1Var);
                ih1Var.q(false);
            } else if (size != 2) {
                ih1Var.d0(-808128860);
                c2 = ho4.c(2131623942, list.size(), new Object[]{Integer.valueOf(list.size())}, ih1Var);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-808135862);
                c2 = ho4.c(2131623943, list.size(), new Object[]{Integer.valueOf(list.size()), ho4.e(2131755211, new Object[]{arrayList2.get(0), arrayList2.get(1)}, ih1Var)}, ih1Var);
                ih1Var.q(false);
            }
            g40 r2 = r(ih1Var);
            d7.b(si1Var, th4.c, new vn1(y), r2.a, null, null, null, new b80(r2.b), d7.I(971386016, new op4(c2, b2), ih1Var), ih1Var, (i3 & 14) | 100663344, 112);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new ux2(si1Var, list, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void n(final defpackage.si1 r37, final long r38, final defpackage.gv0 r40, final defpackage.cz2 r41, final boolean r42, final boolean r43, final defpackage.g53 r44, defpackage.lu2 r45, final boolean r46, defpackage.ih1 r47, final int r48) {
        /*
            Method dump skipped, instructions count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz2.n(si1, long, gv0, cz2, boolean, boolean, g53, lu2, boolean, ih1, int):void");
    }

    public static final void o(si1 si1Var, d52 d52Var, String str, String str2, Float f2, ih1 ih1Var, int i2) {
        si1 si1Var2;
        int i3;
        ih1Var.e0(-922568812);
        if ((i2 & 6) == 0) {
            si1Var2 = si1Var;
            i3 = (ih1Var.f(si1Var2) ? 4 : 2) | i2;
        } else {
            si1Var2 = si1Var;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(d52Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.f(str) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ih1Var.f(str2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ih1Var.f(f2) ? 16384 : 8192;
        }
        if (ih1Var.U(i3 & 1, (i3 & 9363) != 9362)) {
            float f3 = k;
            int i4 = (i3 & 14) | 113246256;
            d7.b(si1Var2, th4.l(d53.a, (2.0f * f3) + c, f3), new vn1(l), null, null, null, null, new b80(b80.d), d7.I(964849335, new fy2(str2, f2, d52Var, str), ih1Var), ih1Var, i4, 120);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new ya0((Object) si1Var, (Object) d52Var, (Object) str, (Object) str2, (Object) f2, i2, (byte) 6);
        }
    }

    public static final String p(Locale locale, boolean z2) {
        if (!z2) {
            return "h:mm";
        }
        String bestDateTimePattern = DateFormat.getBestDateTimePattern(locale, "Hmm");
        bestDateTimePattern.getClass();
        return ko4.t(bestDateTimePattern, "HH", false) ? "HH:mm" : "H:mm";
    }

    public static final dm3 q(String str, ih1 ih1Var) {
        Context context = (Context) ih1Var.j(e7.b);
        ne0 ne0Var = null;
        dm3 dm3Var = new dm3(null, null);
        boolean h2 = ih1Var.h(context) | ih1Var.f(str);
        Object P2 = ih1Var.P();
        if (h2 || P2 == yb0.a) {
            P2 = new o9((Object) context, (Object) str, ne0Var, (byte) 11);
            ih1Var.m0(P2);
        }
        return (dm3) or4.P(dm3Var, str, (pg1) P2, ih1Var, 6).getValue();
    }

    public static final g40 r(ih1 ih1Var) {
        boolean R2 = o35.R(ih1Var);
        fo1 S2 = b33.S(ih1Var);
        boolean g2 = ih1Var.g(R2) | ih1Var.f(S2);
        Object P2 = ih1Var.P();
        if (g2 || P2 == yb0.a) {
            P2 = R2 ? new g40(S2, b80.d) : new g40(fo1.a(S2, 0L, 0.52f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, 0L, null, 0.0f, 0.0f, null, 0L, 1048573), b80.b);
            ih1Var.m0(P2);
        }
        return (g40) P2;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x01ab A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x01aa A[PHI: r5
      0x01aa: PHI (r5v18 bi0) = (r5v8 bi0), (r5v8 bi0), (r5v8 bi0), (r5v12 bi0), (r5v19 bi0) binds: [B:63:0x01a8, B:60:0x0161, B:58:0x0132, B:47:0x00e7, B:25:0x0183] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [mw2, re] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object s(defpackage.re r18, float r19, float r20, boolean r21, defpackage.mw2 r22, defpackage.pe0 r23) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bz2.s(re, float, float, boolean, mw2, pe0):java.lang.Object");
    }

    public static final String t(long j2, ZonedDateTime zonedDateTime, Context context, ih1 ih1Var) {
        int epochMilli = (int) ((zonedDateTime.toInstant().toEpochMilli() - j2) / 60000);
        if (epochMilli < 1) {
            return ru3.l(ih1Var, 280781568, 2131755206, ih1Var, false);
        }
        if (epochMilli < 60) {
            ih1Var.d0(280784065);
            String c2 = ho4.c(2131623941, epochMilli, new Object[]{Integer.valueOf(epochMilli)}, ih1Var);
            ih1Var.q(false);
            return c2;
        }
        ih1Var.d0(280791624);
        String format = DateTimeFormatter.ofPattern(ly4.c(context, (Boolean) ih1Var.j(ly4.a)) ? "H:mm" : "h:mm a").format(ZonedDateTime.ofInstant(Instant.ofEpochMilli(j2), ZoneId.systemDefault()));
        format.getClass();
        ih1Var.q(false);
        return format;
    }
}
