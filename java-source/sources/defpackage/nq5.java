package defpackage;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nq5 extends mq5 {
    public static final Map d;
    public final uo5 c;

    static {
        EnumMap enumMap = new EnumMap(uo5.class);
        for (uo5 uo5Var : uo5.values()) {
            nq5[] nq5VarArr = new nq5[10];
            for (int i = 0; i < 10; i++) {
                nq5VarArr[i] = new nq5(i, uo5Var, vo5.e);
            }
            enumMap.put((EnumMap) uo5Var, (uo5) nq5VarArr);
        }
        d = Collections.unmodifiableMap(enumMap);
    }

    public nq5(int i, uo5 uo5Var, vo5 vo5Var) {
        super(vo5Var, i);
        lp6.b(uo5Var, "format char");
        this.c = uo5Var;
        if (vo5Var.a()) {
            return;
        }
        int i2 = uo5Var.o;
        i2 = vo5Var.c() ? i2 & 65503 : i2;
        StringBuilder sb = new StringBuilder("%");
        vo5Var.d(sb);
        sb.append((char) i2);
    }

    @Override // defpackage.mq5
    public final void a(qo5 qo5Var, Object obj) {
        qo5Var.c(obj, this.c, this.b);
    }
}
