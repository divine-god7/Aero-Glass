package defpackage;

import android.content.res.Configuration;
import android.os.Looper;
import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class dh6 {
    /* JADX WARN: Removed duplicated region for block: B:30:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(defpackage.l40 r49, defpackage.rx4 r50, defpackage.zf1 r51, defpackage.g53 r52, defpackage.ih1 r53, int r54) {
        /*
            Method dump skipped, instructions count: 908
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh6.a(l40, rx4, zf1, g53, ih1, int):void");
    }

    public static final void b(dx4 dx4Var, ih1 ih1Var, int i) {
        dx4 dx4Var2;
        ih1 ih1Var2;
        w83 w83Var;
        ai0 ai0Var;
        w83 w83Var2;
        y4 y4Var;
        int i2;
        int i3;
        String e;
        int i4;
        dx4Var.getClass();
        ih1Var.e0(371440858);
        int i5 = (ih1Var.f(dx4Var) ? 4 : 2) | i;
        byte b = 1;
        byte b2 = 0;
        if (ih1Var.U(i5 & 1, (i5 & 3) != 2)) {
            w83 l = u42.l(dx4Var.k, ih1Var, 0, 7);
            y4 y4Var2 = (y4) ih1Var.j(g5.a);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                P = kp0.y(ih1Var);
                ih1Var.m0(P);
            }
            ai0 ai0Var2 = (ai0) P;
            Object P2 = ih1Var.P();
            ne0 ne0Var = null;
            if (P2 == g70Var) {
                P2 = ux5.x(null);
                ih1Var.m0(P2);
            }
            w83 w83Var3 = (w83) P2;
            int i6 = i5 & 14;
            boolean z = i6 == 4;
            Object P3 = ih1Var.P();
            if (z || P3 == g70Var) {
                P3 = new j8(dx4Var, ne0Var, (byte) 17);
                ih1Var.m0(P3);
            }
            kp0.n((pg1) P3, ih1Var, dx4Var);
            boolean f = (i6 == 4) | ih1Var.f(l) | ih1Var.h(ai0Var2) | ih1Var.h(y4Var2);
            Object P4 = ih1Var.P();
            if (f || P4 == g70Var) {
                w83Var = w83Var3;
                l9 l9Var = new l9((Object) ai0Var2, (Object) l, (Object) w83Var, (Object) dx4Var, (Object) y4Var2, (byte) 18);
                ai0Var = ai0Var2;
                w83Var2 = l;
                y4Var = y4Var2;
                ih1Var.m0(l9Var);
                P4 = l9Var;
            } else {
                y4Var = y4Var2;
                ai0Var = ai0Var2;
                w83Var = w83Var3;
                w83Var2 = l;
            }
            bg1 bg1Var = (bg1) P4;
            t61.c(ho4.d(2131755734, ih1Var), ho4.d(2131755735, ih1Var), d7.I(-748075879, new il(w83Var2, b), ih1Var), ih1Var, 384);
            String d = ho4.d(2131755734, ih1Var);
            rx4 rx4Var = (rx4) w83Var2.getValue();
            hx4 hx4Var = (hx4) w83Var.getValue();
            ow4 ow4Var = rx4Var.a;
            boolean z2 = rx4Var.b;
            if (hx4Var instanceof fx4) {
                ih1Var.d0(788666131);
                int ordinal = ((fx4) hx4Var).a.ordinal();
                if (ordinal == 0) {
                    i4 = 2131755740;
                } else if (ordinal == 1) {
                    i4 = 2131755739;
                } else {
                    if (ordinal != 2) {
                        g24.c();
                        return;
                    }
                    i4 = 2131755741;
                }
                e = ho4.d(i4, ih1Var);
                ih1Var.q(false);
            } else {
                if (x92.j(hx4Var, gx4.a)) {
                    i2 = 788678465;
                    i3 = 2131755742;
                } else {
                    ow4 ow4Var2 = rx4Var.a;
                    if (ow4Var2 != null ? ow4Var2.b.isEmpty() : rx4Var.c) {
                        i2 = 788681653;
                        i3 = 2131755750;
                    } else if (ow4Var == null && z2) {
                        i2 = 788684990;
                        i3 = 2131755747;
                    } else if (ow4Var == null) {
                        i2 = 788688056;
                        i3 = 2131755745;
                    } else if (z2) {
                        ih1Var.d0(788690896);
                        String str = ow4Var.a;
                        try {
                            String format = LocalDate.parse(str).format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM).withLocale(((Configuration) ih1Var.j(e7.a)).getLocales().get(0)));
                            format.getClass();
                            str = format;
                        } catch (DateTimeParseException unused) {
                        }
                        e = ho4.e(2131755746, new Object[]{str}, ih1Var);
                        ih1Var.q(false);
                    } else {
                        i2 = 788694167;
                        i3 = 2131755743;
                    }
                }
                e = ru3.l(ih1Var, i2, i3, ih1Var, false);
            }
            vl1.d(kp0.V(d53.a, "settingsThemesPage"), d, e, 0.0f, d7.I(-1357854794, new um0(w83Var2, bg1Var), ih1Var), ih1Var, 24582, 8);
            if (((rx4) w83Var2.getValue()).e != null) {
                ih1Var.d0(1761235819);
                ai0 ai0Var3 = ai0Var;
                dx4Var2 = dx4Var;
                ih1Var2 = ih1Var;
                vl1.d(null, null, ho4.d(2131755749, ih1Var), 0.0f, d7.I(-204295919, new px4(ai0Var3, dx4Var, y4Var, w83Var2, (byte) 0), ih1Var), ih1Var2, 24576, 11);
                ih1Var2.q(false);
            } else {
                dx4Var2 = dx4Var;
                ih1Var2 = ih1Var;
                ih1Var2.d0(1761755720);
                ih1Var2.q(false);
            }
        } else {
            dx4Var2 = dx4Var;
            ih1Var2 = ih1Var;
            ih1Var2.X();
        }
        ey3 u = ih1Var2.u();
        if (u != null) {
            u.d = new qx4(dx4Var2, i, b2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c(rx4 rx4Var, ih1 ih1Var, int i) {
        byte b;
        char c;
        Object obj;
        d53 d53Var;
        sf2 sf2Var;
        float f;
        eb0 eb0Var;
        eb0 eb0Var2 = c53.r;
        eb0 eb0Var3 = c53.u;
        eb0 eb0Var4 = c53.s;
        eb0 eb0Var5 = c53.t;
        ih1Var.e0(-1226856034);
        char c2 = 2;
        int i2 = (ih1Var.h(rx4Var) ? 4 : 2) | i;
        byte b2 = 1;
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            ow4 ow4Var = rx4Var.a;
            List list = ow4Var != null ? ow4Var.b : null;
            if (list == null) {
                list = s31.o;
            }
            List list2 = list;
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    c = c2;
                    obj = null;
                    break;
                } else {
                    obj = it.next();
                    c = c2;
                    if (((l40) obj).a.equals(rx4Var.e)) {
                        break;
                    } else {
                        c2 = c;
                    }
                }
            }
            l40 l40Var = (l40) obj;
            if (l40Var == null) {
                l40Var = (l40) v70.w0(list);
            }
            l40 l40Var2 = l40Var;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (!x92.j((l40) obj2, l40Var2)) {
                    arrayList.add(obj2);
                }
            }
            int i3 = 3;
            l40[] l40VarArr = new l40[3];
            l40VarArr[0] = v70.x0(0, arrayList);
            l40VarArr[1] = l40Var2;
            l40VarArr[c] = v70.x0(1, arrayList);
            ArrayList u0 = aq.u0(l40VarArr);
            g53 E = u42.E(th4.c, 0.0f, 14.0f, 1);
            u44 a = t44.a(new np(12.0f, true, new jp(b2)), g70.z, ih1Var, 54);
            int hashCode = Long.hashCode(ih1Var.T);
            to3 l = ih1Var.l();
            g53 U = w70.U(ih1Var, E);
            sb0.d.getClass();
            ih1Var.g0();
            boolean z = ih1Var.S;
            sf2 sf2Var2 = gl2.g0;
            if (z) {
                ih1Var.k(sf2Var2);
            } else {
                ih1Var.p0();
            }
            lo4.d(eb0Var5, ih1Var, a);
            lo4.d(eb0Var4, ih1Var, l);
            lo4.d(eb0Var3, ih1Var, Integer.valueOf(hashCode));
            lo4.c(ih1Var);
            lo4.d(eb0Var2, ih1Var, U);
            boolean isEmpty = u0.isEmpty();
            d53 d53Var2 = d53.a;
            float f2 = 0.46153846f;
            if (isEmpty) {
                ih1Var.d0(983478980);
                int i4 = 0;
                while (i4 < i3) {
                    wz.a(b33.p(d7.g(sv0.b(th4.b(d53Var2, i4 == b2 ? 1.0f : 0.82f), 0.46153846f), q44.a(16.0f)), b80.b(0.22f, b80.d), e44.c), ih1Var, 0);
                    i4++;
                    d53Var2 = d53Var2;
                    i3 = 3;
                    b2 = 1;
                }
                d53Var = d53Var2;
                ih1Var.q(false);
            } else {
                d53Var = d53Var2;
                ih1Var.d0(983874912);
                ih1Var.q(false);
            }
            ih1Var.d0(1832854213);
            int size = u0.size();
            int i5 = 0;
            while (i5 < size) {
                int i6 = i5 + 1;
                l40 l40Var3 = (l40) u0.get(i5);
                z8 i7 = i((File) rx4Var.g.get(l40Var3.a), ih1Var);
                float f3 = l40Var3.equals(l40Var2) ? 1.0f : 0.82f;
                d53 d53Var3 = d53Var;
                l40 l40Var4 = l40Var2;
                ArrayList arrayList2 = u0;
                g53 o = b33.o(d7.g(sv0.b(th4.b(d53Var3, f3), f2), q44.a(16.0f)), j(l40Var3), null, 6);
                i33 c3 = wz.c(g70.p, false);
                int hashCode2 = Long.hashCode(ih1Var.T);
                to3 l2 = ih1Var.l();
                g53 U2 = w70.U(ih1Var, o);
                sb0.d.getClass();
                ih1Var.g0();
                if (ih1Var.S) {
                    ih1Var.k(sf2Var2);
                } else {
                    ih1Var.p0();
                }
                lo4.d(eb0Var5, ih1Var, c3);
                lo4.d(eb0Var4, ih1Var, l2);
                lo4.d(eb0Var3, ih1Var, Integer.valueOf(hashCode2));
                lo4.c(ih1Var);
                lo4.d(eb0Var2, ih1Var, U2);
                if (i7 == null) {
                    ih1Var.d0(1974440101);
                    ih1Var.q(false);
                    d53Var = d53Var3;
                    sf2Var = sf2Var2;
                    eb0Var = eb0Var2;
                    f = 0.46153846f;
                } else {
                    ih1Var.d0(1974440102);
                    sf2Var = sf2Var2;
                    d53Var = d53Var3;
                    f = 0.46153846f;
                    eb0Var = eb0Var2;
                    o35.e(i7, th4.c, ae0.a, 0.0f, null, ih1Var, 25008, 232);
                    ih1Var.q(false);
                }
                ih1Var.q(true);
                i5 = i6;
                f2 = f;
                l40Var2 = l40Var4;
                u0 = arrayList2;
                eb0Var2 = eb0Var;
                sf2Var2 = sf2Var;
            }
            b = 1;
            ih1Var.q(false);
            ih1Var.q(true);
        } else {
            b = 1;
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new qx4(rx4Var, i, b);
        }
    }

    public static Object d(t67 t67Var) {
        o35.s("Must not be called on the main application thread");
        Looper myLooper = Looper.myLooper();
        if (myLooper != null && Objects.equals(myLooper.getThread().getName(), "GoogleApiHandler")) {
            kp.w("Must not be called on GoogleApiHandler thread.");
            return null;
        }
        if (t67Var.i()) {
            return l(t67Var);
        }
        tz5 tz5Var = new tz5((byte) 20);
        Executor executor = ns4.b;
        t67Var.d(executor, tz5Var);
        t67Var.c(executor, tz5Var);
        t67Var.b.a(new me6(executor, tz5Var));
        t67Var.p();
        ((CountDownLatch) tz5Var.p).await();
        return l(t67Var);
    }

    public static Object e(t67 t67Var, long j) {
        o35.s("Must not be called on the main application thread");
        Looper myLooper = Looper.myLooper();
        if (myLooper != null && Objects.equals(myLooper.getThread().getName(), "GoogleApiHandler")) {
            kp.w("Must not be called on GoogleApiHandler thread.");
            return null;
        }
        o35.u(t67Var, "Task must not be null");
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        o35.u(timeUnit, "TimeUnit must not be null");
        if (t67Var.i()) {
            return l(t67Var);
        }
        tz5 tz5Var = new tz5((byte) 20);
        Executor executor = ns4.b;
        t67Var.d(executor, tz5Var);
        t67Var.c(executor, tz5Var);
        t67Var.b.a(new me6(executor, tz5Var));
        t67Var.p();
        if (((CountDownLatch) tz5Var.p).await(j, timeUnit)) {
            return l(t67Var);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    public static t67 f(Executor executor, Callable callable) {
        o35.u(executor, "Executor must not be null");
        t67 t67Var = new t67();
        executor.execute(new p27(t67Var, callable, (byte) 3));
        return t67Var;
    }

    public static t67 g(Exception exc) {
        t67 t67Var = new t67();
        t67Var.n(exc);
        return t67Var;
    }

    public static t67 h(Object obj) {
        t67 t67Var = new t67();
        t67Var.l(obj);
        return t67Var;
    }

    public static final z8 i(File file, ih1 ih1Var) {
        boolean h = ih1Var.h(file);
        Object P = ih1Var.P();
        ne0 ne0Var = null;
        if (h || P == yb0.a) {
            P = new oj4(file, ne0Var, (byte) 5);
            ih1Var.m0(P);
        }
        return (z8) or4.P(null, file, (pg1) P, ih1Var, 6).getValue();
    }

    public static final bs2 j(l40 l40Var) {
        Integer num = l40Var.e;
        long b = num != null ? x92.b(num.intValue()) : b80.c;
        return o63.u(w70.R(new b80(b), new b80(b80.b(0.55f, b))), 0.0f, 0.0f, 14);
    }

    public static t67 k(List list) {
        if (list == null || list.isEmpty()) {
            return h(null);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((t67) it.next()) == null) {
                kp.t("null tasks are not accepted");
                return null;
            }
        }
        t67 t67Var = new t67();
        zq5 zq5Var = new zq5(list.size(), t67Var);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            t67 t67Var2 = (t67) it2.next();
            l57 l57Var = ns4.b;
            t67Var2.d(l57Var, zq5Var);
            t67Var2.c(l57Var, zq5Var);
            t67Var2.b.a(new me6(l57Var, zq5Var));
            t67Var2.p();
        }
        return t67Var;
    }

    public static Object l(t67 t67Var) {
        if (t67Var.j()) {
            return t67Var.h();
        }
        if (t67Var.d) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(t67Var.g());
    }
}
