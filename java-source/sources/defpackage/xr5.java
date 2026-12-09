package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xr5 {
    public final lt5 a = new lt5();
    public boolean b;

    static {
        new xr5(0);
    }

    public xr5(int i) {
        a();
        a();
    }

    public static void b(ur5 ur5Var, wt5 wt5Var, int i, Object obj) {
        if (wt5Var == wt5.r) {
            ur5Var.p(i, 3);
            ((ds5) ((br5) obj)).f(ur5Var);
            ur5Var.p(i, 4);
            return;
        }
        ur5Var.p(i, wt5Var.p);
        xt5 xt5Var = xt5.o;
        switch (wt5Var.ordinal()) {
            case u42.s /* 0 */:
                ur5Var.P(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                ur5Var.N(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ur5Var.O(((Long) obj).longValue());
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ur5Var.O(((Long) obj).longValue());
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ur5Var.L(((Integer) obj).intValue());
                break;
            case 5:
                ur5Var.P(((Long) obj).longValue());
                break;
            case 6:
                ur5Var.N(((Integer) obj).intValue());
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ur5Var.K(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                if (!(obj instanceof ir5)) {
                    ur5Var.Q((String) obj);
                    break;
                } else {
                    ur5Var.H((ir5) obj);
                    break;
                }
            case 9:
                ((ds5) ((br5) obj)).f(ur5Var);
                break;
            case 10:
                ur5Var.J((br5) obj);
                break;
            case 11:
                if (!(obj instanceof ir5)) {
                    byte[] bArr = (byte[]) obj;
                    ur5Var.I(bArr.length, bArr);
                    break;
                } else {
                    ur5Var.H((ir5) obj);
                    break;
                }
            case w17.c /* 12 */:
                ur5Var.M(((Integer) obj).intValue());
                break;
            case 13:
                if (!(obj instanceof fs5)) {
                    ur5Var.L(((Integer) obj).intValue());
                    break;
                } else {
                    ur5Var.L(((fs5) obj).zza());
                    break;
                }
            case 14:
                ur5Var.N(((Integer) obj).intValue());
                break;
            case ho4.e /* 15 */:
                ur5Var.P(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                ur5Var.M((intValue >> 31) ^ (intValue + intValue));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                ur5Var.O((longValue >> 63) ^ (longValue + longValue));
                break;
        }
    }

    public static int c(wt5 wt5Var, int i, Object obj) {
        int numberOfLeadingZeros;
        int b;
        int d;
        int d2;
        int d3 = ge.d(i << 3, 9, 352) >>> 6;
        if (wt5Var == wt5.r) {
            d3 += d3;
        }
        xt5 xt5Var = xt5.o;
        Object obj2 = null;
        int i2 = 4;
        switch (wt5Var.ordinal()) {
            case u42.s /* 0 */:
                ((Double) obj).getClass();
                i2 = 8;
                return i2 + d3;
            case 1:
                ((Float) obj).getClass();
                return i2 + d3;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                numberOfLeadingZeros = Long.numberOfLeadingZeros(((Long) obj).longValue());
                d2 = 640 - (numberOfLeadingZeros * 9);
                i2 = d2 >>> 6;
                return i2 + d3;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                numberOfLeadingZeros = Long.numberOfLeadingZeros(((Long) obj).longValue());
                d2 = 640 - (numberOfLeadingZeros * 9);
                i2 = d2 >>> 6;
                return i2 + d3;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                numberOfLeadingZeros = Long.numberOfLeadingZeros(((Integer) obj).intValue());
                d2 = 640 - (numberOfLeadingZeros * 9);
                i2 = d2 >>> 6;
                return i2 + d3;
            case 5:
                ((Long) obj).getClass();
                i2 = 8;
                return i2 + d3;
            case 6:
                ((Integer) obj).getClass();
                return i2 + d3;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Boolean) obj).getClass();
                i2 = 1;
                return i2 + d3;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                if (obj instanceof ir5) {
                    b = ((ir5) obj).d();
                    d = ge.d(b, 9, 352);
                } else {
                    b = vt5.b((String) obj);
                    d = ge.d(b, 9, 352);
                }
                i2 = (d >>> 6) + b;
                return i2 + d3;
            case 9:
                i2 = ((ds5) ((br5) obj)).c(null);
                return i2 + d3;
            case 10:
                if (obj instanceof ps5) {
                    obj2.getClass();
                    throw null;
                }
                b = ((ds5) ((br5) obj)).c(null);
                d = ge.d(b, 9, 352);
                i2 = (d >>> 6) + b;
                return i2 + d3;
            case 11:
                if (obj instanceof ir5) {
                    b = ((ir5) obj).d();
                    d = ge.d(b, 9, 352);
                } else {
                    b = ((byte[]) obj).length;
                    d = ge.d(b, 9, 352);
                }
                i2 = (d >>> 6) + b;
                return i2 + d3;
            case w17.c /* 12 */:
                i2 = (352 - (Integer.numberOfLeadingZeros(((Integer) obj).intValue()) * 9)) >>> 6;
                return i2 + d3;
            case 13:
                numberOfLeadingZeros = obj instanceof fs5 ? Long.numberOfLeadingZeros(((fs5) obj).zza()) : Long.numberOfLeadingZeros(((Integer) obj).intValue());
                d2 = 640 - (numberOfLeadingZeros * 9);
                i2 = d2 >>> 6;
                return i2 + d3;
            case 14:
                ((Integer) obj).getClass();
                return i2 + d3;
            case ho4.e /* 15 */:
                ((Long) obj).getClass();
                i2 = 8;
                return i2 + d3;
            case 16:
                int intValue = ((Integer) obj).intValue();
                d2 = ge.d((intValue >> 31) ^ (intValue + intValue), 9, 352);
                i2 = d2 >>> 6;
                return i2 + d3;
            case 17:
                long longValue = ((Long) obj).longValue();
                numberOfLeadingZeros = Long.numberOfLeadingZeros((longValue >> 63) ^ (longValue + longValue));
                d2 = 640 - (numberOfLeadingZeros * 9);
                i2 = d2 >>> 6;
                return i2 + d3;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public final void a() {
        if (this.b) {
            return;
        }
        lt5 lt5Var = this.a;
        lt5Var.getClass();
        int i = lt5Var.p;
        if (i > 0) {
            lt5Var.a();
            throw null;
        }
        if (!lt5Var.q) {
            Object[] objArr = lt5Var.o;
            if (objArr != null && i > 0) {
                throw ge.g(objArr[0]);
            }
            lt5Var.q = true;
        }
        this.b = true;
    }

    public final Object clone() {
        xr5 xr5Var = new xr5();
        lt5 lt5Var = this.a;
        lt5Var.getClass();
        if (lt5Var.p <= 0) {
            return xr5Var;
        }
        lt5Var.a();
        throw null;
    }

    public final boolean equals(Object obj) {
        Object value;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xr5)) {
            return false;
        }
        lt5 lt5Var = ((xr5) obj).a;
        lt5 lt5Var2 = this.a;
        lt5Var2.getClass();
        int i = lt5Var2.p;
        lt5Var.getClass();
        if (i != lt5Var.p || !lt5Var2.keySet().equals(lt5Var.keySet())) {
            return false;
        }
        Iterator it = ((sp) lt5Var2.entrySet()).iterator();
        do {
            cq5 cq5Var = (cq5) it;
            if (!cq5Var.hasNext()) {
                return true;
            }
            Map.Entry entry = (Map.Entry) cq5Var.next();
            Object key = entry.getKey();
            value = entry.getValue();
            lt5Var.get(key);
        } while (value == null);
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public xr5() {
    }
}
