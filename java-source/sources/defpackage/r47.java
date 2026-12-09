package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class r47 {
    public static final float a(long j, li3 li3Var) {
        return Float.intBitsToFloat((int) (li3Var == li3.o ? j & 4294967295L : j >> 32));
    }

    public static final Object b(ct3 ct3Var, li3 li3Var, bg1 bg1Var, bg1 bg1Var2, zf1 zf1Var, pg1 pg1Var, ne0 ne0Var) {
        Object b = jy6.b(ct3Var, new tz2(li3Var, bg1Var, pg1Var, zf1Var, bg1Var2, null), ne0Var);
        return b == bi0.o ? b : t45.a;
    }

    public static final float d(float f, float f2) {
        return (f2 * 0.49900645f) + f;
    }
}
