package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class h56 {
    public final nx6 a;
    public final Boolean b;
    public final v37 c;

    public /* synthetic */ h56(ki0 ki0Var) {
        this.a = (nx6) ki0Var.p;
        this.b = (Boolean) ki0Var.q;
        this.c = (v37) ki0Var.r;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h56)) {
            return false;
        }
        h56 h56Var = (h56) obj;
        return ft2.a(this.a, h56Var.a) && ft2.a(this.b, h56Var.b) && ft2.a(null, null) && ft2.a(this.c, h56Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, this.c});
    }
}
