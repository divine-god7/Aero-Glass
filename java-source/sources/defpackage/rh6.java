package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class rh6 {
    public static final j61 a;
    public static final j61[] b;

    static {
        j61 j61Var = new j61("CLIENT_TELEMETRY", 1L);
        a = j61Var;
        b = new j61[]{j61Var};
    }

    public static final float a(float f, cp4 cp4Var) {
        return Float.isNaN(f) ? ((Number) cp4Var.a()).floatValue() : f;
    }

    public static final long b(float f, long j) {
        return (Float.isNaN(f) || f >= 1.0f) ? j : b80.b(b80.c(j) * f, j);
    }
}
