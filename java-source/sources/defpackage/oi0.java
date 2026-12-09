package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Stack;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class oi0 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ fi d;
    public final /* synthetic */ qi0 e;

    public oi0(qi0 qi0Var, long j, Throwable th, Thread thread, fi fiVar) {
        this.e = qi0Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = fiVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it;
        long j = this.a;
        long j2 = j / 1000;
        qi0 qi0Var = this.e;
        NavigableSet d = ((fk0) qi0Var.m.b).d();
        Boolean bool = null;
        String str = !d.isEmpty() ? (String) d.first() : null;
        String str2 = "FirebaseCrashlytics";
        if (str == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return dh6.h(null);
        }
        qi0Var.c.i();
        sh shVar = qi0Var.m;
        String concat = "Persisting fatal event for session ".concat(str);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        bk0 bk0Var = (bk0) shVar.a;
        Context context = bk0Var.a;
        int i = context.getResources().getConfiguration().orientation;
        q72 q72Var = bk0Var.d;
        Stack stack = new Stack();
        for (Throwable th = this.b; th != null; th = th.getCause()) {
            stack.push(th);
        }
        m40 m40Var = null;
        while (!stack.isEmpty()) {
            Throwable th2 = (Throwable) stack.pop();
            Boolean bool2 = bool;
            int i2 = i;
            String localizedMessage = th2.getLocalizedMessage();
            Stack stack2 = stack;
            String name = th2.getClass().getName();
            String str3 = str2;
            StackTraceElement[] k = q72Var.k(th2.getStackTrace());
            m40 m40Var2 = new m40();
            m40Var2.o = localizedMessage;
            m40Var2.r = name;
            m40Var2.p = k;
            m40Var2.q = m40Var;
            m40Var = m40Var2;
            stack = stack2;
            i = i2;
            bool = bool2;
            str2 = str3;
        }
        Boolean bool3 = bool;
        String str4 = str2;
        int i3 = i;
        ot otVar = new ot();
        otVar.b = "crash";
        otVar.a = j2;
        otVar.g = (byte) (otVar.g | 1);
        pj0 w = y57.w.w(context);
        int i4 = ((au) w).c;
        Boolean valueOf = i4 > 0 ? Boolean.valueOf(i4 != 100) : bool3;
        ArrayList v = y57.v(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) m40Var.p;
        Thread thread = this.c;
        String name2 = thread.getName();
        if (name2 == null) {
            kp.t("Null name");
            return bool3;
        }
        List d2 = bk0.d(stackTraceElementArr, 4);
        if (d2 == null) {
            kp.t("Null frames");
            return bool3;
        }
        arrayList.add(new wt(name2, 4, d2));
        Iterator<Map.Entry<Thread, StackTraceElement[]>> it2 = Thread.getAllStackTraces().entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<Thread, StackTraceElement[]> next = it2.next();
            Thread key = next.getKey();
            if (key.equals(thread)) {
                it = it2;
            } else {
                StackTraceElement[] k2 = q72Var.k(next.getValue());
                String name3 = key.getName();
                if (name3 == null) {
                    kp.t("Null name");
                    return bool3;
                }
                List d3 = bk0.d(k2, 0);
                if (d3 == null) {
                    kp.t("Null frames");
                    return bool3;
                }
                it = it2;
                arrayList.add(new wt(name3, 0, d3));
            }
            it2 = it;
        }
        List unmodifiableList = Collections.unmodifiableList(arrayList);
        ut c = bk0.c(m40Var, 0);
        vt e = bk0.e();
        List a = bk0Var.a();
        if (a == null) {
            kp.t("Null binaries");
            return bool3;
        }
        otVar.c = new rt(new st(unmodifiableList, c, null, null, e, a), null, null, valueOf, w, v, i3);
        otVar.d = bk0Var.b(i3);
        pt a2 = otVar.a();
        q72 q72Var2 = (q72) shVar.d;
        q71 q71Var = (q71) shVar.e;
        ((fk0) shVar.b).e(sh.i(sh.h(a2, q72Var2, q71Var, t31.o), q71Var), str, true);
        try {
        } catch (IOException e2) {
            Log.w(str4, "Could not create app exception marker file.", e2);
        }
        if (!new File((File) qi0Var.g.c, ".ae" + j).createNewFile()) {
            throw new IOException("Create new file failed.");
        }
        fi fiVar = this.d;
        qi0Var.b(false, fiVar, false);
        qi0Var.c(new k20().a, Boolean.FALSE);
        return !qi0Var.b.b() ? dh6.h(bool3) : ((ms4) ((AtomicReference) fiVar.h).get()).a.k((ik0) qi0Var.e.p, new k44(this, str));
    }
}
