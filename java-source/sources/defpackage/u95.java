package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class u95 implements rg1 {
    public final /* synthetic */ z8 o;
    public final /* synthetic */ float p;
    public final /* synthetic */ qg1 q;
    public final /* synthetic */ long r;
    public final /* synthetic */ pm3 s;
    public final /* synthetic */ pm3 t;
    public final /* synthetic */ pm3 u;

    public /* synthetic */ u95(z8 z8Var, float f, qg1 qg1Var, long j, pm3 pm3Var, pm3 pm3Var2, pm3 pm3Var3) {
        this.o = z8Var;
        this.p = f;
        this.q = qg1Var;
        this.r = j;
        this.s = pm3Var;
        this.t = pm3Var2;
        this.u = pm3Var3;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        qc3 qc3Var = (qc3) obj2;
        float floatValue = ((Float) obj3).floatValue();
        ((Float) obj4).floatValue();
        pm3 pm3Var = this.s;
        pm3Var.i(b33.x(pm3Var.h() * floatValue, 1.0f, 4.0f));
        float width = this.o.a.getWidth();
        float f = this.p;
        float h = pm3Var.h();
        float h2 = pm3Var.h() * r10.a.getHeight() * f;
        long floatToRawIntBits = (Float.floatToRawIntBits(h2) & 4294967295L) | (Float.floatToRawIntBits(h * (width * f)) << 32);
        pm3 pm3Var2 = this.t;
        int i = (int) (floatToRawIntBits >> 32);
        Float valueOf = Float.valueOf(pm3Var2.h() - (Float.intBitsToFloat((int) (qc3Var.a >> 32)) / Float.intBitsToFloat(i)));
        Float valueOf2 = Float.valueOf(Float.intBitsToFloat(i));
        long j = this.r;
        Float valueOf3 = Float.valueOf(Float.intBitsToFloat((int) (j >> 32)));
        qg1 qg1Var = this.q;
        pm3Var2.i(((Number) qg1Var.e(valueOf, valueOf2, valueOf3)).floatValue());
        pm3 pm3Var3 = this.u;
        int i2 = (int) (floatToRawIntBits & 4294967295L);
        pm3Var3.i(((Number) qg1Var.e(Float.valueOf(pm3Var3.h() - (Float.intBitsToFloat((int) (qc3Var.a & 4294967295L)) / Float.intBitsToFloat(i2))), Float.valueOf(Float.intBitsToFloat(i2)), Float.valueOf(Float.intBitsToFloat((int) (j & 4294967295L))))).floatValue());
        return t45.a;
    }
}
