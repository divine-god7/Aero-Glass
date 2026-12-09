package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n34 {
    public final long a = b80.l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n34)) {
            return false;
        }
        long j = ((n34) obj).a;
        int i = b80.m;
        return g45.a(this.a, j);
    }

    public final int hashCode() {
        int i = b80.m;
        return Long.hashCode(this.a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) b80.h(this.a)) + ", rippleAlpha=null)";
    }
}
