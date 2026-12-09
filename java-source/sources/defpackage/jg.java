package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class jg extends lg {
    public float a;
    public float b;
    public float c;

    public jg(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    @Override // defpackage.lg
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i != 2) {
            return 0.0f;
        }
        return this.c;
    }

    @Override // defpackage.lg
    public final int b() {
        return 3;
    }

    @Override // defpackage.lg
    public final lg c() {
        return new jg(0.0f, 0.0f, 0.0f);
    }

    @Override // defpackage.lg
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
    }

    @Override // defpackage.lg
    public final void e(float f, int i) {
        if (i == 0) {
            this.a = f;
        } else if (i == 1) {
            this.b = f;
        } else {
            if (i != 2) {
                return;
            }
            this.c = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jg)) {
            return false;
        }
        jg jgVar = (jg) obj;
        return jgVar.a == this.a && jgVar.b == this.b && jgVar.c == this.c;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + ge.c(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        StringBuilder r = ru3.r("AnimationVector3D: v1 = ", f, ", v2 = ", f2, ", v3 = ");
        r.append(f3);
        return r.toString();
    }
}
