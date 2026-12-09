package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class fh5 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ai0 p;
    public final /* synthetic */ a05 q;

    public /* synthetic */ fh5(ai0 ai0Var, a05 a05Var, byte b) {
        this.o = b;
        this.p = ai0Var;
        this.q = a05Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        a05 a05Var = this.q;
        ai0 ai0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                kp0.M(ai0Var, null, new bi5(a05Var, null, (byte) 2), 3);
                break;
            default:
                kp0.M(ai0Var, null, new bi5(a05Var, null, (byte) 1), 3);
                break;
        }
        return t45Var;
    }
}
