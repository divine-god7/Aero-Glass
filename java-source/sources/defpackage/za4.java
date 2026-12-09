package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class za4 {
    public final ta4 a;
    public final t73 b;

    public za4(ya4 ya4Var, r82 r82Var) {
        List i;
        this.a = ya4Var.d;
        i = ya4Var.i((r3 & 1) != 0 ? !ya4Var.b : false, (r3 & 2) == 0);
        this.b = new t73(i.size());
        int size = i.size();
        for (int i2 = 0; i2 < size; i2++) {
            ya4 ya4Var2 = (ya4) i.get(i2);
            if (r82Var.a(ya4Var2.f)) {
                this.b.a(ya4Var2.f);
            }
        }
    }
}
