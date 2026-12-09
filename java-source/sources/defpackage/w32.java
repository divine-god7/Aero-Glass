package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class w32 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ bg1 p;
    public final /* synthetic */ u32 q;

    public /* synthetic */ w32(bg1 bg1Var, u32 u32Var, byte b) {
        this.o = b;
        this.p = bg1Var;
        this.q = u32Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        u32 u32Var = this.q;
        bg1 bg1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                bg1Var.k(u32Var);
                break;
            default:
                bg1Var.k(u32Var.a);
                break;
        }
        return t45Var;
    }
}
