package com.google.firebase;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.av1;
import defpackage.av6;
import defpackage.j45;
import defpackage.jx3;
import defpackage.my;
import defpackage.pr2;
import defpackage.qw;
import defpackage.t57;
import defpackage.th0;
import defpackage.w70;
import defpackage.y57;
import defpackage.y90;
import defpackage.yu0;
import defpackage.z90;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<z90> getComponents() {
        y90 a = z90.a(new jx3(qw.class, th0.class));
        a.a(new yu0(new jx3(qw.class, Executor.class), 1, 0));
        a.f = av1.r;
        z90 b = a.b();
        y90 a2 = z90.a(new jx3(pr2.class, th0.class));
        a2.a(new yu0(new jx3(pr2.class, Executor.class), 1, 0));
        a2.f = av6.s;
        z90 b2 = a2.b();
        y90 a3 = z90.a(new jx3(my.class, th0.class));
        a3.a(new yu0(new jx3(my.class, Executor.class), 1, 0));
        a3.f = t57.s;
        z90 b3 = a3.b();
        y90 a4 = z90.a(new jx3(j45.class, th0.class));
        a4.a(new yu0(new jx3(j45.class, Executor.class), 1, 0));
        a4.f = y57.s;
        return w70.R(b, b2, b3, a4.b());
    }
}
