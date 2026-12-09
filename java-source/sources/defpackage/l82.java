package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class l82 {
    public static Context a;
    public static Boolean b;
    public static final mn c = new mn(5);

    public static final boolean a(yw ywVar) {
        tr4 tr4Var = x92.X(ywVar).T.e;
        tr4Var.getClass();
        return tr4Var.C;
    }

    public static void b(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                kp.t(ru3.j(i2, "at index "));
                return;
            }
        }
    }

    public static synchronized boolean c(Context context) {
        Boolean bool;
        synchronized (l82.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = a;
            if (context2 != null && (bool = b) != null && context2 == applicationContext) {
                return bool.booleanValue();
            }
            b = null;
            Boolean valueOf = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
            b = valueOf;
            a = applicationContext;
            return valueOf.booleanValue();
        }
    }
}
