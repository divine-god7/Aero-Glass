package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class xf0 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ai0 p;
    public final /* synthetic */ eg0 q;

    public /* synthetic */ xf0(eg0 eg0Var, ai0 ai0Var) {
        this.o = (byte) 0;
        this.q = eg0Var;
        this.p = ai0Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        eg0 eg0Var = this.q;
        ai0 ai0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                if (eg0Var != null) {
                    kp0.M(ai0Var, null, new zf0(eg0Var, null, (byte) 0), 3);
                    break;
                }
                break;
            case 1:
                kp0.M(ai0Var, null, new zf0(eg0Var, null, (byte) 2), 3);
                break;
            default:
                kp0.M(ai0Var, null, new zf0(eg0Var, null, (byte) 1), 3);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ xf0(ai0 ai0Var, eg0 eg0Var, byte b) {
        this.o = b;
        this.p = ai0Var;
        this.q = eg0Var;
    }
}
