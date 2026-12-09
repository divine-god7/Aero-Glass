package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yl4 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ y4 p;
    public final /* synthetic */ k13 q;

    public /* synthetic */ yl4(y4 y4Var, k13 k13Var, byte b) {
        this.o = b;
        this.p = y4Var;
        this.q = k13Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        k13 k13Var = this.q;
        y4 y4Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                s13 s13Var = new s13();
                s13Var.put("permission", "contacts");
                y4Var.a(new c5("permission_request", s13Var.b()));
                k13Var.X("android.permission.READ_CONTACTS");
                break;
            default:
                s13 s13Var2 = new s13();
                s13Var2.put("permission", "contacts");
                s13Var2.put("source", "setup");
                y4Var.a(new c5("permission_request", s13Var2.b()));
                k13Var.X("android.permission.READ_CONTACTS");
                break;
        }
        return t45Var;
    }
}
