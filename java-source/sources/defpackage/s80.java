package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class s80 {
    public static final float[] a;
    public static final float[] b;
    public static final m15 c;
    public static final m15 d;
    public static final g34 e;
    public static final g34 f;
    public static final g34 g;
    public static final g34 h;
    public static final g34 i;
    public static final g34 j;
    public static final g34 k;
    public static final g34 l;
    public static final g34 m;
    public static final g34 n;
    public static final g34 o;
    public static final g34 p;
    public static final g34 q;
    public static final g34 r;
    public static final sd2 s;
    public static final sd2 t;
    public static final g34 u;
    public static final g34 v;
    public static final g34 w;
    public static final xc3 x;
    public static final q80[] y;

    static {
        float[] fArr = {0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f};
        a = fArr;
        float[] fArr2 = {0.67f, 0.33f, 0.21f, 0.71f, 0.14f, 0.08f};
        b = fArr2;
        float[] fArr3 = {0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f};
        m15 m15Var = new m15(2.4d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        m15 m15Var2 = new m15(2.2d, 0.9478672985781991d, 0.05213270142180095d, 0.07739938080495357d, 0.04045d);
        m15 m15Var3 = new m15(-3.0d, 2.0d, 2.0d, 5.591816309728916d, 0.28466892d, 0.55991073d, -0.685490157d);
        c = m15Var3;
        m15 m15Var4 = new m15(-2.0d, -1.555223d, 1.860454d, 0.012683313515655966d, 18.8515625d, -18.6875d, 6.277394636015326d);
        d = m15Var4;
        bc5 bc5Var = ux5.g;
        g34 g34Var = new g34("sRGB IEC61966-2.1", fArr, bc5Var, m15Var, 0);
        e = g34Var;
        g34 g34Var2 = new g34("sRGB IEC61966-2.1 (Linear)", fArr, bc5Var, 1.0d, 0.0f, 1.0f, 1);
        f = g34Var2;
        g34 g34Var3 = new g34("scRGB-nl IEC 61966-2-2:2003", fArr, bc5Var, null, new kp((byte) 4), new kp((byte) 5), -0.799f, 2.399f, m15Var, 2);
        g = g34Var3;
        g34 g34Var4 = new g34("scRGB IEC 61966-2-2:2003", fArr, bc5Var, 1.0d, -0.5f, 7.499f, 3);
        h = g34Var4;
        g34 g34Var5 = new g34("Rec. ITU-R BT.709-5", new float[]{0.64f, 0.33f, 0.3f, 0.6f, 0.15f, 0.06f}, bc5Var, new m15(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 4);
        i = g34Var5;
        g34 g34Var6 = new g34("Rec. ITU-R BT.2020-1", new float[]{0.708f, 0.292f, 0.17f, 0.797f, 0.131f, 0.046f}, bc5Var, new m15(2.2222222222222223d, 0.9096697898662786d, 0.09033021013372146d, 0.2222222222222222d, 0.08145d), 5);
        j = g34Var6;
        g34 g34Var7 = new g34("SMPTE RP 431-2-2007 DCI (P3)", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, new bc5(0.314f, 0.351f), 2.6d, 0.0f, 1.0f, 6);
        k = g34Var7;
        g34 g34Var8 = new g34("Display P3", new float[]{0.68f, 0.32f, 0.265f, 0.69f, 0.15f, 0.06f}, bc5Var, m15Var, 7);
        l = g34Var8;
        g34 g34Var9 = new g34("NTSC (1953)", fArr2, ux5.d, new m15(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 8);
        m = g34Var9;
        g34 g34Var10 = new g34("SMPTE-C RGB", new float[]{0.63f, 0.34f, 0.31f, 0.595f, 0.155f, 0.07f}, bc5Var, new m15(2.2222222222222223d, 0.9099181073703367d, 0.09008189262966333d, 0.2222222222222222d, 0.081d), 9);
        n = g34Var10;
        g34 g34Var11 = new g34("Adobe RGB (1998)", new float[]{0.64f, 0.33f, 0.21f, 0.71f, 0.15f, 0.06f}, bc5Var, 2.2d, 0.0f, 1.0f, 10);
        o = g34Var11;
        g34 g34Var12 = new g34("ROMM RGB ISO 22028-2:2013", new float[]{0.7347f, 0.2653f, 0.1596f, 0.8404f, 0.0366f, 1.0E-4f}, ux5.e, new m15(1.8d, 1.0d, 0.0d, 0.0625d, 0.031248d), 11);
        p = g34Var12;
        bc5 bc5Var2 = ux5.f;
        g34 g34Var13 = new g34("SMPTE ST 2065-1:2012 ACES", new float[]{0.7347f, 0.2653f, 0.0f, 1.0f, 1.0E-4f, -0.077f}, bc5Var2, 1.0d, -65504.0f, 65504.0f, 12);
        q = g34Var13;
        g34 g34Var14 = new g34("Academy S-2014-004 ACEScg", new float[]{0.713f, 0.293f, 0.165f, 0.83f, 0.128f, 0.044f}, bc5Var2, 1.0d, -65504.0f, 65504.0f, 13);
        r = g34Var14;
        sd2 sd2Var = new sd2("Generic XYZ", 12884901889L, 14, (byte) 1);
        s = sd2Var;
        sd2 sd2Var2 = new sd2("Generic L*a*b*", 12884901890L, 15, (byte) 0);
        t = sd2Var2;
        g34 g34Var15 = new g34("None", fArr, bc5Var, m15Var2, 16);
        u = g34Var15;
        g34 g34Var16 = new g34("Hybrid Log Gamma encoding", fArr3, bc5Var, null, new kp((byte) 6), new kp((byte) 7), 0.0f, 1.0f, m15Var3, 17);
        v = g34Var16;
        g34 g34Var17 = new g34("Perceptual Quantizer encoding", fArr3, bc5Var, null, new kp((byte) 8), new kp((byte) 9), 0.0f, 1.0f, m15Var4, 18);
        w = g34Var17;
        xc3 xc3Var = new xc3(19, 12884901890L, "Oklab");
        x = xc3Var;
        y = new q80[]{g34Var, g34Var2, g34Var3, g34Var4, g34Var5, g34Var6, g34Var7, g34Var8, g34Var9, g34Var10, g34Var11, g34Var12, g34Var13, g34Var14, sd2Var, sd2Var2, g34Var15, g34Var16, g34Var17, xc3Var};
    }

    public static double a(m15 m15Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = m15Var.b;
        double d6 = m15Var.c;
        double d7 = m15Var.d;
        double d8 = m15Var.e;
        double d9 = m15Var.f;
        double d10 = d5 * d4;
        return (m15Var.g + 1.0d) * d3 * (d10 <= 1.0d ? Math.pow(d10, d6) : Math.exp((d4 - d9) * d7) + d8);
    }

    public static double b(m15 m15Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = 1.0d / m15Var.b;
        double d5 = 1.0d / m15Var.c;
        double d6 = 1.0d / m15Var.d;
        double d7 = m15Var.e;
        double d8 = m15Var.f;
        double d9 = (d2 * d3) / (m15Var.g + 1.0d);
        return d3 * (d9 <= 1.0d ? Math.pow(d9, d5) * d4 : (Math.log(d9 - d7) * d6) + d8);
    }

    public static double c(m15 m15Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = m15Var.b;
        double d6 = m15Var.d;
        double pow = (Math.pow(d4, d6) * m15Var.c) + d5;
        return Math.pow((pow >= 0.0d ? pow : 0.0d) / ((Math.pow(d4, d6) * m15Var.f) + m15Var.e), m15Var.g) * d3;
    }

    public static double d(m15 m15Var, double d2) {
        double d3 = d2 < 0.0d ? -1.0d : 1.0d;
        double d4 = d2 * d3;
        double d5 = -m15Var.b;
        double d6 = m15Var.e;
        double d7 = 1.0d / m15Var.g;
        return Math.pow(Math.max((Math.pow(d4, d7) * d6) + d5, 0.0d) / ((Math.pow(d4, d7) * (-m15Var.f)) + m15Var.c), 1.0d / m15Var.d) * d3;
    }
}
