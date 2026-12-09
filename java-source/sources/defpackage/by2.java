package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class by2 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ lu2 p;
    public final /* synthetic */ sz2 q;

    public /* synthetic */ by2(lu2 lu2Var, sz2 sz2Var, byte b) {
        this.o = b;
        this.p = lu2Var;
        this.q = sz2Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        sz2 sz2Var = this.q;
        lu2 lu2Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                lu2Var.h.k(sz2Var);
                return t45Var;
            case 1:
                lu2Var.f.k(sz2Var);
                return t45Var;
            default:
                lu2Var.h.k(sz2Var);
                return Boolean.TRUE;
        }
    }
}
