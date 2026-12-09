package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class h50 {
    public static final g50 b = new g50();
    public final Object a;

    public /* synthetic */ h50(Object obj) {
        this.a = obj;
    }

    public static final Object a(Object obj) {
        if (obj instanceof g50) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h50) {
            return x92.j(this.a, ((h50) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof f50) {
            return ((f50) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
