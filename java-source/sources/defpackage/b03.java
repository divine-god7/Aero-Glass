package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b03 implements y4 {
    public final l91 a;
    public final x10 b;

    public b03(l91 l91Var, x10 x10Var) {
        x10Var.getClass();
        this.a = l91Var;
        this.b = x10Var;
    }

    @Override // defpackage.y4
    public final void a(c5 c5Var) {
        String str;
        x10 x10Var = this.b;
        if (x10Var.c()) {
            Map map = c5Var.b;
            boolean isEmpty = map.isEmpty();
            String str2 = c5Var.a;
            if (isEmpty) {
                str = nt4.c("Event ", str2);
            } else {
                str = "Event " + str2 + " " + v70.A0(map.entrySet(), " ", null, null, new ku2((byte) 23), 30);
            }
            x10Var.d(str, null);
        }
        this.a.a(c5Var);
    }

    @Override // defpackage.y4
    public final void b(v55 v55Var, String str) {
        v55Var.getClass();
        x10 x10Var = this.b;
        if (x10Var.c()) {
            x10Var.d("Property " + v55Var.o + " = " + str, null);
        }
        this.a.b(v55Var, str);
    }
}
