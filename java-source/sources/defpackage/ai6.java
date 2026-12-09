package defpackage;

import android.view.KeyEvent;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ai6 {
    public static final ap5 a = new ap5((byte) 1);

    public static final boolean a(int i, KeyEvent keyEvent) {
        return ((int) (u17.a(keyEvent) >> 32)) == i;
    }

    public static bp5 b(Set set) {
        bp5 bp5Var = new bp5();
        bp5Var.c = a;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            fo5 fo5Var = (fo5) it.next();
            lp6.b(fo5Var, "key");
            boolean z = fo5Var.c;
            HashMap hashMap = bp5Var.b;
            HashMap hashMap2 = bp5Var.a;
            if (!z) {
                hashMap.remove(fo5Var);
                hashMap2.put(fo5Var, bp5.d);
            } else {
                if (!z) {
                    kp.q("key must be repeating");
                    return null;
                }
                hashMap2.remove(fo5Var);
                hashMap.put(fo5Var, bp5.e);
            }
        }
        return bp5Var;
    }
}
