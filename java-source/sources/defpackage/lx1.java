package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class lx1 implements zf1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ float p;
    public final /* synthetic */ zf1 q;

    public /* synthetic */ lx1(float f, zf1 zf1Var) {
        this.p = f;
        this.q = zf1Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        float f;
        byte b = this.o;
        zf1 zf1Var = this.q;
        float f2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                float floatValue = ((Number) zf1Var.a()).floatValue();
                lm4 lm4Var = wz1.a;
                f = (f2 * floatValue) + 1.0f;
                break;
            default:
                f = (f2 - ((Number) zf1Var.a()).floatValue()) / 2.0f;
                break;
        }
        return Float.valueOf(f);
    }

    public /* synthetic */ lx1(zf1 zf1Var, float f) {
        this.q = zf1Var;
        this.p = f;
    }
}
