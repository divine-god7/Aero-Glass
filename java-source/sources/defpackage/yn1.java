package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yn1 implements bg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ float p;
    public final /* synthetic */ j70 q;
    public final /* synthetic */ int r;

    public /* synthetic */ yn1(float f, j70 j70Var, int i) {
        this.p = f;
        this.q = j70Var;
        this.r = i;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        int i = this.r;
        j70 j70Var = this.q;
        float f = this.p;
        switch (b) {
            case u42.s /* 0 */:
                float floatValue = ((Float) obj).floatValue();
                float f2 = j70Var.a;
                float x = b33.x(floatValue, f2, j70Var.b);
                if (i > 0 && f > 0.0f) {
                    x = (b33.W((x - f2) / r3) * (f / (i + 1))) + f2;
                }
                return Float.valueOf(x);
            default:
                eb4.i((hb4) obj, new iw3(((Number) b33.B(Float.valueOf(f), j70Var)).floatValue(), j70Var, i));
                return t45.a;
        }
    }

    public /* synthetic */ yn1(j70 j70Var, int i, float f) {
        this.q = j70Var;
        this.r = i;
        this.p = f;
    }
}
