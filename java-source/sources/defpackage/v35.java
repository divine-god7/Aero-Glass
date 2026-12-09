package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class v35 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final y8 b;
    public volatile int c = 0;

    public v35(y8 y8Var, int i) {
        this.b = y8Var;
        this.a = i;
    }

    public final int a(int i) {
        m43 b = b();
        int a = b.a(16);
        if (a == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) b.r;
        int i2 = a + b.o;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final m43 b() {
        ThreadLocal threadLocal = d;
        m43 m43Var = (m43) threadLocal.get();
        if (m43Var == null) {
            m43Var = new m43();
            threadLocal.set(m43Var);
        }
        n43 n43Var = (n43) this.b.a;
        int a = n43Var.a(6);
        if (a != 0) {
            int i = a + n43Var.o;
            int i2 = (this.a * 4) + ((ByteBuffer) n43Var.r).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) n43Var.r).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) n43Var.r;
            m43Var.r = byteBuffer;
            if (byteBuffer != null) {
                m43Var.o = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                m43Var.p = i4;
                m43Var.q = ((ByteBuffer) m43Var.r).getShort(i4);
                return m43Var;
            }
            m43Var.o = 0;
            m43Var.p = 0;
            m43Var.q = 0;
        }
        return m43Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        m43 b = b();
        int a = b.a(4);
        sb.append(Integer.toHexString(a != 0 ? ((ByteBuffer) b.r).getInt(a + b.o) : 0));
        sb.append(", codepoints:");
        m43 b2 = b();
        int a2 = b2.a(16);
        if (a2 != 0) {
            int i2 = a2 + b2.o;
            i = ((ByteBuffer) b2.r).getInt(((ByteBuffer) b2.r).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
