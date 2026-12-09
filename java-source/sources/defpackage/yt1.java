package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yt1 implements au1 {
    public final float a;

    public yt1(float f) {
        this.a = f;
        if (ey0.a(f, 0.0f) > 0) {
            return;
        }
        k72.a("Provided min size should be larger than zero.");
    }

    @Override // defpackage.au1
    public final ArrayList a(tu0 tu0Var, int i, int i2) {
        return h27.b(i, Math.max((i + i2) / (tu0Var.d0(this.a) + i2), 1), i2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof yt1) {
            return ey0.b(this.a, ((yt1) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }
}
