package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class dm implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ String p;
    public final /* synthetic */ zf1 q;

    public /* synthetic */ dm(String str, zf1 zf1Var, byte b) {
        this.o = b;
        this.p = str;
        this.q = zf1Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        zf1 zf1Var = this.q;
        String str = this.p;
        hb4 hb4Var = (hb4) obj;
        switch (b) {
            case u42.s /* 0 */:
                hb4Var.getClass();
                eb4.d(hb4Var, str);
                eb4.j(hb4Var, 0);
                eb4.c(hb4Var, null, new em(zf1Var, (byte) 0));
                break;
            case 1:
                hb4Var.getClass();
                eb4.d(hb4Var, str);
                eb4.j(hb4Var, 0);
                eb4.c(hb4Var, null, new em(zf1Var, (byte) 7));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                hb4Var.getClass();
                eb4.d(hb4Var, str);
                eb4.j(hb4Var, 0);
                eb4.c(hb4Var, null, new em(zf1Var, (byte) 5));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                hb4Var.getClass();
                eb4.d(hb4Var, str);
                eb4.j(hb4Var, 0);
                eb4.c(hb4Var, null, new em(zf1Var, (byte) 6));
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                hb4Var.getClass();
                eb4.d(hb4Var, str);
                eb4.j(hb4Var, 0);
                eb4.c(hb4Var, null, new em(zf1Var, (byte) 10));
                break;
            default:
                hb4Var.getClass();
                eb4.d(hb4Var, str);
                eb4.j(hb4Var, 0);
                eb4.c(hb4Var, null, new em(zf1Var, (byte) 11));
                break;
        }
        return t45Var;
    }
}
