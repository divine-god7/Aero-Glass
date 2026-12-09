package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mt1 implements Handler.Callback {
    public static final Status o = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);
    public static final Status p = new Status(4, "The user must be signed in to make this API call.", null, null);
    public static final Object q = new Object();
    public static mt1 r;
    public long a;
    public boolean b;
    public qs4 c;
    public en5 d;
    public final Context e;
    public final it1 f;
    public final qs1 g;
    public final AtomicInteger h;
    public final AtomicInteger i;
    public final ConcurrentHashMap j;
    public final zp k;
    public final zp l;
    public final jn5 m;
    public volatile boolean n;

    public mt1(Context context, Looper looper) {
        it1 it1Var = it1.d;
        this.a = 10000L;
        this.b = false;
        this.h = new AtomicInteger(1);
        this.i = new AtomicInteger(0);
        this.j = new ConcurrentHashMap(5, 0.75f, 1);
        this.k = new zp(0);
        this.l = new zp(0);
        this.n = true;
        this.e = context;
        jn5 jn5Var = new jn5(looper, this);
        Looper.getMainLooper();
        this.m = jn5Var;
        this.f = it1Var;
        this.g = new qs1((byte) 21);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = yt6.d;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
            yt6.d = bool;
        }
        if (bool.booleanValue()) {
            this.n = false;
        }
        jn5Var.sendMessage(jn5Var.obtainMessage(6));
    }

    public static Status c(kh khVar, ed0 ed0Var) {
        return new Status(17, "API: " + ((String) khVar.b.q) + " is not available on this device. Connection failed with: " + String.valueOf(ed0Var), ed0Var.q, ed0Var);
    }

    public static mt1 f(Context context) {
        mt1 mt1Var;
        HandlerThread handlerThread;
        synchronized (q) {
            mt1Var = r;
            if (mt1Var == null) {
                synchronized (g17.g) {
                    try {
                        handlerThread = g17.i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            g17.i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = g17.i;
                        }
                    } finally {
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = it1.c;
                mt1 mt1Var2 = new mt1(applicationContext, looper);
                r = mt1Var2;
                mt1Var = mt1Var2;
            }
        }
        return mt1Var;
    }

    public final boolean a() {
        if (this.b) {
            return false;
        }
        l44 l44Var = (l44) k44.k().o;
        if (l44Var != null && !l44Var.p) {
            return false;
        }
        int i = ((SparseIntArray) this.g.o).get(203400000, -1);
        return i == -1 || i == 0;
    }

    public final boolean b(ed0 ed0Var, int i) {
        it1 it1Var = this.f;
        it1Var.getClass();
        Context context = this.e;
        if (!l82.c(context)) {
            int i2 = ed0Var.p;
            PendingIntent pendingIntent = ed0Var.q;
            if (!((i2 == 0 || pendingIntent == null) ? false : true)) {
                pendingIntent = null;
                Intent a = it1Var.a(i2, context, null);
                if (a != null) {
                    pendingIntent = PendingIntent.getActivity(context, 0, a, 201326592);
                }
            }
            if (pendingIntent != null) {
                int i3 = GoogleApiActivity.p;
                Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
                intent.putExtra("pending_intent", pendingIntent);
                intent.putExtra("failing_client_id", i);
                intent.putExtra("notify_manager", true);
                it1Var.f(context, i2, PendingIntent.getActivity(context, 0, intent, fn5.a | 134217728));
                return true;
            }
        }
        return false;
    }

    public final em5 d(ht1 ht1Var) {
        kh khVar = ht1Var.e;
        ConcurrentHashMap concurrentHashMap = this.j;
        em5 em5Var = (em5) concurrentHashMap.get(khVar);
        if (em5Var == null) {
            em5Var = new em5(this, ht1Var);
            concurrentHashMap.put(khVar, em5Var);
        }
        if (em5Var.e.j()) {
            this.l.add(khVar);
        }
        em5Var.n();
        return em5Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(defpackage.ms4 r10, int r11, defpackage.ht1 r12) {
        /*
            r9 = this;
            if (r11 == 0) goto L74
            kh r3 = r12.e
            boolean r12 = r9.a()
            r8 = 1
            if (r12 != 0) goto Lc
            goto L46
        Lc:
            k44 r12 = defpackage.k44.k()
            java.lang.Object r12 = r12.o
            l44 r12 = (defpackage.l44) r12
            if (r12 == 0) goto L49
            boolean r0 = r12.p
            if (r0 == 0) goto L46
            boolean r12 = r12.q
            java.util.concurrent.ConcurrentHashMap r0 = r9.j
            java.lang.Object r0 = r0.get(r3)
            em5 r0 = (defpackage.em5) r0
            if (r0 == 0) goto L4a
            bh r1 = r0.e
            boolean r2 = r1 instanceof defpackage.ix
            if (r2 == 0) goto L46
            ix r1 = (defpackage.ix) r1
            ok6 r2 = r1.J
            if (r2 == 0) goto L4a
            boolean r2 = r1.e()
            if (r2 != 0) goto L4a
            fd0 r12 = defpackage.lm5.a(r0, r1, r11)
            if (r12 == 0) goto L46
            int r1 = r0.o
            int r1 = r1 + r8
            r0.o = r1
            boolean r12 = r12.q
            goto L4a
        L46:
            r11 = 0
            r1 = r9
            goto L63
        L49:
            r12 = r8
        L4a:
            lm5 r0 = new lm5
            r1 = 0
            if (r12 == 0) goto L55
            long r4 = java.lang.System.currentTimeMillis()
            goto L56
        L55:
            r4 = r1
        L56:
            if (r12 == 0) goto L5c
            long r1 = android.os.SystemClock.elapsedRealtime()
        L5c:
            r6 = r1
            r1 = r9
            r2 = r11
            r0.<init>(r1, r2, r3, r4, r6)
            r11 = r0
        L63:
            if (r11 == 0) goto L74
            t67 r9 = r10.a
            jn5 r10 = r1.m
            r10.getClass()
            p14 r12 = new p14
            r12.<init>(r10, r8)
            r9.a(r12, r11)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mt1.e(ms4, int, ht1):void");
    }

    public final void g(ed0 ed0Var, int i) {
        if (b(ed0Var, i)) {
            return;
        }
        jn5 jn5Var = this.m;
        jn5Var.sendMessage(jn5Var.obtainMessage(5, i, 0, ed0Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x02fd  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleMessage(android.os.Message r13) {
        /*
            Method dump skipped, instructions count: 1070
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mt1.handleMessage(android.os.Message):boolean");
    }
}
