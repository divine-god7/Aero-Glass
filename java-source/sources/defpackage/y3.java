package defpackage;

import android.content.Context;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class y3 implements bx3 {
    public static b03 a(l91 l91Var, x10 x10Var) {
        l91Var.getClass();
        x10Var.getClass();
        return new b03(l91Var, x10Var);
    }

    public static q24 b() {
        return new q24();
    }

    public static rn c() {
        return new rn(new iz1(new gr4(new sr3((byte) 4)), (byte) 29));
    }

    public static mx4 d(Context context, t55 t55Var) {
        return new mx4(new bo0(context, (byte) 0), t55Var, new bo0(context, (byte) 1));
    }

    public static gc5 e(Context context, cx3 cx3Var) {
        cx3Var.getClass();
        if (!dl0.a(context)) {
            return ra3.a;
        }
        Object obj = cx3Var.get();
        obj.getClass();
        return (gc5) obj;
    }

    public static md5 f(Context context, nn0 nn0Var) {
        nn0Var.getClass();
        return dl0.a(context) ? (md5) nn0Var.get() : sa3.a;
    }
}
