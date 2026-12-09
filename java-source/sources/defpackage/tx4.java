package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class tx4 {
    public static final ThreadLocal a = new ThreadLocal();

    public static d51 a() {
        ThreadLocal threadLocal = a;
        d51 d51Var = (d51) threadLocal.get();
        if (d51Var != null) {
            return d51Var;
        }
        oy oyVar = new oy(Thread.currentThread());
        threadLocal.set(oyVar);
        return oyVar;
    }
}
