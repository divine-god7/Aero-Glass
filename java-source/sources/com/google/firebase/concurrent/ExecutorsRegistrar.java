package com.google.firebase.concurrent;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.j45;
import defpackage.jp;
import defpackage.jx3;
import defpackage.my;
import defpackage.pr2;
import defpackage.qw;
import defpackage.t51;
import defpackage.ux5;
import defpackage.y90;
import defpackage.z90;
import defpackage.zl2;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final zl2 a = new zl2(new t51((byte) 0));
    public static final zl2 b = new zl2(new t51((byte) 1));
    public static final zl2 c = new zl2(new t51((byte) 2));
    public static final zl2 d = new zl2(new t51((byte) 3));

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        jx3 jx3Var = new jx3(qw.class, ScheduledExecutorService.class);
        jx3[] jx3VarArr = {new jx3(qw.class, ExecutorService.class), new jx3(qw.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(jx3Var);
        for (int i = 0; i < 2; i++) {
            ux5.g(jx3VarArr[i], "Null interface");
        }
        Collections.addAll(hashSet, jx3VarArr);
        z90 z90Var = new z90(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new jp((byte) 13), hashSet3);
        jx3 jx3Var2 = new jx3(my.class, ScheduledExecutorService.class);
        jx3[] jx3VarArr2 = {new jx3(my.class, ExecutorService.class), new jx3(my.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(jx3Var2);
        for (int i2 = 0; i2 < 2; i2++) {
            ux5.g(jx3VarArr2[i2], "Null interface");
        }
        Collections.addAll(hashSet4, jx3VarArr2);
        z90 z90Var2 = new z90(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new jp((byte) 14), hashSet6);
        jx3 jx3Var3 = new jx3(pr2.class, ScheduledExecutorService.class);
        jx3[] jx3VarArr3 = {new jx3(pr2.class, ExecutorService.class), new jx3(pr2.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(jx3Var3);
        for (int i3 = 0; i3 < 2; i3++) {
            ux5.g(jx3VarArr3[i3], "Null interface");
        }
        Collections.addAll(hashSet7, jx3VarArr3);
        z90 z90Var3 = new z90(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new jp((byte) 15), hashSet9);
        y90 a2 = z90.a(new jx3(j45.class, Executor.class));
        a2.f = new jp((byte) 16);
        return Arrays.asList(z90Var, z90Var2, z90Var3, a2.b());
    }
}
