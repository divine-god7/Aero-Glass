package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class zk implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ qm3 p;

    public /* synthetic */ zk(qm3 qm3Var, byte b) {
        this.o = b;
        this.p = qm3Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        qm3 qm3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return Integer.valueOf(qm3Var.h());
            case 1:
                return Integer.valueOf(qm3Var.h());
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                qm3Var.i(qm3Var.h() - 1);
                return t45.a;
            default:
                return Integer.valueOf(qm3Var.h());
        }
    }
}
