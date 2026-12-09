package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class mi1 {
    public static final long a;
    public static final long b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final List f;

    static {
        long j = b80.d;
        a = b80.b(0.35f, j);
        b = b80.b(0.35f, j);
        c = b80.b(0.22f, j);
        d = b80.b(0.7f, j);
        e = b80.b(0.55f, b80.b);
        f = w70.R(new b80(x92.c(4281648985L)), new b80(x92.c(4278225151L)), new b80(x92.c(4294939904L)), new b80(x92.c(4294913365L)), new b80(x92.c(4284569077L)), new b80(x92.c(4278240208L)));
    }

    public static final void a(a00 a00Var, zy1 zy1Var, ih1 ih1Var, int i) {
        d52 d52Var;
        ih1Var.e0(-1553240354);
        int i2 = (i & 48) == 0 ? (ih1Var.f(zy1Var) ? 32 : 16) | i : i;
        if (ih1Var.U(i2 & 1, (i2 & 17) != 16)) {
            boolean z = (i2 & 112) == 32;
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (z || P == obj) {
                P = w70.R(zy1Var.a, zy1Var.b, zy1Var.c, zy1Var.d);
                ih1Var.m0(P);
            }
            List list = (List) P;
            ih1Var.d0(1984645813);
            List<yy1> list2 = list;
            ArrayList arrayList = new ArrayList(w70.s(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(re4.s((yy1) it.next(), ih1Var));
            }
            ih1Var.q(false);
            ih1Var.d0(1984650628);
            ArrayList arrayList2 = new ArrayList(w70.s(list2, 10));
            for (yy1 yy1Var : list2) {
                yy1Var.getClass();
                switch (yy1Var.ordinal()) {
                    case u42.s /* 0 */:
                        d52Var = null;
                        break;
                    case 1:
                        d52Var = uf2.m();
                        break;
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        d52Var = uf2.b();
                        break;
                    case su3.INTEGER_FIELD_NUMBER /* 3 */:
                        d52Var = (d52) uf2.g.getValue();
                        break;
                    case su3.LONG_FIELD_NUMBER /* 4 */:
                        d52Var = uf2.a();
                        break;
                    case 5:
                        d52Var = uf2.k();
                        break;
                    case 6:
                        d52Var = uf2.i();
                        break;
                    case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                        d52Var = uf2.g();
                        break;
                    case su3.BYTES_FIELD_NUMBER /* 8 */:
                        d52Var = (d52) uf2.t.getValue();
                        break;
                    case 9:
                        d52Var = (d52) uf2.c.getValue();
                        break;
                    default:
                        g24.c();
                        return;
                }
                if (d52Var == null) {
                    d52Var = uf2.f();
                }
                arrayList2.add(im4.d(d52Var, ih1Var));
            }
            ih1Var.q(false);
            wv4 a2 = zi6.a(ih1Var);
            iw4 a3 = iw4.a(uo.j, b80.d, 0L, qe1.v, null, 0L, null, 0L, null, 0, 16777210);
            hn4 s = hm0.s(0.0f, 9600, ih1Var);
            boolean h = ih1Var.h(arrayList) | ih1Var.f(a2) | ih1Var.f(a3) | ih1Var.f(s) | ih1Var.h(list) | ih1Var.h(arrayList2);
            Object P2 = ih1Var.P();
            if (h || P2 == obj) {
                Object olVar = new ol(arrayList, a2, a3, s, list, arrayList2);
                ih1Var.m0(olVar);
                P2 = olVar;
            }
            hm0.j((bg1) P2, ih1Var, 0);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new tg(a00Var, zy1Var, i, (byte) 7);
        }
    }

    public static final void b(h01 h01Var, long j, float f2, to4 to4Var, float f3) {
        if (f3 <= 0.0f) {
            return;
        }
        long j2 = a;
        h01.a0(h01Var, b80.b(b80.c(j2) * f3, j2), f2, j, 0.0f, null, 120);
        long j3 = b;
        h01.a0(h01Var, b80.b(b80.c(j3) * f3, j3), f2, j, 0.0f, to4Var, 104);
    }
}
