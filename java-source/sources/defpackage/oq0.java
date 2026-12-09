package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class oq0 implements a84 {
    public final /* synthetic */ pq0 a;

    public oq0(pq0 pq0Var) {
        this.a = pq0Var;
    }

    @Override // defpackage.a84
    public final float a(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        pq0 pq0Var = this.a;
        float floatValue = ((Number) pq0Var.a.k(Float.valueOf(f))).floatValue();
        pq0Var.e.setValue(Boolean.valueOf(floatValue > 0.0f));
        pq0Var.f.setValue(Boolean.valueOf(floatValue < 0.0f));
        return floatValue;
    }
}
