package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class dg3 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ vy3 p;

    public /* synthetic */ dg3(vy3 vy3Var, byte b) {
        this.o = b;
        this.p = vy3Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        vy3 vy3Var = this.p;
        tu0 tu0Var = (tu0) obj;
        switch (b) {
            case u42.s /* 0 */:
                tu0Var.getClass();
                return new t82((b33.W((vy3Var.b - tu0Var.D(ng3.k)) - tu0Var.D(ng3.j)) & 4294967295L) | (b33.W(vy3Var.a - tu0Var.D(ng3.l)) << 32));
            case 1:
                tu0Var.getClass();
                return new t82((b33.W(vy3Var.b) & 4294967295L) | (b33.W(vy3Var.a) << 32));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                tu0Var.getClass();
                return new t82(b33.W(tu0Var.D(ng3.f) + vy3Var.d) & 4294967295L);
            default:
                tu0Var.getClass();
                return new t82((b33.W(vy3Var.b) & 4294967295L) | (b33.W(vy3Var.a) << 32));
        }
    }
}
