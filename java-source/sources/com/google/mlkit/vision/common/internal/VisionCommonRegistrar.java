package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.a67;
import defpackage.kp;
import defpackage.mv6;
import defpackage.n63;
import defpackage.o63;
import defpackage.oz6;
import defpackage.ru3;
import defpackage.y90;
import defpackage.yu0;
import defpackage.z90;
import defpackage.za6;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        y90 b = z90.b(o63.class);
        b.a(new yu0(2, 0, n63.class));
        b.f = za6.x;
        Object[] objArr = {b.b()};
        for (int i = 0; i < 1; i++) {
            mv6 mv6Var = oz6.s;
            if (objArr[i] == null) {
                kp.t(ru3.j(i, "at index "));
                return null;
            }
        }
        mv6 mv6Var2 = oz6.s;
        return new a67(1, objArr);
    }
}
