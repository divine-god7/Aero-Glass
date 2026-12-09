package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class zn6 {
    public static void a() {
        Exception exc = new Exception();
        String simpleName = xl5.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }

    public static final kd5 b(jk5 jk5Var, qg0 qg0Var, bg1 bg1Var, ih1 ih1Var, int i) {
        bg1Var.getClass();
        Context context = (Context) ih1Var.j(e7.b);
        w83 F = ux5.F(bg1Var, ih1Var);
        boolean f = ((((i & 14) ^ 6) > 4 && ih1Var.f(jk5Var)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && ih1Var.f(qg0Var)) || (i & 48) == 32) | ih1Var.f(context);
        Object P = ih1Var.P();
        if (f || P == yb0.a) {
            P = new kd5(jk5Var, qg0Var, F, context);
            ih1Var.m0(P);
        }
        return (kd5) P;
    }
}
