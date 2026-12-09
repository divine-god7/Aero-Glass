package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import defpackage.f4;
import defpackage.he;
import defpackage.i25;
import defpackage.ki0;
import defpackage.kv3;
import defpackage.pv;
import defpackage.yu;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class AlarmManagerSchedulerBroadcastReceiver extends BroadcastReceiver {
    public static final /* synthetic */ int a = 0;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String queryParameter = intent.getData().getQueryParameter("backendName");
        String queryParameter2 = intent.getData().getQueryParameter("extras");
        int intValue = Integer.valueOf(intent.getData().getQueryParameter("priority")).intValue();
        int i = intent.getExtras().getInt("attemptNumber");
        i25.b(context);
        ki0 a2 = pv.a();
        a2.A(queryParameter);
        a2.r = kv3.b(intValue);
        if (queryParameter2 != null) {
            a2.p = Base64.decode(queryParameter2, 0);
        }
        yu yuVar = i25.a().d;
        ((Executor) yuVar.e).execute(new he((byte) 1, i, yuVar, a2.a(), new f4()));
    }
}
