package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class pa implements vs3 {
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public pa(int i) {
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!pa.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        return this.b == ((pa) obj).b;
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        return ru3.k(this.b, "AndroidPointerIcon(type=", ")");
    }
}
