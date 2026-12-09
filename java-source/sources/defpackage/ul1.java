package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ul1 implements i33 {
    public final /* synthetic */ List a;
    public final /* synthetic */ wv4 b;
    public final /* synthetic */ String c;

    public ul1(List list, wv4 wv4Var, String str) {
        this.a = list;
        this.b = wv4Var;
        this.c = str;
    }

    @Override // defpackage.i33
    public final j33 c(k33 k33Var, List list, long j) {
        Integer num;
        list.getClass();
        d33 d33Var = (d33) list.get(0);
        d33 d33Var2 = (d33) list.get(1);
        int d0 = k33Var.d0(vl1.i);
        final int h = od0.h(j);
        int min = Math.min(d33Var.g0(od0.g(j)), (int) (h * 0.4f));
        long a = od0.a(j, 0, 0, 0, 0, 10);
        int i = (h - min) - d0;
        int i2 = i < 0 ? 0 : i;
        int min2 = (h - Math.min(d33Var2.g0(od0.g(j)), i2)) - d0;
        int i3 = min2 < 0 ? 0 : min2;
        Iterator it = this.a.iterator();
        if (it.hasNext()) {
            String str = (String) it.next();
            iw4 iw4Var = uo.f;
            wv4 wv4Var = this.b;
            Integer valueOf = Integer.valueOf((int) (wv4.a(wv4Var, str, iw4Var, 0L, k33Var, 884).c >> 32));
            while (it.hasNext()) {
                Integer num2 = valueOf;
                valueOf = Integer.valueOf((int) (wv4.a(wv4Var, (String) it.next(), uo.f, 0L, k33Var, 884).c >> 32));
                if (num2.compareTo(valueOf) >= 0) {
                    valueOf = num2;
                }
            }
            num = valueOf;
        } else {
            num = null;
        }
        int intValue = num != null ? num.intValue() : 0;
        int i4 = wv4.a(this.b, this.c, uo.f, pd0.b(0, i3, 0, 0, 13), k33Var, 860).b.f;
        t31 t31Var = t31.o;
        if (intValue > i3 || i4 > 2) {
            ar3 e = d33Var.e(od0.a(a, 0, h, 0, 0, 13));
            ar3 e2 = d33Var2.e(od0.a(a, 0, h, 0, 0, 13));
            return k33Var.z0(h, b33.y(e.p + e2.p, od0.i(j), od0.g(j)), t31Var, new m(e, e2, (byte) 27));
        }
        final ar3 e3 = d33Var2.e(od0.a(a, 0, i2, 0, 0, 13));
        int i5 = (h - e3.o) - d0;
        final ar3 e4 = d33Var.e(od0.a(a, 0, i5 < 0 ? 0 : i5, 0, 0, 13));
        final int y = b33.y(Math.max(e4.p, e3.p), od0.i(j), od0.g(j));
        return k33Var.z0(h, y, t31Var, new bg1() { // from class: tl1
            @Override // defpackage.bg1
            public final Object k(Object obj) {
                zq3 zq3Var = (zq3) obj;
                zq3Var.getClass();
                ar3 ar3Var = ar3.this;
                int i6 = ar3Var.p;
                int i7 = y;
                zq3.k(zq3Var, ar3Var, 0, (i7 - i6) / 2);
                ar3 ar3Var2 = e3;
                zq3.k(zq3Var, ar3Var2, h - ar3Var2.o, (i7 - ar3Var2.p) / 2);
                return t45.a;
            }
        });
    }
}
