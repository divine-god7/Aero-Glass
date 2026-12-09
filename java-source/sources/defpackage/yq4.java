package defpackage;

import android.graphics.Shader;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yq4 extends kf4 {
    public final List c;

    public yq4(List list) {
        this.c = list;
    }

    @Override // defpackage.kf4
    public final Shader b(long j) {
        long v = d7.v(j);
        List list = this.c;
        b33.h0(list, null);
        return qt1.a.c(v, b33.e0(list), null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yq4) {
            return qc3.c(9205357640488583168L, 9205357640488583168L) && x92.j(this.c, ((yq4) obj).c);
        }
        return false;
    }

    public final int hashCode() {
        return yk2.e(this.c, Long.hashCode(9205357640488583168L) * 31, 31);
    }

    public final String toString() {
        return "SweepGradient(colors=" + this.c + ", stops=null)";
    }
}
