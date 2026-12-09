package defpackage;

import android.graphics.PathMeasure;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ja {
    public final PathMeasure a;

    public ja(PathMeasure pathMeasure) {
        this.a = pathMeasure;
    }

    public final float a() {
        return this.a.getLength();
    }

    public final void b(float f, float f2, ha haVar) {
        this.a.getSegment(f, f2, haVar.a, true);
    }

    public final void c(ha haVar) {
        this.a.setPath(haVar.a, false);
    }
}
