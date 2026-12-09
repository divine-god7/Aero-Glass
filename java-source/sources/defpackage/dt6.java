package defpackage;

import android.os.Trace;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class dt6 {
    public static final void a(rh0 rh0Var, Throwable th) {
        Throwable runtimeException;
        Iterator it = vh0.a.iterator();
        while (it.hasNext()) {
            try {
                ((uh0) it.next()).r(rh0Var, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    aw6.a(runtimeException, th);
                }
                Thread currentThread = Thread.currentThread();
                try {
                    currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, runtimeException);
                } catch (Throwable unused) {
                }
            }
        }
        try {
            aw6.a(th, new bw0(rh0Var));
        } catch (Throwable unused2) {
        }
        Thread currentThread2 = Thread.currentThread();
        try {
            currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
        } catch (Throwable unused3) {
        }
    }

    public static void b(a77 a77Var) {
        if (d(a77Var) || a77Var.o == null) {
            Trace.beginSection(a77Var.q);
            e(a77Var);
        } else {
            b(a77Var.o);
            e(a77Var);
        }
    }

    public static void c(a77 a77Var) {
        if (d(a77Var) || a77Var.o == null) {
            Trace.endSection();
            Trace.endSection();
        } else {
            Trace.endSection();
            c(a77Var.o);
        }
    }

    public static boolean d(a77 a77Var) {
        return a77Var.s != Thread.currentThread();
    }

    public static void e(a77 a77Var) {
        String str = a77Var.r;
        AtomicReference atomicReference = i77.a;
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        Trace.beginSection(str);
    }
}
