package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.util.Log;
import defpackage.a46;
import defpackage.a86;
import defpackage.av6;
import defpackage.d14;
import defpackage.gf6;
import defpackage.m30;
import defpackage.o35;
import defpackage.qs1;
import defpackage.wv6;
import defpackage.xx6;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class AppMeasurementJobService extends JobService implements wv6 {
    public qs1 o;

    @Override // defpackage.wv6
    public final boolean a(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.wv6
    public final void c(JobParameters jobParameters) {
        jobFinished(jobParameters, false);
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

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        JobParameters jobParameters2;
        qs1 d = d();
        Service service = (Service) d.o;
        String string = jobParameters.getExtras().getString("action");
        Log.v("FA", String.format("onStartJob (jobId: %d) received action: %s", Integer.valueOf(jobParameters.getJobId()), string));
        if (Objects.equals(string, "com.google.android.gms.measurement.UPLOAD")) {
            o35.t(string);
            xx6 B = xx6.B(service);
            gf6 d2 = B.d();
            av6 av6Var = B.A.q;
            d2.B.b(string, "Local AppMeasurementJobService called. action");
            jobParameters2 = jobParameters;
            B.e().b0(new m30(d, B, new d14((byte) 14, d, d2, jobParameters2, false)));
        } else {
            jobParameters2 = jobParameters;
        }
        if (!Objects.equals(string, "com.google.android.gms.measurement.SCION_UPLOAD")) {
            return true;
        }
        o35.t(string);
        a86 c = a86.c(service, null);
        m30 m30Var = new m30(d, jobParameters2, (byte) 27);
        c.getClass();
        c.a(new a46(c, m30Var, (byte) 2));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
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

    @Override // defpackage.wv6
    public final void b(Intent intent) {
    }
}
