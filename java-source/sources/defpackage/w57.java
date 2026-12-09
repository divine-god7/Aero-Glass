package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w57 {
    public static yy5 k;
    public static final lz5 l;
    public final String a;
    public final String b;
    public final r57 c;
    public final eg4 d;
    public final t67 e;
    public final t67 f;
    public final String g;
    public final int h;
    public final HashMap i = new HashMap();
    public final HashMap j = new HashMap();

    static {
        Object[] objArr = {"optional-module-barcode", "com.google.android.gms.vision.barcode"};
        objArr[0].getClass();
        objArr[1].getClass();
        l = new lz5(objArr, (byte) 0);
    }

    public w57(Context context, eg4 eg4Var, r57 r57Var) {
        this.a = context.getPackageName();
        this.b = n90.a(context);
        this.d = eg4Var;
        this.c = r57Var;
        y57.x();
        this.g = "subject-segmentation";
        qs1.i();
        this.e = qs1.n(new ci6(this, (byte) 4));
        qs1.i();
        eg4Var.getClass();
        this.f = qs1.n(new xt6(eg4Var, (byte) 2));
        lz5 lz5Var = l;
        this.h = lz5Var.containsKey("subject-segmentation") ? z11.d(context, (String) lz5Var.get("subject-segmentation"), false) : -1;
    }

    public static long a(ArrayList arrayList, double d) {
        return ((Long) arrayList.get(Math.max(((int) Math.ceil((d / 100.0d) * arrayList.size())) - 1, 0))).longValue();
    }

    public final void b(v57 v57Var, px6 px6Var) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (d(px6Var, elapsedRealtime)) {
            this.i.put(px6Var, Long.valueOf(elapsedRealtime));
            x06.a(1, new ge5(this, v57Var.zza(), px6Var, c(), (byte) 11));
        }
    }

    public final String c() {
        t67 t67Var = this.e;
        if (t67Var.j()) {
            return (String) t67Var.h();
        }
        return nq2.c.a(this.g);
    }

    public final boolean d(px6 px6Var, long j) {
        HashMap hashMap = this.i;
        return hashMap.get(px6Var) == null || j - ((Long) hashMap.get(px6Var)).longValue() > 30000;
    }
}
