package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class df6 extends tw6 {
    public final AlarmManager r;
    public qa6 s;
    public Integer t;

    public df6(xx6 xx6Var) {
        super(xx6Var);
        this.r = (AlarmManager) ((ui6) this.o).o.getSystemService("alarm");
    }

    @Override // defpackage.tw6
    public final void V() {
        ui6 ui6Var = (ui6) this.o;
        AlarmManager alarmManager = this.r;
        if (alarmManager != null) {
            Context context = ui6Var.o;
            Intent action = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD");
            int i = w06.a;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, action, 67108864));
        }
        JobScheduler jobScheduler = (JobScheduler) ui6Var.o.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(X());
        }
    }

    public final void W() {
        T();
        ui6 ui6Var = (ui6) this.o;
        gf6 gf6Var = ui6Var.t;
        ui6.m(gf6Var);
        gf6Var.B.a("Unscheduling upload");
        AlarmManager alarmManager = this.r;
        if (alarmManager != null) {
            Context context = ui6Var.o;
            Intent action = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD");
            int i = w06.a;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, action, 67108864));
        }
        qa6 qa6Var = this.s;
        if (qa6Var == null) {
            qa6Var = new qa6(this, this.p.A, (byte) 3);
            this.s = qa6Var;
        }
        qa6Var.d();
        JobScheduler jobScheduler = (JobScheduler) ui6Var.o.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(X());
        }
    }

    public final int X() {
        Integer num = this.t;
        if (num == null) {
            num = Integer.valueOf("measurement".concat(String.valueOf(((ui6) this.o).o.getPackageName())).hashCode());
            this.t = num;
        }
        return num.intValue();
    }
}
