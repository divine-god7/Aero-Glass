package defpackage;

import java.util.zip.Inflater;
import java.util.zip.InflaterInputStream;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zz6 {
    public static final zz6 c = new zz6(kz6.b, zy6.A());
    public final kz6 a;
    public final zy6 b;

    public zz6(kz6 kz6Var, zy6 zy6Var) {
        kz6Var.getClass();
        this.a = kz6Var;
        this.b = zy6Var;
    }

    public static zz6 a(lr5 lr5Var) {
        kz6 a;
        int B = lr5Var.B();
        if (B > 1) {
            StringBuilder sb = new StringBuilder(String.valueOf(B).length() + 44);
            sb.append("Unsupported version: ");
            sb.append(B);
            sb.append(". Current version is: 1");
            throw new rs5(sb.toString());
        }
        lr5Var.B();
        int H = lr5Var.H(lr5Var.z());
        wr5 wr5Var = wr5.a;
        int i = dr5.a;
        zy6 z = zy6.z(lr5Var, wr5.b);
        lr5Var.a(H);
        fz6 fz6Var = new fz6();
        Inflater inflater = fz6Var.o;
        try {
            int z2 = lr5Var.z();
            if (z2 <= 12288) {
                inflater.setInput(lr5Var.e(z2));
                try {
                    a = kz6.a(lr5.h(new bz6(fz6Var)));
                    fz6Var.close();
                    return new zz6(a, z);
                } finally {
                }
            }
            int H2 = lr5Var.H(z2);
            try {
                a = kz6.a(lr5.h(new InflaterInputStream(new bz6(fz6Var, lr5Var), inflater, 4096)));
                inflater.reset();
                int b = lr5Var.b();
                if (b > 0) {
                    lr5Var.g(b);
                }
                lr5Var.a(H2);
                fz6Var.close();
                return new zz6(a, z);
            } finally {
            }
        } catch (Throwable th) {
            try {
                fz6Var.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }
}
