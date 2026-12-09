package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class z15 {
    public final d61 a;
    public final yh4 b;
    public final t40 c;
    public final s64 d;
    public final boolean e;
    public final Map f;

    public /* synthetic */ z15(d61 d61Var, yh4 yh4Var, t40 t40Var, s64 s64Var, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : d61Var, (i & 2) != 0 ? null : yh4Var, (i & 4) != 0 ? null : t40Var, (i & 8) != 0 ? null : s64Var, (i & 32) == 0, (i & 64) != 0 ? t31.o : linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z15)) {
            return false;
        }
        z15 z15Var = (z15) obj;
        return x92.j(this.a, z15Var.a) && x92.j(this.b, z15Var.b) && x92.j(this.c, z15Var.c) && x92.j(this.d, z15Var.d) && this.e == z15Var.e && x92.j(this.f, z15Var.f);
    }

    public final int hashCode() {
        d61 d61Var = this.a;
        int hashCode = (d61Var == null ? 0 : d61Var.hashCode()) * 31;
        yh4 yh4Var = this.b;
        int hashCode2 = (hashCode + (yh4Var == null ? 0 : yh4Var.hashCode())) * 31;
        t40 t40Var = this.c;
        int hashCode3 = (hashCode2 + (t40Var == null ? 0 : t40Var.hashCode())) * 31;
        s64 s64Var = this.d;
        return this.f.hashCode() + yk2.c((hashCode3 + (s64Var != null ? s64Var.hashCode() : 0)) * 961, 31, this.e);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.a + ", slide=" + this.b + ", changeSize=" + this.c + ", scale=" + this.d + ", veil=null, hold=" + this.e + ", effectsMap=" + this.f + ")";
    }

    public z15(d61 d61Var, yh4 yh4Var, t40 t40Var, s64 s64Var, boolean z, Map map) {
        this.a = d61Var;
        this.b = yh4Var;
        this.c = t40Var;
        this.d = s64Var;
        this.e = z;
        this.f = map;
    }
}
