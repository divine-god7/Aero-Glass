package defpackage;

import java.lang.Thread;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ob6 implements Thread.UncaughtExceptionHandler {
    public final String a;
    public final /* synthetic */ xb6 b;

    public ob6(xb6 xb6Var, String str) {
        this.b = xb6Var;
        this.a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.b.d().t.b(th, this.a);
    }
}
