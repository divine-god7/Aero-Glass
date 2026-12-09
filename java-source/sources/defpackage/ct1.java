package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ct1 {
    public final String a;
    public final mj1 b;
    public final float c;
    public final float d;

    public ct1(String str, mj1 mj1Var, float f, float f2) {
        str.getClass();
        mj1Var.getClass();
        this.a = str;
        this.b = mj1Var;
        this.c = f;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ct1)) {
            return false;
        }
        ct1 ct1Var = (ct1) obj;
        return x92.j(this.a, ct1Var.a) && x92.j(this.b, ct1Var.b) && Float.compare(this.c, ct1Var.c) == 0 && Float.compare(this.d, ct1Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + ge.c(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "GlyphKey(text=" + this.a + ", font=" + this.b + ", textPx=" + this.c + ", stretch=" + this.d + ")";
    }
}
