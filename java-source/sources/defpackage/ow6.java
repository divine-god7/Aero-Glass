package defpackage;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ow6 {
    public static final Object i = new Object();
    public static final AtomicReference j = new AtomicReference();
    public static volatile ow6 k = null;
    public static final bq4 l = eg6.a(ya6.s);
    public final au6 a = new au6();
    public final Context b;
    public final bq4 c;
    public final bq4 d;
    public final bq4 e;
    public final u57 f;
    public final bq4 g;
    public final g47 h;

    public ow6(Context context, bq4 bq4Var, bq4 bq4Var2, bq4 bq4Var3, bq4 bq4Var4, bq4 bq4Var5) {
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        bq4Var.getClass();
        bq4Var2.getClass();
        bq4Var3.getClass();
        bq4Var4.getClass();
        bq4Var5.getClass();
        bq4 a = eg6.a(bq4Var);
        bq4 a2 = eg6.a(bq4Var2);
        bq4 a3 = eg6.a(new qs1(bq4Var3));
        eg6.a(bq4Var4);
        bq4 a4 = eg6.a(bq4Var5);
        this.b = applicationContext;
        this.c = a;
        this.d = a2;
        this.e = a3;
        this.f = new u57(applicationContext, a, a2);
        this.g = a4;
        this.h = new g47(applicationContext, a, a3, a2);
    }

    public static void b() {
        synchronized (zi6.a) {
        }
        if (j.get() == null && zi6.b == null) {
            zi6.b = new nt1((byte) 3);
        }
    }

    public final u53 a() {
        return (u53) this.c.get();
    }
}
