package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class pv2 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ pm3 p;

    public /* synthetic */ pv2(pm3 pm3Var, byte b) {
        this.o = b;
        this.p = pm3Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        pm3 pm3Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                pm3Var.i((int) (((b92) obj).a >> 32));
                break;
            case 1:
                pm3Var.i(0.0f);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                float f = (int) (((b92) obj).a >> 32);
                if (f < 1.0f) {
                    f = 1.0f;
                }
                pm3Var.i(f);
                break;
            default:
                ok2 ok2Var = (ok2) obj;
                ok2Var.getClass();
                pm3Var.i(Float.intBitsToFloat((int) (w70.p(ok2Var, true).c() >> 32)));
                break;
        }
        return t45Var;
    }
}
