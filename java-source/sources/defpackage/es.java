package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class es implements ec3 {
    public static final es a = new es();
    public static final c71 b;
    public static final c71 c;

    static {
        lq lqVar = new lq(1);
        HashMap hashMap = new HashMap();
        hashMap.put(qw3.class, lqVar);
        b = new c71("logSource", ge.k(hashMap));
        lq lqVar2 = new lq(2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(qw3.class, lqVar2);
        c = new c71("logEventDropped", ge.k(hashMap2));
    }

    @Override // defpackage.z31
    public final void a(Object obj, Object obj2) {
        zz2 zz2Var = (zz2) obj;
        fc3 fc3Var = (fc3) obj2;
        fc3Var.a(b, zz2Var.a);
        fc3Var.a(c, zz2Var.b);
    }
}
