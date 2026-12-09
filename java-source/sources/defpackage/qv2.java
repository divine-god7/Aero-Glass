package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class qv2 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ re p;
    public final /* synthetic */ float q;

    public /* synthetic */ qv2(re reVar, float f, byte b) {
        this.o = b;
        this.p = reVar;
        this.q = f;
    }

    @Override // defpackage.zf1
    public final Object a() {
        float f;
        float f2;
        byte b = this.o;
        float f3 = this.q;
        re reVar = this.p;
        switch (b) {
            case u42.s /* 0 */:
                f = -((Number) reVar.d()).floatValue();
                f2 = f - f3;
                break;
            case 1:
                f = ((Number) reVar.d()).floatValue();
                f2 = f - f3;
                break;
            default:
                f2 = b33.x(((Number) reVar.d()).floatValue() / f3, 0.0f, 1.0f);
                break;
        }
        return Float.valueOf(f2);
    }
}
