package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class z21 extends fv6 {
    public final /* synthetic */ fv6 a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public z21(fv6 fv6Var, ThreadPoolExecutor threadPoolExecutor) {
        this.a = fv6Var;
        this.b = threadPoolExecutor;
    }

    @Override // defpackage.fv6
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.fv6
    public final void b(y8 y8Var) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(y8Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
