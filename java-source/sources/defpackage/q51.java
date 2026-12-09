package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class q51 extends p51 implements dr0 {
    public final Executor q;

    public q51(Executor executor) {
        Method method;
        this.q = executor;
        Method method2 = vc0.a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = vc0.a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.th0
    public final void F(rh0 rh0Var, Runnable runnable) {
        try {
            this.q.execute(runnable);
        } catch (RejectedExecutionException e) {
            or4.h(rh0Var, yv6.a("The task was rejected", e));
            lq0 lq0Var = vw0.a;
            bq0.q.F(rh0Var, runnable);
        }
    }

    @Override // defpackage.p51
    public final Executor J() {
        return this.q;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.q;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof q51) && ((q51) obj).q == this.q;
    }

    public final int hashCode() {
        return System.identityHashCode(this.q);
    }

    @Override // defpackage.dr0
    public final void j(long j, x30 x30Var) {
        Executor executor = this.q;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            m30 m30Var = new m30(this, x30Var, (byte) 2);
            rh0 rh0Var = x30Var.s;
            try {
                scheduledFuture = scheduledExecutorService.schedule(m30Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                or4.h(rh0Var, yv6.a("The task was rejected", e));
            }
        }
        if (scheduledFuture != null) {
            x30Var.x(new r30(scheduledFuture));
        } else {
            pp0.y.j(j, x30Var);
        }
    }

    @Override // defpackage.th0
    public final String toString() {
        return this.q.toString();
    }

    @Override // defpackage.dr0
    public final gx0 u(long j, Runnable runnable, rh0 rh0Var) {
        Executor executor = this.q;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                or4.h(rh0Var, yv6.a("The task was rejected", e));
            }
        }
        return scheduledFuture != null ? new fx0(scheduledFuture) : pp0.y.u(j, runnable, rh0Var);
    }
}
