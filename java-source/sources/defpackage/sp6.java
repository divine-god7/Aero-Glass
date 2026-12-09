package defpackage;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class sp6 {
    public static String a(double d) {
        if (d == 0.0d) {
            return "0";
        }
        BigDecimal stripTrailingZeros = new BigDecimal(d).round(new MathContext(12, RoundingMode.HALF_EVEN)).stripTrailingZeros();
        if (stripTrailingZeros.abs().compareTo(s20.c) >= 0 || stripTrailingZeros.abs().compareTo(s20.d) < 0) {
            String bigDecimal = stripTrailingZeros.toString();
            bigDecimal.getClass();
            return so4.p(so4.p(bigDecimal, "E+", "e"), "E", "e");
        }
        String plainString = stripTrailingZeros.toPlainString();
        plainString.getClass();
        return plainString;
    }

    public static final os5 b(long j, Object obj) {
        os5 os5Var = (os5) tt5.e(j, obj);
        if (((cr5) os5Var).o) {
            return os5Var;
        }
        int size = os5Var.size();
        os5 m = os5Var.m(size == 0 ? 10 : size + size);
        tt5.f(j, obj, m);
        return m;
    }
}
