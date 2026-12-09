package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class re4 {
    public static final float A;
    public static final float B;
    public static final float C;
    public static final List D;
    public static final f44 E;
    public static final List a;
    public static final List b;
    public static final List c;
    public static final List d;
    public static final List e;
    public static final List f;
    public static final List g;
    public static final List h;
    public static final List i;
    public static final List j;
    public static final List k;
    public static final List l;
    public static final long m;
    public static final long n;
    public static final long o;
    public static final long p;
    public static final long q;
    public static final long r;
    public static final long s;
    public static final long t;
    public static final long u;
    public static final long v;
    public static final long w;
    public static final float x;
    public static final float y;
    public static final float z;

    static {
        yy1 yy1Var = yy1.q;
        yy1 yy1Var2 = yy1.r;
        yy1 yy1Var3 = yy1.p;
        yy1 yy1Var4 = yy1.u;
        yy1 yy1Var5 = yy1.o;
        a = w70.R(yy1Var, yy1Var2, yy1Var3, yy1Var4, yy1Var5);
        b = w70.R(yy1Var5, yy1Var4, yy1.v, yy1Var3, yy1Var, yy1Var2, yy1.w, yy1.x, yy1.s, yy1.t);
        c = w70.R(new dm3(ww4.p, 2131755664), new dm3(ww4.q, 2131755571), new dm3(ww4.o, 2131755550));
        d = w70.R(new dm3(q1.o, 2131755340), new dm3(q1.p, 2131755345), new dm3(q1.q, 2131755344), new dm3(q1.r, 2131755346), new dm3(q1.s, 2131755343), new dm3(q1.t, 2131755348), new dm3(q1.u, 2131755342), new dm3(q1.v, 2131755341), new dm3(q1.w, 2131755347));
        e = w70.R(new dm3(t01.o, 2131755399), new dm3(t01.p, 2131755400));
        f = w70.R(new dm3(fb2.o, 2131755647), new dm3(fb2.p, 2131755646), new dm3(fb2.q, 2131755651));
        g = w70.R(new dm3(f70.AUTOMATIC, 2131755550), new dm3(f70.TWELVE_HOUR, 2131755562), new dm3(f70.TWENTY_FOUR_HOUR, 2131755563));
        h = w70.R(new dm3(ss4.AUTOMATIC, 2131755550), new dm3(ss4.CELSIUS, 2131755553), new dm3(ss4.FAHRENHEIT, 2131755604));
        i = w70.R(new dm3(o50.o, 2131755555), new dm3(o50.p, 2131755558), new dm3(o50.q, 2131755557));
        j = w70.R(new dm3(xu1.OFF, 2131755623), new dm3(xu1.LIGHT, 2131755622), new dm3(xu1.STANDARD, 2131755624), new dm3(xu1.STRONG, 2131755625));
        k = w70.R(new dm3(zm1.o, 2131755550), new dm3(zm1.p, 2131755455), new dm3(zm1.q, 2131755453), new dm3(zm1.r, 2131755454));
        l = w70.R(new dm3(2131755416, 2131755417), new dm3(2131755414, 2131755415), new dm3(2131755418, 2131755419), new dm3(2131755410, 2131755411), new dm3(2131755412, 2131755413), new dm3(2131755422, 2131755423), new dm3(2131755408, 2131755409), new dm3(2131755420, 2131755421));
        m = x92.c(4278225151L);
        n = x92.c(4278239464L);
        o = x92.c(4278240208L);
        p = x92.c(4284569077L);
        q = x92.c(4291506400L);
        r = x92.c(4294916156L);
        s = x92.c(4294913365L);
        t = x92.c(4281648985L);
        u = x92.c(4294937896L);
        v = x92.c(4287532691L);
        w = x92.c(4294953984L);
        x = 14.0f;
        y = 11.0f;
        z = 2.0f;
        A = 14.0f;
        B = 10.0f;
        C = 24.0f;
        D = w70.R(kf2.o, kf2.q, kf2.p, kf2.r);
        E = ux5.w(new nk3((byte) 25), new c84((byte) 7));
    }

    public static final void a(j12 j12Var, rd4 rd4Var, ih1 ih1Var, int i2) {
        ih1Var.e0(68912065);
        byte b2 = 2;
        int i3 = (ih1Var.f(j12Var) ? 4 : 2) | i2 | (ih1Var.f(rd4Var) ? 32 : 16);
        byte b3 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            vl1.d(null, ho4.d(2131755692, ih1Var), ho4.d(2131755703, ih1Var), 0.0f, d7.I(1002839709, new p61(j12Var, rd4Var, b3), ih1Var), ih1Var, 24576, 9);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new p61(j12Var, rd4Var, i2, b2);
        }
    }

    public static final void b(boolean z2, bg1 bg1Var, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        ih1Var.e0(559218486);
        int i3 = (ih1Var.g(z2) ? 4 : 2) | i2 | (ih1Var.h(bg1Var) ? 32 : 16);
        byte b2 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            ih1Var2 = ih1Var;
            vl1.d(null, null, ho4.d(2131755716, ih1Var), 0.0f, d7.I(-2143582246, new b42(b2, bg1Var, z2), ih1Var), ih1Var2, 24576, 11);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new b42(z2, bg1Var, i2);
        }
    }

    public static final void c(dm3 dm3Var, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        ih1Var.e0(765011427);
        int i3 = (ih1Var.f(dm3Var) ? 4 : 2) | i2;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            ih1Var2 = ih1Var;
            vl1.d(null, ho4.d(((Number) dm3Var.o).intValue(), ih1Var), null, 0.0f, d7.I(-1303546233, new je4(dm3Var), ih1Var), ih1Var2, 24576, 13);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new je4(dm3Var, i2);
        }
    }

    public static final void d(kf2 kf2Var, pg1 pg1Var, ih1 ih1Var, int i2) {
        ih1Var.e0(291060071);
        byte b2 = 2;
        byte b3 = 4;
        int i3 = (ih1Var.d(kf2Var.ordinal()) ? 4 : 2) | i2 | (ih1Var.h(pg1Var) ? 32 : 16);
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = ux5.x(vy3.e);
                ih1Var.m0(P);
            }
            w83 w83Var = (w83) P;
            int i4 = i3 & 14;
            String b4 = lw6.b(kf2Var, ih1Var);
            Object P2 = ih1Var.P();
            if (P2 == g70Var) {
                P2 = new he4(w83Var, b2);
                ih1Var.m0(P2);
            }
            g53 F = d7.F(d53.a, (bg1) P2);
            String lowerCase = kf2Var.name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            g53 V = kp0.V(F, "settingsApp_".concat(lowerCase));
            boolean z2 = ((i3 & 112) == 32) | (i4 == 4);
            Object P3 = ih1Var.P();
            if (z2 || P3 == g70Var) {
                P3 = new sf3(pg1Var, kf2Var, w83Var, b3);
                ih1Var.m0(P3);
            }
            vl1.c(b4, V, null, (zf1) P3, true, null, 0L, d7.I(-1735638917, new pw2(kf2Var, (byte) 24), ih1Var), null, ih1Var, 12607488, 356);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new dm2(kf2Var, pg1Var, i2, (byte) 11);
        }
    }

    public static final void e(zf1 zf1Var, zf1 zf1Var2, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        ih1Var.e0(-198139633);
        int i3 = (ih1Var.h(zf1Var) ? 4 : 2) | i2 | (ih1Var.h(zf1Var2) ? 32 : 16);
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            ih1Var2 = ih1Var;
            vl1.d(null, null, ho4.d(2131755552, ih1Var), 0.0f, d7.I(130315243, new ke4(zf1Var, zf1Var2), ih1Var), ih1Var2, 24576, 11);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new ke4(zf1Var, zf1Var2, i2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0098, code lost:
    
        if ((r25 & 32) != 0) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(java.lang.String r17, final java.util.ArrayList r18, final int r19, final defpackage.bg1 r20, final defpackage.bg1 r21, java.lang.String r22, defpackage.ih1 r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re4.f(java.lang.String, java.util.ArrayList, int, bg1, bg1, java.lang.String, ih1, int, int):void");
    }

    public static final void g(String str, String str2, ih1 ih1Var, int i2) {
        String str3;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1918699405);
        int i3 = i2 | (ih1Var2.f(str) ? 4 : 2) | (ih1Var2.f(str2) ? 32 : 16);
        if (ih1Var2.U(i3 & 1, (i3 & 19) != 18)) {
            g53 d2 = th4.d(d53.a, 1.0f);
            float f2 = ip1.a;
            g53 D2 = u42.D(d2, 16.0f, y);
            y80 a2 = w80.a(new np(z, true, new kp((byte) 0)), g70.B, ih1Var2, 6);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U = w70.U(ih1Var2, D2);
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
            nv4.b(str, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.f, ih1Var, i3 & 14, 0, 131070);
            str3 = str2;
            nv4.b(str3, null, ml1.a(ih1Var).b, 0L, 0L, null, 0L, 0, false, 0, 0, uo.h, ih1Var, (i3 >> 3) & 14, 0, 131066);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            str3 = str2;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new hr1(i2, str, str3);
        }
    }

    public static final void h(j12 j12Var, rd4 rd4Var, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        ih1Var.e0(-891576790);
        byte b2 = 4;
        int i3 = (ih1Var.f(j12Var) ? 4 : 2) | i2 | (ih1Var.f(rd4Var) ? 32 : 16);
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            ih1Var2 = ih1Var;
            vl1.d(kp0.V(d53.a, "settingsDateTimePage"), null, ho4.d(2131755573, ih1Var), 0.0f, d7.I(599435726, new p61(j12Var, rd4Var, (byte) 3), ih1Var), ih1Var2, 24582, 10);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new p61(j12Var, rd4Var, i2, b2);
        }
    }

    public static final void i(int i2, yy1 yy1Var, List list, bg1 bg1Var, bg1 bg1Var2, ih1 ih1Var, int i3) {
        yy1Var.getClass();
        list.getClass();
        bg1Var.getClass();
        bg1Var2.getClass();
        ih1Var.e0(696581674);
        int i4 = i3 | (ih1Var.d(i2) ? 4 : 2) | (ih1Var.d(yy1Var.ordinal()) ? 32 : 16) | (ih1Var.f(list) ? 256 : 128) | (ih1Var.h(bg1Var) ? 2048 : 1024) | (ih1Var.h(bg1Var2) ? 16384 : 8192);
        byte b2 = 0;
        if (ih1Var.U(i4 & 1, (i4 & 9363) != 9362)) {
            String d2 = ho4.d(i2, ih1Var);
            ih1Var.d0(-599901791);
            List list2 = list;
            ArrayList arrayList = new ArrayList(w70.s(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(s((yy1) it.next(), ih1Var));
            }
            ih1Var.q(false);
            int indexOf = list.indexOf(yy1Var);
            boolean z2 = ((i4 & 7168) == 2048) | ((i4 & 896) == 256);
            Object P = ih1Var.P();
            if (z2 || P == yb0.a) {
                P = new le4(bg1Var, list, b2);
                ih1Var.m0(P);
            }
            f(d2, arrayList, indexOf, (bg1) P, bg1Var2, s(yy1Var, ih1Var), ih1Var, i4 & 57344, 0);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new xa0(i2, yy1Var, list, bg1Var, bg1Var2, i3);
        }
    }

    public static final void j(zf1 zf1Var, bg1 bg1Var, ih1 ih1Var, int i2) {
        ih1Var.e0(896950543);
        int i3 = (ih1Var.h(zf1Var) ? 4 : 2) | i2 | (ih1Var.h(bg1Var) ? 32 : 16);
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            if (zf1Var != null) {
                ih1Var.d0(2062196054);
                vl1.d(null, ho4.d(2131755710, ih1Var), ho4.d(2131755709, ih1Var), 0.0f, d7.I(-99735290, new jl0(zf1Var, (byte) 15), ih1Var), ih1Var, 24576, 9);
                ih1Var.q(false);
            } else {
                ih1Var.d0(2062623699);
                ih1Var.q(false);
            }
            vl1.d(null, ho4.d(2131755605, ih1Var), ho4.d(2131755606, ih1Var), 0.0f, d7.I(-161924373, new l60(bg1Var, (byte) 27), ih1Var), ih1Var, 24576, 9);
            vl1.d(null, ho4.d(2131755761, ih1Var), null, 0.0f, py5.a, ih1Var, 24576, 13);
            vl1.d(null, null, null, 0.0f, d7.I(723638115, new pw2((od) ih1Var.j(qc0.s), (byte) 22), ih1Var), ih1Var, 24576, 15);
            vl1.d(null, ho4.d(2131755661, ih1Var), ho4.d(2131755660, ih1Var), 0.0f, d7.I(-2077416732, new l60(bg1Var, (byte) 28), ih1Var), ih1Var, 24576, 9);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new dm2(zf1Var, bg1Var, i2, (byte) 10);
        }
    }

    public static final void k(String str, bg1 bg1Var, ih1 ih1Var, int i2) {
        ih1Var.e0(2058252409);
        int i3 = (ih1Var.f(str) ? 4 : 2) | i2 | (ih1Var.h(bg1Var) ? 32 : 16);
        byte b2 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            y4 y4Var = (y4) ih1Var.j(g5.a);
            boolean h2 = ((i3 & 14) == 4) | ih1Var.h(y4Var) | ((i3 & 112) == 32);
            Object P = ih1Var.P();
            if (h2 || P == yb0.a) {
                P = new cy2(str, y4Var, bg1Var, (byte) 9);
                ih1Var.m0(P);
            }
            vl1.d(kp0.V(d53.a, "settingsLanguagePage"), null, ho4.d(2131755654, ih1Var), 0.0f, d7.I(-702098915, new yj(str, (bg1) P, b2), ih1Var), ih1Var, 24582, 10);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new yj(str, bg1Var, i2);
        }
    }

    public static final void l(tb3 tb3Var, int i2, ih1 ih1Var, int i3) {
        ih1 ih1Var2;
        ih1Var.e0(1787784166);
        int i4 = (ih1Var.d(i2) ? 32 : 16) | i3;
        if (ih1Var.U(i4 & 1, (i4 & 19) != 18)) {
            Resources resources = (Resources) ih1Var.j(e7.c);
            Integer valueOf = Integer.valueOf(i2);
            int i5 = i4 & 112;
            boolean h2 = ih1Var.h(resources) | (i5 == 32);
            Object P = ih1Var.P();
            if (h2 || P == yb0.a) {
                P = new i04(resources, i2, null);
                ih1Var.m0(P);
            }
            ih1Var2 = ih1Var;
            vl1.d(null, tb3Var.o, null, 0.0f, d7.I(-972567158, new pw2(or4.P("", valueOf, (pg1) P, ih1Var, i5 | 6), (byte) 23), ih1Var), ih1Var2, 24576, 13);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new dg0(tb3Var, i2, i3);
        }
    }

    public static final void m(int i2, ih1 ih1Var) {
        ih1Var.e0(-650840655);
        if (ih1Var.U(i2 & 1, i2 != 0)) {
            vl1.d(null, ho4.d(2131755662, ih1Var), null, 0.0f, py5.b, ih1Var, 24576, 13);
            vl1.d(null, ho4.d(2131755663, ih1Var), null, 0.0f, py5.c, ih1Var, 24576, 13);
            l(tb3.p, 2131689472, ih1Var, 6);
            l(tb3.q, 2131689473, ih1Var, 6);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new nk3(i2, (byte) 26);
        }
    }

    public static final void n(final boolean z2, final bg1 bg1Var, final zf1 zf1Var, final boolean z3, final bg1 bg1Var2, boolean z4, final bg1 bg1Var3, final dz2 dz2Var, final zf1 zf1Var2, final boolean z5, final zf1 zf1Var3, final boolean z6, final zf1 zf1Var4, final boolean z7, final zf1 zf1Var5, final bg1 bg1Var4, final boolean z8, zf1 zf1Var6, ih1 ih1Var, final int i2) {
        zf1 zf1Var7;
        boolean z9;
        boolean z10;
        int i3;
        ih1Var.e0(470649521);
        int i4 = i2 | (ih1Var.g(z2) ? 4 : 2) | (ih1Var.h(bg1Var) ? 32 : 16) | (ih1Var.h(zf1Var) ? 256 : 128) | (ih1Var.g(z3) ? 2048 : 1024) | (ih1Var.h(bg1Var2) ? 16384 : 8192) | (ih1Var.g(z4) ? 131072 : 65536) | (ih1Var.h(bg1Var3) ? 1048576 : 524288) | (ih1Var.d(dz2Var == null ? -1 : dz2Var.ordinal()) ? 8388608 : 4194304) | (ih1Var.h(zf1Var2) ? 67108864 : 33554432) | (ih1Var.g(z5) ? 536870912 : 268435456);
        if (ih1Var.U(i4 & 1, ((i4 & 306783379) == 306783378 && (((((((((ih1Var.h(zf1Var3) ? (char) 4 : (char) 2) | (ih1Var.g(z6) ? ' ' : (char) 16)) | (ih1Var.h(zf1Var4) ? (char) 256 : (char) 128)) | (ih1Var.g(z7) ? (char) 2048 : (char) 1024)) | (ih1Var.h(zf1Var5) ? (char) 16384 : (char) 8192)) | (ih1Var.h(bg1Var4) ? (char) 0 : (char) 0)) | (ih1Var.g(z8) ? (char) 0 : (char) 0)) | (ih1Var.h(zf1Var6) ? (char) 0 : (char) 0)) & 4793491) == 4793490) ? false : true)) {
            t61.c(ho4.d(2131755668, ih1Var), ho4.d(2131755675, ih1Var), d7.I(251838448, new yi((byte) 5, z2), ih1Var), ih1Var, 384);
            vl1.d(null, null, ho4.d(2131755684, ih1Var), 0.0f, d7.I(-1538196595, new b42((byte) 3, bg1Var, z2), ih1Var), ih1Var, 24576, 11);
            if (z2 && z6) {
                ih1Var.d0(-1946710882);
                vl1.d(null, null, ho4.d(2131755677, ih1Var), 0.0f, d7.I(1129699432, new jl0(zf1Var4, (byte) 10), ih1Var), ih1Var, 24576, 11);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-1946385103);
                ih1Var.q(false);
            }
            if (z2 && z7) {
                ih1Var.d0(-1946168661);
                vl1.d(null, null, ho4.d(2131755683, ih1Var), 0.0f, d7.I(316286047, new jl0(zf1Var5, (byte) 11), ih1Var), ih1Var, 24576, 11);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-1945824623);
                ih1Var.q(false);
            }
            if (!z2 || dz2Var == null) {
                ih1Var.d0(-1944900079);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-1945504548);
                int ordinal = dz2Var.ordinal();
                if (ordinal == 0) {
                    i3 = 2131755687;
                } else if (ordinal == 1) {
                    i3 = 2131755685;
                } else {
                    if (ordinal != 2) {
                        g24.c();
                        return;
                    }
                    i3 = 2131755681;
                }
                vl1.d(null, null, ho4.d(i3, ih1Var), 0.0f, d7.I(-748681184, new jl0(zf1Var2, (byte) 12), ih1Var), ih1Var, 24576, 11);
                ih1Var.q(false);
            }
            if (z2 && z5) {
                ih1Var.d0(-1944860833);
                vl1.d(null, null, ho4.d(2131755679, ih1Var), 0.0f, d7.I(-1813648415, new jl0(zf1Var3, (byte) 13), ih1Var), ih1Var, 24576, 11);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-1944505263);
                ih1Var.q(false);
            }
            if (z2) {
                ih1Var.d0(-1944158435);
                vl1.d(null, null, null, 0.0f, d7.I(1416351650, new jl0(zf1Var, (byte) 14), ih1Var), ih1Var, 24576, 15);
                if (bg1Var4 == null) {
                    ih1Var.d0(-1943719507);
                    ih1Var.q(false);
                } else {
                    ih1Var.d0(-1943719506);
                    Object P = ih1Var.P();
                    if (P == yb0.a) {
                        P = ux5.x(vy3.e);
                        ih1Var.m0(P);
                    }
                    vl1.d(null, null, ho4.d(2131755686, ih1Var), 0.0f, d7.I(2005902102, new um0(bg1Var4, (w83) P, (byte) 1), ih1Var), ih1Var, 24576, 11);
                    ih1Var.q(false);
                }
                vl1.d(null, null, ho4.d(2131755674, ih1Var), 0.0f, d7.I(-403928103, new b42((byte) 4, bg1Var2, z3), ih1Var), ih1Var, 24576, 11);
                if (z3) {
                    ih1Var.d0(-1942768054);
                    z9 = z4;
                    vl1.d(null, null, ho4.d(2131755670, ih1Var), 0.0f, d7.I(823999485, new b42((byte) 5, bg1Var3, z9), ih1Var), ih1Var, 24576, 11);
                    z10 = false;
                    ih1Var.q(false);
                } else {
                    z9 = z4;
                    z10 = false;
                    ih1Var.d0(-1942361551);
                    ih1Var.q(false);
                }
                ih1Var.q(z10);
            } else {
                z9 = z4;
                ih1Var.d0(-1942355599);
                ih1Var.q(false);
            }
            if (z8) {
                zf1Var7 = zf1Var6;
                ih1Var.d0(-1942104623);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-1942323731);
                zf1Var7 = zf1Var6;
                vl1.d(null, null, ho4.d(2131755680, ih1Var), 0.0f, d7.I(351384419, new jl0(zf1Var7, (byte) 9), ih1Var), ih1Var, 24576, 11);
                ih1Var.q(false);
            }
        } else {
            zf1Var7 = zf1Var6;
            z9 = z4;
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            final boolean z11 = z9;
            final zf1 zf1Var8 = zf1Var7;
            u2.d = new pg1(z2, bg1Var, zf1Var, z3, bg1Var2, z11, bg1Var3, dz2Var, zf1Var2, z5, zf1Var3, z6, zf1Var4, z7, zf1Var5, bg1Var4, z8, zf1Var8, i2) { // from class: ie4
                public final /* synthetic */ zf1 A;
                public final /* synthetic */ boolean B;
                public final /* synthetic */ zf1 C;
                public final /* synthetic */ bg1 D;
                public final /* synthetic */ boolean E;
                public final /* synthetic */ zf1 F;
                public final /* synthetic */ boolean o;
                public final /* synthetic */ bg1 p;
                public final /* synthetic */ zf1 q;
                public final /* synthetic */ boolean r;
                public final /* synthetic */ bg1 s;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ bg1 u;
                public final /* synthetic */ dz2 v;
                public final /* synthetic */ zf1 w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ zf1 y;
                public final /* synthetic */ boolean z;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(1);
                    re4.n(this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void o(final defpackage.wd4 r20, final defpackage.d52 r21, final long r22, final defpackage.bg1 r24, defpackage.g53 r25, java.lang.String r26, defpackage.ih1 r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.re4.o(wd4, d52, long, bg1, g53, java.lang.String, ih1, int, int):void");
    }

    public static final void p(final boolean z2, bg1 bg1Var, final pg1 pg1Var, final bg1 bg1Var2, final String str, final zf1 zf1Var, final boolean z3, final bg1 bg1Var3, final String str2, final zf1 zf1Var2, final bg1 bg1Var4, final f70 f70Var, final ss4 ss4Var, ih1 ih1Var, final int i2) {
        ih1 ih1Var2;
        final bg1 bg1Var5 = bg1Var;
        ih1Var.e0(1467616571);
        int i3 = i2 | (ih1Var.g(z2) ? 4 : 2) | (ih1Var.h(bg1Var5) ? 32 : 16) | (ih1Var.h(pg1Var) ? 256 : 128) | (ih1Var.h(bg1Var2) ? 2048 : 1024) | (ih1Var.f(str) ? 16384 : 8192) | (ih1Var.h(zf1Var) ? 131072 : 65536) | (ih1Var.g(z3) ? 1048576 : 524288) | (ih1Var.h(bg1Var3) ? 8388608 : 4194304) | (ih1Var.f(str2) ? 67108864 : 33554432) | (ih1Var.h(zf1Var2) ? 536870912 : 268435456);
        if (ih1Var.U(i3 & 1, ((306783379 & i3) == 306783378 && ((((ih1Var.f(bg1Var4) ? (char) 4 : (char) 2) | (ih1Var.d(f70Var == null ? -1 : f70Var.ordinal()) ? ' ' : (char) 16)) | (ih1Var.d(ss4Var != null ? ss4Var.ordinal() : -1) ? (char) 256 : (char) 128)) & 147) == 146) ? false : true)) {
            float f2 = ml1.a;
            if (zf1Var == null) {
                ih1Var.d0(-1000962519);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-1000962518);
                vl1.d(null, null, ho4.d(2131755632, ih1Var), f2, d7.I(15808076, new ji1(str, zf1Var), ih1Var), ih1Var, 24576, 3);
                ih1Var.q(false);
            }
            vl1.d(null, null, null, f2, d7.I(763370975, new pw2(pg1Var, (byte) 21), ih1Var), ih1Var, 24576, 7);
            byte b2 = 2;
            bg1Var5 = bg1Var;
            vl1.d(null, null, null, f2, d7.I(-1396967544, new b(bg1Var, str2, ss4Var, f70Var, (byte) 22), ih1Var), ih1Var, 24576, 7);
            ih1 ih1Var3 = ih1Var;
            if (z2) {
                ih1Var3.d0(-998719916);
                vl1.d(null, null, null, f2, d7.I(2106986468, new l60(bg1Var5, (byte) 25), ih1Var3), ih1Var, 24576, 7);
                ih1Var3 = ih1Var;
                ih1Var3.q(false);
            } else {
                ih1Var3.d0(-998578649);
                ih1Var3.q(false);
            }
            Context context = (Context) ih1Var3.j(e7.b);
            od odVar = (od) ih1Var3.j(qc0.s);
            y4 y4Var = (y4) ih1Var3.j(g5.a);
            Object P = ih1Var3.P();
            if (P == yb0.a) {
                P = kp0.y(ih1Var3);
                ih1Var3.m0(P);
            }
            vl1.d(null, null, null, f2, d7.I(722083431, new vf0((Object) y4Var, P, (Object) bg1Var4, (Object) context, (Object) odVar, (Object) new uf4(ho4.d(2131755714, ih1Var3), ho4.e(2131755717, new Object[]{"https://play.google.com/store/apps/details?id=com.siddastic.liquid_launcher"}, ih1Var3)), (byte) 6), ih1Var3), ih1Var, 24576, 7);
            vl1.d(null, null, null, f2, d7.I(-1453832890, new fs0(bg1Var2, bg1Var5, b2), ih1Var), ih1Var, 24576, 7);
            ih1Var2 = ih1Var;
            if (z3) {
                ih1Var2.d0(-996402728);
                if (zf1Var2 == null) {
                    ih1Var2.d0(-996294415);
                    ih1Var2.q(false);
                } else {
                    ih1Var2.d0(-996294414);
                    vl1.d(null, null, ho4.d(2131755707, ih1Var2), 0.0f, d7.I(1467242810, new jl0(zf1Var2, (byte) 8), ih1Var2), ih1Var, 24576, 11);
                    ih1Var2 = ih1Var;
                    ih1Var2.q(false);
                }
                vl1.d(null, null, ho4.d(2131755575, ih1Var2), 0.0f, d7.I(1327332429, new l60(bg1Var3, (byte) 26), ih1Var2), ih1Var, 24576, 11);
                ih1Var2 = ih1Var;
                ih1Var2.q(false);
            } else {
                ih1Var2.d0(-995558009);
                ih1Var2.q(false);
            }
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new pg1(z2, bg1Var5, pg1Var, bg1Var2, str, zf1Var, z3, bg1Var3, str2, zf1Var2, bg1Var4, f70Var, ss4Var, i2) { // from class: ge4
                public final /* synthetic */ ss4 A;
                public final /* synthetic */ boolean o;
                public final /* synthetic */ bg1 p;
                public final /* synthetic */ pg1 q;
                public final /* synthetic */ bg1 r;
                public final /* synthetic */ String s;
                public final /* synthetic */ zf1 t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ bg1 v;
                public final /* synthetic */ String w;
                public final /* synthetic */ zf1 x;
                public final /* synthetic */ bg1 y;
                public final /* synthetic */ f70 z;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(1);
                    re4.p(this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    public static final void q(final j12 j12Var, final rd4 rd4Var, final boolean z2, final si1 si1Var, final zf1 zf1Var, final zf1 zf1Var2, g53 g53Var, final yf yfVar, final wd4 wd4Var, final List list, final b80 b80Var, final bg1 bg1Var, final pg1 pg1Var, final zf1 zf1Var3, final zf1 zf1Var4, final zf1 zf1Var5, boolean z3, final bg1 bg1Var2, final zf1 zf1Var6, final String str, final zf1 zf1Var7, final boolean z4, final bg1 bg1Var3, final zf1 zf1Var8, final boolean z5, final bg1 bg1Var4, final boolean z6, final bg1 bg1Var5, final dz2 dz2Var, final zf1 zf1Var9, final boolean z7, final zf1 zf1Var10, final boolean z8, final zf1 zf1Var11, final boolean z9, final zf1 zf1Var12, final boolean z10, final bg1 bg1Var6, final String str2, final boolean z11, final bg1 bg1Var7, final pg1 pg1Var2, final bg1 bg1Var8, final zf1 zf1Var13, final zf1 zf1Var14, final zf1 zf1Var15, final boolean z12, final wd4 wd4Var2, final boolean z13, final boolean z14, final zf1 zf1Var16, final zf1 zf1Var17, final zf1 zf1Var18, final String str3, final bg1 bg1Var9, final zf1 zf1Var19, final dx4 dx4Var, final zf1 zf1Var20, final zf1 zf1Var21, ih1 ih1Var, final int i2, final int i3) {
        int i4;
        boolean z15;
        int i5;
        final g53 g53Var2;
        final boolean z16;
        Object obj;
        y4 y4Var;
        int i6;
        y4 y4Var2;
        final w83 w83Var;
        zf1 zf1Var22;
        w83 w83Var2;
        ih1 ih1Var2;
        int i7;
        Object obj2;
        zf1 zf1Var23;
        g53 a2;
        byte b2;
        si1 si1Var2;
        ih1 ih1Var3;
        j12Var.getClass();
        rd4Var.getClass();
        zf1Var.getClass();
        ih1Var.e0(1152859521);
        if ((i2 & 6) == 0) {
            i4 = i2 | ((i2 & 8) == 0 ? ih1Var.f(j12Var) : ih1Var.h(j12Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? ih1Var.f(rd4Var) : ih1Var.h(rd4Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            z15 = z2;
            i4 |= ih1Var.g(z15) ? 256 : 128;
        } else {
            z15 = z2;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ih1Var.f(si1Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= ih1Var.h(zf1Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= ih1Var.h(zf1Var2) ? 131072 : 65536;
        }
        int i8 = i4 | 1572864;
        if ((i2 & 12582912) == 0) {
            i8 |= (i2 & 16777216) == 0 ? ih1Var.f(yfVar) : ih1Var.h(yfVar) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i8 |= ih1Var.d(wd4Var.ordinal()) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i8 |= (i2 & 1073741824) == 0 ? ih1Var.f(list) : ih1Var.h(list) ? 536870912 : 268435456;
        }
        int i9 = i8;
        int i10 = (ih1Var.f(b80Var) ? (char) 4 : (char) 2) | (ih1Var.h(bg1Var) ? ' ' : (char) 16) | (ih1Var.h(pg1Var) ? 256 : 128) | (ih1Var.h(zf1Var3) ? 2048 : 1024) | (ih1Var.h(zf1Var4) ? 16384 : 8192) | (ih1Var.h(zf1Var5) ? 131072 : 65536) | 1572864 | (ih1Var.h(bg1Var2) ? 8388608 : 4194304) | (ih1Var.h(zf1Var6) ? 67108864 : 33554432) | (ih1Var.f(str) ? 536870912 : 268435456);
        int i11 = (ih1Var.h(zf1Var7) ? (char) 4 : (char) 2) | (ih1Var.g(z4) ? ' ' : (char) 16) | (ih1Var.h(bg1Var3) ? 256 : 128) | (ih1Var.h(zf1Var8) ? 2048 : 1024) | (ih1Var.g(z5) ? 16384 : 8192) | (ih1Var.h(bg1Var4) ? 131072 : 65536) | (ih1Var.g(z6) ? 1048576 : 524288) | (ih1Var.h(bg1Var5) ? 8388608 : 4194304) | (ih1Var.d(dz2Var == null ? -1 : dz2Var.ordinal()) ? 67108864 : 33554432) | (ih1Var.h(zf1Var9) ? 536870912 : 268435456);
        int i12 = (ih1Var.g(z7) ? (char) 4 : (char) 2) | (ih1Var.h(zf1Var10) ? ' ' : (char) 16) | (ih1Var.g(z8) ? 256 : 128) | (ih1Var.h(zf1Var11) ? 2048 : 1024) | (ih1Var.g(z9) ? 16384 : 8192) | (ih1Var.h(zf1Var12) ? 131072 : 65536) | (ih1Var.g(z10) ? 1048576 : 524288) | (ih1Var.h(bg1Var6) ? 8388608 : 4194304) | (ih1Var.f(str2) ? 67108864 : 33554432) | (ih1Var.g(z11) ? 536870912 : 268435456);
        if ((i3 & 6) == 0) {
            i5 = i3 | (ih1Var.h(bg1Var7) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= ih1Var.h(pg1Var2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= (i3 & 512) == 0 ? ih1Var.f(bg1Var8) : ih1Var.h(bg1Var8) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= ih1Var.h(zf1Var13) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i5 |= ih1Var.h(zf1Var14) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i5 |= ih1Var.h(zf1Var15) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i5 |= ih1Var.g(z12) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i5 |= ih1Var.d(wd4Var2 != null ? wd4Var2.ordinal() : -1) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i5 |= ih1Var.g(z13) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i5 |= ih1Var.g(z14) ? 536870912 : 268435456;
        }
        int i13 = (ih1Var.h(zf1Var16) ? (char) 4 : (char) 2) | (ih1Var.h(zf1Var17) ? ' ' : (char) 16) | (ih1Var.h(zf1Var18) ? (char) 256 : (char) 128) | (ih1Var.f(str3) ? (char) 2048 : (char) 1024) | (ih1Var.h(bg1Var9) ? (char) 16384 : (char) 8192) | (ih1Var.h(zf1Var19) ? (char) 0 : (char) 0) | (ih1Var.f(dx4Var) ? (char) 0 : (char) 0) | (ih1Var.h(zf1Var20) ? (char) 0 : (char) 0) | (ih1Var.h(zf1Var21) ? (char) 0 : (char) 0);
        if (ih1Var.U(i9 & 1, ((i9 & 306783379) == 306783378 && (i10 & 306783379) == 306783378 && (i11 & 306783379) == 306783378 && (i12 & 306783379) == 306783378 && (i5 & 306783379) == 306783378 && (i13 & 38347923) == 38347922) ? false : true)) {
            final boolean z17 = Build.VERSION.SDK_INT >= 33;
            Object[] objArr = new Object[0];
            Object P = ih1Var.P();
            Object obj3 = yb0.a;
            if (P == obj3) {
                P = new sr3((byte) 6);
                ih1Var.m0(P);
            }
            final w83 w83Var3 = (w83) ux5.C(objArr, (zf1) P, ih1Var, 48);
            boolean f2 = ((i5 & 1879048192) == 536870912) | ((i13 & 112) == 32) | ih1Var.f(w83Var3);
            Object P2 = ih1Var.P();
            if (f2 || P2 == obj3) {
                P2 = new re3(z14, zf1Var17, w83Var3);
                ih1Var.m0(P2);
            }
            zf1 zf1Var24 = (zf1) P2;
            boolean f3 = ih1Var.f(w83Var3);
            Object P3 = ih1Var.P();
            if (f3 || P3 == obj3) {
                P3 = new by1(w83Var3, (byte) 27);
                ih1Var.m0(P3);
            }
            final ij3 ij3Var = new ij3(z13, zf1Var24, (zf1) P3, zf1Var18);
            Object[] objArr2 = new Object[0];
            boolean z18 = ((i5 & 3670016) == 1048576) | ((i9 & 234881024) == 67108864) | ((i5 & 29360128) == 8388608);
            Object P4 = ih1Var.P();
            if (z18 || P4 == obj3) {
                P4 = new re3(z12, (Object) wd4Var, (Object) wd4Var2, (byte) 2);
                ih1Var.m0(P4);
            }
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length);
            f44 f44Var = E;
            f44Var.getClass();
            final w83 w83Var4 = (w83) ux5.D(copyOf, new f44(new pw2(f44Var, (byte) 19), new iz1(f44Var, (byte) 26), (byte) 15), (zf1) P4, ih1Var, 384);
            wd4 wd4Var3 = (wd4) v70.C0((List) w83Var4.getValue());
            boolean f4 = ih1Var.f(w83Var4);
            Object P5 = ih1Var.P();
            if (f4 || P5 == obj3) {
                P5 = new he4(w83Var4, (byte) 0);
                ih1Var.m0(P5);
            }
            final bg1 bg1Var10 = (bg1) P5;
            y4 y4Var3 = (y4) ih1Var.j(g5.a);
            boolean h2 = ih1Var.h(y4Var3) | ih1Var.d(wd4Var3.ordinal());
            Object P6 = ih1Var.P();
            ne0 ne0Var = null;
            if (h2 || P6 == obj3) {
                P6 = new fj2(y4Var3, wd4Var3, ne0Var, (byte) 11);
                ih1Var.m0(P6);
            }
            kp0.n((pg1) P6, ih1Var, wd4Var3);
            Object[] objArr3 = new Object[0];
            Object P7 = ih1Var.P();
            if (P7 == obj3) {
                obj = null;
                P7 = new sr3((byte) 7);
                ih1Var.m0(P7);
            } else {
                obj = null;
            }
            final w83 w83Var5 = (w83) ux5.C(objArr3, (zf1) P7, ih1Var, 48);
            boolean f5 = ih1Var.f(w83Var5) | ih1Var.f(w83Var4);
            Object P8 = ih1Var.P();
            if (f5 || P8 == obj3) {
                P8 = new pf0(w83Var5, w83Var4, (byte) 1);
                ih1Var.m0(P8);
            }
            final zf1 zf1Var25 = (zf1) P8;
            Object P9 = ih1Var.P();
            if (P9 == obj3) {
                P9 = ux5.x(obj);
                ih1Var.m0(P9);
            }
            w83 w83Var6 = (w83) P9;
            Object[] objArr4 = new Object[0];
            Object P10 = ih1Var.P();
            if (P10 == obj3) {
                y4Var = y4Var3;
                P10 = new sr3((byte) 8);
                ih1Var.m0(P10);
            } else {
                y4Var = y4Var3;
            }
            final w83 w83Var7 = (w83) ux5.C(objArr4, (zf1) P10, ih1Var, 48);
            int i14 = i9 & 458752;
            boolean f6 = ih1Var.f(w83Var3) | ih1Var.f(w83Var4) | ih1Var.f(w83Var5) | ih1Var.f(zf1Var25) | (i14 == 131072);
            Object P11 = ih1Var.P();
            if (f6 || P11 == obj3) {
                i6 = i14;
                ih1 ih1Var4 = ih1Var;
                y4Var2 = y4Var;
                w83Var = w83Var6;
                zf1 zf1Var26 = new zf1() { // from class: me4
                    @Override // defpackage.zf1
                    public final Object a() {
                        w83 w83Var8 = w83Var3;
                        if (((Boolean) w83Var8.getValue()).booleanValue()) {
                            w83Var8.setValue(Boolean.FALSE);
                        } else {
                            w83 w83Var9 = w83Var;
                            if (((i60) w83Var9.getValue()) != null) {
                                w83Var9.setValue(null);
                            } else if (((List) w83Var4.getValue()).size() > 1 || ((Integer) w83Var5.getValue()) != null) {
                                zf1.this.a();
                            } else {
                                zf1Var2.a();
                            }
                        }
                        return t45.a;
                    }
                };
                zf1Var22 = zf1Var25;
                w83Var2 = w83Var3;
                ih1Var4.m0(zf1Var26);
                P11 = zf1Var26;
                ih1Var2 = ih1Var4;
            } else {
                w83Var2 = w83Var3;
                i6 = i14;
                zf1Var22 = zf1Var25;
                ih1Var2 = ih1Var;
                y4Var2 = y4Var;
                w83Var = w83Var6;
            }
            n63.a(false, (zf1) P11, ih1Var2, 0, 1);
            final boolean booleanValue = ((Boolean) ih1Var2.j(zy3.a)).booleanValue();
            Object P12 = ih1Var2.P();
            if (P12 == obj3) {
                P12 = ux5.x(Boolean.FALSE);
                ih1Var2.m0(P12);
            }
            final w83 w83Var8 = (w83) P12;
            Object P13 = ih1Var2.P();
            if (P13 == obj3) {
                P13 = ux5.x(Boolean.FALSE);
                ih1Var2.m0(P13);
            }
            final w83 w83Var9 = (w83) P13;
            final int size = ((List) w83Var4.getValue()).size() + (((Integer) w83Var5.getValue()) == null ? 0 : 1);
            Object P14 = ih1Var2.P();
            if (P14 == obj3) {
                i7 = 0;
                int[] iArr = {size, 0};
                ih1Var2.m0(iArr);
                obj2 = iArr;
            } else {
                i7 = 0;
                obj2 = P14;
            }
            final int[] iArr2 = (int[]) obj2;
            int i15 = iArr2[i7];
            if (size != i15) {
                iArr2[1] = size > i15 ? 1 : i7;
                iArr2[i7] = size;
            }
            int i16 = i6;
            final w83 w83Var10 = w83Var;
            final boolean z19 = z15;
            ab0 I = d7.I(-539157204, new qg1() { // from class: oe4
                @Override // defpackage.qg1
                public final Object e(Object obj4, Object obj5, Object obj6) {
                    g53 g53Var3 = (g53) obj4;
                    ih1 ih1Var5 = (ih1) obj5;
                    int intValue = ((Integer) obj6).intValue();
                    g53Var3.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= ih1Var5.f(g53Var3) ? 4 : 2;
                    }
                    if (ih1Var5.U(intValue & 1, (intValue & 19) != 18)) {
                        List list2 = (List) w83Var4.getValue();
                        final w83 w83Var11 = w83Var5;
                        dm3 dm3Var = new dm3(list2, (Integer) w83Var11.getValue());
                        final boolean z20 = booleanValue;
                        boolean g2 = ih1Var5.g(z20);
                        final boolean z21 = z12;
                        boolean g3 = g2 | ih1Var5.g(z21);
                        Object P15 = ih1Var5.P();
                        if (g3 || P15 == yb0.a) {
                            P15 = new bg1() { // from class: ee4
                                @Override // defpackage.bg1
                                public final Object k(Object obj7) {
                                    gf gfVar = (gf) obj7;
                                    gfVar.getClass();
                                    dm3 dm3Var2 = (dm3) gfVar.d();
                                    dm3Var2.getClass();
                                    int size2 = ((List) dm3Var2.o).size() + (dm3Var2.p == null ? 0 : 1);
                                    dm3 dm3Var3 = (dm3) gfVar.b();
                                    dm3Var3.getClass();
                                    boolean z22 = size2 > ((List) dm3Var3.o).size() + (dm3Var3.p == null ? 0 : 1);
                                    boolean z23 = z20;
                                    if (!z21 || z23) {
                                        if (z23) {
                                            return new ce0(o41.c(or4.m0(250, 100, null, 4), 2), o41.d(or4.m0(150, 0, null, 6), 2));
                                        }
                                        lm4 b3 = to.b();
                                        gi giVar = new gi((byte) 20, z22);
                                        n35 n35Var = o41.a;
                                        return new ce0(new t41(new z15((d61) null, new yh4(new n41(giVar, (byte) 0), b3), (t40) null, (s64) null, (LinkedHashMap) null, 125)).a(o41.c(or4.m0(180, 60, null, 4), 2)), new u51(new z15((d61) null, new yh4(new n41(new gi((byte) 21, z22), (byte) 2), to.b()), (t40) null, (s64) null, (LinkedHashMap) null, 125)).a(o41.d(or4.m0(120, 0, null, 6), 2)));
                                    }
                                    lm4 b4 = to.b();
                                    gi giVar2 = new gi((byte) 18, z22);
                                    n35 n35Var2 = o41.a;
                                    ce0 ce0Var = new ce0(new t41(new z15((d61) null, new yh4(new n41(giVar2, (byte) 0), b4), (t40) null, (s64) null, (LinkedHashMap) null, 125)), new u51(new z15((d61) null, new yh4(new n41(new gi((byte) 19, z22), (byte) 2), to.b()), (t40) null, (s64) null, (LinkedHashMap) null, 125)));
                                    ce0Var.c.i(z22 ? 1.0f : -1.0f);
                                    return ce0Var;
                                }
                            };
                            ih1Var5.m0(P15);
                        }
                        final int i17 = size;
                        final int[] iArr3 = iArr2;
                        final w83 w83Var12 = w83Var8;
                        final w83 w83Var13 = w83Var9;
                        final zf1 zf1Var27 = zf1Var4;
                        final zf1 zf1Var28 = zf1Var5;
                        final bg1 bg1Var11 = bg1Var10;
                        final pg1 pg1Var3 = pg1Var;
                        final bg1 bg1Var12 = bg1Var;
                        final bg1 bg1Var13 = bg1Var2;
                        final String str4 = str;
                        final zf1 zf1Var29 = zf1Var7;
                        final boolean z22 = z10;
                        final bg1 bg1Var14 = bg1Var6;
                        final String str5 = str3;
                        final zf1 zf1Var30 = zf1Var20;
                        final bg1 bg1Var15 = bg1Var8;
                        final j12 j12Var2 = j12Var;
                        final zf1 zf1Var31 = zf1Var13;
                        final w83 w83Var14 = w83Var7;
                        final dx4 dx4Var2 = dx4Var;
                        final rd4 rd4Var2 = rd4Var;
                        final b80 b80Var2 = b80Var;
                        final bg1 bg1Var16 = bg1Var9;
                        final zf1 zf1Var32 = zf1Var15;
                        final ij3 ij3Var2 = ij3Var;
                        final boolean z23 = z19;
                        final zf1 zf1Var33 = zf1Var21;
                        final si1 si1Var3 = si1Var;
                        final zf1 zf1Var34 = zf1Var14;
                        final List list3 = list;
                        final boolean z24 = z17;
                        final zf1 zf1Var35 = zf1Var3;
                        final zf1 zf1Var36 = zf1Var19;
                        final zf1 zf1Var37 = zf1Var;
                        final boolean z25 = z4;
                        final bg1 bg1Var17 = bg1Var3;
                        final zf1 zf1Var38 = zf1Var8;
                        final boolean z26 = z5;
                        final bg1 bg1Var18 = bg1Var4;
                        final boolean z27 = z6;
                        final bg1 bg1Var19 = bg1Var5;
                        final dz2 dz2Var2 = dz2Var;
                        final zf1 zf1Var39 = zf1Var9;
                        final boolean z28 = z7;
                        final zf1 zf1Var40 = zf1Var10;
                        final boolean z29 = z8;
                        final zf1 zf1Var41 = zf1Var11;
                        final boolean z30 = z9;
                        final zf1 zf1Var42 = zf1Var12;
                        final String str6 = str2;
                        final boolean z31 = z11;
                        final bg1 bg1Var20 = bg1Var7;
                        final zf1 zf1Var43 = zf1Var6;
                        final w83 w83Var15 = w83Var10;
                        gj0.b(dm3Var, g53Var3, (bg1) P15, null, "settingsPage", null, d7.I(113953369, new rg1() { // from class: fe4
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r14v15 */
                            /* JADX WARN: Type inference failed for: r14v16, types: [bg1] */
                            /* JADX WARN: Type inference failed for: r14v18 */
                            @Override // defpackage.rg1
                            public final Object n(Object obj7, Object obj8, Object obj9, Object obj10) {
                                int i18;
                                ne0 ne0Var2;
                                int i19;
                                Object c2;
                                b80 b80Var3;
                                boolean z32;
                                boolean z33;
                                boolean z34;
                                ff ffVar = (ff) obj7;
                                dm3 dm3Var2 = (dm3) obj8;
                                ih1 ih1Var6 = (ih1) obj9;
                                int intValue2 = ((Integer) obj10).intValue();
                                ffVar.getClass();
                                dm3Var2.getClass();
                                if ((intValue2 & 6) == 0) {
                                    i18 = ((intValue2 & 8) == 0 ? ih1Var6.f(ffVar) : ih1Var6.h(ffVar) ? 4 : 2) | intValue2;
                                } else {
                                    i18 = intValue2;
                                }
                                if ((intValue2 & 48) == 0) {
                                    i18 |= (intValue2 & 64) == 0 ? ih1Var6.f(dm3Var2) : ih1Var6.h(dm3Var2) ? 32 : 16;
                                }
                                if (ih1Var6.U(i18 & 1, (i18 & 147) != 146)) {
                                    List list4 = (List) dm3Var2.o;
                                    Integer num = (Integer) dm3Var2.p;
                                    wd4 wd4Var4 = (wd4) v70.C0(list4);
                                    d84 b3 = ef6.b(ih1Var6);
                                    boolean z35 = z21;
                                    boolean z36 = z35 && list4.size() == 1 && num == null;
                                    Object obj11 = yb0.a;
                                    if (z36) {
                                        ih1Var6.d0(1761109880);
                                        tu0 tu0Var = (tu0) ih1Var6.j(qc0.h);
                                        float f7 = ik.e;
                                        float D2 = tu0Var.D(41.0f);
                                        boolean f8 = ih1Var6.f(b3) | ih1Var6.c(D2);
                                        Object P16 = ih1Var6.P();
                                        if (f8 || P16 == obj11) {
                                            P16 = new qe4(b3, D2, w83Var12, null, (byte) 0);
                                            ne0Var2 = null;
                                            ih1Var6.m0(P16);
                                        } else {
                                            ne0Var2 = null;
                                        }
                                        kp0.n((pg1) P16, ih1Var6, b3);
                                        ih1Var6.q(false);
                                    } else {
                                        ne0Var2 = null;
                                        ih1Var6.d0(1761310729);
                                        ih1Var6.q(false);
                                    }
                                    int size2 = list4.size() + (num == null ? 0 : 1);
                                    int i20 = i17;
                                    if (z35 && size2 == i20) {
                                        ih1Var6.d0(1761430575);
                                        boolean f9 = ih1Var6.f(b3);
                                        i19 = 1;
                                        Object P17 = ih1Var6.P();
                                        if (f9 || P17 == obj11) {
                                            P17 = new gy1(b3, w83Var13, ne0Var2, (byte) 28);
                                            ih1Var6.m0(P17);
                                        }
                                        kp0.n((pg1) P17, ih1Var6, b3);
                                        ih1Var6.q(false);
                                    } else {
                                        i19 = 1;
                                        ih1Var6.d0(1761547817);
                                        ih1Var6.q(false);
                                    }
                                    boolean z37 = iArr3[i19] != i19 ? size2 == i20 : size2 < i20;
                                    a25 c3 = ffVar.a.c();
                                    if (c3.g()) {
                                        ih1Var6.d0(1666827533);
                                        ih1Var6.q(false);
                                        c2 = c3.c();
                                    } else {
                                        ih1Var6.d0(1666573488);
                                        boolean f10 = ih1Var6.f(c3);
                                        c2 = ih1Var6.P();
                                        if (f10 || c2 == obj11) {
                                            xi4 x2 = x92.x();
                                            ?? e2 = x2 != null ? x2.e() : ne0Var2;
                                            xi4 I2 = x92.I(x2);
                                            try {
                                                Object c4 = c3.c();
                                                x92.Z(x2, I2, e2);
                                                ih1Var6.m0(c4);
                                                c2 = c4;
                                            } catch (Throwable th) {
                                                x92.Z(x2, I2, e2);
                                                throw th;
                                            }
                                        }
                                        ih1Var6.q(false);
                                    }
                                    d41 d41Var = (d41) c2;
                                    ih1Var6.d0(-125162756);
                                    d41 d41Var2 = d41.p;
                                    boolean z38 = z20;
                                    float f11 = (!z35 || z38 || !z37 || d41Var == d41Var2) ? 0.0f : 0.06f;
                                    ih1Var6.q(false);
                                    Float valueOf = Float.valueOf(f11);
                                    boolean f12 = ih1Var6.f(c3);
                                    Object P18 = ih1Var6.P();
                                    if (f12 || P18 == obj11) {
                                        P18 = mj4.b(new em1(c3, (byte) 24));
                                        ih1Var6.m0(P18);
                                    }
                                    d41 d41Var3 = (d41) ((hn4) P18).getValue();
                                    ih1Var6.d0(-125162756);
                                    float f13 = (!z35 || z38 || !z37 || d41Var3 == d41Var2) ? 0.0f : 0.06f;
                                    ih1Var6.q(false);
                                    Float valueOf2 = Float.valueOf(f13);
                                    boolean f14 = ih1Var6.f(c3);
                                    Object P19 = ih1Var6.P();
                                    if (f14 || P19 == obj11) {
                                        P19 = mj4.b(new em1(c3, (byte) 25));
                                        ih1Var6.m0(P19);
                                    }
                                    ((w15) ((hn4) P19).getValue()).getClass();
                                    ih1Var6.d0(-234965938);
                                    lm4 b4 = to.b();
                                    ih1Var6.q(false);
                                    y15 c5 = pk4.c(c3, valueOf, valueOf2, b4, ih1Var6);
                                    c81 c81Var = th4.c;
                                    float f15 = ik.e;
                                    b80 b80Var4 = (b80) ih1Var6.j(vl1.a);
                                    if (b80Var4 == null) {
                                        b80Var3 = null;
                                    } else {
                                        b80Var3 = g45.a(b80Var4.a, ik.b) ? new b80(b80.b) : new b80(ik.a);
                                    }
                                    g53 p2 = b33.p(c81Var, b80Var3 != null ? b80Var3.a : b80.k, e44.c);
                                    boolean f16 = ih1Var6.f(c5);
                                    Object P20 = ih1Var6.P();
                                    if (f16 || P20 == obj11) {
                                        P20 = new dl(c5, (byte) 11);
                                        ih1Var6.m0(P20);
                                    }
                                    g53 c6 = ef6.c(d7.r(p2, (bg1) P20), b3, true);
                                    g53 g53Var4 = d53.a;
                                    if (z35) {
                                        g53 e0 = or4.e0(g53Var4);
                                        float f17 = ik.h + ik.t;
                                        float f18 = ik.i;
                                        g53Var4 = u42.G(e0, f18, f17, f18, 0.0f, 8);
                                    }
                                    g53 f19 = c6.f(g53Var4);
                                    float f20 = ip1.a;
                                    g53 G = u42.G(f19, 0.0f, 5.0f, 0.0f, re4.C, 5);
                                    y80 a3 = w80.a(new np(22.0f, true, new kp((byte) 0)), g70.B, ih1Var6, 0);
                                    int hashCode = Long.hashCode(ih1Var6.T);
                                    to3 l2 = ih1Var6.l();
                                    g53 U = w70.U(ih1Var6, G);
                                    sb0.d.getClass();
                                    ih1Var6.g0();
                                    if (ih1Var6.S) {
                                        ih1Var6.k(gl2.g0);
                                    } else {
                                        ih1Var6.p0();
                                    }
                                    lo4.d(c53.t, ih1Var6, a3);
                                    lo4.d(c53.s, ih1Var6, l2);
                                    lo4.d(c53.u, ih1Var6, Integer.valueOf(hashCode));
                                    lo4.c(ih1Var6);
                                    lo4.d(c53.r, ih1Var6, U);
                                    if (z36) {
                                        ih1Var6.d0(-421982033);
                                        z32 = false;
                                        ik.b(ho4.d(re4.u(wd4Var4), ih1Var6), null, ih1Var6, 0);
                                    } else {
                                        z32 = false;
                                        ih1Var6.d0(-196498849);
                                    }
                                    ih1Var6.q(z32);
                                    int ordinal = wd4Var4.ordinal();
                                    zf1 zf1Var44 = zf1Var27;
                                    zf1 zf1Var45 = zf1Var28;
                                    bg1 bg1Var21 = bg1Var11;
                                    bg1 bg1Var22 = bg1Var12;
                                    boolean z39 = z22;
                                    String str7 = str5;
                                    j12 j12Var3 = j12Var2;
                                    dx4 dx4Var3 = dx4Var2;
                                    rd4 rd4Var3 = rd4Var2;
                                    ij3 ij3Var3 = ij3Var2;
                                    boolean z40 = z23;
                                    zf1 zf1Var46 = zf1Var37;
                                    w83 w83Var16 = w83Var15;
                                    switch (ordinal) {
                                        case u42.s /* 0 */:
                                            z33 = true;
                                            ih1Var6.d0(-421977124);
                                            boolean z41 = (zf1Var44 == null || zf1Var45 == null) ? false : true;
                                            pg1 pg1Var4 = pg1Var3;
                                            if (pg1Var4 == null) {
                                                ih1Var6.d0(-196151959);
                                                boolean f21 = ih1Var6.f(bg1Var22) | ih1Var6.f(bg1Var21);
                                                Object P21 = ih1Var6.P();
                                                if (f21 || P21 == obj11) {
                                                    P21 = new fs0(bg1Var22, bg1Var21, (byte) 1);
                                                    ih1Var6.m0(P21);
                                                }
                                                pg1Var4 = (pg1) P21;
                                                ih1Var6.q(false);
                                            } else {
                                                ih1Var6.d0(-421969882);
                                                ih1Var6.q(false);
                                            }
                                            re4.p(z41, bg1Var21, pg1Var4, bg1Var13, str4, zf1Var29, z39, bg1Var14, str7, zf1Var30, bg1Var15, j12Var3.J, j12Var3.K, ih1Var6, 0);
                                            ih1Var6 = ih1Var6;
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case 1:
                                            z33 = true;
                                            ih1Var6.d0(-421937827);
                                            w83 w83Var17 = w83Var14;
                                            boolean f22 = ih1Var6.f(w83Var17);
                                            Object P22 = ih1Var6.P();
                                            if (f22 || P22 == obj11) {
                                                P22 = new by1(w83Var17, (byte) 26);
                                                ih1Var6.m0(P22);
                                            }
                                            mw6.d(j12Var3, bg1Var21, zf1Var31, (zf1) P22, z39, ih1Var6, 0);
                                            ih1Var6 = ih1Var6;
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                            z33 = true;
                                            ih1Var6.d0(-421926494);
                                            rl0.c(j12Var3, bg1Var21, dx4Var3 != null, ih1Var6, 0);
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                                            z33 = true;
                                            ih1Var6.d0(-194705623);
                                            if (dx4Var3 == null) {
                                                ih1Var6.d0(-194705624);
                                            } else {
                                                ih1Var6.d0(-194705623);
                                                dh6.b(dx4Var3, ih1Var6, 0);
                                            }
                                            ih1Var6.q(false);
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case su3.LONG_FIELD_NUMBER /* 4 */:
                                            z33 = true;
                                            ih1Var6.d0(-421920523);
                                            rl0.b(j12Var3, rd4Var3, b80Var2, ih1Var6, 0);
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case 5:
                                            z33 = true;
                                            ih1Var6.d0(-421917537);
                                            rl0.h(j12Var3, rd4Var3, ih1Var6, 0);
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case 6:
                                            z33 = true;
                                            ih1Var6.d0(-421914969);
                                            re4.a(j12Var3, rd4Var3, ih1Var6, 0);
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                                            z33 = true;
                                            ih1Var6.d0(-421912121);
                                            rl0.j(j12Var3, rd4Var3, ih1Var6, 0);
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case su3.BYTES_FIELD_NUMBER /* 8 */:
                                            z33 = true;
                                            ih1Var6.d0(-421909461);
                                            re4.k(str7, bg1Var16, ih1Var6, 0);
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case 9:
                                            z33 = true;
                                            ih1Var6.d0(-421906654);
                                            re4.h(j12Var3, rd4Var3, ih1Var6, 0);
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case 10:
                                            z33 = true;
                                            ih1Var6.d0(-421904059);
                                            re4.r(j12Var3, rd4Var3, ih1Var6, 0);
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case 11:
                                            z33 = true;
                                            ih1Var6.d0(-421901285);
                                            Object P23 = ih1Var6.P();
                                            if (P23 == obj11) {
                                                P23 = new uw1(w83Var16, (byte) 25);
                                                ih1Var6.m0(P23);
                                            }
                                            rl0.i(j12Var3, rd4Var3, zf1Var32, bg1Var21, (bg1) P23, ih1Var6, 24576);
                                            ih1Var6 = ih1Var6;
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case w17.c /* 12 */:
                                            z33 = true;
                                            ih1Var6.d0(-421896162);
                                            rl0.d(j12Var3, rd4Var3, ih1Var6, 0);
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case 13:
                                            z33 = true;
                                            ih1Var6.d0(-421893856);
                                            rl0.f(j12Var3, rd4Var3, ih1Var6, 0);
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case 14:
                                            z33 = true;
                                            ih1Var6.d0(-421891394);
                                            Object P24 = ih1Var6.P();
                                            if (P24 == obj11) {
                                                P24 = new uw1(w83Var16, (byte) 26);
                                                ih1Var6.m0(P24);
                                            }
                                            rl0.g(j12Var3, rd4Var3, ij3Var3, (bg1) P24, ih1Var6, 3072);
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case ho4.e /* 15 */:
                                            z33 = true;
                                            ih1Var6.d0(-421870024);
                                            Object P25 = ih1Var6.P();
                                            if (P25 == obj11) {
                                                P25 = new uw1(w83Var16, (byte) 28);
                                                ih1Var6.m0(P25);
                                            }
                                            rl0.a(j12Var3, list3, z24, rd4Var3, zf1Var35, (bg1) P25, zf1Var36, ih1Var6, 196608);
                                            ih1Var6 = ih1Var6;
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case 16:
                                            z33 = true;
                                            ih1Var6.d0(-421856036);
                                            rl0.e(j12Var3, rd4Var3, z40, zf1Var46, ih1Var6, 0);
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case 17:
                                            ih1Var6.d0(-421851011);
                                            z33 = true;
                                            re4.n(z25, bg1Var17, zf1Var38, z26, bg1Var18, z27, bg1Var19, dz2Var2, zf1Var39, z28, zf1Var40, z29, zf1Var41, z30, zf1Var42, bg1Var22, z40, zf1Var46, ih1Var6, 0);
                                            ih1Var6 = ih1Var6;
                                            ih1Var6.q(false);
                                            ih1Var6.q(z33);
                                            break;
                                        case 18:
                                            ih1Var6.d0(-421888050);
                                            mw6.e(j12Var3, rd4Var3, ij3Var3, z40, zf1Var33, ih1Var6, 0);
                                            ih1Var6 = ih1Var6;
                                            ih1Var6.q(false);
                                            z33 = true;
                                            ih1Var6.q(z33);
                                            break;
                                        case 19:
                                            ih1Var6.d0(-421884125);
                                            mw6.f(j12Var3, rd4Var3, ih1Var6, 0);
                                            ih1Var6.q(false);
                                            z33 = true;
                                            ih1Var6.q(z33);
                                            break;
                                        case 20:
                                            ih1Var6.d0(-421881654);
                                            mw6.g(j12Var3, rd4Var3, ij3Var3, ih1Var6, 0);
                                            ih1Var6.q(false);
                                            z33 = true;
                                            ih1Var6.q(z33);
                                            break;
                                        case 21:
                                            ih1Var6.d0(-421878890);
                                            mw6.a(j12Var3, rd4Var3, si1Var3, ij3Var3, ih1Var6, 0);
                                            ih1Var6.q(false);
                                            z33 = true;
                                            ih1Var6.q(z33);
                                            break;
                                        case 22:
                                            ih1Var6.d0(-421875499);
                                            Object P26 = ih1Var6.P();
                                            if (P26 == obj11) {
                                                P26 = new uw1(w83Var16, (byte) 27);
                                                ih1Var6.m0(P26);
                                            }
                                            mw6.b(j12Var3, rd4Var3, zf1Var34, (bg1) P26, ih1Var6, 3072);
                                            ih1Var6.q(false);
                                            z33 = true;
                                            ih1Var6.q(z33);
                                            break;
                                        case 23:
                                            ih1Var6.d0(-421821909);
                                            if (zf1Var44 == null || zf1Var45 == null) {
                                                ih1Var6.d0(-191508097);
                                            } else {
                                                ih1Var6.d0(-421820607);
                                                re4.e(zf1Var44, zf1Var45, ih1Var6, 0);
                                            }
                                            ih1Var6.q(false);
                                            ih1Var6.q(false);
                                            z33 = true;
                                            ih1Var6.q(z33);
                                            break;
                                        case 24:
                                            ih1Var6.d0(-421818251);
                                            ej6.a(str6, ih1Var6, 0);
                                            ih1Var6.q(false);
                                            z33 = true;
                                            ih1Var6.q(z33);
                                            break;
                                        case 25:
                                            ih1Var6.d0(-421816104);
                                            re4.b(z31, bg1Var20, ih1Var6, 0);
                                            ih1Var6.q(false);
                                            z33 = true;
                                            ih1Var6.q(z33);
                                            break;
                                        case 26:
                                            ih1Var6.d0(-191296708);
                                            if (num == null) {
                                                ih1Var6.d0(-421811409);
                                                w83 w83Var18 = w83Var11;
                                                boolean f23 = ih1Var6.f(w83Var18);
                                                Object P27 = ih1Var6.P();
                                                if (f23 || P27 == obj11) {
                                                    P27 = new uw1(w83Var18, (byte) 29);
                                                    ih1Var6.m0(P27);
                                                }
                                                z34 = false;
                                                re4.j(zf1Var43, (bg1) P27, ih1Var6, 0);
                                                ih1Var6.q(false);
                                            } else {
                                                z34 = false;
                                                if (num.intValue() == -1) {
                                                    ih1Var6.d0(-421808847);
                                                    re4.m(0, ih1Var6);
                                                    ih1Var6.q(false);
                                                } else {
                                                    ih1Var6.d0(-421807331);
                                                    re4.c((dm3) re4.l.get(num.intValue()), ih1Var6, 0);
                                                    ih1Var6.q(false);
                                                }
                                            }
                                            ih1Var6.q(z34);
                                            z33 = true;
                                            ih1Var6.q(z33);
                                            break;
                                        default:
                                            throw ge.e(-421974660, ih1Var6, false);
                                    }
                                } else {
                                    ih1Var6.X();
                                }
                                return t45.a;
                            }
                        }, ih1Var5), ih1Var5, ((intValue << 3) & 112) | 1597440, 40);
                    } else {
                        ih1Var5.X();
                    }
                    return t45.a;
                }
            }, ih1Var);
            d53 d53Var = d53.a;
            g53 c2 = th4.c(d53Var);
            if (z12) {
                ih1Var.d0(-203134135);
                ih1Var.t();
                zf1Var23 = zf1Var2;
                a2 = d53Var;
            } else {
                ih1Var.d0(-203133353);
                boolean z20 = i16 == 131072;
                Object P15 = ih1Var.P();
                if (z20 || P15 == obj3) {
                    zf1Var23 = zf1Var2;
                    P15 = new om(zf1Var23, (byte) 21);
                    ih1Var.m0(P15);
                } else {
                    zf1Var23 = zf1Var2;
                }
                a2 = tq4.a(d53Var, t45.a, (PointerInputEventHandler) P15);
                ih1Var.t();
            }
            g53 f7 = c2.f(a2);
            byte b3 = 0;
            i33 c3 = wz.c(g70.w, false);
            int hashCode = Long.hashCode(kp0.F(ih1Var));
            to3 z21 = ih1Var.z();
            g53 U = w70.U(ih1Var, f7);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.D()) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, c3);
            lo4.d(c53.s, ih1Var, z21);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            if (z12) {
                ih1Var.d0(-2043102802);
                ik.a(ho4.d(u(wd4Var3), ih1Var), ((List) w83Var4.getValue()).size() > 1 || ((Integer) w83Var5.getValue()) != null || ((Boolean) w83Var8.getValue()).booleanValue(), (((List) w83Var4.getValue()).size() > 1 || ((Integer) w83Var5.getValue()) != null) ? zf1Var22 : null, kp0.V(d53Var, "settingsApp"), ((Boolean) w83Var9.getValue()).booleanValue(), d7.I(629032162, new be4(I, b3), ih1Var), ih1Var, 199680);
                ih1Var.t();
                si1Var2 = si1Var;
                ih1Var3 = ih1Var;
                b2 = 2;
            } else {
                ih1Var.d0(-2042700949);
                b33.d(yfVar, null, ih1Var, (i9 >> 21) & 14);
                b2 = 2;
                rm1.d(si1Var, kp0.V(u42.G(or4.e0(th4.c(d53Var)), 0.0f, B, 0.0f, 0.0f, 13), "settings"), ho4.d(u(wd4Var3), ih1Var), zf1Var23, null, true, null, yfVar, (((List) w83Var4.getValue()).size() > 1 || ((Integer) w83Var5.getValue()) != null) ? zf1Var22 : null, d7.I(-1172859378, new pm1(I, b2), ih1Var), ih1Var, ((i9 >> 9) & 14) | 805502976 | ((i9 >> 6) & 7168) | (i9 & 29360128), 80);
                si1Var2 = si1Var;
                ih1Var3 = ih1Var;
                ih1Var3.t();
            }
            b33.e((i60) w83Var10.getValue(), null, false, d7.I(-1340552350, new s50(si1Var2, (Object) w83Var10, b2), ih1Var3), ih1Var3, 3072, 6);
            y4 y4Var4 = y4Var2;
            b33.e((z61) w83Var7.getValue(), null, false, d7.I(1657674419, new ce4(si1Var2, pg1Var2, y4Var4, w83Var7, (byte) 0), ih1Var3), ih1Var, 3072, 6);
            b33.f(((Boolean) w83Var2.getValue()).booleanValue(), null, false, d7.I(-2138437749, new tt0(zf1Var16, zf1Var17, w83Var2, y4Var4, si1Var, (byte) 6), ih1Var), ih1Var, 3072, 6);
            ih1Var.s();
            g53Var2 = d53Var;
            z16 = z17;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
            z16 = z3;
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.e(new pg1() { // from class: de4
                @Override // defpackage.pg1
                public final Object f(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int Z = e44.Z(i2 | 1);
                    int Z2 = e44.Z(i3);
                    re4.q(j12.this, rd4Var, z2, si1Var, zf1Var, zf1Var2, g53Var2, yfVar, wd4Var, list, b80Var, bg1Var, pg1Var, zf1Var3, zf1Var4, zf1Var5, z16, bg1Var2, zf1Var6, str, zf1Var7, z4, bg1Var3, zf1Var8, z5, bg1Var4, z6, bg1Var5, dz2Var, zf1Var9, z7, zf1Var10, z8, zf1Var11, z9, zf1Var12, z10, bg1Var6, str2, z11, bg1Var7, pg1Var2, bg1Var8, zf1Var13, zf1Var14, zf1Var15, z12, wd4Var2, z13, z14, zf1Var16, zf1Var17, zf1Var18, str3, bg1Var9, zf1Var19, dx4Var, zf1Var20, zf1Var21, (ih1) obj4, Z, Z2);
                    return t45.a;
                }
            });
        }
    }

    public static final void r(j12 j12Var, rd4 rd4Var, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        ih1Var.e0(48060775);
        int i3 = (ih1Var.f(j12Var) ? 4 : 2) | i2 | (ih1Var.f(rd4Var) ? 32 : 16);
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            ih1Var2 = ih1Var;
            vl1.d(kp0.V(d53.a, "settingsTemperaturePage"), null, ho4.d(2131755732, ih1Var), 0.0f, d7.I(250149699, new p61(j12Var, rd4Var, (byte) 5), ih1Var), ih1Var2, 24582, 10);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new p61(j12Var, rd4Var, i2, (byte) 6);
        }
    }

    public static final String s(yy1 yy1Var, ih1 ih1Var) {
        int i2;
        yy1Var.getClass();
        switch (yy1Var.ordinal()) {
            case u42.s /* 0 */:
                i2 = 2131755449;
                break;
            case 1:
                i2 = 2131755451;
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                i2 = 2131755450;
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                i2 = 2131755444;
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                i2 = 2131755443;
                break;
            case 5:
                i2 = 2131755445;
                break;
            case 6:
                i2 = 2131755446;
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                i2 = 2131755363;
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                i2 = 2131755452;
                break;
            case 9:
                i2 = 2131755477;
                break;
            default:
                g24.c();
                return null;
        }
        return ho4.d(i2, ih1Var);
    }

    public static final String t(m42 m42Var, ih1 ih1Var) {
        int i2;
        m42Var.getClass();
        int ordinal = m42Var.ordinal();
        if (ordinal == 0) {
            i2 = 2131755469;
        } else if (ordinal == 1) {
            i2 = 2131755467;
        } else {
            if (ordinal != 2) {
                g24.c();
                return null;
            }
            i2 = 2131755468;
        }
        return ho4.d(i2, ih1Var);
    }

    public static final int u(wd4 wd4Var) {
        wd4Var.getClass();
        switch (wd4Var.ordinal()) {
            case u42.s /* 0 */:
                return 2131755713;
            case 1:
                return 2131755607;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return 2131755569;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return 2131755734;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return 2131755547;
            case 5:
                return 2131755614;
            case 6:
                return 2131755544;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return 2131755722;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return 2131755653;
            case 9:
                return 2131755572;
            case 10:
                return 2131755731;
            case 11:
                return 2131755754;
            case w17.c /* 12 */:
                return 2131755576;
            case 13:
                return 2131755591;
            case 14:
                return 2131755609;
            case ho4.e /* 15 */:
                return 2131755636;
            case 16:
                return 2131755587;
            case 17:
                return 2131755668;
            case 18:
                return 2131755642;
            case 19:
                return 2131755723;
            case 20:
                return 2131755755;
            case 21:
                return 2131755554;
            case 22:
                return 2131755564;
            case 23:
                return 2131755551;
            case 24:
                return 2131755538;
            case 25:
                return 2131755546;
            case 26:
                return 2131755626;
            default:
                g24.c();
                return 0;
        }
    }
}
