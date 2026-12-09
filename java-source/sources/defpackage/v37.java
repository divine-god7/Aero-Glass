package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class v37 {
    public final Boolean a;
    public final Boolean b;
    public final Boolean c;
    public final Boolean d;
    public final Boolean e;

    public /* synthetic */ v37(sk2 sk2Var) {
        this.a = (Boolean) sk2Var.b;
        this.b = (Boolean) sk2Var.a;
        this.c = (Boolean) sk2Var.c;
        this.d = (Boolean) sk2Var.d;
        this.e = (Boolean) sk2Var.e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v37)) {
            return false;
        }
        v37 v37Var = (v37) obj;
        return ft2.a(this.a, v37Var.a) && ft2.a(this.b, v37Var.b) && ft2.a(this.c, v37Var.c) && ft2.a(this.d, v37Var.d) && ft2.a(this.e, v37Var.e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e});
    }
}
