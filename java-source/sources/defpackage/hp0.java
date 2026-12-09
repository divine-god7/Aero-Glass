package defpackage;

import java.time.LocalDate;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hp0 {
    public final LocalDate a;
    public final qb5 b;
    public final int c;
    public final int d;

    public hp0(LocalDate localDate, qb5 qb5Var, int i, int i2) {
        this.a = localDate;
        this.b = qb5Var;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hp0)) {
            return false;
        }
        hp0 hp0Var = (hp0) obj;
        return this.a.equals(hp0Var.a) && this.b == hp0Var.b && this.c == hp0Var.c && this.d == hp0Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + ru3.c(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "DayForecast(date=" + this.a + ", condition=" + this.b + ", low=" + this.c + ", high=" + this.d + ")";
    }
}
