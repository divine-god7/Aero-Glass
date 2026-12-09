package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class g25 implements f25 {
    public final Set a;
    public final pv b;
    public final i25 c;

    public g25(Set set, pv pvVar, i25 i25Var) {
        this.a = set;
        this.b = pvVar;
        this.c = i25Var;
    }

    public final h25 a(String str, b41 b41Var, q15 q15Var) {
        Set set = this.a;
        if (set.contains(b41Var)) {
            return new h25(this.b, str, b41Var, q15Var, this.c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", b41Var, set));
    }
}
