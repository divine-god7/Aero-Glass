package defpackage;

import android.graphics.Typeface;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mj1 {
    public final Typeface a;
    public final float b;

    public mj1(Typeface typeface) {
        this.a = typeface;
        this.b = 0.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mj1)) {
            return false;
        }
        mj1 mj1Var = (mj1) obj;
        return x92.j(this.a, mj1Var.a) && Float.compare(this.b, mj1Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GlassFont(typeface=" + this.a + ", embolden=" + this.b + ")";
    }

    public mj1(Typeface typeface, float f) {
        this.a = typeface;
        this.b = f;
    }
}
