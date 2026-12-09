package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uh5 implements ia1 {
    public final /* synthetic */ yy0 o;
    public final /* synthetic */ zz0 p;
    public final /* synthetic */ tl3 q;
    public final /* synthetic */ float r;
    public final /* synthetic */ float s;
    public final /* synthetic */ float t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ w83 v;
    public final /* synthetic */ w83 w;
    public final /* synthetic */ w83 x;
    public final /* synthetic */ w83 y;

    public uh5(yy0 yy0Var, zz0 zz0Var, tl3 tl3Var, float f, float f2, float f3, boolean z, w83 w83Var, w83 w83Var2, w83 w83Var3, w83 w83Var4) {
        this.o = yy0Var;
        this.p = zz0Var;
        this.q = tl3Var;
        this.r = f;
        this.s = f2;
        this.t = f3;
        this.u = z;
        this.v = w83Var;
        this.w = w83Var2;
        this.x = w83Var3;
        this.y = w83Var4;
    }

    @Override // defpackage.ia1
    public final Object m(Object obj, ne0 ne0Var) {
        long j = ((qc3) obj).a;
        long j2 = j & 9223372034707292159L;
        w83 w83Var = this.x;
        w83 w83Var2 = this.w;
        w83 w83Var3 = this.v;
        if (j2 == 9205357640488583168L) {
            long j3 = this.o.b;
            qc3 qc3Var = new qc3(j3);
            if ((9223372034707292159L & j3) == 9205357640488583168L) {
                qc3Var = null;
            }
            if (qc3Var != null) {
                vh5.v(this.p, this.q, this.r, this.s, this.t, this.u, w83Var3, w83Var2, w83Var, qc3Var.a);
            }
            lm4 lm4Var = li5.a;
            ((zf1) this.y.getValue()).a();
        } else {
            vh5.v(this.p, this.q, this.r, this.s, this.t, this.u, w83Var3, w83Var2, w83Var, j);
        }
        return t45.a;
    }
}
