package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class rt0 implements pg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ bg1 p;
    public final /* synthetic */ fu0 q;

    public /* synthetic */ rt0(fu0 fu0Var, bg1 bg1Var) {
        this.q = fu0Var;
        this.p = bg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        fu0 fu0Var = this.q;
        bg1 bg1Var = this.p;
        t24 t24Var = (t24) obj;
        Float f = (Float) obj2;
        f.getClass();
        switch (b) {
            case u42.s /* 0 */:
                t24Var.getClass();
                t24Var.I(t24Var.H.b() * ((((Number) bg1Var.k(f)).floatValue() * (-22.0f)) + 38.0f) * fu0Var.a);
                break;
            default:
                t24Var.getClass();
                float floatValue = ((Number) bg1Var.k(f)).floatValue();
                t24Var.c(floatValue);
                t24Var.K(t24Var.H.b() * (1.0f - floatValue) * 40.0f * fu0Var.a);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ rt0(bg1 bg1Var, fu0 fu0Var) {
        this.p = bg1Var;
        this.q = fu0Var;
    }
}
