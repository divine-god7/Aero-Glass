package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class w91 {
    public final float a;
    public final float b;

    public w91(float f, tu0 tu0Var) {
        this.a = f;
        float b = tu0Var.b();
        float f2 = x91.a;
        this.b = b * 386.0878f * 160.0f * 0.84f;
    }

    public final v91 a(float f) {
        float[] fArr = n8.a;
        double a = n8.a(f, this.a * this.b);
        double d = x91.a;
        double d2 = d - 1.0d;
        return new v91(f, (float) (Math.exp((d / d2) * a) * r0 * r10), (long) (Math.exp(a / d2) * 1000.0d));
    }
}
