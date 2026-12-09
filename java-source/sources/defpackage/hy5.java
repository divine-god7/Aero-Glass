package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class hy5 {
    public static final ab0 a = new ab0(-1990698527, false, new db0(1));

    public static final void a(int i, int i2, yb4 yb4Var) {
        yb4Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(yb4Var.e(i4));
            }
            i3 >>>= 1;
        }
        throw new v43(yb4Var.b(), arrayList);
    }
}
