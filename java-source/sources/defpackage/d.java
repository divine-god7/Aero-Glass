package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class d implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ y4 p;
    public final /* synthetic */ Context q;
    public final /* synthetic */ uf4 r;

    public /* synthetic */ d(y4 y4Var, Context context, uf4 uf4Var, byte b) {
        this.o = b;
        this.p = y4Var;
        this.q = context;
        this.r = uf4Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        uf4 uf4Var = this.r;
        Context context = this.q;
        y4 y4Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                y4Var.a(new c5("share", v23.Z(new dm3("content_type", "app"), new dm3("method", "about"))));
                ej6.d(context, uf4Var);
                break;
            default:
                y4Var.a(new c5("share", v23.Z(new dm3("content_type", "app"), new dm3("method", "settings"))));
                ej6.d(context, uf4Var);
                break;
        }
        return t45Var;
    }
}
