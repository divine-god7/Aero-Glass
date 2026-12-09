package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ir5 implements Iterable, Serializable {
    public static final hr5 p = new hr5(ms5.a);
    public int o = 0;

    static {
        int i = dr5.a;
    }

    public static hr5 l(byte[] bArr, int i, int i2) {
        try {
            return o(bArr, i, i2);
        } catch (rs5 e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    public static hr5 o(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return p;
        }
        q(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new hr5(bArr2);
    }

    public static int q(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 21);
            sb.append("Beginning index: ");
            sb.append(i);
            sb.append(" < 0");
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (i2 < i) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 44 + String.valueOf(i2).length());
            sb2.append("Beginning index larger than ending index: ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(i2);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 15 + String.valueOf(i3).length());
        sb3.append("End index: ");
        sb3.append(i2);
        sb3.append(" >= ");
        sb3.append(i3);
        throw new IndexOutOfBoundsException(sb3.toString());
    }

    public static /* synthetic */ boolean r(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        int i4 = i + i3;
        q(i, i4, bArr.length);
        q(i2, i3 + i2, bArr2.length);
        while (i < i4) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public abstract byte b(int i);

    public abstract int d();

    public abstract gr5 e(int i, int i2);

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ir5)) {
            return false;
        }
        ir5 ir5Var = (ir5) obj;
        int d = d();
        if (d != ir5Var.d()) {
            return false;
        }
        if (d == 0) {
            return true;
        }
        int i = this.o;
        int i2 = ir5Var.o;
        if (i == 0 || i2 == 0 || i == i2) {
            return i(ir5Var);
        }
        return false;
    }

    public abstract void f(int i, byte[] bArr);

    public abstract void h(ur5 ur5Var);

    public final int hashCode() {
        int i = this.o;
        if (i == 0) {
            int d = d();
            i = j(d, d);
            if (i == 0) {
                i = 1;
            }
            this.o = i;
        }
        return i;
    }

    public abstract boolean i(ir5 ir5Var);

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new f20(this);
    }

    public abstract int j(int i, int i2);

    public final byte[] p() {
        int d = d();
        if (d == 0) {
            return ms5.a;
        }
        byte[] bArr = new byte[d];
        f(d, bArr);
        return bArr;
    }

    public final String toString() {
        String concat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int d = d();
        if (d() <= 50) {
            String[] strArr = mt5.a;
            concat = mt5.a(p());
        } else {
            gr5 e = e(0, 47);
            String[] strArr2 = mt5.a;
            concat = mt5.a(e.p()).concat("...");
        }
        StringBuilder sb = new StringBuilder("<ByteString@");
        sb.append(hexString);
        sb.append(" size=");
        sb.append(d);
        sb.append(" contents=\"");
        return ru3.q(sb, concat, "\">");
    }
}
