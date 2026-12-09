package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ug implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ArrayList p;

    public /* synthetic */ ug(ArrayList arrayList, byte b) {
        this.o = b;
        this.p = arrayList;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        ArrayList arrayList = this.p;
        switch (b) {
            case u42.s /* 0 */:
                zq3 zq3Var = (zq3) obj;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    zq3.k(zq3Var, (ar3) arrayList.get(i), 0, 0);
                }
                break;
            case 1:
                Object obj2 = arrayList.get(((Integer) obj).intValue());
                obj2.getClass();
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Object obj3 = arrayList.get(((Integer) obj).intValue());
                obj3.getClass();
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                zq3 zq3Var2 = (zq3) obj;
                zq3Var2.getClass();
                int size2 = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size2) {
                    Object obj4 = arrayList.get(i3);
                    i3++;
                    ar3 ar3Var = (ar3) obj4;
                    zq3.i(zq3Var2, ar3Var, 0, i2);
                    i2 += ar3Var.p;
                }
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                zq3 zq3Var3 = (zq3) obj;
                int size3 = arrayList.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    zq3.i(zq3Var3, (ar3) arrayList.get(i4), 0, 0);
                }
                break;
            default:
                zq3 zq3Var4 = (zq3) obj;
                zq3Var4.getClass();
                int size4 = arrayList.size();
                int i5 = 0;
                while (i5 < size4) {
                    Object obj5 = arrayList.get(i5);
                    i5++;
                    zq3.i(zq3Var4, (ar3) obj5, 0, 0);
                }
                break;
        }
        return t45Var;
    }
}
