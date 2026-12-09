package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ld5 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final boolean i;
    public final boolean j;

    public ld5(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z, boolean z2) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = i8;
        this.i = z;
        this.j = z2;
    }

    public final int a() {
        return this.f;
    }

    public final int b() {
        return this.e;
    }

    public final int c() {
        return this.b;
    }

    public final int d() {
        return this.d;
    }

    public final int e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ld5)) {
            return false;
        }
        ld5 ld5Var = (ld5) obj;
        return this.a == ld5Var.a && this.b == ld5Var.b && this.c == ld5Var.c && this.d == ld5Var.d && this.e == ld5Var.e && this.f == ld5Var.f && this.g == ld5Var.g && this.h == ld5Var.h && this.i == ld5Var.i && this.j == ld5Var.j;
    }

    public final int f() {
        return this.a;
    }

    public final boolean g() {
        return this.i;
    }

    public final boolean h() {
        return this.j;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.j) + yk2.c(ru3.c(this.h, ru3.c(this.g, ru3.c(this.f, ru3.c(this.e, ru3.c(this.d, ru3.c(this.c, ru3.c(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31, this.i);
    }

    public final int i() {
        return this.g;
    }

    public final int j() {
        return this.h;
    }

    public final String toString() {
        StringBuilder s = ru3.s("WidgetSize(minWidth=", this.a, ", minHeight=", this.b, ", minResizeWidth=");
        s.append(this.c);
        s.append(", minResizeHeight=");
        s.append(this.d);
        s.append(", maxResizeWidth=");
        s.append(this.e);
        s.append(", maxResizeHeight=");
        s.append(this.f);
        s.append(", targetColumns=");
        s.append(this.g);
        s.append(", targetRows=");
        s.append(this.h);
        s.append(", resizesHorizontally=");
        s.append(this.i);
        s.append(", resizesVertically=");
        s.append(this.j);
        s.append(")");
        return s.toString();
    }
}
