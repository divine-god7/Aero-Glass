package defpackage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.List;
import java.util.zip.GZIPInputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ww {
    public static final byte[] a;
    public static final byte[] b;
    public static final List c;

    static {
        byte[] bytes = "LQOSBK".getBytes(c60.a);
        bytes.getClass();
        a = bytes;
        b = new byte[]{90, 19, 124, 46, 97, 9, 68, 56};
        c = w70.R(new byte[]{22, 122, 13, 91, 8, 109, 107, 87, 41, 60, 30, 79}, new byte[]{31, 96, 43, 77, 32, 123, 47, 94, 62, 35}, new byte[]{106, 44, 76, 22, 84, 58, 125, 15, 58, 99, 72, 28, 14, 43});
    }

    public static SecretKeySpec a() {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        int i = 0;
        for (Object obj : c) {
            int i2 = i + 1;
            if (i < 0) {
                w70.g0();
                throw null;
            }
            byte[] bArr = (byte[]) obj;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            for (int i3 = 0; i3 < length; i3++) {
                byte b2 = bArr[i3];
                byte[] bArr3 = b;
                bArr2[i3] = (byte) (b2 ^ bArr3[(i3 + i) % bArr3.length]);
            }
            messageDigest.update(bArr2);
            i = i2;
        }
        return new SecretKeySpec(messageDigest.digest(), "AES");
    }

    public static String b(byte[] bArr) {
        byte[] bArr2;
        GZIPInputStream gZIPInputStream;
        int length = bArr.length;
        byte[] bArr3 = a;
        if (length > bArr3.length) {
            int length2 = bArr3.length;
            x92.r(length2, bArr.length);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, length2);
            copyOfRange.getClass();
            if (Arrays.equals(copyOfRange, bArr3)) {
                if (bArr[bArr3.length] == 1) {
                    int length3 = bArr3.length;
                    int i = length3 + 1;
                    int i2 = length3 + 13;
                    if (bArr.length >= length3 + 29) {
                        try {
                            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                            cipher.init(2, a(), new GCMParameterSpec(128, bArr, i, 12));
                            bArr3.getClass();
                            int length4 = bArr3.length;
                            byte[] copyOf = Arrays.copyOf(bArr3, length4 + 1);
                            copyOf[length4] = 1;
                            cipher.updateAAD(copyOf);
                            byte[] doFinal = cipher.doFinal(bArr, i2, (bArr.length - i) - 12);
                            doFinal.getClass();
                            try {
                                gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(doFinal));
                            } catch (IOException unused) {
                                bArr2 = null;
                            }
                            try {
                                bArr2 = pp6.b(gZIPInputStream);
                                gZIPInputStream.close();
                                if (bArr2 != null) {
                                    return new String(bArr2, c60.a);
                                }
                                return null;
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    kp0.w(gZIPInputStream, th);
                                    throw th2;
                                }
                            }
                        } catch (GeneralSecurityException unused2) {
                            return null;
                        }
                    }
                }
                return null;
            }
        }
        return new String(bArr, c60.a);
    }
}
