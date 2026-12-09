package com.google.android.gms.measurement.api;

import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import defpackage.a46;
import defpackage.a86;
import defpackage.e56;
import defpackage.f76;
import defpackage.l16;
import defpackage.n56;
import defpackage.w46;
import defpackage.y26;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class AppMeasurementSdk {
    public final a86 a;

    public AppMeasurementSdk(a86 a86Var) {
        this.a = a86Var;
    }

    public static AppMeasurementSdk getInstance(Context context) {
        return a86.c(context, null).b;
    }

    public final void a(y26 y26Var) {
        a86 a86Var = this.a;
        ArrayList arrayList = a86Var.c;
        synchronized (arrayList) {
            for (int i = 0; i < arrayList.size(); i++) {
                try {
                    if (y26Var.equals(((Pair) arrayList.get(i)).first)) {
                        Log.w("FA", "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            f76 f76Var = new f76(y26Var);
            arrayList.add(new Pair(y26Var, f76Var));
            if (a86Var.f != null) {
                try {
                    a86Var.f.registerOnMeasurementEventListener(f76Var);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w("FA", "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            a86Var.a(new a46(a86Var, f76Var, (byte) 4));
        }
    }

    public void beginAdUnitExposure(String str) {
        a86 a86Var = this.a;
        a86Var.a(new w46(a86Var, str, (byte) 0));
    }

    public void endAdUnitExposure(String str) {
        a86 a86Var = this.a;
        a86Var.a(new w46(a86Var, str, (byte) 1));
    }

    public long generateEventId() {
        return this.a.d();
    }

    public String getAppInstanceId() {
        l16 l16Var = new l16();
        a86 a86Var = this.a;
        a86Var.a(new e56(a86Var, l16Var, (byte) 1));
        return (String) l16.c(l16Var.b(50L), String.class);
    }

    public String getGmpAppId() {
        l16 l16Var = new l16();
        a86 a86Var = this.a;
        a86Var.a(new e56(a86Var, l16Var, (byte) 0));
        return (String) l16.c(l16Var.b(500L), String.class);
    }

    public void logEvent(String str, String str2, Bundle bundle) {
        a86 a86Var = this.a;
        a86Var.a(new n56(a86Var, str, str2, bundle, true));
    }
}
