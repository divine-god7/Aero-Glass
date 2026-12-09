package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class le2 {
    public final be2 a;
    public final ai0 b;
    public final th0 c;
    public final ie2 d;
    public final ra1 e;

    public le2(be2 be2Var, ai0 ai0Var, th0 th0Var) {
        ai0Var.getClass();
        de2 de2Var = de2.v;
        this.a = be2Var;
        this.b = ai0Var;
        this.c = th0Var;
        final long longValue = ((Number) de2Var.a()).longValue() - 7776000000L;
        ie2 ie2Var = new ie2(o35.E(be2Var.a, new String[]{"launches"}, new bg1() { // from class: ae2
            @Override // defpackage.bg1
            public final Object k(Object obj) {
                long j = longValue;
                b54 b54Var = (b54) obj;
                b54Var.getClass();
                i54 E = b54Var.E("SELECT * FROM launches WHERE time >= ? ORDER BY time");
                try {
                    E.c(1, j);
                    int H = o35.H(E, "id");
                    int H2 = o35.H(E, "key");
                    int H3 = o35.H(E, "time");
                    ArrayList arrayList = new ArrayList();
                    while (E.A()) {
                        arrayList.add(new ce2(E.getLong(H), E.getLong(H3), E.g(H2)));
                    }
                    return arrayList;
                } finally {
                    E.close();
                }
            }
        }), (byte) 0);
        this.d = ie2Var;
        this.e = new ra1(ie2Var, this, (byte) 3);
    }

    public final void a(String str) {
        kp0.M(this.b, null, new fe2(this, str, ((Number) de2.v.a()).longValue(), null), 3);
    }
}
