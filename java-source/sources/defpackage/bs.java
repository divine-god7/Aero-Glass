package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bs implements ec3 {
    public static final bs a = new bs();
    public static final c71 b;
    public static final c71 c;
    public static final c71 d;
    public static final c71 e;

    static {
        lq lqVar = new lq(1);
        HashMap hashMap = new HashMap();
        hashMap.put(qw3.class, lqVar);
        b = new c71("window", ge.k(hashMap));
        lq lqVar2 = new lq(2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(qw3.class, lqVar2);
        c = new c71("logSourceMetrics", ge.k(hashMap2));
        lq lqVar3 = new lq(3);
        HashMap hashMap3 = new HashMap();
        hashMap3.put(qw3.class, lqVar3);
        d = new c71("globalMetrics", ge.k(hashMap3));
        lq lqVar4 = new lq(4);
        HashMap hashMap4 = new HashMap();
        hashMap4.put(qw3.class, lqVar4);
        e = new c71("appNamespace", ge.k(hashMap4));
    }

    @Override // defpackage.z31
    public final void a(Object obj, Object obj2) {
        z60 z60Var = (z60) obj;
        fc3 fc3Var = (fc3) obj2;
        fc3Var.a(b, z60Var.a);
        fc3Var.a(c, z60Var.b);
        fc3Var.a(d, z60Var.c);
        fc3Var.a(e, z60Var.d);
    }
}
