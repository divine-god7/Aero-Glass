package com.google.firebase.installations;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.av1;
import defpackage.bv1;
import defpackage.jp;
import defpackage.jx3;
import defpackage.m37;
import defpackage.my;
import defpackage.n81;
import defpackage.na0;
import defpackage.qw;
import defpackage.u81;
import defpackage.v81;
import defpackage.xb4;
import defpackage.y90;
import defpackage.yc;
import defpackage.yu0;
import defpackage.z90;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static v81 lambda$getComponents$0(na0 na0Var) {
        return new u81((n81) na0Var.a(n81.class), na0Var.d(bv1.class), (ExecutorService) na0Var.g(new jx3(qw.class, ExecutorService.class)), new xb4((Executor) na0Var.g(new jx3(my.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<z90> getComponents() {
        y90 b = z90.b(v81.class);
        b.a = LIBRARY_NAME;
        b.a(yu0.b(n81.class));
        b.a(new yu0(0, 1, bv1.class));
        b.a(new yu0(new jx3(qw.class, ExecutorService.class), 1, 0));
        b.a(new yu0(new jx3(my.class, Executor.class), 1, 0));
        b.f = new jp((byte) 23);
        z90 b2 = b.b();
        av1 av1Var = new av1((byte) 0);
        y90 b3 = z90.b(av1.class);
        b3.e = true;
        b3.f = new yc(av1Var, (byte) 2);
        return Arrays.asList(b2, b3.b(), m37.a(LIBRARY_NAME, "20.0.0"));
    }
}
