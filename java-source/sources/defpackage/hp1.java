package defpackage;

import android.content.res.Configuration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class hp1 {
    public static final long a = wn4.f(21);
    public static final float b = 99.0f;
    public static final float c = 141.0f;
    public static final float d = 59.0f;
    public static final float e = 200.0f;
    public static final float f = 60.0f;
    public static final float g = 103.0f;
    public static final float h = 178.0f;
    public static final float i = 29.0f;

    public static final void a(LocalTime localTime, bg1 bg1Var, g53 g53Var, boolean z, ih1 ih1Var, int i2) {
        g53 g53Var2;
        boolean z2;
        boolean b2;
        g53 g53Var3;
        g53 g53Var4;
        bg1Var.getClass();
        ih1Var.e0(1946952016);
        int i3 = i2 | (ih1Var.f(localTime) ? 4 : 2) | (ih1Var.h(bg1Var) ? 32 : 16) | 1408;
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            ih1Var.Z();
            int i4 = i2 & 1;
            d53 d53Var = d53.a;
            if (i4 == 0 || ih1Var.B()) {
                b2 = ly4.b(ih1Var);
                g53Var3 = d53Var;
            } else {
                ih1Var.X();
                g53Var3 = g53Var;
                b2 = z;
            }
            ih1Var.r();
            final Locale locale = ((Configuration) ih1Var.j(e7.a)).getLocales().get(0);
            boolean z3 = x92.H(((b80) ih1Var.j(vd0.a)).a) > 0.5f;
            w83 F = ux5.F(localTime, ih1Var);
            w83 F2 = ux5.F(bg1Var, ih1Var);
            String d2 = ho4.d(2131755143, ih1Var);
            String d3 = ho4.d(2131755144, ih1Var);
            g53 e2 = th4.e(th4.m(g53Var3, 320.0f), 216.0f);
            i33 c2 = wz.c(g70.p, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, e2);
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
            wz.a(b33.p(th4.e(th4.d(u42.E(b00.a.a(d53Var, g70.t), 9.0f, 0.0f, 2), 1.0f), 32.0f), z3 ? ro.s : ro.r, q44.a), ih1Var, 0);
            Object obj = yb0.a;
            if (b2) {
                ih1Var.d0(1427548597);
                int hour = ((LocalTime) F.getValue()).getHour();
                g53 A = ux5.A(d53Var, g, 0.0f, 2);
                float f2 = i;
                g53 m = th4.m(A, f2);
                boolean f3 = ih1Var.f(locale);
                Object P = ih1Var.P();
                if (f3 || P == obj) {
                    final byte b3 = 0;
                    P = new bg1() { // from class: to1
                        @Override // defpackage.bg1
                        public final Object k(Object obj2) {
                            byte b4 = b3;
                            Locale locale2 = locale;
                            Integer num = (Integer) obj2;
                            num.intValue();
                            switch (b4) {
                            }
                            return String.format(locale2, "%02d", Arrays.copyOf(new Object[]{num}, 1));
                        }
                    };
                    ih1Var.m0(P);
                }
                bg1 bg1Var2 = (bg1) P;
                boolean f4 = ih1Var.f(F2) | ih1Var.f(F);
                Object P2 = ih1Var.P();
                if (f4 || P2 == obj) {
                    P2 = new h80(F2, F, (byte) 3);
                    ih1Var.m0(P2);
                }
                g53Var4 = g53Var3;
                b(24, hour, bg1Var2, d2, 3, (bg1) P2, m, false, ih1Var, 1572870, 128);
                int minute = ((LocalTime) F.getValue()).getMinute();
                g53 m2 = th4.m(ux5.A(d53Var, h, 0.0f, 2), f2);
                boolean f5 = ih1Var.f(locale);
                Object P3 = ih1Var.P();
                if (f5 || P3 == obj) {
                    final byte b4 = 1;
                    P3 = new bg1() { // from class: to1
                        @Override // defpackage.bg1
                        public final Object k(Object obj2) {
                            byte b42 = b4;
                            Locale locale2 = locale;
                            Integer num = (Integer) obj2;
                            num.intValue();
                            switch (b42) {
                            }
                            return String.format(locale2, "%02d", Arrays.copyOf(new Object[]{num}, 1));
                        }
                    };
                    ih1Var.m0(P3);
                }
                bg1 bg1Var3 = (bg1) P3;
                boolean f6 = ih1Var.f(F2) | ih1Var.f(F);
                Object P4 = ih1Var.P();
                if (f6 || P4 == obj) {
                    P4 = new h80(F2, F, (byte) 4);
                    ih1Var.m0(P4);
                }
                b(60, minute, bg1Var3, d3, 3, (bg1) P4, m2, false, ih1Var, 1572870, 128);
                ih1Var.q(false);
            } else {
                g53Var4 = g53Var3;
                ih1Var.d0(1428345731);
                boolean f7 = ih1Var.f(locale);
                Object P5 = ih1Var.P();
                if (f7 || P5 == obj) {
                    DateTimeFormatter formatter = new DateTimeFormatterBuilder().appendText(ChronoField.AMPM_OF_DAY).toFormatter(locale);
                    P5 = w70.R(formatter.format(LocalTime.of(9, 0)), formatter.format(LocalTime.of(21, 0)));
                    ih1Var.m0(P5);
                }
                List list = (List) P5;
                int hour2 = (((LocalTime) F.getValue()).getHour() + 11) % 12;
                g53 m3 = th4.m(d53Var, b);
                Object P6 = ih1Var.P();
                if (P6 == obj) {
                    P6 = new b71((byte) 22);
                    ih1Var.m0(P6);
                }
                bg1 bg1Var4 = (bg1) P6;
                boolean f8 = ih1Var.f(F2) | ih1Var.f(F);
                Object P7 = ih1Var.P();
                if (f8 || P7 == obj) {
                    P7 = new h80(F2, F, (byte) 5);
                    ih1Var.m0(P7);
                }
                b(12, hour2, bg1Var4, d2, 6, (bg1) P7, m3, false, ih1Var, 1573254, 128);
                int minute2 = ((LocalTime) F.getValue()).getMinute();
                final byte b5 = 2;
                g53 m4 = th4.m(ux5.A(d53Var, c, 0.0f, 2), d);
                boolean f9 = ih1Var.f(locale);
                Object P8 = ih1Var.P();
                if (f9 || P8 == obj) {
                    P8 = new bg1() { // from class: to1
                        @Override // defpackage.bg1
                        public final Object k(Object obj2) {
                            byte b42 = b5;
                            Locale locale2 = locale;
                            Integer num = (Integer) obj2;
                            num.intValue();
                            switch (b42) {
                            }
                            return String.format(locale2, "%02d", Arrays.copyOf(new Object[]{num}, 1));
                        }
                    };
                    ih1Var.m0(P8);
                }
                bg1 bg1Var5 = (bg1) P8;
                boolean f10 = ih1Var.f(F2) | ih1Var.f(F);
                Object P9 = ih1Var.P();
                if (f10 || P9 == obj) {
                    P9 = new h80(F2, F, (byte) 6);
                    ih1Var.m0(P9);
                }
                b(60, minute2, bg1Var5, d3, 5, (bg1) P9, m4, false, ih1Var, 1572870, 128);
                int i5 = ((LocalTime) F.getValue()).getHour() >= 12 ? 1 : 0;
                String A0 = v70.A0(list, " / ", null, null, null, 62);
                g53 m5 = th4.m(ux5.A(d53Var, e, 0.0f, 2), f);
                boolean h2 = ih1Var.h(list);
                Object P10 = ih1Var.P();
                if (h2 || P10 == obj) {
                    P10 = new ap1(list, (byte) 0);
                    ih1Var.m0(P10);
                }
                bg1 bg1Var6 = (bg1) P10;
                boolean f11 = ih1Var.f(F2) | ih1Var.f(F);
                Object P11 = ih1Var.P();
                if (f11 || P11 == obj) {
                    P11 = new h80(F2, F, (byte) 2);
                    ih1Var.m0(P11);
                }
                b(2, i5, bg1Var6, A0, 5, (bg1) P11, m5, false, ih1Var, 14155782, 0);
                ih1Var.q(false);
            }
            ih1Var.q(true);
            z2 = b2;
            g53Var2 = g53Var4;
        } else {
            ih1Var.X();
            g53Var2 = g53Var;
            z2 = z;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ll0((Object) localTime, (Object) bg1Var, (Object) g53Var2, z2, i2, (byte) 4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(final int r25, final int r26, final defpackage.bg1 r27, final java.lang.String r28, final int r29, final defpackage.bg1 r30, final defpackage.g53 r31, boolean r32, defpackage.ih1 r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hp1.b(int, int, bg1, java.lang.String, int, bg1, g53, boolean, ih1, int, int):void");
    }

    public static final int c(bp2 bp2Var, float f2) {
        return bp2Var.e.b.h() + (((float) bp2Var.e.c.h()) > f2 / 2.0f ? 1 : 0);
    }
}
