package defpackage;

import android.text.TextUtils;
import java.util.UUID;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b77 {
    public final kz3 a;
    public final kz3 b;
    public final UUID c;

    public b77(kz3 kz3Var, kz3 kz3Var2, UUID uuid) {
        this.a = kz3Var;
        this.b = kz3Var2;
        this.c = uuid;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b77)) {
            return false;
        }
        b77 b77Var = (b77) obj;
        return this.a.equals(b77Var.a) && this.b.equals(b77Var.b) && this.c.equals(b77Var.c);
    }

    public final int hashCode() {
        return (this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003)) * 1000003;
    }

    public final String toString() {
        return TextUtils.join(" -> ", this.a);
    }
}
