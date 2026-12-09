package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class pd5 implements gz1 {
    public final long a;
    public final jk4 b;
    public final List c;
    public final int d;
    public final dc5 e;

    public pd5(long j, jk4 jk4Var, List list, int i, dc5 dc5Var) {
        jk4Var.getClass();
        this.a = j;
        this.b = jk4Var;
        this.c = list;
        this.d = i;
        this.e = dc5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    public static pd5 c(pd5 pd5Var, jk4 jk4Var, ArrayList arrayList, int i, dc5 dc5Var, int i2) {
        long j = pd5Var.a;
        if ((i2 & 2) != 0) {
            jk4Var = pd5Var.b;
        }
        jk4 jk4Var2 = jk4Var;
        ArrayList arrayList2 = arrayList;
        if ((i2 & 4) != 0) {
            arrayList2 = pd5Var.c;
        }
        ArrayList arrayList3 = arrayList2;
        if ((i2 & 8) != 0) {
            i = pd5Var.d;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            dc5Var = pd5Var.e;
        }
        jk4Var2.getClass();
        arrayList3.getClass();
        return new pd5(j, jk4Var2, arrayList3, i3, dc5Var);
    }

    @Override // defpackage.gz1
    public final jk4 a() {
        return this.b;
    }

    public final pd5 d(int i) {
        return c(this, null, null, b33.y(i, 0, w70.G(this.c)), null, 23);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pd5)) {
            return false;
        }
        pd5 pd5Var = (pd5) obj;
        return this.a == pd5Var.a && x92.j(this.b, pd5Var.b) && x92.j(this.c, pd5Var.c) && this.d == pd5Var.d && this.e == pd5Var.e;
    }

    @Override // defpackage.gz1
    public final long getId() {
        return this.a;
    }

    public final int hashCode() {
        int c = ru3.c(this.d, yk2.e(this.c, (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31), 31);
        dc5 dc5Var = this.e;
        return c + (dc5Var == null ? 0 : dc5Var.hashCode());
    }

    public final String toString() {
        return "WidgetStackItem(id=" + this.a + ", span=" + this.b + ", widgets=" + this.c + ", shown=" + this.d + ", depth=" + this.e + ")";
    }

    public /* synthetic */ pd5(long j, jk4 jk4Var, List list, dc5 dc5Var, int i) {
        this(j, jk4Var, list, 0, (i & 16) != 0 ? null : dc5Var);
    }
}
