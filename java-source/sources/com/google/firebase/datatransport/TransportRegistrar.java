package com.google.firebase.datatransport;

import android.content.Context;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.d25;
import defpackage.f25;
import defpackage.g24;
import defpackage.i25;
import defpackage.j20;
import defpackage.jx3;
import defpackage.m37;
import defpackage.na0;
import defpackage.xp2;
import defpackage.y90;
import defpackage.yu0;
import defpackage.z90;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f25 lambda$getComponents$0(na0 na0Var) {
        i25.b((Context) na0Var.a(Context.class));
        return i25.a().c(j20.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f25 lambda$getComponents$1(na0 na0Var) {
        i25.b((Context) na0Var.a(Context.class));
        return i25.a().c(j20.f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f25 lambda$getComponents$2(na0 na0Var) {
        i25.b((Context) na0Var.a(Context.class));
        return i25.a().c(j20.e);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<z90> getComponents() {
        y90 b = z90.b(f25.class);
        b.a = LIBRARY_NAME;
        b.a(yu0.b(Context.class));
        b.f = new g24((byte) 13);
        z90 b2 = b.b();
        y90 a = z90.a(new jx3(xp2.class, f25.class));
        a.a(yu0.b(Context.class));
        a.f = new g24((byte) 14);
        z90 b3 = a.b();
        y90 a2 = z90.a(new jx3(d25.class, f25.class));
        a2.a(yu0.b(Context.class));
        a2.f = new g24((byte) 15);
        return Arrays.asList(b2, b3, a2.b(), m37.a(LIBRARY_NAME, "21.0.0"));
    }
}
