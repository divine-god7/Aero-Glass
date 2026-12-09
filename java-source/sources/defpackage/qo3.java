package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class qo3 implements oh0 {
    public final float a;

    public qo3(float f) {
        this.a = f;
        if (f < 0.0f || f > 100.0f) {
            k72.a("The percent should be in the range of [0, 100]");
        }
    }

    @Override // defpackage.oh0
    public final float a(long j, tu0 tu0Var) {
        return (this.a / 100.0f) * rh4.b(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qo3) && Float.compare(this.a, ((qo3) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + "%)";
    }
}
