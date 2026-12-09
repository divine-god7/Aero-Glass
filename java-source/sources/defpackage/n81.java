package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Trace;
import android.os.UserManager;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n81 {
    public static final Object k = new Object();
    public static final xp l = new xp(0);
    public final Context a;
    public final String b;
    public final x81 c;
    public final va0 d;
    public final AtomicBoolean e;
    public final AtomicBoolean f;
    public final zl2 g;
    public final zw3 h;
    public final CopyOnWriteArrayList i;
    public final CopyOnWriteArrayList j;

    public n81(Context context, String str, x81 x81Var) {
        byte b = 0;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.e = atomicBoolean;
        this.f = new AtomicBoolean();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.i = copyOnWriteArrayList;
        this.j = new CopyOnWriteArrayList();
        this.a = context;
        o35.q(str);
        this.b = str;
        this.c = x81Var;
        jv jvVar = q81.o;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList n = new f44(context, new n13(ComponentDiscoveryService.class), (byte) 3).n();
        Trace.endSection();
        Trace.beginSection("Runtime");
        i45 i45Var = i45.o;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(n);
        arrayList.add(new ua0(new FirebaseCommonRegistrar(), b));
        arrayList.add(new ua0(new ExecutorsRegistrar(), b));
        arrayList2.add(z90.c(context, Context.class, new Class[0]));
        arrayList2.add(z90.c(this, n81.class, new Class[0]));
        arrayList2.add(z90.c(x81Var, x81.class, new Class[0]));
        y57 y57Var = new y57((byte) 15);
        if (((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked() && q81.p.get()) {
            arrayList2.add(z90.c(jvVar, jv.class, new Class[0]));
        }
        va0 va0Var = new va0(arrayList, arrayList2, y57Var);
        this.d = va0Var;
        Trace.endSection();
        this.g = new zl2(new vp0(this, context));
        this.h = va0Var.d(xp0.class);
        k81 k81Var = new k81(this);
        a();
        if (atomicBoolean.get()) {
            sw.s.o.get();
        }
        copyOnWriteArrayList.add(k81Var);
        Trace.endSection();
    }

    public static n81 b() {
        n81 n81Var;
        synchronized (k) {
            try {
                n81Var = (n81) l.get("[DEFAULT]");
                if (n81Var == null) {
                    StringBuilder sb = new StringBuilder("Default FirebaseApp is not initialized in this process ");
                    String str = jz5.b;
                    if (str == null) {
                        str = Application.getProcessName();
                        jz5.b = str;
                    }
                    sb.append(str);
                    sb.append(". Make sure to call FirebaseApp.initializeApp(Context) first.");
                    throw new IllegalStateException(sb.toString());
                }
                ((xp0) n81Var.h.get()).b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return n81Var;
    }

    public static n81 e(Context context) {
        synchronized (k) {
            try {
                if (l.containsKey("[DEFAULT]")) {
                    return b();
                }
                x81 a = x81.a(context);
                if (a == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return f(context, a);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static n81 f(Context context, x81 x81Var) {
        n81 n81Var;
        AtomicReference atomicReference = l81.a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = l81.a;
            if (atomicReference2.get() == null) {
                l81 l81Var = new l81();
                while (true) {
                    if (atomicReference2.compareAndSet(null, l81Var)) {
                        sw.a(application);
                        sw swVar = sw.s;
                        swVar.getClass();
                        synchronized (swVar) {
                            swVar.q.add(l81Var);
                        }
                        break;
                    }
                    if (atomicReference2.get() != null) {
                        break;
                    }
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            xp xpVar = l;
            o35.z("FirebaseApp name [DEFAULT] already exists!", !xpVar.containsKey("[DEFAULT]"));
            o35.u(context, "Application context cannot be null.");
            n81Var = new n81(context, "[DEFAULT]", x81Var);
            xpVar.put("[DEFAULT]", n81Var);
        }
        n81Var.d();
        return n81Var;
    }

    public final void a() {
        o35.z("FirebaseApp was deleted", !this.f.get());
    }

    public final String c() {
        StringBuilder sb = new StringBuilder();
        a();
        byte[] bytes = this.b.getBytes(Charset.defaultCharset());
        sb.append(bytes == null ? null : Base64.encodeToString(bytes, 11));
        sb.append("+");
        a();
        byte[] bytes2 = this.c.b.getBytes(Charset.defaultCharset());
        sb.append(bytes2 != null ? Base64.encodeToString(bytes2, 11) : null);
        return sb.toString();
    }

    public final void d() {
        Context context = this.a;
        boolean isUserUnlocked = ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
        String str = this.b;
        if (isUserUnlocked) {
            StringBuilder sb = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
            a();
            sb.append(str);
            Log.i("FirebaseApp", sb.toString());
            a();
            this.d.i("[DEFAULT]".equals(str));
            ((xp0) this.h.get()).b();
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
        a();
        sb2.append(str);
        Log.i("FirebaseApp", sb2.toString());
        AtomicReference atomicReference = m81.b;
        if (atomicReference.get() == null) {
            m81 m81Var = new m81(context);
            while (!atomicReference.compareAndSet(null, m81Var)) {
                if (atomicReference.get() != null) {
                    return;
                }
            }
            context.registerReceiver(m81Var, new IntentFilter("android.intent.action.USER_UNLOCKED"));
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n81)) {
            return false;
        }
        n81 n81Var = (n81) obj;
        n81Var.a();
        return this.b.equals(n81Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        q72 q72Var = new q72((Object) this);
        q72Var.e(this.b, "name");
        q72Var.e(this.c, "options");
        return q72Var.toString();
    }
}
