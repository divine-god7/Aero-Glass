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
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class o57 {
    public static final HashMap n = new HashMap();
    public final Context a;
    public final r91 b;
    public boolean g;
    public final Intent h;
    public w27 l;
    public b86 m;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Object f = new Object();
    public final tn6 j = new IBinder.DeathRecipient() { // from class: tn6
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            o57 o57Var = o57.this;
            int i = 0;
            o57Var.b.a("reportBinderDeath", new Object[0]);
            if (o57Var.i.get() != null) {
                kp.x();
                return;
            }
            o57Var.b.a("%s : Binder has died.", o57Var.c);
            ArrayList arrayList = o57Var.d;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                RemoteException remoteException = new RemoteException(String.valueOf(o57Var.c).concat(" : Binder has died."));
                ms4 ms4Var = ((sk6) obj).o;
                if (ms4Var != null) {
                    ms4Var.a(remoteException);
                }
            }
            o57Var.d.clear();
            synchronized (o57Var.f) {
                o57Var.c();
            }
        }
    };
    public final AtomicInteger k = new AtomicInteger(0);
    public final String c = "com.google.android.finsky.inappreviewservice.InAppReviewService";
    public final WeakReference i = new WeakReference(null);

    /* JADX WARN: Type inference failed for: r0v3, types: [tn6] */
    public o57(Context context, r91 r91Var, Intent intent) {
        this.a = context;
        this.b = r91Var;
        this.h = intent;
    }

    public static void b(o57 o57Var, g86 g86Var) {
        b86 b86Var = o57Var.m;
        r91 r91Var = o57Var.b;
        ArrayList arrayList = o57Var.d;
        int i = 0;
        if (b86Var != null || o57Var.g) {
            if (!o57Var.g) {
                g86Var.run();
                return;
            } else {
                r91Var.a("Waiting to bind to the service.", new Object[0]);
                arrayList.add(g86Var);
                return;
            }
        }
        r91Var.a("Initiate binding to the service.", new Object[0]);
        arrayList.add(g86Var);
        w27 w27Var = new w27(o57Var);
        o57Var.l = w27Var;
        o57Var.g = true;
        if (o57Var.a.bindService(o57Var.h, w27Var, 1)) {
            return;
        }
        r91Var.a("Failed to bind to the service.", new Object[0]);
        o57Var.g = false;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            u90 u90Var = new u90("Failed to bind to the service.", (byte) 7);
            ms4 ms4Var = ((sk6) obj).o;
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

    public final void c() {
        HashSet hashSet = this.e;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((ms4) it.next()).a(new RemoteException(String.valueOf(this.c).concat(" : Binder has died.")));
        }
        hashSet.clear();
    }
}
