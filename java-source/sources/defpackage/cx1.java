package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class cx1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ eg0 p;

    public /* synthetic */ cx1(eg0 eg0Var, byte b) {
        this.o = b;
        this.p = eg0Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        float h;
        byte b = this.o;
        eg0 eg0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return Boolean.valueOf(eg0Var.a.h() > 0.0f || eg0Var.c.h() > 0.0f);
            case 1:
                h = eg0Var.a.h();
                break;
            default:
                h = eg0Var.a.h();
                break;
        }
        return Float.valueOf(h);
    }
}
