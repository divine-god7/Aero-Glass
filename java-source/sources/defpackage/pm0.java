package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pm0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ float p;
    public final /* synthetic */ float q;

    public /* synthetic */ pm0(float f, float f2, byte b) {
        this.o = b;
        this.p = f;
        this.q = f2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        float f = this.q;
        float f2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return Float.valueOf(b33.x((((Float) obj).floatValue() - (f2 / 2.0f)) / f, 0.0f, 1.0f));
            default:
                hn3 hn3Var = (hn3) obj;
                hn3Var.getClass();
                float f3 = f + 13.5f;
                vf2.a(hn3Var, 8.5f + f2, f3, 3.8f);
                vf2.a(hn3Var, 13.0f + f2, 11.0f + f, 4.8f);
                vf2.a(hn3Var, f2 + 17.5f, 14.2f + f, 3.3f);
                vf2.f(hn3Var, f2 + 4.7f, f3, f2 + 20.8f, f + 17.5f, 2.0f);
                return t45.a;
        }
    }
}
