package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kd0 extends ld0 {
    public final g34 e;
    public final g34 f;
    public final float[] g;

    public kd0(g34 g34Var, g34 g34Var2) {
        super(g34Var2, g34Var, g34Var2, null);
        float[] J;
        this.e = g34Var;
        this.f = g34Var2;
        float[] fArr = (float[]) m04.q.p;
        bc5 bc5Var = g34Var.d;
        float[] fArr2 = g34Var.i;
        bc5 bc5Var2 = g34Var2.d;
        float[] fArr3 = g34Var2.j;
        if (n63.n(bc5Var, bc5Var2)) {
            J = n63.J(fArr3, fArr2);
        } else {
            float[] a = bc5Var.a();
            float[] a2 = bc5Var2.a();
            bc5 bc5Var3 = ux5.e;
            J = n63.J(n63.n(bc5Var2, bc5Var3) ? fArr3 : n63.F(n63.J(n63.m(fArr, a2, new float[]{0.964212f, 1.0f, 0.825188f}), g34Var2.i)), n63.n(bc5Var, bc5Var3) ? fArr2 : n63.J(n63.m(fArr, a, new float[]{0.964212f, 1.0f, 0.825188f}), fArr2));
        }
        this.g = J;
    }

    @Override // defpackage.ld0
    public final long a(long j) {
        float g = b80.g(j);
        float f = b80.f(j);
        float d = b80.d(j);
        float c = b80.c(j);
        c34 c34Var = this.e.p;
        float c2 = (float) c34Var.c(g);
        float c3 = (float) c34Var.c(f);
        float c4 = (float) c34Var.c(d);
        float[] fArr = this.g;
        float f2 = (fArr[6] * c4) + (fArr[3] * c3) + (fArr[0] * c2);
        float f3 = (fArr[7] * c4) + (fArr[4] * c3) + (fArr[1] * c2);
        float f4 = (fArr[8] * c4) + (fArr[5] * c3) + (fArr[2] * c2);
        g34 g34Var = this.f;
        c34 c34Var2 = g34Var.m;
        return x92.a((float) c34Var2.c(f2), (float) c34Var2.c(f3), (float) c34Var2.c(f4), c, g34Var);
    }
}
