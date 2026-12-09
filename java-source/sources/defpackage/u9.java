package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class u9 implements Runnable {
    public final /* synthetic */ byte o;
    public final /* synthetic */ zf1 p;

    public /* synthetic */ u9(zf1 zf1Var, byte b) {
        this.o = b;
        this.p = zf1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        zf1 zf1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                zf1Var.a();
                break;
            case 1:
                zf1Var.a();
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                zf1Var.a();
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                zf1Var.a();
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                zf1Var.a();
                break;
            case 5:
                zf1Var.a();
                break;
            case 6:
                zf1Var.a();
                break;
            default:
                try {
                    zf1Var.a();
                    break;
                } catch (RuntimeException unused) {
                    return;
                }
        }
    }
}
