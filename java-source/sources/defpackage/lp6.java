package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class lp6 {
    public static final bd2 a(bd2 bd2Var) {
        bd2Var.getClass();
        return bd2Var.c().h() ? bd2Var : new cc3(bd2Var);
    }

    public static void b(Object obj, String str) {
        if (obj != null) {
            return;
        }
        kp.t(str.concat(" must not be null"));
    }
}
