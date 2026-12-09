package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class to6 {
    public static final sn a(zg4 zg4Var) {
        uk ukVar;
        xg4 xg4Var = zg4Var.b;
        String str = xg4Var.b;
        String str2 = xg4Var.a;
        bk bkVar = zg4Var.d;
        String str3 = (bkVar == null || (ukVar = bkVar.a) == null) ? null : ukVar.b;
        if (str3 == null) {
            str3 = "";
        }
        return new sn(str, new uk(xg4Var.c, str2, str3), zg4Var.c);
    }

    public static final boolean b(int i, int i2) {
        return i == i2;
    }
}
