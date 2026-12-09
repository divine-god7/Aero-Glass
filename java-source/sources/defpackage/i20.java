package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class i20 implements Iterable, Serializable {
    public static final i20 q = new i20(k92.b);
    public static final h20 r;
    public int o = 0;
    public final byte[] p;

    static {
        r = i5.a() ? new g70((byte) 13) : new av6((byte) 15);
    }

    public i20(byte[] bArr) {
        bArr.getClass();
        this.p = bArr;
    }

    public static int d(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            kp.m(ru3.k(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            kp.m(ru3.i(i, i2, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        kp.m(ru3.i(i2, i3, "End index: ", " >= "));
        return 0;
    }

    public static i20 e(byte[] bArr, int i, int i2) {
        d(i, i + i2, bArr.length);
        return new i20(r.a(bArr, i, i2));
    }

    public byte b(int i) {
        return this.p[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i20) || size() != ((i20) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (!(obj instanceof i20)) {
            return obj.equals(this);
        }
        i20 i20Var = (i20) obj;
        int i = this.o;
        int i2 = i20Var.o;
        if (i != 0 && i2 != 0 && i != i2) {
            return false;
        }
        int size = size();
        if (size > i20Var.size()) {
            throw new IllegalArgumentException("Length too large: " + size + size());
        }
        if (size > i20Var.size()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + size + ", " + i20Var.size());
        }
        byte[] bArr = i20Var.p;
        int h = h() + size;
        int h2 = h();
        int h3 = i20Var.h();
        while (h2 < h) {
            if (this.p[h2] != bArr[h3]) {
                return false;
            }
            h2++;
            h3++;
        }
        return true;
    }

    public void f(int i, byte[] bArr) {
        System.arraycopy(this.p, 0, bArr, 0, i);
    }

    public int h() {
        return 0;
    }

    public final int hashCode() {
        int i = this.o;
        if (i != 0) {
            return i;
        }
        int size = size();
        int h = h();
        int i2 = size;
        for (int i3 = h; i3 < h + size; i3++) {
            i2 = (i2 * 31) + this.p[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.o = i2;
        return i2;
    }

    public byte i(int i) {
        return this.p[i];
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new f20(this);
    }

    public int size() {
        return this.p.length;
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            concat = li6.a(this);
        } else {
            int d = d(0, 47, size());
            concat = li6.a(d == 0 ? q : new g20(this.p, h(), d)).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(size);
        sb.append(" contents=\"");
        return ru3.q(sb, concat, "\">");
    }
}
