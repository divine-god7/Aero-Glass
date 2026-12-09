package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class j80 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ String p;
    public final /* synthetic */ w83 q;

    public /* synthetic */ j80(String str, w83 w83Var, byte b) {
        this.o = b;
        this.p = str;
        this.q = w83Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        w83 w83Var = this.q;
        String str = this.p;
        hb4 hb4Var = (hb4) obj;
        switch (b) {
            case u42.s /* 0 */:
                hb4Var.getClass();
                eb4.j(hb4Var, 0);
                eb4.d(hb4Var, str);
                eb4.c(hb4Var, str, new tc(w83Var, (byte) 6));
                break;
            default:
                hb4Var.getClass();
                eb4.j(hb4Var, 0);
                eb4.c(hb4Var, str, new by1(w83Var, (byte) 10));
                break;
        }
        return t45Var;
    }
}
