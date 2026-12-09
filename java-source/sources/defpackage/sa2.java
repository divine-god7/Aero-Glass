package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sa2 {
    public final ob2 a;
    public final ra2 b;
    public final long c;
    public final long d;

    public sa2(ob2 ob2Var, ra2 ra2Var, long j, long j2) {
        this.a = ob2Var;
        this.b = ra2Var;
        this.c = j;
        this.d = j2;
    }

    public static sa2 a(sa2 sa2Var, ob2 ob2Var, long j, int i) {
        ra2 ra2Var = sa2Var.b;
        long j2 = sa2Var.c;
        if ((i & 8) != 0) {
            j = sa2Var.d;
        }
        return new sa2(ob2Var, ra2Var, j2, j);
    }

    public final long b() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final ra2 c(ob2 ob2Var, long j) {
        ra2 ra2Var = null;
        ra2 ra2Var2 = this.b;
        if (ra2Var2 != null) {
            if (j >= this.d) {
                ra2Var2 = null;
            }
            if (ra2Var2 != null) {
                ArrayList a = ob2Var.a();
                int size = a.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = a.get(i);
                    i++;
                    if (x92.j(k17.a((ra2) obj), k17.a(ra2Var2))) {
                        ra2Var = obj;
                        break;
                    }
                }
                ra2Var = ra2Var;
                if (ra2Var == null) {
                    return ra2Var2;
                }
            }
        }
        return ra2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sa2)) {
            return false;
        }
        sa2 sa2Var = (sa2) obj;
        return x92.j(this.a, sa2Var.a) && x92.j(this.b, sa2Var.b) && this.c == sa2Var.c && this.d == sa2Var.d;
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        ra2 ra2Var = this.b;
        return Long.hashCode(this.d) + yk2.b((hashCode + (ra2Var == null ? 0 : ra2Var.hashCode())) * 31, 31, this.c);
    }

    public final String toString() {
        return "IslandBrief(before=" + this.a + ", news=" + this.b + ", since=" + this.c + ", until=" + this.d + ")";
    }

    public /* synthetic */ sa2(ob2 ob2Var) {
        this(ob2Var, null, 0L, 0L);
    }
}
