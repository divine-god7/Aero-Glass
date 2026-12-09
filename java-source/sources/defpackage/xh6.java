package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class xh6 {
    public static final j61 a;
    public static final j61[] b;

    static {
        j61 j61Var = new j61("moduleinstall", 7L);
        a = j61Var;
        b = new j61[]{j61Var};
    }

    public static void a(bv4 bv4Var, au4 au4Var, qv4 qv4Var, ok2 ok2Var, jv4 jv4Var, boolean z, kx3 kx3Var) {
        if (z) {
            int e = aw4.e(bv4Var.b);
            kx3Var.a(e);
            String str = du4.a;
            vy3 b2 = e < qv4Var.a.a.p.length() ? qv4Var.b(e) : e != 0 ? qv4Var.b(e - 1) : new vy3(0.0f, 0.0f, 1.0f, (int) (du4.a(au4Var.b, au4Var.g, au4Var.h) & 4294967295L));
            float f = b2.b;
            float f2 = b2.a;
            long U = ok2Var.U((Float.floatToRawIntBits(f2) << 32) | (Float.floatToRawIntBits(f) & 4294967295L));
            vy3 i = o35.i((Float.floatToRawIntBits(Float.intBitsToFloat((int) (U & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (U >> 32))) << 32), (Float.floatToRawIntBits(b2.c - f2) << 32) | (Float.floatToRawIntBits(b2.d - f) & 4294967295L));
            if (x92.j((jv4) jv4Var.a.b.get(), jv4Var)) {
                jv4Var.b.g(i);
            }
        }
    }
}
