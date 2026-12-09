package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class dj1 implements qg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ dj1(m93 m93Var, l93 l93Var) {
        this.o = (byte) 1;
        this.p = m93Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj4 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ab0 ab0Var = (ab0) obj4;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                ((a00) obj).getClass();
                if (!ih1Var.U(intValue & 1, (intValue & 17) != 16)) {
                    ih1Var.X();
                    break;
                } else {
                    ab0Var.f(ih1Var, 6);
                    break;
                }
            case 1:
                m93 m93Var = (m93) obj4;
                m93.w.set(m93Var, null);
                m93Var.e(null);
                break;
            default:
                ((lb4) obj4).c();
                break;
        }
        return t45Var;
    }

    public /* synthetic */ dj1(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }
}
