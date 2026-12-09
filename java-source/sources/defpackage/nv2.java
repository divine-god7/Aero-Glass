package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class nv2 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ re p;
    public final /* synthetic */ re q;

    public /* synthetic */ nv2(re reVar, re reVar2, byte b) {
        this.o = b;
        this.p = reVar;
        this.q = reVar2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        re reVar = this.q;
        re reVar2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                t24Var.c(((Number) reVar.d()).floatValue() * ((Number) reVar2.d()).floatValue());
                t24Var.h(((Number) reVar.d()).floatValue() < 1.0f);
                return t45.a;
            default:
                ((tu0) obj).getClass();
                return new t82((b33.W(((Number) reVar.d()).floatValue()) & 4294967295L) | (b33.W(((Number) reVar2.d()).floatValue()) << 32));
        }
    }
}
