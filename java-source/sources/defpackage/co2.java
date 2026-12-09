package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class co2 {
    public final int a;
    public final ArrayList b = new ArrayList();
    public final /* synthetic */ eo2 c;

    public co2(eo2 eo2Var, int i) {
        this.c = eo2Var;
        this.a = i;
    }

    public final void a(int i) {
        eo2 eo2Var = this.c;
        zd2 zd2Var = eo2Var.c;
        if (zd2Var == null) {
            return;
        }
        this.b.add(new vu3(zd2Var, i, eo2Var.b, null));
    }
}
