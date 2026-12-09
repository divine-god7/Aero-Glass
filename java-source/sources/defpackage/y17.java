package defpackage;

import java.util.Arrays;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y17 implements Comparable {
    public static final /* synthetic */ long q = cq.a.objectFieldOffset(y17.class.getDeclaredField("p"));
    public final String o;
    public volatile Object p;

    public /* synthetic */ y17(String str, byte[] bArr) {
        this.o = str;
        this.p = bArr;
    }

    public final /* synthetic */ void a(byte[] bArr) {
        byte[][] bArr2;
        y17 y17Var;
        int i = 0;
        while (true) {
            Object obj = this.p;
            if (!(obj instanceof byte[])) {
                byte[][] bArr3 = (byte[][]) obj;
                while (true) {
                    int length = bArr3.length;
                    if (i >= length) {
                        bArr2 = (byte[][]) Arrays.copyOf(bArr3, length + 1);
                        bArr2[length] = bArr;
                        break;
                    } else if (Arrays.equals(bArr, bArr3[i])) {
                        return;
                    } else {
                        i++;
                    }
                }
            } else {
                byte[] bArr4 = (byte[]) obj;
                if (Arrays.equals(bArr, bArr4)) {
                    return;
                }
                i = 1;
                bArr2 = new byte[][]{bArr4, bArr};
            }
            byte[][] bArr5 = bArr2;
            while (true) {
                Unsafe unsafe = cq.a;
                long j = q;
                y17Var = this;
                if (unsafe.compareAndSwapObject(y17Var, j, obj, bArr5)) {
                    return;
                }
                if (unsafe.getObjectVolatile(y17Var, j) != obj) {
                    break;
                } else {
                    this = y17Var;
                }
            }
            this = y17Var;
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.o.compareTo((String) obj);
    }
}
