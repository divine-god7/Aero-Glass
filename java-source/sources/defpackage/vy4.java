package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vy4 {
    public final String a;
    public final bz4 b;
    public final int c;
    public final int d;
    public final List e;
    public final os0 f;
    public final az4 g;
    public final boolean h;

    public vy4(String str, bz4 bz4Var, int i, int i2, List list, os0 os0Var, az4 az4Var, boolean z) {
        bz4Var.getClass();
        list.getClass();
        os0Var.getClass();
        az4Var.getClass();
        this.a = str;
        this.b = bz4Var;
        this.c = i;
        this.d = i2;
        this.e = list;
        this.f = os0Var;
        this.g = az4Var;
        this.h = z;
        if (list.size() <= 3) {
            return;
        }
        k64.a("A tip has at most 3 steps (Apple's rule): ".concat(str));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vy4)) {
            return false;
        }
        vy4 vy4Var = (vy4) obj;
        return x92.j(this.a, vy4Var.a) && this.b == vy4Var.b && this.c == vy4Var.c && this.d == vy4Var.d && x92.j(this.e, vy4Var.e) && this.f == vy4Var.f && x92.j(this.g, vy4Var.g) && this.h == vy4Var.h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.h) + ((this.g.hashCode() + ((this.f.hashCode() + yk2.e(this.e, ru3.c(this.d, ru3.c(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31), 31), 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Tip(id=" + this.a + ", collection=" + this.b + ", title=" + this.c + ", body=" + this.d + ", steps=" + this.e + ", demo=" + this.f + ", action=" + this.g + ", new=" + this.h + ")";
    }

    public /* synthetic */ vy4(String str, bz4 bz4Var, int i, int i2, List list, os0 os0Var, az4 az4Var, int i3) {
        this(str, bz4Var, i, i2, (i3 & 16) != 0 ? s31.o : list, os0Var, (i3 & 64) != 0 ? yy4.a : az4Var, (i3 & 128) == 0);
    }
}
