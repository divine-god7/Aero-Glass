package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class o62 {
    public final int a;

    public final boolean equals(Object obj) {
        if (obj instanceof o62) {
            return this.a == ((o62) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return ru3.k(this.a, "IndirectPointerEventPrimaryDirectionalMotionAxis(value=", ")");
    }
}
