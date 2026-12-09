package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class u80 implements cv4 {
    public final long o;

    public u80(long j) {
        this.o = j;
        if (j != 16) {
            return;
        }
        i72.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // defpackage.cv4
    public final long c() {
        return this.o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u80)) {
            return false;
        }
        long j = ((u80) obj).o;
        int i = b80.m;
        return g45.a(this.o, j);
    }

    public final int hashCode() {
        int i = b80.m;
        return Long.hashCode(this.o);
    }

    @Override // defpackage.cv4
    public final w00 j() {
        return null;
    }

    @Override // defpackage.cv4
    public final float l() {
        return b80.c(this.o);
    }

    public final String toString() {
        return ru3.o("ColorStyle(value=", b80.h(this.o), ")");
    }
}
