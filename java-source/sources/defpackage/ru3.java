package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract /* synthetic */ class ru3 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};

    public static qd2 A(String str) {
        k72.b(str);
        return new qd2();
    }

    public static float B(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) / f4;
    }

    public static float C(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    public static /* synthetic */ int D(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] E(int i) {
        int[] iArr = new int[i];
        System.arraycopy(a, 0, iArr, 0, i);
        return iArr;
    }

    public static /* synthetic */ boolean a(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    public static float b(float f, float f2, float f3, float f4) {
        return ((f - f2) / f3) + f4;
    }

    public static int c(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static qd2 d(String str) {
        h72.c(str);
        return new qd2();
    }

    public static u73 e(ih1 ih1Var) {
        u73 u73Var = new u73();
        ih1Var.m0(u73Var);
        return u73Var;
    }

    public static qm3 f(int i, ih1 ih1Var) {
        qm3 qm3Var = new qm3(i);
        ih1Var.m0(qm3Var);
        return qm3Var;
    }

    public static hn3 g(float f, float f2, float f3, float f4) {
        hn3 hn3Var = new hn3();
        hn3Var.e(f, f2);
        hn3Var.d(f3, f4);
        return hn3Var;
    }

    public static bx3 h(on0 on0Var, int i) {
        return yx0.a(new nn0(on0Var, i, (byte) 0));
    }

    public static String i(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static String j(int i, String str) {
        return str + i;
    }

    public static String k(int i, String str, String str2) {
        return str + i + str2;
    }

    public static String l(ih1 ih1Var, int i, int i2, ih1 ih1Var2, boolean z) {
        ih1Var.d0(i);
        String d = ho4.d(i2, ih1Var2);
        ih1Var.q(z);
        return d;
    }

    public static String m(String str, float f, String str2, float f2, String str3) {
        return str + f + str2 + f2 + str3;
    }

    public static String n(String str, int i, String str2, int i2, String str3) {
        return str + i + str2 + i2 + str3;
    }

    public static String o(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String p(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static String q(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder r(String str, float f, String str2, float f2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(f);
        sb.append(str2);
        sb.append(f2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder s(String str, int i, String str2, int i2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder t(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static void u(int i, ih1 ih1Var, eb0 eb0Var, ih1 ih1Var2) {
        lo4.d(eb0Var, ih1Var, Integer.valueOf(i));
        lo4.c(ih1Var2);
    }

    public static void v(long j, tm3 tm3Var) {
        tm3Var.setValue(new qc3(j));
    }

    public static void w(sk skVar, long j) {
        skVar.i().l();
        skVar.D(j);
    }

    public static void x(hn3 hn3Var, float f, float f2, float f3, float f4) {
        hn3Var.getClass();
        hn3Var.e(f, f2);
        hn3Var.d(f3, f4);
    }

    public static void y(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static float z(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }
}
