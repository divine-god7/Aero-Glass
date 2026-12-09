package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wy {
    public z8 a = null;
    public o5 b = null;
    public d40 c = null;
    public ha d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wy)) {
            return false;
        }
        wy wyVar = (wy) obj;
        return x92.j(this.a, wyVar.a) && x92.j(this.b, wyVar.b) && x92.j(this.c, wyVar.c) && x92.j(this.d, wyVar.d);
    }

    public final int hashCode() {
        z8 z8Var = this.a;
        int hashCode = (z8Var == null ? 0 : z8Var.hashCode()) * 31;
        o5 o5Var = this.b;
        int hashCode2 = (hashCode + (o5Var == null ? 0 : o5Var.hashCode())) * 31;
        d40 d40Var = this.c;
        int hashCode3 = (hashCode2 + (d40Var == null ? 0 : d40Var.hashCode())) * 31;
        ha haVar = this.d;
        return hashCode3 + (haVar != null ? haVar.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.a + ", canvas=" + this.b + ", canvasDrawScope=" + this.c + ", borderPath=" + this.d + ")";
    }
}
