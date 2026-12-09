package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class e22 {
    public final pg1 a;
    public final /* synthetic */ byte b;

    public e22(pg1 pg1Var, byte b) {
        this.b = b;
        this.a = pg1Var;
    }

    public final float a(float f, ok2 ok2Var, ok2 ok2Var2) {
        switch (this.b) {
            case u42.s /* 0 */:
                return Float.intBitsToFloat((int) (ok2Var2.t(ok2Var, (Float.floatToRawIntBits(f) & 4294967295L) | (Float.floatToRawIntBits(((int) (ok2Var.S() >> 32)) / 2.0f) << 32)) & 4294967295L));
            default:
                float S = ((int) (ok2Var.S() & 4294967295L)) / 2.0f;
                return Float.intBitsToFloat((int) (ok2Var2.t(ok2Var, (Float.floatToRawIntBits(S) & 4294967295L) | (Float.floatToRawIntBits(f) << 32)) >> 32));
        }
    }
}
