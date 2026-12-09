package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zy1 {
    public final yy1 a;
    public final yy1 b;
    public final yy1 c;
    public final yy1 d;

    public zy1(yy1 yy1Var, yy1 yy1Var2, yy1 yy1Var3, yy1 yy1Var4) {
        yy1Var.getClass();
        yy1Var2.getClass();
        yy1Var3.getClass();
        yy1Var4.getClass();
        this.a = yy1Var;
        this.b = yy1Var2;
        this.c = yy1Var3;
        this.d = yy1Var4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zy1)) {
            return false;
        }
        zy1 zy1Var = (zy1) obj;
        return this.a == zy1Var.a && this.b == zy1Var.b && this.c == zy1Var.c && this.d == zy1Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "HomeGestures(swipeDown=" + this.a + ", swipeDownEnd=" + this.b + ", doubleTap=" + this.c + ", pinch=" + this.d + ")";
    }
}
