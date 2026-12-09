package defpackage;

import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class c74 {
    public static final Class a;
    public static final x45 b;
    public static final x45 c;

    static {
        Class<?> cls;
        Class<?> cls2;
        rw3 rw3Var = rw3.c;
        x45 x45Var = null;
        try {
            cls = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        a = cls;
        try {
            rw3 rw3Var2 = rw3.c;
            try {
                cls2 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
            } catch (Throwable unused2) {
                cls2 = null;
            }
            if (cls2 != null) {
                x45Var = (x45) cls2.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused3) {
        }
        b = x45Var;
        c = new x45();
    }

    public static int a(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof m82)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    i += t70.k(((Integer) list.get(i2)).intValue());
                }
                return i;
            }
            ge.q(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int b(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return t70.l(i) * size;
    }

    public static int c(int i, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return t70.m(i) * size;
    }

    public static int d(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof m82)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    i += t70.q(((Integer) list.get(i2)).intValue());
                }
                return i;
            }
            ge.q(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int e(List list) {
        int size = list.size();
        if (size != 0) {
            if (!(list instanceof c03)) {
                int i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    i += t70.s(((Long) list.get(i2)).longValue());
                }
                return i;
            }
            ge.q(list);
            if (size > 0) {
                throw null;
            }
        }
        return 0;
    }

    public static int f(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof m82) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += t70.A(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int g(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof c03) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += t70.C(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static int h(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof m82) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += t70.H(((Integer) list.get(i2)).intValue());
        }
        return i;
    }

    public static int i(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof c03) {
            if (size <= 0) {
                return 0;
            }
            throw null;
        }
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            i += t70.J(((Long) list.get(i2)).longValue());
        }
        return i;
    }

    public static void k(x45 x45Var, Object obj, Object obj2) {
        x45Var.getClass();
        uh1 uh1Var = (uh1) obj;
        w45 w45Var = uh1Var.unknownFields;
        w45 w45Var2 = ((uh1) obj2).unknownFields;
        w45 w45Var3 = w45.f;
        if (!w45Var3.equals(w45Var2)) {
            if (w45Var3.equals(w45Var)) {
                int i = w45Var.a + w45Var2.a;
                int[] copyOf = Arrays.copyOf(w45Var.b, i);
                System.arraycopy(w45Var2.b, 0, copyOf, w45Var.a, w45Var2.a);
                Object[] copyOf2 = Arrays.copyOf(w45Var.c, i);
                System.arraycopy(w45Var2.c, 0, copyOf2, w45Var.a, w45Var2.a);
                w45Var = new w45(i, copyOf, copyOf2, true);
            } else {
                w45Var.getClass();
                if (!w45Var2.equals(w45Var3)) {
                    if (!w45Var.e) {
                        throw new UnsupportedOperationException();
                    }
                    int i2 = w45Var.a + w45Var2.a;
                    w45Var.a(i2);
                    System.arraycopy(w45Var2.b, 0, w45Var.b, w45Var.a, w45Var2.a);
                    System.arraycopy(w45Var2.c, 0, w45Var.c, w45Var.a, w45Var2.a);
                    w45Var.a = i2;
                }
            }
        }
        uh1Var.unknownFields = w45Var;
    }

    public static boolean l(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static Object j(Object obj, int i, x0 x0Var, Object obj2, x45 x45Var) {
        return obj2;
    }
}
