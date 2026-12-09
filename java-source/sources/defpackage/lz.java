package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lz implements nj3 {
    public final float a;

    public lz(float f) {
        this.a = f;
    }

    @Override // defpackage.nj3
    public final mj3 a() {
        return new kz(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lz) && Float.compare(this.a, ((lz) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "BounceOverscrollFactory(density=" + this.a + ")";
    }
}
