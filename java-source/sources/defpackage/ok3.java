package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ok3 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ String p;
    public final /* synthetic */ String q;
    public final /* synthetic */ boolean r;

    public /* synthetic */ ok3(String str, String str2, boolean z) {
        this.o = (byte) 1;
        this.p = str;
        this.q = str2;
        this.r = z;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        String str = this.q;
        String str2 = this.p;
        boolean z = this.r;
        hb4 hb4Var = (hb4) obj;
        switch (b) {
            case u42.s /* 0 */:
                hb4Var.getClass();
                if (z) {
                    str2 = str2 + ", " + str;
                }
                eb4.d(hb4Var, str2);
                break;
            case 1:
                hb4Var.getClass();
                eb4.d(hb4Var, str2);
                str.getClass();
                eb4.m(hb4Var, str);
                eb4.k(hb4Var, z);
                break;
            default:
                hb4Var.getClass();
                if (z) {
                    str2 = str2 + ", " + str;
                }
                eb4.d(hb4Var, str2);
                eb4.k(hb4Var, z);
                break;
        }
        return t45Var;
    }

    public /* synthetic */ ok3(boolean z, String str, String str2, byte b) {
        this.o = b;
        this.r = z;
        this.p = str;
        this.q = str2;
    }
}
