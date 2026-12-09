package defpackage;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.FragmentManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.gms.common.api.GoogleApiActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class it1 extends jt1 {
    public static final Object c = new Object();
    public static final it1 d = new it1();

    public static AlertDialog d(Activity activity, int i, rm5 rm5Var, DialogInterface.OnCancelListener onCancelListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(activity.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(activity, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(activity);
        }
        builder.setMessage(im5.b(activity, i));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        Resources resources = activity.getResources();
        String string = i != 1 ? i != 2 ? i != 3 ? resources.getString(R.string.ok) : resources.getString(2131755058) : resources.getString(2131755068) : resources.getString(2131755061);
        if (string != null) {
            builder.setPositiveButton(string, rm5Var);
        }
        String c2 = im5.c(activity, i);
        if (c2 != null) {
            builder.setTitle(c2);
        }
        Log.w("GoogleApiAvailability", ru3.j(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public static void e(Activity activity, AlertDialog alertDialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        z41 z41Var = new z41();
        o35.u(alertDialog, "Cannot display null dialog");
        alertDialog.setOnCancelListener(null);
        alertDialog.setOnDismissListener(null);
        z41Var.o = alertDialog;
        if (onCancelListener != null) {
            z41Var.p = onCancelListener;
        }
        z41Var.show(fragmentManager, str);
    }

    @Override // defpackage.jt1
    public final Intent a(int i, Context context, String str) {
        return super.a(i, context, str);
    }

    public final void c(GoogleApiActivity googleApiActivity, int i, GoogleApiActivity googleApiActivity2) {
        AlertDialog d2 = d(googleApiActivity, i, new rm5(super.a(i, googleApiActivity, "d"), googleApiActivity, (byte) 0), googleApiActivity2);
        if (d2 == null) {
            return;
        }
        e(googleApiActivity, d2, "GooglePlayServicesErrorDialog", googleApiActivity2);
    }

    public final void f(Context context, int i, PendingIntent pendingIntent) {
        int i2;
        Log.w("GoogleApiAvailability", ru3.k(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            new tm5(this, context).sendEmptyMessageDelayed(1, 120000L);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String e = i == 6 ? im5.e(context, "common_google_play_services_resolution_required_title") : im5.c(context, i);
        if (e == null) {
            e = context.getResources().getString(2131755065);
        }
        String d2 = (i == 6 || i == 19) ? im5.d(context, "common_google_play_services_resolution_required_text", im5.a(context)) : im5.b(context, i);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        o35.t(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        wb3 wb3Var = new wb3(context, null);
        wb3Var.k = true;
        wb3Var.c(16);
        wb3Var.e = wb3.b(e);
        c23 c23Var = new c23((byte) 15, false);
        c23Var.q = wb3.b(d2);
        wb3Var.d(c23Var);
        PackageManager packageManager = context.getPackageManager();
        Boolean bool = yt6.a;
        if (bool == null) {
            bool = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            yt6.a = bool;
        }
        if (bool.booleanValue()) {
            wb3Var.q.icon = context.getApplicationInfo().icon;
            wb3Var.h = 2;
            if (yt6.a(context)) {
                wb3Var.b.add(new vb3(2131165271, resources.getString(2131755073), pendingIntent));
            } else {
                wb3Var.g = pendingIntent;
            }
        } else {
            wb3Var.q.icon = R.drawable.stat_sys_warning;
            wb3Var.q.tickerText = wb3.b(resources.getString(2131755065));
            wb3Var.q.when = System.currentTimeMillis();
            wb3Var.g = pendingIntent;
            wb3Var.f = wb3.b(d2);
        }
        synchronized (c) {
        }
        NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
        String string = context.getResources().getString(2131755064);
        if (notificationChannel == null) {
            notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
        } else if (!string.contentEquals(notificationChannel.getName())) {
            notificationChannel.setName(string);
            notificationManager.createNotificationChannel(notificationChannel);
        }
        wb3Var.n = "com.google.android.gms.availability";
        Notification a = wb3Var.a();
        if (i == 1 || i == 2 || i == 3) {
            ot1.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, a);
    }

    public final void g(Activity activity, sn5 sn5Var, int i, DialogInterface.OnCancelListener onCancelListener) {
        AlertDialog d2 = d(activity, i, new rm5(super.a(i, activity, "d"), sn5Var, (byte) 1), onCancelListener);
        if (d2 == null) {
            return;
        }
        e(activity, d2, "GooglePlayServicesErrorDialog", onCancelListener);
    }
}
