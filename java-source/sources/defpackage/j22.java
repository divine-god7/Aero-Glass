package defpackage;

import java.time.LocalDateTime;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class j22 {
    public final LocalDateTime a;
    public final int b;
    public final qb5 c;
    public final boolean d;

    public j22(LocalDateTime localDateTime, int i, qb5 qb5Var, boolean z) {
        this.a = localDateTime;
        this.b = i;
        this.c = qb5Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j22)) {
            return false;
        }
        j22 j22Var = (j22) obj;
        return this.a.equals(j22Var.a) && this.b == j22Var.b && this.c == j22Var.c && this.d == j22Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + ru3.c(this.b, this.a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "HourForecast(time=" + this.a + ", temperature=" + this.b + ", condition=" + this.c + ", day=" + this.d + ")";
    }
}
