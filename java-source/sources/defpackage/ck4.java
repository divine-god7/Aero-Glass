package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ck4 extends w00 {
    public final long a;

    public ck4(long j) {
        this.a = j;
    }

    @Override // defpackage.w00
    public final void a(float f, long j, aa aaVar) {
        aaVar.c(1.0f);
        long j2 = this.a;
        if (f != 1.0f) {
            j2 = b80.b(b80.c(j2) * f, j2);
        }
        aaVar.e(j2);
        if (aaVar.c != null) {
            aaVar.i(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ck4)) {
            return false;
        }
        long j = ((ck4) obj).a;
        int i = b80.m;
        return g45.a(this.a, j);
    }

    public final int hashCode() {
        int i = b80.m;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return ru3.o("SolidColor(value=", b80.h(this.a), ")");
    }
}
