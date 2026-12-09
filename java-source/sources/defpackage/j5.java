package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.WindowManager;
import com.siddastic.launcher.overlay.OverlayService;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class j5 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ j5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
        this.s = obj4;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        byte b2 = 3;
        ne0 ne0Var = null;
        t45 t45Var = t45.a;
        Object obj = this.s;
        Object obj2 = this.r;
        Object obj3 = this.q;
        Object obj4 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((k5) obj4).i((uk) obj3, (Rect) obj2, (Bundle) obj);
            case 1:
                ((w83) obj2).setValue((vy3) obj4);
                ((w83) obj).setValue((gq2) obj3);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ih1 ih1Var = (ih1) obj4;
                s40 s40Var = (s40) obj3;
                bi4 bi4Var = (bi4) obj2;
                k63 k63Var = (k63) obj;
                ac0 ac0Var = ih1Var.M;
                s40 s40Var2 = ac0Var.b;
                try {
                    ac0Var.b = s40Var;
                    bi4 bi4Var2 = ih1Var.G;
                    int[] iArr = ih1Var.o;
                    s73 s73Var = ih1Var.v;
                    ih1Var.o = null;
                    ih1Var.v = null;
                    try {
                        ih1Var.G = bi4Var;
                        boolean z = ac0Var.e;
                        try {
                            ac0Var.e = false;
                            ih1Var.G(k63Var.a, k63Var.g, k63Var.b, true);
                            return t45Var;
                        } finally {
                            ac0Var.e = z;
                        }
                    } finally {
                        ih1Var.G = bi4Var2;
                        ih1Var.o = iArr;
                        ih1Var.v = s73Var;
                    }
                } finally {
                    ac0Var.b = s40Var2;
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                kp0.M((ai0) obj4, null, new n(obj2, obj, ne0Var, (byte) 23), 3);
                ((zf1) obj3).a();
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                LocalDate localDate = (LocalDate) ((w83) obj3).getValue();
                localDate.getClass();
                ((bg1) obj4).k(new hi0(localDate, (String) ((w83) obj2).getValue(), (LocalTime) ((w83) obj).getValue()));
                return t45Var;
            case 5:
                ((bg1) obj4).k(new ob5(v70.G0(((ob5) obj3).a, (pb5) obj2)));
                ((w83) obj).setValue("");
                return t45Var;
            case 6:
                ((bg1) obj4).k(((jd5) obj3).a((tg4) obj2));
                ((w83) obj).setValue(null);
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((w83) obj3).setValue(null);
                kp0.M((ai0) obj4, null, new gy1((gk2) obj2, (w83) obj, ne0Var, b2), 3);
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                o01 o01Var = (o01) obj4;
                w83 w83Var = (w83) obj;
                Boolean bool = Boolean.FALSE;
                ((w83) obj3).setValue(bool);
                ((w83) obj2).setValue("");
                if (((Boolean) w83Var.getValue()).booleanValue()) {
                    o01Var.d();
                    w83Var.setValue(bool);
                }
                return t45Var;
            case 9:
                Float f = (Float) obj4;
                b72 b72Var = (b72) obj3;
                Float f2 = (Float) obj2;
                a72 a72Var = (a72) obj;
                if (!f.equals(b72Var.o) || !f2.equals(b72Var.p)) {
                    b72Var.o = f;
                    b72Var.p = f2;
                    b72Var.r = new hs4(a72Var, w70.f, f, f2, null);
                    b72Var.v.b.setValue(Boolean.TRUE);
                    b72Var.s = false;
                    b72Var.t = true;
                }
                return t45Var;
            case 10:
                ((w83) obj2).setValue(Boolean.FALSE);
                ((mw2) obj4).l.a();
                kp0.M((ai0) obj3, null, new iv2((bv2) obj, ne0Var, (byte) 2), 3);
                return t45Var;
            case 11:
                y4 y4Var = (y4) obj4;
                zf3 zf3Var = (zf3) obj2;
                Map singletonMap = Collections.singletonMap("action", "allow");
                singletonMap.getClass();
                y4Var.a(new c5("setup_island", singletonMap));
                y4Var.a(t57.x(ro3.r, 4));
                zf3Var.getClass();
                kp0.M(x92.D(zf3Var), null, new ej((Object) zf3Var, ne0Var, (byte) 14), 3);
                pl6.c((Context) obj3, zf3Var.d.g());
                ((zf1) obj).a();
                return t45Var;
            case w17.c /* 12 */:
                String str = (String) obj4;
                w83 w83Var2 = (w83) obj3;
                int length = str.length();
                w83Var2.setValue(new bv4(4, im4.a(length, length), str));
                ng3.f((w83) obj2, (w83) obj, w83Var2);
                return t45Var;
            case 13:
                aj3 aj3Var = OverlayService.R;
                return ((OverlayService) obj4).i((Context) obj3, (WindowManager) obj2, (f44) obj);
            case 14:
                y4 y4Var2 = (y4) obj4;
                ai0 ai0Var = (ai0) obj2;
                w83 w83Var3 = (w83) obj;
                zf1 zf1Var = (zf1) w83Var3.getValue();
                Map singletonMap2 = Collections.singletonMap("action", "pause");
                singletonMap2.getClass();
                y4Var2.a(new c5("payment_guard", singletonMap2));
                w83Var3.setValue(null);
                if (((Boolean) ((zf1) obj3).a()).booleanValue()) {
                    Map singletonMap3 = Collections.singletonMap("source", "guard");
                    singletonMap3.getClass();
                    y4Var2.a(new c5("overlays_pause", singletonMap3));
                }
                kp0.M(ai0Var, null, new ej((Object) zf1Var, ne0Var, (byte) 16), 3);
                return t45Var;
            case ho4.e /* 15 */:
                ((w83) obj).setValue(Boolean.FALSE);
                Map singletonMap4 = Collections.singletonMap("action", "agreed");
                singletonMap4.getClass();
                ((y4) obj4).a(new c5("overlays_disclosure", singletonMap4));
                ((zf1) obj3).a();
                ((zf1) obj2).a();
                return t45Var;
            case 16:
                hm4 hm4Var = (hm4) obj4;
                bm4 bm4Var = (bm4) obj3;
                zf1 zf1Var2 = (zf1) obj;
                if (((ol4) ((hn4) obj2).getValue()) != null) {
                    hm4Var.X();
                } else if (ko4.C(bm4Var.a)) {
                    hm4Var.Z();
                    zf1Var2.a();
                } else {
                    hm4Var.Y("");
                }
                return t45Var;
            case 17:
                s13 s13Var = new s13();
                s13Var.put("permission", "notification_access");
                s13Var.put("source", "island");
                ((y4) obj4).a(new c5("permission_request", s13Var.b()));
                ((w83) obj).setValue(Boolean.TRUE);
                pl6.c((Context) obj3, ((jk5) obj2).d.g());
                return t45Var;
            case 18:
                jk5 jk5Var = (jk5) obj3;
                Rect X = kp0.X((vy3) obj);
                jk5Var.X();
                ((bg1) obj4).k(jk5Var.g.j(((ao) ((p12) obj2)).b.a, X));
                return t45Var;
            case 19:
                y4 y4Var3 = (y4) obj4;
                jk5 jk5Var2 = (jk5) obj3;
                w83 w83Var4 = (w83) obj2;
                w83 w83Var5 = (w83) obj;
                if (((vy3) w83Var4.getValue()) != null) {
                    Map singletonMap5 = Collections.singletonMap("action", "dismissed");
                    singletonMap5.getClass();
                    y4Var3.a(new c5("edit_menu", singletonMap5));
                }
                jk5Var2.X();
                jk5Var2.l.j(null);
                w83Var4.setValue(null);
                w83Var5.setValue(null);
                return t45Var;
            case 20:
                y4 y4Var4 = (y4) obj4;
                p12 p12Var = (p12) obj3;
                jk5 jk5Var3 = (jk5) obj2;
                ((w83) obj).setValue(null);
                Map singletonMap6 = Collections.singletonMap("kind", p12Var instanceof md1 ? "folder" : "icon");
                singletonMap6.getClass();
                y4Var4.a(new c5("features_remove", singletonMap6));
                jk5Var3.b0(p12Var);
                return t45Var;
            case 21:
                jk5 jk5Var4 = (jk5) obj3;
                ((w83) obj).setValue(null);
                jk5Var4.X();
                pl6.c((Context) obj4, jk5Var4.g.m(((ao) obj2).b.a));
                return t45Var;
            default:
                p12 p12Var2 = (p12) obj4;
                jk5 jk5Var5 = (jk5) obj3;
                w83 w83Var6 = (w83) obj;
                ((w83) obj2).setValue(null);
                if (w55.f(p12Var2)) {
                    w83Var6.setValue(p12Var2);
                } else {
                    jk5Var5.b0(p12Var2);
                }
                return t45Var;
        }
    }
}
