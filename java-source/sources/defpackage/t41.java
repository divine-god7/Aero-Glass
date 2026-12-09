package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class t41 {
    public static final t41 b = new t41(new z15((d61) null, (yh4) null, (t40) null, (s64) null, (LinkedHashMap) null, 127));
    public final z15 a;

    public t41(z15 z15Var) {
        this.a = z15Var;
    }

    public final t41 a(t41 t41Var) {
        d61 d61Var = t41Var.a.a;
        if (d61Var == null) {
            d61Var = this.a.a;
        }
        z15 z15Var = t41Var.a;
        yh4 yh4Var = z15Var.b;
        if (yh4Var == null) {
            yh4Var = this.a.b;
        }
        t40 t40Var = z15Var.c;
        if (t40Var == null) {
            t40Var = this.a.c;
        }
        s64 s64Var = z15Var.d;
        if (s64Var == null) {
            s64Var = this.a.d;
        }
        Map map = this.a.f;
        Map map2 = z15Var.f;
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return new t41(new z15(d61Var, yh4Var, t40Var, s64Var, linkedHashMap, 32));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof t41) && ((t41) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "EnterTransition.None";
        }
        z15 z15Var = this.a;
        d61 d61Var = z15Var.a;
        String d61Var2 = d61Var != null ? d61Var.toString() : null;
        yh4 yh4Var = z15Var.b;
        String yh4Var2 = yh4Var != null ? yh4Var.toString() : null;
        t40 t40Var = z15Var.c;
        String t40Var2 = t40Var != null ? t40Var.toString() : null;
        s64 s64Var = z15Var.d;
        return ge.j(ru3.t("EnterTransition: Fade - ", d61Var2, ", Slide - ", yh4Var2, ", Shrink - "), t40Var2, ", Scale - ", s64Var != null ? s64Var.toString() : null, ", Veil - null");
    }
}
