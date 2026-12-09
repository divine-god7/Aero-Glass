package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o93 {
    public final int a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;

    public o93(int i, float f, float f2, float f3, long j) {
        this.a = i;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o93.class == obj.getClass()) {
            o93 o93Var = (o93) obj;
            return this.c == o93Var.c && this.d == o93Var.d && this.b == o93Var.b && this.a == o93Var.a && this.e == o93Var.e;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + ru3.c(this.a, ge.c(this.b, ge.c(this.d, Float.hashCode(this.c) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "NavigationEvent(touchX=" + this.c + ", touchY=" + this.d + ", progress=" + this.b + ", swipeEdge=" + this.a + ", frameTimeMillis=" + this.e + ')';
    }
}
