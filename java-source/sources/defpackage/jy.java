package defpackage;

import android.graphics.BlendModeColorFilter;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class jy extends d80 {
    public final long b;
    public final int c;

    public jy(int i, long j) {
        super(new BlendModeColorFilter(x92.h0(j), e44.X(i)));
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jy)) {
            return false;
        }
        jy jyVar = (jy) obj;
        long j = jyVar.b;
        int i = b80.m;
        return g45.a(this.b, j) && this.c == jyVar.c;
    }

    public final int hashCode() {
        int i = b80.m;
        return Integer.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return ru3.p("BlendModeColorFilter(color=", b80.h(this.b), ", blendMode=", o35.Z(this.c), ")");
    }
}
