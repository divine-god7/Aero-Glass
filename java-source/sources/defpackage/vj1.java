package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class vj1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ai0 p;
    public final /* synthetic */ gk2 q;

    public /* synthetic */ vj1(ai0 ai0Var, gk2 gk2Var, byte b) {
        this.o = b;
        this.p = ai0Var;
        this.q = gk2Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        byte b2 = 0;
        t45 t45Var = t45.a;
        ne0 ne0Var = null;
        gk2 gk2Var = this.q;
        ai0 ai0Var = this.p;
        byte b3 = 3;
        switch (b) {
            case u42.s /* 0 */:
                kp0.M(ai0Var, null, new wj1(gk2Var, ((Boolean) obj).booleanValue(), ne0Var, b2), 3);
                break;
            case 1:
                wl1 wl1Var = (wl1) obj;
                wl1Var.getClass();
                kp0.M(ai0Var, null, new n((Object) gk2Var, (Object) wl1Var, ne0Var, (byte) 22), 3);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                kp0.M(ai0Var, null, new wj1(gk2Var, ((Boolean) obj).booleanValue(), ne0Var, (byte) 2), 3);
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ra5 ra5Var = (ra5) obj;
                ra5Var.getClass();
                kp0.M(ai0Var, null, new gy1(gk2Var, ra5Var, ne0Var, b2), 3);
                break;
            default:
                kp0.M(ai0Var, null, new wj1(gk2Var, ((Boolean) obj).booleanValue(), ne0Var, b3), 3);
                break;
        }
        return t45Var;
    }
}
