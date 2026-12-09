package com.google.firebase;

import android.content.Context;
import android.os.Build;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.av1;
import defpackage.bv1;
import defpackage.cv1;
import defpackage.jp;
import defpackage.jx3;
import defpackage.m37;
import defpackage.n81;
import defpackage.qw;
import defpackage.rd2;
import defpackage.xp0;
import defpackage.xq0;
import defpackage.xu;
import defpackage.y90;
import defpackage.yc;
import defpackage.yu0;
import defpackage.z90;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static String a(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        String str;
        ArrayList arrayList = new ArrayList();
        y90 b = z90.b(xq0.class);
        b.a(new yu0(2, 0, xu.class));
        b.f = new jp((byte) 11);
        arrayList.add(b.b());
        jx3 jx3Var = new jx3(qw.class, Executor.class);
        y90 y90Var = new y90(xp0.class, bv1.class, cv1.class);
        y90Var.a(yu0.b(Context.class));
        y90Var.a(yu0.b(n81.class));
        y90Var.a(new yu0(2, 0, av1.class));
        y90Var.a(new yu0(1, 1, xq0.class));
        y90Var.a(new yu0(jx3Var, 1, 0));
        y90Var.f = new yc(jx3Var, (byte) 7);
        arrayList.add(y90Var.b());
        arrayList.add(m37.a("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(m37.a("fire-core", "23.0.0"));
        arrayList.add(m37.a("device-name", a(Build.PRODUCT)));
        arrayList.add(m37.a("device-model", a(Build.DEVICE)));
        arrayList.add(m37.a("device-brand", a(Build.BRAND)));
        arrayList.add(m37.b("android-target-sdk", new jp((byte) 18)));
        arrayList.add(m37.b("android-min-sdk", new jp((byte) 19)));
        arrayList.add(m37.b("android-platform", new jp((byte) 20)));
        arrayList.add(m37.b("android-installer", new jp((byte) 21)));
        try {
            rd2.p.getClass();
            str = "2.4.20";
        } catch (NoClassDefFoundError unused) {
            str = null;
        }
        if (str != null) {
            arrayList.add(m37.a("kotlin", str));
        }
        return arrayList;
    }
}
