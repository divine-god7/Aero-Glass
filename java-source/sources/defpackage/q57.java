package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class q57 {
    public static ru6 a;

    public static synchronized void c() {
        synchronized (q57.class) {
            e47 e47Var = new e47();
            synchronized (q57.class) {
                try {
                    ru6 ru6Var = a;
                    if (ru6Var == null) {
                        ru6Var = new ru6((byte) 1);
                        a = ru6Var;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public boolean a(xw3 xw3Var) {
        return false;
    }

    public Object b() {
        throw new IllegalStateException("");
    }
}
