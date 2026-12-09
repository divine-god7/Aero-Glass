package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l40 {
    public final String a;
    public final int b;
    public final String c;
    public final LinkedHashMap d;
    public final Integer e;
    public final sw4 f;
    public final ArrayList g;

    public l40(String str, int i, String str2, LinkedHashMap linkedHashMap, Integer num, sw4 sw4Var, ArrayList arrayList) {
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = linkedHashMap;
        this.e = num;
        this.f = sw4Var;
        this.g = arrayList;
    }

    public final long a() {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        long j = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j += ((sw4) obj).c;
        }
        return j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l40)) {
            return false;
        }
        l40 l40Var = (l40) obj;
        return this.a.equals(l40Var.a) && this.b == l40Var.b && this.c.equals(l40Var.c) && this.d.equals(l40Var.d) && x92.j(this.e, l40Var.e) && this.f.equals(l40Var.f) && this.g.equals(l40Var.g);
    }

    public final int hashCode() {
        int hashCode = (this.d.hashCode() + nt4.a(ru3.c(this.b, this.a.hashCode() * 31, 31), 31, this.c)) * 31;
        Integer num = this.e;
        return this.g.hashCode() + ((this.f.hashCode() + ((hashCode + (num == null ? 0 : num.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        return "CatalogTheme(id=" + this.a + ", version=" + this.b + ", base=" + this.c + ", names=" + this.d + ", swatch=" + this.e + ", preview=" + this.f + ", files=" + this.g + ")";
    }
}
