package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class jm0 implements bg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ String p;
    public final /* synthetic */ boolean q;

    public /* synthetic */ jm0(String str, boolean z) {
        this.p = str;
        this.q = z;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        boolean z = this.q;
        String str = this.p;
        hb4 hb4Var = (hb4) obj;
        switch (b) {
            case u42.s /* 0 */:
                hb4Var.getClass();
                eb4.k(hb4Var, z);
                eb4.d(hb4Var, str);
                break;
            default:
                hb4Var.getClass();
                eb4.d(hb4Var, str);
                eb4.k(hb4Var, z);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ jm0(boolean z, String str) {
        this.q = z;
        this.p = str;
    }
}
