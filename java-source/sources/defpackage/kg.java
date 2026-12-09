package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kg extends lg {
    public float a;
    public float b;
    public float c;
    public float d;

    public kg(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // defpackage.lg
    public final float a(int i) {
        if (i == 0) {
            return this.a;
        }
        if (i == 1) {
            return this.b;
        }
        if (i == 2) {
            return this.c;
        }
        if (i != 3) {
            return 0.0f;
        }
        return this.d;
    }

    @Override // defpackage.lg
    public final int b() {
        return 4;
    }

    @Override // defpackage.lg
    public final lg c() {
        return new kg(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // defpackage.lg
    public final void d() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
    }

    @Override // defpackage.lg
    public final void e(float f, int i) {
        if (i == 0) {
            this.a = f;
            return;
        }
        if (i == 1) {
            this.b = f;
        } else if (i == 2) {
            this.c = f;
        } else {
            if (i != 3) {
                return;
            }
            this.d = f;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kg)) {
            return false;
        }
        kg kgVar = (kg) obj;
        return kgVar.a == this.a && kgVar.b == this.b && kgVar.c == this.c && kgVar.d == this.d;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + ge.c(this.c, ge.c(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        float f = this.a;
        float f2 = this.b;
        float f3 = this.c;
        float f4 = this.d;
        StringBuilder r = ru3.r("AnimationVector4D: v1 = ", f, ", v2 = ", f2, ", v3 = ");
        r.append(f3);
        r.append(", v4 = ");
        r.append(f4);
        return r.toString();
    }
}
