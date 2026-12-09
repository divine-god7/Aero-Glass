package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class mz6 implements bq4 {
    public final /* synthetic */ byte o;
    public Object p;
    public Object q;

    public mz6(byte b) {
        this.o = b;
        switch (b) {
            case 5:
                this.p = new TreeMap();
                this.q = new TreeMap();
                break;
        }
    }

    public static mz6 a(Context context) {
        return new mz6(context);
    }

    public r17 b(int i, String str, boolean z) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.p;
        r17 r17Var = (r17) atomicReferenceArray.get(i);
        if (r17Var != null) {
            return r17Var;
        }
        b17 a = ((qh6) this.q).a(str, z);
        while (!atomicReferenceArray.compareAndSet(i, null, a)) {
            if (atomicReferenceArray.get(i) != null) {
                r17 r17Var2 = (r17) atomicReferenceArray.get(i);
                r17Var2.getClass();
                return r17Var2;
            }
        }
        return a;
    }

    public r17 c(int i, long j, String str) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.p;
        r17 r17Var = (r17) atomicReferenceArray.get(i);
        if (r17Var != null) {
            return r17Var;
        }
        l17 l17Var = new l17(str, (pt1) ((qh6) this.q).p, j);
        while (!atomicReferenceArray.compareAndSet(i, null, l17Var)) {
            if (atomicReferenceArray.get(i) != null) {
                r17 r17Var2 = (r17) atomicReferenceArray.get(i);
                r17Var2.getClass();
                return r17Var2;
            }
        }
        return l17Var;
    }

    public void d(m40 m40Var, ki0 ki0Var) {
        nq6 nq6Var = new nq6(ki0Var);
        TreeMap treeMap = (TreeMap) this.p;
        for (Integer num : treeMap.keySet()) {
            xn5 clone = ((xn5) ki0Var.q).clone();
            iw5 c = ((gw5) treeMap.get(num)).c(m40Var, Collections.singletonList(nq6Var));
            int g = c instanceof ys5 ? je6.g(((ys5) c).o.doubleValue()) : -1;
            if (g == 2 || g == -1) {
                ki0Var.q = clone;
            }
        }
        TreeMap treeMap2 = (TreeMap) this.q;
        Iterator it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            iw5 c2 = ((gw5) treeMap2.get((Integer) it.next())).c(m40Var, Collections.singletonList(nq6Var));
            if (c2 instanceof ys5) {
                je6.g(((ys5) c2).o.doubleValue());
            }
        }
    }

    public r17 e(int i, String str, String str2) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.p;
        r17 r17Var = (r17) atomicReferenceArray.get(i);
        if (r17Var != null) {
            return r17Var;
        }
        o17 o17Var = new o17(str, (pt1) ((qh6) this.q).p, str2);
        while (!atomicReferenceArray.compareAndSet(i, null, o17Var)) {
            if (atomicReferenceArray.get(i) != null) {
                r17 r17Var2 = (r17) atomicReferenceArray.get(i);
                r17Var2.getClass();
                return r17Var2;
            }
        }
        return o17Var;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // defpackage.bq4
    public Object get() {
        long j;
        long j2;
        long j3;
        char c;
        long j4;
        char c2;
        long j5;
        long j6;
        long unsignedInt;
        switch (this.o) {
            case u42.s /* 0 */:
                au6 au6Var = (au6) this.p;
                String str = (String) this.q;
                int i = zu1.a;
                int i2 = m73.o;
                l73 c3 = new l73().c(str.getBytes());
                ByteBuffer byteBuffer = c3.a;
                byteBuffer.put((byte) 0);
                if (byteBuffer.remaining() < 8) {
                    c3.a();
                }
                l73 c4 = c3.c("".getBytes());
                c4.a();
                ByteBuffer byteBuffer2 = c4.a;
                byteBuffer2.flip();
                if (byteBuffer2.remaining() > 0) {
                    c4.d = byteBuffer2.remaining() + c4.d;
                    long j7 = 0;
                    switch (byteBuffer2.remaining()) {
                        case 1:
                            j = 0;
                            unsignedInt = j ^ Byte.toUnsignedInt(byteBuffer2.get(0));
                            c4.b = (Long.rotateLeft(unsignedInt * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c4.b;
                            c4.c ^= Long.rotateLeft(j7 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            j2 = 0;
                            j = j2 ^ (Byte.toUnsignedInt(byteBuffer2.get(1)) << 8);
                            unsignedInt = j ^ Byte.toUnsignedInt(byteBuffer2.get(0));
                            c4.b = (Long.rotateLeft(unsignedInt * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c4.b;
                            c4.c ^= Long.rotateLeft(j7 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            j3 = 0;
                            j2 = j3 ^ (Byte.toUnsignedInt(byteBuffer2.get(2)) << 16);
                            j = j2 ^ (Byte.toUnsignedInt(byteBuffer2.get(1)) << 8);
                            unsignedInt = j ^ Byte.toUnsignedInt(byteBuffer2.get(0));
                            c4.b = (Long.rotateLeft(unsignedInt * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c4.b;
                            c4.c ^= Long.rotateLeft(j7 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            c = 24;
                            j4 = 0;
                            j3 = j4 ^ (Byte.toUnsignedInt(byteBuffer2.get(3)) << c);
                            j2 = j3 ^ (Byte.toUnsignedInt(byteBuffer2.get(2)) << 16);
                            j = j2 ^ (Byte.toUnsignedInt(byteBuffer2.get(1)) << 8);
                            unsignedInt = j ^ Byte.toUnsignedInt(byteBuffer2.get(0));
                            c4.b = (Long.rotateLeft(unsignedInt * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c4.b;
                            c4.c ^= Long.rotateLeft(j7 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 5:
                            c = 24;
                            c2 = ' ';
                            j5 = 0;
                            j4 = j5 ^ (Byte.toUnsignedInt(byteBuffer2.get(4)) << c2);
                            j3 = j4 ^ (Byte.toUnsignedInt(byteBuffer2.get(3)) << c);
                            j2 = j3 ^ (Byte.toUnsignedInt(byteBuffer2.get(2)) << 16);
                            j = j2 ^ (Byte.toUnsignedInt(byteBuffer2.get(1)) << 8);
                            unsignedInt = j ^ Byte.toUnsignedInt(byteBuffer2.get(0));
                            c4.b = (Long.rotateLeft(unsignedInt * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c4.b;
                            c4.c ^= Long.rotateLeft(j7 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 6:
                            j6 = 0;
                            c = 24;
                            c2 = ' ';
                            j5 = j6 ^ (Byte.toUnsignedInt(byteBuffer2.get(5)) << 40);
                            j4 = j5 ^ (Byte.toUnsignedInt(byteBuffer2.get(4)) << c2);
                            j3 = j4 ^ (Byte.toUnsignedInt(byteBuffer2.get(3)) << c);
                            j2 = j3 ^ (Byte.toUnsignedInt(byteBuffer2.get(2)) << 16);
                            j = j2 ^ (Byte.toUnsignedInt(byteBuffer2.get(1)) << 8);
                            unsignedInt = j ^ Byte.toUnsignedInt(byteBuffer2.get(0));
                            c4.b = (Long.rotateLeft(unsignedInt * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c4.b;
                            c4.c ^= Long.rotateLeft(j7 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            j6 = Byte.toUnsignedInt(byteBuffer2.get(6)) << 48;
                            c = 24;
                            c2 = ' ';
                            j5 = j6 ^ (Byte.toUnsignedInt(byteBuffer2.get(5)) << 40);
                            j4 = j5 ^ (Byte.toUnsignedInt(byteBuffer2.get(4)) << c2);
                            j3 = j4 ^ (Byte.toUnsignedInt(byteBuffer2.get(3)) << c);
                            j2 = j3 ^ (Byte.toUnsignedInt(byteBuffer2.get(2)) << 16);
                            j = j2 ^ (Byte.toUnsignedInt(byteBuffer2.get(1)) << 8);
                            unsignedInt = j ^ Byte.toUnsignedInt(byteBuffer2.get(0));
                            c4.b = (Long.rotateLeft(unsignedInt * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c4.b;
                            c4.c ^= Long.rotateLeft(j7 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case su3.BYTES_FIELD_NUMBER /* 8 */:
                            unsignedInt = byteBuffer2.getLong();
                            c4.b = (Long.rotateLeft(unsignedInt * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c4.b;
                            c4.c ^= Long.rotateLeft(j7 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 9:
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(8));
                            unsignedInt = byteBuffer2.getLong();
                            c4.b = (Long.rotateLeft(unsignedInt * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c4.b;
                            c4.c ^= Long.rotateLeft(j7 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 10:
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(9)) << 8;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(8));
                            unsignedInt = byteBuffer2.getLong();
                            c4.b = (Long.rotateLeft(unsignedInt * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c4.b;
                            c4.c ^= Long.rotateLeft(j7 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 11:
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(10)) << 16;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(9)) << 8;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(8));
                            unsignedInt = byteBuffer2.getLong();
                            c4.b = (Long.rotateLeft(unsignedInt * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c4.b;
                            c4.c ^= Long.rotateLeft(j7 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case w17.c /* 12 */:
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(11)) << 24;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(10)) << 16;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(9)) << 8;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(8));
                            unsignedInt = byteBuffer2.getLong();
                            c4.b = (Long.rotateLeft(unsignedInt * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c4.b;
                            c4.c ^= Long.rotateLeft(j7 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 13:
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(12)) << 32;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(11)) << 24;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(10)) << 16;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(9)) << 8;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(8));
                            unsignedInt = byteBuffer2.getLong();
                            c4.b = (Long.rotateLeft(unsignedInt * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c4.b;
                            c4.c ^= Long.rotateLeft(j7 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case 14:
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(13)) << 40;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(12)) << 32;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(11)) << 24;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(10)) << 16;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(9)) << 8;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(8));
                            unsignedInt = byteBuffer2.getLong();
                            c4.b = (Long.rotateLeft(unsignedInt * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c4.b;
                            c4.c ^= Long.rotateLeft(j7 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        case ho4.e /* 15 */:
                            j7 = Byte.toUnsignedInt(byteBuffer2.get(14)) << 48;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(13)) << 40;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(12)) << 32;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(11)) << 24;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(10)) << 16;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(9)) << 8;
                            j7 ^= Byte.toUnsignedInt(byteBuffer2.get(8));
                            unsignedInt = byteBuffer2.getLong();
                            c4.b = (Long.rotateLeft(unsignedInt * (-8663945395140668459L), 31) * 5545529020109919103L) ^ c4.b;
                            c4.c ^= Long.rotateLeft(j7 * 5545529020109919103L, 33) * (-8663945395140668459L);
                            byteBuffer2.position(byteBuffer2.limit());
                            break;
                        default:
                            throw new AssertionError("Should never get here.");
                    }
                }
                long j8 = c4.b;
                long j9 = c4.d;
                long j10 = j8 ^ j9;
                long j11 = j9 ^ c4.c;
                long j12 = j10 + j11;
                long j13 = j11 + j12;
                long j14 = (j12 ^ (j12 >>> 33)) * (-49064778989728563L);
                long j15 = (j14 ^ (j14 >>> 33)) * (-4265267296055464877L);
                long j16 = (j13 ^ (j13 >>> 33)) * (-49064778989728563L);
                long j17 = (j16 ^ (j16 >>> 33)) * (-4265267296055464877L);
                long j18 = j17 ^ (j17 >>> 33);
                long j19 = (j15 ^ (j15 >>> 33)) + j18;
                c4.b = j19;
                c4.c = j18 + j19;
                byte[] array = ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(c4.b).putLong(c4.c).array();
                array.getClass();
                return ((dx) au6Var.p).a((byte[]) array.clone());
            default:
                Context context = ((ow6) this.p).b;
                Boolean bool = gw6.a;
                File filesDir = context.getFilesDir();
                if (filesDir == null) {
                    SystemClock.sleep(100L);
                    filesDir = context.getFilesDir();
                    if (filesDir == null) {
                        kp.w("getFilesDir returned null twice.");
                        return null;
                    }
                }
                String valueOf = String.valueOf(filesDir);
                String str2 = File.separator;
                int length = valueOf.length();
                int length2 = String.valueOf(str2).length();
                int length3 = String.valueOf(str2).length();
                int length4 = String.valueOf(str2).length();
                String str3 = (String) this.q;
                StringBuilder sb = new StringBuilder(length + length2 + 9 + length3 + 6 + length4 + String.valueOf(str3).length() + 3);
                ru3.y(sb, valueOf, str2, "phenotype", str2);
                ru3.y(sb, "shared", str2, "", str3);
                sb.append(".pb");
                return sb.toString();
        }
    }

    public /* synthetic */ mz6(Object obj, String str, byte b) {
        this.o = b;
        this.p = obj;
        this.q = str;
    }

    public mz6(Context context) {
        this.o = (byte) 4;
        this.q = new AtomicLong(-1L);
        this.p = new en5(context, en5.j, new rs4("mlkit:vision"), gt1.c);
    }

    public mz6(qh6 qh6Var, int i) {
        this.o = (byte) 2;
        this.q = qh6Var;
        this.p = new AtomicReferenceArray(i);
    }
}
