package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qt0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ float p;
    public final /* synthetic */ float q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ qt0(Object obj, Object obj2, float f, float f2, byte b) {
        this.o = b;
        this.r = obj;
        this.s = obj2;
        this.p = f;
        this.q = f2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        float f = this.q;
        float f2 = this.p;
        Object obj2 = this.s;
        Object obj3 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                zq3 zq3Var = (zq3) obj;
                zq3Var.getClass();
                float f3 = ((fu0) obj2).a;
                zq3.i(zq3Var, (ar3) obj3, zq3Var.d0(f2 * f3), zq3Var.d0(f * f3));
                return t45.a;
            default:
                float floatValue = ((Float) obj).floatValue();
                return Float.valueOf((b33.x((floatValue - ((((xq4) ((ct3) obj2)).b() * 37.0f) / 2.0f)) / f2, 0.0f, 1.0f) * f) + ((j70) obj3).a);
        }
    }
}
