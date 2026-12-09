package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hw6 {
    public final dw6 a;
    public final Integer b;

    public /* synthetic */ hw6(lx5 lx5Var) {
        this.a = (dw6) lx5Var.p;
        this.b = (Integer) lx5Var.q;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hw6)) {
            return false;
        }
        hw6 hw6Var = (hw6) obj;
        return ft2.a(this.a, hw6Var.a) && ft2.a(this.b, hw6Var.b) && ft2.a(null, null) && ft2.a(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
