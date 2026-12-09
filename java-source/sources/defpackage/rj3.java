package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rj3 {
    public final ai0 a;
    public final boolean b;
    public final float c;
    public final re d;

    public rj3(float f, ai0 ai0Var, boolean z) {
        ai0Var.getClass();
        this.a = ai0Var;
        this.b = z;
        this.c = f;
        this.d = u42.a(0.0f);
    }

    public final void a(float f) {
        if (this.b) {
            kp0.M(this.a, null, new nb0(this, f, null, (byte) 3), 3);
        }
    }

    public final void b() {
        kp0.M(this.a, null, new ej((Object) this, (ne0) null, (byte) 15), 3);
    }

    public final float c(tu0 tu0Var) {
        float floatValue = ((Number) this.d.d()).floatValue();
        float D = tu0Var.D(this.c);
        if (D <= 0.0f || floatValue == 0.0f) {
            return 0.0f;
        }
        return Math.signum(floatValue) * (1.0f - (1.0f / (((Math.abs(floatValue) * 0.55f) / D) + 1.0f))) * D;
    }
}
