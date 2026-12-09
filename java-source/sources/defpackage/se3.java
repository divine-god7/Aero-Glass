package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class se3 implements zf1 {
    public final /* synthetic */ ym4 o;
    public final /* synthetic */ yf3 p;
    public final /* synthetic */ float q;

    public /* synthetic */ se3(ym4 ym4Var, yf3 yf3Var, float f) {
        this.o = ym4Var;
        this.p = yf3Var;
        this.q = f;
    }

    @Override // defpackage.zf1
    public final Object a() {
        ym4 ym4Var = this.o;
        return Boolean.valueOf(ym4Var.c() == this.p && ((Number) ym4Var.c.d()).floatValue() >= this.q);
    }
}
