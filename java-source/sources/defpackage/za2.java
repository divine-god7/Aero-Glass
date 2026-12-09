package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class za2 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ float p;
    public final /* synthetic */ hn4 q;

    public /* synthetic */ za2(float f, hn4 hn4Var, byte b) {
        this.o = b;
        this.p = f;
        this.q = hn4Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        hn4 hn4Var = this.q;
        float f = this.p;
        t24 t24Var = (t24) obj;
        switch (b) {
            case u42.s /* 0 */:
                t24Var.getClass();
                t24Var.c(b33.x((((ey0) hn4Var.getValue()).o - f) / (125.5f - f), 0.0f, 1.0f));
                break;
            default:
                t24Var.getClass();
                t24Var.q(((Number) hn4Var.getValue()).floatValue() / f);
                t24Var.F(ok4.a(0.5f, 0.0f));
                break;
        }
        return t45Var;
    }
}
