package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kh {
    public final int a;
    public final q72 b;
    public final ah c;
    public final String d;

    public kh(q72 q72Var, ah ahVar, String str) {
        this.b = q72Var;
        this.c = ahVar;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{q72Var, ahVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kh)) {
            return false;
        }
        kh khVar = (kh) obj;
        return ft2.a(this.b, khVar.b) && ft2.a(this.c, khVar.c) && ft2.a(this.d, khVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
