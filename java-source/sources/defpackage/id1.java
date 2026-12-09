package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class id1 implements gz1 {
    public static final jk4 e = new jk4(2, 2);
    public final long a;
    public final String b;
    public final List c;
    public final jk4 d;

    public id1(long j, String str, List list, jk4 jk4Var) {
        str.getClass();
        jk4Var.getClass();
        this.a = j;
        this.b = str;
        this.c = list;
        this.d = jk4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    public static id1 c(id1 id1Var, String str, ArrayList arrayList, jk4 jk4Var, int i) {
        long j = id1Var.a;
        if ((i & 2) != 0) {
            str = id1Var.b;
        }
        String str2 = str;
        ArrayList arrayList2 = arrayList;
        if ((i & 4) != 0) {
            arrayList2 = id1Var.c;
        }
        ArrayList arrayList3 = arrayList2;
        if ((i & 8) != 0) {
            jk4Var = id1Var.d;
        }
        jk4 jk4Var2 = jk4Var;
        str2.getClass();
        arrayList3.getClass();
        jk4Var2.getClass();
        return new id1(j, str2, arrayList3, jk4Var2);
    }

    @Override // defpackage.gz1
    public final jk4 a() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof id1)) {
            return false;
        }
        id1 id1Var = (id1) obj;
        return this.a == id1Var.a && x92.j(this.b, id1Var.b) && x92.j(this.c, id1Var.c) && x92.j(this.d, id1Var.d);
    }

    @Override // defpackage.gz1
    public final long getId() {
        return this.a;
    }

    public final int hashCode() {
        return this.d.hashCode() + yk2.e(this.c, nt4.a(Long.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "FolderItem(id=" + this.a + ", title=" + this.b + ", items=" + this.c + ", span=" + this.d + ")";
    }

    public id1(long j, String str, List list) {
        this(j, str, list, jk4.c);
    }
}
