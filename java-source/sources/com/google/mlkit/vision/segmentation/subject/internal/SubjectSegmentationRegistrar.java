package com.google.mlkit.vision.segmentation.subject.internal;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.f06;
import defpackage.g70;
import defpackage.gx5;
import defpackage.jm4;
import defpackage.o63;
import defpackage.q56;
import defpackage.r51;
import defpackage.w43;
import defpackage.y90;
import defpackage.yu0;
import defpackage.yw5;
import defpackage.z90;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class SubjectSegmentationRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        y90 b = z90.b(q56.class);
        b.a(yu0.b(w43.class));
        b.f = g70.K;
        z90 b2 = b.b();
        y90 b3 = z90.b(f06.class);
        b3.a(yu0.b(q56.class));
        b3.a(yu0.b(r51.class));
        b3.f = o63.A;
        z90 b4 = b3.b();
        yw5 yw5Var = gx5.s;
        Object[] objArr = {b2, b4};
        jm4.g(2, objArr);
        return gx5.i(2, objArr);
    }
}
