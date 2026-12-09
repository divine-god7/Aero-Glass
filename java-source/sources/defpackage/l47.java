package defpackage;

import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l47 implements s47 {
    public static boolean c;
    public final bq4 a;
    public final int b = Math.max(5, 10);

    public l47(bq4 bq4Var) {
        this.a = bq4Var;
    }

    @Override // defpackage.s47
    public final void zza() {
        synchronized (l47.class) {
            try {
                if (!c) {
                    pm5 pm5Var = new pm5(this);
                    long j = this.b;
                    TimeUnit timeUnit = TimeUnit.MINUTES;
                    u53 u53Var = (u53) this.a.get();
                    ed6 ed6Var = new ed6(this, pm5Var, u53Var, j);
                    u53Var.getClass();
                    k35 k35Var = new k35(Executors.callable(ed6Var, null));
                    s53 s53Var = new s53(k35Var, u53Var.p.schedule(k35Var, j, timeUnit));
                    s53Var.a(new dw0((Object) s53Var, (byte) 17), kw0.o);
                    c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
