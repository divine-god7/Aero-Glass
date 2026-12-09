package defpackage;

import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bp5 {
    public static final zo5 d = new zo5();
    public static final ap5 e = new ap5(0);
    public final HashMap a;
    public final HashMap b;
    public ap5 c;

    public bp5(bp5 bp5Var) {
        HashMap hashMap = new HashMap();
        this.a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.b = hashMap2;
        hashMap.putAll(bp5Var.a);
        hashMap2.putAll(bp5Var.b);
        this.c = bp5Var.c;
    }

    public void a(fo5 fo5Var, Object obj, wo5 wo5Var) {
        zo5 zo5Var = (zo5) this.a.get(fo5Var);
        if (zo5Var == null) {
            if (!fo5Var.d || ((sq5) sq5.p.get()).o <= 20) {
                fo5Var.b(obj, wo5Var);
                return;
            } else {
                wo5Var.a(obj, fo5Var.a);
                return;
            }
        }
        switch (zo5Var.a) {
            case u42.s /* 0 */:
                break;
            default:
                if (fo5Var.d && ((sq5) sq5.p.get()).o > 20) {
                    wo5Var.a(obj, fo5Var.a);
                    break;
                } else {
                    fo5Var.b(obj, wo5Var);
                    break;
                }
                break;
        }
    }

    public void b(fo5 fo5Var, Iterator it, wo5 wo5Var) {
        ap5 ap5Var = (ap5) this.b.get(fo5Var);
        if (ap5Var != null) {
            ap5Var.a(fo5Var, it, wo5Var);
            return;
        }
        ap5 ap5Var2 = this.c;
        if (ap5Var2 != null && !this.a.containsKey(fo5Var)) {
            ap5Var2.a(fo5Var, it, wo5Var);
        } else {
            while (it.hasNext()) {
                a(fo5Var, it.next(), wo5Var);
            }
        }
    }

    public /* synthetic */ bp5() {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = null;
    }
}
