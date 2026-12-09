package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fy {
    public final float a;

    public fy(float f) {
        this.a = f;
    }

    public final int a(int i, int i2, pk2 pk2Var) {
        float f = (i2 - i) / 2.0f;
        pk2 pk2Var2 = pk2.o;
        float f2 = this.a;
        if (pk2Var != pk2Var2) {
            f2 *= -1.0f;
        }
        return Math.round((1.0f + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fy) && Float.compare(this.a, ((fy) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "Horizontal(bias=" + this.a + ")";
    }
}
