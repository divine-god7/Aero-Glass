package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class rq5 {
    public static final String[] a = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};
    public static final tq5 b;

    static {
        tq5 tq5Var;
        int i = 0;
        while (true) {
            if (i >= 2) {
                tq5Var = new tq5();
                break;
            }
            tq5Var = null;
            try {
                tq5Var = (tq5) Class.forName(a[i]).asSubclass(tq5.class).getDeclaredConstructor(null).newInstance(null);
            } catch (Throwable unused) {
            }
            if (tq5Var != null) {
                break;
            } else {
                i++;
            }
        }
        b = tq5Var;
    }
}
