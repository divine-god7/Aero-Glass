package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ea1 implements aa1 {
    public final float a;
    public final km4 b;

    public ea1(float f, float f2, float f3) {
        this.a = f3;
        km4 km4Var = new km4();
        km4Var.a = 1.0f;
        km4Var.b = Math.sqrt(50.0d);
        km4Var.c = 1.0f;
        if (f < 0.0f) {
            eu3.a("Damping ratio must be non-negative");
        }
        km4Var.c = f;
        double d = km4Var.b;
        if (((float) (d * d)) <= 0.0f) {
            eu3.a("Spring stiffness constant must be positive.");
        }
        km4Var.b = Math.sqrt(f2);
        this.b = km4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0132  */
    @Override // defpackage.aa1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long b(float r34, float r35, float r36) {
        /*
            Method dump skipped, instructions count: 581
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ea1.b(float, float, float):long");
    }

    @Override // defpackage.aa1
    public final float c(float f, float f2, float f3, long j) {
        km4 km4Var = this.b;
        km4Var.a = f2;
        return Float.intBitsToFloat((int) (km4Var.a(f, f3, j / 1000000) >> 32));
    }

    @Override // defpackage.aa1
    public final float d(float f, float f2, float f3, long j) {
        km4 km4Var = this.b;
        km4Var.a = f2;
        return Float.intBitsToFloat((int) (km4Var.a(f, f3, j / 1000000) & 4294967295L));
    }

    @Override // defpackage.aa1
    public final float e(float f, float f2, float f3) {
        return 0.0f;
    }

    public /* synthetic */ ea1(float f, float f2) {
        this(f, f2, 0.01f);
    }
}
