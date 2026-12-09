package defpackage;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yn5 {
    public final String a;
    public final int b;
    public Boolean c;
    public Boolean d;
    public Long e;
    public Long f;
    public final /* synthetic */ byte g;
    public final /* synthetic */ eq5 h;
    public final ds5 i;

    public yn5(eq5 eq5Var, String str, int i, ds5 ds5Var, byte b) {
        this.g = b;
        this.h = eq5Var;
        this.a = str;
        this.b = i;
        this.i = ds5Var;
    }

    public static Boolean c(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Boolean d(String str, lh6 lh6Var, gf6 gf6Var) {
        List y;
        o35.t(lh6Var);
        if (str != null && lh6Var.t() && lh6Var.B() != 1 && (lh6Var.B() != 7 ? lh6Var.u() : lh6Var.z() != 0)) {
            int B = lh6Var.B();
            boolean x = lh6Var.x();
            String v = (x || B == 2 || B == 7) ? lh6Var.v() : lh6Var.v().toUpperCase(Locale.ENGLISH);
            if (lh6Var.z() == 0) {
                y = null;
            } else {
                y = lh6Var.y();
                if (!x) {
                    ArrayList arrayList = new ArrayList(y.size());
                    Iterator it = y.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                    }
                    y = Collections.unmodifiableList(arrayList);
                }
            }
            String str2 = B == 2 ? v : null;
            if (B != 7 ? v != null : y != null && !y.isEmpty()) {
                if (!x && B != 2) {
                    str = str.toUpperCase(Locale.ENGLISH);
                }
                switch (B - 1) {
                    case 1:
                        if (str2 != null) {
                            try {
                                return Boolean.valueOf(Pattern.compile(str2, true != x ? 66 : 0).matcher(str).matches());
                            } catch (PatternSyntaxException unused) {
                                if (gf6Var != null) {
                                    gf6Var.w.b(str2, "Invalid regular expression in REGEXP audience filter. expression");
                                    break;
                                }
                            }
                        }
                        break;
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        return Boolean.valueOf(str.startsWith(v));
                    case su3.INTEGER_FIELD_NUMBER /* 3 */:
                        return Boolean.valueOf(str.endsWith(v));
                    case su3.LONG_FIELD_NUMBER /* 4 */:
                        return Boolean.valueOf(str.contains(v));
                    case 5:
                        return Boolean.valueOf(str.equals(v));
                    case 6:
                        if (y != null) {
                            return Boolean.valueOf(y.contains(str));
                        }
                        break;
                }
            }
        }
        return null;
    }

    public static Boolean e(BigDecimal bigDecimal, tg6 tg6Var, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        o35.t(tg6Var);
        if (tg6Var.t()) {
            if (tg6Var.D() != 1 && (tg6Var.D() != 5 ? tg6Var.w() : tg6Var.y() && tg6Var.A())) {
                int D = tg6Var.D();
                try {
                    if (tg6Var.D() == 5) {
                        if (hy6.w0(tg6Var.z()) && hy6.w0(tg6Var.B())) {
                            BigDecimal bigDecimal5 = new BigDecimal(tg6Var.z());
                            bigDecimal4 = new BigDecimal(tg6Var.B());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        }
                    } else if (hy6.w0(tg6Var.x())) {
                        bigDecimal2 = new BigDecimal(tg6Var.x());
                        bigDecimal3 = null;
                        bigDecimal4 = null;
                    }
                    if (D != 5 ? bigDecimal2 != null : bigDecimal3 != null) {
                        int i = D - 1;
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (i == 4 && bigDecimal3 != null) {
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    if (d != 0.0d) {
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0);
                                    }
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                            }
                        } else if (bigDecimal2 != null) {
                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03c9 A[EDGE_INSN: B:160:0x03c9->B:52:0x03c9 BREAK  A[LOOP:3: B:132:0x0246->B:157:0x0246], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x03da A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x03d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.lang.Long r22, java.lang.Long r23, defpackage.an6 r24, long r25, defpackage.kx5 r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 1085
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yn5.a(java.lang.Long, java.lang.Long, an6, long, kx5, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0179 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean b(java.lang.Long r16, java.lang.Long r17, defpackage.gq6 r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yn5.b(java.lang.Long, java.lang.Long, gq6, boolean):boolean");
    }
}
