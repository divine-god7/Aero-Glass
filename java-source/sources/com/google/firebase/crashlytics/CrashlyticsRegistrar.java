package com.google.firebase.crashlytics;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.cd4;
import defpackage.e91;
import defpackage.g91;
import defpackage.jx3;
import defpackage.m37;
import defpackage.my;
import defpackage.n81;
import defpackage.o81;
import defpackage.pr2;
import defpackage.qw;
import defpackage.v81;
import defpackage.y81;
import defpackage.y90;
import defpackage.yc;
import defpackage.yi0;
import defpackage.yu0;
import defpackage.z4;
import defpackage.z90;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final /* synthetic */ int d = 0;
    public final jx3 a = new jx3(qw.class, ExecutorService.class);
    public final jx3 b = new jx3(my.class, ExecutorService.class);
    public final jx3 c = new jx3(pr2.class, ExecutorService.class);

    static {
        Map map = g91.b;
        cd4 cd4Var = cd4.o;
        if (map.containsKey(cd4Var)) {
            Log.d("FirebaseSessions", "Dependency " + cd4Var + " already added.");
            return;
        }
        map.put(cd4Var, new e91(new CountDownLatch(1)));
        Log.d("FirebaseSessions", "Dependency to " + cd4Var + " added.");
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        y90 b = z90.b(o81.class);
        b.a = "fire-cls";
        b.a(yu0.b(n81.class));
        b.a(yu0.b(v81.class));
        b.a(new yu0(this.a, 1, 0));
        b.a(new yu0(this.b, 1, 0));
        b.a(new yu0(this.c, 1, 0));
        b.a(new yu0(0, 2, yi0.class));
        b.a(new yu0(0, 2, z4.class));
        b.a(new yu0(0, 2, y81.class));
        b.f = new yc(this, (byte) 4);
        b.c();
        return Arrays.asList(b.b(), m37.a("fire-cls", "21.0.1"));
    }
}
