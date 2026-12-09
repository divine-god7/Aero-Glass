package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class nw4 {
    public final String a;
    public final long b;
    public final float c;

    public nw4(String str, long j, float f) {
        this.a = str;
        this.b = j;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nw4)) {
            return false;
        }
        nw4 nw4Var = (nw4) obj;
        return this.a.equals(nw4Var.a) && b92.a(this.b, nw4Var.b) && Float.compare(this.c, nw4Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + yk2.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder t = ru3.t("Key(contentId=", this.a, ", drawnSize=", b92.b(this.b), ", density=");
        t.append(this.c);
        t.append(")");
        return t.toString();
    }
}
