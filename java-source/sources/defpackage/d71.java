package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class d71 {
    public final ii4 a = ii4.f();
    public boolean b;

    static {
        new d71(0);
    }

    public d71(int i) {
        b();
        b();
    }

    public static int a(jg5 jg5Var, int i, Object obj) {
        int size;
        int H;
        int F = t70.F(i);
        if (jg5Var == jg5.r) {
            F *= 2;
        }
        int i2 = 4;
        switch (jg5Var.ordinal()) {
            case u42.s /* 0 */:
                ((Double) obj).getClass();
                i2 = 8;
                return i2 + F;
            case 1:
                ((Float) obj).getClass();
                return i2 + F;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                i2 = t70.J(((Long) obj).longValue());
                return i2 + F;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                i2 = t70.J(((Long) obj).longValue());
                return i2 + F;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                i2 = t70.J(((Integer) obj).intValue());
                return i2 + F;
            case 5:
                ((Long) obj).getClass();
                i2 = 8;
                return i2 + F;
            case 6:
                ((Integer) obj).getClass();
                return i2 + F;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Boolean) obj).getClass();
                i2 = 1;
                return i2 + F;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                if (!(obj instanceof i20)) {
                    i2 = t70.E((String) obj);
                    return i2 + F;
                }
                size = ((i20) obj).size();
                H = t70.H(size);
                i2 = H + size;
                return i2 + F;
            case 9:
                i2 = ((uh1) ((p0) obj)).a(null);
                return i2 + F;
            case 10:
                size = ((uh1) ((p0) obj)).a(null);
                H = t70.H(size);
                i2 = H + size;
                return i2 + F;
            case 11:
                if (obj instanceof i20) {
                    size = ((i20) obj).size();
                    H = t70.H(size);
                } else {
                    size = ((byte[]) obj).length;
                    H = t70.H(size);
                }
                i2 = H + size;
                return i2 + F;
            case w17.c /* 12 */:
                i2 = t70.H(((Integer) obj).intValue());
                return i2 + F;
            case 13:
                i2 = t70.J(((Integer) obj).intValue());
                return i2 + F;
            case 14:
                ((Integer) obj).getClass();
                return i2 + F;
            case ho4.e /* 15 */:
                ((Long) obj).getClass();
                i2 = 8;
                return i2 + F;
            case 16:
                i2 = t70.A(((Integer) obj).intValue());
                return i2 + F;
            case 17:
                i2 = t70.C(((Long) obj).longValue());
                return i2 + F;
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static void c(t70 t70Var, jg5 jg5Var, int i, Object obj) {
        if (jg5Var == jg5.r) {
            t70Var.c0(i, 3);
            ((p0) obj).b(t70Var);
            t70Var.c0(i, 4);
        }
        t70Var.c0(i, jg5Var.p);
        switch (jg5Var.ordinal()) {
            case u42.s /* 0 */:
                t70Var.W(Double.doubleToRawLongBits(((Double) obj).doubleValue()));
                break;
            case 1:
                t70Var.U(Float.floatToRawIntBits(((Float) obj).floatValue()));
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                t70Var.g0(((Long) obj).longValue());
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                t70Var.g0(((Long) obj).longValue());
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                t70Var.Y(((Integer) obj).intValue());
                break;
            case 5:
                t70Var.W(((Long) obj).longValue());
                break;
            case 6:
                t70Var.U(((Integer) obj).intValue());
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                t70Var.O(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                if (!(obj instanceof i20)) {
                    t70Var.b0((String) obj);
                    break;
                } else {
                    t70Var.S((i20) obj);
                    break;
                }
            case 9:
                ((p0) obj).b(t70Var);
                break;
            case 10:
                p0 p0Var = (p0) obj;
                t70Var.e0(((uh1) p0Var).a(null));
                p0Var.b(t70Var);
                break;
            case 11:
                if (!(obj instanceof i20)) {
                    byte[] bArr = (byte[]) obj;
                    int length = bArr.length;
                    t70Var.e0(length);
                    t70Var.P(bArr, 0, length);
                    break;
                } else {
                    t70Var.S((i20) obj);
                    break;
                }
            case w17.c /* 12 */:
                t70Var.e0(((Integer) obj).intValue());
                break;
            case 13:
                t70Var.Y(((Integer) obj).intValue());
                break;
            case 14:
                t70Var.U(((Integer) obj).intValue());
                break;
            case ho4.e /* 15 */:
                t70Var.W(((Long) obj).longValue());
                break;
            case 16:
                int intValue = ((Integer) obj).intValue();
                t70Var.e0((intValue >> 31) ^ (intValue << 1));
                break;
            case 17:
                long longValue = ((Long) obj).longValue();
                t70Var.g0((longValue >> 63) ^ (longValue << 1));
                break;
        }
    }

    public final void b() {
        if (this.b) {
            return;
        }
        ii4 ii4Var = this.a;
        int size = ii4Var.o.size();
        for (int i = 0; i < size; i++) {
            Map.Entry c = ii4Var.c(i);
            if (c.getValue() instanceof uh1) {
                uh1 uh1Var = (uh1) c.getValue();
                uh1Var.getClass();
                rw3 rw3Var = rw3.c;
                rw3Var.getClass();
                rw3Var.a(uh1Var.getClass()).d(uh1Var);
                uh1Var.h();
            }
        }
        if (!ii4Var.q) {
            if (ii4Var.o.size() > 0) {
                ii4Var.c(0).getKey().getClass();
                kp.x();
                return;
            } else {
                Iterator it = ii4Var.d().iterator();
                if (it.hasNext()) {
                    ((Map.Entry) it.next()).getKey().getClass();
                    kp.x();
                    return;
                }
            }
        }
        if (!ii4Var.q) {
            ii4Var.p = ii4Var.p.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(ii4Var.p);
            ii4Var.s = ii4Var.s.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(ii4Var.s);
            ii4Var.q = true;
        }
        this.b = true;
    }

    public final Object clone() {
        d71 d71Var = new d71();
        ii4 ii4Var = this.a;
        if (ii4Var.o.size() > 0) {
            Map.Entry c = ii4Var.c(0);
            if (c.getKey() != null) {
                kp.x();
                return null;
            }
            c.getValue();
            throw null;
        }
        Iterator it = ii4Var.d().iterator();
        if (!it.hasNext()) {
            return d71Var;
        }
        Map.Entry entry = (Map.Entry) it.next();
        if (entry.getKey() != null) {
            kp.x();
            return null;
        }
        entry.getValue();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d71) {
            return this.a.equals(((d71) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public d71() {
    }
}
