package defpackage;

import java.util.UUID;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class m77 extends a77 {
    public static final m77 u;
    public final p77 t;

    static {
        UUID randomUUID = UUID.randomUUID();
        u = new m77("<skip trace>", randomUUID, a77.b(randomUUID), o77.e, i77.c());
    }

    public m77(String str, UUID uuid, String str2, p77 p77Var, s77 s77Var) {
        super(str, uuid, str2, s77Var);
        uy5.b(p77Var.c);
        this.t = p77Var;
    }

    @Override // defpackage.a77
    public final p77 e() {
        p77 p77Var = o77.e;
        p77 p77Var2 = this.t;
        p77Var2.getClass();
        p77 p77Var3 = o77.e;
        if (p77Var2 == p77Var3) {
            return p77Var;
        }
        p77Var.getClass();
        if (p77Var == p77Var3) {
            return p77Var2;
        }
        v52<p77> o = v52.o(2, p77Var2, p77Var);
        if (o.isEmpty()) {
            return p77Var3;
        }
        if (o.size() == 1) {
            return (p77) o.iterator().next();
        }
        int i = 0;
        for (p77 p77Var4 : o) {
            do {
                i += p77Var4.b.q;
                p77Var4 = p77Var4.a;
            } while (p77Var4 != null);
        }
        if (i == 0) {
            return o77.e;
        }
        gh4 gh4Var = new gh4(i);
        for (p77 p77Var5 : o) {
            do {
                int i2 = 0;
                while (true) {
                    gh4 gh4Var2 = p77Var5.b;
                    if (i2 >= gh4Var2.q) {
                        break;
                    }
                    uy5.c(gh4Var.put((n77) gh4Var2.e(i2), gh4Var2.h(i2)) == null, "Duplicate bindings: %s", gh4Var2.e(i2));
                    i2++;
                }
                p77Var5 = p77Var5.a;
            } while (p77Var5 != null);
        }
        return new o77(null, gh4Var).a();
    }
}
