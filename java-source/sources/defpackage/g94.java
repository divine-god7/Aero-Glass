package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class g94 {
    public final List a;
    public final List b;
    public final List c;
    public final List d;
    public final Map e;
    public final l51 f;
    public final String g;

    public g94(List list, List list2, List list3, List list4, Map map, l51 l51Var, String str) {
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        map.getClass();
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
        this.e = map;
        this.f = l51Var;
        this.g = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g94)) {
            return false;
        }
        g94 g94Var = (g94) obj;
        return x92.j(this.a, g94Var.a) && x92.j(this.b, g94Var.b) && x92.j(this.c, g94Var.c) && x92.j(this.d, g94Var.d) && x92.j(this.e, g94Var.e) && x92.j(this.f, g94Var.f) && x92.j(this.g, g94Var.g);
    }

    public final int hashCode() {
        int hashCode = (this.e.hashCode() + yk2.e(this.d, yk2.e(this.c, yk2.e(this.b, this.a.hashCode() * 31, 31), 31), 31)) * 31;
        l51 l51Var = this.f;
        int hashCode2 = (hashCode + (l51Var == null ? 0 : l51Var.hashCode())) * 31;
        String str = this.g;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchSources(apps=");
        sb.append(this.a);
        sb.append(", shortcuts=");
        sb.append(this.b);
        sb.append(", settings=");
        sb.append(this.c);
        sb.append(", contacts=");
        sb.append(this.d);
        sb.append(", appKeywords=");
        sb.append(this.e);
        sb.append(", rates=");
        sb.append(this.f);
        sb.append(", homeCurrency=");
        return ru3.q(sb, this.g, ")");
    }
}
