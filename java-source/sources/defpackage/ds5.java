package defpackage;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ds5 extends br5 {
    private static final ConcurrentMap zzd = new ConcurrentHashMap();
    private int zzb;
    protected ot5 zzc;

    public ds5() {
        this.zza = 0;
        this.zzb = -1;
        this.zzc = ot5.f;
    }

    public static ds5 d(ds5 ds5Var, lr5 lr5Var, wr5 wr5Var) {
        ds5 i = ds5Var.i();
        try {
            jt5 a = gt5.b.a(i.getClass());
            eh1 eh1Var = lr5Var.c;
            if (eh1Var == null) {
                eh1Var = new eh1(lr5Var);
            }
            a.e(i, eh1Var, wr5Var);
            a.h(i);
            return i;
        } catch (rs5 e) {
            if (e.o) {
                throw new rs5(e.getMessage(), e);
            }
            throw e;
        } catch (IOException e2) {
            if (e2.getCause() instanceof rs5) {
                throw ((rs5) e2.getCause());
            }
            throw new rs5(e2.getMessage(), e2);
        } catch (nt5 e3) {
            g24.f(e3.getMessage());
            return null;
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof rs5) {
                throw ((rs5) e4.getCause());
            }
            throw e4;
        }
    }

    public static ds5 e(ds5 ds5Var, byte[] bArr, wr5 wr5Var) {
        int length = bArr.length;
        if (length != 0) {
            ds5 i = ds5Var.i();
            try {
                jt5 a = gt5.b.a(i.getClass());
                a.a(i, bArr, 0, length, new xm0(wr5Var));
                a.h(i);
                ds5Var = i;
            } catch (IOException e) {
                if (e.getCause() instanceof rs5) {
                    throw ((rs5) e.getCause());
                }
                throw new rs5(e.getMessage(), e);
            } catch (IndexOutOfBoundsException unused) {
                g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            } catch (nt5 e2) {
                g24.f(e2.getMessage());
                return null;
            } catch (rs5 e3) {
                if (e3.o) {
                    throw new rs5(e3.getMessage(), e3);
                }
                throw e3;
            }
        }
        r(ds5Var);
        return ds5Var;
    }

    public static cs5 m(Class cls) {
        ConcurrentMap concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            n(cls);
            obj = concurrentMap.get(cls);
        }
        if (obj == null) {
            kp.w("Default instance cannot be null.");
            return null;
        }
        if (obj instanceof cs5) {
            return (cs5) obj;
        }
        cs5 cs5Var = new cs5((ds5) obj);
        return concurrentMap.replace(cls, obj, cs5Var) ? cs5Var : (cs5) concurrentMap.get(cls);
    }

    public static ds5 n(Class cls) {
        ConcurrentMap concurrentMap = zzd;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                obj = concurrentMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (obj == null) {
            try {
                obj = (ds5) ((ds5) tt5.a.allocateInstance(cls)).s(6);
                if (obj == null) {
                    throw new IllegalStateException();
                }
                concurrentMap.put(cls, obj);
            } catch (InstantiationException e2) {
                throw new IllegalStateException(e2);
            }
        }
        return obj instanceof ds5 ? (ds5) obj : ((cs5) obj).a;
    }

    public static void o(Class cls, ds5 ds5Var) {
        ds5Var.h();
        zzd.put(cls, ds5Var);
    }

    public static Object p(Method method, ds5 ds5Var, Object... objArr) {
        try {
            return method.invoke(ds5Var, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static final boolean q(ds5 ds5Var, boolean z) {
        Object s = ds5Var.s(1);
        if (s != null) {
            if (s instanceof Byte) {
                byte byteValue = ((Byte) s).byteValue();
                if (byteValue != 1) {
                    if (byteValue == 0) {
                        return false;
                    }
                }
            }
            boolean d = gt5.b.a(ds5Var.getClass()).d(ds5Var);
            if (z) {
                ds5Var.s(2);
            }
            return d;
        }
        return true;
    }

    public static void r(ds5 ds5Var) {
        if (ds5Var == null || q(ds5Var, true)) {
            return;
        }
        g24.f(new nt5().getMessage());
    }

    @Override // defpackage.br5
    public final int c(jt5 jt5Var) {
        int i;
        int i2;
        if (g()) {
            if (jt5Var == null) {
                i2 = gt5.b.a(getClass()).i(this);
            } else {
                i2 = jt5Var.i(this);
            }
            if (i2 >= 0) {
                return i2;
            }
            kp.w(ge.h(i2, "serialized size must be non-negative, was ", new StringBuilder(String.valueOf(i2).length() + 42)));
            return 0;
        }
        int i3 = this.zzb & Integer.MAX_VALUE;
        if (i3 != Integer.MAX_VALUE) {
            return i3;
        }
        if (jt5Var == null) {
            i = gt5.b.a(getClass()).i(this);
        } else {
            i = jt5Var.i(this);
        }
        l(i);
        return i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return gt5.b.a(getClass()).g(this, (ds5) obj);
    }

    public final void f(ur5 ur5Var) {
        jt5 a = gt5.b.a(getClass());
        k44 k44Var = (k44) ur5Var.o;
        if (k44Var == null) {
            k44Var = new k44();
            k44Var.o = ur5Var;
            ur5Var.o = k44Var;
        }
        a.f(this, k44Var);
    }

    public final boolean g() {
        return this.zzb < 0;
    }

    public final void h() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            return gt5.b.a(getClass()).b(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int b = gt5.b.a(getClass()).b(this);
        this.zza = b;
        return b;
    }

    public final ds5 i() {
        return (ds5) s(4);
    }

    public final bs5 j() {
        return (bs5) s(5);
    }

    public final bs5 k() {
        bs5 bs5Var = (bs5) s(5);
        bs5Var.f(this);
        return bs5Var;
    }

    public final void l(int i) {
        if (i >= 0) {
            this.zzb = i | (this.zzb & Integer.MIN_VALUE);
        } else {
            kp.w(ge.h(i, "serialized size must be non-negative, was ", new StringBuilder(String.valueOf(i).length() + 42)));
        }
    }

    public abstract Object s(int i);

    public final String toString() {
        String obj = super.toString();
        char[] cArr = ct5.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ct5.b(this, sb, 0);
        return sb.toString();
    }
}
