package defpackage;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ys5 implements iw5 {
    public final Double o;

    public ys5(Double d) {
        if (d == null) {
            this.o = Double.valueOf(Double.NaN);
        } else {
            this.o = d;
        }
    }

    @Override // defpackage.iw5
    public final String a() {
        Double d = this.o;
        if (Double.isNaN(d.doubleValue())) {
            return "NaN";
        }
        if (Double.isInfinite(d.doubleValue())) {
            return d.doubleValue() > 0.0d ? "Infinity" : "-Infinity";
        }
        BigDecimal stripTrailingZeros = BigDecimal.valueOf(d.doubleValue()).stripTrailingZeros();
        DecimalFormat decimalFormat = new DecimalFormat("0E0");
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        decimalFormat.setMinimumFractionDigits((stripTrailingZeros.scale() > 0 ? stripTrailingZeros.precision() : stripTrailingZeros.scale()) - 1);
        String format = decimalFormat.format(stripTrailingZeros);
        int indexOf = format.indexOf("E");
        if (indexOf <= 0) {
            return format;
        }
        int parseInt = Integer.parseInt(format.substring(indexOf + 1));
        return ((parseInt >= 0 || parseInt <= -7) && (parseInt < 0 || parseInt >= 21)) ? format.replace("E-", "e-").replace("E", "e+") : stripTrailingZeros.toPlainString();
    }

    @Override // defpackage.iw5
    public final Boolean d() {
        Double d = this.o;
        boolean z = false;
        if (!Double.isNaN(d.doubleValue()) && d.doubleValue() != 0.0d) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.iw5
    public final Iterator e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ys5) {
            return this.o.equals(((ys5) obj).o);
        }
        return false;
    }

    @Override // defpackage.iw5
    public final iw5 f(String str, m40 m40Var, ArrayList arrayList) {
        if ("toString".equals(str)) {
            return new ww5(a());
        }
        throw new IllegalArgumentException(a() + "." + str + " is not a function.");
    }

    public final int hashCode() {
        return this.o.hashCode();
    }

    @Override // defpackage.iw5
    public final Double i() {
        return this.o;
    }

    @Override // defpackage.iw5
    public final iw5 o() {
        return new ys5(this.o);
    }

    public final String toString() {
        return a();
    }
}
