package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class br5 {
    protected transient int zza;

    public final byte[] a() {
        try {
            int c = ((ds5) this).c(null);
            if (c == 0) {
                return ms5.a;
            }
            byte[] bArr = new byte[c];
            mr5 mr5Var = new mr5(c, bArr);
            ((ds5) this).f(mr5Var);
            mr5Var.k();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(name.length() + 72);
            ru3.y(sb, "Serializing ", name, " to a ", "byte array");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    public final void b(OutputStream outputStream) {
        ds5 ds5Var = (ds5) this;
        int c = ds5Var.c(null);
        if (c > 4096) {
            c = 4096;
        }
        tr5 tr5Var = new tr5(outputStream, c);
        ds5Var.f(tr5Var);
        if (tr5Var.r > 0) {
            tr5Var.X();
        }
    }

    public abstract int c(jt5 jt5Var);
}
