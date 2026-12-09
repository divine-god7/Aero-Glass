package defpackage;

import java.util.Date;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mc2 implements a41 {
    public static final kc2 t;
    public static final kc2 u;
    public final HashMap o;
    public final HashMap p;
    public final jc2 q;
    public boolean r;
    public static final jc2 s = new jc2((byte) 0);
    public static final lc2 v = new lc2();

    /* JADX WARN: Type inference failed for: r0v1, types: [kc2] */
    /* JADX WARN: Type inference failed for: r0v2, types: [kc2] */
    static {
        final byte b = 0;
        t = new d65() { // from class: kc2
            @Override // defpackage.z31
            public final void a(Object obj, Object obj2) {
                switch (b) {
                    case u42.s /* 0 */:
                        ((e65) obj2).b((String) obj);
                        break;
                    default:
                        ((e65) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final byte b2 = 1;
        u = new d65() { // from class: kc2
            @Override // defpackage.z31
            public final void a(Object obj, Object obj2) {
                switch (b2) {
                    case u42.s /* 0 */:
                        ((e65) obj2).b((String) obj);
                        break;
                    default:
                        ((e65) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public mc2() {
        HashMap hashMap = new HashMap();
        this.o = hashMap;
        HashMap hashMap2 = new HashMap();
        this.p = hashMap2;
        this.q = s;
        this.r = false;
        hashMap2.put(String.class, t);
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, u);
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, v);
        hashMap.remove(Date.class);
    }

    @Override // defpackage.a41
    public final a41 a(Class cls, ec3 ec3Var) {
        this.o.put(cls, ec3Var);
        this.p.remove(cls);
        return this;
    }
}
