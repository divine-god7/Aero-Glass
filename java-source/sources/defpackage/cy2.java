package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.VibrationAttributes;
import android.os.VibrationEffect;
import android.os.Vibrator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class cy2 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ cy2(Object obj, Object obj2, Object obj3, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }

    private final Object d(Object obj) {
        String str = (String) this.p;
        bg1 bg1Var = (bg1) this.q;
        uq1 uq1Var = (uq1) this.r;
        hb4 hb4Var = (hb4) obj;
        hb4Var.getClass();
        eb4.d(hb4Var, str);
        eb4.j(hb4Var, 0);
        eb4.c(hb4Var, null, new oc5(bg1Var, uq1Var, (byte) 1));
        return t45.a;
    }

    private final Object g(Object obj) {
        q72 q72Var = (q72) this.p;
        y4 y4Var = (y4) this.q;
        w83 w83Var = (w83) this.r;
        ((fr2) obj).getClass();
        if (((Boolean) w83Var.getValue()).booleanValue() && q72Var != null) {
            w83Var.setValue(Boolean.FALSE);
            y4Var.a(t57.w(ro3.w, q72Var.o(), 12));
        }
        return new os1((byte) 2);
    }

    private final Object h(Object obj) {
        y4 y4Var = (y4) this.p;
        jk5 jk5Var = (jk5) this.q;
        w83 w83Var = (w83) this.r;
        p12 p12Var = (p12) obj;
        p12Var.getClass();
        if (!((vj5) w83Var.getValue()).e) {
            Map singletonMap = Collections.singletonMap("action", "drag");
            singletonMap.getClass();
            y4Var.a(new c5("folder_close", singletonMap));
        }
        jk5Var.a0(p12Var);
        return t45.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, ne0] */
    /* JADX WARN: Type inference failed for: r12v4 */
    @Override // defpackage.bg1
    public final Object k(Object obj) {
        Object g;
        int i;
        int i2;
        boolean areAllPrimitivesSupported;
        VibrationEffect.Composition startComposition;
        VibrationEffect.Composition addPrimitive;
        VibrationEffect.Composition addPrimitive2;
        VibrationEffect compose;
        VibrationAttributes createForUsage;
        vp2 vp2Var;
        qg qgVar;
        Integer e;
        Integer d;
        Integer d2;
        Integer e2;
        qv4 qv4Var;
        qv4 qv4Var2;
        rv4 rv4Var;
        rv4 rv4Var2;
        qv4 qv4Var3;
        qv4 qv4Var4;
        rv4 rv4Var3;
        rv4 rv4Var4;
        Integer d3;
        Integer e3;
        Integer e4;
        Integer d4;
        c23 c23Var;
        byte b = this.o;
        byte b2 = 7;
        final byte b3 = 2;
        byte b4 = 3;
        bv4 bv4Var = null;
        r12 = null;
        bv4 bv4Var2 = null;
        r12 = null;
        r12 = null;
        Vibrator vibrator = null;
        final byte b5 = 0;
        t45 t45Var = t45.a;
        int i3 = 8;
        Object obj2 = this.r;
        Object obj3 = this.q;
        Object obj4 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                eb4.c(hb4Var, (String) obj4, new by2((lu2) obj3, (sz2) obj2, b3));
                return t45Var;
            case 1:
                f73 f73Var = (f73) obj3;
                ez3 ez3Var = (ez3) obj2;
                if (((Set) obj4).contains(obj) && (g = f73Var.b.g(obj)) != null) {
                    if (g instanceof r83) {
                        r83 r83Var = (r83) g;
                        Object[] objArr = r83Var.b;
                        long[] jArr = r83Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i4 = 0;
                            while (true) {
                                long j = jArr[i4];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i5 = 8 - ((~(i4 - length)) >>> 31);
                                    for (int i6 = 0; i6 < i5; i6++) {
                                        if ((255 & j) < 128) {
                                            pb4 pb4Var = (pb4) objArr[(i4 << 3) + i6];
                                            Object obj5 = ez3Var.o;
                                            Object obj6 = obj5;
                                            if (obj5 == null) {
                                                ArrayList arrayList = new ArrayList();
                                                ez3Var.o = arrayList;
                                                obj6 = arrayList;
                                            }
                                            ((List) obj6).add(pb4Var);
                                        }
                                        j >>= i3;
                                    }
                                    i = i3;
                                    if (i5 != i) {
                                    }
                                } else {
                                    i = i3;
                                }
                                if (i4 != length) {
                                    i4++;
                                    i3 = i;
                                }
                            }
                        }
                    } else {
                        pb4 pb4Var2 = (pb4) g;
                        Object obj7 = ez3Var.o;
                        Object obj8 = obj7;
                        if (obj7 == null) {
                            ArrayList arrayList2 = new ArrayList();
                            ez3Var.o = arrayList2;
                            obj8 = arrayList2;
                        }
                        ((List) obj8).add(pb4Var2);
                    }
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                si1 si1Var = (si1) obj4;
                xe4 xe4Var = (xe4) obj3;
                ym4 ym4Var = (ym4) obj2;
                vy3 vy3Var = (vy3) obj;
                vy3Var.getClass();
                si1Var.getClass();
                Float L = e44.L(si1Var, vy3Var, null);
                if (L != null) {
                    return Float.valueOf((1.0f - ((Number) ym4Var.l.d()).floatValue()) * (1.0f - (ym4Var.c().compareTo(yf3.r) >= 0 ? b33.x(((Float.intBitsToFloat((int) (vy3Var.c() & 4294967295L)) / xe4Var.b) - 0.55f) / 0.45f, 0.0f, 1.0f) * 0.55f : 0.0f)) * ((Number) ym4Var.d.d()).floatValue() * L.floatValue());
                }
                return null;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ym4 ym4Var2 = (ym4) obj3;
                x42 x42Var = (x42) obj2;
                h01 h01Var = (h01) obj;
                h01Var.getClass();
                float floatValue = ((Number) ((re) obj4).d()).floatValue();
                if (floatValue > 0.0f) {
                    qc3 qc3Var = (qc3) ym4Var2.m.getValue();
                    r12 = (qc3Var.a & 9223372034707292159L) != 9205357640488583168L ? qc3Var : 0;
                    long o0 = r12 != 0 ? r12.a : h01Var.o0();
                    sk L2 = h01Var.L();
                    long t = L2.t();
                    L2.i().o();
                    try {
                        m04 m04Var = (m04) L2.o;
                        m04Var.s(Float.intBitsToFloat((int) (o0 >> 32)), Float.intBitsToFloat((int) (o0 & 4294967295L)));
                        sk skVar = (sk) m04Var.p;
                        m04Var.q(Float.intBitsToFloat((int) (skVar.t() >> 32)) * 0.7f, Float.intBitsToFloat((int) (skVar.t() >> 32)) * 0.3f, 0L);
                        h01.s0(h01Var, x42Var.b, 1.0f, 0L, floatValue * 0.1f, 112);
                    } finally {
                        ru3.w(L2, t);
                    }
                }
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ve4 ve4Var = (ve4) obj4;
                w83 w83Var = (w83) obj3;
                w83 w83Var2 = (w83) obj2;
                Boolean bool = (Boolean) obj;
                bool.getClass();
                if (!((Boolean) w83Var.getValue()).booleanValue()) {
                    w83Var.setValue(Boolean.TRUE);
                    Vibrator vibrator2 = ve4Var.b;
                    if (vibrator2 != null && Build.VERSION.SDK_INT >= 30 && vibrator2.hasVibrator()) {
                        vibrator = vibrator2;
                    }
                    if (vibrator != null && (i2 = Build.VERSION.SDK_INT) >= 30) {
                        areAllPrimitivesSupported = vibrator.areAllPrimitivesSupported(4, 1);
                        if (areAllPrimitivesSupported) {
                            startComposition = VibrationEffect.startComposition();
                            addPrimitive = startComposition.addPrimitive(4, 0.7f);
                            addPrimitive2 = addPrimitive.addPrimitive(1, 1.0f);
                            compose = addPrimitive2.compose();
                            compose.getClass();
                            try {
                                if (i2 >= 33) {
                                    createForUsage = VibrationAttributes.createForUsage(18);
                                    vibrator.vibrate(compose, createForUsage);
                                } else {
                                    vibrator.vibrate(compose);
                                }
                            } catch (SecurityException unused) {
                            }
                            ((pg1) w83Var2.getValue()).f(we4.r, bool);
                        }
                    }
                    ve4Var.a.performHapticFeedback(0);
                    ((pg1) w83Var2.getValue()).f(we4.r, bool);
                }
                return t45Var;
            case 5:
                String str = (String) obj3;
                w83 w83Var3 = (w83) obj2;
                hb4 hb4Var2 = (hb4) obj;
                hb4Var2.getClass();
                eb4.j(hb4Var2, 0);
                eb4.d(hb4Var2, (String) obj4);
                eb4.c(hb4Var2, str, new by1(w83Var3, (byte) 12));
                eb4.f(hb4Var2, w70.Q(new bl0(str, new by1(w83Var3, (byte) 13))));
                return t45Var;
            case 6:
                ym4 ym4Var3 = (ym4) obj4;
                w83 w83Var4 = (w83) obj2;
                if (ym4Var3.c() == ((yf3) obj3)) {
                    if (((Number) ym4Var3.c.d()).floatValue() >= (ym4Var3.a ? 0.1f : 1.6f)) {
                        jp jpVar = rf3.a;
                        ((zf1) w83Var4.getValue()).a();
                    }
                }
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                cz3 cz3Var = (cz3) obj4;
                ve4 ve4Var2 = (ve4) obj3;
                ym4 ym4Var4 = (ym4) obj2;
                re reVar = (re) obj;
                int floor = (int) Math.floor(((Number) reVar.d()).floatValue() * 10.0f);
                if (floor > cz3Var.o) {
                    cz3Var.o = floor;
                    float floatValue2 = ((Number) reVar.d()).floatValue();
                    ve4Var2.getClass();
                    ve4Var2.b((b33.x(floatValue2, 0.0f, 1.0f) * 0.8f) + 0.2f);
                    float floatValue3 = ((Number) reVar.d()).floatValue();
                    ym4Var4.s[ym4Var4.u] = ym4Var4.n.h();
                    float[] fArr = ym4Var4.t;
                    int i7 = ym4Var4.u;
                    fArr[i7] = floatValue3;
                    ym4Var4.u = (i7 + 1) % 8;
                }
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                h77 h77Var = (h77) obj4;
                g24 g24Var = (g24) obj3;
                az3 az3Var = (az3) obj2;
                xs3 xs3Var = (xs3) obj;
                long j2 = xs3Var.c;
                tu4 tu4Var = (tu4) h77Var.d;
                if (tu4Var.i() && tu4Var.l().a.p.length() != 0 && (vp2Var = tu4Var.d) != null && vp2Var.d() != null) {
                    h77Var.g(tu4Var.l(), j2, false, g24Var);
                    b5 = 1;
                }
                if (b5 != 0) {
                    xs3Var.a();
                    az3Var.o = true;
                }
                return t45Var;
            case 9:
                y4 y4Var = (y4) obj3;
                bg1 bg1Var = (bg1) obj2;
                String str2 = (String) obj;
                if (!x92.j(str2, (String) obj4)) {
                    y4Var.a(new c5("setting_change", v23.Z(new dm3("setting", "language"), new dm3("value", str2 == null ? "system" : str2), new dm3("source", "settings"))));
                    bg1Var.k(str2);
                }
                return t45Var;
            case 10:
                bk bkVar = (bk) obj4;
                nu nuVar = (nu) obj3;
                w83 w83Var5 = (w83) obj2;
                hb4 hb4Var3 = (hb4) obj;
                hb4Var3.getClass();
                eb4.d(hb4Var3, bkVar.b);
                eb4.j(hb4Var3, 0);
                eb4.c(hb4Var3, null, new il4(nuVar, bkVar, w83Var5, r13));
                pg1 pg1Var = (pg1) nuVar.j;
                if (pg1Var != null) {
                    hb4Var3.b(sa4.c, new r1(null, new yl(pg1Var, bkVar, w83Var5, b2)));
                }
                return t45Var;
            case 11:
                hm4 hm4Var = (hm4) obj4;
                af1 af1Var = (af1) obj;
                af1Var.getClass();
                kp0.M(x92.D(hm4Var), null, new pj4(hm4Var, af1Var, (ne0) r12, b4), 3);
                Map singletonMap = Collections.singletonMap("action", "unpin");
                singletonMap.getClass();
                ((y4) obj3).a(new c5("shortcut_pin", singletonMap));
                ((w83) obj2).setValue(null);
                return t45Var;
            case w17.c /* 12 */:
                az3 az3Var2 = (az3) obj4;
                qg qgVar2 = (qg) obj3;
                kk4 kk4Var = (kk4) obj2;
                qg qgVar3 = (qg) obj;
                if (az3Var2.o) {
                    Object obj9 = qgVar3.a;
                    int i8 = qgVar3.c;
                    int i9 = qgVar3.b;
                    if ((obj9 instanceof kk4) && i9 == qgVar2.b && i8 == qgVar2.c) {
                        if (kk4Var == null) {
                            kk4Var = new kk4(0L, 0L, (qe1) null, (me1) null, (ne1) null, (pd1) null, (String) null, 0L, (jx) null, (dv4) null, (du2) null, 0L, (yt4) null, (mf4) null, 65535);
                        }
                        qgVar = new qg(i9, i8, kk4Var);
                        az3Var2.o = qgVar2.equals(qgVar3);
                        return qgVar;
                    }
                }
                qgVar = qgVar3;
                az3Var2.o = qgVar2.equals(qgVar3);
                return qgVar;
            case 13:
                bg1 bg1Var2 = (bg1) obj3;
                jv4 jv4Var = (jv4) ((ez3) obj2).o;
                bv4 f = ((q72) obj4).f((List) obj);
                if (jv4Var != null) {
                    jv4Var.a(null, f);
                }
                bg1Var2.k(f);
                return t45Var;
            case 14:
                eu4 eu4Var = (eu4) obj3;
                az3 az3Var3 = (az3) obj2;
                gu4 gu4Var = (gu4) obj;
                byte b6 = 22;
                switch (((fd2) obj4).ordinal()) {
                    case u42.s /* 0 */:
                        gu4Var.e.a = null;
                        if (gu4Var.g.p.length() > 0) {
                            if (aw4.c(gu4Var.f)) {
                                gu4Var.i();
                                break;
                            } else {
                                boolean f2 = gu4Var.f();
                                long j3 = gu4Var.f;
                                if (f2) {
                                    int f3 = aw4.f(j3);
                                    gu4Var.q(f3, f3);
                                    break;
                                } else {
                                    int e5 = aw4.e(j3);
                                    gu4Var.q(e5, e5);
                                    break;
                                }
                            }
                        }
                        break;
                    case 1:
                        gu4Var.e.a = null;
                        if (gu4Var.g.p.length() > 0) {
                            if (aw4.c(gu4Var.f)) {
                                gu4Var.m();
                                break;
                            } else {
                                boolean f4 = gu4Var.f();
                                long j4 = gu4Var.f;
                                if (f4) {
                                    int e6 = aw4.e(j4);
                                    gu4Var.q(e6, e6);
                                    break;
                                } else {
                                    int f5 = aw4.f(j4);
                                    gu4Var.q(f5, f5);
                                    break;
                                }
                            }
                        }
                        break;
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        zv4 zv4Var = gu4Var.e;
                        zv4Var.a = null;
                        rg rgVar = gu4Var.g;
                        String str3 = rgVar.p;
                        String str4 = rgVar.p;
                        if (str3.length() > 0) {
                            if (gu4Var.f()) {
                                zv4Var.a = null;
                                if (str4.length() > 0 && (d = gu4Var.d()) != null) {
                                    int intValue = d.intValue();
                                    gu4Var.q(intValue, intValue);
                                    break;
                                }
                            } else {
                                zv4Var.a = null;
                                if (str4.length() > 0 && (e = gu4Var.e()) != null) {
                                    int intValue2 = e.intValue();
                                    gu4Var.q(intValue2, intValue2);
                                    break;
                                }
                            }
                        }
                        break;
                    case su3.INTEGER_FIELD_NUMBER /* 3 */:
                        zv4 zv4Var2 = gu4Var.e;
                        zv4Var2.a = null;
                        rg rgVar2 = gu4Var.g;
                        String str5 = rgVar2.p;
                        String str6 = rgVar2.p;
                        if (str5.length() > 0) {
                            if (gu4Var.f()) {
                                zv4Var2.a = null;
                                if (str6.length() > 0 && (e2 = gu4Var.e()) != null) {
                                    int intValue3 = e2.intValue();
                                    gu4Var.q(intValue3, intValue3);
                                    break;
                                }
                            } else {
                                zv4Var2.a = null;
                                if (str6.length() > 0 && (d2 = gu4Var.d()) != null) {
                                    int intValue4 = d2.intValue();
                                    gu4Var.q(intValue4, intValue4);
                                    break;
                                }
                            }
                        }
                        break;
                    case su3.LONG_FIELD_NUMBER /* 4 */:
                        gu4Var.j();
                        break;
                    case 5:
                        gu4Var.l();
                        break;
                    case 6:
                        gu4Var.o();
                        break;
                    case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                        gu4Var.n();
                        break;
                    case su3.BYTES_FIELD_NUMBER /* 8 */:
                        gu4Var.e.a = null;
                        if (gu4Var.g.p.length() > 0) {
                            if (gu4Var.f()) {
                                gu4Var.o();
                                break;
                            } else {
                                gu4Var.n();
                                break;
                            }
                        }
                        break;
                    case 9:
                        gu4Var.e.a = null;
                        if (gu4Var.g.p.length() > 0) {
                            if (gu4Var.f()) {
                                gu4Var.n();
                                break;
                            } else {
                                gu4Var.o();
                                break;
                            }
                        }
                        break;
                    case 10:
                        if (gu4Var.g.p.length() > 0 && (qv4Var = gu4Var.c) != null) {
                            int g2 = gu4Var.g(qv4Var, -1);
                            gu4Var.q(g2, g2);
                            break;
                        }
                        break;
                    case 11:
                        if (gu4Var.g.p.length() > 0 && (qv4Var2 = gu4Var.c) != null) {
                            int g3 = gu4Var.g(qv4Var2, 1);
                            gu4Var.q(g3, g3);
                            break;
                        }
                        break;
                    case w17.c /* 12 */:
                    case 48:
                        break;
                    case 13:
                        if (gu4Var.g.p.length() > 0 && (rv4Var = gu4Var.i) != null) {
                            int h = gu4Var.h(rv4Var, -1);
                            gu4Var.q(h, h);
                            break;
                        }
                        break;
                    case 14:
                        if (gu4Var.g.p.length() > 0 && (rv4Var2 = gu4Var.i) != null) {
                            int h2 = gu4Var.h(rv4Var2, 1);
                            gu4Var.q(h2, h2);
                            break;
                        }
                        break;
                    case ho4.e /* 15 */:
                        gu4Var.e.a = null;
                        if (gu4Var.g.p.length() > 0) {
                            gu4Var.q(0, 0);
                            break;
                        }
                        break;
                    case 16:
                        gu4Var.e.a = null;
                        rg rgVar3 = gu4Var.g;
                        if (rgVar3.p.length() > 0) {
                            int length2 = rgVar3.p.length();
                            gu4Var.q(length2, length2);
                            break;
                        }
                        break;
                    case 17:
                        eu4Var.b.a(false);
                        break;
                    case 18:
                        eu4Var.b.o();
                        break;
                    case 19:
                        eu4Var.b.c();
                        break;
                    case 20:
                        List a = gu4Var.a(new c84((byte) 21));
                        if (a != null) {
                            eu4Var.a(a);
                            break;
                        }
                        break;
                    case 21:
                        List a2 = gu4Var.a(new c84(b6));
                        if (a2 != null) {
                            eu4Var.a(a2);
                            break;
                        }
                        break;
                    case 22:
                        List a3 = gu4Var.a(new c84((byte) 23));
                        if (a3 != null) {
                            eu4Var.a(a3);
                            break;
                        }
                        break;
                    case 23:
                        List a4 = gu4Var.a(new c84((byte) 24));
                        if (a4 != null) {
                            eu4Var.a(a4);
                            break;
                        }
                        break;
                    case 24:
                        List a5 = gu4Var.a(new c84((byte) 25));
                        if (a5 != null) {
                            eu4Var.a(a5);
                            break;
                        }
                        break;
                    case 25:
                        List a6 = gu4Var.a(new c84((byte) 26));
                        if (a6 != null) {
                            eu4Var.a(a6);
                            break;
                        }
                        break;
                    case 26:
                        gu4Var.e.a = null;
                        rg rgVar4 = gu4Var.g;
                        if (rgVar4.p.length() > 0) {
                            gu4Var.q(0, rgVar4.p.length());
                            break;
                        }
                        break;
                    case 27:
                        gu4Var.i();
                        gu4Var.p();
                        break;
                    case 28:
                        gu4Var.m();
                        gu4Var.p();
                        break;
                    case 29:
                        if (gu4Var.g.p.length() > 0 && (qv4Var3 = gu4Var.c) != null) {
                            int g4 = gu4Var.g(qv4Var3, -1);
                            gu4Var.q(g4, g4);
                        }
                        gu4Var.p();
                        break;
                    case 30:
                        if (gu4Var.g.p.length() > 0 && (qv4Var4 = gu4Var.c) != null) {
                            int g5 = gu4Var.g(qv4Var4, 1);
                            gu4Var.q(g5, g5);
                        }
                        gu4Var.p();
                        break;
                    case 31:
                        if (gu4Var.g.p.length() > 0 && (rv4Var3 = gu4Var.i) != null) {
                            int h3 = gu4Var.h(rv4Var3, -1);
                            gu4Var.q(h3, h3);
                        }
                        gu4Var.p();
                        break;
                    case 32:
                        if (gu4Var.g.p.length() > 0 && (rv4Var4 = gu4Var.i) != null) {
                            int h4 = gu4Var.h(rv4Var4, 1);
                            gu4Var.q(h4, h4);
                        }
                        gu4Var.p();
                        break;
                    case 33:
                        gu4Var.e.a = null;
                        if (gu4Var.g.p.length() > 0) {
                            gu4Var.q(0, 0);
                        }
                        gu4Var.p();
                        break;
                    case 34:
                        gu4Var.e.a = null;
                        rg rgVar5 = gu4Var.g;
                        if (rgVar5.p.length() > 0) {
                            int length3 = rgVar5.p.length();
                            gu4Var.q(length3, length3);
                        }
                        gu4Var.p();
                        break;
                    case 35:
                        zv4 zv4Var3 = gu4Var.e;
                        zv4Var3.a = null;
                        rg rgVar6 = gu4Var.g;
                        String str7 = rgVar6.p;
                        String str8 = rgVar6.p;
                        if (str7.length() > 0) {
                            if (gu4Var.f()) {
                                zv4Var3.a = null;
                                if (str8.length() > 0 && (e3 = gu4Var.e()) != null) {
                                    int intValue5 = e3.intValue();
                                    gu4Var.q(intValue5, intValue5);
                                }
                            } else {
                                zv4Var3.a = null;
                                if (str8.length() > 0 && (d3 = gu4Var.d()) != null) {
                                    int intValue6 = d3.intValue();
                                    gu4Var.q(intValue6, intValue6);
                                }
                            }
                        }
                        gu4Var.p();
                        break;
                    case 36:
                        zv4 zv4Var4 = gu4Var.e;
                        zv4Var4.a = null;
                        rg rgVar7 = gu4Var.g;
                        String str9 = rgVar7.p;
                        String str10 = rgVar7.p;
                        if (str9.length() > 0) {
                            if (gu4Var.f()) {
                                zv4Var4.a = null;
                                if (str10.length() > 0 && (d4 = gu4Var.d()) != null) {
                                    int intValue7 = d4.intValue();
                                    gu4Var.q(intValue7, intValue7);
                                }
                            } else {
                                zv4Var4.a = null;
                                if (str10.length() > 0 && (e4 = gu4Var.e()) != null) {
                                    int intValue8 = e4.intValue();
                                    gu4Var.q(intValue8, intValue8);
                                }
                            }
                        }
                        gu4Var.p();
                        break;
                    case 37:
                        gu4Var.j();
                        gu4Var.p();
                        break;
                    case 38:
                        gu4Var.l();
                        gu4Var.p();
                        break;
                    case 39:
                        gu4Var.o();
                        gu4Var.p();
                        break;
                    case 40:
                        gu4Var.n();
                        gu4Var.p();
                        break;
                    case 41:
                        gu4Var.e.a = null;
                        if (gu4Var.g.p.length() > 0) {
                            if (gu4Var.f()) {
                                gu4Var.o();
                            } else {
                                gu4Var.n();
                            }
                        }
                        gu4Var.p();
                        break;
                    case 42:
                        gu4Var.e.a = null;
                        if (gu4Var.g.p.length() > 0) {
                            if (gu4Var.f()) {
                                gu4Var.n();
                            } else {
                                gu4Var.o();
                            }
                        }
                        gu4Var.p();
                        break;
                    case 43:
                        gu4Var.e.a = null;
                        if (gu4Var.g.p.length() > 0) {
                            long j5 = gu4Var.f;
                            int i10 = aw4.c;
                            int i11 = (int) (j5 & 4294967295L);
                            gu4Var.q(i11, i11);
                            break;
                        }
                        break;
                    case 44:
                        if (eu4Var.e) {
                            az3Var3.o = eu4Var.a.x.p.r.b(eu4Var.k);
                            break;
                        } else {
                            eu4Var.a(w70.Q(new k90(1, "\n")));
                            break;
                        }
                    case 45:
                        if (eu4Var.e) {
                            az3Var3.o = false;
                            break;
                        } else {
                            eu4Var.a(w70.Q(new k90(1, "\t")));
                            break;
                        }
                    case 46:
                        eu4Var.h.a(bv4.a(gu4Var.h, gu4Var.g, gu4Var.f, 4));
                        o45 o45Var = eu4Var.h;
                        c23 c23Var2 = o45Var.a;
                        if (c23Var2 != null && (c23Var = (c23) c23Var2.p) != null) {
                            o45Var.a = c23Var;
                            o45Var.c -= ((bv4) c23Var2.q).a.p.length();
                            o45Var.b = new c23(o45Var.b, (bv4) c23Var2.q, b6);
                            bv4Var2 = (bv4) c23Var.q;
                        }
                        if (bv4Var2 != null) {
                            eu4Var.j.k(bv4Var2);
                            break;
                        }
                        break;
                    case 47:
                        o45 o45Var2 = eu4Var.h;
                        c23 c23Var3 = o45Var2.b;
                        if (c23Var3 != null) {
                            o45Var2.b = (c23) c23Var3.p;
                            bv4 bv4Var3 = (bv4) c23Var3.q;
                            o45Var2.a = new c23(o45Var2.a, bv4Var3, b6);
                            o45Var2.c = bv4Var3.a.p.length() + o45Var2.c;
                            bv4Var = (bv4) c23Var3.q;
                        }
                        if (bv4Var != null) {
                            eu4Var.j.k(bv4Var);
                            break;
                        }
                        break;
                    default:
                        g24.c();
                        return null;
                }
                return t45Var;
            case ho4.e /* 15 */:
                final tu4 tu4Var2 = (tu4) obj4;
                ai0 ai0Var = (ai0) obj3;
                Context context = (Context) obj2;
                et4 et4Var = (et4) obj;
                h83 h83Var = et4Var.a;
                h83 h83Var2 = et4Var.a;
                tt4 tt4Var = tt4.b;
                h83Var.a(tt4Var);
                pt4[] pt4VarArr = pt4.p;
                boolean z = (aw4.c(tu4Var2.l().b) || !tu4Var2.h() || tu4Var2.g == null) ? false : true;
                byte b7 = 11;
                qq3 qq3Var = new qq3(ai0Var, new ou4(tu4Var2, r12, r13), b7);
                Resources resources = context.getResources();
                le4 le4Var = new le4(qq3Var, (Object) r12, b4);
                if (z) {
                    h83Var2.a(new ot4(rg6.a, resources.getString(R.string.cut), R.attr.actionModeCutDrawable, le4Var));
                }
                pt4[] pt4VarArr2 = pt4.p;
                boolean z2 = (aw4.c(tu4Var2.l().b) || tu4Var2.g == null) ? false : true;
                qq3 qq3Var2 = new qq3(ai0Var, new ou4(tu4Var2, r12, b3), b7);
                Resources resources2 = context.getResources();
                le4 le4Var2 = new le4(qq3Var2, (Object) r12, b4);
                if (z2) {
                    h83Var2.a(new ot4(rg6.b, resources2.getString(R.string.copy), R.attr.actionModeCopyDrawable, le4Var2));
                }
                pt4[] pt4VarArr3 = pt4.p;
                boolean z3 = tu4Var2.h() && ((Boolean) tu4Var2.w.getValue()).booleanValue() && tu4Var2.g != null;
                qq3 qq3Var3 = new qq3(ai0Var, new ou4(tu4Var2, r12, b4), b7);
                Resources resources3 = context.getResources();
                le4 le4Var3 = new le4(qq3Var3, (Object) r12, b4);
                if (z3) {
                    h83Var2.a(new ot4(rg6.c, resources3.getString(R.string.paste), R.attr.actionModePasteDrawable, le4Var3));
                }
                pt4[] pt4VarArr4 = pt4.p;
                boolean z4 = aw4.d(tu4Var2.l().b) != tu4Var2.l().a.p.length();
                zf1 zf1Var = new zf1() { // from class: xu4
                    @Override // defpackage.zf1
                    public final Object a() {
                        byte b8 = b5;
                        t45 t45Var2 = t45.a;
                        tu4 tu4Var3 = tu4Var2;
                        switch (b8) {
                            case u42.s /* 0 */:
                                break;
                            case 1:
                                bv4 b9 = tu4.b(tu4Var3.l().a, im4.a(0, tu4Var3.l().a.p.length()));
                                tu4Var3.c.k(b9);
                                long j6 = b9.b;
                                tu4Var3.v = new aw4(j6);
                                tu4Var3.t = bv4.a(tu4Var3.t, null, j6, 5);
                                tu4Var3.e(true);
                                break;
                            default:
                                zf1 zf1Var2 = tu4Var3.f;
                                if (zf1Var2 != null) {
                                    zf1Var2.a();
                                    break;
                                }
                                break;
                        }
                        return t45Var2;
                    }
                };
                zf1 zf1Var2 = new zf1() { // from class: xu4
                    @Override // defpackage.zf1
                    public final Object a() {
                        byte b8 = r2;
                        t45 t45Var2 = t45.a;
                        tu4 tu4Var3 = tu4Var2;
                        switch (b8) {
                            case u42.s /* 0 */:
                                break;
                            case 1:
                                bv4 b9 = tu4.b(tu4Var3.l().a, im4.a(0, tu4Var3.l().a.p.length()));
                                tu4Var3.c.k(b9);
                                long j6 = b9.b;
                                tu4Var3.v = new aw4(j6);
                                tu4Var3.t = bv4.a(tu4Var3.t, null, j6, 5);
                                tu4Var3.e(true);
                                break;
                            default:
                                zf1 zf1Var22 = tu4Var3.f;
                                if (zf1Var22 != null) {
                                    zf1Var22.a();
                                    break;
                                }
                                break;
                        }
                        return t45Var2;
                    }
                };
                Resources resources4 = context.getResources();
                le4 le4Var4 = new le4(zf1Var2, zf1Var, b4);
                if (z4) {
                    h83Var2.a(new ot4(rg6.d, resources4.getString(R.string.selectAll), R.attr.actionModeSelectAllDrawable, le4Var4));
                }
                pt4[] pt4VarArr5 = pt4.p;
                r13 = (tu4Var2.h() && aw4.c(tu4Var2.l().b)) ? (byte) 1 : (byte) 0;
                zf1 zf1Var3 = new zf1() { // from class: xu4
                    @Override // defpackage.zf1
                    public final Object a() {
                        byte b8 = b3;
                        t45 t45Var2 = t45.a;
                        tu4 tu4Var3 = tu4Var2;
                        switch (b8) {
                            case u42.s /* 0 */:
                                break;
                            case 1:
                                bv4 b9 = tu4.b(tu4Var3.l().a, im4.a(0, tu4Var3.l().a.p.length()));
                                tu4Var3.c.k(b9);
                                long j6 = b9.b;
                                tu4Var3.v = new aw4(j6);
                                tu4Var3.t = bv4.a(tu4Var3.t, null, j6, 5);
                                tu4Var3.e(true);
                                break;
                            default:
                                zf1 zf1Var22 = tu4Var3.f;
                                if (zf1Var22 != null) {
                                    zf1Var22.a();
                                    break;
                                }
                                break;
                        }
                        return t45Var2;
                    }
                };
                Resources resources5 = context.getResources();
                le4 le4Var5 = new le4(zf1Var3, (Object) r12, b4);
                if (r13 != 0) {
                    h83Var2.a(new ot4(rg6.e, resources5.getString(R.string.autofill), 0, le4Var5));
                }
                h83Var2.a(tt4Var);
                return t45Var;
            case 16:
                vy4 vy4Var = (vy4) obj;
                vy4Var.getClass();
                String str11 = vy4Var.a;
                str11.getClass();
                Map singletonMap2 = Collections.singletonMap("tip", str11);
                singletonMap2.getClass();
                ((y4) obj4).a(new c5("tip_try", singletonMap2));
                ((pg1) obj3).f(str11, Boolean.TRUE);
                ((bg1) obj2).k(vy4Var.g);
                return t45Var;
            case 17:
                y4 y4Var2 = (y4) obj4;
                w83 w83Var6 = (w83) obj2;
                String str12 = (String) obj;
                str12.getClass();
                ((w83) obj3).setValue(str12);
                if (!ko4.C(str12) && !((Boolean) w83Var6.getValue()).booleanValue()) {
                    w83Var6.setValue(Boolean.TRUE);
                    Map singletonMap3 = Collections.singletonMap("action", "used");
                    singletonMap3.getClass();
                    y4Var2.a(new c5("tip_search", singletonMap3));
                }
                return t45Var;
            case 18:
                yy0 yy0Var = (yy0) obj4;
                xz4 xz4Var = (xz4) obj3;
                zf1 zf1Var4 = (zf1) obj2;
                ((tu0) obj).getClass();
                long a7 = yy0Var.a();
                qc3 qc3Var2 = new qc3(a7);
                if ((a7 & 9223372034707292159L) == 9205357640488583168L) {
                    qc3Var2 = null;
                }
                long j6 = qc3Var2 != null ? qc3Var2.a : yy0Var.b;
                Object d5 = xz4Var.d.d();
                qc3 qc3Var3 = (qc3) ((((qc3) d5).a & 9223372034707292159L) != 9205357640488583168L ? d5 : null);
                long e7 = qc3Var3 != null ? qc3Var3.a : qc3.e(qc3.e(j6, ((qc3) zf1Var4.a()).a), xz4Var.b);
                return new t82((e7 & 9223372034707292159L) == 9205357640488583168L ? 0L : u42.M(e7));
            case 19:
                hb4 hb4Var4 = (hb4) obj;
                hb4Var4.getClass();
                eb4.d(hb4Var4, (String) obj4);
                eb4.j(hb4Var4, 0);
                eb4.c(hb4Var4, null, new nc5((bg1) obj3, (ic5) obj2, b5));
                return t45Var;
            case 20:
                return d(obj);
            case 21:
                return h(obj);
            case 22:
                return g(obj);
            default:
                jk5 jk5Var = (jk5) obj4;
                kp0.M(x92.D(jk5Var), null, new oj4(jk5Var, (vq1) obj3, (String) obj, null, (byte) 12), 3);
                ((w83) obj2).setValue(null);
                return t45Var;
        }
    }
}
