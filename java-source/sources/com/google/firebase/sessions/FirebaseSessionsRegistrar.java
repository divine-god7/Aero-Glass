package com.google.firebase.sessions;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.a91;
import defpackage.ax3;
import defpackage.b91;
import defpackage.c51;
import defpackage.c91;
import defpackage.f25;
import defpackage.h91;
import defpackage.i91;
import defpackage.in0;
import defpackage.jp;
import defpackage.jx3;
import defpackage.m37;
import defpackage.mc4;
import defpackage.my;
import defpackage.n16;
import defpackage.n81;
import defpackage.na0;
import defpackage.pg4;
import defpackage.q04;
import defpackage.q16;
import defpackage.qw;
import defpackage.rh0;
import defpackage.th0;
import defpackage.v81;
import defpackage.w70;
import defpackage.wc4;
import defpackage.xx0;
import defpackage.y90;
import defpackage.yu0;
import defpackage.z81;
import defpackage.z90;
import defpackage.zw3;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";
    private static final h91 Companion = new h91();
    private static final jx3 appContext = jx3.a(Context.class);
    private static final jx3 firebaseApp = jx3.a(n81.class);
    private static final jx3 firebaseInstallationsApi = jx3.a(v81.class);
    private static final jx3 backgroundDispatcher = new jx3(qw.class, th0.class);
    private static final jx3 blockingDispatcher = new jx3(my.class, th0.class);
    private static final jx3 transportFactory = jx3.a(f25.class);
    private static final jx3 firebaseSessionsComponent = jx3.a(a91.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static final z81 getComponents$lambda$0(na0 na0Var) {
        return (z81) ((in0) ((a91) na0Var.g(firebaseSessionsComponent))).p.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a91 getComponents$lambda$1(na0 na0Var) {
        Object g = na0Var.g(appContext);
        g.getClass();
        Object g2 = na0Var.g(backgroundDispatcher);
        g2.getClass();
        Object g3 = na0Var.g(blockingDispatcher);
        g3.getClass();
        Object g4 = na0Var.g(firebaseApp);
        g4.getClass();
        Object g5 = na0Var.g(firebaseInstallationsApi);
        g5.getClass();
        zw3 f = na0Var.f(transportFactory);
        f.getClass();
        in0 in0Var = new in0();
        in0Var.a = mc4.a((n81) g4);
        mc4 a = mc4.a((Context) g);
        in0Var.b = a;
        in0Var.c = xx0.a(new c51(a, (byte) 2));
        in0Var.d = xx0.a(n16.a);
        in0Var.e = mc4.a((v81) g5);
        byte b = 1;
        in0Var.f = xx0.a(new c51(in0Var.a, b));
        mc4 a2 = mc4.a((rh0) g3);
        in0Var.g = a2;
        in0Var.h = xx0.a(new b91(in0Var.f, a2));
        in0Var.i = mc4.a((rh0) g2);
        byte b2 = 0;
        in0Var.j = xx0.a(new wc4(in0Var.c, xx0.a(new q04(in0Var.d, in0Var.e, in0Var.f, in0Var.h, xx0.a(new c91((ax3) in0Var.i, in0Var.d, xx0.a(new b91(in0Var.b, in0Var.g, b2)))))), b));
        ax3 a3 = xx0.a(q16.a);
        in0Var.k = a3;
        in0Var.l = xx0.a(new wc4(in0Var.d, a3, b2));
        in0Var.m = xx0.a(new q04(in0Var.a, (ax3) in0Var.e, in0Var.j, xx0.a(new c51(mc4.a(f), b2)), (ax3) in0Var.i));
        in0Var.n = xx0.a(new c91(in0Var.b, (ax3) in0Var.g, xx0.a(new mc4(in0Var.l, b2))));
        ax3 a4 = xx0.a(new pg4(in0Var.j, in0Var.l, in0Var.m, in0Var.d, in0Var.n, xx0.a(new b91(in0Var.b, in0Var.k, b)), in0Var.i));
        in0Var.o = a4;
        in0Var.p = xx0.a(new i91(in0Var.a, in0Var.j, in0Var.i, xx0.a(new mc4(a4, b))));
        return in0Var;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<z90> getComponents() {
        y90 b = z90.b(z81.class);
        b.a = LIBRARY_NAME;
        b.a(yu0.a(firebaseSessionsComponent));
        b.f = new jp((byte) 25);
        b.c();
        z90 b2 = b.b();
        y90 b3 = z90.b(a91.class);
        b3.a = "fire-sessions-component";
        b3.a(yu0.a(appContext));
        b3.a(yu0.a(backgroundDispatcher));
        b3.a(yu0.a(blockingDispatcher));
        b3.a(yu0.a(firebaseApp));
        b3.a(yu0.a(firebaseInstallationsApi));
        b3.a(new yu0(transportFactory, 1, 1));
        b3.f = new jp((byte) 26);
        return w70.R(b2, b3.b(), m37.a(LIBRARY_NAME, "4.0.1"));
    }
}
