package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ko4 extends so4 {
    public static /* synthetic */ int A(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return x(charSequence, str, i, z);
    }

    public static final int B(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            int length = cArr.length;
            if (length == 0) {
                kp.g("Array is empty.");
                return 0;
            }
            if (length == 1) {
                return ((String) charSequence).indexOf(cArr[0], i);
            }
            kp.q("Array has more than one element.");
            return 0;
        }
        if (i < 0) {
            i = 0;
        }
        int length2 = charSequence.length() - 1;
        if (i > length2) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (or4.r(c, charAt, z)) {
                    return i;
                }
            }
            if (i == length2) {
                return -1;
            }
            i++;
        }
    }

    public static boolean C(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!or4.H(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static List D(CharSequence charSequence) {
        es2 es2Var = new es2(charSequence);
        if (!es2Var.hasNext()) {
            return s31.o;
        }
        Object next = es2Var.next();
        if (!es2Var.hasNext()) {
            return w70.Q(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (es2Var.hasNext()) {
            arrayList.add(es2Var.next());
        }
        return arrayList;
    }

    public static String E(int i, String str) {
        CharSequence charSequence;
        str.getClass();
        if (i < 0) {
            kp.q(ru3.k(i, "Desired length ", " is less than zero."));
            return null;
        }
        if (i <= str.length()) {
            charSequence = str.subSequence(0, str.length());
        } else {
            StringBuilder sb = new StringBuilder(i);
            int length = i - str.length();
            int i2 = 1;
            if (1 <= length) {
                while (true) {
                    sb.append('0');
                    if (i2 == length) {
                        break;
                    }
                    i2++;
                }
            }
            sb.append((CharSequence) str);
            charSequence = sb;
        }
        return charSequence.toString();
    }

    public static final boolean F(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!or4.r(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String G(String str, String str2) {
        str.getClass();
        return str.startsWith(str2) ? str.substring(str2.length()) : str;
    }

    public static String H(String str, String str2) {
        str.getClass();
        return v(str, str2) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static final void I(int i) {
        if (i >= 0) {
            return;
        }
        k64.a(ru3.j(i, "Limit must be non-negative, but was "));
    }

    public static final List J(String str, CharSequence charSequence, int i) {
        I(i);
        int x = x(charSequence, str, 0, false);
        if (x == -1 || i == 1) {
            return w70.Q(charSequence.toString());
        }
        boolean z = i > 0;
        int i2 = 10;
        if (z && i <= 10) {
            i2 = i;
        }
        ArrayList arrayList = new ArrayList(i2);
        int i3 = 0;
        do {
            arrayList.add(charSequence.subSequence(i3, x).toString());
            i3 = str.length() + x;
            if (z && arrayList.size() == i - 1) {
                break;
            }
            x = x(charSequence, str, i3, false);
        } while (x != -1);
        arrayList.add(charSequence.subSequence(i3, charSequence.length()).toString());
        return arrayList;
    }

    public static List K(CharSequence charSequence, char[] cArr, int i) {
        int i2 = (i & 4) != 0 ? 0 : 2;
        charSequence.getClass();
        byte b = 1;
        if (cArr.length == 1) {
            return J(String.valueOf(cArr[0]), charSequence, i2);
        }
        I(i2);
        j62 j62Var = new j62(new xr0(charSequence, i2, new pw2(cArr, (byte) 26)), b);
        ArrayList arrayList = new ArrayList(w70.s(j62Var, 10));
        Iterator it = j62Var.iterator();
        while (true) {
            wr0 wr0Var = (wr0) it;
            if (!wr0Var.hasNext()) {
                return arrayList;
            }
            w82 w82Var = (w82) wr0Var.next();
            w82Var.getClass();
            arrayList.add(charSequence.subSequence(w82Var.o, w82Var.p + 1).toString());
        }
    }

    public static List L(String str, String[] strArr, int i) {
        int i2 = (i & 4) != 0 ? 0 : 2;
        str.getClass();
        byte b = 1;
        if (strArr.length == 1) {
            String str2 = strArr[0];
            if (str2.length() > 0) {
                return J(str2, str, i2);
            }
        }
        I(i2);
        List asList = Arrays.asList(strArr);
        asList.getClass();
        j62 j62Var = new j62(new xr0(str, i2, new iz4(asList, (byte) 6)), b);
        ArrayList arrayList = new ArrayList(w70.s(j62Var, 10));
        Iterator it = j62Var.iterator();
        while (true) {
            wr0 wr0Var = (wr0) it;
            if (!wr0Var.hasNext()) {
                return arrayList;
            }
            w82 w82Var = (w82) wr0Var.next();
            w82Var.getClass();
            arrayList.add(str.subSequence(w82Var.o, w82Var.p + 1).toString());
        }
    }

    public static String M(String str, String str2, String str3) {
        int A = A(str, str2, 0, false, 6);
        return A == -1 ? str3 : str.substring(str2.length() + A, str.length());
    }

    public static String N(String str, char c) {
        str.getClass();
        str.getClass();
        int lastIndexOf = str.lastIndexOf(c, str.length() - 1);
        return lastIndexOf == -1 ? str : str.substring(lastIndexOf + 1, str.length());
    }

    public static String O(String str, char c) {
        str.getClass();
        str.getClass();
        int z = z(str, c, 0, 6);
        return z == -1 ? str : str.substring(0, z);
    }

    public static CharSequence P(CharSequence charSequence, int i) {
        charSequence.getClass();
        if (i < 0) {
            k64.a(ru3.k(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = charSequence.length();
        if (i > length) {
            i = length;
        }
        return charSequence.subSequence(0, i);
    }

    public static String Q(int i, String str) {
        str.getClass();
        if (i < 0) {
            k64.a(ru3.k(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static Boolean R(String str) {
        str.getClass();
        if (str.equals("true")) {
            return Boolean.TRUE;
        }
        if (str.equals("false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static CharSequence S(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean H = or4.H(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!H) {
                    break;
                }
                length--;
            } else if (H) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    public static boolean t(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            if (A(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (y(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean u(CharSequence charSequence, char c) {
        charSequence.getClass();
        return z(charSequence, c, 0, 2) >= 0;
    }

    public static boolean v(CharSequence charSequence, String str) {
        return charSequence instanceof String ? ((String) charSequence).endsWith(str) : F(charSequence, charSequence.length() - str.length(), str, 0, str.length(), false);
    }

    public static boolean w(String str, char c) {
        return str.length() > 0 && or4.r(str.charAt(str.length() - 1), c, false);
    }

    public static final int x(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? y(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int y(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        u82 u82Var;
        CharSequence charSequence3 = charSequence;
        CharSequence charSequence4 = charSequence2;
        int i3 = i;
        int i4 = i2;
        if (z2) {
            charSequence3.getClass();
            int length = charSequence3.length() - 1;
            if (i3 > length) {
                i3 = length;
            }
            if (i4 < 0) {
                i4 = 0;
            }
            u82Var = new u82(i3, i4, -1);
        } else {
            if (i3 < 0) {
                i3 = 0;
            }
            int length2 = charSequence3.length();
            if (i4 > length2) {
                i4 = length2;
            }
            u82Var = new w82(i3, i4, 1);
        }
        boolean z3 = charSequence3 instanceof String;
        int i5 = u82Var.q;
        int i6 = u82Var.p;
        int i7 = u82Var.o;
        if (z3 && (charSequence4 instanceof String)) {
            if ((i5 > 0 && i7 <= i6) || (i5 < 0 && i6 <= i7)) {
                int i8 = i7;
                while (true) {
                    String str = (String) charSequence4;
                    String str2 = (String) charSequence3;
                    int length3 = str.length();
                    str.getClass();
                    str2.getClass();
                    if (!(!z ? str.regionMatches(0, str2, i8, length3) : str.regionMatches(z, 0, str2, i8, length3))) {
                        if (i8 == i6) {
                            break;
                        }
                        i8 += i5;
                    } else {
                        return i8;
                    }
                }
            }
        } else if ((i5 > 0 && i7 <= i6) || (i5 < 0 && i6 <= i7)) {
            while (!F(charSequence4, 0, charSequence3, i7, charSequence4.length(), z)) {
                if (i7 != i6) {
                    i7 += i5;
                    charSequence3 = charSequence;
                    charSequence4 = charSequence2;
                }
            }
            return i7;
        }
        return -1;
    }

    public static int z(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? B(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }
}
