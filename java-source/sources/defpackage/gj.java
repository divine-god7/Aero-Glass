package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class gj implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ o01 p;

    public /* synthetic */ gj(o01 o01Var, byte b) {
        this.o = b;
        this.p = o01Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        o01 o01Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Float valueOf = Float.valueOf(o01Var.a.h());
                Boolean bool = (Boolean) o01Var.b.getValue();
                bool.booleanValue();
                return new dm3(valueOf, bool);
            default:
                return Boolean.valueOf(o01Var.a.h() > 0.0f || o01Var.c.h() > 0.0f);
        }
    }
}
