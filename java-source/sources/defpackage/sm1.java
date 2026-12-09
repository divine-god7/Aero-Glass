package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sm1 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ String p;
    public final /* synthetic */ zf1 q;
    public final /* synthetic */ g53 r;

    public /* synthetic */ sm1(String str, zf1 zf1Var, g53 g53Var, int i, byte b) {
        this.o = b;
        this.p = str;
        this.q = zf1Var;
        this.r = g53Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        g53 g53Var = this.r;
        zf1 zf1Var = this.q;
        String str = this.p;
        ih1 ih1Var = (ih1) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case u42.s /* 0 */:
                ym1.b(str, zf1Var, g53Var, ih1Var, e44.Z(1));
                break;
            default:
                tg5.d(str, zf1Var, g53Var, ih1Var, e44.Z(1));
                break;
        }
        return t45Var;
    }
}
