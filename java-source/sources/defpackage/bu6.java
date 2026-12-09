package defpackage;

import android.content.Context;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bu6 {
    public static a67 j;
    public static final lz5 k;
    public final String a;
    public final String b;
    public final ut6 c;
    public final eg4 d;
    public final t67 e;
    public final t67 f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        k = new lz5(objArr, (byte) 1);
    }

    public bu6(Context context, eg4 eg4Var, ut6 ut6Var) {
        new HashMap();
        this.a = context.getPackageName();
        this.b = n90.a(context);
        this.d = eg4Var;
        this.c = ut6Var;
        av6.s();
        this.g = "vision-common";
        qs1.i();
        this.e = qs1.n(new ci6(this, (byte) 2));
        qs1.i();
        eg4Var.getClass();
        this.f = qs1.n(new xt6(eg4Var, (byte) 0));
        lz5 lz5Var = k;
        this.h = lz5Var.containsKey("vision-common") ? z11.d(context, (String) lz5Var.get("vision-common"), false) : -1;
    }
}
