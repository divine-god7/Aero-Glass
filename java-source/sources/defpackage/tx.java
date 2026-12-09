package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class tx implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ uv4 p;
    public final /* synthetic */ bg1 q;

    public /* synthetic */ tx(uv4 uv4Var, bg1 bg1Var, byte b) {
        this.o = b;
        this.p = uv4Var;
        this.q = bg1Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        bg1 bg1Var = this.q;
        uv4 uv4Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                qv4 qv4Var = (qv4) obj;
                if (uv4Var != null) {
                    uv4Var.a.setValue(qv4Var);
                }
                if (bg1Var != null) {
                    bg1Var.k(qv4Var);
                }
                return t45.a;
            default:
                uv4Var.c.add(bg1Var);
                return new d72(uv4Var, bg1Var, (byte) 4);
        }
    }
}
