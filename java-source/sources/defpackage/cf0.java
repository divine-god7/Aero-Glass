package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class cf0 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ pg1 p;
    public final /* synthetic */ re0 q;

    public /* synthetic */ cf0(pg1 pg1Var, re0 re0Var, byte b) {
        this.o = b;
        this.p = pg1Var;
        this.q = re0Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        re0 re0Var = this.q;
        pg1 pg1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                pg1Var.f(re0Var, Boolean.TRUE);
                return t45.a;
            default:
                Boolean bool = Boolean.TRUE;
                pg1Var.f(re0Var, bool);
                return bool;
        }
    }
}
