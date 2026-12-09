package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class nr4 implements si1 {
    public final long a;

    public nr4(long j) {
        this.a = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nr4)) {
            return false;
        }
        long j = ((nr4) obj).a;
        int i = b80.m;
        return g45.a(this.a, j);
    }

    public final int hashCode() {
        int i = b80.m;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return ru3.o("SystemWallpaperBackdrop(tint=", b80.h(this.a), ")");
    }
}
