package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class mz {
    public static final lm4 a = or4.c0(1.2f, 300.0f, null, 4);

    public static final float a(float f, float f2) {
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        return Math.signum(f) * (1.0f - (1.0f / (((Math.abs(f) * 0.55f) / f2) + 1.0f))) * f2;
    }
}
