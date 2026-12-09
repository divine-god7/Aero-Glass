package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class d52 {
    public static int k;
    public static final c53 l = new c53(17);
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final l65 f;
    public final long g;
    public final int h;
    public final boolean i;
    public final int j;

    public d52(String str, float f, float f2, float f3, float f4, l65 l65Var, long j, int i, boolean z) {
        int i2;
        synchronized (l) {
            i2 = k;
            k = i2 + 1;
        }
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = l65Var;
        this.g = j;
        this.h = i;
        this.i = z;
        this.j = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d52)) {
            return false;
        }
        d52 d52Var = (d52) obj;
        if (!x92.j(this.a, d52Var.a) || !ey0.b(this.b, d52Var.b) || !ey0.b(this.c, d52Var.c) || this.d != d52Var.d || this.e != d52Var.e || !this.f.equals(d52Var.f)) {
            return false;
        }
        long j = d52Var.g;
        int i = b80.m;
        return g45.a(this.g, j) && this.h == d52Var.h && this.i == d52Var.i;
    }

    public final int hashCode() {
        int hashCode = (this.f.hashCode() + ge.c(this.e, ge.c(this.d, ge.c(this.c, ge.c(this.b, this.a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i = b80.m;
        return Boolean.hashCode(this.i) + ru3.c(this.h, yk2.b(hashCode, 31, this.g), 31);
    }
}
