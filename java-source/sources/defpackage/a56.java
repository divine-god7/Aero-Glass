package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class a56 {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static final void a(final si1 si1Var, final ab0 ab0Var, ih1 ih1Var, final int i) {
        int i2;
        ey3 u;
        pg1 pg1Var;
        si1Var.getClass();
        ih1Var.e0(389474273);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(si1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 32 : 16;
        }
        final byte b2 = 1;
        final byte b3 = 0;
        if (!ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            ih1Var.X();
        } else {
            if (!(si1Var instanceof nr4)) {
                ih1Var.d0(2121535609);
                ab0Var.f(ih1Var, Integer.valueOf((i2 >> 3) & 14));
                ih1Var.q(false);
                u = ih1Var.u();
                if (u != null) {
                    pg1Var = new pg1() { // from class: dk4
                        @Override // defpackage.pg1
                        public final Object f(Object obj, Object obj2) {
                            byte b4 = b3;
                            t45 t45Var = t45.a;
                            int i3 = i;
                            ab0 ab0Var2 = ab0Var;
                            si1 si1Var2 = si1Var;
                            ih1 ih1Var2 = (ih1) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case u42.s /* 0 */:
                                    a56.a(si1Var2, ab0Var2, ih1Var2, e44.Z(i3 | 1));
                                    break;
                                default:
                                    a56.a(si1Var2, ab0Var2, ih1Var2, e44.Z(i3 | 1));
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    u.d = pg1Var;
                }
                return;
            }
            ih1Var.d0(2121574049);
            ih1Var.q(false);
            xi1 xi1Var = (xi1) ih1Var.j(kl1.a);
            kl1.a(mo1.o, xi1Var.a, xi1Var.c.h(), (wl1) xi1Var.d.getValue(), (jp1) xi1Var.e.getValue(), ab0Var, ih1Var, ((i2 << 12) & 458752) | 6, 0);
        }
        u = ih1Var.u();
        if (u != null) {
            pg1Var = new pg1() { // from class: dk4
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    byte b4 = b2;
                    t45 t45Var = t45.a;
                    int i3 = i;
                    ab0 ab0Var2 = ab0Var;
                    si1 si1Var2 = si1Var;
                    ih1 ih1Var2 = (ih1) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case u42.s /* 0 */:
                            a56.a(si1Var2, ab0Var2, ih1Var2, e44.Z(i3 | 1));
                            break;
                        default:
                            a56.a(si1Var2, ab0Var2, ih1Var2, e44.Z(i3 | 1));
                            break;
                    }
                    return t45Var;
                }
            };
            u.d = pg1Var;
        }
    }

    public static byte[] b(zv0[] zv0VarArr, byte[] bArr) {
        int i = 0;
        int i2 = 0;
        for (zv0 zv0Var : zv0VarArr) {
            i2 += ((((zv0Var.g * 2) + 7) & (-8)) / 8) + (zv0Var.e * 2) + c(zv0Var.a, zv0Var.b, bArr).getBytes(StandardCharsets.UTF_8).length + 16 + zv0Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i2);
        if (Arrays.equals(bArr, m56.c)) {
            int length = zv0VarArr.length;
            while (i < length) {
                zv0 zv0Var2 = zv0VarArr[i];
                l(byteArrayOutputStream, zv0Var2, c(zv0Var2.a, zv0Var2.b, bArr));
                k(byteArrayOutputStream, zv0Var2);
                i++;
            }
        } else {
            for (zv0 zv0Var3 : zv0VarArr) {
                l(byteArrayOutputStream, zv0Var3, c(zv0Var3.a, zv0Var3.b, bArr));
            }
            int length2 = zv0VarArr.length;
            while (i < length2) {
                k(byteArrayOutputStream, zv0VarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == i2) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i2);
    }

    public static String c(String str, String str2, byte[] bArr) {
        byte[] bArr2 = m56.e;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = m56.d;
        String str3 = (equals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(str3)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(str3)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return ru3.q(new StringBuilder(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static int[] d(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += (int) sv6.d(byteArrayInputStream, 2);
            iArr[i3] = i2;
        }
        return iArr;
    }

    public static zv0[] e(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, zv0[] zv0VarArr) {
        byte[] bArr3 = m56.f;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, m56.g)) {
                kp.w("Unsupported meta version");
                return null;
            }
            int d = (int) sv6.d(fileInputStream, 2);
            byte[] c = sv6.c(fileInputStream, (int) sv6.d(fileInputStream, 4), (int) sv6.d(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                kp.w("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
            try {
                zv0[] g = g(byteArrayInputStream, bArr2, d, zv0VarArr);
                byteArrayInputStream.close();
                return g;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(m56.a, bArr2)) {
            kp.w("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            kp.w("Unsupported meta version");
            return null;
        }
        int d2 = (int) sv6.d(fileInputStream, 1);
        byte[] c2 = sv6.c(fileInputStream, (int) sv6.d(fileInputStream, 4), (int) sv6.d(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            kp.w("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(c2);
        try {
            zv0[] f = f(byteArrayInputStream2, d2, zv0VarArr);
            byteArrayInputStream2.close();
            return f;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static zv0[] f(ByteArrayInputStream byteArrayInputStream, int i, zv0[] zv0VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new zv0[0];
        }
        if (i != zv0VarArr.length) {
            kp.w("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int d = (int) sv6.d(byteArrayInputStream, 2);
            iArr[i2] = (int) sv6.d(byteArrayInputStream, 2);
            strArr[i2] = new String(sv6.b(byteArrayInputStream, d), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            zv0 zv0Var = zv0VarArr[i3];
            if (!zv0Var.b.equals(strArr[i3])) {
                kp.w("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i4 = iArr[i3];
            zv0Var.e = i4;
            zv0Var.h = d(byteArrayInputStream, i4);
        }
        return zv0VarArr;
    }

    public static zv0[] g(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, zv0[] zv0VarArr) {
        zv0 zv0Var;
        if (byteArrayInputStream.available() == 0) {
            return new zv0[0];
        }
        if (i != zv0VarArr.length) {
            kp.w("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            sv6.d(byteArrayInputStream, 2);
            String str = new String(sv6.b(byteArrayInputStream, (int) sv6.d(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long d = sv6.d(byteArrayInputStream, 4);
            int d2 = (int) sv6.d(byteArrayInputStream, 2);
            if (zv0VarArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                for (int i3 = 0; i3 < zv0VarArr.length; i3++) {
                    if (zv0VarArr[i3].b.equals(substring)) {
                        zv0Var = zv0VarArr[i3];
                        break;
                    }
                }
            }
            zv0Var = null;
            if (zv0Var == null) {
                kp.w("Missing profile key: ".concat(str));
                return null;
            }
            zv0Var.d = d;
            int[] d3 = d(byteArrayInputStream, d2);
            if (Arrays.equals(bArr, m56.e)) {
                zv0Var.e = d2;
                zv0Var.h = d3;
            }
        }
        return zv0VarArr;
    }

    public static zv0[] h(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, m56.b)) {
            kp.w("Unsupported version");
            return null;
        }
        int d = (int) sv6.d(fileInputStream, 1);
        byte[] c = sv6.c(fileInputStream, (int) sv6.d(fileInputStream, 4), (int) sv6.d(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            kp.w("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(c);
        try {
            zv0[] i = i(byteArrayInputStream, str, d);
            byteArrayInputStream.close();
            return i;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static zv0[] i(ByteArrayInputStream byteArrayInputStream, String str, int i) {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new zv0[0];
        }
        zv0[] zv0VarArr = new zv0[i];
        for (int i3 = 0; i3 < i; i3++) {
            int d = (int) sv6.d(byteArrayInputStream, 2);
            int d2 = (int) sv6.d(byteArrayInputStream, 2);
            zv0VarArr[i3] = new zv0(str, new String(sv6.b(byteArrayInputStream, d), StandardCharsets.UTF_8), sv6.d(byteArrayInputStream, 4), d2, (int) sv6.d(byteArrayInputStream, 4), (int) sv6.d(byteArrayInputStream, 4), new int[d2], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            zv0 zv0Var = zv0VarArr[i4];
            int available = byteArrayInputStream.available();
            int i5 = zv0Var.f;
            int i6 = zv0Var.g;
            TreeMap treeMap = zv0Var.i;
            int i7 = available - i5;
            int i8 = i2;
            while (byteArrayInputStream.available() > i7) {
                i8 += (int) sv6.d(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i8), 1);
                int d3 = (int) sv6.d(byteArrayInputStream, 2);
                while (d3 > 0) {
                    sv6.d(byteArrayInputStream, 2);
                    int d4 = (int) sv6.d(byteArrayInputStream, 1);
                    if (d4 != 6 && d4 != 7) {
                        while (d4 > 0) {
                            sv6.d(byteArrayInputStream, 1);
                            int i9 = i2;
                            int i10 = i4;
                            for (int d5 = (int) sv6.d(byteArrayInputStream, 1); d5 > 0; d5--) {
                                sv6.d(byteArrayInputStream, 2);
                            }
                            d4--;
                            i2 = i9;
                            i4 = i10;
                        }
                    }
                    d3--;
                    i2 = i2;
                    i4 = i4;
                }
            }
            int i11 = i2;
            int i12 = i4;
            if (byteArrayInputStream.available() != i7) {
                kp.w("Read too much data during profile line parse");
                return null;
            }
            zv0Var.h = d(byteArrayInputStream, zv0Var.e);
            BitSet valueOf = BitSet.valueOf(sv6.b(byteArrayInputStream, (((i6 * 2) + 7) & (-8)) / 8));
            for (int i13 = i11; i13 < i6; i13++) {
                int i14 = valueOf.get(i13) ? 2 : i11;
                if (valueOf.get(i13 + i6)) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (num == null) {
                        num = Integer.valueOf(i11);
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(i14 | num.intValue()));
                }
            }
            i4 = i12 + 1;
            i2 = i11;
        }
        return zv0VarArr;
    }

    /* JADX WARN: Finally extract failed */
    public static boolean j(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, zv0[] zv0VarArr) {
        int i;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = m56.a;
        int i2 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = m56.b;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] b2 = b(zv0VarArr, bArr3);
                sv6.e(byteArrayOutputStream, zv0VarArr.length, 1);
                sv6.e(byteArrayOutputStream, b2.length, 4);
                byte[] a2 = sv6.a(b2);
                sv6.e(byteArrayOutputStream, a2.length, 4);
                byteArrayOutputStream.write(a2);
                return true;
            }
            byte[] bArr4 = m56.d;
            if (Arrays.equals(bArr, bArr4)) {
                sv6.e(byteArrayOutputStream, zv0VarArr.length, 1);
                for (zv0 zv0Var : zv0VarArr) {
                    int size = zv0Var.i.size() * 4;
                    String c = c(zv0Var.a, zv0Var.b, bArr4);
                    Charset charset = StandardCharsets.UTF_8;
                    sv6.f(byteArrayOutputStream, c.getBytes(charset).length);
                    sv6.f(byteArrayOutputStream, zv0Var.h.length);
                    sv6.e(byteArrayOutputStream, size, 4);
                    sv6.e(byteArrayOutputStream, zv0Var.c, 4);
                    byteArrayOutputStream.write(c.getBytes(charset));
                    Iterator it = zv0Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        sv6.f(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        sv6.f(byteArrayOutputStream, 0);
                    }
                    for (int i3 : zv0Var.h) {
                        sv6.f(byteArrayOutputStream, i3);
                    }
                }
                return true;
            }
            byte[] bArr5 = m56.c;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] b3 = b(zv0VarArr, bArr5);
                sv6.e(byteArrayOutputStream, zv0VarArr.length, 1);
                sv6.e(byteArrayOutputStream, b3.length, 4);
                byte[] a3 = sv6.a(b3);
                sv6.e(byteArrayOutputStream, a3.length, 4);
                byteArrayOutputStream.write(a3);
                return true;
            }
            byte[] bArr6 = m56.e;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            sv6.f(byteArrayOutputStream, zv0VarArr.length);
            for (zv0 zv0Var2 : zv0VarArr) {
                String str = zv0Var2.a;
                TreeMap treeMap = zv0Var2.i;
                String c2 = c(str, zv0Var2.b, bArr6);
                Charset charset2 = StandardCharsets.UTF_8;
                sv6.f(byteArrayOutputStream, c2.getBytes(charset2).length);
                sv6.f(byteArrayOutputStream, treeMap.size());
                sv6.f(byteArrayOutputStream, zv0Var2.h.length);
                sv6.e(byteArrayOutputStream, zv0Var2.c, 4);
                byteArrayOutputStream.write(c2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    sv6.f(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i4 : zv0Var2.h) {
                    sv6.f(byteArrayOutputStream, i4);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            sv6.f(byteArrayOutputStream2, zv0VarArr.length);
            int i5 = 2;
            int i6 = 2;
            for (zv0 zv0Var3 : zv0VarArr) {
                sv6.e(byteArrayOutputStream2, zv0Var3.c, 4);
                sv6.e(byteArrayOutputStream2, zv0Var3.d, 4);
                sv6.e(byteArrayOutputStream2, zv0Var3.g, 4);
                String c3 = c(zv0Var3.a, zv0Var3.b, bArr2);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = c3.getBytes(charset3).length;
                sv6.f(byteArrayOutputStream2, length2);
                i6 = i6 + 14 + length2;
                byteArrayOutputStream2.write(c3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i6 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i6 + ", does not match actual size " + byteArray.length);
            }
            ol5 ol5Var = new ol5(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(ol5Var);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i7 = 0;
            int i8 = 0;
            while (i7 < zv0VarArr.length) {
                try {
                    zv0 zv0Var4 = zv0VarArr[i7];
                    sv6.f(byteArrayOutputStream3, i7);
                    sv6.f(byteArrayOutputStream3, zv0Var4.e);
                    i8 = i8 + 4 + (zv0Var4.e * i5);
                    int[] iArr = zv0Var4.h;
                    int length3 = iArr.length;
                    int i9 = i2;
                    while (i2 < length3) {
                        int i10 = iArr[i2];
                        sv6.f(byteArrayOutputStream3, i10 - i9);
                        i2++;
                        i5 = i5;
                        i9 = i10;
                    }
                    i7++;
                    i2 = 0;
                } catch (Throwable th) {
                }
            }
            int i11 = i5;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i8 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i8 + ", does not match actual size " + byteArray2.length);
            }
            ol5 ol5Var2 = new ol5(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(ol5Var2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i12 = 0;
            int i13 = 0;
            while (i12 < zv0VarArr.length) {
                try {
                    zv0 zv0Var5 = zv0VarArr[i12];
                    Iterator it3 = zv0Var5.i.entrySet().iterator();
                    int i14 = 0;
                    while (it3.hasNext()) {
                        i14 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        m(byteArrayOutputStream4, i14, zv0Var5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            n(byteArrayOutputStream4, zv0Var5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            sv6.f(byteArrayOutputStream3, i12);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i15 = i13 + 6;
                            ArrayList arrayList4 = arrayList3;
                            sv6.e(byteArrayOutputStream3, length4, 4);
                            sv6.f(byteArrayOutputStream3, i14);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i13 = i15 + length4;
                            i12++;
                            arrayList3 = arrayList4;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i13 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray5.length);
            }
            ol5 ol5Var3 = new ol5(4, byteArray5, true);
            byteArrayOutputStream3.close();
            arrayList2.add(ol5Var3);
            long size2 = 12 + (arrayList2.size() * 16);
            sv6.e(byteArrayOutputStream, arrayList2.size(), 4);
            int i16 = 0;
            while (i16 < arrayList2.size()) {
                ol5 ol5Var4 = (ol5) arrayList2.get(i16);
                int i17 = ol5Var4.a;
                byte[] bArr7 = ol5Var4.b;
                int i18 = i11;
                if (i17 == 1) {
                    i = 0;
                } else if (i17 == i18) {
                    i = 1;
                } else if (i17 == 3) {
                    i = i18;
                } else if (i17 == 4) {
                    i = 3;
                } else {
                    if (i17 != 5) {
                        throw null;
                    }
                    i = 4;
                }
                sv6.e(byteArrayOutputStream, i, 4);
                sv6.e(byteArrayOutputStream, size2, 4);
                if (ol5Var4.c) {
                    long length5 = bArr7.length;
                    byte[] a4 = sv6.a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(a4);
                    sv6.e(byteArrayOutputStream, a4.length, 4);
                    sv6.e(byteArrayOutputStream, length5, 4);
                    length = a4.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    sv6.e(byteArrayOutputStream, bArr7.length, 4);
                    sv6.e(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i16++;
                arrayList5 = arrayList;
                i11 = i18;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i19 = 0; i19 < arrayList6.size(); i19++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i19));
            }
            return true;
        } catch (Throwable th3) {
            try {
                byteArrayOutputStream2.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, zv0 zv0Var) {
        n(byteArrayOutputStream, zv0Var);
        int i = zv0Var.g;
        int[] iArr = zv0Var.h;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            sv6.f(byteArrayOutputStream, i4 - i3);
            i2++;
            i3 = i4;
        }
        byte[] bArr = new byte[(((i * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : zv0Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i5 = intValue / 8;
                bArr[i5] = (byte) (bArr[i5] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i6 = intValue + i;
                int i7 = i6 / 8;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, zv0 zv0Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        sv6.f(byteArrayOutputStream, str.getBytes(charset).length);
        sv6.f(byteArrayOutputStream, zv0Var.e);
        sv6.e(byteArrayOutputStream, zv0Var.f, 4);
        sv6.e(byteArrayOutputStream, zv0Var.c, 4);
        sv6.e(byteArrayOutputStream, zv0Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void m(ByteArrayOutputStream byteArrayOutputStream, int i, zv0 zv0Var) {
        int i2 = zv0Var.g;
        byte[] bArr = new byte[(((Integer.bitCount(i & (-2)) * i2) + 7) & (-8)) / 8];
        for (Map.Entry entry : zv0Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i3 = 0;
            for (int i4 = 1; i4 <= 4; i4 <<= 1) {
                if (i4 != 1 && (i4 & i) != 0) {
                    if ((i4 & intValue2) == i4) {
                        int i5 = (i3 * i2) + intValue;
                        int i6 = i5 / 8;
                        bArr[i6] = (byte) ((1 << (i5 % 8)) | bArr[i6]);
                    }
                    i3++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void n(ByteArrayOutputStream byteArrayOutputStream, zv0 zv0Var) {
        int i = 0;
        for (Map.Entry entry : zv0Var.i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                sv6.f(byteArrayOutputStream, intValue - i);
                sv6.f(byteArrayOutputStream, 0);
                i = intValue;
            }
        }
    }
}
