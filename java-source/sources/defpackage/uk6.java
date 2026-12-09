package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class uk6 {
    public static long a(int i) {
        if (i == 0) {
            return (Float.floatToRawIntBits(100.0f) & 4294967295L) | (Float.floatToRawIntBits(48.0f) << 32);
        }
        if (i == 1) {
            return (Float.floatToRawIntBits(100.0f) & 4294967295L) | (Float.floatToRawIntBits(214.0f) << 32);
        }
        if (i == 2 || i == 3) {
            return (Float.floatToRawIntBits(267.0f) & 4294967295L) | (Float.floatToRawIntBits(((i - 2) * 83.0f) + 48.0f) << 32);
        }
        if (i == 4 || i == 5) {
            return (Float.floatToRawIntBits(267.0f) & 4294967295L) | (Float.floatToRawIntBits(((i - 2) * 83.0f) + 48.0f) << 32);
        }
        if (i == 6) {
            return (Float.floatToRawIntBits(48.0f) << 32) | (4294967295L & Float.floatToRawIntBits(350.0f));
        }
        if (7 > i || i >= 11) {
            return (Float.floatToRawIntBits(((i - 11) * 83.0f) + 48.0f) << 32) | (4294967295L & Float.floatToRawIntBits(516.0f));
        }
        return (Float.floatToRawIntBits(((i - 7) * 83.0f) + 48.0f) << 32) | (4294967295L & Float.floatToRawIntBits(433.0f));
    }

    public static x1 b() {
        x1 x1Var = x1.g;
        if (x1Var != null) {
            return x1Var;
        }
        x1 x1Var2 = new x1((byte) 2);
        x1.g = x1Var2;
        return x1Var2;
    }

    public static long c() {
        return qc3.f(a(0), (Float.floatToRawIntBits(40.0f) << 32) | (Float.floatToRawIntBits(111.0f) & 4294967295L));
    }
}
