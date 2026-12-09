package defpackage;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dt5 implements jt5 {
    public static final int[] j = new int[0];
    public static final Unsafe k = tt5.g();
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final br5 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;

    public dt5(int[] iArr, Object[] objArr, int i, int i2, br5 br5Var, int[] iArr2, int i3, int i4, t57 t57Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = br5Var instanceof ds5;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.e = br5Var;
    }

    public static boolean k(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof ds5) {
            return ((ds5) obj).g();
        }
        return true;
    }

    public static void l(Object obj) {
        if (k(obj)) {
            return;
        }
        kp.q("Mutating immutable message: ".concat(String.valueOf(obj)));
    }

    public static int m(long j2, Object obj) {
        return ((Integer) tt5.e(j2, obj)).intValue();
    }

    public static long n(long j2, Object obj) {
        return ((Long) tt5.e(j2, obj)).longValue();
    }

    public static final int v(byte[] bArr, int i, int i2, wt5 wt5Var, Class cls, xm0 xm0Var) {
        wt5 wt5Var2 = wt5.q;
        switch (wt5Var.ordinal()) {
            case u42.s /* 0 */:
                int i3 = i + 8;
                xm0Var.d = Double.valueOf(Double.longBitsToDouble(op6.j(i, bArr)));
                return i3;
            case 1:
                int i4 = i + 4;
                xm0Var.d = Float.valueOf(Float.intBitsToFloat(op6.i(i, bArr)));
                return i4;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                int h = op6.h(bArr, i, xm0Var);
                xm0Var.d = Long.valueOf(xm0Var.a);
                return h;
            case su3.LONG_FIELD_NUMBER /* 4 */:
            case w17.c /* 12 */:
            case 13:
                int e = op6.e(bArr, i, xm0Var);
                xm0Var.d = Integer.valueOf(xm0Var.b);
                return e;
            case 5:
            case ho4.e /* 15 */:
                int i5 = i + 8;
                xm0Var.d = Long.valueOf(op6.j(i, bArr));
                return i5;
            case 6:
            case 14:
                int i6 = i + 4;
                xm0Var.d = Integer.valueOf(op6.i(i, bArr));
                return i6;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                int h2 = op6.h(bArr, i, xm0Var);
                xm0Var.d = Boolean.valueOf(xm0Var.a != 0);
                return h2;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                int g = op6.g(i, bArr.length, xm0Var, bArr);
                int i7 = xm0Var.b;
                if (i7 == 0) {
                    xm0Var.d = "";
                    return g;
                }
                xm0Var.d = vt5.d(bArr, g, i7);
                return g + i7;
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                jt5 a = gt5.b.a(cls);
                ds5 zza = a.zza();
                int l = op6.l(zza, a, bArr, i, i2, xm0Var);
                a.h(zza);
                xm0Var.d = zza;
                return l;
            case 11:
                return op6.k(bArr, i, xm0Var);
            case 16:
                int e2 = op6.e(bArr, i, xm0Var);
                int i8 = xm0Var.b;
                xm0Var.d = Integer.valueOf((-(i8 & 1)) ^ (i8 >>> 1));
                return e2;
            case 17:
                int h3 = op6.h(bArr, i, xm0Var);
                long j2 = xm0Var.a;
                xm0Var.d = Long.valueOf((-(j2 & 1)) ^ (j2 >>> 1));
                return h3;
        }
    }

    public static Field x(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 11 + name.length() + 29 + String.valueOf(arrays).length());
            ru3.y(sb, "Field ", str, " for ", name);
            throw new RuntimeException(ru3.q(sb, " not found. Known fields are ", arrays), e);
        }
    }

    public final jt5 A(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        Object[] objArr = this.b;
        jt5 jt5Var = (jt5) objArr[i3];
        if (jt5Var != null) {
            return jt5Var;
        }
        jt5 a = gt5.b.a((Class) objArr[i3 + 1]);
        objArr[i3] = a;
        return a;
    }

    public final Object B(int i) {
        int i2 = i / 3;
        return this.b[i2 + i2];
    }

    public final wq5 C(int i) {
        int i2 = i / 3;
        return (wq5) this.b[i2 + i2 + 1];
    }

    public final Object D(int i, Object obj) {
        jt5 A = A(i);
        int j2 = j(i) & 1048575;
        if (!q(i, obj)) {
            return A.zza();
        }
        Object object = k.getObject(obj, j2);
        if (k(object)) {
            return object;
        }
        ds5 zza = A.zza();
        if (object != null) {
            A.c(zza, object);
        }
        return zza;
    }

    public final void E(int i, Object obj, Object obj2) {
        k.putObject(obj, j(i) & 1048575, obj2);
        r(i, obj);
    }

    public final Object F(int i, int i2, Object obj) {
        jt5 A = A(i2);
        if (!s(i, i2, obj)) {
            return A.zza();
        }
        Object object = k.getObject(obj, j(i2) & 1048575);
        if (k(object)) {
            return object;
        }
        ds5 zza = A.zza();
        if (object != null) {
            A.c(zza, object);
        }
        return zza;
    }

    public final void G(int i, int i2, Object obj, Object obj2) {
        k.putObject(obj, j(i2) & 1048575, obj2);
        t(i, i2, obj);
    }

    public final Object H(Object obj, int i, Object obj2, Object obj3) {
        wq5 C;
        int i2 = this.a[i];
        Object e = tt5.e(j(i) & 1048575, obj);
        if (e == null || (C = C(i)) == null) {
            return obj2;
        }
        ki0 ki0Var = ((vs5) B(i)).a;
        Iterator it = ((ws5) e).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!C.a(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = y57.z(obj3);
                }
                int b = vs5.b(ki0Var, entry.getKey(), entry.getValue());
                hr5 hr5Var = ir5.p;
                byte[] bArr = new byte[b];
                mr5 mr5Var = new mr5(b, bArr);
                try {
                    vs5.a(mr5Var, ki0Var, entry.getKey(), entry.getValue());
                    mr5Var.k();
                    ((ot5) obj2).d((i2 << 3) | 2, new hr5(bArr));
                    it.remove();
                } catch (IOException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }
        return obj2;
    }

    public final void I(int i, eh1 eh1Var, Object obj) {
        lr5 lr5Var = (lr5) eh1Var.e;
        long j2 = i & 1048575;
        if ((536870912 & i) != 0) {
            eh1Var.s(2);
            tt5.f(j2, obj, lr5Var.w());
        } else if (!this.f) {
            tt5.f(j2, obj, eh1Var.A());
        } else {
            eh1Var.s(2);
            tt5.f(j2, obj, lr5Var.v());
        }
    }

    @Override // defpackage.jt5
    public final void a(Object obj, byte[] bArr, int i, int i2, xm0 xm0Var) {
        w(obj, bArr, i, i2, 0, xm0Var);
    }

    @Override // defpackage.jt5
    public final int b(ds5 ds5Var) {
        int i;
        long doubleToLongBits;
        int i2;
        int floatToIntBits;
        int i3;
        int i4;
        int i5 = 0;
        for (int i6 = 0; i6 < this.a.length; i6 += 3) {
            int j2 = j(i6);
            int i7 = (j2 >>> 20) & 255;
            if (i7 <= 50 || i7 >= 69) {
                long j3 = j2 & 1048575;
                int i8 = 37;
                switch (i7) {
                    case u42.s /* 0 */:
                        i = i5 * 53;
                        doubleToLongBits = Double.doubleToLongBits(tt5.c.y(j3, ds5Var));
                        byte[] bArr = ms5.a;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case 1:
                        i2 = i5 * 53;
                        floatToIntBits = Float.floatToIntBits(tt5.c.s(j3, ds5Var));
                        i5 = i2 + floatToIntBits;
                        break;
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        i = i5 * 53;
                        doubleToLongBits = tt5.c(j3, ds5Var);
                        byte[] bArr2 = ms5.a;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case su3.INTEGER_FIELD_NUMBER /* 3 */:
                        i = i5 * 53;
                        doubleToLongBits = tt5.c(j3, ds5Var);
                        byte[] bArr3 = ms5.a;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case su3.LONG_FIELD_NUMBER /* 4 */:
                        i2 = i5 * 53;
                        floatToIntBits = tt5.a(j3, ds5Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case 5:
                        i = i5 * 53;
                        doubleToLongBits = tt5.c(j3, ds5Var);
                        byte[] bArr4 = ms5.a;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case 6:
                        i2 = i5 * 53;
                        floatToIntBits = tt5.a(j3, ds5Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                        i = i5 * 53;
                        boolean n = tt5.c.n(j3, ds5Var);
                        byte[] bArr5 = ms5.a;
                        i3 = n ? 1231 : 1237;
                        i5 = i + i3;
                        break;
                    case su3.BYTES_FIELD_NUMBER /* 8 */:
                        i2 = i5 * 53;
                        floatToIntBits = ((String) tt5.e(j3, ds5Var)).hashCode();
                        i5 = i2 + floatToIntBits;
                        break;
                    case 9:
                        i4 = i5 * 53;
                        Object e = tt5.e(j3, ds5Var);
                        if (e != null) {
                            i8 = e.hashCode();
                        }
                        i5 = i4 + i8;
                        break;
                    case 10:
                        i2 = i5 * 53;
                        floatToIntBits = tt5.e(j3, ds5Var).hashCode();
                        i5 = i2 + floatToIntBits;
                        break;
                    case 11:
                        i2 = i5 * 53;
                        floatToIntBits = tt5.a(j3, ds5Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case w17.c /* 12 */:
                        i2 = i5 * 53;
                        floatToIntBits = tt5.a(j3, ds5Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case 13:
                        i2 = i5 * 53;
                        floatToIntBits = tt5.a(j3, ds5Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case 14:
                        i = i5 * 53;
                        doubleToLongBits = tt5.c(j3, ds5Var);
                        byte[] bArr6 = ms5.a;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case ho4.e /* 15 */:
                        i2 = i5 * 53;
                        floatToIntBits = tt5.a(j3, ds5Var);
                        i5 = i2 + floatToIntBits;
                        break;
                    case 16:
                        i = i5 * 53;
                        doubleToLongBits = tt5.c(j3, ds5Var);
                        byte[] bArr7 = ms5.a;
                        i3 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i5 = i + i3;
                        break;
                    case 17:
                        i4 = i5 * 53;
                        Object e2 = tt5.e(j3, ds5Var);
                        if (e2 != null) {
                            i8 = e2.hashCode();
                        }
                        i5 = i4 + i8;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case 48:
                    case 49:
                        i2 = i5 * 53;
                        floatToIntBits = tt5.e(j3, ds5Var).hashCode();
                        i5 = i2 + floatToIntBits;
                        break;
                    case 50:
                        i2 = i5 * 53;
                        floatToIntBits = tt5.e(j3, ds5Var).hashCode();
                        i5 = i2 + floatToIntBits;
                        break;
                }
            }
        }
        int i9 = this.i;
        while (true) {
            int[] iArr = this.g;
            if (i9 >= iArr.length) {
                return ds5Var.zzc.hashCode() + (i5 * 53);
            }
            if (!s(0, iArr[i9], ds5Var)) {
                i5 = tt5.e(j(r3) & 1048575, ds5Var).hashCode() + (i5 * 53);
            }
            i9++;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.jt5
    public final void c(Object obj, Object obj2) {
        Object obj3;
        l(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                ii6.d(obj, obj2);
                return;
            }
            int j2 = j(i);
            int i2 = iArr[i];
            long j3 = 1048575 & j2;
            switch ((j2 >>> 20) & 255) {
                case u42.s /* 0 */:
                    if (q(i, obj2)) {
                        ur5 ur5Var = tt5.c;
                        obj3 = obj;
                        ur5Var.B(obj3, j3, ur5Var.y(j3, obj2));
                        r(i, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (q(i, obj2)) {
                        ur5 ur5Var2 = tt5.c;
                        ur5Var2.w(obj, j3, ur5Var2.s(j3, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case su3.FLOAT_FIELD_NUMBER /* 2 */:
                    if (q(i, obj2)) {
                        tt5.d(obj, j3, tt5.c(j3, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case su3.INTEGER_FIELD_NUMBER /* 3 */:
                    if (q(i, obj2)) {
                        tt5.d(obj, j3, tt5.c(j3, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case su3.LONG_FIELD_NUMBER /* 4 */:
                    if (q(i, obj2)) {
                        tt5.b(obj, j3, tt5.a(j3, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (q(i, obj2)) {
                        tt5.d(obj, j3, tt5.c(j3, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (q(i, obj2)) {
                        tt5.b(obj, j3, tt5.a(j3, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (q(i, obj2)) {
                        ur5 ur5Var3 = tt5.c;
                        ur5Var3.q(obj, j3, ur5Var3.n(j3, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case su3.BYTES_FIELD_NUMBER /* 8 */:
                    if (q(i, obj2)) {
                        tt5.f(j3, obj, tt5.e(j3, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    y(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (q(i, obj2)) {
                        tt5.f(j3, obj, tt5.e(j3, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (q(i, obj2)) {
                        tt5.b(obj, j3, tt5.a(j3, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case w17.c /* 12 */:
                    if (q(i, obj2)) {
                        tt5.b(obj, j3, tt5.a(j3, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (q(i, obj2)) {
                        tt5.b(obj, j3, tt5.a(j3, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (q(i, obj2)) {
                        tt5.d(obj, j3, tt5.c(j3, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case ho4.e /* 15 */:
                    if (q(i, obj2)) {
                        tt5.b(obj, j3, tt5.a(j3, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (q(i, obj2)) {
                        tt5.d(obj, j3, tt5.c(j3, obj2));
                        r(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    y(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    os5 os5Var = (os5) tt5.e(j3, obj);
                    os5 os5Var2 = (os5) tt5.e(j3, obj2);
                    int size = os5Var.size();
                    int size2 = os5Var2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((cr5) os5Var).o) {
                            os5Var = os5Var.m(size2 + size);
                        }
                        os5Var.addAll(os5Var2);
                    }
                    if (size > 0) {
                        os5Var2 = os5Var;
                    }
                    tt5.f(j3, obj, os5Var2);
                    obj3 = obj;
                    break;
                case 50:
                    tt5.f(j3, obj, tp6.b(tt5.e(j3, obj), tt5.e(j3, obj2)));
                    obj3 = obj;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (s(i2, i, obj2)) {
                        tt5.f(j3, obj, tt5.e(j3, obj2));
                        t(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    z(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (s(i2, i, obj2)) {
                        tt5.f(j3, obj, tt5.e(j3, obj2));
                        t(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    z(i, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i += 3;
            obj = obj3;
        }
    }

    @Override // defpackage.jt5
    public final boolean d(Object obj) {
        int i;
        int i2;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < this.h) {
            int i6 = this.g[i3];
            int j2 = this.j(i6);
            int[] iArr = this.a;
            int i7 = iArr[i6 + 2];
            int i8 = i7 & 1048575;
            int i9 = 1 << (i7 >>> 20);
            if (i8 != i5) {
                if (i8 != 1048575) {
                    i4 = k.getInt(obj, i8);
                }
                i2 = i4;
                i = i8;
            } else {
                i = i5;
                i2 = i4;
            }
            dt5 dt5Var = this;
            Object obj2 = obj;
            if ((268435456 & j2) == 0 || dt5Var.p(obj2, i6, i, i2, i9)) {
                int i10 = (j2 >>> 20) & 255;
                if (i10 == 9 || i10 == 17) {
                    if (dt5Var.p(obj2, i6, i, i2, i9) && !dt5Var.A(i6).d(tt5.e(j2 & 1048575, obj2))) {
                    }
                    i3++;
                    this = dt5Var;
                    obj = obj2;
                    i5 = i;
                    i4 = i2;
                } else {
                    if (i10 != 27) {
                        if (i10 == 60 || i10 == 68) {
                            if (dt5Var.s(iArr[i6], i6, obj2) && !dt5Var.A(i6).d(tt5.e(j2 & 1048575, obj2))) {
                            }
                            i3++;
                            this = dt5Var;
                            obj = obj2;
                            i5 = i;
                            i4 = i2;
                        } else if (i10 != 49) {
                            if (i10 != 50) {
                                continue;
                            } else {
                                ws5 ws5Var = (ws5) tt5.e(j2 & 1048575, obj2);
                                if (!ws5Var.isEmpty() && ((wt5) ((vs5) dt5Var.B(i6)).a.q).o == xt5.w) {
                                    jt5 jt5Var = null;
                                    for (Object obj3 : ws5Var.values()) {
                                        if (jt5Var == null) {
                                            jt5Var = gt5.b.a(((ds5) obj3).getClass());
                                        }
                                        if (!jt5Var.d(obj3)) {
                                        }
                                    }
                                }
                            }
                            i3++;
                            this = dt5Var;
                            obj = obj2;
                            i5 = i;
                            i4 = i2;
                        }
                    }
                    List list = (List) tt5.e(j2 & 1048575, obj2);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        jt5 A = dt5Var.A(i6);
                        for (int i11 = 0; i11 < list.size(); i11++) {
                            if (A.d(list.get(i11))) {
                            }
                        }
                    }
                    i3++;
                    this = dt5Var;
                    obj = obj2;
                    i5 = i;
                    i4 = i2;
                }
            }
            return false;
        }
        return true;
    }

    @Override // defpackage.jt5
    public final void e(Object obj, eh1 eh1Var, wr5 wr5Var) {
        lr5 lr5Var = (lr5) eh1Var.e;
        int[] iArr = this.g;
        int i = this.i;
        int i2 = this.h;
        wr5Var.getClass();
        l(obj);
        Object obj2 = null;
        while (true) {
            try {
                int z = eh1Var.z();
                int u = (z < this.c || z > this.d) ? -1 : u(z, 0);
                if (u >= 0) {
                    int j2 = j(u);
                    switch ((j2 >>> 20) & 255) {
                        case u42.s /* 0 */:
                            eh1Var.s(1);
                            tt5.c.B(obj, j2 & 1048575, lr5Var.n());
                            r(u, obj);
                        case 1:
                            eh1Var.s(5);
                            tt5.c.w(obj, j2 & 1048575, lr5Var.o());
                            r(u, obj);
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            eh1Var.s(0);
                            tt5.d(obj, j2 & 1048575, lr5Var.q());
                            r(u, obj);
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            eh1Var.s(0);
                            tt5.d(obj, j2 & 1048575, lr5Var.p());
                            r(u, obj);
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            eh1Var.s(0);
                            tt5.b(obj, j2 & 1048575, lr5Var.r());
                            r(u, obj);
                        case 5:
                            eh1Var.s(1);
                            tt5.d(obj, j2 & 1048575, lr5Var.s());
                            r(u, obj);
                        case 6:
                            eh1Var.s(5);
                            tt5.b(obj, j2 & 1048575, lr5Var.t());
                            r(u, obj);
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            eh1Var.s(0);
                            tt5.c.q(obj, j2 & 1048575, lr5Var.u());
                            r(u, obj);
                        case su3.BYTES_FIELD_NUMBER /* 8 */:
                            I(j2, eh1Var, obj);
                            r(u, obj);
                        case 9:
                            br5 br5Var = (br5) D(u, obj);
                            jt5 A = A(u);
                            eh1Var.s(2);
                            eh1Var.t(br5Var, A, wr5Var);
                            E(u, obj, br5Var);
                        case 10:
                            tt5.f(j2 & 1048575, obj, eh1Var.A());
                            r(u, obj);
                        case 11:
                            eh1Var.s(0);
                            tt5.b(obj, j2 & 1048575, lr5Var.z());
                            r(u, obj);
                        case w17.c /* 12 */:
                            eh1Var.s(0);
                            int A2 = lr5Var.A();
                            wq5 C = C(u);
                            if (C != null && !C.a(A2)) {
                                obj2 = ii6.f(z, A2, obj, obj2);
                            }
                            tt5.b(obj, j2 & 1048575, A2);
                            r(u, obj);
                            break;
                        case 13:
                            eh1Var.s(5);
                            tt5.b(obj, j2 & 1048575, lr5Var.B());
                            r(u, obj);
                        case 14:
                            eh1Var.s(1);
                            tt5.d(obj, j2 & 1048575, lr5Var.C());
                            r(u, obj);
                        case ho4.e /* 15 */:
                            eh1Var.s(0);
                            tt5.b(obj, j2 & 1048575, lr5Var.D());
                            r(u, obj);
                        case 16:
                            eh1Var.s(0);
                            tt5.d(obj, j2 & 1048575, lr5Var.E());
                            r(u, obj);
                        case 17:
                            br5 br5Var2 = (br5) D(u, obj);
                            jt5 A3 = A(u);
                            eh1Var.s(3);
                            eh1Var.u(br5Var2, A3, wr5Var);
                            E(u, obj, br5Var2);
                        case 18:
                            eh1Var.B(sp6.b(j2 & 1048575, obj));
                        case 19:
                            eh1Var.C(sp6.b(j2 & 1048575, obj));
                        case 20:
                            eh1Var.c(sp6.b(j2 & 1048575, obj));
                        case 21:
                            eh1Var.D(sp6.b(j2 & 1048575, obj));
                        case 22:
                            eh1Var.d(sp6.b(j2 & 1048575, obj));
                        case 23:
                            eh1Var.e(sp6.b(j2 & 1048575, obj));
                        case 24:
                            eh1Var.f(sp6.b(j2 & 1048575, obj));
                        case 25:
                            eh1Var.g(sp6.b(j2 & 1048575, obj));
                        case 26:
                            if ((536870912 & j2) != 0) {
                                eh1Var.h(sp6.b(j2 & 1048575, obj), true);
                            } else {
                                eh1Var.h(sp6.b(j2 & 1048575, obj), false);
                            }
                        case 27:
                            eh1Var.i(sp6.b(j2 & 1048575, obj), A(u), wr5Var);
                        case 28:
                            eh1Var.k(sp6.b(j2 & 1048575, obj));
                        case 29:
                            eh1Var.l(sp6.b(j2 & 1048575, obj));
                        case 30:
                            os5 b = sp6.b(j2 & 1048575, obj);
                            eh1Var.m(b);
                            obj2 = ii6.e(obj, z, b, C(u), obj2);
                        case 31:
                            eh1Var.n(sp6.b(j2 & 1048575, obj));
                        case 32:
                            eh1Var.o(sp6.b(j2 & 1048575, obj));
                        case 33:
                            eh1Var.p(sp6.b(j2 & 1048575, obj));
                        case 34:
                            eh1Var.q(sp6.b(j2 & 1048575, obj));
                        case 35:
                            eh1Var.B(sp6.b(j2 & 1048575, obj));
                        case 36:
                            eh1Var.C(sp6.b(j2 & 1048575, obj));
                        case 37:
                            eh1Var.c(sp6.b(j2 & 1048575, obj));
                        case 38:
                            eh1Var.D(sp6.b(j2 & 1048575, obj));
                        case 39:
                            eh1Var.d(sp6.b(j2 & 1048575, obj));
                        case 40:
                            eh1Var.e(sp6.b(j2 & 1048575, obj));
                        case 41:
                            eh1Var.f(sp6.b(j2 & 1048575, obj));
                        case 42:
                            eh1Var.g(sp6.b(j2 & 1048575, obj));
                        case 43:
                            eh1Var.l(sp6.b(j2 & 1048575, obj));
                        case 44:
                            os5 b2 = sp6.b(j2 & 1048575, obj);
                            eh1Var.m(b2);
                            obj2 = ii6.e(obj, z, b2, C(u), obj2);
                        case 45:
                            eh1Var.n(sp6.b(j2 & 1048575, obj));
                        case 46:
                            eh1Var.o(sp6.b(j2 & 1048575, obj));
                        case 47:
                            eh1Var.p(sp6.b(j2 & 1048575, obj));
                        case 48:
                            eh1Var.q(sp6.b(j2 & 1048575, obj));
                        case 49:
                            eh1Var.j(sp6.b(j2 & 1048575, obj), A(u), wr5Var);
                        case 50:
                            Object B = B(u);
                            long j3 = j(u) & 1048575;
                            Object e = tt5.e(j3, obj);
                            if (e == null) {
                                e = ws5.p.a();
                                tt5.f(j3, obj, e);
                            } else if (!((ws5) e).o) {
                                Object a = ws5.p.a();
                                tp6.b(a, e);
                                tt5.f(j3, obj, a);
                                e = a;
                            }
                            eh1Var.r((ws5) e, ((vs5) B).a, wr5Var);
                        case 51:
                            eh1Var.s(1);
                            tt5.f(j2 & 1048575, obj, Double.valueOf(lr5Var.n()));
                            t(z, u, obj);
                        case 52:
                            eh1Var.s(5);
                            tt5.f(j2 & 1048575, obj, Float.valueOf(lr5Var.o()));
                            t(z, u, obj);
                        case 53:
                            eh1Var.s(0);
                            tt5.f(j2 & 1048575, obj, Long.valueOf(lr5Var.q()));
                            t(z, u, obj);
                        case 54:
                            eh1Var.s(0);
                            tt5.f(j2 & 1048575, obj, Long.valueOf(lr5Var.p()));
                            t(z, u, obj);
                        case 55:
                            eh1Var.s(0);
                            tt5.f(j2 & 1048575, obj, Integer.valueOf(lr5Var.r()));
                            t(z, u, obj);
                        case 56:
                            eh1Var.s(1);
                            tt5.f(j2 & 1048575, obj, Long.valueOf(lr5Var.s()));
                            t(z, u, obj);
                        case 57:
                            eh1Var.s(5);
                            tt5.f(j2 & 1048575, obj, Integer.valueOf(lr5Var.t()));
                            t(z, u, obj);
                        case 58:
                            eh1Var.s(0);
                            tt5.f(j2 & 1048575, obj, Boolean.valueOf(lr5Var.u()));
                            t(z, u, obj);
                        case 59:
                            I(j2, eh1Var, obj);
                            t(z, u, obj);
                        case 60:
                            br5 br5Var3 = (br5) F(z, u, obj);
                            jt5 A4 = A(u);
                            eh1Var.s(2);
                            eh1Var.t(br5Var3, A4, wr5Var);
                            G(z, u, obj, br5Var3);
                        case 61:
                            tt5.f(j2 & 1048575, obj, eh1Var.A());
                            t(z, u, obj);
                        case 62:
                            eh1Var.s(0);
                            tt5.f(j2 & 1048575, obj, Integer.valueOf(lr5Var.z()));
                            t(z, u, obj);
                        case 63:
                            eh1Var.s(0);
                            int A5 = lr5Var.A();
                            wq5 C2 = C(u);
                            if (C2 != null && !C2.a(A5)) {
                                obj2 = ii6.f(z, A5, obj, obj2);
                            }
                            tt5.f(j2 & 1048575, obj, Integer.valueOf(A5));
                            t(z, u, obj);
                            break;
                        case 64:
                            eh1Var.s(5);
                            tt5.f(j2 & 1048575, obj, Integer.valueOf(lr5Var.B()));
                            t(z, u, obj);
                        case 65:
                            eh1Var.s(1);
                            tt5.f(j2 & 1048575, obj, Long.valueOf(lr5Var.C()));
                            t(z, u, obj);
                        case 66:
                            eh1Var.s(0);
                            tt5.f(j2 & 1048575, obj, Integer.valueOf(lr5Var.D()));
                            t(z, u, obj);
                        case 67:
                            eh1Var.s(0);
                            tt5.f(j2 & 1048575, obj, Long.valueOf(lr5Var.E()));
                            t(z, u, obj);
                        case 68:
                            br5 br5Var4 = (br5) F(z, u, obj);
                            jt5 A6 = A(u);
                            eh1Var.s(3);
                            eh1Var.u(br5Var4, A6, wr5Var);
                            G(z, u, obj, br5Var4);
                        default:
                            if (obj2 == null) {
                                try {
                                    obj2 = y57.z(obj);
                                } catch (qs5 unused) {
                                    if (obj2 == null) {
                                        obj2 = y57.z(obj);
                                    }
                                    if (!y57.y(0, eh1Var, obj2)) {
                                        while (i2 < i) {
                                            obj2 = H(obj, iArr[i2], obj2, obj);
                                            i2++;
                                        }
                                        break;
                                    }
                                }
                            }
                            if (!y57.y(0, eh1Var, obj2)) {
                                while (i2 < i) {
                                    obj2 = H(obj, iArr[i2], obj2, obj);
                                    i2++;
                                }
                                break;
                            }
                    }
                } else if (z == Integer.MAX_VALUE) {
                    while (i2 < i) {
                        obj2 = H(obj, iArr[i2], obj2, obj);
                        i2++;
                    }
                } else {
                    if (obj2 == null) {
                        obj2 = y57.z(obj);
                    }
                    if (!y57.y(0, eh1Var, obj2)) {
                        while (i2 < i) {
                            obj2 = H(obj, iArr[i2], obj2, obj);
                            i2++;
                        }
                    }
                }
            } catch (Throwable th) {
                while (i2 < i) {
                    obj2 = H(obj, iArr[i2], obj2, obj);
                    i2++;
                }
                if (obj2 != null) {
                    ((ds5) obj).zzc = (ot5) obj2;
                }
                throw th;
            }
        }
        if (obj2 != null) {
            ((ds5) obj).zzc = (ot5) obj2;
        }
    }

    @Override // defpackage.jt5
    public final void f(Object obj, k44 k44Var) {
        int[] iArr;
        int i;
        dt5 dt5Var = this;
        ur5 ur5Var = (ur5) k44Var.o;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int[] iArr2 = dt5Var.a;
            if (i4 >= iArr2.length) {
                ((ds5) obj).zzc.b(k44Var);
                return;
            }
            int j2 = dt5Var.j(i4);
            int i6 = iArr2[i4];
            int i7 = (j2 >>> 20) & 255;
            Unsafe unsafe = k;
            if (i7 <= 17) {
                int i8 = iArr2[i4 + 2];
                int i9 = i8 & i2;
                if (i9 != i3) {
                    i5 = i9 == i2 ? 0 : unsafe.getInt(obj, i9);
                    i3 = i9;
                }
                iArr = iArr2;
                i = 1 << (i8 >>> 20);
            } else {
                iArr = iArr2;
                i = 0;
            }
            long j3 = j2 & i2;
            switch (i7) {
                case u42.s /* 0 */:
                    if (!dt5Var.p(obj, i4, i3, i5, i)) {
                        break;
                    } else {
                        ur5Var.C(i6, Double.doubleToRawLongBits(tt5.c.y(j3, obj)));
                        continue;
                    }
                case 1:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        ur5Var.z(i6, Float.floatToRawIntBits(tt5.c.s(j3, obj)));
                        break;
                    } else {
                        continue;
                    }
                case su3.FLOAT_FIELD_NUMBER /* 2 */:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        ur5Var.A(i6, unsafe.getLong(obj, j3));
                        break;
                    } else {
                        continue;
                    }
                case su3.INTEGER_FIELD_NUMBER /* 3 */:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        ur5Var.A(i6, unsafe.getLong(obj, j3));
                        break;
                    } else {
                        continue;
                    }
                case su3.LONG_FIELD_NUMBER /* 4 */:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        ur5Var.t(i6, unsafe.getInt(obj, j3));
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        ur5Var.C(i6, unsafe.getLong(obj, j3));
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        ur5Var.z(i6, unsafe.getInt(obj, j3));
                        break;
                    } else {
                        continue;
                    }
                case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        ur5Var.D(i6, tt5.c.n(j3, obj));
                        break;
                    } else {
                        continue;
                    }
                case su3.BYTES_FIELD_NUMBER /* 8 */:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        Object object = unsafe.getObject(obj, j3);
                        if (object instanceof String) {
                            ur5Var.E(i6, (String) object);
                            break;
                        } else {
                            ur5Var.F(i6, (ir5) object);
                            break;
                        }
                    } else {
                        continue;
                    }
                case 9:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        k44Var.k0(i6, unsafe.getObject(obj, j3), dt5Var.A(i4));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        ur5Var.F(i6, (ir5) unsafe.getObject(obj, j3));
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        ur5Var.v(i6, unsafe.getInt(obj, j3));
                        break;
                    } else {
                        continue;
                    }
                case w17.c /* 12 */:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        ur5Var.t(i6, unsafe.getInt(obj, j3));
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        ur5Var.z(i6, unsafe.getInt(obj, j3));
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        ur5Var.C(i6, unsafe.getLong(obj, j3));
                        break;
                    } else {
                        continue;
                    }
                case ho4.e /* 15 */:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        int i10 = unsafe.getInt(obj, j3);
                        ur5Var.v(i6, (i10 >> 31) ^ (i10 + i10));
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        long j4 = unsafe.getLong(obj, j3);
                        ur5Var.A(i6, (j4 >> 63) ^ (j4 + j4));
                        break;
                    } else {
                        continue;
                    }
                case 17:
                    if (dt5Var.p(obj, i4, i3, i5, i)) {
                        Object object2 = unsafe.getObject(obj, j3);
                        ur5Var.p(i6, 3);
                        dt5Var.A(i4).f((br5) object2, k44Var);
                        ur5Var.p(i6, 4);
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    ii6.g(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, false);
                    continue;
                case 19:
                    ii6.h(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, false);
                    continue;
                case 20:
                    ii6.i(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, false);
                    continue;
                case 21:
                    ii6.j(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, false);
                    continue;
                case 22:
                    ii6.n(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, false);
                    continue;
                case 23:
                    ii6.l(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, false);
                    continue;
                case 24:
                    ii6.q(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, false);
                    continue;
                case 25:
                    ii6.t(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, false);
                    continue;
                case 26:
                    int i11 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j3);
                    if (list != null && !list.isEmpty()) {
                        if (list instanceof ts5) {
                            ts5 ts5Var = (ts5) list;
                            for (int i12 = 0; i12 < list.size(); i12++) {
                                Object a = ts5Var.a();
                                if (a instanceof String) {
                                    ur5Var.E(i11, (String) a);
                                } else {
                                    ur5Var.F(i11, (ir5) a);
                                }
                            }
                            break;
                        } else {
                            for (int i13 = 0; i13 < list.size(); i13++) {
                                ur5Var.E(i11, (String) list.get(i13));
                            }
                            break;
                        }
                    }
                    break;
                case 27:
                    int i14 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j3);
                    jt5 A = dt5Var.A(i4);
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i15 = 0; i15 < list2.size(); i15++) {
                            k44Var.k0(i14, list2.get(i15), A);
                        }
                        break;
                    }
                    break;
                case 28:
                    int i16 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j3);
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i17 = 0; i17 < list3.size(); i17++) {
                            ur5Var.F(i16, (ir5) list3.get(i17));
                        }
                        break;
                    }
                    break;
                case 29:
                    ii6.o(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, false);
                    continue;
                case 30:
                    ii6.s(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, false);
                    continue;
                case 31:
                    ii6.r(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, false);
                    continue;
                case 32:
                    ii6.m(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, false);
                    continue;
                case 33:
                    ii6.p(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, false);
                    continue;
                case 34:
                    ii6.k(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, false);
                    continue;
                case 35:
                    ii6.g(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, true);
                    break;
                case 36:
                    ii6.h(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, true);
                    break;
                case 37:
                    ii6.i(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, true);
                    break;
                case 38:
                    ii6.j(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, true);
                    break;
                case 39:
                    ii6.n(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, true);
                    break;
                case 40:
                    ii6.l(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, true);
                    break;
                case 41:
                    ii6.q(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, true);
                    break;
                case 42:
                    ii6.t(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, true);
                    break;
                case 43:
                    ii6.o(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, true);
                    break;
                case 44:
                    ii6.s(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, true);
                    break;
                case 45:
                    ii6.r(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, true);
                    break;
                case 46:
                    ii6.m(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, true);
                    break;
                case 47:
                    ii6.p(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, true);
                    break;
                case 48:
                    ii6.k(iArr[i4], (List) unsafe.getObject(obj, j3), k44Var, true);
                    break;
                case 49:
                    int i18 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j3);
                    jt5 A2 = dt5Var.A(i4);
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i19 = 0; i19 < list4.size(); i19++) {
                            br5 br5Var = (br5) list4.get(i19);
                            ur5Var.p(i18, 3);
                            A2.f(br5Var, k44Var);
                            ur5Var.p(i18, 4);
                        }
                        break;
                    }
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj, j3);
                    if (object3 != null) {
                        ki0 ki0Var = ((vs5) dt5Var.B(i4)).a;
                        for (Map.Entry entry : ((ws5) object3).entrySet()) {
                            ur5Var.p(i6, 2);
                            ur5Var.M(vs5.b(ki0Var, entry.getKey(), entry.getValue()));
                            vs5.a(ur5Var, ki0Var, entry.getKey(), entry.getValue());
                        }
                        break;
                    }
                    break;
                case 51:
                    if (dt5Var.s(i6, i4, obj)) {
                        ur5Var.C(i6, Double.doubleToRawLongBits(((Double) tt5.e(j3, obj)).doubleValue()));
                        break;
                    }
                    break;
                case 52:
                    if (dt5Var.s(i6, i4, obj)) {
                        ur5Var.z(i6, Float.floatToRawIntBits(((Float) tt5.e(j3, obj)).floatValue()));
                        break;
                    }
                    break;
                case 53:
                    if (dt5Var.s(i6, i4, obj)) {
                        ur5Var.A(i6, n(j3, obj));
                        break;
                    }
                    break;
                case 54:
                    if (dt5Var.s(i6, i4, obj)) {
                        ur5Var.A(i6, n(j3, obj));
                        break;
                    }
                    break;
                case 55:
                    if (dt5Var.s(i6, i4, obj)) {
                        ur5Var.t(i6, m(j3, obj));
                        break;
                    }
                    break;
                case 56:
                    if (dt5Var.s(i6, i4, obj)) {
                        ur5Var.C(i6, n(j3, obj));
                        break;
                    }
                    break;
                case 57:
                    if (dt5Var.s(i6, i4, obj)) {
                        ur5Var.z(i6, m(j3, obj));
                        break;
                    }
                    break;
                case 58:
                    if (dt5Var.s(i6, i4, obj)) {
                        ur5Var.D(i6, ((Boolean) tt5.e(j3, obj)).booleanValue());
                        break;
                    }
                    break;
                case 59:
                    if (dt5Var.s(i6, i4, obj)) {
                        Object object4 = unsafe.getObject(obj, j3);
                        if (object4 instanceof String) {
                            ur5Var.E(i6, (String) object4);
                            break;
                        } else {
                            ur5Var.F(i6, (ir5) object4);
                            break;
                        }
                    }
                    break;
                case 60:
                    if (dt5Var.s(i6, i4, obj)) {
                        k44Var.k0(i6, unsafe.getObject(obj, j3), dt5Var.A(i4));
                        break;
                    }
                    break;
                case 61:
                    if (dt5Var.s(i6, i4, obj)) {
                        ur5Var.F(i6, (ir5) unsafe.getObject(obj, j3));
                        break;
                    }
                    break;
                case 62:
                    if (dt5Var.s(i6, i4, obj)) {
                        ur5Var.v(i6, m(j3, obj));
                        break;
                    }
                    break;
                case 63:
                    if (dt5Var.s(i6, i4, obj)) {
                        ur5Var.t(i6, m(j3, obj));
                        break;
                    }
                    break;
                case 64:
                    if (dt5Var.s(i6, i4, obj)) {
                        ur5Var.z(i6, m(j3, obj));
                        break;
                    }
                    break;
                case 65:
                    if (dt5Var.s(i6, i4, obj)) {
                        ur5Var.C(i6, n(j3, obj));
                        break;
                    }
                    break;
                case 66:
                    if (dt5Var.s(i6, i4, obj)) {
                        int m = m(j3, obj);
                        ur5Var.v(i6, (m >> 31) ^ (m + m));
                        break;
                    }
                    break;
                case 67:
                    if (dt5Var.s(i6, i4, obj)) {
                        long n = n(j3, obj);
                        ur5Var.A(i6, (n >> 63) ^ (n + n));
                        break;
                    }
                    break;
                case 68:
                    if (dt5Var.s(i6, i4, obj)) {
                        Object object5 = unsafe.getObject(obj, j3);
                        ur5Var.p(i6, 3);
                        dt5Var.A(i4).f((br5) object5, k44Var);
                        ur5Var.p(i6, 4);
                        break;
                    }
                    break;
            }
            i4 += 3;
            i2 = 1048575;
            dt5Var = this;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x01d1, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d1 A[SYNTHETIC] */
    @Override // defpackage.jt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(defpackage.ds5 r9, defpackage.ds5 r10) {
        /*
            Method dump skipped, instructions count: 682
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dt5.g(ds5, ds5):boolean");
    }

    @Override // defpackage.jt5
    public final void h(Object obj) {
        if (!k(obj)) {
            return;
        }
        if (obj instanceof ds5) {
            ds5 ds5Var = (ds5) obj;
            ds5Var.l(Integer.MAX_VALUE);
            ds5Var.zza = 0;
            ds5Var.h();
        }
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                ot5 ot5Var = ((ds5) obj).zzc;
                if (ot5Var.e) {
                    ot5Var.e = false;
                    return;
                }
                return;
            }
            int j2 = j(i);
            int i2 = 1048575 & j2;
            int i3 = (j2 >>> 20) & 255;
            long j3 = i2;
            Unsafe unsafe = k;
            if (i3 != 9) {
                if (i3 != 60 && i3 != 68) {
                    switch (i3) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                            cr5 cr5Var = (cr5) ((os5) tt5.e(j3, obj));
                            if (!cr5Var.o) {
                                break;
                            } else {
                                cr5Var.o = false;
                                break;
                            }
                        case 50:
                            Object object = unsafe.getObject(obj, j3);
                            if (object == null) {
                                break;
                            } else {
                                ((ws5) object).o = false;
                                unsafe.putObject(obj, j3, object);
                                break;
                            }
                    }
                } else if (s(iArr[i], i, obj)) {
                    A(i).h(unsafe.getObject(obj, j3));
                }
                i += 3;
            }
            if (q(i, obj)) {
                A(i).h(unsafe.getObject(obj, j3));
            }
            i += 3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:265:0x0603, code lost:
    
        if (r0.p(r1, r2, r3, r4, r5) != false) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0605, code lost:
    
        r0 = (defpackage.ge.d(r11 << 3, 9, 352) >>> 6) + 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x0618, code lost:
    
        if (r0.p(r1, r2, r3, r4, r5) != false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x061a, code lost:
    
        r0 = (defpackage.ge.d(r11 << 3, 9, 352) >>> 6) + 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:301:0x06d0, code lost:
    
        if (r0.p(r1, r2, r3, r4, r5) != false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x06d8, code lost:
    
        if (r0.p(r1, r2, r3, r4, r5) != false) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x0726, code lost:
    
        if (r0.p(r1, r2, r3, r4, r5) != false) goto L236;
     */
    @Override // defpackage.jt5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(defpackage.ds5 r17) {
        /*
            Method dump skipped, instructions count: 2012
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dt5.i(ds5):int");
    }

    public final int j(int i) {
        return this.a[i + 1];
    }

    public final boolean o(ds5 ds5Var, ds5 ds5Var2, int i) {
        return q(i, ds5Var) == q(i, ds5Var2);
    }

    public final boolean p(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? q(i, obj) : (i3 & i4) != 0;
    }

    public final boolean q(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = i2 & 1048575;
        if (j2 != 1048575) {
            return ((1 << (i2 >>> 20)) & tt5.a(j2, obj)) != 0;
        }
        int j3 = j(i);
        long j4 = j3 & 1048575;
        switch ((j3 >>> 20) & 255) {
            case u42.s /* 0 */:
                if (Double.doubleToRawLongBits(tt5.c.y(j4, obj)) != 0) {
                }
                break;
            case 1:
                if (Float.floatToRawIntBits(tt5.c.s(j4, obj)) != 0) {
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                if (tt5.c(j4, obj) != 0) {
                }
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                if (tt5.c(j4, obj) != 0) {
                }
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                if (tt5.a(j4, obj) != 0) {
                }
                break;
            case 5:
                if (tt5.c(j4, obj) != 0) {
                }
                break;
            case 6:
                if (tt5.a(j4, obj) != 0) {
                }
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                Object e = tt5.e(j4, obj);
                if (!(e instanceof String)) {
                    if (!(e instanceof ir5)) {
                        kp.k();
                        break;
                    } else if (!ir5.p.equals(e)) {
                    }
                } else if (!((String) e).isEmpty()) {
                }
                break;
            case 9:
                if (tt5.e(j4, obj) != null) {
                }
                break;
            case 10:
                if (!ir5.p.equals(tt5.e(j4, obj))) {
                }
                break;
            case 11:
                if (tt5.a(j4, obj) != 0) {
                }
                break;
            case w17.c /* 12 */:
                if (tt5.a(j4, obj) != 0) {
                }
                break;
            case 13:
                if (tt5.a(j4, obj) != 0) {
                }
                break;
            case 14:
                if (tt5.c(j4, obj) != 0) {
                }
                break;
            case ho4.e /* 15 */:
                if (tt5.a(j4, obj) != 0) {
                }
                break;
            case 16:
                if (tt5.c(j4, obj) != 0) {
                }
                break;
            case 17:
                if (tt5.e(j4, obj) != null) {
                }
                break;
            default:
                kp.k();
                break;
        }
        return false;
    }

    public final void r(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j2 = 1048575 & i2;
        if (j2 == 1048575) {
            return;
        }
        tt5.b(obj, j2, (1 << (i2 >>> 20)) | tt5.a(j2, obj));
    }

    public final boolean s(int i, int i2, Object obj) {
        return tt5.a((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    public final void t(int i, int i2, Object obj) {
        tt5.b(obj, this.a[i2 + 2] & 1048575, i);
    }

    public final int u(int i, int i2) {
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int w(java.lang.Object r39, byte[] r40, int r41, int r42, int r43, defpackage.xm0 r44) {
        /*
            Method dump skipped, instructions count: 3572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dt5.w(java.lang.Object, byte[], int, int, int, xm0):int");
    }

    public final void y(int i, Object obj, Object obj2) {
        if (q(i, obj2)) {
            long j2 = j(i) & 1048575;
            Unsafe unsafe = k;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                int i2 = this.a[i];
                String obj3 = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 38 + obj3.length());
                sb.append("Source subfield ");
                sb.append(i2);
                sb.append(" is present but null: ");
                sb.append(obj3);
                throw new IllegalStateException(sb.toString());
            }
            jt5 A = A(i);
            if (!q(i, obj)) {
                if (k(object)) {
                    ds5 zza = A.zza();
                    A.c(zza, object);
                    unsafe.putObject(obj, j2, zza);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                r(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!k(object2)) {
                ds5 zza2 = A.zza();
                A.c(zza2, object2);
                unsafe.putObject(obj, j2, zza2);
                object2 = zza2;
            }
            A.c(object2, object);
        }
    }

    public final void z(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (s(i2, i, obj2)) {
            long j2 = j(i) & 1048575;
            Unsafe unsafe = k;
            Object object = unsafe.getObject(obj2, j2);
            if (object == null) {
                int i3 = iArr[i];
                String obj3 = obj2.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 38 + obj3.length());
                sb.append("Source subfield ");
                sb.append(i3);
                sb.append(" is present but null: ");
                sb.append(obj3);
                throw new IllegalStateException(sb.toString());
            }
            jt5 A = A(i);
            if (!s(i2, i, obj)) {
                if (k(object)) {
                    ds5 zza = A.zza();
                    A.c(zza, object);
                    unsafe.putObject(obj, j2, zza);
                } else {
                    unsafe.putObject(obj, j2, object);
                }
                t(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j2);
            if (!k(object2)) {
                ds5 zza2 = A.zza();
                A.c(zza2, object2);
                unsafe.putObject(obj, j2, zza2);
                object2 = zza2;
            }
            A.c(object2, object);
        }
    }

    @Override // defpackage.jt5
    public final ds5 zza() {
        return ((ds5) this.e).i();
    }
}
