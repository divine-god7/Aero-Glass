package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xq {
    public final int a;

    public /* synthetic */ xq(int i) {
        this.a = i;
    }

    public static final /* synthetic */ xq a(int i) {
        return new xq(i);
    }

    public final /* synthetic */ int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xq) {
            return this.a == ((xq) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return ru3.k(this.a, "AutoClearFocusBehavior(value=", ")");
    }
}
