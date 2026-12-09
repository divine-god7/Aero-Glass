package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class gn1 {
    public final nj1 a;
    public final long b;
    public final float c;
    public final pk2 d;

    public gn1(nj1 nj1Var, long j, float f, pk2 pk2Var) {
        pk2Var.getClass();
        this.a = nj1Var;
        this.b = j;
        this.c = f;
        this.d = pk2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gn1)) {
            return false;
        }
        gn1 gn1Var = (gn1) obj;
        return this.a.equals(gn1Var.a) && rh4.a(this.b, gn1Var.b) && Float.compare(this.c, gn1Var.c) == 0 && this.d == gn1Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + ge.c(this.c, yk2.b(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "OutlineKey(geometry=" + this.a + ", size=" + rh4.d(this.b) + ", density=" + this.c + ", layoutDirection=" + this.d + ")";
    }
}
