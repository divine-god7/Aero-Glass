package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ab implements i33 {
    public static final ab b = new ab(0);
    public static final ab c = new ab(1);
    public static final ab d = new ab(2);
    public final /* synthetic */ byte a;

    public /* synthetic */ ab(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.i33
    public final j33 c(k33 k33Var, List list, long j) {
        byte b2 = this.a;
        t31 t31Var = t31.o;
        switch (b2) {
            case u42.s /* 0 */:
                int size = list.size();
                if (size == 0) {
                    return k33Var.z0(0, 0, t31Var, xa.p);
                }
                if (size == 1) {
                    ar3 e = ((d33) list.get(0)).e(j);
                    return k33Var.z0(e.o, e.p, t31Var, new ya(e, (byte) 0));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < size2; i3++) {
                    ar3 e2 = ((d33) list.get(i3)).e(j);
                    i = Math.max(i, e2.o);
                    i2 = Math.max(i2, e2.p);
                    arrayList.add(e2);
                }
                return k33Var.z0(i, i2, t31Var, new za(arrayList, (byte) 0));
            case 1:
                ArrayList arrayList2 = new ArrayList(list.size());
                int size3 = list.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    arrayList2.add(((d33) list.get(i4)).e(j));
                }
                return k33Var.z0(od0.h(j), od0.g(j), t31Var, new ug(arrayList2, (byte) 0));
            default:
                ArrayList arrayList3 = new ArrayList(list.size());
                int size4 = list.size();
                int i5 = 0;
                int i6 = 0;
                for (int i7 = 0; i7 < size4; i7++) {
                    ar3 e3 = ((d33) list.get(i7)).e(j);
                    i5 = Math.max(i5, e3.o);
                    i6 = Math.max(i6, e3.p);
                    arrayList3.add(e3);
                }
                return k33Var.z0(i5, i6, t31Var, new ug(arrayList3, (byte) 4));
        }
    }
}
