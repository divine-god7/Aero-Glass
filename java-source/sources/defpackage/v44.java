package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class v44 {
    public final float a;
    public final float b;
    public final float c;

    public v44(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v44)) {
            return false;
        }
        v44 v44Var = (v44) obj;
        return Float.compare(this.a, v44Var.a) == 0 && Float.compare(this.b, v44Var.b) == 0 && Float.compare(this.c, v44Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + ge.c(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder r = ru3.r("RowPlace(top=", this.a, ", scale=", this.b, ", alpha=");
        r.append(this.c);
        r.append(")");
        return r.toString();
    }
}
