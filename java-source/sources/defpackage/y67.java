package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class y67 {
    public static final HashMap n = new HashMap();
    public final Context a;
    public final n13 b;
    public boolean g;
    public final Intent h;
    public u67 l;
    public f86 m;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final rz6 j = new IBinder.DeathRecipient() { // from class: rz6
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            y67 y67Var = y67.this;
            int i = 0;
            y67Var.b.t("reportBinderDeath", new Object[0]);
            ge.q(y67Var.i.get());
            y67Var.b.t("%s : Binder has died.", y67Var.c);
            ArrayList arrayList = y67Var.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                RemoteException remoteException = new RemoteException(String.valueOf(y67Var.c).concat(" : Binder has died."));
                ms4 ms4Var = ((pv6) obj).o;
                if (ms4Var != null) {
                    ms4Var.a(remoteException);
                }
            }
            y67Var.d.clear();
            synchronized (y67Var.f) {
                y67Var.d();
            }
        }
    };
    public final AtomicInteger k = new AtomicInteger(0);
    public final String c = "AppUpdateService";
    public final WeakReference i = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [rz6] */
    public y67(Context context, n13 n13Var, Intent intent) {
        this.a = context;
        this.b = n13Var;
        this.h = intent;
    }

    public static void b(y67 y67Var, pv6 pv6Var) {
        f86 f86Var = y67Var.m;
        n13 n13Var = y67Var.b;
        ArrayList arrayList = y67Var.d;
        int i = 0;
        if (f86Var != null || y67Var.g) {
            if (!y67Var.g) {
                pv6Var.run();
                return;
            } else {
                n13Var.t("Waiting to bind to the service.", new Object[0]);
                arrayList.add(pv6Var);
                return;
            }
        }
        n13Var.t("Initiate binding to the service.", new Object[0]);
        arrayList.add(pv6Var);
        u67 u67Var = new u67(y67Var);
        y67Var.l = u67Var;
        y67Var.g = true;
        if (y67Var.a.bindService(y67Var.h, u67Var, 1)) {
            return;
        }
        n13Var.t("Failed to bind to the service.", new Object[0]);
        y67Var.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u90 u90Var = new u90((byte) 8);
            ms4 ms4Var = ((pv6) obj).o;
            if (ms4Var != null) {
                ms4Var.a(u90Var);
            }
        }
        arrayList.clear();
    }

    public final Handler a() {
        Handler handler;
        HashMap hashMap = n;
        synchronized (hashMap) {
            try {
                if (!hashMap.containsKey(this.c)) {
                    HandlerThread handlerThread = new HandlerThread(this.c, 10);
                    handlerThread.start();
                    hashMap.put(this.c, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) hashMap.get(this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public final void c(ms4 ms4Var) {
        synchronized (this.f) {
            this.e.remove(ms4Var);
        }
        a().post(new v27(this));
    }

    public final void d() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((ms4) it.next()).a(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
