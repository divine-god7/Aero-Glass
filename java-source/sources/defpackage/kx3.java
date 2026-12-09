package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kx3 {
    public static final kx3 d;
    public final /* synthetic */ byte a;
    public final int b;
    public final int c;

    static {
        int i = 0;
        d = new kx3(i, i, (byte) 0);
    }

    public /* synthetic */ kx3(int i, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
    }

    public int a(int i) {
        if (i >= 0 && i <= this.b) {
            mh6.c(i, this.c, i);
        }
        return i;
    }

    public int b(int i) {
        if (i >= 0 && i <= this.c) {
            mh6.d(i, this.b, i);
        }
        return i;
    }

    public String toString() {
        switch (this.a) {
            case u42.s /* 0 */:
                StringBuilder sb = new StringBuilder(kx3.class.getSimpleName());
                sb.append("[position = ");
                sb.append(this.b);
                sb.append(", length = ");
                return nt4.b(this.c, "]", sb);
            default:
                return super.toString();
        }
    }
}
