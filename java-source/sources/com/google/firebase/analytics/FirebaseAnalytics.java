package com.google.firebase.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import defpackage.a86;
import defpackage.d46;
import defpackage.dh6;
import defpackage.o35;
import defpackage.pr6;
import defpackage.s36;
import defpackage.u81;
import defpackage.x26;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class FirebaseAnalytics {
    public static volatile FirebaseAnalytics b;
    public final a86 a;

    public FirebaseAnalytics(a86 a86Var) {
        o35.t(a86Var);
        this.a = a86Var;
    }

    public static FirebaseAnalytics getInstance(Context context) {
        if (b == null) {
            synchronized (FirebaseAnalytics.class) {
                try {
                    if (b == null) {
                        b = new FirebaseAnalytics(a86.c(context, null));
                    }
                } finally {
                }
            }
        }
        return b;
    }

    public static pr6 getScionFrontendApiImplementation(Context context, Bundle bundle) {
        a86 c = a86.c(context, bundle);
        if (c == null) {
            return null;
        }
        return new x26(c);
    }

    public String getFirebaseInstanceId() {
        try {
            return (String) dh6.e(u81.d().c(), 30000L);
        } catch (InterruptedException e) {
            throw new IllegalStateException(e);
        } catch (ExecutionException e2) {
            throw new IllegalStateException(e2.getCause());
        } catch (TimeoutException unused) {
            throw new IllegalThreadStateException("Firebase Installations getId Task has timed out.");
        }
    }

    @Deprecated
    public void setCurrentScreen(Activity activity, String str, String str2) {
        s36 b2 = s36.b(activity);
        a86 a86Var = this.a;
        a86Var.getClass();
        a86Var.a(new d46(a86Var, b2, str, str2));
    }
}
