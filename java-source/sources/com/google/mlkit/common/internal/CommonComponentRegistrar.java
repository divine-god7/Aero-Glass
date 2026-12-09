package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.a53;
import defpackage.c53;
import defpackage.eg4;
import defpackage.g70;
import defpackage.hw5;
import defpackage.ix5;
import defpackage.kp;
import defpackage.l04;
import defpackage.m04;
import defpackage.nw5;
import defpackage.o63;
import defpackage.r51;
import defpackage.ru3;
import defpackage.s60;
import defpackage.w43;
import defpackage.y90;
import defpackage.yu0;
import defpackage.z90;
import defpackage.za6;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        z90 z90Var = eg4.b;
        y90 b = z90.b(c53.class);
        b.a(yu0.b(w43.class));
        b.f = za6.v;
        z90 b2 = b.b();
        y90 b3 = z90.b(a53.class);
        b3.f = c53.B;
        z90 b4 = b3.b();
        y90 b5 = z90.b(m04.class);
        b5.a(new yu0(2, 0, l04.class));
        b5.f = za6.w;
        z90 b6 = b5.b();
        y90 b7 = z90.b(r51.class);
        b7.a(new yu0(1, 1, a53.class));
        b7.f = g70.L;
        z90 b8 = b7.b();
        y90 b9 = z90.b(s60.class);
        b9.f = c53.C;
        z90 b10 = b9.b();
        y90 b11 = z90.b(g70.class);
        b11.a(yu0.b(s60.class));
        b11.f = o63.B;
        z90 b12 = b11.b();
        y90 b13 = z90.b(za6.class);
        b13.a(yu0.b(w43.class));
        b13.f = g70.M;
        z90 b14 = b13.b();
        y90 b15 = z90.b(l04.class);
        b15.e = true;
        b15.a(new yu0(1, 1, za6.class));
        b15.f = c53.D;
        Object[] objArr = {z90Var, b2, b4, b6, b8, b10, b12, b14, b15.b()};
        for (int i = 0; i < 9; i++) {
            hw5 hw5Var = nw5.s;
            if (objArr[i] == null) {
                kp.t(ru3.j(i, "at index "));
                return null;
            }
        }
        hw5 hw5Var2 = nw5.s;
        return new ix5(9, objArr);
    }
}
