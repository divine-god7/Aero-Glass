package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class za implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ ArrayList p;

    public /* synthetic */ za(ArrayList arrayList, byte b) {
        this.o = b;
        this.p = arrayList;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        ArrayList arrayList = this.p;
        switch (b) {
            case u42.s /* 0 */:
                zq3 zq3Var = (zq3) obj;
                int size = arrayList.size() - 1;
                if (size >= 0) {
                    int i = 0;
                    while (true) {
                        zq3.k(zq3Var, (ar3) arrayList.get(i), 0, 0);
                        if (i != size) {
                            i++;
                        }
                    }
                }
                return t45.a;
            case 1:
                return (b80) eu0.s.get(((Number) ((hn4) arrayList.get(((Number) obj).intValue())).getValue()).intValue());
            default:
                arrayList.get(((Number) obj).intValue());
                return null;
        }
    }
}
