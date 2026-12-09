package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fm5 {
    public final kh a;
    public final j61 b;

    public /* synthetic */ fm5(kh khVar, j61 j61Var) {
        this.a = khVar;
        this.b = j61Var;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof fm5)) {
            return false;
        }
        fm5 fm5Var = (fm5) obj;
        return ft2.a(this.a, fm5Var.a) && ft2.a(this.b, fm5Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        q72 q72Var = new q72(this);
        q72Var.e(this.a, "key");
        q72Var.e(this.b, "feature");
        return q72Var.toString();
    }
}
