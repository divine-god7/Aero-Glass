package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class p64 implements pg1 {
    public static final p64 p = new p64(0);
    public static final p64 q = new p64(1);
    public final /* synthetic */ byte o;

    public /* synthetic */ p64(byte b) {
        this.o = b;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        String str;
        lg1 lg1Var;
        switch (this.o) {
            case u42.s /* 0 */:
                long j = ((b80) obj2).a;
                return j == 16 ? Boolean.FALSE : Integer.valueOf(x92.h0(j));
            default:
                r1 r1Var = (r1) obj;
                r1 r1Var2 = (r1) obj2;
                if (r1Var == null || (str = r1Var.a) == null) {
                    str = r1Var2.a;
                }
                if (r1Var == null || (lg1Var = r1Var.b) == null) {
                    lg1Var = r1Var2.b;
                }
                return new r1(str, lg1Var);
        }
    }
}
