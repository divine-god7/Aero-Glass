package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class gu6 implements zw3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g25 b;

    public /* synthetic */ gu6(g25 g25Var, byte b) {
        this.a = b;
        this.b = g25Var;
    }

    @Override // defpackage.zw3
    public final Object get() {
        byte b = this.a;
        g25 g25Var = this.b;
        switch (b) {
            case u42.s /* 0 */:
                return g25Var.a("FIREBASE_ML_SDK", new b41("json"), av1.A);
            case 1:
                return g25Var.a("FIREBASE_ML_SDK", new b41("proto"), y57.A);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return g25Var.a("FIREBASE_ML_SDK", new b41("json"), av1.B);
            default:
                return g25Var.a("FIREBASE_ML_SDK", new b41("proto"), y57.B);
        }
    }
}
