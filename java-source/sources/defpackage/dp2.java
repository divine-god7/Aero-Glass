package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class dp2 {
    public static final vo2 a = new vo2(null, 0, false, 0.0f, new zm2((byte) 1), 0.0f, false, n63.c(p31.o), n63.d(), pd0.b(0, 0, 0, 0, 15), 0, s31.o, 0, 0, 0, li3.o, 0, 0);

    public static final bp2 a(final int i, int i2, ih1 ih1Var) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        Object[] objArr = new Object[0];
        f44 f44Var = bp2.y;
        boolean d = ih1Var.d(i) | ih1Var.d(0);
        Object P = ih1Var.P();
        if (d || P == yb0.a) {
            P = new zf1() { // from class: cp2
                @Override // defpackage.zf1
                public final Object a() {
                    return new bp2(i, 0);
                }
            };
            ih1Var.m0(P);
        }
        return (bp2) ux5.E(objArr, f44Var, (zf1) P, ih1Var, 0);
    }
}
