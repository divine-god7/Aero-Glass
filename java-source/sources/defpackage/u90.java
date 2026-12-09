package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class u90 extends RuntimeException {
    public final /* synthetic */ byte o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u90(byte b) {
        super("Failed to bind to the service.");
        this.o = b;
        switch (b) {
            case su3.LONG_FIELD_NUMBER /* 4 */:
                super("Context cannot be null");
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                break;
        }
    }

    public static u90 a(int i, int i2, String str, String str2) {
        return new u90(c(i, i2, str, str2), (byte) 6);
    }

    public static u90 b(int i, String str, String str2) {
        return new u90(c(i, i + 1, str, str2), (byte) 6);
    }

    public static String c(int i, int i2, String str, String str2) {
        if (i2 < 0) {
            i2 = str2.length();
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(": ");
        if (i > 8) {
            sb.append("...");
            sb.append((CharSequence) str2, i - 5, i);
        } else {
            sb.append((CharSequence) str2, 0, i);
        }
        sb.append('[');
        sb.append(str2.substring(i, i2));
        sb.append(']');
        if (str2.length() - i2 > 8) {
            sb.append((CharSequence) str2, i2, i2 + 5);
            sb.append("...");
        } else {
            sb.append((CharSequence) str2, i2, str2.length());
        }
        return sb.toString();
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        switch (this.o) {
            case 6:
                synchronized (this) {
                }
                return this;
            default:
                return super.fillInStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u90(String str, Throwable th, byte b) {
        super(str, th);
        this.o = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u90(String str, byte b) {
        super(str);
        this.o = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u90(Throwable th) {
        super(th);
        this.o = (byte) 4;
    }
}
