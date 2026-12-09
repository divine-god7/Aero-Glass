package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ue extends td2 implements bg1 {
    public static final ue q;
    public static final ue r;
    public static final ue s;
    public static final ue t;
    public static final ue u;
    public static final ue v;
    public static final ue w;
    public static final ue x;
    public static final ue y;
    public final /* synthetic */ byte p;

    static {
        int i = 1;
        q = new ue(i, (byte) 0);
        r = new ue(i, (byte) 1);
        s = new ue(i, (byte) 2);
        t = new ue(i, (byte) 3);
        u = new ue(i, (byte) 4);
        v = new ue(i, (byte) 5);
        w = new ue(i, (byte) 6);
        x = new ue(i, (byte) 7);
        y = new ue(i, (byte) 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ue(int i, byte b) {
        super(i);
        this.p = b;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        switch (this.p) {
            case u42.s /* 0 */:
                return obj;
            case 1:
                return null;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                long a = b80.a(((b80) obj).a, s80.x);
                return new kg(b80.c(a), b80.g(a), b80.f(a), b80.d(a));
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new n35(t, new ye((q80) obj, (byte) 2));
            case 5:
                return or4.c0(0.0f, 0.0f, null, 7);
            case 6:
                long j = ((b92) obj).a;
                return new t82(0L);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                b92 b92Var = (b92) obj;
                long j2 = b92Var.a;
                return b92Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return o41.d;
            default:
                return t45.a;
        }
    }
}
