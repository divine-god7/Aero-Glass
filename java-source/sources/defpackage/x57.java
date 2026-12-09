package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class x57 {
    public static ru6 a;

    public static final g53 a(zf1 zf1Var) {
        return new k53(zf1Var);
    }

    public static synchronized w57 b() {
        w57 w57Var;
        synchronized (x57.class) {
            i57 i57Var = new i57();
            synchronized (x57.class) {
                try {
                    ru6 ru6Var = a;
                    if (ru6Var == null) {
                        ru6Var = new ru6((byte) 2);
                        a = ru6Var;
                    }
                    w57Var = (w57) ru6Var.e(i57Var);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return w57Var;
        }
        return w57Var;
    }
}
