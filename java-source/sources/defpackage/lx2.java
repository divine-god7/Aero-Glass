package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class lx2 implements zf1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ ai0 p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ re r;
    public final /* synthetic */ w83 s;

    public /* synthetic */ lx2(ai0 ai0Var, re reVar, boolean z, w83 w83Var) {
        this.p = ai0Var;
        this.r = reVar;
        this.q = z;
        this.s = w83Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        ai0 ai0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                kp0.M(ai0Var, null, new mg0(this.r, this.q, this.s, (ne0) null, (byte) 4), 3);
                break;
            default:
                kp0.M(ai0Var, null, new hy1(this.q, this.r, this.s, null, (byte) 2), 3);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ lx2(ai0 ai0Var, boolean z, re reVar, w83 w83Var) {
        this.p = ai0Var;
        this.q = z;
        this.r = reVar;
        this.s = w83Var;
    }
}
