package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class o20 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ xk3 p;
    public final /* synthetic */ sk q;

    public /* synthetic */ o20(xk3 xk3Var, sk skVar, byte b) {
        this.o = b;
        this.p = xk3Var;
        this.q = skVar;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        sk skVar = this.q;
        xk3 xk3Var = this.p;
        int intValue = ((Integer) obj).intValue();
        int intValue2 = ((Integer) obj2).intValue();
        switch (b) {
            case u42.s /* 0 */:
                xk3Var.c(skVar, intValue, intValue2);
                break;
            default:
                xk3Var.c(skVar, intValue, intValue2);
                break;
        }
        return t45Var;
    }
}
