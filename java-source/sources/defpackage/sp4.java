package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class sp4 {
    public final boolean a;

    public final v37 a() {
        sk2 sk2Var = new sk2();
        sk2Var.b = Boolean.valueOf(this.a);
        Boolean bool = Boolean.FALSE;
        sk2Var.a = bool;
        sk2Var.c = bool;
        sk2Var.d = bool;
        sk2Var.e = bool;
        return new v37(sk2Var);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof sp4) && this.a == ((sp4) obj).a && ft2.a(null, null);
    }

    public final int hashCode() {
        Boolean valueOf = Boolean.valueOf(this.a);
        Boolean bool = Boolean.FALSE;
        return Arrays.hashCode(new Object[]{valueOf, bool, bool, bool, bool, null});
    }
}
