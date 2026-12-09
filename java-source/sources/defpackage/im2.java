package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class im2 extends lw3 {
    public final /* synthetic */ byte v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im2(ru2 ru2Var) {
        super(ru2Var, kp0.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1);
        this.v = (byte) 2;
    }

    @Override // defpackage.zc2
    public final Object get() {
        byte b = this.v;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return ((hn4) obj).getValue();
            case 1:
                return ((hn4) obj).getValue();
            default:
                return obj.getClass().getSimpleName();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ im2(Object obj, Class cls, String str, String str2, int i, byte b) {
        super(obj, cls, str, str2, i);
        this.v = b;
    }
}
