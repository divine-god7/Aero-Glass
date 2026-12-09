package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class gl3 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ArrayList p;

    public /* synthetic */ gl3(ArrayList arrayList, byte b) {
        this.o = b;
        this.p = arrayList;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        List list;
        byte b = this.o;
        t45 t45Var = t45.a;
        int i = 0;
        ArrayList arrayList = this.p;
        switch (b) {
            case u42.s /* 0 */:
                zq3 zq3Var = (zq3) obj;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    m33 m33Var = (m33) arrayList.get(i2);
                    List list2 = m33Var.b;
                    boolean z = m33Var.h;
                    if (m33Var.l == Integer.MIN_VALUE) {
                        k72.a("position() should be called first");
                    }
                    int size2 = list2.size();
                    int i3 = i;
                    while (i3 < size2) {
                        ar3 ar3Var = (ar3) list2.get(i3);
                        int i4 = i2;
                        long c = t82.c((r8[r9 + 1] & 4294967295L) | (m33Var.j[i3 * 2] << 32), m33Var.c);
                        if (z) {
                            zq3.q(zq3Var, ar3Var, c, null, 6);
                            list = list2;
                        } else {
                            tf2 tf2Var = br3.a;
                            if (zq3Var.e() == pk2.o || zq3Var.g() == 0) {
                                list = list2;
                                zq3Var.h(ar3Var);
                                ar3Var.u0(t82.c(c, ar3Var.s), 0.0f, tf2Var);
                            } else {
                                list = list2;
                                int g = (zq3Var.g() - ar3Var.o) - ((int) (c >> 32));
                                zq3Var.h(ar3Var);
                                ar3Var.u0(t82.c((((int) (c & 4294967295L)) & 4294967295L) | (g << 32), ar3Var.s), 0.0f, tf2Var);
                            }
                        }
                        i3++;
                        i2 = i4;
                        list2 = list;
                    }
                    i2++;
                    i = 0;
                }
                break;
            default:
                zq3 zq3Var2 = (zq3) obj;
                int size3 = arrayList.size();
                for (int i5 = 0; i5 < size3; i5++) {
                    zq3.l(zq3Var2, (ar3) arrayList.get(i5), 0, 0);
                }
                break;
        }
        return t45Var;
    }
}
