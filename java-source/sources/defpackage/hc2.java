package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hc2 {
    public static final hc2 d = new hc2();
    public final ki0 a = new ki0((byte) 13);
    public final av6 b = mf6.a;
    public final pv0 c = new pv0((byte) 0);

    public final Object a(bd2 bd2Var, String str) {
        bd2Var.getClass();
        fo4 fo4Var = new fo4(str);
        Object j = new bo4(this, pl5.q, fo4Var, bd2Var.c()).j(bd2Var);
        if (fo4Var.f() == 10) {
            return j;
        }
        fo4.l(fo4Var, "Expected EOF after parsing, but had " + str.charAt(fo4Var.p - 1) + " instead", 0, 6);
        throw null;
    }

    public final String b(bd2 bd2Var, Object obj) {
        char[] cArr;
        bd2Var.getClass();
        v90 v90Var = new v90((byte) 3);
        j50 j50Var = j50.c;
        synchronized (j50Var) {
            rp rpVar = j50Var.a;
            cArr = null;
            char[] cArr2 = (char[]) (rpVar.isEmpty() ? null : rpVar.removeLast());
            if (cArr2 != null) {
                j50Var.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        v90Var.c = cArr;
        try {
            new co4(new zb0(v90Var), this, pl5.q, new co4[pl5.v.b()]).i(bd2Var, obj);
            return v90Var.toString();
        } finally {
            v90Var.m();
        }
    }
}
