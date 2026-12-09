package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vy implements bd2 {
    public static final vy a = new vy();
    public static final iv3 b = new iv3("kotlin.Boolean", gv3.b);

    @Override // defpackage.bd2
    public final Object b(bo4 bo4Var) {
        boolean z;
        boolean z2;
        fo4 fo4Var = bo4Var.c;
        int p = fo4Var.p();
        String str = (String) fo4Var.s;
        if (p == str.length()) {
            fo4.l(fo4Var, "EOF", 0, 6);
            throw null;
        }
        if (str.charAt(p) == '\"') {
            p++;
            z = true;
        } else {
            z = false;
        }
        int o = fo4Var.o(p);
        if (o >= str.length() || o == -1) {
            fo4.l(fo4Var, "EOF", 0, 6);
            throw null;
        }
        int i = o + 1;
        int charAt = str.charAt(o) | ' ';
        if (charAt == 102) {
            fo4Var.d(i, "alse");
            z2 = false;
        } else {
            if (charAt != 116) {
                fo4.l(fo4Var, "Expected valid boolean literal prefix, but had '" + fo4Var.j() + '\'', 0, 6);
                throw null;
            }
            fo4Var.d(i, "rue");
            z2 = true;
        }
        if (z) {
            if (fo4Var.p == str.length()) {
                fo4.l(fo4Var, "EOF", 0, 6);
                throw null;
            }
            if (str.charAt(fo4Var.p) != '\"') {
                fo4.l(fo4Var, "Expected closing quotation mark", 0, 6);
                throw null;
            }
            fo4Var.p++;
        }
        return Boolean.valueOf(z2);
    }

    @Override // defpackage.bd2
    public final yb4 c() {
        return b;
    }

    @Override // defpackage.bd2
    public final void d(co4 co4Var, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        if (co4Var.e) {
            co4Var.j(String.valueOf(booleanValue));
        } else {
            ((v90) co4Var.a.p).q(String.valueOf(booleanValue));
        }
    }
}
