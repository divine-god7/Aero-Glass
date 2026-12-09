package defpackage;

import android.view.View;
import android.view.Window;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ij1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ ij1(Object obj, Object obj2, boolean z, byte b) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.p = z;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        boolean z = this.p;
        Object obj2 = this.r;
        Object obj3 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                hb4 hb4Var = (hb4) obj;
                hb4Var.getClass();
                String format = ((DateTimeFormatter) obj3).format((LocalDate) obj2);
                format.getClass();
                eb4.d(hb4Var, format);
                eb4.k(hb4Var, z);
                return t45Var;
            case 1:
                bg1 bg1Var = (bg1) obj3;
                w83 w83Var = (w83) obj2;
                hb4 hb4Var2 = (hb4) obj;
                hb4Var2.getClass();
                if (z) {
                    eb4.h(hb4Var2, new g80(bg1Var, w83Var, (byte) 2));
                }
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.c(((Number) ((hn4) obj2).getValue()).floatValue());
                float c = ((rj3) obj3).c(t24Var);
                if (z) {
                    if (c >= 0.0f) {
                        c *= 0.38f;
                    }
                    t24Var.I(c);
                } else {
                    float f = -c;
                    if (c <= 0.0f) {
                        f *= 0.38f;
                    }
                    t24Var.K(f);
                }
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                r12 r12Var = (r12) obj3;
                pm3 pm3Var = r12Var.e;
                bg1 bg1Var2 = (bg1) obj2;
                float floatValue = ((Float) obj).floatValue();
                if (z) {
                    floatValue = 0.5f;
                }
                pm3Var.i(b33.x(floatValue, 0.0f, 1.0f));
                qt2 b2 = r12Var.b();
                if (b2 != null) {
                    aa5 aa5Var = b2.c;
                    f95 d = r12Var.d();
                    if (d != null) {
                        ru3.v(aa5Var.a(pm3Var.h()), d.b);
                    }
                }
                bg1Var2.k(Float.valueOf(pm3Var.h()));
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                Window window = (Window) obj3;
                ((ex0) obj).getClass();
                m04 m04Var = new m04(window, (View) obj2);
                tn4 tn4Var = (tn4) m04Var.p;
                if (z) {
                    WeakHashMap weakHashMap = nb2.a;
                    Integer num = (Integer) weakHashMap.get(window);
                    weakHashMap.put(window, Integer.valueOf((num != null ? num.intValue() : 0) + 1));
                    tn4Var.i();
                    tn4Var.c(1);
                }
                return new jb2(z, window, m04Var);
            case 5:
                zf3 zf3Var = (zf3) obj3;
                w83 w83Var2 = (w83) obj2;
                ef4 ef4Var = (ef4) obj;
                ef4Var.getClass();
                zf3Var.getClass();
                ai0 ai0Var = zf3Var.e;
                zm4 zm4Var = null;
                if (ef4Var instanceof cf4) {
                    if (!z) {
                        kp0.M(ai0Var, null, new gy1((Object) zf3Var, (Object) ef4Var, (ne0) zm4Var, (byte) 18), 3);
                    }
                    zm4Var = kp0.M(ai0Var, null, new x7(zf3Var, ef4Var, zm4Var, (byte) 10), 3);
                } else if (!(ef4Var instanceof df4)) {
                    g24.c();
                    return zm4Var;
                }
                w83Var2.setValue(zm4Var);
                return zm4Var;
            case 6:
                re reVar = (re) obj3;
                w83 w83Var3 = (w83) obj2;
                t24 t24Var2 = (t24) obj;
                t24Var2.getClass();
                t24Var2.c(z ? ((Number) reVar.d()).floatValue() : ((Boolean) w83Var3.getValue()).booleanValue() ? b33.x((((Number) reVar.d()).floatValue() - 0.3f) / 0.7f, 0.0f, 1.0f) : b33.x((((Number) reVar.d()).floatValue() - 0.6f) / 0.39999998f, 0.0f, 1.0f));
                return t45Var;
            default:
                View view = (View) obj3;
                gc5 gc5Var = (gc5) obj2;
                ((ex0) obj).getClass();
                if (view != null) {
                    gc5Var.c(view, z);
                }
                return new d72(view, gc5Var, (byte) 8);
        }
    }

    public /* synthetic */ ij1(Object obj, boolean z, Object obj2, byte b) {
        this.o = b;
        this.q = obj;
        this.p = z;
        this.r = obj2;
    }

    public /* synthetic */ ij1(boolean z, Object obj, w83 w83Var, byte b) {
        this.o = b;
        this.p = z;
        this.q = obj;
        this.r = w83Var;
    }
}
