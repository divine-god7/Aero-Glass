package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class t5 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ez3 p;

    public /* synthetic */ t5(ez3 ez3Var, byte b) {
        this.o = b;
        this.p = ez3Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        boolean z = true;
        ez3 ez3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ez3Var.o = (zc1) obj;
                return Boolean.TRUE;
            case 1:
                bi1 bi1Var = (bi1) obj;
                if (x92.j(bi1Var.K0(), "waiting")) {
                    ez3Var.o = bi1Var;
                    z = false;
                }
                return Boolean.valueOf(z);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                r22 r22Var = (r22) obj;
                Object obj2 = ez3Var.o;
                if (obj2 == null && r22Var.E) {
                    ez3Var.o = r22Var;
                } else if (obj2 != null) {
                    r22Var.getClass();
                }
                return Boolean.TRUE;
            default:
                fr0 fr0Var = (l25) obj;
                if (((f53) fr0Var).o.B) {
                    ez3Var.o = fr0Var;
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
