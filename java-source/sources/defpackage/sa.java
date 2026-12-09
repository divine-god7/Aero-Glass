package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sa implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ sa(bg1 bg1Var, ef4 ef4Var, y4 y4Var, zf1 zf1Var, w83 w83Var) {
        this.o = (byte) 7;
        this.q = bg1Var;
        this.r = ef4Var;
        this.s = y4Var;
        this.p = zf1Var;
        this.t = w83Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        c5 c5Var;
        byte b = this.o;
        byte b2 = 4;
        ne0 ne0Var = null;
        byte b3 = 3;
        t45 t45Var = t45.a;
        Object obj = this.t;
        Object obj2 = this.s;
        Object obj3 = this.r;
        Object obj4 = this.p;
        Object obj5 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((xt3) obj5).m((zf1) obj4, (au3) obj3, (String) obj2, (pk2) obj);
                break;
            case 1:
                g11 g11Var = (g11) obj5;
                zf1 zf1Var = (zf1) obj4;
                hn4 hn4Var = (hn4) obj2;
                hn4 hn4Var2 = (hn4) obj;
                if (((qj) ((hn4) obj3).getValue()) == null) {
                    if (((gn) hn4Var.getValue()) == null) {
                        if (!ko4.C(((s01) hn4Var2.getValue()).d)) {
                            kn4 kn4Var = g11Var.j;
                            kn4Var.getClass();
                            kn4Var.k(null, "");
                            break;
                        } else {
                            zf1Var.a();
                            break;
                        }
                    } else {
                        g11Var.X();
                        break;
                    }
                } else {
                    g11Var.h.j(null);
                    break;
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                tg4 tg4Var = (tg4) obj3;
                sn snVar = (sn) obj2;
                String str = snVar.a;
                String str2 = snVar.c;
                String str3 = tg4Var.a;
                String str4 = tg4Var.b;
                long j = tg4Var.c;
                str3.getClass();
                str4.getClass();
                str2.getClass();
                ((bg1) obj5).k(((jd5) obj4).a(new tg4(j, str3, str4, str, str2)));
                ((w83) obj).setValue(null);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                qy1.f((y4) obj5, (ai0) obj4, (w83) obj3, (hn4) obj2, (gk2) obj, hi1.r);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                kp0.M((ai0) obj3, null, new o9(new qc((la5) obj5, (kb5) obj4, null, (byte) 4), (w83) obj2, (w83) obj, null, (byte) 9), 3);
                break;
            case 5:
                bv2 bv2Var = (bv2) obj5;
                bv2Var.k = false;
                kp0.M((ai0) obj4, null, new rp0(bv2Var, 0.0f, (az3) obj3, (w83) obj2, (w83) obj, null), 3);
                break;
            case 6:
                Boolean bool = (Boolean) obj5;
                bg1 bg1Var = (bg1) obj4;
                bg1 bg1Var2 = (bg1) obj3;
                w83 w83Var = (w83) obj2;
                w83 w83Var2 = (w83) obj;
                if (bool != null) {
                    Boolean bool2 = (Boolean) w83Var.getValue();
                    bool2.booleanValue();
                    if (!bool2.equals(bool)) {
                        Boolean bool3 = (Boolean) w83Var.getValue();
                        bool3.getClass();
                        bg1Var.k(bool3);
                    }
                }
                bg1Var2.k((cz2) w83Var2.getValue());
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ef4 ef4Var = (ef4) obj3;
                y4 y4Var = (y4) obj2;
                zf1 zf1Var2 = (zf1) obj4;
                w83 w83Var3 = (w83) obj;
                ((bg1) obj5).k(ef4Var);
                if (!(ef4Var instanceof cf4)) {
                    if (!(ef4Var instanceof df4)) {
                        g24.c();
                        break;
                    } else {
                        Map singletonMap = Collections.singletonMap("seen", Long.valueOf(((List) w83Var3.getValue()).size()));
                        singletonMap.getClass();
                        c5Var = new c5("setup_wallpaper_keep", singletonMap);
                    }
                } else {
                    String lowerCase = ((cf4) ef4Var).a.name().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    int size = ((List) w83Var3.getValue()).size();
                    s13 s13Var = new s13();
                    s13Var.put("source", "setup");
                    s13Var.put("wallpaper", lowerCase);
                    s13Var.put("target", "both");
                    s13Var.put("seen", Long.valueOf(size));
                    c5Var = new c5("wallpaper_set", s13Var.b());
                }
                y4Var.a(c5Var);
                zf1Var2.a();
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                w83 w83Var4 = (w83) obj5;
                w83 w83Var5 = (w83) obj4;
                w83 w83Var6 = (w83) obj3;
                w83 w83Var7 = (w83) obj2;
                w83 w83Var8 = (w83) obj;
                if (!((Boolean) w83Var4.getValue()).booleanValue()) {
                    w83Var7.setValue(hd1.q);
                    w83Var8.setValue(Boolean.TRUE);
                    break;
                } else {
                    ng3.f(w83Var4, w83Var5, w83Var6);
                    break;
                }
            case 9:
                Map singletonMap2 = Collections.singletonMap("source", "settings");
                singletonMap2.getClass();
                ((y4) obj5).a(new c5("rate_open", singletonMap2));
                kp0.M((ai0) obj4, null, new p(obj3, obj2, obj, (ne0) null, (byte) 29), 3);
                break;
            case 10:
                ((bg1) obj5).k(new o95(((pm3) obj3).h(), ((pm3) obj2).h(), ((pm3) obj).h(), (jb5) obj4));
                break;
            case 11:
                p12 p12Var = (p12) obj5;
                md1 md1Var = (md1) obj4;
                pg1 pg1Var = (pg1) obj3;
                w83 w83Var9 = (w83) obj2;
                w83 w83Var10 = (w83) obj;
                if (p12Var != md1Var) {
                    pg1Var.f(p12Var, (vy3) w83Var10.getValue());
                    break;
                } else {
                    pg1Var.f(md1Var, (vy3) w83Var9.getValue());
                    break;
                }
            case w17.c /* 12 */:
                ai0 ai0Var = (ai0) obj4;
                az3 az3Var = (az3) obj3;
                o01 o01Var = (o01) obj2;
                eg0 eg0Var = (eg0) obj;
                if (((az3) obj5).o) {
                    kp0.M(ai0Var, null, new my1(o01Var, ne0Var, b3), 3);
                }
                if (az3Var.o) {
                    kp0.M(ai0Var, null, new zf0(eg0Var, ne0Var, b2), 3);
                    break;
                }
                break;
            default:
                jk5 jk5Var = (jk5) obj4;
                vy3 vy3Var = (vy3) obj2;
                Rect X = kp0.X(vy3Var);
                Bundle bundle = (Bundle) ((bg1) obj).k(vy3Var);
                jk5Var.X();
                ((bg1) obj5).k(jk5Var.g.h((sn) obj3, X, bundle));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ sa(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.o = b;
        this.q = obj;
        this.p = obj2;
        this.r = obj3;
        this.s = obj4;
        this.t = obj5;
    }
}
