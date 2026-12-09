package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class p32 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ String p;

    public /* synthetic */ p32(String str, byte b) {
        this.o = b;
        this.p = str;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        String str = this.p;
        hb4 hb4Var = (hb4) obj;
        switch (b) {
            case u42.s /* 0 */:
                eb4.d(hb4Var, str);
                eb4.j(hb4Var, 5);
                break;
            default:
                eb4.d(hb4Var, str);
                break;
        }
        return t45Var;
    }
}
