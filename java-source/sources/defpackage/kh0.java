package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class kh0 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ mh0 p;

    public /* synthetic */ kh0(mh0 mh0Var, byte b) {
        this.o = b;
        this.p = mh0Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        mh0 mh0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                x92.T(mh0Var);
                return t45Var;
            case 1:
                mh0Var.J.e(true);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                mh0Var.J.a(true);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                mh0Var.J.c();
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                x92.T(mh0Var);
                return t45Var;
            case 5:
                mh0Var.J.o();
                break;
            case 6:
                yg0 yg0Var = mh0Var.G.w;
                yg0Var.p.r.b(mh0Var.K.e);
                break;
            default:
                vp2 vp2Var = mh0Var.G;
                qc1 qc1Var = mh0Var.L;
                if (vp2Var.b()) {
                    yj4 yj4Var = vp2Var.c;
                    if (yj4Var != null) {
                        ((qr0) yj4Var).b();
                    }
                } else {
                    qc1.b(qc1Var);
                }
                return Boolean.TRUE;
        }
        return Boolean.TRUE;
    }
}
