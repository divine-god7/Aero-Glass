package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class g22 implements pf4 {
    public static final g22 b = new g22(0);
    public static final g22 c = new g22(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ g22(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.pf4
    public final n63 a(long j, pk2 pk2Var, tu0 tu0Var) {
        switch (this.a) {
            case u42.s /* 0 */:
                float d0 = tu0Var.d0(30.0f);
                return new oi3(new vy3(0.0f, -d0, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)) + d0));
            case 1:
                float d02 = tu0Var.d0(30.0f);
                return new oi3(new vy3(-d02, 0.0f, Float.intBitsToFloat((int) (j >> 32)) + d02, Float.intBitsToFloat((int) (j & 4294967295L))));
            default:
                return new oi3(o35.i(0L, j));
        }
    }

    public String toString() {
        switch (this.a) {
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return "RectangleShape";
            default:
                return super.toString();
        }
    }
}
