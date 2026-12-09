package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class kx1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ y4 p;
    public final /* synthetic */ ai0 q;
    public final /* synthetic */ gk2 r;

    public /* synthetic */ kx1(y4 y4Var, ai0 ai0Var, gk2 gk2Var, byte b) {
        this.o = b;
        this.p = y4Var;
        this.q = ai0Var;
        this.r = gk2Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        gk2 gk2Var = this.r;
        ai0 ai0Var = this.q;
        y4 y4Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                y4Var.a(new c5("lock_offer_not_now"));
                return kp0.M(ai0Var, null, new yx1(gk2Var, null, (byte) 7), 3);
            default:
                s13 s13Var = new s13();
                s13Var.put("setting", "developer_options");
                s13Var.put("value", "on");
                y4Var.a(new c5("setting_change", s13Var.b()));
                kp0.M(ai0Var, null, new yx1(gk2Var, null, (byte) 6), 3);
                return t45.a;
        }
    }
}
