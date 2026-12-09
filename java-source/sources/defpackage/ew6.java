package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ew6 {
    public static volatile fi3 a;

    public static final Object a(h83 h83Var) {
        if (h83Var.i()) {
            kp.g("List is empty.");
            return null;
        }
        int i = h83Var.b - 1;
        Object g = h83Var.g(i);
        h83Var.l(i);
        return g;
    }

    public static final h83 b(h83 h83Var, fa4 fa4Var) {
        if (h83Var.b > 1) {
            Comparable comparable = (Comparable) fa4Var.k(h83Var.g(0));
            int i = h83Var.b;
            int i2 = 1;
            while (i2 < i) {
                Comparable comparable2 = (Comparable) fa4Var.k(h83Var.g(i2));
                if (comparable.compareTo(comparable2) > 0) {
                    h83 h83Var2 = new h83(h83Var.b);
                    Object[] objArr = h83Var.a;
                    int i3 = h83Var.b;
                    for (int i4 = 0; i4 < i3; i4++) {
                        h83Var2.a(objArr[i4]);
                    }
                    f83 f83Var = h83Var2.c;
                    if (f83Var == null) {
                        f83Var = new f83(h83Var2);
                        h83Var2.c = f83Var;
                    }
                    if (f83Var.o.b > 1) {
                        z70.j0(f83Var, new tm(fa4Var, (byte) 9));
                    }
                    return h83Var2;
                }
                i2++;
                comparable = comparable2;
            }
        }
        return h83Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:8|(4:10|(1:12)|13|14)|15|(4:17|(1:19)|13|14)|20|(1:22)(1:88)|23|24|25|26|27|28|29|(1:31)(1:80)|32|(9:34|35|36|37|38|(2:39|(3:41|(3:57|58|59)(7:43|44|(2:46|(1:49))|50|(1:52)(1:56)|53|54)|55)(1:60))|61|62|63)(1:79)|64|14) */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x006f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0070, code lost:
    
        android.util.Log.e("HermeticFileOverrides", "no data dir", r0);
        r5 = defpackage.h.o;
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.fi3 c(android.content.Context r16) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew6.c(android.content.Context):fi3");
    }
}
