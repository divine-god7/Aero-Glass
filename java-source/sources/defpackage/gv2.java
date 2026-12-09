package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class gv2 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bv2 p;

    public /* synthetic */ gv2(bv2 bv2Var, byte b) {
        this.o = b;
        this.p = bv2Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        float h;
        byte b = this.o;
        bv2 bv2Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                float a = bv2Var.a();
                if (a < 0.0f) {
                    a = 0.0f;
                }
                return Float.valueOf(a);
            case 1:
                h = bv2Var.c.h();
                break;
            default:
                h = bv2Var.c.h();
                break;
        }
        return Float.valueOf(h);
    }
}
