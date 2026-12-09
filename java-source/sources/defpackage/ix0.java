package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class ix0 implements zf1 {
    public final /* synthetic */ boolean o;
    public final /* synthetic */ f44 p;
    public final /* synthetic */ String q;

    public /* synthetic */ ix0(boolean z, f44 f44Var, String str) {
        this.o = z;
        this.p = f44Var;
        this.q = str;
    }

    @Override // defpackage.zf1
    public final Object a() {
        boolean z = this.o;
        f44 f44Var = this.p;
        String str = this.q;
        if (z) {
            h64 h64Var = (h64) f44Var.p;
            synchronized (h64Var.c) {
            }
        }
        return t45.a;
    }
}
