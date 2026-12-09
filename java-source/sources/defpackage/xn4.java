package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xn4 implements s00 {
    public final zf1 b;
    public final s00 c;

    public xn4(zf1 zf1Var, pk2 pk2Var, s00 s00Var) {
        this.b = zf1Var;
        this.c = s00Var;
    }

    @Override // defpackage.s00
    public final float a(float f, float f2, float f3) {
        float intValue = ((Number) this.b.a()).intValue();
        return this.c.a(f - intValue, f2, f3 - intValue);
    }
}
