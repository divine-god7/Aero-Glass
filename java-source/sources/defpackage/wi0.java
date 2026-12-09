package defpackage;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wi0 {
    public final Context a;
    public final tn0 b;
    public final c23 c;
    public final long d;
    public c23 e;
    public c23 f;
    public qi0 g;
    public final w42 h;
    public final q71 i;
    public final b5 j;
    public final b5 k;
    public final li0 l;
    public final yi0 m;
    public final qs1 n;
    public final ki0 o;

    public wi0(n81 n81Var, w42 w42Var, yi0 yi0Var, tn0 tn0Var, b5 b5Var, b5 b5Var2, q71 q71Var, li0 li0Var, qs1 qs1Var, ki0 ki0Var) {
        this.b = tn0Var;
        n81Var.a();
        this.a = n81Var.a;
        this.h = w42Var;
        this.m = yi0Var;
        this.j = b5Var;
        this.k = b5Var2;
        this.i = q71Var;
        this.l = li0Var;
        this.n = qs1Var;
        this.o = ki0Var;
        this.d = System.currentTimeMillis();
        this.c = new c23((byte) 16);
    }

    public final void a(fi fiVar) {
        ki0.c();
        ki0.c();
        this.e.i();
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Initialization marker file was created.", null);
        }
        try {
            try {
                this.j.a(new ti0(this));
                this.g.h();
                if (!fiVar.d().b.a) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Collection of crash reports disabled in Crashlytics settings.", null);
                    }
                    throw new RuntimeException("Collection of crash reports disabled in Crashlytics settings.");
                }
                if (!this.g.e(fiVar)) {
                    Log.w("FirebaseCrashlytics", "Previous sessions could not be finalized.", null);
                }
                this.g.i(((ms4) ((AtomicReference) fiVar.h).get()).a);
                c();
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during asynchronous initialization.", e);
                c();
            }
        } catch (Throwable th) {
            c();
            throw th;
        }
    }

    public final void b(fi fiVar) {
        Future<?> submit = ((ik0) this.o.p).o.submit(new ri0(this, fiVar, (byte) 1));
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.", null);
        }
        try {
            submit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Log.e("FirebaseCrashlytics", "Crashlytics was interrupted during initialization.", e);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            Log.e("FirebaseCrashlytics", "Crashlytics encountered a problem during initialization.", e2);
        } catch (TimeoutException e3) {
            Log.e("FirebaseCrashlytics", "Crashlytics timed out during initialization.", e3);
        }
    }

    public final void c() {
        ki0.c();
        try {
            c23 c23Var = this.e;
            q71 q71Var = (q71) c23Var.q;
            if (new File((File) q71Var.c, (String) c23Var.p).delete()) {
                return;
            }
            Log.w("FirebaseCrashlytics", "Initialization marker file was not properly removed.", null);
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Problem encountered deleting Crashlytics initialization marker.", e);
        }
    }
}
