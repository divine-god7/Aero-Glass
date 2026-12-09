package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rb6 extends FutureTask implements Comparable {
    public final long o;
    public final boolean p;
    public final String q;
    public final /* synthetic */ xb6 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb6(xb6 xb6Var, Callable callable, boolean z) {
        super(callable);
        this.r = xb6Var;
        long andIncrement = xb6.y.getAndIncrement();
        this.o = andIncrement;
        this.q = "Task exception on worker thread";
        this.p = z;
        if (andIncrement == Long.MAX_VALUE) {
            xb6Var.d().t.a("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        rb6 rb6Var = (rb6) obj;
        boolean z = rb6Var.p;
        boolean z2 = this.p;
        if (z2 != z) {
            return !z2 ? 1 : -1;
        }
        long j = rb6Var.o;
        long j2 = this.o;
        if (j2 < j) {
            return -1;
        }
        if (j2 > j) {
            return 1;
        }
        this.r.d().u.b(Long.valueOf(j2), "Two tasks share the same index. index");
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        this.r.d().t.b(th, this.q);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb6(xb6 xb6Var, Runnable runnable, boolean z, String str) {
        super(runnable, null);
        this.r = xb6Var;
        long andIncrement = xb6.y.getAndIncrement();
        this.o = andIncrement;
        this.q = str;
        this.p = z;
        if (andIncrement == Long.MAX_VALUE) {
            xb6Var.d().t.a("Tasks index overflow");
        }
    }
}
