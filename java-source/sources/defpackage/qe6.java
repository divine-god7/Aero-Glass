package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qe6 extends e86 {
    public JobScheduler q;
    public qa6 r;

    @Override // defpackage.e86
    public final boolean U() {
        return true;
    }

    public final tw5 V() {
        qa6 qa6Var = this.r;
        if (qa6Var != null) {
            return qa6Var;
        }
        qa6 qa6Var2 = new qa6(this, (ui6) this.o, (byte) 2);
        this.r = qa6Var2;
        return qa6Var2;
    }

    public final void W(long j) {
        S();
        G();
        ui6 ui6Var = (ui6) this.o;
        aw5 aw5Var = ui6Var.r;
        Context context = ui6Var.o;
        gf6 gf6Var = ui6Var.t;
        if (!aw5Var.b0(null, xc6.L)) {
            JobScheduler jobScheduler = this.q;
            if (jobScheduler != null && jobScheduler.getPendingJob(X()) != null) {
                ui6.m(gf6Var);
                gf6Var.B.a("[sgtm] There's an existing pending job, skip this schedule.");
                return;
            }
            int Y = Y();
            if (Y != 2) {
                ui6.m(gf6Var);
                gf6Var.B.b(x06.h(Y), "[sgtm] Not eligible for Scion upload");
                return;
            }
            if (ui6Var.r.b0(null, xc6.K) && j < aw5.U() && !V().c()) {
                V().b(j);
            }
            ui6.m(gf6Var);
            af6 af6Var = gf6Var.B;
            af6Var.c("[sgtm] Scheduling Scion upload: delay millis, jobId", Long.valueOf(j), Integer.valueOf(X()));
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
            JobInfo build = new JobInfo.Builder(X(), new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle).build();
            JobScheduler jobScheduler2 = this.q;
            o35.t(jobScheduler2);
            int schedule = jobScheduler2.schedule(build);
            ui6.m(gf6Var);
            af6Var.b(schedule == 1 ? "SUCCESS" : "FAILURE", "[sgtm] Scion upload job scheduled with result");
            return;
        }
        S();
        G();
        int Y2 = Y();
        if (Y2 != 2) {
            ui6.m(gf6Var);
            gf6Var.B.b(x06.h(Y2), "[sgtm] Not eligible for Scion upload");
            return;
        }
        if (j < aw5.U() && !V().c()) {
            cs6 cs6Var = ui6Var.C;
            ui6.m(cs6Var);
            if (cs6Var.V()) {
                V().b(j);
            }
        }
        JobScheduler jobScheduler3 = this.q;
        if (jobScheduler3 != null && jobScheduler3.getPendingJob(X()) != null) {
            ui6.m(gf6Var);
            gf6Var.B.a("[sgtm] There's an existing pending job, skip this schedule.");
            return;
        }
        ui6.m(gf6Var);
        af6 af6Var2 = gf6Var.B;
        af6Var2.c("[sgtm] Scheduling Scion upload: delay millis, jobId", Long.valueOf(j), Integer.valueOf(X()));
        PersistableBundle persistableBundle2 = new PersistableBundle();
        persistableBundle2.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
        JobInfo build2 = new JobInfo.Builder(X(), new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j).setOverrideDeadline(j + j).setExtras(persistableBundle2).build();
        JobScheduler jobScheduler4 = this.q;
        o35.t(jobScheduler4);
        int schedule2 = jobScheduler4.schedule(build2);
        ui6.m(gf6Var);
        af6Var2.b(schedule2 == 1 ? "SUCCESS" : "FAILURE", "[sgtm] Scion upload job scheduled with result");
    }

    public final int X() {
        return "measurement-client".concat(String.valueOf(((ui6) this.o).o.getPackageName())).hashCode();
    }

    public final int Y() {
        ui6 ui6Var = (ui6) this.o;
        S();
        G();
        if (this.q == null) {
            return 7;
        }
        Boolean d0 = ui6Var.r.d0("google_analytics_sgtm_upload_enabled");
        if (!(d0 == null ? false : d0.booleanValue())) {
            return 8;
        }
        if (ui6Var.q().x < 119000) {
            return 6;
        }
        if (vy6.o0(ui6Var.o)) {
            return !ui6Var.o().Y() ? 5 : 2;
        }
        return 3;
    }
}
