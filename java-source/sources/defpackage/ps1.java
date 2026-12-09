package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.io.File;
import java.text.NumberFormat;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ps1 {
    public static volatile ZonedDateTime d;
    public static final t11 a = new t11(new oc0((byte) 17), (byte) 1);
    public static final t11 b = new t11(new oc0((byte) 18), (byte) 1);
    public static final t11 c = new t11(new oc0((byte) 19), (byte) 1);
    public static final ks1 e = ks1.v;
    public static final float f = 30.0f;
    public static final long g = x92.c(4294919482L);
    public static final iw4 h = iw4.a(uo.l, 0, 0, qe1.v, null, 0, null, 0, null, 0, 16777211);
    public static final iw4 i = iw4.a(uo.a, 0, 0, qe1.t, null, 0, null, wn4.f(34), null, 0, 16646139);
    public static final float j = 4.0f;
    public static final float k = 12.0f;
    public static final float l = 8.0f;
    public static final float m = 18.0f;
    public static final float n = 15.0f;
    public static final long o = wn4.f(22);
    public static final float p = 12.0f;
    public static final float q = 12.0f;
    public static final long r = x92.c(4281648985L);
    public static final long s = x92.c(4294919482L);
    public static final float t = 14.0f;
    public static final float u = 6.0f;
    public static final long v = wn4.f(40);
    public static final long w = x92.c(4294942474L);
    public static final float x = 52.0f;
    public static final float y = 16.0f;
    public static final long z = wn4.f(64);
    public static final long A = x92.c(4294953984L);
    public static final long B = x92.c(4290730738L);
    public static final long C = wn4.f(44);
    public static final float D = 2.0f;
    public static final float E = 48.0f;
    public static final float F = 14.0f;
    public static final float G = 12.0f;
    public static final float H = 120.0f;
    public static final float I = 10.0f;
    public static final float J = 14.0f;
    public static final float K = 14.0f;
    public static final float L = 6.0f;
    public static final float M = 10.0f;
    public static final float N = 8.0f;
    public static final float O = 32.0f;
    public static final float P = 5.0f;
    public static final float Q = 15.0f;
    public static final float R = 36.0f;
    public static final float S = 32.0f;
    public static final float T = 44.0f;
    public static final float U = 8.0f;
    public static final float V = 22.0f;
    public static final float W = 12.0f;
    public static final float X = 10.0f;
    public static final float Y = 6.0f;
    public static final float Z = 28.0f;
    public static final float a0 = 26.0f;
    public static final float b0 = 15.0f;
    public static final float c0 = 6.0f;
    public static final List d0 = w70.R(new b80(x92.c(4289183968L)), new b80(x92.c(4286417600L)));
    public static final Duration e0 = Duration.ofHours(24);
    public static final List f0 = w70.R("America/New_York", "Europe/London", "Asia/Tokyo", "Australia/Sydney", "America/Los_Angeles");
    public static final float g0 = 12.0f;
    public static final float h0 = 56.0f;
    public static final float i0 = 20.0f;
    public static final float j0 = 72.0f;
    public static final float k0 = 16.0f;

    public static final void A(ZonedDateTime zonedDateTime, ih1 ih1Var, int i2) {
        sf2 sf2Var;
        sf2 sf2Var2;
        boolean z2;
        d53 d53Var;
        gy gyVar;
        rx0 rx0Var;
        eb0 eb0Var;
        eb0 eb0Var2;
        eb0 eb0Var3;
        sf2 sf2Var3;
        eb0 eb0Var4;
        ArrayList arrayList;
        List list;
        int i3;
        float f2;
        char c2;
        float f3;
        ih1 ih1Var2 = ih1Var;
        eb0 eb0Var5 = c53.r;
        eb0 eb0Var6 = c53.u;
        eb0 eb0Var7 = c53.s;
        eb0 eb0Var8 = c53.t;
        gy gyVar2 = g70.y;
        rx0 rx0Var2 = x92.a;
        ih1Var2.e0(-1045172549);
        int i4 = i2 | (ih1Var2.f(zonedDateTime) ? 4 : 2);
        if (ih1Var2.U(i4 & 1, (i4 & 3) != 2)) {
            Locale locale = ((Configuration) ih1Var2.j(e7.a)).getLocales().get(0);
            boolean f4 = ih1Var2.f(locale);
            Object P2 = ih1Var2.P();
            if (f4 || P2 == yb0.a) {
                P2 = WeekFields.of(locale).getFirstDayOfWeek();
                ih1Var2.m0(P2);
            }
            DayOfWeek dayOfWeek = (DayOfWeek) P2;
            YearMonth from = YearMonth.from(zonedDateTime);
            int value = ((from.atDay(1).getDayOfWeek().getValue() - dayOfWeek.getValue()) + 7) % 7;
            ArrayList arrayList2 = new ArrayList(value);
            for (int i5 = 0; i5 < value; i5++) {
                arrayList2.add(0);
            }
            ArrayList F0 = v70.F0(arrayList2, v70.N0(new w82(1, from.lengthOfMonth(), 1)));
            long b2 = b80.b(0.6f, ((b80) ih1Var2.j(vd0.a)).a);
            float n2 = ((tu0) ih1Var2.j(qc0.h)).n();
            g53 C2 = u42.C(th4.c, 12.0f);
            y80 a2 = w80.a(new np(2.0f, true, new kp((byte) 0)), g70.B, ih1Var2, 6);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, C2);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z3 = ih1Var2.S;
            sf2 sf2Var4 = gl2.g0;
            if (z3) {
                ih1Var2.k(sf2Var4);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var8, ih1Var2, a2);
            lo4.d(eb0Var7, ih1Var2, l2);
            ru3.u(hashCode, ih1Var2, eb0Var6, ih1Var2);
            lo4.d(eb0Var5, ih1Var2, U2);
            String displayName = from.getMonth().getDisplayName(TextStyle.FULL, locale);
            displayName.getClass();
            locale.getClass();
            String upperCase = displayName.toUpperCase(locale);
            upperCase.getClass();
            Locale locale2 = locale;
            float f5 = n2;
            boolean z4 = false;
            nv4.b(upperCase, null, g, 0L, 0L, null, 0L, 0, false, 0, 0, zl5.b(iw4.a(uo.k, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), n2), ih1Var, 384, 0, 131066);
            ih1Var2 = ih1Var;
            d53 d53Var2 = d53.a;
            float f6 = 1.0f;
            g53 d2 = th4.d(d53Var2, 1.0f);
            gy gyVar3 = gyVar2;
            rx0 rx0Var3 = rx0Var2;
            u44 a3 = t44.a(rx0Var3, gyVar3, ih1Var2, 0);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U3 = w70.U(ih1Var2, d2);
            ih1Var2.g0();
            if (ih1Var2.S) {
                sf2Var = sf2Var4;
                ih1Var2.k(sf2Var);
            } else {
                sf2Var = sf2Var4;
                ih1Var2.p0();
            }
            eb0 eb0Var9 = eb0Var8;
            lo4.d(eb0Var9, ih1Var2, a3);
            eb0 eb0Var10 = eb0Var7;
            lo4.d(eb0Var10, ih1Var2, l3);
            eb0 eb0Var11 = eb0Var6;
            ru3.u(hashCode2, ih1Var2, eb0Var11, ih1Var2);
            eb0 eb0Var12 = eb0Var5;
            lo4.d(eb0Var12, ih1Var2, U3);
            ih1Var2.d0(785335741);
            Iterator it = b33.g0(0, 7).iterator();
            while (true) {
                if (!((v82) it).q) {
                    break;
                }
                Locale locale3 = locale2;
                String displayName2 = dayOfWeek.plus(r12.nextInt()).getDisplayName(TextStyle.NARROW, locale3);
                displayName2.getClass();
                gy gyVar4 = gyVar3;
                float f7 = f5;
                long j2 = b2;
                nv4.b(displayName2, new wl2(f6, true), j2, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, zl5.b(iw4.a(uo.l, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), f7), ih1Var, 0, 0, 130040);
                ih1Var2 = ih1Var;
                d53Var2 = d53Var2;
                eb0Var9 = eb0Var9;
                gyVar3 = gyVar4;
                locale2 = locale3;
                eb0Var12 = eb0Var12;
                eb0Var11 = eb0Var11;
                eb0Var10 = eb0Var10;
                rx0Var3 = rx0Var3;
                f5 = f7;
                sf2Var = sf2Var;
                z4 = false;
                b2 = j2;
                f6 = 1.0f;
            }
            d53 d53Var3 = d53Var2;
            gy gyVar5 = gyVar3;
            rx0 rx0Var4 = rx0Var3;
            eb0 eb0Var13 = eb0Var10;
            eb0 eb0Var14 = eb0Var12;
            eb0 eb0Var15 = eb0Var11;
            sf2 sf2Var5 = sf2Var;
            eb0 eb0Var16 = eb0Var9;
            float f8 = f5;
            boolean z5 = z4;
            boolean z6 = true;
            ih1Var2.q(z5);
            ih1Var2.q(true);
            ih1Var2.d0(-1154009591);
            ArrayList o0 = v70.o0(F0, 7);
            int size = o0.size();
            int i6 = 0;
            while (i6 < size) {
                int i7 = i6 + 1;
                List list2 = (List) o0.get(i6);
                d53 d53Var4 = d53Var3;
                float f9 = 1.0f;
                g53 d3 = th4.d(d53Var4, 1.0f);
                gy gyVar6 = gyVar5;
                rx0 rx0Var5 = rx0Var4;
                u44 a4 = t44.a(rx0Var5, gyVar6, ih1Var2, 0);
                int hashCode3 = Long.hashCode(ih1Var2.T);
                to3 l4 = ih1Var2.l();
                g53 U4 = w70.U(ih1Var2, d3);
                sb0.d.getClass();
                ih1Var2.g0();
                if (ih1Var2.S) {
                    sf2Var2 = sf2Var5;
                    ih1Var2.k(sf2Var2);
                } else {
                    sf2Var2 = sf2Var5;
                    ih1Var2.p0();
                }
                eb0 eb0Var17 = eb0Var16;
                lo4.d(eb0Var17, ih1Var2, a4);
                eb0 eb0Var18 = eb0Var13;
                lo4.d(eb0Var18, ih1Var2, l4);
                eb0 eb0Var19 = eb0Var15;
                ru3.u(hashCode3, ih1Var2, eb0Var19, ih1Var2);
                eb0 eb0Var20 = eb0Var14;
                lo4.d(eb0Var20, ih1Var2, U4);
                ih1Var2.d0(269413171);
                Iterator it2 = b33.g0(0, 7).iterator();
                while (true) {
                    v82 v82Var = (v82) it2;
                    if (v82Var.q) {
                        int nextInt = v82Var.nextInt();
                        int intValue = ((Number) ((nextInt < 0 || nextInt >= list2.size()) ? 0 : list2.get(nextInt))).intValue();
                        boolean z7 = intValue == zonedDateTime.getDayOfMonth() ? z6 : false;
                        ArrayList arrayList3 = o0;
                        wl2 wl2Var = new wl2(f9, z6);
                        i33 c3 = wz.c(g70.t, false);
                        int i8 = size;
                        List list3 = list2;
                        int hashCode4 = Long.hashCode(ih1Var2.T);
                        to3 l5 = ih1Var2.l();
                        g53 U5 = w70.U(ih1Var2, wl2Var);
                        sb0.d.getClass();
                        ih1Var2.g0();
                        if (ih1Var2.S) {
                            ih1Var2.k(sf2Var2);
                        } else {
                            ih1Var2.p0();
                        }
                        lo4.d(eb0Var17, ih1Var2, c3);
                        lo4.d(eb0Var18, ih1Var2, l5);
                        ru3.u(hashCode4, ih1Var2, eb0Var19, ih1Var2);
                        lo4.d(eb0Var20, ih1Var2, U5);
                        if (z7) {
                            ih1Var2.d0(-388374933);
                            z2 = false;
                            wz.a(b33.p(th4.k(d53Var4, y), g, q44.a), ih1Var2, 0);
                        } else {
                            z2 = false;
                            ih1Var2.d0(845341432);
                        }
                        ih1Var2.q(z2);
                        if (intValue > 0) {
                            ih1Var2.d0(845422962);
                            float f10 = f8;
                            rx0Var = rx0Var5;
                            f2 = f10;
                            gyVar = gyVar6;
                            eb0Var = eb0Var20;
                            eb0Var2 = eb0Var18;
                            eb0Var3 = eb0Var19;
                            sf2Var3 = sf2Var2;
                            i3 = i8;
                            list = list3;
                            ih1 ih1Var3 = ih1Var2;
                            arrayList = arrayList3;
                            d53Var = d53Var4;
                            eb0Var4 = eb0Var17;
                            c2 = 7;
                            f3 = 1.0f;
                            nv4.b(String.valueOf(intValue), null, z7 ? b80.d : b80.l, 0L, 0L, new vs4(3), 0L, 0, false, 0, 0, zl5.b(iw4.a(uo.l, 0L, 0L, z7 ? qe1.v : qe1.t, null, 0L, null, 0L, null, 0, 16777211), f10), ih1Var3, 0, 0, 130042);
                            ih1Var2 = ih1Var3;
                            ih1Var2.q(false);
                        } else {
                            d53Var = d53Var4;
                            gyVar = gyVar6;
                            rx0Var = rx0Var5;
                            eb0Var = eb0Var20;
                            eb0Var2 = eb0Var18;
                            eb0Var3 = eb0Var19;
                            sf2Var3 = sf2Var2;
                            eb0Var4 = eb0Var17;
                            arrayList = arrayList3;
                            list = list3;
                            i3 = i8;
                            f2 = f8;
                            c2 = 7;
                            f3 = 1.0f;
                            ih1Var2.d0(845885048);
                            ih1Var2.q(false);
                        }
                        ih1Var2.q(true);
                        o0 = arrayList;
                        z6 = true;
                        d53Var4 = d53Var;
                        eb0Var17 = eb0Var4;
                        size = i3;
                        gyVar6 = gyVar;
                        list2 = list;
                        f8 = f2;
                        eb0Var20 = eb0Var;
                        eb0Var19 = eb0Var3;
                        eb0Var18 = eb0Var2;
                        rx0Var5 = rx0Var;
                        sf2Var2 = sf2Var3;
                        f9 = f3;
                    }
                }
                d53 d53Var5 = d53Var4;
                gyVar5 = gyVar6;
                eb0Var14 = eb0Var20;
                eb0Var13 = eb0Var18;
                eb0Var15 = eb0Var19;
                eb0Var16 = eb0Var17;
                boolean z8 = z6;
                ih1Var2.q(false);
                ih1Var2.q(z8);
                z6 = z8;
                i6 = i7;
                d53Var3 = d53Var5;
                rx0Var4 = rx0Var5;
                sf2Var5 = sf2Var2;
            }
            ih1Var2.q(false);
            ih1Var2.q(z6);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new y(zonedDateTime, i2, (byte) 5);
        }
    }

    public static final void B(String str, ih1 ih1Var, int i2) {
        int i3;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-574380788);
        if ((i2 & 6) == 0) {
            i3 = i2 | (ih1Var2.f(str) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if (ih1Var2.U(i3 & 1, (i3 & 3) != 2)) {
            g53 C2 = u42.C(th4.c, 16.0f);
            y80 a2 = w80.a(new np(4.0f, true, new kp((byte) 0)), g70.B, ih1Var2, 6);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, C2);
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
            lo4.d(c53.r, ih1Var2, U2);
            nv4.b(ho4.d(2131755270, ih1Var2), null, A, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var, 384, 0, 131066);
            if (str == null || ko4.C(str)) {
                ih1Var.d0(955914453);
                nv4.b(ho4.d(2131755221, ih1Var), null, b80.b(0.6f, ((b80) ih1Var.j(vd0.a)).a), 0L, 0L, null, 0L, 0, false, 0, 0, uo.h, ih1Var, 0, 0, 131066);
                ih1Var2 = ih1Var;
                ih1Var2.q(false);
            } else {
                ih1Var.d0(956141621);
                nv4.b(str, null, 0L, 0L, 0L, null, 0L, 2, false, 0, 0, uo.h, ih1Var, i3 & 14, 384, 126974);
                ih1Var2 = ih1Var;
                ih1Var2.q(false);
            }
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new dg0((Object) str, i2, (byte) 2);
        }
    }

    public static final void C(final zb3 zb3Var, final boolean z2, final x33 x33Var, ih1 ih1Var, final int i2) {
        int i3;
        ih1 ih1Var2;
        ih1Var.e0(6683081);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.h(zb3Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.g(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.f(x33Var) ? 256 : 128;
        }
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            ih1Var2 = ih1Var;
            ux5.a(th4.c, null, d7.I(1365821875, new qg1() { // from class: cr1
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    e00 e00Var = (e00) obj;
                    ih1 ih1Var3 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    e00Var.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= ih1Var3.f(e00Var) ? 4 : 2;
                    }
                    if (ih1Var3.U(intValue & 1, (intValue & 19) != 18)) {
                        int a2 = ey0.a(e00Var.b(), ps1.H);
                        zb3 zb3Var2 = zb3.this;
                        boolean z3 = z2;
                        x33 x33Var2 = x33Var;
                        if (a2 < 0) {
                            ih1Var3.d0(-1705162370);
                            ps1.D(zb3Var2, z3, x33Var2, ey0.a(e00Var.c(), e00Var.b() * 3.0f) >= 0, ih1Var3, 0);
                            ih1Var3.q(false);
                        } else if (ey0.a(e00Var.c(), e00Var.b() * 1.5f) >= 0) {
                            ih1Var3.d0(-1705158382);
                            ps1.F(zb3Var2, z3, x33Var2, e00Var.c(), e00Var.b(), ih1Var3, 0);
                            ih1Var3.q(false);
                        } else {
                            ih1Var3.d0(-1705155713);
                            ps1.E(zb3Var2, z3, x33Var2, ih1Var3, 0);
                            ih1Var3.q(false);
                        }
                    } else {
                        ih1Var3.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var2, 3078, 6);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: dr1
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z2 = e44.Z(i2 | 1);
                    ps1.C(zb3.this, z2, x33Var, (ih1) obj, Z2);
                    return t45.a;
                }
            };
        }
    }

    public static final void D(final zb3 zb3Var, final boolean z2, final x33 x33Var, final boolean z3, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        boolean z4;
        x33 x33Var2;
        boolean z5;
        zb3 zb3Var2;
        ih1Var.e0(-843490978);
        int i3 = (ih1Var.h(zb3Var) ? 4 : 2) | i2 | (ih1Var.g(z2) ? 32 : 16) | (ih1Var.f(x33Var) ? 256 : 128) | (ih1Var.g(z3) ? 2048 : 1024);
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            final long b2 = b80.b(0.6f, ((b80) ih1Var.j(vd0.a)).a);
            c81 c81Var = th4.c;
            qg1 qg1Var = new qg1() { // from class: or1
                @Override // defpackage.qg1
                public final Object e(Object obj, Object obj2, Object obj3) {
                    e00 e00Var = (e00) obj;
                    ih1 ih1Var3 = (ih1) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    e00Var.getClass();
                    if ((intValue & 6) == 0) {
                        intValue |= ih1Var3.f(e00Var) ? 4 : 2;
                    }
                    if (ih1Var3.U(intValue & 1, (intValue & 19) != 18)) {
                        float f2 = ((ey0) b33.v(new ey0(e00Var.b() - (ps1.I * 2.0f)), new ey0(ps1.E))).o;
                        float f3 = ((ey0) b33.v(new ey0((e00Var.b() - f2) / 2.0f), new ey0(0.0f))).o;
                        float T2 = ps1.T(e00Var.c(), e00Var.b(), f3);
                        c81 c81Var2 = th4.c;
                        boolean z6 = z3;
                        g53 G2 = u42.G(c81Var2, f3, 0.0f, z6 ? ps1.F : 0.0f, 0.0f, 10);
                        u44 a2 = t44.a(new np(z6 ? ps1.G : 0.0f, true, new kp((byte) 0)), g70.z, ih1Var3, 48);
                        int hashCode = Long.hashCode(ih1Var3.T);
                        to3 l2 = ih1Var3.l();
                        g53 U2 = w70.U(ih1Var3, G2);
                        sb0.d.getClass();
                        ih1Var3.g0();
                        if (ih1Var3.S) {
                            ih1Var3.k(gl2.g0);
                        } else {
                            ih1Var3.p0();
                        }
                        lo4.d(c53.t, ih1Var3, a2);
                        lo4.d(c53.s, ih1Var3, l2);
                        lo4.d(c53.u, ih1Var3, Integer.valueOf(hashCode));
                        lo4.c(ih1Var3);
                        lo4.d(c53.r, ih1Var3, U2);
                        final zb3 zb3Var3 = zb3Var;
                        Bitmap bitmap = zb3Var3 != null ? zb3Var3.e : null;
                        ih1 ih1Var4 = ih1Var3;
                        final long j2 = b2;
                        ps1.c(bitmap, f2, j2, T2, ih1Var4, 0);
                        final boolean z7 = z2;
                        if (z6 || !z7 || zb3Var3 == null) {
                            ih1Var4.d0(1409959023);
                            zl5.a(th4.b(new wl2(1.0f, true), 1.0f), null, d7.I(812318300, new pg1() { // from class: ur1
                                @Override // defpackage.pg1
                                public final Object f(Object obj4, Object obj5) {
                                    ih1 ih1Var5 = (ih1) obj4;
                                    int intValue2 = ((Integer) obj5).intValue();
                                    if (ih1Var5.U(intValue2 & 1, (intValue2 & 3) != 2)) {
                                        c81 c81Var3 = th4.c;
                                        i33 c2 = wz.c(g70.s, false);
                                        int hashCode2 = Long.hashCode(ih1Var5.T);
                                        to3 l3 = ih1Var5.l();
                                        g53 U3 = w70.U(ih1Var5, c81Var3);
                                        sb0.d.getClass();
                                        ih1Var5.g0();
                                        if (ih1Var5.S) {
                                            ih1Var5.k(gl2.g0);
                                        } else {
                                            ih1Var5.p0();
                                        }
                                        lo4.d(c53.t, ih1Var5, c2);
                                        lo4.d(c53.s, ih1Var5, l3);
                                        lo4.d(c53.u, ih1Var5, Integer.valueOf(hashCode2));
                                        lo4.c(ih1Var5);
                                        lo4.d(c53.r, ih1Var5, U3);
                                        ps1.G(zb3.this, z7, j2, null, ih1Var5, 0);
                                        ih1Var5.q(true);
                                    } else {
                                        ih1Var5.X();
                                    }
                                    return t45.a;
                                }
                            }, ih1Var4), ih1Var4, 384, 2);
                            ih1Var4 = ih1Var4;
                            ih1Var4.q(false);
                        } else {
                            ih1Var4.d0(1409799187);
                            ik4.a(ih1Var4, new wl2(1.0f, true));
                            ih1Var4.q(false);
                        }
                        if (!z7 || zb3Var3 == null) {
                            ih1Var4.d0(1410977962);
                            ih1Var4.q(false);
                        } else {
                            ih1Var4.d0(1410297574);
                            x33 x33Var3 = x33Var;
                            if (z6) {
                                ih1Var4.d0(1410305510);
                                ps1.O(zb3Var3, x33Var3, null, ih1Var4, 0);
                                ih1Var4.q(false);
                            } else {
                                ih1Var4.d0(1410395162);
                                b33.a(qc0.n.a(pk2.o), d7.I(1664939470, new tr1(zb3Var3, x33Var3), ih1Var4), ih1Var4, 56);
                                ih1Var4.q(false);
                            }
                            ih1Var4.q(false);
                        }
                        ih1Var4.q(true);
                    } else {
                        ih1Var3.X();
                    }
                    return t45.a;
                }
            };
            zb3Var2 = zb3Var;
            z5 = z2;
            x33Var2 = x33Var;
            ih1Var2 = ih1Var;
            z4 = z3;
            ux5.a(c81Var, null, d7.I(-1114460620, qg1Var, ih1Var2), ih1Var2, 3078, 6);
        } else {
            ih1Var2 = ih1Var;
            z4 = z3;
            x33Var2 = x33Var;
            z5 = z2;
            zb3Var2 = zb3Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new pr1(zb3Var2, z5, x33Var2, z4, i2);
        }
    }

    public static final void E(final zb3 zb3Var, final boolean z2, final x33 x33Var, ih1 ih1Var, final int i2) {
        ey3 ey3Var;
        pg1 pg1Var;
        long j2;
        ih1 ih1Var2 = ih1Var;
        eb0 eb0Var = c53.r;
        eb0 eb0Var2 = c53.u;
        eb0 eb0Var3 = c53.s;
        eb0 eb0Var4 = c53.t;
        fy fyVar = g70.C;
        ih1Var2.e0(-1236126967);
        int i3 = i2 | (ih1Var2.h(zb3Var) ? 4 : 2) | (ih1Var2.g(z2) ? 32 : 16) | (ih1Var2.f(x33Var) ? 256 : 128);
        if (ih1Var2.U(i3 & 1, (i3 & 147) != 146)) {
            long b2 = b80.b(0.6f, ((b80) ih1Var2.j(vd0.a)).a);
            sf2 sf2Var = gl2.g0;
            float f2 = M;
            if (!z2 || zb3Var == null) {
                ih1Var2.d0(-408671469);
                g53 C2 = u42.C(th4.c, f2);
                y80 a2 = w80.a(new np(10.0f, false, new jp((byte) 0)), fyVar, ih1Var2, 54);
                int hashCode = Long.hashCode(ih1Var2.T);
                to3 l2 = ih1Var2.l();
                g53 U2 = w70.U(ih1Var2, C2);
                sb0.d.getClass();
                ih1Var2.g0();
                if (ih1Var2.S) {
                    ih1Var2.k(sf2Var);
                } else {
                    ih1Var2.p0();
                }
                lo4.d(eb0Var4, ih1Var2, a2);
                lo4.d(eb0Var3, ih1Var2, l2);
                ru3.u(hashCode, ih1Var2, eb0Var2, ih1Var2);
                lo4.d(eb0Var, ih1Var2, U2);
                c(null, E, b2, X, ih1Var, 3126);
                G(zb3Var, z2, b2, null, ih1Var, i3 & 126);
                ih1Var.q(true);
                ih1Var.q(false);
                ey3Var = ih1Var.u();
                if (ey3Var != null) {
                    final byte b3 = 0;
                    pg1Var = new pg1(zb3Var, z2, x33Var, i2, b3) { // from class: rr1
                        public final /* synthetic */ byte o;
                        public final /* synthetic */ zb3 p;
                        public final /* synthetic */ boolean q;
                        public final /* synthetic */ x33 r;

                        {
                            this.o = b3;
                        }

                        @Override // defpackage.pg1
                        public final Object f(Object obj, Object obj2) {
                            byte b4 = this.o;
                            t45 t45Var = t45.a;
                            x33 x33Var2 = this.r;
                            boolean z3 = this.q;
                            zb3 zb3Var2 = this.p;
                            ih1 ih1Var3 = (ih1) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case u42.s /* 0 */:
                                    ps1.E(zb3Var2, z3, x33Var2, ih1Var3, e44.Z(1));
                                    break;
                                default:
                                    ps1.E(zb3Var2, z3, x33Var2, ih1Var3, e44.Z(1));
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    ey3Var.d = pg1Var;
                }
                return;
            }
            ih1Var2.d0(-408296679);
            ih1Var2.q(false);
            g53 D2 = u42.D(th4.c, N, f2);
            y80 a3 = w80.a(x92.f, fyVar, ih1Var2, 54);
            int hashCode2 = Long.hashCode(ih1Var2.T);
            to3 l3 = ih1Var2.l();
            g53 U3 = w70.U(ih1Var2, D2);
            sb0.d.getClass();
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var4, ih1Var2, a3);
            lo4.d(eb0Var3, ih1Var2, l3);
            ru3.u(hashCode2, ih1Var2, eb0Var2, ih1Var2);
            lo4.d(eb0Var, ih1Var2, U3);
            y80 a4 = w80.a(x92.b, fyVar, ih1Var2, 48);
            int hashCode3 = Long.hashCode(ih1Var2.T);
            to3 l4 = ih1Var2.l();
            g53 U4 = w70.U(ih1Var2, d53.a);
            ih1Var2.g0();
            if (ih1Var2.S) {
                ih1Var2.k(sf2Var);
            } else {
                ih1Var2.p0();
            }
            lo4.d(eb0Var4, ih1Var2, a4);
            lo4.d(eb0Var3, ih1Var2, l4);
            ru3.u(hashCode3, ih1Var2, eb0Var2, ih1Var2);
            lo4.d(eb0Var, ih1Var2, U4);
            nv4.b(zb3Var.a, null, 0L, 0L, 0L, null, 0L, 2, false, 1, 0, iw4.a(uo.h, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var2, 0, 24960, 110590);
            String str = zb3Var.b;
            if (str == null) {
                ih1Var2.d0(-787510599);
                ih1Var2.q(false);
                j2 = b2;
            } else {
                ih1Var2.d0(-787510598);
                j2 = b2;
                nv4.b(str, null, j2, 0L, 0L, null, 0L, 2, false, 1, 0, uo.k, ih1Var2, 0, 24960, 110586);
                ih1Var2.q(false);
            }
            ih1Var2.q(true);
            int i4 = ((i3 >> 3) & 112) | (i3 & 14);
            ih1Var2 = ih1Var2;
            h(zb3Var, x33Var, j2, u42.E(th4.d(new wl2(1.0f, true), 1.0f), 0.0f, 6.0f, 1), ih1Var2, i4);
            O(zb3Var, x33Var, null, ih1Var2, i4);
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3Var = ih1Var2.u();
        if (ey3Var != null) {
            final byte b4 = 1;
            pg1Var = new pg1(zb3Var, z2, x33Var, i2, b4) { // from class: rr1
                public final /* synthetic */ byte o;
                public final /* synthetic */ zb3 p;
                public final /* synthetic */ boolean q;
                public final /* synthetic */ x33 r;

                {
                    this.o = b4;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    byte b42 = this.o;
                    t45 t45Var = t45.a;
                    x33 x33Var2 = this.r;
                    boolean z3 = this.q;
                    zb3 zb3Var2 = this.p;
                    ih1 ih1Var3 = (ih1) obj;
                    ((Integer) obj2).getClass();
                    switch (b42) {
                        case u42.s /* 0 */:
                            ps1.E(zb3Var2, z3, x33Var2, ih1Var3, e44.Z(1));
                            break;
                        default:
                            ps1.E(zb3Var2, z3, x33Var2, ih1Var3, e44.Z(1));
                            break;
                    }
                    return t45Var;
                }
            };
            ey3Var.d = pg1Var;
        }
    }

    public static final void F(final zb3 zb3Var, final boolean z2, final x33 x33Var, final float f2, final float f3, ih1 ih1Var, final int i2) {
        sf2 sf2Var;
        boolean z3;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-1081163969);
        int i3 = i2 | (ih1Var2.h(zb3Var) ? 4 : 2) | (ih1Var2.g(z2) ? 32 : 16) | (ih1Var2.f(x33Var) ? 256 : 128) | (ih1Var2.c(f2) ? 2048 : 1024) | (ih1Var2.c(f3) ? 16384 : 8192);
        if (ih1Var2.U(i3 & 1, (i3 & 9363) != 9362)) {
            t11 t11Var = vd0.a;
            long b2 = b80.b(0.6f, ((b80) ih1Var2.j(t11Var)).a);
            c81 c81Var = th4.c;
            float f4 = J;
            g53 C2 = u42.C(c81Var, f4);
            kp kpVar = new kp((byte) 0);
            float f5 = K;
            u44 a2 = t44.a(new np(f5, true, kpVar), g70.z, ih1Var2, 54);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, C2);
            sb0.d.getClass();
            ih1Var2.g0();
            boolean z4 = ih1Var2.S;
            sf2 sf2Var2 = gl2.g0;
            if (z4) {
                ih1Var2.k(sf2Var2);
            } else {
                ih1Var2.p0();
            }
            eb0 eb0Var = c53.t;
            lo4.d(eb0Var, ih1Var2, a2);
            eb0 eb0Var2 = c53.s;
            lo4.d(eb0Var2, ih1Var2, l2);
            Integer valueOf = Integer.valueOf(hashCode);
            eb0 eb0Var3 = c53.u;
            lo4.d(eb0Var3, ih1Var2, valueOf);
            lo4.c(ih1Var2);
            eb0 eb0Var4 = c53.r;
            lo4.d(eb0Var4, ih1Var2, U2);
            float f6 = 2.0f * f4;
            c(zb3Var != null ? zb3Var.e : null, ((ey0) b33.v((ey0) or4.J(new ey0(f3 - f6), new ey0(((f2 - f6) - f5) - ((T * (aq.u0(new Object[]{zb3Var != null ? zb3Var.k : null, zb3Var != null ? zb3Var.l : null}).size() + 3)) + U))), new ey0(E))).o, b2, T(f2, f3, f4), ih1Var, 0);
            g53 b3 = th4.b(new wl2(1.0f, true), 1.0f);
            g70 g70Var = x92.f;
            fy fyVar = g70.B;
            y80 a3 = w80.a(g70Var, fyVar, ih1Var, 6);
            int hashCode2 = Long.hashCode(ih1Var.T);
            to3 l3 = ih1Var.l();
            g53 U3 = w70.U(ih1Var, b3);
            ih1Var.g0();
            if (ih1Var.S) {
                sf2Var = sf2Var2;
                ih1Var.k(sf2Var);
            } else {
                sf2Var = sf2Var2;
                ih1Var.p0();
            }
            lo4.d(eb0Var, ih1Var, a3);
            lo4.d(eb0Var2, ih1Var, l3);
            ru3.u(hashCode2, ih1Var, eb0Var3, ih1Var);
            lo4.d(eb0Var4, ih1Var, U3);
            ih1Var.d0(-1405361829);
            if (!z2 || zb3Var == null) {
                ih1Var.d0(-1405362171);
                i33 c2 = wz.c(g70.s, false);
                int hashCode3 = Long.hashCode(ih1Var.T);
                to3 l4 = ih1Var.l();
                g53 U4 = w70.U(ih1Var, c81Var);
                ih1Var.g0();
                if (ih1Var.S) {
                    ih1Var.k(sf2Var);
                } else {
                    ih1Var.p0();
                }
                lo4.d(eb0Var, ih1Var, c2);
                lo4.d(eb0Var2, ih1Var, l4);
                ru3.u(hashCode3, ih1Var, eb0Var3, ih1Var);
                lo4.d(eb0Var4, ih1Var, U4);
                G(zb3Var, z2, b2, null, ih1Var, i3 & 126);
                ih1Var2 = ih1Var;
                ge.n(ih1Var2, true, false, false);
            } else {
                ih1Var.d0(-1405154595);
                ih1Var.q(false);
                y80 a4 = w80.a(new np(L, true, new kp((byte) 0)), fyVar, ih1Var, 6);
                int hashCode4 = Long.hashCode(ih1Var.T);
                to3 l5 = ih1Var.l();
                g53 U5 = w70.U(ih1Var, d53.a);
                ih1Var.g0();
                if (ih1Var.S) {
                    ih1Var.k(sf2Var);
                } else {
                    ih1Var.p0();
                }
                lo4.d(eb0Var, ih1Var, a4);
                lo4.d(eb0Var2, ih1Var, l5);
                ru3.u(hashCode4, ih1Var, eb0Var3, ih1Var);
                lo4.d(eb0Var4, ih1Var, U5);
                nv4.b(zb3Var.a, null, 0L, 0L, 0L, null, 0L, 2, false, 1, 0, uo.e, ih1Var, 0, 24960, 110590);
                ih1Var2 = ih1Var;
                String str = zb3Var.b;
                if (str == null) {
                    ih1Var2.d0(-197299772);
                    ih1Var2.q(false);
                } else {
                    ih1Var2.d0(-197299771);
                    nv4.b(str, null, b80.b(0.88f, ((b80) ih1Var2.j(t11Var)).a), 0L, 0L, null, 0L, 2, false, 1, 0, uo.h, ih1Var2, 0, 24960, 110586);
                    ih1Var2.q(false);
                }
                ih1Var2.q(true);
                if (zb3Var.f > 0) {
                    ih1Var2.d0(647437940);
                    K(zb3Var, x33Var, b80.b(0.88f, ((b80) ih1Var2.j(t11Var)).a), ih1Var2, ((i3 >> 3) & 112) | (i3 & 14));
                    z3 = false;
                } else {
                    z3 = false;
                    ih1Var2.d0(-1404184419);
                }
                ih1Var2.q(z3);
                q(zb3Var, x33Var, b2, ih1Var2, (i3 & 14) | ((i3 >> 3) & 112));
                ih1Var2.q(z3);
            }
            ih1Var2.q(true);
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new pg1(z2, x33Var, f2, f3, i2) { // from class: mr1
                public final /* synthetic */ boolean p;
                public final /* synthetic */ x33 q;
                public final /* synthetic */ float r;
                public final /* synthetic */ float s;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z2 = e44.Z(1);
                    ps1.F(zb3.this, this.p, this.q, this.r, this.s, (ih1) obj, Z2);
                    return t45.a;
                }
            };
        }
    }

    public static final void G(zb3 zb3Var, boolean z2, long j2, g53 g53Var, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        g53 g53Var2;
        d53 d53Var;
        ih1Var.e0(567238178);
        int i3 = i2 | (ih1Var.h(zb3Var) ? 4 : 2) | (ih1Var.g(z2) ? 32 : 16) | (ih1Var.e(j2) ? 256 : 128) | 3072;
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            y80 a2 = w80.a(new np(2.0f, true, new kp((byte) 0)), g70.B, ih1Var, 6);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            d53 d53Var2 = d53.a;
            g53 U2 = w70.U(ih1Var, d53Var2);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, a2);
            lo4.d(c53.s, ih1Var, l2);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U2);
            if (z2) {
                d53Var = d53Var2;
                if (zb3Var == null) {
                    ih1Var.d0(539669041);
                    nv4.b(ho4.d(2131755223, ih1Var), null, j2, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var, i3 & 896, 0, 131066);
                    ih1Var2 = ih1Var;
                    ih1Var2.q(false);
                } else {
                    ih1Var.d0(539863473);
                    nv4.b(zb3Var.a, null, 0L, 0L, 0L, null, 0L, 2, false, 1, 0, uo.e, ih1Var, 0, 24960, 110590);
                    ih1Var2 = ih1Var;
                    String str = zb3Var.b;
                    if (str == null) {
                        ih1Var2.d0(540003344);
                        ih1Var2.q(false);
                    } else {
                        ih1Var2.d0(540003345);
                        nv4.b(str, null, j2, 0L, 0L, null, 0L, 2, false, 1, 0, uo.h, ih1Var, i3 & 896, 24960, 110586);
                        ih1Var2 = ih1Var;
                        ih1Var2.q(false);
                    }
                    ih1Var2.q(false);
                }
            } else {
                ih1Var.d0(539326553);
                d53Var = d53Var2;
                nv4.b(ho4.d(2131755271, ih1Var), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var, 0, 0, 131070);
                nv4.b(ho4.d(2131755222, ih1Var), null, j2, 0L, 0L, null, 0L, 0, false, 0, 0, uo.j, ih1Var, i3 & 896, 0, 131066);
                ih1Var2 = ih1Var;
                ih1Var2.q(false);
            }
            ih1Var2.q(true);
            g53Var2 = d53Var;
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
            g53Var2 = g53Var;
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new pb(zb3Var, z2, j2, g53Var2, i2);
        }
    }

    public static final void H(List list, ih1 ih1Var, int i2) {
        boolean z2;
        boolean z3;
        eb0 eb0Var = c53.r;
        eb0 eb0Var2 = c53.u;
        eb0 eb0Var3 = c53.s;
        eb0 eb0Var4 = c53.t;
        ih1Var.e0(-261427651);
        int i3 = (ih1Var.f(list) ? 4 : 2) | i2;
        boolean z4 = true;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            c81 c81Var = th4.c;
            kp kpVar = new kp((byte) 0);
            float f2 = D;
            u44 a2 = t44.a(new np(f2, true, kpVar), g70.y, ih1Var, 6);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, c81Var);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z5 = ih1Var.S;
            sf2 sf2Var = gl2.g0;
            if (z5) {
                ih1Var.k(sf2Var);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var4, ih1Var, a2);
            lo4.d(eb0Var3, ih1Var, l2);
            lo4.d(eb0Var2, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(eb0Var, ih1Var, U2);
            int size = list.size();
            float f3 = 1.0f;
            if (size == 1) {
                z2 = true;
                ih1Var.d0(-310805381);
                Q((String) list.get(0), th4.b(new wl2(1.0f, true), 1.0f), ih1Var, 0);
                ih1Var.q(false);
            } else if (size != 2) {
                ih1Var.d0(-1044851115);
                if (list.size() == 3) {
                    ih1Var.d0(-310798725);
                    z3 = false;
                    Q((String) list.get(0), th4.b(new wl2(1.0f, true), 1.0f), ih1Var, 0);
                } else {
                    z3 = false;
                    ih1Var.d0(-1044770143);
                }
                ih1Var.q(z3);
                ArrayList o0 = v70.o0(list.size() == 3 ? v70.r0(list, 1) : list, 2);
                int size2 = o0.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj = o0.get(i4);
                    int i5 = i4 + 1;
                    List list2 = (List) obj;
                    g53 b2 = th4.b(new wl2(f3, z4), f3);
                    ArrayList arrayList = o0;
                    int i6 = size2;
                    y80 a3 = w80.a(new np(f2, z4, new kp((byte) 0)), g70.B, ih1Var, 6);
                    int hashCode2 = Long.hashCode(ih1Var.T);
                    to3 l3 = ih1Var.l();
                    g53 U3 = w70.U(ih1Var, b2);
                    sb0.d.getClass();
                    ih1Var.g0();
                    if (ih1Var.S) {
                        ih1Var.k(sf2Var);
                    } else {
                        ih1Var.p0();
                    }
                    lo4.d(eb0Var4, ih1Var, a3);
                    lo4.d(eb0Var3, ih1Var, l3);
                    lo4.d(eb0Var2, ih1Var, Integer.valueOf(hashCode2));
                    lo4.c(ih1Var);
                    lo4.d(eb0Var, ih1Var, U3);
                    ih1Var.d0(-1114035288);
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        Q((String) it.next(), th4.d(new wl2(1.0f, true), 1.0f), ih1Var, 0);
                    }
                    ih1Var.q(false);
                    ih1Var.q(true);
                    i4 = i5;
                    z4 = true;
                    o0 = arrayList;
                    size2 = i6;
                    f3 = 1.0f;
                }
                ih1Var.q(false);
                z2 = true;
            } else {
                ih1Var.d0(-1044949695);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Q((String) it2.next(), th4.b(new wl2(1.0f, true), 1.0f), ih1Var, 0);
                }
                z2 = true;
                ih1Var.q(false);
            }
            ih1Var.q(z2);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new iz4(list, i2, (byte) 4);
        }
    }

    public static final void I(lc5 lc5Var, ih1 ih1Var, int i2) {
        boolean z2;
        int i3;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-886619500);
        int i4 = i2 | (ih1Var2.f(lc5Var) ? 4 : 2);
        if (!ih1Var2.U(i4 & 1, (i4 & 3) != 2)) {
            ih1Var2.X();
        } else if (lc5Var.a().isEmpty()) {
            ih1Var2.d0(-1637811752);
            g53 C2 = u42.C(th4.c, 16.0f);
            y80 a2 = w80.a(new np(4.0f, true, new kp((byte) 0)), g70.B, ih1Var2, 6);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, C2);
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
            lo4.d(c53.r, ih1Var2, U2);
            nv4.b(ho4.d(2131755272, ih1Var2), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var, 0, 0, 131070);
            nv4.b(ho4.d(2131755225, ih1Var), null, b80.b(0.6f, ((b80) ih1Var.j(vd0.a)).a), 0L, 0L, null, 0L, 0, false, 0, 0, uo.h, ih1Var, 0, 0, 131066);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
            ih1Var2.q(false);
        } else if (lc5Var.b()) {
            ih1Var2.d0(768010604);
            if (ih1Var2.j(c) == null) {
                ih1Var2.d0(-1637791385);
                Object P2 = ih1Var2.P();
                g70 g70Var = yb0.a;
                if (P2 == g70Var) {
                    P2 = ru3.f(-1, ih1Var2);
                }
                qm3 qm3Var = (qm3) P2;
                Object P3 = ih1Var2.P();
                if (P3 == g70Var) {
                    P3 = new hl(qm3Var, (byte) 3);
                    ih1Var2.m0(P3);
                }
                b33.j(t45.a, null, (bg1) P3, ih1Var2, 390);
                i3 = qm3Var.h();
                if (i3 < 0) {
                    i3 = 0;
                }
                z2 = false;
                ih1Var2.q(false);
            } else {
                z2 = false;
                ih1Var2.d0(768098859);
                ih1Var2.q(false);
                i3 = 0;
            }
            Q((String) lc5Var.a().get(i3 % lc5Var.a().size()), th4.c, ih1Var2, 48);
            ih1Var2.q(z2);
        } else {
            ih1Var2.d0(-1637786809);
            H(v70.K0(lc5Var.a(), 4), ih1Var2, 0);
            ih1Var2.q(false);
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new pw2(lc5Var, i2, (byte) 8);
        }
    }

    public static final void J(zb3 zb3Var, x33 x33Var, float f2, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        ih1Var.e0(-758834564);
        int i3 = (ih1Var.h(zb3Var) ? 4 : 2) | i2 | (ih1Var.f(x33Var) ? 32 : 16);
        byte b2 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            ih1Var2 = ih1Var;
            cr4.a(Boolean.valueOf(zb3Var.d), null, d7.I(418168795, new zt0(f2, x33Var, b2), ih1Var), ih1Var2, 384, 2);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new vr1(zb3Var, x33Var, f2, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void K(defpackage.zb3 r23, defpackage.x33 r24, long r25, defpackage.ih1 r27, int r28) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps1.K(zb3, x33, long, ih1, int):void");
    }

    public static final void L(bk bkVar, s32 s32Var, float f2, pg1 pg1Var, ih1 ih1Var, int i2) {
        g53 g53Var;
        boolean z2;
        ih1Var.e0(1186177210);
        int i3 = i2 | (ih1Var.f(bkVar) ? 4 : 2) | (ih1Var.f(s32Var) ? 32 : 16) | (ih1Var.c(f2) ? 256 : 128) | (ih1Var.h(pg1Var) ? 2048 : 1024);
        if (ih1Var.U(i3 & 1, (i3 & 1171) != 1170)) {
            Object P2 = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P2 == g70Var) {
                P2 = ux5.x(vy3.e);
                ih1Var.m0(P2);
            }
            w83 w83Var = (w83) P2;
            Object P3 = ih1Var.P();
            if (P3 == g70Var) {
                P3 = ru3.e(ih1Var);
            }
            u73 u73Var = (u73) P3;
            float f3 = k0 + f2;
            d53 d53Var = d53.a;
            g53 m2 = th4.m(d53Var, f3);
            if (pg1Var != null) {
                ih1Var.d0(-1585290140);
                t34 t34Var = new t34(0);
                boolean z3 = ((i3 & 7168) == 2048) | ((i3 & 14) == 4);
                Object P4 = ih1Var.P();
                if (z3 || P4 == g70Var) {
                    P4 = new yl(pg1Var, bkVar, w83Var, (byte) 5);
                    ih1Var.m0(P4);
                }
                g53Var = e44.o(d53Var, u73Var, false, t34Var, (zf1) P4, 12);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-1585155848);
                ih1Var.q(false);
                g53Var = d53Var;
            }
            g53 f4 = m2.f(g53Var);
            boolean z4 = (i3 & 14) == 4;
            Object P5 = ih1Var.P();
            if (z4 || P5 == g70Var) {
                z2 = true;
                P5 = new zl(bkVar, (byte) 1);
                ih1Var.m0(P5);
            } else {
                z2 = true;
            }
            g53 b2 = va4.b(f4, z2, (bg1) P5);
            y80 a2 = w80.a(new np(4.0f, z2, new kp((byte) 0)), g70.C, ih1Var, 54);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, b2);
            sb0.d.getClass();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(c53.t, ih1Var, a2);
            lo4.d(c53.s, ih1Var, l2);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U2);
            Object P6 = ih1Var.P();
            if (P6 == g70Var) {
                P6 = new uc(w83Var, (byte) 28);
                ih1Var.m0(P6);
            }
            rk.a(bkVar, s32Var, o35.O(d7.F(d53Var, (bg1) P6), u73Var), f2, false, ih1Var, (i3 & 126) | ((i3 << 3) & 7168), 16);
            String str = bkVar.b;
            iw4 iw4Var = uo.l;
            Object P7 = ih1Var.P();
            if (P7 == g70Var) {
                P7 = new jq1((byte) 2);
                ih1Var.m0(P7);
            }
            nv4.b(str, va4.a(d53Var, (bg1) P7), 0L, 0L, 0L, null, 0L, 2, false, 1, 0, iw4Var, ih1Var, 0, 24960, 110588);
            ih1Var.q(true);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new am(bkVar, s32Var, f2, pg1Var, i2, (byte) 1);
        }
    }

    public static final void M(final List list, final s32 s32Var, final pg1 pg1Var, ih1 ih1Var, final int i2) {
        List list2;
        s32 s32Var2;
        pg1 pg1Var2;
        ih1Var.e0(621268759);
        int i3 = i2 | (ih1Var.f(list) ? 4 : 2) | (ih1Var.f(s32Var) ? 32 : 16) | (ih1Var.h(pg1Var) ? 256 : 128);
        byte b2 = 1;
        if (!ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            list2 = list;
            s32Var2 = s32Var;
            pg1Var2 = pg1Var;
            ih1Var.X();
        } else {
            if (list.isEmpty()) {
                ih1Var.d0(1203656997);
                g53 C2 = u42.C(th4.c, 16.0f);
                y80 a2 = w80.a(new np(4.0f, true, new kp((byte) 0)), g70.B, ih1Var, 6);
                int hashCode = Long.hashCode(ih1Var.T);
                to3 l2 = ih1Var.l();
                g53 U2 = w70.U(ih1Var, C2);
                sb0.d.getClass();
                ih1Var.g0();
                if (ih1Var.S) {
                    ih1Var.k(gl2.g0);
                } else {
                    ih1Var.p0();
                }
                lo4.d(c53.t, ih1Var, a2);
                lo4.d(c53.s, ih1Var, l2);
                lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                lo4.c(ih1Var);
                lo4.d(c53.r, ih1Var, U2);
                nv4.b(ho4.d(2131755276, ih1Var), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var, 0, 0, 131070);
                nv4.b(ho4.d(2131755242, ih1Var), null, b80.b(0.6f, ((b80) ih1Var.j(vd0.a)).a), 0L, 0L, null, 0L, 0, false, 0, 0, uo.j, ih1Var, 0, 0, 131066);
                ih1Var.q(true);
                ih1Var.q(false);
                ey3 u2 = ih1Var.u();
                if (u2 != null) {
                    final byte b3 = 0;
                    u2.d = new pg1(list, s32Var, pg1Var, i2, b3) { // from class: ar1
                        public final /* synthetic */ byte o;
                        public final /* synthetic */ List p;
                        public final /* synthetic */ s32 q;
                        public final /* synthetic */ pg1 r;

                        {
                            this.o = b3;
                        }

                        @Override // defpackage.pg1
                        public final Object f(Object obj, Object obj2) {
                            byte b4 = this.o;
                            t45 t45Var = t45.a;
                            pg1 pg1Var3 = this.r;
                            s32 s32Var3 = this.q;
                            List list3 = this.p;
                            ih1 ih1Var2 = (ih1) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case u42.s /* 0 */:
                                    ps1.M(list3, s32Var3, pg1Var3, ih1Var2, e44.Z(1));
                                    break;
                                default:
                                    ps1.M(list3, s32Var3, pg1Var3, ih1Var2, e44.Z(1));
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    return;
                }
                return;
            }
            list2 = list;
            s32Var2 = s32Var;
            pg1Var2 = pg1Var;
            ih1Var.d0(1204093291);
            ih1Var.q(false);
            ux5.a(u42.C(th4.c, g0), null, d7.I(-457746815, new hk1(list2, s32Var2, pg1Var2, b2), ih1Var), ih1Var, 3078, 6);
        }
        ey3 u3 = ih1Var.u();
        if (u3 != null) {
            final byte b4 = 1;
            final List list3 = list2;
            final s32 s32Var3 = s32Var2;
            final pg1 pg1Var3 = pg1Var2;
            u3.d = new pg1(list3, s32Var3, pg1Var3, i2, b4) { // from class: ar1
                public final /* synthetic */ byte o;
                public final /* synthetic */ List p;
                public final /* synthetic */ s32 q;
                public final /* synthetic */ pg1 r;

                {
                    this.o = b4;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    byte b42 = this.o;
                    t45 t45Var = t45.a;
                    pg1 pg1Var32 = this.r;
                    s32 s32Var32 = this.q;
                    List list32 = this.p;
                    ih1 ih1Var2 = (ih1) obj;
                    ((Integer) obj2).getClass();
                    switch (b42) {
                        case u42.s /* 0 */:
                            ps1.M(list32, s32Var32, pg1Var32, ih1Var2, e44.Z(1));
                            break;
                        default:
                            ps1.M(list32, s32Var32, pg1Var32, ih1Var2, e44.Z(1));
                            break;
                    }
                    return t45Var;
                }
            };
        }
    }

    public static final void N(final long j2, final long j3, ih1 ih1Var, final int i2) {
        int i3;
        ih1Var.e0(-1652699469);
        if ((i2 & 6) == 0) {
            i3 = i2 | (ih1Var.e(j2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.e(j3) ? 32 : 16;
        }
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            long j4 = j2 / 1000;
            if (j4 < 0) {
                j4 = 0;
            }
            long j5 = j4 / 3600;
            long j6 = (j4 % 3600) / 60;
            long j7 = j4 % 60;
            nv4.b(j5 > 0 ? String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j5), Long.valueOf(j6), Long.valueOf(j7)}, 3)) : String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j6), Long.valueOf(j7)}, 2)), null, j3, 0L, 0L, null, 0L, 0, false, 1, 0, iw4.a(uo.k, 0L, 0L, qe1.u, null, 0L, null, 0L, null, 0, 16777147), ih1Var, (i3 << 3) & 896, 24576, 114682);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: bs1
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    ps1.N(j2, j3, (ih1) obj, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void O(zb3 zb3Var, x33 x33Var, g53 g53Var, ih1 ih1Var, int i2) {
        ih1Var.e0(-681957142);
        int i3 = (ih1Var.h(zb3Var) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? ih1Var.f(x33Var) : ih1Var.h(x33Var) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if (ih1Var.U(i4 & 1, (i4 & 147) != 146)) {
            b33.a(qc0.n.a(pk2.o), d7.I(-570786774, new tr1(x33Var, zb3Var), ih1Var), ih1Var, 56);
            g53Var = d53.a;
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new je0(zb3Var, x33Var, g53Var, i2);
        }
    }

    public static final void P(int i2, ih1 ih1Var, ZonedDateTime zonedDateTime, List list, boolean z2) {
        int i3;
        ih1 ih1Var2;
        ZonedDateTime zonedDateTime2;
        List list2;
        boolean z3;
        ih1Var.e0(-211151227);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? ih1Var.f(list) : ih1Var.h(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.g(z2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.f(zonedDateTime) ? 256 : 128;
        }
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            zonedDateTime2 = zonedDateTime;
            list2 = list;
            z3 = z2;
            ih1Var2 = ih1Var;
            ux5.a(th4.c, null, d7.I(-636886289, new xq1((byte) 0, (Object) ((Configuration) ih1Var.j(e7.a)).getLocales().get(0), (Object) zonedDateTime2, (Object) list2, z3), ih1Var), ih1Var2, 3078, 6);
        } else {
            ih1Var2 = ih1Var;
            zonedDateTime2 = zonedDateTime;
            list2 = list;
            z3 = z2;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new c30(list2, z3, zonedDateTime2, i2);
        }
    }

    public static final void Q(final String str, final g53 g53Var, ih1 ih1Var, final int i2) {
        ih1Var.e0(-1096305813);
        int i3 = (ih1Var.f(str) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(g53Var) ? 32 : 16;
        }
        int i4 = i3;
        if (ih1Var.U(i4 & 1, (i4 & 19) != 18)) {
            Context context = (Context) ih1Var.j(e7.b);
            boolean z2 = ih1Var.j(c) != null;
            t45 t45Var = null;
            z8 R2 = z2 ? R(context, str) : null;
            boolean g2 = ih1Var.g(z2) | ih1Var.h(context) | ((i4 & 14) == 4);
            Object P2 = ih1Var.P();
            if (g2 || P2 == yb0.a) {
                P2 = new is1(z2, context, str, null);
                ih1Var.m0(P2);
            }
            int i5 = i4 << 3;
            z8 z8Var = (z8) or4.P(R2, str, (pg1) P2, ih1Var, i5 & 112).getValue();
            if (z8Var == null) {
                ih1Var.d0(-1114412205);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-1114412204);
                o35.e(z8Var, g53Var, ae0.a, 0.0f, null, ih1Var, (i5 & 896) | 24624, 232);
                ih1Var.q(false);
                t45Var = t45.a;
            }
            if (t45Var == null) {
                ih1Var.d0(-1282871304);
                wz.a(g53Var, ih1Var, (i4 >> 3) & 14);
            } else {
                ih1Var.d0(-1282874962);
            }
            ih1Var.q(false);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: qr1
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z2 = e44.Z(i2 | 1);
                    ps1.Q(str, g53Var, (ih1) obj, Z2);
                    return t45.a;
                }
            };
        }
    }

    public static final z8 R(Context context, String str) {
        Bitmap decodeFile = BitmapFactory.decodeFile(new File(new File(context.getFilesDir(), "widget_photos"), str).getPath());
        if (decodeFile != null) {
            return new z8(decodeFile);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v23, types: [java.time.ZonedDateTime] */
    public static final void S(ZonedDateTime zonedDateTime, ih1 ih1Var, int i2) {
        byte b2;
        ih1 ih1Var2;
        String replace;
        String e2;
        ZonedDateTime zonedDateTime2 = zonedDateTime;
        ih1 ih1Var3 = ih1Var;
        eb0 eb0Var = c53.r;
        eb0 eb0Var2 = c53.u;
        eb0 eb0Var3 = c53.s;
        eb0 eb0Var4 = c53.t;
        ih1Var3.e0(1242746755);
        int i3 = i2 | (ih1Var3.f(zonedDateTime2) ? 4 : 2);
        boolean z2 = true;
        byte b3 = 0;
        if (ih1Var3.U(i3 & 1, (i3 & 3) != 2)) {
            boolean f2 = ih1Var3.f(zonedDateTime2.getZone());
            Object P2 = ih1Var3.P();
            if (f2 || P2 == yb0.a) {
                ZoneId zone = zonedDateTime2.getZone();
                zone.getClass();
                List Q2 = w70.Q(zone);
                List list = f0;
                ArrayList arrayList = new ArrayList(w70.s(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(ZoneId.of((String) it.next()));
                }
                ArrayList F0 = v70.F0(Q2, arrayList);
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                int size = F0.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = F0.get(i4);
                    i4++;
                    if (hashSet.add(((ZoneId) obj).normalized())) {
                        arrayList2.add(obj);
                    }
                }
                P2 = v70.K0(arrayList2, 4);
                ih1Var3.m0(P2);
            }
            List<ZoneId> list2 = (List) P2;
            g53 D2 = u42.D(th4.c, 12.0f, 14.0f);
            int i5 = 54;
            u44 a2 = t44.a(x92.e, g70.z, ih1Var3, 54);
            int hashCode = Long.hashCode(ih1Var3.T);
            to3 l2 = ih1Var3.l();
            g53 U2 = w70.U(ih1Var3, D2);
            sb0.d.getClass();
            ih1Var3.g0();
            boolean z3 = ih1Var3.S;
            sf2 sf2Var = gl2.g0;
            if (z3) {
                ih1Var3.k(sf2Var);
            } else {
                ih1Var3.p0();
            }
            lo4.d(eb0Var4, ih1Var3, a2);
            lo4.d(eb0Var3, ih1Var3, l2);
            ru3.u(hashCode, ih1Var3, eb0Var2, ih1Var3);
            lo4.d(eb0Var, ih1Var3, U2);
            ih1Var3.d0(4206152);
            ih1 ih1Var4 = ih1Var3;
            for (ZoneId zoneId : list2) {
                ?? withZoneSameInstant = zonedDateTime2.withZoneSameInstant(zoneId);
                int totalSeconds = (withZoneSameInstant.getOffset().getTotalSeconds() - zonedDateTime2.getOffset().getTotalSeconds()) / 3600;
                y80 a3 = w80.a(new np(4.0f, z2, new kp(b3)), g70.C, ih1Var4, i5);
                int hashCode2 = Long.hashCode(ih1Var4.T);
                to3 l3 = ih1Var4.l();
                d53 d53Var = d53.a;
                g53 U3 = w70.U(ih1Var4, d53Var);
                sb0.d.getClass();
                ih1Var4.g0();
                if (ih1Var4.S) {
                    ih1Var4.k(sf2Var);
                } else {
                    ih1Var4.p0();
                }
                lo4.d(eb0Var4, ih1Var4, a3);
                lo4.d(eb0Var3, ih1Var4, l3);
                ru3.u(hashCode2, ih1Var4, eb0Var2, ih1Var4);
                lo4.d(eb0Var, ih1Var4, U3);
                i(withZoneSameInstant, th4.k(d53Var, x), false, false, ih1Var4, 48, 12);
                zoneId.getClass();
                ZoneId normalized = zoneId.normalized();
                if (normalized instanceof ZoneOffset) {
                    replace = "UTC";
                    if (!normalized.equals(ZoneOffset.UTC)) {
                        replace = nt4.c("UTC", ((ZoneOffset) normalized).getId());
                    }
                } else {
                    String id = zoneId.getId();
                    id.getClass();
                    replace = ko4.N(id, '/').replace('_', ' ');
                    replace.getClass();
                }
                eb0 eb0Var5 = eb0Var;
                eb0 eb0Var6 = eb0Var2;
                eb0 eb0Var7 = eb0Var3;
                eb0 eb0Var8 = eb0Var4;
                sf2 sf2Var2 = sf2Var;
                nv4.b(replace, null, 0L, 0L, 0L, null, 0L, 0, false, 1, 0, iw4.a(uo.k, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var, 0, 24576, 114686);
                if (totalSeconds == 0) {
                    e2 = ru3.l(ih1Var, 767911394, 2131755281, ih1Var, false);
                } else if (totalSeconds > 0) {
                    ih1Var.d0(767913999);
                    e2 = ho4.e(2131755280, new Object[]{"+" + totalSeconds}, ih1Var);
                    ih1Var.q(false);
                } else {
                    ih1Var.d0(767916850);
                    e2 = ho4.e(2131755280, new Object[]{ru3.j(-totalSeconds, "−")}, ih1Var);
                    ih1Var.q(false);
                }
                nv4.b(e2, null, b80.b(0.6f, ((b80) ih1Var.j(vd0.a)).a), 0L, 0L, null, 0L, 0, false, 1, 0, uo.l, ih1Var, 0, 24576, 114682);
                ih1 ih1Var5 = ih1Var;
                ih1Var5.q(true);
                b3 = 0;
                z2 = true;
                eb0Var2 = eb0Var6;
                eb0Var3 = eb0Var7;
                eb0Var4 = eb0Var8;
                eb0Var = eb0Var5;
                sf2Var = sf2Var2;
                i5 = 54;
                zonedDateTime2 = zonedDateTime;
                ih1Var4 = ih1Var5;
            }
            boolean z4 = z2;
            ih1Var4.q(b3);
            ih1Var4.q(z4);
            b2 = z4;
            ih1Var2 = ih1Var4;
        } else {
            b2 = 1;
            ih1Var3.X();
            ih1Var2 = ih1Var3;
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new yq1(zonedDateTime, i2, b2);
        }
    }

    public static final float T(float f2, float f3, float f4) {
        return ((ey0) b33.v(new ey0(((ey0) or4.J(new ey0(f), new ey0(((ey0) or4.J(new ey0(f2), new ey0(f3))).o / 2.0f))).o - f4), new ey0(Y))).o;
    }

    public static final String U(uq1 uq1Var, ih1 ih1Var) {
        int i2;
        uq1Var.getClass();
        switch (uq1Var.ordinal()) {
            case u42.s /* 0 */:
                i2 = 2131755266;
                break;
            case 1:
                i2 = 2131755265;
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                i2 = 2131755264;
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                i2 = 2131755263;
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                i2 = 2131755279;
                break;
            case 5:
                i2 = 2131755262;
                break;
            case 6:
                i2 = 2131755269;
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                i2 = 2131755270;
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                i2 = 2131755268;
                break;
            case 9:
                i2 = 2131755272;
                break;
            case 10:
                i2 = 2131755271;
                break;
            case 11:
                i2 = 2131755277;
                break;
            case w17.c /* 12 */:
                i2 = 2131755267;
                break;
            case 13:
                i2 = 2131755276;
                break;
            case 14:
                i2 = 2131755278;
                break;
            case ho4.e /* 15 */:
                i2 = 2131755273;
                break;
            case 16:
                i2 = 2131755275;
                break;
            case 17:
                i2 = 2131755274;
                break;
            default:
                kp.r();
                return null;
        }
        return ho4.d(i2, ih1Var);
    }

    public static final void V(h01 h01Var, long j2, float f2, float f3, float f4, long j3) {
        double radians = Math.toRadians(f3 - 90.0d);
        float cos = (float) Math.cos(radians);
        float sin = (float) Math.sin(radians);
        h01.H0(h01Var, j3, j2, qc3.f(j2, qc3.g(f2, (Float.floatToRawIntBits(cos) << 32) | (Float.floatToRawIntBits(sin) & 4294967295L))), f4, 1, null, 480);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void W(android.content.Context r4, defpackage.bg1 r5, defpackage.pe0 r6) {
        /*
            boolean r0 = r6 instanceof defpackage.js1
            if (r0 == 0) goto L13
            r0 = r6
            js1 r0 = (defpackage.js1) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            js1 r0 = new js1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.r
            int r1 = r0.s
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 == r2) goto L27
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            return
        L27:
            defpackage.u42.R(r6)
            defpackage.kp.o()
            return
        L2e:
            defpackage.u42.R(r6)
            android.content.IntentFilter r6 = new android.content.IntentFilter
            java.lang.String r1 = "android.intent.action.BATTERY_CHANGED"
            r6.<init>(r1)
            ml r1 = new ml
            r3 = 9
            r1.<init>(r5, r3)
            r0.s = r2
            r5 = 4
            defpackage.pz5.a(r4, r6, r5, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps1.W(android.content.Context, bg1, pe0):void");
    }

    public static final ay X(ih1 ih1Var) {
        Context context = (Context) ih1Var.j(e7.b);
        ay ayVar = new ay(100, false);
        Object[] objArr = {context};
        boolean h2 = ih1Var.h(context);
        Object P2 = ih1Var.P();
        if (h2 || P2 == yb0.a) {
            P2 = new h9(context, null, (byte) 7);
            ih1Var.m0(P2);
        }
        return (ay) zj6.a(ayVar, objArr, (pg1) P2, ih1Var, 6).getValue();
    }

    public static final ZonedDateTime Y(ih1 ih1Var) {
        ZonedDateTime now = ZonedDateTime.now();
        Object[] objArr = new Object[0];
        Object P2 = ih1Var.P();
        if (P2 == yb0.a) {
            P2 = new fp(2, null, (byte) 1);
            ih1Var.m0(P2);
        }
        ZonedDateTime zonedDateTime = (ZonedDateTime) zj6.a(now, objArr, (pg1) P2, ih1Var, 0).getValue();
        zonedDateTime.getClass();
        return zonedDateTime;
    }

    public static final ZonedDateTime Z(ih1 ih1Var) {
        Context context = (Context) ih1Var.j(e7.b);
        ZonedDateTime zonedDateTime = d;
        Object[] objArr = {context};
        boolean h2 = ih1Var.h(context);
        Object P2 = ih1Var.P();
        if (h2 || P2 == yb0.a) {
            P2 = new x50(context, null, (byte) 1);
            ih1Var.m0(P2);
        }
        return (ZonedDateTime) zj6.a(zonedDateTime, objArr, (pg1) P2, ih1Var, 0).getValue();
    }

    public static final void a(ZonedDateTime zonedDateTime, ZonedDateTime zonedDateTime2, ih1 ih1Var, int i2) {
        ZonedDateTime zonedDateTime3 = zonedDateTime;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(653665859);
        int i3 = i2 | (ih1Var2.f(zonedDateTime3) ? 4 : 2) | (ih1Var2.f(zonedDateTime2) ? 32 : 16);
        if (ih1Var2.U(i3 & 1, (i3 & 19) != 18)) {
            boolean b2 = ly4.b(ih1Var2);
            Locale locale = ((Configuration) ih1Var2.j(e7.a)).getLocales().get(0);
            g53 C2 = u42.C(th4.c, 16.0f);
            y80 a2 = w80.a(new np(2.0f, true, new kp((byte) 0)), g70.B, ih1Var2, 6);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, C2);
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
            lo4.d(c53.r, ih1Var2, U2);
            nv4.b(ho4.d(2131755153, ih1Var2), null, w, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.k, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var, 384, 0, 131066);
            if (zonedDateTime == null) {
                ih1Var.d0(-507911088);
                nv4.b(ho4.d(2131755154, ih1Var), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var, 0, 0, 131070);
                ih1Var2 = ih1Var;
                ih1Var2.q(false);
                zonedDateTime3 = zonedDateTime;
            } else {
                ih1Var.d0(-507792978);
                String format = DateTimeFormatter.ofPattern(b2 ? "H:mm" : "h:mm a", locale).format(zonedDateTime);
                format.getClass();
                zonedDateTime3 = zonedDateTime;
                nv4.b(format, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.b, ih1Var, 0, 0, 131070);
                ih1Var2 = ih1Var;
                String format2 = x92.j(zonedDateTime3.toLocalDate(), zonedDateTime2.toLocalDate()) ? null : DateTimeFormatter.ofPattern("EEEE", locale).format(zonedDateTime3);
                if (format2 == null) {
                    ih1Var2.d0(-507433875);
                } else {
                    ih1Var2.d0(-507433874);
                    nv4.b(format2, null, b80.b(0.6f, ((b80) ih1Var2.j(vd0.a)).a), 0L, 0L, null, 0L, 0, false, 0, 0, uo.j, ih1Var2, 0, 0, 131066);
                    ih1Var2 = ih1Var2;
                }
                ih1Var2.q(false);
                ih1Var2.q(false);
            }
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new kk3(zonedDateTime3, zonedDateTime2, i2, (byte) 24);
        }
    }

    public static final String a0(int i2, ih1 ih1Var) {
        boolean d2 = ih1Var.d(i2);
        Object P2 = ih1Var.P();
        if (d2 || P2 == yb0.a) {
            P2 = NumberFormat.getPercentInstance().format(i2 / 100.0d);
            ih1Var.m0(P2);
        }
        String str = (String) P2;
        str.getClass();
        return str;
    }

    public static final void b(ZonedDateTime zonedDateTime, cw0 cw0Var, ih1 ih1Var, int i2) {
        ZonedDateTime zonedDateTime2;
        ih1 ih1Var2;
        ih1Var.e0(1754434274);
        int i3 = (ih1Var.f(zonedDateTime) ? 4 : 2) | i2 | (ih1Var.d(cw0Var.ordinal()) ? 32 : 16);
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            c81 c81Var = th4.c;
            g53 C2 = u42.C(c81Var, 14.0f);
            i33 c2 = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, C2);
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
            zonedDateTime2 = zonedDateTime;
            ih1Var2 = ih1Var;
            i(zonedDateTime2, c81Var, cw0Var == cw0.p, cw0Var == cw0.r, ih1Var2, (i3 & 14) | 48, 0);
            ih1Var2.q(true);
        } else {
            zonedDateTime2 = zonedDateTime;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new kk3(zonedDateTime2, cw0Var, i2, (byte) 25);
        }
    }

    public static final int b0(ih1 ih1Var) {
        Object P2 = ih1Var.P();
        g70 g70Var = yb0.a;
        if (P2 == g70Var) {
            P2 = ru3.f(0, ih1Var);
        }
        qm3 qm3Var = (qm3) P2;
        Object P3 = ih1Var.P();
        if (P3 == g70Var) {
            P3 = new hl(qm3Var, (byte) 2);
            ih1Var.m0(P3);
        }
        b33.g(t45.a, null, (bg1) P3, ih1Var, 390);
        return qm3Var.h();
    }

    public static final void c(final Bitmap bitmap, final float f2, final long j2, final float f3, ih1 ih1Var, final int i2) {
        int i3;
        boolean z2;
        ih1Var.e0(-2097850390);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.h(bitmap) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.c(f2) ? 32 : 16;
        }
        int i4 = i3 | (ih1Var.e(j2) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i4 |= ih1Var.c(f3) ? 2048 : 1024;
        }
        if (ih1Var.U(i4 & 1, (i4 & 1171) != 1170)) {
            d53 d53Var = d53.a;
            g53 p2 = b33.p(d7.g(th4.k(d53Var, f2), new qe0(f3)), b80.b(0.12f, ((b80) ih1Var.j(vd0.a)).a), e44.c);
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
            if (bitmap != null) {
                ih1Var.d0(1045643776);
                z2 = true;
                o35.e(new z8(bitmap), th4.c, ae0.a, 0.0f, null, ih1Var, 25008, 232);
                ih1Var.q(false);
            } else {
                ih1Var.d0(1045762382);
                z2 = true;
                r32.a((d52) uf2.O.getValue(), null, th4.k(d53Var, Z), j2, ih1Var, ((i4 << 3) & 7168) | 432, 0);
                ih1Var.q(false);
            }
            ih1Var.q(z2);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: sr1
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ps1.c(bitmap, f2, j2, f3, (ih1) obj, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void d(ay ayVar, List list, boolean z2, ih1 ih1Var, int i2) {
        ih1Var.e0(1263928914);
        int i3 = (ih1Var.f(ayVar) ? 4 : 2) | i2 | (ih1Var.f(list) ? 32 : 16) | (ih1Var.g(z2) ? 256 : 128);
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            ux5.a(th4.c, null, d7.I(838193852, new xq1(z2, v70.K0(list, 3), (Object) ayVar, (Object) a0(ayVar.a, ih1Var), (byte) 2), ih1Var), ih1Var, 3078, 6);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new dk((Object) ayVar, (Object) list, z2, i2, (byte) 7);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(defpackage.ay r17, defpackage.wv0 r18, float r19, defpackage.g53 r20, defpackage.ih1 r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps1.e(ay, wv0, float, g53, ih1, int, int):void");
    }

    public static final void f(final ay ayVar, final tv0 tv0Var, final String str, final float f2, ih1 ih1Var, final int i2) {
        int i3;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-491328083);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var2.f(ayVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var2.f(tv0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var2.f(str) ? 256 : 128;
        }
        int i4 = i3 | (ih1Var2.c(f2) ? 2048 : 1024);
        if (ih1Var2.U(i4 & 1, (i4 & 1171) != 1170)) {
            y80 a2 = w80.a(x92.b, g70.C, ih1Var2, 48);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            d53 d53Var = d53.a;
            g53 U2 = w70.U(ih1Var2, d53Var);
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
            lo4.d(c53.r, ih1Var2, U2);
            e(ayVar == null ? tv0Var != null ? new ay(tv0Var.b(), false) : null : ayVar, tv0Var != null ? tv0Var.a() : null, f2, null, ih1Var2, (i4 >> 3) & 896, 8);
            nv4.b(str == null ? "" : str, u42.G(d53Var, 0.0f, p, 0.0f, 0.0f, 13), 0L, 0L, 0L, null, 0L, 0, false, 1, 0, iw4.a(uo.c, 0L, o, qe1.t, null, 0L, null, 0L, null, 0, 16777209), ih1Var, 48, 24576, 114684);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: nr1
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ps1.f(ay.this, tv0Var, str, f2, (ih1) obj, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void g(int i2, ih1 ih1Var, ZonedDateTime zonedDateTime, List list, boolean z2) {
        ih1Var.e0(927532995);
        int i3 = (ih1Var.f(zonedDateTime) ? 4 : 2) | i2 | (ih1Var.f(list) ? 32 : 16) | (ih1Var.g(z2) ? 256 : 128);
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            Locale locale = ((Configuration) ih1Var.j(e7.a)).getLocales().get(0);
            boolean f2 = ih1Var.f(locale) | ((i3 & 14) == 4);
            Object P2 = ih1Var.P();
            if (f2 || P2 == yb0.a) {
                String format = DateTimeFormatter.ofPattern("EEEE", locale).format(zonedDateTime);
                format.getClass();
                locale.getClass();
                P2 = format.toUpperCase(locale);
                P2.getClass();
                ih1Var.m0(P2);
            }
            ux5.a(th4.c, null, d7.I(-181968467, new xq1(z2, list, P2, (Object) zonedDateTime, (byte) 1), ih1Var), ih1Var, 3078, 6);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new dk((Object) zonedDateTime, (Object) list, z2, i2, (byte) 6);
        }
    }

    public static final void h(final zb3 zb3Var, final x33 x33Var, final long j2, final g53 g53Var, ih1 ih1Var, final int i2) {
        ih1Var.e0(-987292082);
        byte b2 = 2;
        int i3 = i2 | (ih1Var.h(zb3Var) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? ih1Var.f(x33Var) : ih1Var.h(x33Var) ? 32 : 16;
        }
        int i4 = i3 | (ih1Var.e(j2) ? 256 : 128) | (ih1Var.f(g53Var) ? 2048 : 1024);
        if (ih1Var.U(i4 & 1, (i4 & 1171) != 1170)) {
            w83 F2 = ux5.F(x33Var, ih1Var);
            boolean f2 = ih1Var.f(F2);
            Object P2 = ih1Var.P();
            if (f2 || P2 == yb0.a) {
                P2 = new aq1(F2, b2);
                ih1Var.m0(P2);
            }
            ux5.a(tq4.a(g53Var, t45.a, (PointerInputEventHandler) P2), g70.t, d7.I(-1803662428, new xr1(zb3Var, j2), ih1Var), ih1Var, 3120, 4);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: yr1
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ps1.h(zb3.this, x33Var, j2, g53Var, (ih1) obj, e44.Z(i2 | 1));
                    return t45.a;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(final java.time.ZonedDateTime r31, final defpackage.g53 r32, boolean r33, boolean r34, defpackage.ih1 r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps1.i(java.time.ZonedDateTime, g53, boolean, boolean, ih1, int, int):void");
    }

    public static final void j(e70 e70Var, String str, String str2, ih1 ih1Var, int i2) {
        ih1 ih1Var2;
        hy hyVar = g70.t;
        ih1Var.e0(887106987);
        int i3 = (ih1Var.d(e70Var.ordinal()) ? 4 : 2) | i2 | (ih1Var.f(str) ? 32 : 16) | (ih1Var.f(str2) ? 256 : 128);
        byte b2 = 0;
        byte b3 = 1;
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            int ordinal = e70Var.ordinal();
            float f2 = W;
            if (ordinal == 0) {
                ih1Var.d0(870613428);
                ih1Var2 = ih1Var;
                zl5.a(u42.E(th4.c, f2, 0.0f, 2), hyVar, d7.I(1253267731, new hr1(str, str2, b2), ih1Var), ih1Var2, 438, 0);
                ih1Var2.q(false);
            } else if (ordinal == 1) {
                ih1Var.d0(2106320269);
                ih1Var2 = ih1Var;
                zl5.a(u42.E(th4.c, f2, 0.0f, 2), hyVar, d7.I(901523338, new hr1(str2, str, b3), ih1Var), ih1Var2, 438, 0);
                ih1Var.q(false);
            } else if (ordinal != 2) {
                ih1Var.d0(2106294508);
                ih1Var.q(false);
                kp.r();
                return;
            } else {
                ih1Var.d0(2106340289);
                ih1Var2 = ih1Var;
                zl5.a(u42.E(th4.c, f2, 0.0f, 2), hyVar, d7.I(77841867, new ir1(str, b2), ih1Var), ih1Var2, 438, 0);
                ih1Var.q(false);
            }
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new kl(e70Var, str, str2, false, i2, (byte) 23);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void k(i61 i61Var, float f2, g53 g53Var, ih1 ih1Var, int i2) {
        Character ch;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-847407837);
        int i3 = i2 | (ih1Var2.f(i61Var) ? 4 : 2) | (ih1Var2.c(f2) ? 32 : 16) | (ih1Var2.f(g53Var) ? 256 : 128);
        if (ih1Var2.U(i3 & 1, (i3 & 147) != 146)) {
            Context context = (Context) ih1Var2.j(e7.b);
            String b2 = i61Var.b();
            boolean h2 = ((i3 & 14) == 4) | ih1Var2.h(context);
            Object P2 = ih1Var2.P();
            t45 t45Var = null;
            Object[] objArr = 0;
            if (h2 || P2 == yb0.a) {
                P2 = new o9((Object) i61Var, (Object) context, (ne0) (objArr == true ? 1 : 0), (byte) 8);
                ih1Var2.m0(P2);
            }
            w83 P3 = or4.P(null, b2, (pg1) P2, ih1Var2, 6);
            g53 o2 = b33.o(d7.g(th4.k(g53Var, f2), q44.a), o63.u(d0, 0.0f, 0.0f, 14), null, 6);
            i33 c2 = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, o2);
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
            lo4.d(c53.r, ih1Var2, U2);
            z8 z8Var = (z8) P3.getValue();
            if (z8Var == null) {
                ih1Var2.d0(469908915);
                ih1Var2.q(false);
                ch = null;
            } else {
                ih1Var2.d0(469908916);
                ch = null;
                o35.e(z8Var, th4.c, ae0.a, 0.0f, null, ih1Var2, 25008, 232);
                ih1Var2.q(false);
                t45Var = t45.a;
            }
            if (t45Var == null) {
                ih1Var2.d0(470016083);
                List<String> K2 = ko4.K(i61Var.a(), new char[]{' '}, 6);
                ArrayList arrayList = new ArrayList();
                for (String str : K2) {
                    str.getClass();
                    Character valueOf = str.length() == 0 ? ch : Character.valueOf(str.charAt(0));
                    if (valueOf != null) {
                        arrayList.add(valueOf);
                    }
                }
                nv4.b(v70.A0(v70.K0(arrayList, 2), "", null, null, null, 62), null, b80.d, 0L, 0L, null, 0L, 0, false, 1, 0, iw4.a(uo.a, 0L, ((tu0) ih1Var2.j(qc0.h)).z(0.48f * f2), qe1.w, null, 0L, null, 0L, null, 0, 16777209), ih1Var, 384, 24576, 114682);
                ih1Var2 = ih1Var;
                ih1Var2.q(false);
            } else {
                ih1Var2.d0(2093368567);
                ih1Var2.q(false);
            }
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new vr1(i61Var, f2, g53Var, i2, (byte) 0);
        }
    }

    public static final void l(i61 i61Var, float f2, ih1 ih1Var, int i2) {
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(-787736595);
        int i3 = i2 | (ih1Var2.f(i61Var) ? 4 : 2) | (ih1Var2.c(f2) ? 32 : 16);
        if (ih1Var2.U(i3 & 1, (i3 & 19) != 18)) {
            Context context = (Context) ih1Var2.j(e7.b);
            Object P2 = ih1Var2.P();
            g70 g70Var = yb0.a;
            if (P2 == g70Var) {
                P2 = ru3.e(ih1Var2);
            }
            u73 u73Var = (u73) P2;
            t34 t34Var = new t34(0);
            boolean h2 = ((i3 & 14) == 4) | ih1Var2.h(context);
            Object P3 = ih1Var2.P();
            if (h2 || P3 == g70Var) {
                P3 = new ti1(context, i61Var, (byte) 9);
                ih1Var2.m0(P3);
            }
            d53 d53Var = d53.a;
            g53 o2 = e44.o(d53Var, u73Var, false, t34Var, (zf1) P3, 12);
            y80 a2 = w80.a(new np(c0, true, new kp((byte) 0)), g70.C, ih1Var2, 54);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, o2);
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
            lo4.d(c53.r, ih1Var2, U2);
            k(i61Var, f2, o35.O(d53Var, u73Var), ih1Var2, i3 & 126);
            nv4.b(ko4.O(i61Var.a(), ' '), th4.n(d53Var, 0.0f, f2, 1), 0L, 0L, 0L, null, 0L, 2, false, 1, 0, iw4.a(uo.j, 0L, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777211), ih1Var, 0, 24960, 110588);
            ih1Var2 = ih1Var;
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new jr1(i61Var, f2, i2);
        }
    }

    public static final void m(final List list, final boolean z2, ih1 ih1Var, final int i2) {
        final int i3;
        final List list2;
        final byte b2;
        ih1Var.e0(-844618127);
        int i4 = i2 | (ih1Var.f(list) ? 4 : 2) | (ih1Var.g(z2) ? 32 : 16);
        byte b3 = 0;
        if (ih1Var.U(i4 & 1, (i4 & 19) != 18)) {
            long b4 = b80.b(0.6f, ((b80) ih1Var.j(vd0.a)).a);
            if (!z2 || list.isEmpty()) {
                ih1Var.d0(-2100008667);
                g53 C2 = u42.C(th4.c, 16.0f);
                y80 a2 = w80.a(new np(4.0f, true, new kp((byte) 0)), g70.B, ih1Var, 6);
                int hashCode = Long.hashCode(ih1Var.T);
                to3 l2 = ih1Var.l();
                g53 U2 = w70.U(ih1Var, C2);
                sb0.d.getClass();
                ih1Var.g0();
                if (ih1Var.S) {
                    ih1Var.k(gl2.g0);
                } else {
                    ih1Var.p0();
                }
                lo4.d(c53.t, ih1Var, a2);
                lo4.d(c53.s, ih1Var, l2);
                lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                lo4.c(ih1Var);
                lo4.d(c53.r, ih1Var, U2);
                nv4.b(ho4.d(2131755267, ih1Var), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var, 0, 0, 131070);
                nv4.b(ho4.d(!z2 ? 2131755165 : 2131755166, ih1Var), null, b4, 0L, 0L, null, 0L, 0, false, 0, 0, uo.j, ih1Var, 0, 0, 131066);
                ih1Var.q(true);
                final byte b5 = 0;
                ih1Var.q(false);
                ey3 u2 = ih1Var.u();
                if (u2 != null) {
                    u2.d = new pg1(list, z2, i2, b5) { // from class: er1
                        public final /* synthetic */ byte o;
                        public final /* synthetic */ List p;
                        public final /* synthetic */ boolean q;

                        {
                            this.o = b5;
                        }

                        @Override // defpackage.pg1
                        public final Object f(Object obj, Object obj2) {
                            byte b6 = this.o;
                            t45 t45Var = t45.a;
                            boolean z3 = this.q;
                            List list3 = this.p;
                            ih1 ih1Var2 = (ih1) obj;
                            ((Integer) obj2).getClass();
                            switch (b6) {
                                case u42.s /* 0 */:
                                    ps1.m(list3, z3, ih1Var2, e44.Z(1));
                                    break;
                                default:
                                    ps1.m(list3, z3, ih1Var2, e44.Z(1));
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    return;
                }
                return;
            }
            ih1Var.d0(-2099566607);
            ih1Var.q(false);
            ux5.a(th4.c, null, d7.I(194494939, new fr1(list, b3), ih1Var), ih1Var, 3078, 6);
            i3 = i2;
            list2 = list;
            b2 = 1;
        } else {
            i3 = i2;
            list2 = list;
            b2 = 1;
            ih1Var.X();
        }
        ey3 u3 = ih1Var.u();
        if (u3 != null) {
            u3.d = new pg1(list2, z2, i3, b2) { // from class: er1
                public final /* synthetic */ byte o;
                public final /* synthetic */ List p;
                public final /* synthetic */ boolean q;

                {
                    this.o = b2;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    byte b6 = this.o;
                    t45 t45Var = t45.a;
                    boolean z3 = this.q;
                    List list3 = this.p;
                    ih1 ih1Var2 = (ih1) obj;
                    ((Integer) obj2).getClass();
                    switch (b6) {
                        case u42.s /* 0 */:
                            ps1.m(list3, z3, ih1Var2, e44.Z(1));
                            break;
                        default:
                            ps1.m(list3, z3, ih1Var2, e44.Z(1));
                            break;
                    }
                    return t45Var;
                }
            };
        }
    }

    public static final void n(hi0 hi0Var, ZonedDateTime zonedDateTime, ih1 ih1Var, int i2) {
        dm3 dm3Var;
        ih1 ih1Var2 = ih1Var;
        ih1Var2.e0(1500719205);
        int i3 = i2 | (ih1Var2.f(hi0Var) ? 4 : 2) | (ih1Var2.f(zonedDateTime) ? 32 : 16);
        if (ih1Var2.U(i3 & 1, (i3 & 19) != 18)) {
            g53 C2 = u42.C(th4.c, 16.0f);
            y80 a2 = w80.a(new np(2.0f, true, new kp((byte) 0)), g70.B, ih1Var2, 6);
            int hashCode = Long.hashCode(ih1Var2.T);
            to3 l2 = ih1Var2.l();
            g53 U2 = w70.U(ih1Var2, C2);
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
            lo4.d(c53.r, ih1Var2, U2);
            ih1Var2.d0(1125276109);
            if (hi0Var == null) {
                ih1Var2.d0(1125274713);
                nv4.b(ho4.d(2131755268, ih1Var2), null, B, 0L, 0L, null, 0L, 0, false, 0, 0, uo.e, ih1Var, 384, 0, 131066);
                nv4.b(ho4.d(2131755167, ih1Var), null, b80.b(0.6f, ((b80) ih1Var.j(vd0.a)).a), 0L, 0L, null, 0L, 0, false, 0, 0, uo.h, ih1Var, 0, 0, 131066);
                ih1Var2 = ih1Var;
                ih1Var2.q(false);
                ih1Var2.q(false);
            } else {
                ih1Var2.d0(1125699475);
                ih1Var2.q(false);
                nv4.b(hi0Var.c(), null, B, 0L, 0L, null, 0L, 2, false, 2, 0, uo.e, ih1Var, 384, 24960, 110586);
                ZoneId zone = zonedDateTime.getZone();
                zone.getClass();
                Duration between = Duration.between(zonedDateTime, hi0Var.d(zone));
                if (hi0Var.b() == null || between.isNegative() || between.isZero()) {
                    LocalDate localDate = zonedDateTime.toLocalDate();
                    localDate.getClass();
                    long a3 = hi0Var.a(localDate);
                    dm3Var = a3 == 0 ? new dm3(null, null) : a3 > 0 ? new dm3(Integer.valueOf((int) a3), 2131623937) : new dm3(Integer.valueOf((int) Math.abs(a3)), 2131623936);
                } else {
                    dm3Var = between.toDays() >= 1 ? new dm3(Integer.valueOf((int) between.toDays()), 2131623937) : between.toHours() >= 1 ? new dm3(Integer.valueOf((int) between.toHours()), 2131623938) : new dm3(Integer.valueOf((int) ((between.getSeconds() + 59) / 60)), 2131623939);
                }
                Integer num = (Integer) dm3Var.o;
                Integer num2 = (Integer) dm3Var.p;
                String valueOf = num != null ? String.valueOf(num.intValue()) : null;
                if (valueOf == null) {
                    valueOf = ru3.l(ih1Var, 867606751, 2131755168, ih1Var, false);
                } else {
                    ih1Var.d0(867606100);
                    ih1Var.q(false);
                }
                nv4.b(valueOf, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, iw4.a(uo.a, 0L, C, null, null, 0L, null, 0L, null, 0, 16777213), ih1Var, 0, 0, 131070);
                ih1Var2 = ih1Var;
                if (num == null || num2 == null) {
                    ih1Var2.d0(1126451411);
                    ih1Var2.q(false);
                } else {
                    ih1Var2.d0(1126256979);
                    nv4.b(((Resources) ih1Var2.j(e7.c)).getQuantityString(num2.intValue(), num.intValue()), null, b80.b(0.6f, ((b80) ih1Var2.j(vd0.a)).a), 0L, 0L, null, 0L, 0, false, 0, 0, uo.h, ih1Var, 0, 0, 131066);
                    ih1Var2 = ih1Var;
                    ih1Var2.q(false);
                }
                ih1Var2.q(false);
            }
            ih1Var2.q(true);
        } else {
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new kk3(hi0Var, zonedDateTime, i2, (byte) 26);
        }
    }

    public static final void o(ZonedDateTime zonedDateTime, e70 e70Var, ih1 ih1Var, int i2) {
        ZonedDateTime zonedDateTime2;
        e70 e70Var2;
        ih1 ih1Var2;
        ih1Var.e0(470078762);
        int i3 = (ih1Var.f(zonedDateTime) ? 4 : 2) | i2 | (ih1Var.d(e70Var.ordinal()) ? 32 : 16);
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            Locale locale = ((Configuration) ih1Var.j(e7.a)).getLocales().get(0);
            boolean b2 = ly4.b(ih1Var);
            boolean f2 = ih1Var.f(locale) | ((i3 & 14) == 4) | ih1Var.g(b2);
            Object P2 = ih1Var.P();
            if (f2 || P2 == yb0.a) {
                P2 = DateTimeFormatter.ofPattern(b2 ? "H:mm" : "h:mm", locale).format(zonedDateTime);
                ih1Var.m0(P2);
            }
            zonedDateTime2 = zonedDateTime;
            e70Var2 = e70Var;
            ih1Var2 = ih1Var;
            ux5.a(th4.c, null, d7.I(435271808, new vj((Object) zonedDateTime2, (Object) locale, (Object) e70Var2, P2, (byte) 6), ih1Var), ih1Var2, 3078, 6);
        } else {
            zonedDateTime2 = zonedDateTime;
            e70Var2 = e70Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new kk3(zonedDateTime2, e70Var2, i2, (byte) 22);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0071, code lost:
    
        if ((r29 & 8) != 0) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p(final java.util.List r23, final boolean r24, final java.time.ZonedDateTime r25, defpackage.iw4 r26, defpackage.ih1 r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps1.p(java.util.List, boolean, java.time.ZonedDateTime, iw4, ih1, int, int):void");
    }

    public static final void q(zb3 zb3Var, x33 x33Var, long j2, ih1 ih1Var, int i2) {
        ih1Var.e0(2124631607);
        int i3 = (ih1Var.h(zb3Var) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i3 |= (i2 & 64) == 0 ? ih1Var.f(x33Var) : ih1Var.h(x33Var) ? 32 : 16;
        }
        int i4 = i3 | (ih1Var.e(j2) ? 256 : 128);
        if (ih1Var.U(i4 & 1, (i4 & 147) != 146)) {
            b33.a(qc0.n.a(pk2.o), d7.I(1275945719, new o7(zb3Var, j2, x33Var), ih1Var), ih1Var, 56);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new wr1(zb3Var, x33Var, j2, i2, (byte) 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void r(final defpackage.uq1 r17, final defpackage.si1 r18, final defpackage.g53 r19, java.time.ZonedDateTime r20, defpackage.ay r21, java.lang.String r22, defpackage.dn1 r23, defpackage.ih1 r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ps1.r(uq1, si1, g53, java.time.ZonedDateTime, ay, java.lang.String, dn1, ih1, int, int):void");
    }

    public static final void s(uq1 uq1Var, ZonedDateTime zonedDateTime, ay ayVar, String str, ih1 ih1Var, int i2) {
        ZonedDateTime zonedDateTime2;
        ih1Var.e0(-1843448421);
        int i3 = (ih1Var.d(uq1Var.ordinal()) ? 4 : 2) | i2 | (ih1Var.f(null) ? 32 : 16) | (ih1Var.f(zonedDateTime) ? 256 : 128) | (ih1Var.f(ayVar) ? 2048 : 1024) | (ih1Var.f(str) ? 16384 : 8192);
        if (ih1Var.U(i3 & 1, (i3 & 9363) != 9362)) {
            switch (uq1Var.ordinal()) {
                case u42.s /* 0 */:
                    ih1Var.d0(-2027399794);
                    ZonedDateTime zonedDateTime3 = zonedDateTime != null ? zonedDateTime : null;
                    if (zonedDateTime3 == null) {
                        ih1Var.d0(-2027398581);
                        zonedDateTime3 = Y(ih1Var);
                    } else {
                        ih1Var.d0(-2027399294);
                    }
                    ih1Var.q(false);
                    e70.o.getClass();
                    o(zonedDateTime3, t57.f(str), ih1Var, 0);
                    ih1Var.q(false);
                    break;
                case 1:
                    ih1Var.d0(1575238929);
                    ZonedDateTime zonedDateTime4 = zonedDateTime != null ? zonedDateTime : null;
                    if (zonedDateTime4 == null) {
                        ih1Var.d0(-2027394453);
                        zonedDateTime4 = Y(ih1Var);
                    } else {
                        ih1Var.d0(-2027395166);
                    }
                    ih1Var.q(false);
                    ih1Var.d0(-2027391059);
                    u(zonedDateTime4, ih1Var, 0);
                    ih1Var.q(false);
                    ih1Var.q(false);
                    break;
                case su3.FLOAT_FIELD_NUMBER /* 2 */:
                    ih1Var.d0(1575458781);
                    ay ayVar2 = ayVar != null ? ayVar : null;
                    if (ayVar2 == null) {
                        ih1Var.d0(-2027387156);
                        ayVar2 = X(ih1Var);
                    } else {
                        ih1Var.d0(-2027388117);
                    }
                    ih1Var.q(false);
                    ih1Var.d0(1575654515);
                    t(ayVar2, ih1Var, 0);
                    ih1Var.q(false);
                    ih1Var.q(false);
                    break;
                case su3.INTEGER_FIELD_NUMBER /* 3 */:
                    ih1Var.d0(-2027379065);
                    ZonedDateTime zonedDateTime5 = zonedDateTime != null ? zonedDateTime : null;
                    if (zonedDateTime5 == null) {
                        ih1Var.d0(-2027378037);
                        zonedDateTime5 = Y(ih1Var);
                    } else {
                        ih1Var.d0(-2027378750);
                    }
                    ih1Var.q(false);
                    cw0.o.getClass();
                    b(zonedDateTime5, t57.i(str), ih1Var, 0);
                    ih1Var.q(false);
                    break;
                case su3.LONG_FIELD_NUMBER /* 4 */:
                    ih1Var.d0(-2027375342);
                    ZonedDateTime zonedDateTime6 = zonedDateTime != null ? zonedDateTime : null;
                    if (zonedDateTime6 == null) {
                        ih1Var.d0(-2027374165);
                        zonedDateTime6 = Y(ih1Var);
                    } else {
                        ih1Var.d0(-2027374878);
                    }
                    ih1Var.q(false);
                    S(zonedDateTime6, ih1Var, 0);
                    ih1Var.q(false);
                    break;
                case 5:
                    ih1Var.d0(-2027372278);
                    ih1Var.d0(1576086004);
                    ZonedDateTime Z2 = Z(ih1Var);
                    ih1Var.q(false);
                    ZonedDateTime zonedDateTime7 = zonedDateTime != null ? zonedDateTime : null;
                    if (zonedDateTime7 == null) {
                        ih1Var.d0(-2027365717);
                        zonedDateTime7 = Y(ih1Var);
                    } else {
                        ih1Var.d0(-2027366430);
                    }
                    ih1Var.q(false);
                    a(Z2, zonedDateTime7, ih1Var, 0);
                    ih1Var.q(false);
                    break;
                case 6:
                    ih1Var.d0(-2027363699);
                    ZonedDateTime zonedDateTime8 = zonedDateTime != null ? zonedDateTime : null;
                    if (zonedDateTime8 == null) {
                        ih1Var.d0(-2027362677);
                        zonedDateTime8 = Y(ih1Var);
                    } else {
                        ih1Var.d0(-2027363390);
                    }
                    ih1Var.q(false);
                    A(zonedDateTime8, ih1Var, 0);
                    ih1Var.q(false);
                    break;
                case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                    ih1Var.d0(-2027361012);
                    B(str, ih1Var, (i3 >> 12) & 14);
                    ih1Var.q(false);
                    break;
                case su3.BYTES_FIELD_NUMBER /* 8 */:
                    ih1Var.d0(-2027359122);
                    hi0 a2 = et6.a(str);
                    ZonedDateTime zonedDateTime9 = zonedDateTime != null ? zonedDateTime : null;
                    if (zonedDateTime9 == null) {
                        ih1Var.d0(-2027356405);
                        zonedDateTime9 = Y(ih1Var);
                    } else {
                        ih1Var.d0(-2027357118);
                    }
                    ih1Var.q(false);
                    n(a2, zonedDateTime9, ih1Var, 0);
                    ih1Var.q(false);
                    break;
                case 9:
                    ih1Var.d0(-2027354366);
                    I(kn6.b(str), ih1Var, 0);
                    ih1Var.q(false);
                    break;
                case 10:
                    ih1Var.d0(-2027351687);
                    ih1Var.d0(1576720543);
                    w(0, ih1Var);
                    ih1Var.q(false);
                    ih1Var.q(false);
                    break;
                case 11:
                    ih1Var.d0(1576801205);
                    ZonedDateTime zonedDateTime10 = zonedDateTime != null ? zonedDateTime : null;
                    if (zonedDateTime10 == null) {
                        ih1Var.d0(-2027344053);
                        zonedDateTime10 = Y(ih1Var);
                    } else {
                        ih1Var.d0(-2027344766);
                    }
                    ih1Var.q(false);
                    ih1Var.d0(-2027340725);
                    y(zonedDateTime10, ih1Var, 0);
                    ih1Var.q(false);
                    ih1Var.q(false);
                    break;
                case w17.c /* 12 */:
                    ih1Var.d0(-2027338537);
                    ih1Var.d0(1577128193);
                    v(0, ih1Var);
                    ih1Var.q(false);
                    ih1Var.q(false);
                    break;
                case 13:
                    ih1Var.d0(-2027332103);
                    ih1Var.d0(1577449694);
                    x(0, ih1Var);
                    ih1Var.q(false);
                    ih1Var.q(false);
                    break;
                case 14:
                    ih1Var.d0(-2027321879);
                    ih1Var.d0(1577635942);
                    yb5.e(bn6.b(str), ih1Var, 0);
                    ih1Var.q(false);
                    ih1Var.q(false);
                    break;
                case ho4.e /* 15 */:
                    ih1Var.d0(-2027315104);
                    j04.f(q16.a(str), (bg1) ih1Var.j(b), ih1Var, 0);
                    ih1Var.q(false);
                    break;
                case 16:
                    ih1Var.d0(-2027303036);
                    bh4.b(vn6.a(str), (kd5) ih1Var.j(bh4.d()), ih1Var, 0);
                    ih1Var.q(false);
                    break;
                case 17:
                    ih1Var.d0(-2027309505);
                    ih1Var.d0(1578011848);
                    if (zonedDateTime == null) {
                        ih1Var.d0(-2027305269);
                        zonedDateTime2 = Y(ih1Var);
                        ih1Var.q(false);
                    } else {
                        ih1Var.d0(-2027305486);
                        ih1Var.q(false);
                        zonedDateTime2 = zonedDateTime;
                    }
                    m74.b(zonedDateTime2, ih1Var, 0);
                    ih1Var.q(false);
                    ih1Var.q(false);
                    break;
                default:
                    ih1Var.d0(-2027398169);
                    ih1Var.q(false);
                    kp.r();
                    return;
            }
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new zq1(uq1Var, zonedDateTime, ayVar, str, i2);
        }
    }

    public static final void t(ay ayVar, ih1 ih1Var, int i2) {
        ih1Var.e0(1985551431);
        int i3 = (ih1Var.f(ayVar) ? 4 : 2) | i2;
        boolean z2 = false;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            ot2 ot2Var = (ot2) ih1Var.j(a);
            ne0 ne0Var = null;
            c23 c23Var = ot2Var != null ? ot2Var.h : null;
            int b02 = b0(ih1Var);
            boolean f2 = ih1Var.f(c23Var) | ih1Var.d(b02);
            Object P2 = ih1Var.P();
            Object obj = yb0.a;
            if (f2 || P2 == obj) {
                P2 = Boolean.valueOf(c23Var != null && c23Var.o());
                ih1Var.m0(P2);
            }
            Boolean bool = (Boolean) P2;
            bool.getClass();
            Object[] objArr = {c23Var, bool};
            boolean h2 = ih1Var.h(c23Var);
            Object P3 = ih1Var.P();
            if (h2 || P3 == obj) {
                P3 = new n((Object) c23Var, ne0Var, (byte) 25);
                ih1Var.m0(P3);
            }
            w83 a2 = zj6.a(s31.o, objArr, (pg1) P3, ih1Var, 6);
            boolean d2 = ih1Var.d(b02) | ih1Var.f(c23Var);
            Object P4 = ih1Var.P();
            if (d2 || P4 == obj) {
                if (c23Var != null && c23Var.x() != null) {
                    z2 = true;
                }
                P4 = Boolean.valueOf(z2);
                ih1Var.m0(P4);
            }
            d(ayVar, (List) a2.getValue(), ((Boolean) P4).booleanValue(), ih1Var, i3 & 14);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pw2(ayVar, i2, (byte) 7);
        }
    }

    public static final void u(ZonedDateTime zonedDateTime, ih1 ih1Var, int i2) {
        ih1Var.e0(-1570500814);
        byte b2 = 2;
        int i3 = (ih1Var.f(zonedDateTime) ? 4 : 2) | i2;
        boolean z2 = false;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            ot2 ot2Var = (ot2) ih1Var.j(a);
            ne0 ne0Var = null;
            k8 k8Var = ot2Var != null ? ot2Var.b : null;
            int b02 = b0(ih1Var);
            boolean f2 = ih1Var.f(k8Var) | ih1Var.d(b02);
            Object P2 = ih1Var.P();
            Object obj = yb0.a;
            Object obj2 = P2;
            if (f2 || P2 == obj) {
                Object valueOf = Boolean.valueOf(k8Var != null && k8Var.a());
                ih1Var.m0(valueOf);
                obj2 = valueOf;
            }
            Boolean bool = (Boolean) obj2;
            boolean booleanValue = bool.booleanValue();
            Object[] objArr = {k8Var, bool, zonedDateTime, Integer.valueOf(b02)};
            int i4 = i3 & 14;
            boolean h2 = (i4 == 4) | ih1Var.h(k8Var);
            Object P3 = ih1Var.P();
            Object obj3 = P3;
            if (h2 || P3 == obj) {
                Object fs1Var = new fs1(k8Var, zonedDateTime, ne0Var, z2 ? 1 : 0);
                ih1Var.m0(fs1Var);
                obj3 = fs1Var;
            }
            g(i4, ih1Var, zonedDateTime, (List) or4.S(s31.o, objArr, (pg1) obj3, ih1Var).getValue(), booleanValue || k8Var == null);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new yq1(zonedDateTime, i2, b2);
        }
    }

    public static final void v(int i2, ih1 ih1Var) {
        ih1 ih1Var2;
        ih1Var.e0(1378681370);
        boolean z2 = true;
        if (ih1Var.U(i2 & 1, i2 != 0)) {
            ot2 ot2Var = (ot2) ih1Var.j(a);
            ne0 ne0Var = null;
            k8 k8Var = ot2Var != null ? ot2Var.c : null;
            int b02 = b0(ih1Var);
            boolean f2 = ih1Var.f(k8Var) | ih1Var.d(b02);
            Object P2 = ih1Var.P();
            Object obj = yb0.a;
            if (f2 || P2 == obj) {
                P2 = Boolean.valueOf(k8Var != null && o35.y(k8Var.a, "android.permission.READ_CONTACTS") == 0);
                ih1Var.m0(P2);
            }
            Boolean bool = (Boolean) P2;
            boolean booleanValue = bool.booleanValue();
            Integer valueOf = Integer.valueOf(b02);
            boolean h2 = ih1Var.h(k8Var);
            Object P3 = ih1Var.P();
            if (h2 || P3 == obj) {
                P3 = new p((Object) k8Var, ne0Var, (byte) 13);
                ih1Var.m0(P3);
            }
            ih1Var2 = ih1Var;
            List list = (List) or4.R(s31.o, k8Var, bool, valueOf, (pg1) P3, ih1Var2, 6).getValue();
            if (!booleanValue && k8Var != null) {
                z2 = false;
            }
            m(list, z2, ih1Var2, 0);
        } else {
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u2 = ih1Var2.u();
        if (u2 != null) {
            u2.d = new se0(i2, (byte) 22);
        }
    }

    public static final void w(int i2, ih1 ih1Var) {
        ey3 u2;
        eb0 eb0Var;
        ih1Var.e0(-614835969);
        if (ih1Var.U(i2 & 1, i2 != 0)) {
            ot2 ot2Var = (ot2) ih1Var.j(a);
            x33 x33Var = ot2Var != null ? ot2Var.a : null;
            if (x33Var == null) {
                ih1Var.d0(1457269743);
                C(null, true, null, ih1Var, 438);
                ih1Var.q(false);
                u2 = ih1Var.u();
                if (u2 != null) {
                    eb0Var = new eb0(i2, (byte) 13);
                    u2.d = eb0Var;
                }
                return;
            }
            ih1Var.d0(1457350467);
            ih1Var.q(false);
            boolean h2 = ih1Var.h(x33Var);
            Object P2 = ih1Var.P();
            Object obj = yb0.a;
            if (h2 || P2 == obj) {
                P2 = new wq1(x33Var, (byte) 0);
                ih1Var.m0(P2);
            }
            b33.j(x33Var, null, (bg1) P2, ih1Var, 0);
            w83 C2 = o35.C(x33Var.f(), ih1Var);
            w83 C3 = o35.C(x33Var.a(), ih1Var);
            y4 y4Var = (y4) ih1Var.j(g5.a());
            boolean f2 = ih1Var.f(x33Var) | ih1Var.f(y4Var);
            Object P3 = ih1Var.P();
            if (f2 || P3 == obj) {
                P3 = new my3(x33Var, y4Var);
                ih1Var.m0(P3);
            }
            C((zb3) C2.getValue(), ((Boolean) C3.getValue()).booleanValue(), (my3) P3, ih1Var, 0);
        } else {
            ih1Var.X();
        }
        u2 = ih1Var.u();
        if (u2 != null) {
            eb0Var = new eb0(i2, (byte) 14);
            u2.d = eb0Var;
        }
    }

    public static final void x(int i2, ih1 ih1Var) {
        Object zmVar;
        ih1Var.e0(1693436674);
        if (ih1Var.U(i2 & 1, i2 != 0)) {
            ot2 ot2Var = (ot2) ih1Var.j(a);
            pg1 pg1Var = null;
            zn znVar = ot2Var != null ? ot2Var.d : null;
            boolean f2 = ih1Var.f(znVar);
            Object P2 = ih1Var.P();
            s31 s31Var = s31.o;
            Object obj = yb0.a;
            if (f2 || P2 == obj) {
                if (znVar == null || (zmVar = znVar.d) == null) {
                    zmVar = new zm(s31Var, (byte) 2);
                }
                P2 = zmVar;
                ih1Var.m0(P2);
            }
            w83 B2 = o35.B((ha1) P2, s31Var, ih1Var, 48, 2);
            Object U2 = kp0.U(ih1Var);
            List list = (List) B2.getValue();
            s32 s32Var = ot2Var != null ? ot2Var.e : null;
            if (znVar == null) {
                ih1Var.d0(486421943);
                ih1Var.q(false);
            } else {
                ih1Var.d0(486421944);
                boolean h2 = ih1Var.h(znVar) | ih1Var.f(U2);
                Object P3 = ih1Var.P();
                if (h2 || P3 == obj) {
                    P3 = new kk3((Object) znVar, U2, (byte) 23);
                    ih1Var.m0(P3);
                }
                pg1Var = (pg1) P3;
                ih1Var.q(false);
            }
            M(list, s32Var, pg1Var, ih1Var, 0);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new se0(i2, (byte) 21);
        }
    }

    public static final void y(ZonedDateTime zonedDateTime, ih1 ih1Var, int i2) {
        ih1Var.e0(246896066);
        int i3 = (ih1Var.f(zonedDateTime) ? 4 : 2) | i2;
        byte b2 = 0;
        boolean z2 = true;
        z2 = true;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            ot2 ot2Var = (ot2) ih1Var.j(a);
            ne0 ne0Var = null;
            k8 k8Var = ot2Var != null ? ot2Var.b : null;
            int b02 = b0(ih1Var);
            boolean f2 = ih1Var.f(k8Var) | ih1Var.d(b02);
            Object P2 = ih1Var.P();
            Object obj = yb0.a;
            Object obj2 = P2;
            if (f2 || P2 == obj) {
                Object valueOf = Boolean.valueOf(k8Var != null && k8Var.a());
                ih1Var.m0(valueOf);
                obj2 = valueOf;
            }
            Boolean bool = (Boolean) obj2;
            boolean booleanValue = bool.booleanValue();
            Object[] objArr = {k8Var, bool, zonedDateTime, Integer.valueOf(b02)};
            boolean h2 = ((i3 & 14) == 4) | ih1Var.h(k8Var);
            Object P3 = ih1Var.P();
            Object obj3 = P3;
            if (h2 || P3 == obj) {
                Object fs1Var = new fs1(k8Var, zonedDateTime, ne0Var, z2 ? (byte) 1 : (byte) 0);
                ih1Var.m0(fs1Var);
                obj3 = fs1Var;
            }
            List list = (List) or4.S(s31.o, objArr, (pg1) obj3, ih1Var).getValue();
            if (!booleanValue && k8Var != null) {
                z2 = false;
            }
            P((i3 << 6) & 896, ih1Var, zonedDateTime, list, z2);
        } else {
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new yq1(zonedDateTime, i2, b2);
        }
    }

    public static final void z(final d52 d52Var, final String str, final float f2, long j2, Object obj, final zf1 zf1Var, ih1 ih1Var, final int i2, final int i3) {
        final Object obj2;
        int i4;
        final long j3;
        long j4;
        ih1Var.e0(-809266151);
        int i5 = (ih1Var.f(d52Var) ? 4 : 2) | i2 | (ih1Var.f(str) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i5 |= ih1Var.c(f2) ? 256 : 128;
        }
        int i6 = i5 | (((i3 & 8) == 0 && ih1Var.e(j2)) ? 2048 : 1024);
        int i7 = i3 & 16;
        if (i7 != 0) {
            i4 = i6 | 24576;
            obj2 = obj;
        } else {
            obj2 = obj;
            i4 = i6 | (ih1Var.h(obj2) ? 16384 : 8192);
        }
        int i8 = i4 | (ih1Var.h(zf1Var) ? 131072 : 65536);
        if (ih1Var.U(i8 & 1, (74899 & i8) != 74898)) {
            ih1Var.Z();
            if ((i2 & 1) == 0 || ih1Var.B()) {
                if ((i3 & 8) != 0) {
                    j4 = ((b80) ih1Var.j(vd0.a)).a;
                    i8 &= -7169;
                } else {
                    j4 = j2;
                }
                if (i7 != 0) {
                    obj2 = null;
                }
            } else {
                ih1Var.X();
                if ((i3 & 8) != 0) {
                    i8 &= -7169;
                }
                j4 = j2;
            }
            ih1Var.r();
            Object P2 = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P2 == g70Var) {
                P2 = ru3.e(ih1Var);
            }
            u73 u73Var = (u73) P2;
            Object P3 = ih1Var.P();
            if (P3 == g70Var) {
                P3 = ru3.f(0, ih1Var);
            }
            qm3 qm3Var = (qm3) P3;
            float f3 = ((ey0) or4.I(new ey0(f2), new ey0(T))).o;
            d53 d53Var = d53.a;
            g53 k2 = th4.k(d53Var, f3);
            t34 t34Var = new t34(0);
            boolean z2 = (i8 & 458752) == 131072;
            Object P4 = ih1Var.P();
            if (z2 || P4 == g70Var) {
                P4 = new ti1(zf1Var, qm3Var, (byte) 10);
                ih1Var.m0(P4);
            }
            g53 o2 = e44.o(k2, u73Var, false, t34Var, (zf1) P4, 12);
            boolean z3 = (i8 & 112) == 32;
            Object P5 = ih1Var.P();
            if (z3 || P5 == g70Var) {
                P5 = new ti(str, (byte) 28);
                ih1Var.m0(P5);
            }
            g53 b2 = va4.b(o2, false, (bg1) P5);
            i33 c2 = wz.c(g70.t, false);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l2 = ih1Var.l();
            g53 U2 = w70.U(ih1Var, b2);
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
            long j5 = j4;
            r32.a(d52Var, null, cr4.b(o35.O(th4.k(d53Var, f2), u73Var), new dm3(Integer.valueOf(qm3Var.h()), obj2)), j5, ih1Var, (i8 & 14) | 48 | (i8 & 7168), 0);
            ih1Var.q(true);
            j3 = j5;
        } else {
            ih1Var.X();
            j3 = j2;
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1() { // from class: cs1
                @Override // defpackage.pg1
                public final Object f(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    ps1.z(d52.this, str, f2, j3, obj2, zf1Var, (ih1) obj3, e44.Z(i2 | 1), i3);
                    return t45.a;
                }
            };
        }
    }
}
