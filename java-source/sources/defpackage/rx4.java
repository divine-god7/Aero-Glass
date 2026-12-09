package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rx4 {
    public final ow4 a;
    public final boolean b;
    public final boolean c;
    public final Map d;
    public final String e;
    public final String f;
    public final Map g;

    public rx4(ow4 ow4Var, boolean z, boolean z2, Map map, String str, String str2, Map map2) {
        map.getClass();
        map2.getClass();
        this.a = ow4Var;
        this.b = z;
        this.c = z2;
        this.d = map;
        this.e = str;
        this.f = str2;
        this.g = map2;
    }

    public static rx4 a(rx4 rx4Var, ow4 ow4Var, boolean z, boolean z2, Map map, String str, String str2, Map map2, int i) {
        if ((i & 1) != 0) {
            ow4Var = rx4Var.a;
        }
        ow4 ow4Var2 = ow4Var;
        if ((i & 2) != 0) {
            z = rx4Var.b;
        }
        boolean z3 = z;
        if ((i & 4) != 0) {
            z2 = rx4Var.c;
        }
        boolean z4 = z2;
        if ((i & 8) != 0) {
            map = rx4Var.d;
        }
        Map map3 = map;
        if ((i & 16) != 0) {
            str = rx4Var.e;
        }
        String str3 = str;
        if ((i & 32) != 0) {
            str2 = rx4Var.f;
        }
        String str4 = str2;
        if ((i & 64) != 0) {
            map2 = rx4Var.g;
        }
        Map map4 = map2;
        rx4Var.getClass();
        map3.getClass();
        map4.getClass();
        return new rx4(ow4Var2, z3, z4, map3, str3, str4, map4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rx4)) {
            return false;
        }
        rx4 rx4Var = (rx4) obj;
        return x92.j(this.a, rx4Var.a) && this.b == rx4Var.b && this.c == rx4Var.c && x92.j(this.d, rx4Var.d) && x92.j(this.e, rx4Var.e) && x92.j(this.f, rx4Var.f) && x92.j(this.g, rx4Var.g);
    }

    public final int hashCode() {
        ow4 ow4Var = this.a;
        int hashCode = (this.d.hashCode() + yk2.c(yk2.c((ow4Var == null ? 0 : ow4Var.hashCode()) * 31, 31, this.b), 31, this.c)) * 31;
        String str = this.e;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        return this.g.hashCode() + ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ThemesState(catalog=");
        sb.append(this.a);
        sb.append(", offline=");
        sb.append(this.b);
        sb.append(", unpublished=");
        sb.append(this.c);
        sb.append(", installed=");
        sb.append(this.d);
        sb.append(", applied=");
        ru3.y(sb, this.e, ", working=", this.f, ", previews=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
