package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class uh1 extends p0 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, uh1> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected w45 unknownFields;

    public uh1() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = w45.f;
    }

    public static uh1 d(Class cls) {
        uh1 uh1Var = defaultInstanceMap.get(cls);
        if (uh1Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                uh1Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (uh1Var != null) {
            return uh1Var;
        }
        try {
            uh1 uh1Var2 = (uh1) ((uh1) h55.a.allocateInstance(cls)).c(6);
            if (uh1Var2 == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, uh1Var2);
            return uh1Var2;
        } catch (InstantiationException e2) {
            throw new IllegalStateException(e2);
        }
    }

    public static Object e(Method method, uh1 uh1Var, Object... objArr) {
        try {
            return method.invoke(uh1Var, objArr);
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

    public static final boolean f(uh1 uh1Var, boolean z) {
        byte byteValue = ((Byte) uh1Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        rw3 rw3Var = rw3.c;
        rw3Var.getClass();
        boolean f = rw3Var.a(uh1Var.getClass()).f(uh1Var);
        if (z) {
            uh1Var.c(2);
        }
        return f;
    }

    public static void j(Class cls, uh1 uh1Var) {
        uh1Var.h();
        defaultInstanceMap.put(cls, uh1Var);
    }

    @Override // defpackage.p0
    public final int a(z64 z64Var) {
        int e;
        int e2;
        if (g()) {
            if (z64Var == null) {
                rw3 rw3Var = rw3.c;
                rw3Var.getClass();
                e2 = rw3Var.a(getClass()).e(this);
            } else {
                e2 = z64Var.e(this);
            }
            if (e2 >= 0) {
                return e2;
            }
            kp.w(ru3.j(e2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (z64Var == null) {
            rw3 rw3Var2 = rw3.c;
            rw3Var2.getClass();
            e = rw3Var2.a(getClass()).e(this);
        } else {
            e = z64Var.e(this);
        }
        k(e);
        return e;
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        rw3 rw3Var = rw3.c;
        rw3Var.getClass();
        return rw3Var.a(getClass()).g(this, (uh1) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            rw3 rw3Var = rw3.c;
            rw3Var.getClass();
            return rw3Var.a(getClass()).a(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        rw3 rw3Var2 = rw3.c;
        rw3Var2.getClass();
        int a = rw3Var2.a(getClass()).a(this);
        this.memoizedHashCode = a;
        return a;
    }

    public final uh1 i() {
        return (uh1) c(4);
    }

    public final void k(int i) {
        if (i < 0) {
            kp.w(ru3.j(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        }
    }

    public final String toString() {
        return f43.d(this, super.toString());
    }
}
