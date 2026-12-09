package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class u51 {
    public static final u51 b;
    public static final u51 c;
    public final z15 a;

    static {
        LinkedHashMap linkedHashMap = null;
        d61 d61Var = null;
        yh4 yh4Var = null;
        t40 t40Var = null;
        s64 s64Var = null;
        b = new u51(new z15(d61Var, yh4Var, t40Var, s64Var, linkedHashMap, 127));
        c = new u51(new z15(d61Var, yh4Var, t40Var, s64Var, linkedHashMap, 95));
    }

    public u51(z15 z15Var) {
        this.a = z15Var;
    }

    public final u51 a(u51 u51Var) {
        d61 d61Var = u51Var.a.a;
        if (d61Var == null) {
            d61Var = this.a.a;
        }
        z15 z15Var = u51Var.a;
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
        boolean z = z15Var.e;
        z15 z15Var2 = this.a;
        boolean z2 = z || z15Var2.e;
        Map map = z15Var2.f;
        Map map2 = z15Var.f;
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return new u51(new z15(d61Var, yh4Var, t40Var, s64Var, z2, linkedHashMap));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof u51) && ((u51) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "ExitTransition.None";
        }
        if (equals(c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        z15 z15Var = this.a;
        d61 d61Var = z15Var.a;
        String d61Var2 = d61Var != null ? d61Var.toString() : null;
        yh4 yh4Var = z15Var.b;
        String yh4Var2 = yh4Var != null ? yh4Var.toString() : null;
        t40 t40Var = z15Var.c;
        String t40Var2 = t40Var != null ? t40Var.toString() : null;
        s64 s64Var = z15Var.d;
        String s64Var2 = s64Var != null ? s64Var.toString() : null;
        boolean z = z15Var.e;
        StringBuilder t = ru3.t("ExitTransition:  Fade - ", d61Var2, ",  Slide - ", yh4Var2, ",  Shrink - ");
        ru3.y(t, t40Var2, ",  Scale - ", s64Var2, ",  Veil - null,  KeepUntilTransitionsFinished - ");
        t.append(z);
        return t.toString();
    }
}
