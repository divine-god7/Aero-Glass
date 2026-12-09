package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class sf extends td2 implements bg1 {
    public static final sf q;
    public static final sf r;
    public static final sf s;
    public static final sf t;
    public final /* synthetic */ byte p;

    static {
        int i = 1;
        q = new sf(i, (byte) 0);
        r = new sf(i, (byte) 1);
        s = new sf(i, (byte) 2);
        t = new sf(i, (byte) 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sf(int i, byte b) {
        super(i);
        this.p = b;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        switch (this.p) {
            case u42.s /* 0 */:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 1:
                long j = ((o15) obj).a;
                return new ig(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ig igVar = (ig) obj;
                return new o15(ok4.a(igVar.a, igVar.b));
            default:
                return t45.a;
        }
    }
}
