package defpackage;

import java.util.concurrent.Future;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ny6 {
    public static Object a(Future future) {
        Object obj;
        if (!future.isDone()) {
            kp.w(tf6.a("Future was expected to be done: %s", future));
            return null;
        }
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static bt2 b(bt2 bt2Var) {
        if (bt2Var.isDone()) {
            return bt2Var;
        }
        ch1 ch1Var = new ch1();
        ch1Var.s = bt2Var;
        bt2Var.a(ch1Var, kw0.o);
        return ch1Var;
    }
}
