package defpackage;

import java.lang.reflect.Field;
import java.util.HashMap;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class bn2 {
    public final Object a;

    public bn2(byte b) {
        switch (b) {
            case 1:
                this.a = new Object();
                break;
            default:
                this.a = new HashMap();
                break;
        }
    }

    public abstract void a(pb4 pb4Var);

    public abstract void b();

    public abstract Object c(Object obj);

    public abstract void d();

    public Object e(Object obj) {
        synchronized (((HashMap) this.a)) {
            try {
                if (((HashMap) this.a).containsKey(obj)) {
                    return ((HashMap) this.a).get(obj);
                }
                Object c = c(obj);
                ((HashMap) this.a).put(obj, c);
                return c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean f(long j, Object obj) {
        return h55.g ? h55.e(j, obj) : ((byte) ((h55.f((-4) & j, obj) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    public double g(long j, Object obj) {
        return Double.longBitsToDouble(((Unsafe) this.a).getLong(obj, j));
    }

    public float h(long j, Object obj) {
        return Float.intBitsToFloat(((Unsafe) this.a).getInt(obj, j));
    }

    public void i(Object obj, long j, boolean z) {
        if (h55.g) {
            h55.k(j, obj, z ? (byte) 1 : (byte) 0);
        } else {
            h55.l(j, obj, z ? (byte) 1 : (byte) 0);
        }
    }

    public void j(long j, Object obj, byte b) {
        if (h55.g) {
            h55.k(j, obj, b);
        } else {
            h55.l(j, obj, b);
        }
    }

    public void k(Object obj, long j, double d) {
        ((Unsafe) this.a).putLong(obj, j, Double.doubleToLongBits(d));
    }

    public void l(Object obj, long j, float f) {
        ((Unsafe) this.a).putInt(obj, j, Float.floatToIntBits(f));
    }

    public abstract bg1 m(pb4 pb4Var);

    public abstract void n(v40 v40Var);

    public boolean o() {
        Unsafe unsafe = (Unsafe) this.a;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            cls.getMethod("arrayBaseOffset", Class.class);
            cls.getMethod("arrayIndexScale", Class.class);
            Class cls2 = Long.TYPE;
            cls.getMethod("getInt", Object.class, cls2);
            cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
            cls.getMethod("getLong", Object.class, cls2);
            cls.getMethod("putLong", Object.class, cls2, cls2);
            cls.getMethod("getObject", Object.class, cls2);
            cls.getMethod("putObject", Object.class, cls2, Object.class);
            return true;
        } catch (Throwable th) {
            h55.i(th);
            return false;
        }
    }

    public boolean p() {
        return false;
    }

    public bn2(Unsafe unsafe) {
        this.a = unsafe;
    }
}
