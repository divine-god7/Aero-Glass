package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class j44 extends dl2 {
    public static final j44 c = new j44("Undefined intrinsics block and it is required", 0);
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j44(String str, byte b) {
        super(str);
        this.b = b;
    }

    @Override // defpackage.i33
    public final j33 c(k33 k33Var, List list, long j) {
        switch (this.b) {
            case u42.s /* 0 */:
                int size = list.size();
                t31 t31Var = t31.o;
                if (size == 0) {
                    return k33Var.z0(od0.j(j), od0.i(j), t31Var, new tf2((byte) 20));
                }
                if (size == 1) {
                    ar3 e = ((d33) list.get(0)).e(j);
                    return k33Var.z0(pd0.g(e.o, j), pd0.f(e.p, j), t31Var, new f6(e, (byte) 5));
                }
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                int i = 0;
                int i2 = 0;
                for (int i3 = 0; i3 < size2; i3++) {
                    ar3 e2 = ((d33) list.get(i3)).e(j);
                    i = Math.max(e2.o, i);
                    i2 = Math.max(e2.p, i2);
                    arrayList.add(e2);
                }
                return k33Var.z0(pd0.g(i, j), pd0.f(i2, j), t31Var, new gl3(arrayList, (byte) 1));
            default:
                throw new IllegalStateException("Undefined measure and it is required");
        }
    }
}
