package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class t15 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ a25 p;

    public /* synthetic */ t15(a25 a25Var, byte b) {
        this.o = b;
        this.p = a25Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        a25 a25Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return Boolean.valueOf((x92.j(a25Var.d.getValue(), a25Var.c()) && a25Var.h.h() == Long.MIN_VALUE && !((Boolean) a25Var.i.getValue()).booleanValue()) ? false : true);
            default:
                return Long.valueOf(a25Var.b());
        }
    }
}
