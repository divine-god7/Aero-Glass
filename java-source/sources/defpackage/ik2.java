package defpackage;

import android.media.SoundPool;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ik2 {
    public static final ThreadPoolExecutor a = new ThreadPoolExecutor(0, 1, 1, TimeUnit.SECONDS, new LinkedBlockingQueue(), new k91((byte) 1));
    public static final double b = Math.log(100.0d);

    public static final short[] b(double d, int i, double d2) {
        int i2 = (i * 44100) / 1000;
        double d3 = b / i2;
        short[] sArr = new short[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            double d4 = i3;
            double d5 = d4 / 22.0d;
            if (d5 > 1.0d) {
                d5 = 1.0d;
            }
            sArr[i3] = (short) b33.V(Math.sin(((6.283185307179586d * d) * d4) / 44100.0d) * Math.exp((-d3) * d4) * d5 * d2 * 32767.0d);
        }
        return sArr;
    }

    public static final short[] c(uu1 uu1Var) {
        int ordinal = uu1Var.ordinal();
        if (ordinal == 0) {
            return b(2400.0d, 8, 0.18d);
        }
        if (ordinal == 1) {
            return b(1500.0d, 14, 0.26d);
        }
        if (ordinal == 2) {
            return b(1900.0d, 18, 0.3d);
        }
        if (ordinal == 3) {
            return b(190.0d, 60, 0.45d);
        }
        g24.c();
        return null;
    }

    public static final short[] d(gz2 gz2Var) {
        int ordinal = gz2Var.ordinal();
        if (ordinal == 0) {
            short[] b2 = b(3200.0d, 7, 0.22d);
            short[] b3 = b(230.0d, 55, 0.5d);
            int max = Math.max(b2.length, b3.length);
            short[] sArr = new short[max];
            int i = 0;
            while (i < max) {
                sArr[i] = (short) b33.y(((i < 0 || i >= b3.length) ? (short) 0 : b3[i]) + ((i < 0 || i >= b2.length) ? (short) 0 : b2[i]), -32768, 32767);
                i++;
            }
            return sArr;
        }
        if (ordinal != 1) {
            g24.c();
            return null;
        }
        short[] b4 = b(1700.0d, 9, 0.2d);
        short[] b5 = b(2600.0d, 10, 0.18d);
        int max2 = Math.max(b4.length, 2646 + b5.length);
        short[] sArr2 = new short[max2];
        int i2 = 0;
        while (i2 < max2) {
            int i3 = i2 - 2646;
            sArr2[i2] = (short) b33.y(((i3 < 0 || i3 >= b5.length) ? (short) 0 : b5[i3]) + ((i2 < 0 || i2 >= b4.length) ? (short) 0 : b4[i2]), -32768, 32767);
            i2++;
        }
        return sArr2;
    }

    public static final void e(SoundPool soundPool, Executor executor) {
        soundPool.getClass();
        executor.getClass();
        executor.execute(new pc(soundPool, (byte) 4));
    }

    public static final byte[] f(short[] sArr) {
        int length = sArr.length * 2;
        ByteBuffer order = ByteBuffer.allocate(length + 44).order(ByteOrder.LITTLE_ENDIAN);
        Charset charset = c60.a;
        byte[] bytes = "RIFF".getBytes(charset);
        bytes.getClass();
        order.put(bytes);
        order.putInt(length + 36);
        byte[] bytes2 = "WAVEfmt ".getBytes(charset);
        bytes2.getClass();
        order.put(bytes2);
        order.putInt(16);
        order.putShort((short) 1);
        order.putShort((short) 1);
        order.putInt(44100);
        order.putInt(88200);
        order.putShort((short) 2);
        order.putShort((short) 16);
        byte[] bytes3 = "data".getBytes(charset);
        bytes3.getClass();
        order.put(bytes3);
        order.putInt(length);
        for (short s : sArr) {
            order.putShort(s);
        }
        byte[] array = order.array();
        array.getClass();
        return array;
    }
}
