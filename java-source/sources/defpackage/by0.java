package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class by0 implements bd2 {
    public static final by0 a = new by0();
    public static final iv3 b = new iv3("kotlin.Double", gv3.c);

    @Override // defpackage.bd2
    public final Object b(bo4 bo4Var) {
        fo4 fo4Var = bo4Var.c;
        String j = fo4Var.j();
        try {
            double parseDouble = Double.parseDouble(j);
            if (Math.abs(parseDouble) <= Double.MAX_VALUE) {
                return Double.valueOf(parseDouble);
            }
            fo4.l(fo4Var, "Unexpected special floating-point value " + Double.valueOf(parseDouble) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            fo4.l(fo4Var, "Failed to parse type 'double' for input '" + j + '\'', 0, 6);
            throw null;
        }
    }

    @Override // defpackage.bd2
    public final yb4 c() {
        return b;
    }

    @Override // defpackage.bd2
    public final void d(co4 co4Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        zb0 zb0Var = co4Var.a;
        if (co4Var.e) {
            co4Var.j(String.valueOf(doubleValue));
        } else {
            ((v90) zb0Var.p).q(String.valueOf(doubleValue));
        }
        if (Math.abs(doubleValue) <= Double.MAX_VALUE) {
            return;
        }
        throw new nc2("Unexpected special floating-point value " + Double.valueOf(doubleValue) + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) n17.c(((v90) zb0Var.p).toString(), -1)));
    }
}
