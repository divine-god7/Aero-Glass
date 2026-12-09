package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class l7 {
    public final byte a;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ l7(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l7) {
            return this.a == ((l7) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return ru3.k(this.a, "AndroidContentDataType(androidAutofillType=", ")");
    }
}
