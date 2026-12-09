package com.google.firebase.analytics.connector.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.a5;
import defpackage.a51;
import defpackage.a86;
import defpackage.av1;
import defpackage.m37;
import defpackage.n81;
import defpackage.na0;
import defpackage.o35;
import defpackage.tp4;
import defpackage.un0;
import defpackage.y90;
import defpackage.yu0;
import defpackage.z4;
import defpackage.z90;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static z4 lambda$getComponents$0(na0 na0Var) {
        boolean z;
        n81 n81Var = (n81) na0Var.a(n81.class);
        Context context = (Context) na0Var.a(Context.class);
        tp4 tp4Var = (tp4) na0Var.a(tp4.class);
        o35.t(n81Var);
        o35.t(context);
        o35.t(tp4Var);
        o35.t(context.getApplicationContext());
        if (a5.c == null) {
            synchronized (a5.class) {
                if (a5.c == null) {
                    Bundle bundle = new Bundle(1);
                    n81Var.a();
                    if ("[DEFAULT]".equals(n81Var.b)) {
                        ((a51) tp4Var).a();
                        n81Var.a();
                        un0 un0Var = (un0) n81Var.g.get();
                        synchronized (un0Var) {
                            z = un0Var.a;
                        }
                        bundle.putBoolean("dataCollectionDefaultEnabled", z);
                    }
                    a5.c = new a5(a86.c(context, bundle).b);
                }
            }
        }
        return a5.c;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<z90> getComponents() {
        y90 b = z90.b(z4.class);
        b.a(yu0.b(n81.class));
        b.a(yu0.b(Context.class));
        b.a(yu0.b(tp4.class));
        b.f = av1.D;
        b.c();
        return Arrays.asList(b.b(), m37.a("fire-analytics", "24.0.0"));
    }
}
