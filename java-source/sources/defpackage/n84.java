package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class n84 extends z3 implements pg1 {
    public final /* synthetic */ byte v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n84(p84 p84Var, byte b) {
        super(2, p84Var, p84.class, "onMouseWheelScrollStopped", "onMouseWheelScrollStopped-TH1AsA0(J)V", 4);
        this.v = b;
        switch (b) {
            case 1:
                super(2, p84Var, p84.class, "onTrackpadScrollStopped", "onTrackpadScrollStopped-TH1AsA0(J)V", 4);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.v;
        t45 t45Var = t45.a;
        Object obj3 = this.o;
        switch (b) {
            case u42.s /* 0 */:
                p84 p84Var = (p84) obj3;
                kp0.M(p84Var.X.c(), null, new o84(p84Var, ((z65) obj).a, null, (byte) 1), 3);
                break;
            default:
                p84 p84Var2 = (p84) obj3;
                kp0.M(p84Var2.X.c(), null, new o84(p84Var2, ((z65) obj).a, null, (byte) 2), 3);
                break;
        }
        return t45Var;
    }
}
