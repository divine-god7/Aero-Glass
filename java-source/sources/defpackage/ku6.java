package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ku6 {
    public static final void b(ny0 ny0Var, k44 k44Var) {
        ny0Var.f1();
        ny0Var.h1(k44Var);
    }

    public static final void c(l25 l25Var, bg1 bg1Var) {
        if (bg1Var.k(l25Var) != k25.o) {
            return;
        }
        im4.h(l25Var, bg1Var);
    }

    public static final boolean d(ny0 ny0Var, long j) {
        if (!ny0Var.o.B) {
            return false;
        }
        n72 n72Var = x92.X(ny0Var).T.c;
        if (!n72Var.p0.B) {
            return false;
        }
        long U = n72Var.U(0L);
        float intBitsToFloat = Float.intBitsToFloat((int) (U >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (U & 4294967295L));
        long j2 = ny0Var.E;
        float f = ((int) (j2 >> 32)) + intBitsToFloat;
        float f2 = ((int) (j2 & 4294967295L)) + intBitsToFloat2;
        float intBitsToFloat3 = Float.intBitsToFloat((int) (j >> 32));
        if (intBitsToFloat > intBitsToFloat3 || intBitsToFloat3 > f) {
            return false;
        }
        float intBitsToFloat4 = Float.intBitsToFloat((int) (j & 4294967295L));
        return intBitsToFloat2 <= intBitsToFloat4 && intBitsToFloat4 <= f2;
    }
}
