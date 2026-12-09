package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class hl implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ qm3 p;

    public /* synthetic */ hl(qm3 qm3Var, byte b) {
        this.o = b;
        this.p = qm3Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        qm3 qm3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                qm3Var.i((int) (((b92) obj).a >> 32));
                break;
            case 1:
                ok2 ok2Var = (ok2) obj;
                ok2Var.getClass();
                qm3Var.i(b33.W(Float.intBitsToFloat((int) (ok2Var.j(0L) & 4294967295L))));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((fr2) obj).getClass();
                qm3Var.i(qm3Var.h() + 1);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((jr2) obj).getClass();
                qm3Var.i(qm3Var.h() + 1);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                qm3Var.i(((Integer) obj).intValue());
                break;
            case 5:
                ok2 ok2Var2 = (ok2) obj;
                ok2Var2.getClass();
                qm3Var.i(b33.W(Float.intBitsToFloat((int) (ok2Var2.j(0L) & 4294967295L))));
                break;
            default:
                qm3Var.i(((Integer) obj).intValue());
                break;
        }
        return t45Var;
    }
}
