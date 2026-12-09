package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tw3 implements fc3 {
    public static final Charset e = Charset.forName("UTF-8");
    public static final c71 f;
    public static final c71 g;
    public static final jc2 h;
    public OutputStream a;
    public final HashMap b;
    public final HashMap c;
    public final vw3 d = new vw3(this, (byte) 0);

    static {
        lq lqVar = new lq(1);
        HashMap hashMap = new HashMap();
        hashMap.put(qw3.class, lqVar);
        f = new c71("key", ge.k(hashMap));
        lq lqVar2 = new lq(2);
        HashMap hashMap2 = new HashMap();
        hashMap2.put(qw3.class, lqVar2);
        g = new c71("value", ge.k(hashMap2));
        h = new jc2((byte) 1);
    }

    public tw3(ByteArrayOutputStream byteArrayOutputStream, HashMap hashMap, HashMap hashMap2) {
        this.a = byteArrayOutputStream;
        this.b = hashMap;
        this.c = hashMap2;
    }

    public static int k(c71 c71Var) {
        qw3 qw3Var = (qw3) c71Var.b(qw3.class);
        if (qw3Var != null) {
            return qw3Var.tag();
        }
        throw new c41("Field has no @Protobuf config");
    }

    @Override // defpackage.fc3
    public final fc3 a(c71 c71Var, Object obj) {
        i(c71Var, obj, true);
        return this;
    }

    public final void b(c71 c71Var, double d, boolean z) {
        if (z && d == 0.0d) {
            return;
        }
        l((k(c71Var) << 3) | 1);
        this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putDouble(d).array());
    }

    public final void c(c71 c71Var, int i, boolean z) {
        if (z && i == 0) {
            return;
        }
        qw3 qw3Var = (qw3) c71Var.b(qw3.class);
        if (qw3Var == null) {
            throw new c41("Field has no @Protobuf config");
        }
        int ordinal = qw3Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(qw3Var.tag() << 3);
            l(i);
        } else if (ordinal == 1) {
            l(qw3Var.tag() << 3);
            l((i << 1) ^ (i >> 31));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((qw3Var.tag() << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putInt(i).array());
        }
    }

    @Override // defpackage.fc3
    public final fc3 d(c71 c71Var, boolean z) {
        c(c71Var, z ? 1 : 0, true);
        return this;
    }

    @Override // defpackage.fc3
    public final fc3 e(c71 c71Var, int i) {
        c(c71Var, i, true);
        return this;
    }

    @Override // defpackage.fc3
    public final fc3 f(c71 c71Var, double d) {
        b(c71Var, d, true);
        return this;
    }

    @Override // defpackage.fc3
    public final fc3 g(c71 c71Var, long j) {
        h(c71Var, j, true);
        return this;
    }

    public final void h(c71 c71Var, long j, boolean z) {
        if (z && j == 0) {
            return;
        }
        qw3 qw3Var = (qw3) c71Var.b(qw3.class);
        if (qw3Var == null) {
            throw new c41("Field has no @Protobuf config");
        }
        int ordinal = qw3Var.intEncoding().ordinal();
        if (ordinal == 0) {
            l(qw3Var.tag() << 3);
            m(j);
        } else if (ordinal == 1) {
            l(qw3Var.tag() << 3);
            m((j >> 63) ^ (j << 1));
        } else {
            if (ordinal != 2) {
                return;
            }
            l((qw3Var.tag() << 3) | 1);
            this.a.write(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(j).array());
        }
    }

    public final void i(c71 c71Var, Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return;
            }
            l((k(c71Var) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(e);
            l(bytes.length);
            this.a.write(bytes);
            return;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                i(c71Var, it.next(), false);
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                j(h, c71Var, (Map.Entry) it2.next(), false);
            }
            return;
        }
        if (obj instanceof Double) {
            b(c71Var, ((Double) obj).doubleValue(), z);
            return;
        }
        if (obj instanceof Float) {
            float floatValue = ((Float) obj).floatValue();
            if (z && floatValue == 0.0f) {
                return;
            }
            l((k(c71Var) << 3) | 5);
            this.a.write(ByteBuffer.allocate(4).order(ByteOrder.LITTLE_ENDIAN).putFloat(floatValue).array());
            return;
        }
        if (obj instanceof Number) {
            h(c71Var, ((Number) obj).longValue(), z);
            return;
        }
        if (obj instanceof Boolean) {
            c(c71Var, ((Boolean) obj).booleanValue() ? 1 : 0, z);
            return;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return;
            }
            l((k(c71Var) << 3) | 2);
            l(bArr.length);
            this.a.write(bArr);
            return;
        }
        ec3 ec3Var = (ec3) this.b.get(obj.getClass());
        if (ec3Var != null) {
            j(ec3Var, c71Var, obj, z);
            return;
        }
        d65 d65Var = (d65) this.c.get(obj.getClass());
        if (d65Var != null) {
            vw3 vw3Var = this.d;
            vw3Var.b = false;
            vw3Var.d = c71Var;
            vw3Var.c = z;
            d65Var.a(obj, vw3Var);
            return;
        }
        if (obj instanceof wz2) {
            c(c71Var, ((wz2) obj).o, true);
        } else if (obj instanceof Enum) {
            c(c71Var, ((Enum) obj).ordinal(), true);
        } else {
            j(w56.o, c71Var, obj, z);
        }
    }

    public final void j(ec3 ec3Var, c71 c71Var, Object obj, boolean z) {
        yp2 yp2Var = new yp2((byte) 0);
        yp2Var.p = 0L;
        try {
            OutputStream outputStream = this.a;
            this.a = yp2Var;
            try {
                ec3Var.a(obj, this);
                this.a = outputStream;
                long j = yp2Var.p;
                yp2Var.close();
                if (z && j == 0) {
                    return;
                }
                l((k(c71Var) << 3) | 2);
                m(j);
                ec3Var.a(obj, this);
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                yp2Var.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final void l(int i) {
        while (true) {
            long j = i & (-128);
            OutputStream outputStream = this.a;
            if (j == 0) {
                outputStream.write(i & 127);
                return;
            } else {
                outputStream.write((i & 127) | 128);
                i >>>= 7;
            }
        }
    }

    public final void m(long j) {
        while (true) {
            long j2 = (-128) & j;
            OutputStream outputStream = this.a;
            if (j2 == 0) {
                outputStream.write(((int) j) & 127);
                return;
            } else {
                outputStream.write((((int) j) & 127) | 128);
                j >>>= 7;
            }
        }
    }
}
