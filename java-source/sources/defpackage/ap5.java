package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ap5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ ap5(byte b) {
        this.a = b;
    }

    public final void a(fo5 fo5Var, Iterator it, wo5 wo5Var) {
        switch (this.a) {
            case u42.s /* 0 */:
                break;
            default:
                if (!fo5Var.c) {
                    kp.w("non repeating key");
                    break;
                } else if (fo5Var.d && ((sq5) sq5.p.get()).o > 20) {
                    while (it.hasNext()) {
                        wo5Var.a(it.next(), fo5Var.a);
                    }
                    break;
                } else {
                    fo5Var.a(it, wo5Var);
                    break;
                }
                break;
        }
    }

    private final void b(fo5 fo5Var, Iterator it, wo5 wo5Var) {
    }
}
