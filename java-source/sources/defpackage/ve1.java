package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ve1 {
    public final pb5 a;
    public final int b;
    public final qb5 c;
    public final boolean d;
    public final int e;
    public final int f;
    public final List g;
    public final ArrayList h;
    public final boolean i;
    public final long j;

    public ve1(pb5 pb5Var, int i, qb5 qb5Var, boolean z, int i2, int i3, List list, ArrayList arrayList, boolean z2, long j) {
        pb5Var.getClass();
        this.a = pb5Var;
        this.b = i;
        this.c = qb5Var;
        this.d = z;
        this.e = i2;
        this.f = i3;
        this.g = list;
        this.h = arrayList;
        this.i = z2;
        this.j = j;
    }

    public final long a() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ve1)) {
            return false;
        }
        ve1 ve1Var = (ve1) obj;
        return x92.j(this.a, ve1Var.a) && this.b == ve1Var.b && this.c == ve1Var.c && this.d == ve1Var.d && this.e == ve1Var.e && this.f == ve1Var.f && this.g.equals(ve1Var.g) && this.h.equals(ve1Var.h) && this.i == ve1Var.i && this.j == ve1Var.j;
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + yk2.c((this.h.hashCode() + yk2.e(this.g, ru3.c(this.f, ru3.c(this.e, yk2.c((this.c.hashCode() + ru3.c(this.b, this.a.hashCode() * 31, 31)) * 31, 31, this.d), 31), 31), 31)) * 31, 31, this.i);
    }

    public final String toString() {
        return "Forecast(city=" + this.a + ", temperature=" + this.b + ", condition=" + this.c + ", day=" + this.d + ", high=" + this.e + ", low=" + this.f + ", hours=" + this.g + ", days=" + this.h + ", fahrenheit=" + this.i + ", fetchedAt=" + this.j + ")";
    }
}
