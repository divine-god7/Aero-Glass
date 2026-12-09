package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class o46 {
    public static final StackTraceElement[] a = new StackTraceElement[0];

    public static final float a(float f) {
        return f < 0.5f ? 4.0f * f * f * f : 1.0f - (((float) Math.pow((f * (-2.0f)) + 2.0f, 3.0d)) / 2.0f);
    }

    public static final float b(float f) {
        return 1.0f - ((float) Math.pow(1.0f - f, 3.0d));
    }

    public static final float c(float f, float f2, float f3) {
        return b33.x((f - f2) / (f3 - f2), 0.0f, 1.0f);
    }
}
