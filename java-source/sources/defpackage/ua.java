package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ua implements i33 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public /* synthetic */ ua(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.i33
    public final j33 c(k33 k33Var, List list, long j) {
        ArrayList arrayList;
        List list2;
        Object obj;
        List list3;
        dm3 dm3Var;
        byte b = this.a;
        t31 t31Var = t31.o;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (b) {
            case u42.s /* 0 */:
                ((xt3) obj2).setParentLayoutDirection((pk2) obj3);
                return k33Var.z0(0, 0, t31Var, new w5((byte) 5));
            case 1:
                int i = 32;
                list.getClass();
                List list4 = list;
                ArrayList arrayList2 = new ArrayList(w70.s(list4, 10));
                Iterator it = list4.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((d33) it.next()).e(od0.a(j, 0, 0, 0, 0, 11)));
                }
                ((int[]) obj2)[0] = arrayList2.size();
                float[] fArr = (float[]) obj3;
                int size = arrayList2.size();
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                while (i3 < size) {
                    Object obj4 = arrayList2.get(i3);
                    i3++;
                    int i5 = i2 + 1;
                    if (i2 < 0) {
                        w70.g0();
                        throw null;
                    }
                    ar3 ar3Var = (ar3) obj4;
                    int i6 = i;
                    if (i2 < i6) {
                        fArr[i2] = i4;
                    }
                    i4 += ar3Var.p;
                    i2 = i5;
                    i = i6;
                }
                return k33Var.z0(od0.h(j), i4, t31Var, new ug(arrayList2, (byte) 3));
            default:
                ArrayList arrayList3 = new ArrayList(list.size());
                List list5 = list;
                int size2 = list5.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    Object obj5 = list.get(i7);
                    if (!(((d33) obj5).k() instanceof bw4)) {
                        arrayList3.add(obj5);
                    }
                }
                List list6 = (List) ((zf1) obj3).a();
                if (list6 != null) {
                    ArrayList arrayList4 = new ArrayList(list6.size());
                    int size3 = list6.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        vy3 vy3Var = (vy3) list6.get(i8);
                        if (vy3Var != null) {
                            float f = vy3Var.b;
                            float f2 = vy3Var.a;
                            d33 d33Var = (d33) arrayList3.get(i8);
                            obj = obj2;
                            int floor = (int) Math.floor(vy3Var.c - f2);
                            float f3 = vy3Var.d - f;
                            list3 = list5;
                            list2 = list6;
                            dm3Var = new dm3(d33Var.e(pd0.b(0, floor, 0, (int) Math.floor(f3), 5)), new t82((Math.round(f) & 4294967295L) | (Math.round(f2) << 32)));
                        } else {
                            list2 = list6;
                            obj = obj2;
                            list3 = list5;
                            dm3Var = null;
                        }
                        if (dm3Var != null) {
                            arrayList4.add(dm3Var);
                        }
                        i8++;
                        list5 = list3;
                        obj2 = obj;
                        list6 = list2;
                    }
                    arrayList = arrayList4;
                } else {
                    arrayList = null;
                }
                Object obj6 = obj2;
                List list7 = list5;
                ArrayList arrayList5 = new ArrayList(list.size());
                int size4 = list7.size();
                for (int i9 = 0; i9 < size4; i9++) {
                    Object obj7 = list.get(i9);
                    if (((d33) obj7).k() instanceof bw4) {
                        arrayList5.add(obj7);
                    }
                }
                return k33Var.z0(od0.h(j), od0.g(j), t31Var, new le4(arrayList, e44.N(arrayList5, (zf1) obj6), false, (byte) 6));
        }
    }
}
