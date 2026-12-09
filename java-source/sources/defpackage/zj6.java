package defpackage;

import android.os.Build;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class zj6 {
    public static final w83 a(Object obj, Object[] objArr, pg1 pg1Var, ih1 ih1Var, int i) {
        pg1Var.getClass();
        er2 h = ((br2) ih1Var.j(vt2.a)).h();
        Object P = ih1Var.P();
        g70 g70Var = yb0.a;
        if (P == g70Var) {
            P = ux5.x(obj);
            ih1Var.m0(P);
        }
        w83 w83Var = (w83) P;
        oh ohVar = new oh((byte) 2);
        ArrayList arrayList = ohVar.o;
        arrayList.add(h);
        ohVar.c(objArr);
        Object[] array = arrayList.toArray(new Object[arrayList.size()]);
        boolean h2 = ih1Var.h(h) | ih1Var.h(pg1Var);
        Object P2 = ih1Var.P();
        if (h2 || P2 == g70Var) {
            oj4 oj4Var = new oj4(h, pg1Var, w83Var, null, (byte) 6);
            ih1Var.m0(oj4Var);
            P2 = oj4Var;
        }
        kp0.q(array, (pg1) P2, ih1Var);
        return w83Var;
    }

    public static void b(AccessibilityEvent accessibilityEvent, boolean z) {
        if (Build.VERSION.SDK_INT >= 34) {
            v1.b(accessibilityEvent, z);
        }
    }
}
