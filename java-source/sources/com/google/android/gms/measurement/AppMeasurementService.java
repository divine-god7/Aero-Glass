package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;
import defpackage.e95;
import defpackage.gf6;
import defpackage.m30;
import defpackage.qs1;
import defpackage.ui6;
import defpackage.ul6;
import defpackage.wr6;
import defpackage.wv6;
import defpackage.xx6;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class AppMeasurementService extends Service implements wv6 {
    public qs1 o;

    @Override // defpackage.wv6
    public final boolean a(int i) {
        return stopSelfResult(i);
    }

    @Override // defpackage.wv6
    public final void b(Intent intent) {
        SparseArray sparseArray = e95.a;
        int intExtra = intent.getIntExtra("androidx.contentpager.content.wakelockid", 0);
        if (intExtra == 0) {
            return;
        }
        SparseArray sparseArray2 = e95.a;
        synchronized (sparseArray2) {
            try {
                PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) sparseArray2.get(intExtra);
                if (wakeLock != null) {
                    wakeLock.release();
                    sparseArray2.remove(intExtra);
                } else {
                    Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + intExtra);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wv6
    public final void c(JobParameters jobParameters) {
        throw new UnsupportedOperationException();
    }

    public final qs1 d() {
        qs1 qs1Var = this.o;
        if (qs1Var != null) {
            return qs1Var;
        }
        qs1 qs1Var2 = new qs1(this);
        this.o = qs1Var2;
        return qs1Var2;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        qs1 d = d();
        if (intent == null) {
            Log.e("FA", "onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new ul6(xx6.B((Service) d.o));
        }
        Log.w("FA", "onBind received unknown action: ".concat(String.valueOf(action)));
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        Log.v("FA", ((Service) d().o).getClass().getSimpleName().concat(" is starting up."));
    }

    @Override // android.app.Service
    public final void onDestroy() {
        Log.v("FA", ((Service) d().o).getClass().getSimpleName().concat(" is shutting down."));
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onRebind called with null intent");
        } else {
            Log.v("FA", "onRebind called. action: ".concat(String.valueOf(intent.getAction())));
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        qs1 d = d();
        if (intent == null) {
            Log.w("FA", "AppMeasurementService started with null intent");
            return 2;
        }
        Service service = (Service) d.o;
        gf6 gf6Var = ui6.c(service, null, null, null).t;
        ui6.m(gf6Var);
        String action = intent.getAction();
        gf6Var.B.c("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            return 2;
        }
        wr6 wr6Var = new wr6(d, i2, gf6Var, intent);
        xx6 B = xx6.B(service);
        B.e().b0(new m30(d, B, wr6Var));
        return 2;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        d();
        if (intent == null) {
            Log.e("FA", "onUnbind called with null intent");
            return true;
        }
        Log.v("FA", "onUnbind called for intent. action: ".concat(String.valueOf(intent.getAction())));
        return true;
    }
}
