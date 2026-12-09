package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import defpackage.h7;
import defpackage.he;
import defpackage.i25;
import defpackage.ki0;
import defpackage.kv3;
import defpackage.pv;
import defpackage.yu;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int o = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        i25.b(getApplicationContext());
        ki0 a = pv.a();
        a.A(string);
        a.r = kv3.b(i);
        if (string2 != null) {
            a.p = Base64.decode(string2, 0);
        }
        yu yuVar = i25.a().d;
        ((Executor) yuVar.e).execute(new he((byte) 1, i2, yuVar, a.a(), new h7(this, jobParameters, (byte) 7)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
