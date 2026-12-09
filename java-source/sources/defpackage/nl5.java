package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nl5 {
    public static final nl5 b;
    public qn0 a;

    static {
        nl5 nl5Var = new nl5();
        nl5Var.a = null;
        b = nl5Var;
    }

    public static qn0 a(Context context) {
        qn0 qn0Var;
        nl5 nl5Var = b;
        synchronized (nl5Var) {
            try {
                qn0Var = nl5Var.a;
                if (qn0Var == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    qn0Var = new qn0(context);
                    nl5Var.a = qn0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return qn0Var;
    }
}
