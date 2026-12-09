package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class e30 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ int q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ e30(byte b, int i, Object obj, Object obj2, Object obj3) {
        this.o = b;
        this.p = obj;
        this.r = obj2;
        this.s = obj3;
        this.q = i;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = this.q;
        Object obj2 = this.s;
        Object obj3 = this.r;
        Object obj4 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ar3 ar3Var = (ar3) obj2;
                zq3 zq3Var = (zq3) obj;
                zq3Var.getClass();
                int i2 = 0;
                for (ar3 ar3Var2 : v70.K0((ArrayList) obj4, ((cz3) obj3).o)) {
                    zq3.i(zq3Var, ar3Var2, 0, i2);
                    i2 += ar3Var2.p + i;
                }
                if (ar3Var != null) {
                    zq3.i(zq3Var, ar3Var, 0, i2);
                    break;
                }
                break;
            case 1:
                ArrayList arrayList = (ArrayList) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                zq3 zq3Var2 = (zq3) obj;
                zq3Var2.getClass();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj5 = arrayList.get(i3);
                    i3++;
                    zq3.i(zq3Var2, (ar3) obj5, 0, 0);
                }
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj6 = arrayList2.get(i4);
                    i4++;
                    zq3.i(zq3Var2, (ar3) obj6, 0, 0);
                }
                int size3 = arrayList3.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj7 = arrayList3.get(i5);
                    i5++;
                    zq3.i(zq3Var2, (ar3) obj7, 0, i);
                }
                break;
            default:
                f22 f22Var = (f22) obj4;
                k33 k33Var = (k33) obj3;
                ar3 ar3Var3 = (ar3) obj2;
                zq3 zq3Var3 = (zq3) obj;
                int i6 = f22Var.b;
                lu4 lu4Var = f22Var.a;
                p15 p15Var = f22Var.c;
                rv4 rv4Var = (rv4) f22Var.d.a();
                lu4Var.a(li3.p, ei6.a(zq3Var3, i6, p15Var, rv4Var != null ? rv4Var.a : null, k33Var.getLayoutDirection() == pk2.p, ar3Var3.o), i, ar3Var3.o);
                zq3.k(zq3Var3, ar3Var3, Math.round(-lu4Var.a.h()), 0);
                break;
        }
        return t45Var;
    }
}
