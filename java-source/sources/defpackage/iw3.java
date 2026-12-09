package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class iw3 {
    public static final iw3 d = new iw3(0.0f, new j70(0.0f, 0.0f), 0);
    public final float a;
    public final j70 b;
    public final int c;

    public iw3(float f, j70 j70Var, int i) {
        this.a = f;
        this.b = j70Var;
        this.c = i;
        if (Float.isNaN(f)) {
            kp.q("current must not be NaN");
            throw null;
        }
    }

    public final float a() {
        return this.a;
    }

    public final j70 b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iw3)) {
            return false;
        }
        iw3 iw3Var = (iw3) obj;
        return this.a == iw3Var.a && x92.j(this.b, iw3Var.b) && this.c == iw3Var.c;
    }

    public final int hashCode() {
        return ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressBarRangeInfo(current=");
        sb.append(this.a);
        sb.append(", range=");
        sb.append(this.b);
        sb.append(", steps=");
        return nt4.b(this.c, ")", sb);
    }
}
