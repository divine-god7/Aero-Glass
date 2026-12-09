package defpackage;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class g43 implements z64 {
    public static final int[] n = new int[0];
    public static final Unsafe o;
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final p0 e;
    public final boolean f;
    public final int[] g;
    public final int h;
    public final int i;
    public final ma3 j;
    public final ys2 k;
    public final x45 l;
    public final z13 m;

    static {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new e55());
        } catch (Throwable unused) {
            unsafe = null;
        }
        o = unsafe;
    }

    public g43(int[] iArr, Object[] objArr, int i, int i2, p0 p0Var, int[] iArr2, int i3, int i4, ma3 ma3Var, ys2 ys2Var, x45 x45Var, z51 z51Var, z13 z13Var) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.f = p0Var instanceof uh1;
        this.g = iArr2;
        this.h = i3;
        this.i = i4;
        this.j = ma3Var;
        this.k = ys2Var;
        this.l = x45Var;
        this.e = p0Var;
        this.m = z13Var;
    }

    public static Field F(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    public static int I(int i) {
        return (i & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof uh1) {
            return ((uh1) obj).g();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0272  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.g43 w(defpackage.vx3 r32, defpackage.ma3 r33, defpackage.ys2 r34, defpackage.x45 r35, defpackage.z51 r36, defpackage.z13 r37) {
        /*
            Method dump skipped, instructions count: 1030
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g43.w(vx3, ma3, ys2, x45, z51, z13):g43");
    }

    public static long x(int i) {
        return i & 1048575;
    }

    public static int y(long j, Object obj) {
        return ((Integer) h55.h(j, obj)).intValue();
    }

    public static long z(long j, Object obj) {
        return ((Long) h55.h(j, obj)).longValue();
    }

    public final int A(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        int[] iArr = this.a;
        int length = (iArr.length / 3) - 1;
        int i2 = 0;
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

    public final void B(Object obj, long j, r70 r70Var, z64 z64Var, y51 y51Var) {
        int z;
        this.k.getClass();
        x0 a = ys2.a(j, obj);
        q70 q70Var = (q70) r70Var.d;
        int i = r70Var.a;
        if ((i & 7) != 3) {
            throw fa2.b();
        }
        do {
            uh1 i2 = z64Var.i();
            r70Var.d(i2, z64Var, y51Var);
            z64Var.d(i2);
            ((sw3) a).add(i2);
            if (q70Var.d() || r70Var.c != 0) {
                return;
            } else {
                z = q70Var.z();
            }
        } while (z == i);
        r70Var.c = z;
    }

    public final void C(Object obj, int i, r70 r70Var, z64 z64Var, y51 y51Var) {
        int z;
        this.k.getClass();
        x0 a = ys2.a(i & 1048575, obj);
        q70 q70Var = (q70) r70Var.d;
        int i2 = r70Var.a;
        if ((i2 & 7) != 2) {
            throw fa2.b();
        }
        do {
            uh1 i3 = z64Var.i();
            r70Var.e(i3, z64Var, y51Var);
            z64Var.d(i3);
            ((sw3) a).add(i3);
            if (q70Var.d() || r70Var.c != 0) {
                return;
            } else {
                z = q70Var.z();
            }
        } while (z == i2);
        r70Var.c = z;
    }

    public final void D(int i, r70 r70Var, Object obj) {
        if ((536870912 & i) != 0) {
            r70Var.y(2);
            h55.o(i & 1048575, obj, ((q70) r70Var.d).y());
        } else if (!this.f) {
            h55.o(i & 1048575, obj, r70Var.g());
        } else {
            r70Var.y(2);
            h55.o(i & 1048575, obj, ((q70) r70Var.d).x());
        }
    }

    public final void E(int i, r70 r70Var, Object obj) {
        boolean z = (536870912 & i) != 0;
        ys2 ys2Var = this.k;
        if (z) {
            ys2Var.getClass();
            r70Var.u(ys2.a(i & 1048575, obj), true);
        } else {
            ys2Var.getClass();
            r70Var.u(ys2.a(i & 1048575, obj), false);
        }
    }

    public final void G(int i, Object obj) {
        int i2 = this.a[i + 2];
        long j = 1048575 & i2;
        if (j == 1048575) {
            return;
        }
        h55.m(obj, j, (1 << (i2 >>> 20)) | h55.f(j, obj));
    }

    public final void H(int i, int i2, Object obj) {
        h55.m(obj, this.a[i2 + 2] & 1048575, i);
    }

    public final int J(int i) {
        return this.a[i + 1];
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f0, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d5, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d7, code lost:
    
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00d8, code lost:
    
        r3 = r8 + r3;
     */
    @Override // defpackage.z64
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(defpackage.uh1 r12) {
        /*
            Method dump skipped, instructions count: 746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g43.a(uh1):int");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.z64
    public final void b(Object obj, k44 k44Var) {
        int i;
        int i2;
        g43 g43Var = this;
        k44Var.getClass();
        int[] iArr = g43Var.a;
        int length = iArr.length;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length) {
            int J = g43Var.J(i5);
            int i7 = iArr[i5];
            int I = I(J);
            Unsafe unsafe = o;
            if (I <= 17) {
                int i8 = iArr[i5 + 2];
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i = J;
                i2 = 1 << (i8 >>> 20);
            } else {
                i = J;
                i2 = 0;
            }
            long j = i & i3;
            switch (I) {
                case u42.s /* 0 */:
                    if (!g43Var.o(obj, i5, i4, i6, i2)) {
                        break;
                    } else {
                        k44Var.z(h55.c.g(j, obj), i7);
                        break;
                    }
                case 1:
                    if (g43Var.o(obj, i5, i4, i6, i2)) {
                        k44Var.I(h55.c.h(j, obj), i7);
                    }
                    g43Var = this;
                    break;
                case su3.FLOAT_FIELD_NUMBER /* 2 */:
                    if (g43Var.o(obj, i5, i4, i6, i2)) {
                        k44Var.O(i7, unsafe.getLong(obj, j));
                    }
                    g43Var = this;
                    break;
                case su3.INTEGER_FIELD_NUMBER /* 3 */:
                    if (g43Var.o(obj, i5, i4, i6, i2)) {
                        k44Var.g0(i7, unsafe.getLong(obj, j));
                    }
                    g43Var = this;
                    break;
                case su3.LONG_FIELD_NUMBER /* 4 */:
                    if (g43Var.o(obj, i5, i4, i6, i2)) {
                        k44Var.M(i7, unsafe.getInt(obj, j));
                    }
                    g43Var = this;
                    break;
                case 5:
                    if (g43Var.o(obj, i5, i4, i6, i2)) {
                        k44Var.G(i7, unsafe.getLong(obj, j));
                    }
                    g43Var = this;
                    break;
                case 6:
                    if (g43Var.o(obj, i5, i4, i6, i2)) {
                        k44Var.E(i7, unsafe.getInt(obj, j));
                    }
                    g43Var = this;
                    break;
                case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (g43Var.o(obj, i5, i4, i6, i2)) {
                        k44Var.v(i7, h55.c.f(j, obj));
                    }
                    g43Var = this;
                    break;
                case su3.BYTES_FIELD_NUMBER /* 8 */:
                    if (g43Var.o(obj, i5, i4, i6, i2)) {
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof String) {
                            k44Var.c0(i7, (String) object);
                        } else {
                            k44Var.x(i7, (i20) object);
                        }
                    }
                    g43Var = this;
                    break;
                case 9:
                    if (!g43Var.o(obj, i5, i4, i6, i2)) {
                        break;
                    } else {
                        k44Var.R(i7, unsafe.getObject(obj, j), g43Var.m(i5));
                        break;
                    }
                case 10:
                    if (g43Var.o(obj, i5, i4, i6, i2)) {
                        k44Var.x(i7, (i20) unsafe.getObject(obj, j));
                    }
                    g43Var = this;
                    break;
                case 11:
                    if (g43Var.o(obj, i5, i4, i6, i2)) {
                        k44Var.e0(i7, unsafe.getInt(obj, j));
                    }
                    g43Var = this;
                    break;
                case w17.c /* 12 */:
                    if (g43Var.o(obj, i5, i4, i6, i2)) {
                        k44Var.C(i7, unsafe.getInt(obj, j));
                    }
                    g43Var = this;
                    break;
                case 13:
                    if (g43Var.o(obj, i5, i4, i6, i2)) {
                        k44Var.T(i7, unsafe.getInt(obj, j));
                    }
                    g43Var = this;
                    break;
                case 14:
                    if (g43Var.o(obj, i5, i4, i6, i2)) {
                        k44Var.V(i7, unsafe.getLong(obj, j));
                    }
                    g43Var = this;
                    break;
                case ho4.e /* 15 */:
                    if (g43Var.o(obj, i5, i4, i6, i2)) {
                        k44Var.X(i7, unsafe.getInt(obj, j));
                    }
                    g43Var = this;
                    break;
                case 16:
                    if (g43Var.o(obj, i5, i4, i6, i2)) {
                        k44Var.Z(i7, unsafe.getLong(obj, j));
                    }
                    g43Var = this;
                    break;
                case 17:
                    if (!g43Var.o(obj, i5, i4, i6, i2)) {
                        break;
                    } else {
                        k44Var.K(i7, unsafe.getObject(obj, j), g43Var.m(i5));
                        break;
                    }
                case 18:
                    int i10 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    Class cls = c74.a;
                    if (list != null && !list.isEmpty()) {
                        k44Var.A(i10, list, false);
                        break;
                    }
                    break;
                case 19:
                    int i11 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    Class cls2 = c74.a;
                    if (list2 != null && !list2.isEmpty()) {
                        k44Var.J(i11, list2, false);
                    }
                    break;
                case 20:
                    int i12 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    Class cls3 = c74.a;
                    if (list3 != null && !list3.isEmpty()) {
                        k44Var.P(i12, list3, false);
                    }
                    break;
                case 21:
                    int i13 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    Class cls4 = c74.a;
                    if (list4 != null && !list4.isEmpty()) {
                        k44Var.h0(i13, list4, false);
                    }
                    break;
                case 22:
                    int i14 = iArr[i5];
                    List list5 = (List) unsafe.getObject(obj, j);
                    Class cls5 = c74.a;
                    if (list5 != null && !list5.isEmpty()) {
                        k44Var.N(i14, list5, false);
                    }
                    break;
                case 23:
                    int i15 = iArr[i5];
                    List list6 = (List) unsafe.getObject(obj, j);
                    Class cls6 = c74.a;
                    if (list6 != null && !list6.isEmpty()) {
                        k44Var.H(i15, list6, false);
                    }
                    break;
                case 24:
                    int i16 = iArr[i5];
                    List list7 = (List) unsafe.getObject(obj, j);
                    Class cls7 = c74.a;
                    if (list7 != null && !list7.isEmpty()) {
                        k44Var.F(i16, list7, false);
                    }
                    break;
                case 25:
                    int i17 = iArr[i5];
                    List list8 = (List) unsafe.getObject(obj, j);
                    Class cls8 = c74.a;
                    if (list8 != null && !list8.isEmpty()) {
                        k44Var.w(i17, list8, false);
                    }
                    break;
                case 26:
                    int i18 = iArr[i5];
                    List list9 = (List) unsafe.getObject(obj, j);
                    Class cls9 = c74.a;
                    if (list9 != null && !list9.isEmpty()) {
                        k44Var.d0(i18, list9);
                    }
                    break;
                case 27:
                    int i19 = iArr[i5];
                    List list10 = (List) unsafe.getObject(obj, j);
                    z64 m = g43Var.m(i5);
                    Class cls10 = c74.a;
                    if (list10 != null && !list10.isEmpty()) {
                        k44Var.S(i19, list10, m);
                    }
                    break;
                case 28:
                    int i20 = iArr[i5];
                    List list11 = (List) unsafe.getObject(obj, j);
                    Class cls11 = c74.a;
                    if (list11 != null && !list11.isEmpty()) {
                        k44Var.y(i20, list11);
                    }
                    break;
                case 29:
                    int i21 = iArr[i5];
                    List list12 = (List) unsafe.getObject(obj, j);
                    Class cls12 = c74.a;
                    if (list12 != null && !list12.isEmpty()) {
                        k44Var.f0(i21, list12, false);
                    }
                    break;
                case 30:
                    int i22 = iArr[i5];
                    List list13 = (List) unsafe.getObject(obj, j);
                    Class cls13 = c74.a;
                    if (list13 != null && !list13.isEmpty()) {
                        k44Var.D(i22, list13, false);
                    }
                    break;
                case 31:
                    int i23 = iArr[i5];
                    List list14 = (List) unsafe.getObject(obj, j);
                    Class cls14 = c74.a;
                    if (list14 != null && !list14.isEmpty()) {
                        k44Var.U(i23, list14, false);
                    }
                    break;
                case 32:
                    int i24 = iArr[i5];
                    List list15 = (List) unsafe.getObject(obj, j);
                    Class cls15 = c74.a;
                    if (list15 != null && !list15.isEmpty()) {
                        k44Var.W(i24, list15, false);
                    }
                    break;
                case 33:
                    int i25 = iArr[i5];
                    List list16 = (List) unsafe.getObject(obj, j);
                    Class cls16 = c74.a;
                    if (list16 != null && !list16.isEmpty()) {
                        k44Var.Y(i25, list16, false);
                    }
                    break;
                case 34:
                    int i26 = iArr[i5];
                    List list17 = (List) unsafe.getObject(obj, j);
                    Class cls17 = c74.a;
                    if (list17 != null && !list17.isEmpty()) {
                        k44Var.a0(i26, list17, false);
                    }
                    break;
                case 35:
                    int i27 = iArr[i5];
                    List list18 = (List) unsafe.getObject(obj, j);
                    Class cls18 = c74.a;
                    if (list18 != null && !list18.isEmpty()) {
                        k44Var.A(i27, list18, true);
                    }
                    break;
                case 36:
                    int i28 = iArr[i5];
                    List list19 = (List) unsafe.getObject(obj, j);
                    Class cls19 = c74.a;
                    if (list19 != null && !list19.isEmpty()) {
                        k44Var.J(i28, list19, true);
                    }
                    break;
                case 37:
                    int i29 = iArr[i5];
                    List list20 = (List) unsafe.getObject(obj, j);
                    Class cls20 = c74.a;
                    if (list20 != null && !list20.isEmpty()) {
                        k44Var.P(i29, list20, true);
                    }
                    break;
                case 38:
                    int i30 = iArr[i5];
                    List list21 = (List) unsafe.getObject(obj, j);
                    Class cls21 = c74.a;
                    if (list21 != null && !list21.isEmpty()) {
                        k44Var.h0(i30, list21, true);
                    }
                    break;
                case 39:
                    int i31 = iArr[i5];
                    List list22 = (List) unsafe.getObject(obj, j);
                    Class cls22 = c74.a;
                    if (list22 != null && !list22.isEmpty()) {
                        k44Var.N(i31, list22, true);
                    }
                    break;
                case 40:
                    int i32 = iArr[i5];
                    List list23 = (List) unsafe.getObject(obj, j);
                    Class cls23 = c74.a;
                    if (list23 != null && !list23.isEmpty()) {
                        k44Var.H(i32, list23, true);
                    }
                    break;
                case 41:
                    int i33 = iArr[i5];
                    List list24 = (List) unsafe.getObject(obj, j);
                    Class cls24 = c74.a;
                    if (list24 != null && !list24.isEmpty()) {
                        k44Var.F(i33, list24, true);
                    }
                    break;
                case 42:
                    int i34 = iArr[i5];
                    List list25 = (List) unsafe.getObject(obj, j);
                    Class cls25 = c74.a;
                    if (list25 != null && !list25.isEmpty()) {
                        k44Var.w(i34, list25, true);
                    }
                    break;
                case 43:
                    int i35 = iArr[i5];
                    List list26 = (List) unsafe.getObject(obj, j);
                    Class cls26 = c74.a;
                    if (list26 != null && !list26.isEmpty()) {
                        k44Var.f0(i35, list26, true);
                    }
                    break;
                case 44:
                    int i36 = iArr[i5];
                    List list27 = (List) unsafe.getObject(obj, j);
                    Class cls27 = c74.a;
                    if (list27 != null && !list27.isEmpty()) {
                        k44Var.D(i36, list27, true);
                    }
                    break;
                case 45:
                    int i37 = iArr[i5];
                    List list28 = (List) unsafe.getObject(obj, j);
                    Class cls28 = c74.a;
                    if (list28 != null && !list28.isEmpty()) {
                        k44Var.U(i37, list28, true);
                    }
                    break;
                case 46:
                    int i38 = iArr[i5];
                    List list29 = (List) unsafe.getObject(obj, j);
                    Class cls29 = c74.a;
                    if (list29 != null && !list29.isEmpty()) {
                        k44Var.W(i38, list29, true);
                    }
                    break;
                case 47:
                    int i39 = iArr[i5];
                    List list30 = (List) unsafe.getObject(obj, j);
                    Class cls30 = c74.a;
                    if (list30 != null && !list30.isEmpty()) {
                        k44Var.Y(i39, list30, true);
                    }
                    break;
                case 48:
                    int i40 = iArr[i5];
                    List list31 = (List) unsafe.getObject(obj, j);
                    Class cls31 = c74.a;
                    if (list31 != null && !list31.isEmpty()) {
                        k44Var.a0(i40, list31, true);
                    }
                    break;
                case 49:
                    int i41 = iArr[i5];
                    List list32 = (List) unsafe.getObject(obj, j);
                    z64 m2 = g43Var.m(i5);
                    Class cls32 = c74.a;
                    if (list32 != null && !list32.isEmpty()) {
                        k44Var.L(i41, list32, m2);
                    }
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j);
                    if (object2 != null) {
                        Object obj2 = g43Var.b[(i5 / 3) * 2];
                        g43Var.m.getClass();
                        k44Var.Q(i7, ((x13) obj2).a, (y13) object2);
                    }
                    break;
                case 51:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.z(((Double) h55.h(j, obj)).doubleValue(), i7);
                    }
                    break;
                case 52:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.I(((Float) h55.h(j, obj)).floatValue(), i7);
                    }
                    break;
                case 53:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.O(i7, z(j, obj));
                    }
                    break;
                case 54:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.g0(i7, z(j, obj));
                    }
                    break;
                case 55:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.M(i7, y(j, obj));
                    }
                    break;
                case 56:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.G(i7, z(j, obj));
                    }
                    break;
                case 57:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.E(i7, y(j, obj));
                    }
                    break;
                case 58:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.v(i7, ((Boolean) h55.h(j, obj)).booleanValue());
                    }
                    break;
                case 59:
                    if (g43Var.q(i7, i5, obj)) {
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof String) {
                            k44Var.c0(i7, (String) object3);
                        } else {
                            k44Var.x(i7, (i20) object3);
                        }
                    }
                    break;
                case 60:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.R(i7, unsafe.getObject(obj, j), g43Var.m(i5));
                    }
                    break;
                case 61:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.x(i7, (i20) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.e0(i7, y(j, obj));
                    }
                    break;
                case 63:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.C(i7, y(j, obj));
                    }
                    break;
                case 64:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.T(i7, y(j, obj));
                    }
                    break;
                case 65:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.V(i7, z(j, obj));
                    }
                    break;
                case 66:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.X(i7, y(j, obj));
                    }
                    break;
                case 67:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.Z(i7, z(j, obj));
                    }
                    break;
                case 68:
                    if (g43Var.q(i7, i5, obj)) {
                        k44Var.K(i7, unsafe.getObject(obj, j), g43Var.m(i5));
                    }
                    break;
            }
            i5 += 3;
            i3 = 1048575;
        }
        g43Var.l.getClass();
        ((uh1) obj).unknownFields.d(k44Var);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.z64
    public final void c(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            kp.p(obj, "Mutating immutable message: ");
            return;
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.a;
            if (i >= iArr.length) {
                c74.k(this.l, obj, obj2);
                return;
            }
            int J = J(i);
            long j = 1048575 & J;
            int i2 = iArr[i];
            switch (I(J)) {
                case u42.s /* 0 */:
                    if (n(i, obj2)) {
                        bn2 bn2Var = h55.c;
                        obj3 = obj;
                        bn2Var.k(obj3, j, bn2Var.g(j, obj2));
                        G(i, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (n(i, obj2)) {
                        bn2 bn2Var2 = h55.c;
                        bn2Var2.l(obj, j, bn2Var2.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case su3.FLOAT_FIELD_NUMBER /* 2 */:
                    if (n(i, obj2)) {
                        h55.n(obj, j, h55.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case su3.INTEGER_FIELD_NUMBER /* 3 */:
                    if (n(i, obj2)) {
                        h55.n(obj, j, h55.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case su3.LONG_FIELD_NUMBER /* 4 */:
                    if (n(i, obj2)) {
                        h55.m(obj, j, h55.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (n(i, obj2)) {
                        h55.n(obj, j, h55.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (n(i, obj2)) {
                        h55.m(obj, j, h55.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (n(i, obj2)) {
                        bn2 bn2Var3 = h55.c;
                        bn2Var3.i(obj, j, bn2Var3.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case su3.BYTES_FIELD_NUMBER /* 8 */:
                    if (n(i, obj2)) {
                        h55.o(j, obj, h55.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    s(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (n(i, obj2)) {
                        h55.o(j, obj, h55.h(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i, obj2)) {
                        h55.m(obj, j, h55.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case w17.c /* 12 */:
                    if (n(i, obj2)) {
                        h55.m(obj, j, h55.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i, obj2)) {
                        h55.m(obj, j, h55.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i, obj2)) {
                        h55.n(obj, j, h55.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case ho4.e /* 15 */:
                    if (n(i, obj2)) {
                        h55.m(obj, j, h55.f(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i, obj2)) {
                        h55.n(obj, j, h55.g(j, obj2));
                        G(i, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    s(i, obj, obj2);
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
                    this.k.getClass();
                    j92 j92Var = (j92) h55.h(j, obj);
                    j92 j92Var2 = (j92) h55.h(j, obj2);
                    int size = j92Var.size();
                    int size2 = j92Var2.size();
                    if (size > 0 && size2 > 0) {
                        if (!((x0) j92Var).d()) {
                            j92Var = ((sw3) j92Var).i(size2 + size);
                        }
                        j92Var.addAll(j92Var2);
                    }
                    if (size > 0) {
                        j92Var2 = j92Var;
                    }
                    h55.o(j, obj, j92Var2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = c74.a;
                    Object h = h55.h(j, obj);
                    Object h2 = h55.h(j, obj2);
                    this.m.getClass();
                    h55.o(j, obj, z13.a(h, h2));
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
                    if (q(i2, i, obj2)) {
                        h55.o(j, obj, h55.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    t(i, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(i2, i, obj2)) {
                        h55.o(j, obj, h55.h(j, obj2));
                        H(i2, i, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    t(i, obj, obj2);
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

    @Override // defpackage.z64
    public final void d(Object obj) {
        if (p(obj)) {
            if (obj instanceof uh1) {
                uh1 uh1Var = (uh1) obj;
                uh1Var.k(Integer.MAX_VALUE);
                uh1Var.memoizedHashCode = 0;
                uh1Var.h();
            }
            int[] iArr = this.a;
            int length = iArr.length;
            for (int i = 0; i < length; i += 3) {
                int J = J(i);
                long j = 1048575 & J;
                int I = I(J);
                Unsafe unsafe = o;
                if (I != 9) {
                    if (I != 60 && I != 68) {
                        switch (I) {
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
                                this.k.getClass();
                                ((x0) ((j92) h55.h(j, obj))).e();
                                break;
                            case 50:
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    this.m.getClass();
                                    ((y13) object).o = false;
                                    unsafe.putObject(obj, j, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (q(iArr[i], i, obj)) {
                        m(i).d(unsafe.getObject(obj, j));
                    }
                }
                if (n(i, obj)) {
                    m(i).d(unsafe.getObject(obj, j));
                }
            }
            this.l.getClass();
            w45 w45Var = ((uh1) obj).unknownFields;
            if (w45Var.e) {
                w45Var.e = false;
            }
        }
    }

    @Override // defpackage.z64
    public final int e(uh1 uh1Var) {
        int i;
        int i2;
        int n2;
        int r;
        int F;
        int size;
        int i3;
        int F2;
        int F3;
        int size2;
        int F4;
        int H;
        int i4;
        g43 g43Var = this;
        uh1 uh1Var2 = uh1Var;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 1048575;
        while (true) {
            int[] iArr = g43Var.a;
            if (i5 >= iArr.length) {
                g43Var.l.getClass();
                return uh1Var2.unknownFields.b() + i7;
            }
            int J = g43Var.J(i5);
            int I = I(J);
            int i9 = iArr[i5];
            int i10 = iArr[i5 + 2];
            int i11 = i10 & 1048575;
            Unsafe unsafe = o;
            if (I <= 17) {
                if (i11 != i8) {
                    i6 = i11 == 1048575 ? 0 : unsafe.getInt(uh1Var2, i11);
                    i8 = i11;
                }
                i = 1 << (i10 >>> 20);
            } else {
                i = 0;
            }
            long j = J & 1048575;
            if (I >= e71.p.a()) {
                e71.q.a();
            }
            switch (I) {
                case u42.s /* 0 */:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        i2 = t70.i(i9);
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        n2 = t70.n(i9);
                        i7 += n2;
                    }
                    g43Var = this;
                    uh1Var2 = uh1Var;
                    break;
                case su3.FLOAT_FIELD_NUMBER /* 2 */:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        r = t70.r(i9, unsafe.getLong(uh1Var2, j));
                        i7 += r;
                    }
                    g43Var = this;
                    break;
                case su3.INTEGER_FIELD_NUMBER /* 3 */:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        r = t70.I(i9, unsafe.getLong(uh1Var2, j));
                        i7 += r;
                    }
                    g43Var = this;
                    break;
                case su3.LONG_FIELD_NUMBER /* 4 */:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        r = t70.p(i9, unsafe.getInt(uh1Var2, j));
                        i7 += r;
                    }
                    g43Var = this;
                    break;
                case 5:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        n2 = t70.m(i9);
                        i7 += n2;
                    }
                    g43Var = this;
                    uh1Var2 = uh1Var;
                    break;
                case 6:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        n2 = t70.l(i9);
                        i7 += n2;
                    }
                    g43Var = this;
                    uh1Var2 = uh1Var;
                    break;
                case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        n2 = t70.f(i9);
                        i7 += n2;
                    }
                    g43Var = this;
                    uh1Var2 = uh1Var;
                    break;
                case su3.BYTES_FIELD_NUMBER /* 8 */:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        Object object = unsafe.getObject(uh1Var2, j);
                        i7 = (object instanceof i20 ? t70.g(i9, (i20) object) : t70.D(i9, (String) object)) + i7;
                    }
                    g43Var = this;
                    break;
                case 9:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        Object object2 = unsafe.getObject(uh1Var2, j);
                        z64 m = g43Var.m(i5);
                        Class cls = c74.a;
                        i2 = t70.u(i9, (p0) object2, m);
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        r = t70.g(i9, (i20) unsafe.getObject(uh1Var2, j));
                        i7 += r;
                    }
                    g43Var = this;
                    break;
                case 11:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        r = t70.G(i9, unsafe.getInt(uh1Var2, j));
                        i7 += r;
                    }
                    g43Var = this;
                    break;
                case w17.c /* 12 */:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        r = t70.j(i9, unsafe.getInt(uh1Var2, j));
                        i7 += r;
                    }
                    g43Var = this;
                    break;
                case 13:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        n2 = t70.x(i9);
                        i7 += n2;
                    }
                    g43Var = this;
                    uh1Var2 = uh1Var;
                    break;
                case 14:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        n2 = t70.y(i9);
                        i7 += n2;
                    }
                    g43Var = this;
                    uh1Var2 = uh1Var;
                    break;
                case ho4.e /* 15 */:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        r = t70.z(i9, unsafe.getInt(uh1Var2, j));
                        i7 += r;
                    }
                    g43Var = this;
                    break;
                case 16:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        r = t70.B(i9, unsafe.getLong(uh1Var2, j));
                        i7 += r;
                    }
                    g43Var = this;
                    break;
                case 17:
                    if (g43Var.o(uh1Var2, i5, i8, i6, i)) {
                        i2 = t70.o(i9, (p0) unsafe.getObject(uh1Var2, j), g43Var.m(i5));
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    i2 = c74.c(i9, (List) unsafe.getObject(uh1Var2, j));
                    i7 += i2;
                    break;
                case 19:
                    i2 = c74.b(i9, (List) unsafe.getObject(uh1Var2, j));
                    i7 += i2;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(uh1Var2, j);
                    Class cls2 = c74.a;
                    if (list.size() != 0) {
                        F = (t70.F(i9) * list.size()) + c74.e(list);
                        i7 += F;
                        break;
                    }
                    F = 0;
                    i7 += F;
                case 21:
                    List list2 = (List) unsafe.getObject(uh1Var2, j);
                    Class cls3 = c74.a;
                    size = list2.size();
                    if (size != 0) {
                        i3 = c74.i(list2);
                        F2 = t70.F(i9);
                        F = (F2 * size) + i3;
                        i7 += F;
                        break;
                    }
                    F = 0;
                    i7 += F;
                case 22:
                    List list3 = (List) unsafe.getObject(uh1Var2, j);
                    Class cls4 = c74.a;
                    size = list3.size();
                    if (size != 0) {
                        i3 = c74.d(list3);
                        F2 = t70.F(i9);
                        F = (F2 * size) + i3;
                        i7 += F;
                        break;
                    }
                    F = 0;
                    i7 += F;
                case 23:
                    i2 = c74.c(i9, (List) unsafe.getObject(uh1Var2, j));
                    i7 += i2;
                    break;
                case 24:
                    i2 = c74.b(i9, (List) unsafe.getObject(uh1Var2, j));
                    i7 += i2;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(uh1Var2, j);
                    Class cls5 = c74.a;
                    int size3 = list4.size();
                    i7 += size3 == 0 ? 0 : t70.f(i9) * size3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(uh1Var2, j);
                    Class cls6 = c74.a;
                    int size4 = list5.size();
                    if (size4 != 0) {
                        F = t70.F(i9) * size4;
                        if (list5 instanceof jp2) {
                            jp2 jp2Var = (jp2) list5;
                            for (int i12 = 0; i12 < size4; i12++) {
                                Object c = jp2Var.c();
                                F = (c instanceof i20 ? t70.h((i20) c) : t70.E((String) c)) + F;
                            }
                        } else {
                            for (int i13 = 0; i13 < size4; i13++) {
                                Object obj = list5.get(i13);
                                F = (obj instanceof i20 ? t70.h((i20) obj) : t70.E((String) obj)) + F;
                            }
                        }
                        i7 += F;
                        break;
                    }
                    F = 0;
                    i7 += F;
                case 27:
                    List list6 = (List) unsafe.getObject(uh1Var2, j);
                    z64 m2 = g43Var.m(i5);
                    Class cls7 = c74.a;
                    int size5 = list6.size();
                    if (size5 == 0) {
                        F3 = 0;
                    } else {
                        F3 = t70.F(i9) * size5;
                        for (int i14 = 0; i14 < size5; i14++) {
                            F3 += t70.v((p0) list6.get(i14), m2);
                        }
                    }
                    i7 += F3;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(uh1Var2, j);
                    Class cls8 = c74.a;
                    int size6 = list7.size();
                    if (size6 != 0) {
                        F = t70.F(i9) * size6;
                        for (int i15 = 0; i15 < list7.size(); i15++) {
                            F += t70.h((i20) list7.get(i15));
                        }
                        i7 += F;
                        break;
                    }
                    F = 0;
                    i7 += F;
                case 29:
                    List list8 = (List) unsafe.getObject(uh1Var2, j);
                    Class cls9 = c74.a;
                    size = list8.size();
                    if (size != 0) {
                        i3 = c74.h(list8);
                        F2 = t70.F(i9);
                        F = (F2 * size) + i3;
                        i7 += F;
                        break;
                    }
                    F = 0;
                    i7 += F;
                case 30:
                    List list9 = (List) unsafe.getObject(uh1Var2, j);
                    Class cls10 = c74.a;
                    size = list9.size();
                    if (size != 0) {
                        i3 = c74.a(list9);
                        F2 = t70.F(i9);
                        F = (F2 * size) + i3;
                        i7 += F;
                        break;
                    }
                    F = 0;
                    i7 += F;
                case 31:
                    i2 = c74.b(i9, (List) unsafe.getObject(uh1Var2, j));
                    i7 += i2;
                    break;
                case 32:
                    i2 = c74.c(i9, (List) unsafe.getObject(uh1Var2, j));
                    i7 += i2;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(uh1Var2, j);
                    Class cls11 = c74.a;
                    size = list10.size();
                    if (size != 0) {
                        i3 = c74.f(list10);
                        F2 = t70.F(i9);
                        F = (F2 * size) + i3;
                        i7 += F;
                        break;
                    }
                    F = 0;
                    i7 += F;
                case 34:
                    List list11 = (List) unsafe.getObject(uh1Var2, j);
                    Class cls12 = c74.a;
                    size = list11.size();
                    if (size != 0) {
                        i3 = c74.g(list11);
                        F2 = t70.F(i9);
                        F = (F2 * size) + i3;
                        i7 += F;
                        break;
                    }
                    F = 0;
                    i7 += F;
                case 35:
                    List list12 = (List) unsafe.getObject(uh1Var2, j);
                    Class cls13 = c74.a;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        F4 = t70.F(i9);
                        H = t70.H(size2);
                        i7 += H + F4 + size2;
                        break;
                    } else {
                        break;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(uh1Var2, j);
                    Class cls14 = c74.a;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        F4 = t70.F(i9);
                        H = t70.H(size2);
                        i7 += H + F4 + size2;
                        break;
                    } else {
                        break;
                    }
                case 37:
                    size2 = c74.e((List) unsafe.getObject(uh1Var2, j));
                    if (size2 > 0) {
                        F4 = t70.F(i9);
                        H = t70.H(size2);
                        i7 += H + F4 + size2;
                        break;
                    } else {
                        break;
                    }
                case 38:
                    size2 = c74.i((List) unsafe.getObject(uh1Var2, j));
                    if (size2 > 0) {
                        F4 = t70.F(i9);
                        H = t70.H(size2);
                        i7 += H + F4 + size2;
                        break;
                    } else {
                        break;
                    }
                case 39:
                    size2 = c74.d((List) unsafe.getObject(uh1Var2, j));
                    if (size2 > 0) {
                        F4 = t70.F(i9);
                        H = t70.H(size2);
                        i7 += H + F4 + size2;
                        break;
                    } else {
                        break;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(uh1Var2, j);
                    Class cls15 = c74.a;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        F4 = t70.F(i9);
                        H = t70.H(size2);
                        i7 += H + F4 + size2;
                        break;
                    } else {
                        break;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(uh1Var2, j);
                    Class cls16 = c74.a;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        F4 = t70.F(i9);
                        H = t70.H(size2);
                        i7 += H + F4 + size2;
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(uh1Var2, j);
                    Class cls17 = c74.a;
                    size2 = list16.size();
                    if (size2 > 0) {
                        F4 = t70.F(i9);
                        H = t70.H(size2);
                        i7 += H + F4 + size2;
                        break;
                    } else {
                        break;
                    }
                case 43:
                    size2 = c74.h((List) unsafe.getObject(uh1Var2, j));
                    if (size2 > 0) {
                        F4 = t70.F(i9);
                        H = t70.H(size2);
                        i7 += H + F4 + size2;
                        break;
                    } else {
                        break;
                    }
                case 44:
                    size2 = c74.a((List) unsafe.getObject(uh1Var2, j));
                    if (size2 > 0) {
                        F4 = t70.F(i9);
                        H = t70.H(size2);
                        i7 += H + F4 + size2;
                        break;
                    } else {
                        break;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(uh1Var2, j);
                    Class cls18 = c74.a;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        F4 = t70.F(i9);
                        H = t70.H(size2);
                        i7 += H + F4 + size2;
                        break;
                    } else {
                        break;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(uh1Var2, j);
                    Class cls19 = c74.a;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        F4 = t70.F(i9);
                        H = t70.H(size2);
                        i7 += H + F4 + size2;
                        break;
                    } else {
                        break;
                    }
                case 47:
                    size2 = c74.f((List) unsafe.getObject(uh1Var2, j));
                    if (size2 > 0) {
                        F4 = t70.F(i9);
                        H = t70.H(size2);
                        i7 += H + F4 + size2;
                        break;
                    } else {
                        break;
                    }
                case 48:
                    size2 = c74.g((List) unsafe.getObject(uh1Var2, j));
                    if (size2 > 0) {
                        F4 = t70.F(i9);
                        H = t70.H(size2);
                        i7 += H + F4 + size2;
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(uh1Var2, j);
                    z64 m3 = g43Var.m(i5);
                    Class cls20 = c74.a;
                    int size7 = list19.size();
                    if (size7 == 0) {
                        i4 = 0;
                    } else {
                        i4 = 0;
                        for (int i16 = 0; i16 < size7; i16++) {
                            i4 += t70.o(i9, (p0) list19.get(i16), m3);
                        }
                    }
                    i7 += i4;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(uh1Var2, j);
                    Object obj2 = g43Var.b[(i5 / 3) * 2];
                    g43Var.m.getClass();
                    y13 y13Var = (y13) object3;
                    x13 x13Var = (x13) obj2;
                    if (!y13Var.isEmpty()) {
                        F = 0;
                        for (Map.Entry entry : y13Var.entrySet()) {
                            Object key = entry.getKey();
                            Object value = entry.getValue();
                            x13Var.getClass();
                            F += t70.t(x13.a(x13Var.a, key, value)) + t70.F(i9);
                        }
                        i7 += F;
                        break;
                    }
                    F = 0;
                    i7 += F;
                case 51:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        i2 = t70.i(i9);
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        i2 = t70.n(i9);
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        i2 = t70.r(i9, z(j, uh1Var2));
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        i2 = t70.I(i9, z(j, uh1Var2));
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        i2 = t70.p(i9, y(j, uh1Var2));
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        i2 = t70.m(i9);
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        i2 = t70.l(i9);
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        i2 = t70.f(i9);
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        Object object4 = unsafe.getObject(uh1Var2, j);
                        i7 = (object4 instanceof i20 ? t70.g(i9, (i20) object4) : t70.D(i9, (String) object4)) + i7;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        Object object5 = unsafe.getObject(uh1Var2, j);
                        z64 m4 = g43Var.m(i5);
                        Class cls21 = c74.a;
                        i2 = t70.u(i9, (p0) object5, m4);
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        i2 = t70.g(i9, (i20) unsafe.getObject(uh1Var2, j));
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        i2 = t70.G(i9, y(j, uh1Var2));
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        i2 = t70.j(i9, y(j, uh1Var2));
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        i2 = t70.x(i9);
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        i2 = t70.y(i9);
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        i2 = t70.z(i9, y(j, uh1Var2));
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        i2 = t70.B(i9, z(j, uh1Var2));
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (g43Var.q(i9, i5, uh1Var2)) {
                        i2 = t70.o(i9, (p0) unsafe.getObject(uh1Var2, j), g43Var.m(i5));
                        i7 += i2;
                        break;
                    } else {
                        break;
                    }
            }
            i5 += 3;
        }
    }

    @Override // defpackage.z64
    public final boolean f(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.h) {
            int i7 = this.g[i6];
            int[] iArr = this.a;
            int i8 = iArr[i7];
            int J = J(i7);
            int i9 = iArr[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = o.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i5;
                i = i10;
            } else {
                int i12 = i5;
                i = i4;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & J) == 0 || o(obj, i2, i, i3, i11)) {
                int I = I(J);
                if (I == 9 || I == 17) {
                    if (o(obj, i2, i, i3, i11) && !m(i2).f(h55.h(J & 1048575, obj))) {
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                } else {
                    if (I != 27) {
                        if (I == 60 || I == 68) {
                            if (q(i8, i2, obj) && !m(i2).f(h55.h(J & 1048575, obj))) {
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        } else if (I != 49) {
                            if (I != 50) {
                                continue;
                            } else {
                                Object h = h55.h(J & 1048575, obj);
                                this.m.getClass();
                                y13 y13Var = (y13) h;
                                if (y13Var.isEmpty()) {
                                    continue;
                                } else {
                                    if (((jg5) ((x13) this.b[(i2 / 3) * 2]).a.p).o != kg5.w) {
                                        continue;
                                    } else {
                                        z64 z64Var = null;
                                        for (Object obj2 : y13Var.values()) {
                                            if (z64Var == null) {
                                                z64Var = rw3.c.a(obj2.getClass());
                                            }
                                            if (!z64Var.f(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i6++;
                            i4 = i;
                            i5 = i3;
                        }
                    }
                    List list = (List) h55.h(J & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        z64 m = m(i2);
                        for (int i13 = 0; i13 < list.size(); i13++) {
                            if (m.f(list.get(i13))) {
                            }
                        }
                    }
                    i6++;
                    i4 = i;
                    i5 = i3;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006c, code lost:
    
        if (defpackage.c74.l(defpackage.h55.h(r7, r12), defpackage.h55.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0080, code lost:
    
        if (defpackage.h55.g(r7, r12) == defpackage.h55.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0092, code lost:
    
        if (defpackage.h55.f(r7, r12) == defpackage.h55.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a6, code lost:
    
        if (defpackage.h55.g(r7, r12) == defpackage.h55.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b8, code lost:
    
        if (defpackage.h55.f(r7, r12) == defpackage.h55.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ca, code lost:
    
        if (defpackage.h55.f(r7, r12) == defpackage.h55.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00dc, code lost:
    
        if (defpackage.h55.f(r7, r12) == defpackage.h55.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f2, code lost:
    
        if (defpackage.c74.l(defpackage.h55.h(r7, r12), defpackage.h55.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0108, code lost:
    
        if (defpackage.c74.l(defpackage.h55.h(r7, r12), defpackage.h55.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011e, code lost:
    
        if (defpackage.c74.l(defpackage.h55.h(r7, r12), defpackage.h55.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0132, code lost:
    
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0144, code lost:
    
        if (defpackage.h55.f(r7, r12) == defpackage.h55.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0158, code lost:
    
        if (defpackage.h55.g(r7, r12) == defpackage.h55.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x016a, code lost:
    
        if (defpackage.h55.f(r7, r12) == defpackage.h55.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x017d, code lost:
    
        if (defpackage.h55.g(r7, r12) == defpackage.h55.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0190, code lost:
    
        if (defpackage.h55.g(r7, r12) == defpackage.h55.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01ab, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.h(r7, r12)) == java.lang.Float.floatToIntBits(r5.h(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01c8, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.g(r7, r12)) == java.lang.Double.doubleToLongBits(r5.g(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
    
        if (defpackage.c74.l(defpackage.h55.h(r7, r12), defpackage.h55.h(r7, r13)) != false) goto L105;
     */
    @Override // defpackage.z64
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(defpackage.uh1 r12, defpackage.uh1 r13) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g43.g(uh1, uh1):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x082a A[Catch: all -> 0x0500, TryCatch #1 {all -> 0x0500, blocks: (B:58:0x0825, B:60:0x082a, B:61:0x082f, B:126:0x04fb, B:129:0x0503, B:130:0x051b, B:131:0x0533, B:132:0x054b, B:133:0x0563, B:134:0x057b, B:135:0x0593, B:136:0x05ab, B:137:0x05c3, B:138:0x05eb, B:139:0x060b, B:140:0x062b, B:141:0x064c, B:142:0x066d, B:143:0x0690, B:144:0x06b0, B:145:0x06c9, B:146:0x06f1, B:147:0x0702, B:148:0x0724, B:149:0x0745, B:150:0x0766, B:151:0x0786, B:152:0x07a6, B:153:0x07c5, B:154:0x07e7, B:162:0x0809), top: B:57:0x0825 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0835 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0850 A[LOOP:3: B:75:0x084e->B:76:0x0850, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x085a  */
    @Override // defpackage.z64
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h(java.lang.Object r21, defpackage.r70 r22, defpackage.y51 r23) {
        /*
            Method dump skipped, instructions count: 2296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g43.h(java.lang.Object, r70, y51):void");
    }

    @Override // defpackage.z64
    public final uh1 i() {
        this.j.getClass();
        return ((uh1) this.e).i();
    }

    public final boolean j(uh1 uh1Var, uh1 uh1Var2, int i) {
        return n(i, uh1Var) == n(i, uh1Var2);
    }

    public final void k(int i, Object obj, Object obj2) {
        int i2 = this.a[i];
        if (h55.h(J(i) & 1048575, obj) == null) {
            return;
        }
        l(i);
    }

    public final void l(int i) {
        if (this.b[((i / 3) * 2) + 1] == null) {
            return;
        }
        kp.x();
    }

    public final z64 m(int i) {
        int i2 = (i / 3) * 2;
        Object[] objArr = this.b;
        z64 z64Var = (z64) objArr[i2];
        if (z64Var != null) {
            return z64Var;
        }
        z64 a = rw3.c.a((Class) objArr[i2 + 1]);
        objArr[i2] = a;
        return a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00f1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00f0 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean n(int r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g43.n(int, java.lang.Object):boolean");
    }

    public final boolean o(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? n(i, obj) : (i3 & i4) != 0;
    }

    public final boolean q(int i, int i2, Object obj) {
        return h55.f((long) (this.a[i2 + 2] & 1048575), obj) == i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        r9.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a0, code lost:
    
        r10.i(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a3, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(java.lang.Object r8, int r9, java.lang.Object r10, defpackage.y51 r11, defpackage.r70 r12) {
        /*
            r7 = this;
            int r9 = r7.J(r9)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r9 = r9 & r0
            long r0 = (long) r9
            java.lang.Object r9 = defpackage.h55.h(r0, r8)
            z13 r7 = r7.m
            if (r9 != 0) goto L1e
            r7.getClass()
            y13 r9 = defpackage.y13.p
            y13 r9 = r9.b()
            defpackage.h55.o(r0, r8, r9)
            goto L35
        L1e:
            r7.getClass()
            r2 = r9
            y13 r2 = (defpackage.y13) r2
            boolean r2 = r2.o
            if (r2 != 0) goto L35
            y13 r2 = defpackage.y13.p
            y13 r2 = r2.b()
            defpackage.z13.a(r2, r9)
            defpackage.h55.o(r0, r8, r2)
            r9 = r2
        L35:
            r7.getClass()
            y13 r9 = (defpackage.y13) r9
            x13 r10 = (defpackage.x13) r10
            sk r7 = r10.a
            r8 = 2
            r12.y(r8)
            java.lang.Object r10 = r12.d
            q70 r10 = (defpackage.q70) r10
            int r0 = r10.A()
            int r0 = r10.j(r0)
            java.lang.Object r1 = r7.q
            java.lang.String r2 = ""
            r3 = r1
        L53:
            int r4 = r12.a()     // Catch: java.lang.Throwable -> L77
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L9d
            boolean r5 = r10.d()     // Catch: java.lang.Throwable -> L77
            if (r5 == 0) goto L63
            goto L9d
        L63:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L86
            if (r4 == r8) goto L79
            boolean r4 = r12.z()     // Catch: java.lang.Throwable -> L77 defpackage.ea2 -> L90
            if (r4 == 0) goto L71
            goto L53
        L71:
            fa2 r4 = new fa2     // Catch: java.lang.Throwable -> L77 defpackage.ea2 -> L90
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L77 defpackage.ea2 -> L90
            throw r4     // Catch: java.lang.Throwable -> L77 defpackage.ea2 -> L90
        L77:
            r7 = move-exception
            goto La4
        L79:
            java.lang.Object r4 = r7.p     // Catch: java.lang.Throwable -> L77 defpackage.ea2 -> L90
            jg5 r4 = (defpackage.jg5) r4     // Catch: java.lang.Throwable -> L77 defpackage.ea2 -> L90
            java.lang.Class r5 = r1.getClass()     // Catch: java.lang.Throwable -> L77 defpackage.ea2 -> L90
            java.lang.Object r3 = r12.k(r4, r5, r11)     // Catch: java.lang.Throwable -> L77 defpackage.ea2 -> L90
            goto L53
        L86:
            java.lang.Object r4 = r7.o     // Catch: java.lang.Throwable -> L77 defpackage.ea2 -> L90
            jg5 r4 = (defpackage.jg5) r4     // Catch: java.lang.Throwable -> L77 defpackage.ea2 -> L90
            r5 = 0
            java.lang.Object r2 = r12.k(r4, r5, r5)     // Catch: java.lang.Throwable -> L77 defpackage.ea2 -> L90
            goto L53
        L90:
            boolean r4 = r12.z()     // Catch: java.lang.Throwable -> L77
            if (r4 == 0) goto L97
            goto L53
        L97:
            fa2 r7 = new fa2     // Catch: java.lang.Throwable -> L77
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L77
            throw r7     // Catch: java.lang.Throwable -> L77
        L9d:
            r9.put(r2, r3)     // Catch: java.lang.Throwable -> L77
            r10.i(r0)
            return
        La4:
            r10.i(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g43.r(java.lang.Object, int, java.lang.Object, y51, r70):void");
    }

    public final void s(int i, Object obj, Object obj2) {
        if (n(i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.a[i] + " is present but null: " + obj2);
            }
            z64 m = m(i);
            if (!n(i, obj)) {
                if (p(object)) {
                    uh1 i2 = m.i();
                    m.c(i2, object);
                    unsafe.putObject(obj, J, i2);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                G(i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                uh1 i3 = m.i();
                m.c(i3, object2);
                unsafe.putObject(obj, J, i3);
                object2 = i3;
            }
            m.c(object2, object);
        }
    }

    public final void t(int i, Object obj, Object obj2) {
        int[] iArr = this.a;
        int i2 = iArr[i];
        if (q(i2, i, obj2)) {
            long J = J(i) & 1048575;
            Unsafe unsafe = o;
            Object object = unsafe.getObject(obj2, J);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2);
            }
            z64 m = m(i);
            if (!q(i2, i, obj)) {
                if (p(object)) {
                    uh1 i3 = m.i();
                    m.c(i3, object);
                    unsafe.putObject(obj, J, i3);
                } else {
                    unsafe.putObject(obj, J, object);
                }
                H(i2, i, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, J);
            if (!p(object2)) {
                uh1 i4 = m.i();
                m.c(i4, object2);
                unsafe.putObject(obj, J, i4);
                object2 = i4;
            }
            m.c(object2, object);
        }
    }

    public final Object u(int i, Object obj) {
        z64 m = m(i);
        long J = J(i) & 1048575;
        if (!n(i, obj)) {
            return m.i();
        }
        Object object = o.getObject(obj, J);
        if (p(object)) {
            return object;
        }
        uh1 i2 = m.i();
        if (object != null) {
            m.c(i2, object);
        }
        return i2;
    }

    public final Object v(int i, int i2, Object obj) {
        z64 m = m(i2);
        if (!q(i, i2, obj)) {
            return m.i();
        }
        Object object = o.getObject(obj, J(i2) & 1048575);
        if (p(object)) {
            return object;
        }
        uh1 i3 = m.i();
        if (object != null) {
            m.c(i3, object);
        }
        return i3;
    }
}
