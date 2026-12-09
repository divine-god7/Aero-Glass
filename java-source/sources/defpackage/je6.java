package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class je6 {
    public static final tz5 a = h17.a();
    public static volatile boolean b = false;

    public static void a(String str, int i, List list) {
        if (list.size() == i) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires " + i + " parameters found " + list.size());
    }

    public static void b(String str, int i, List list) {
        if (list.size() >= i) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at least " + i + " parameters found " + list.size());
    }

    public static void c(String str, int i, ArrayList arrayList) {
        if (arrayList.size() <= i) {
            return;
        }
        throw new IllegalArgumentException(str + " operation requires at most " + i + " parameters found " + arrayList.size());
    }

    public static boolean d(iw5 iw5Var) {
        if (iw5Var == null) {
            return false;
        }
        Double i = iw5Var.i();
        return !i.isNaN() && i.doubleValue() >= 0.0d && i.equals(Double.valueOf(Math.floor(i.doubleValue())));
    }

    public static wy5 e(String str) {
        wy5 wy5Var;
        if (str == null || str.isEmpty()) {
            wy5Var = null;
        } else {
            wy5Var = (wy5) wy5.z0.get(Integer.valueOf(Integer.parseInt(str)));
        }
        if (wy5Var != null) {
            return wy5Var;
        }
        kp.q(nt4.c("Unsupported commandId ", str));
        return null;
    }

    public static boolean f(iw5 iw5Var, iw5 iw5Var2) {
        if (!iw5Var.getClass().equals(iw5Var2.getClass())) {
            return false;
        }
        if ((iw5Var instanceof zw5) || (iw5Var instanceof ew5)) {
            return true;
        }
        if (!(iw5Var instanceof ys5)) {
            return iw5Var instanceof ww5 ? iw5Var.a().equals(iw5Var2.a()) : iw5Var instanceof or5 ? iw5Var.d().equals(iw5Var2.d()) : iw5Var == iw5Var2;
        }
        if (Double.isNaN(iw5Var.i().doubleValue()) || Double.isNaN(iw5Var2.i().doubleValue())) {
            return false;
        }
        return iw5Var.i().equals(iw5Var2.i());
    }

    public static int g(double d) {
        if (Double.isNaN(d) || Double.isInfinite(d) || d == 0.0d) {
            return 0;
        }
        return (int) (((d > 0.0d ? 1 : -1) * Math.floor(Math.abs(d))) % 4.294967296E9d);
    }

    public static double h(double d) {
        if (Double.isNaN(d)) {
            return 0.0d;
        }
        if (Double.isInfinite(d) || d == 0.0d || d == 0.0d) {
            return d;
        }
        return (d > 0.0d ? 1 : -1) * Math.floor(Math.abs(d));
    }

    public static Object i(iw5 iw5Var) {
        if (iw5.g.equals(iw5Var)) {
            return null;
        }
        if (iw5.f.equals(iw5Var)) {
            return "";
        }
        if (iw5Var instanceof bw5) {
            return j((bw5) iw5Var);
        }
        if (!(iw5Var instanceof yq5)) {
            return !iw5Var.i().isNaN() ? iw5Var.i() : iw5Var.a();
        }
        ArrayList arrayList = new ArrayList();
        yq5 yq5Var = (yq5) iw5Var;
        int i = 0;
        while (i < yq5Var.r()) {
            if (i >= yq5Var.r()) {
                kp.g(ge.h(i, "Out of bounds index: ", new StringBuilder(String.valueOf(i).length() + 21)));
                return null;
            }
            int i2 = i + 1;
            Object i3 = i(yq5Var.s(i));
            if (i3 != null) {
                arrayList.add(i3);
            }
            i = i2;
        }
        return arrayList;
    }

    public static HashMap j(bw5 bw5Var) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList(bw5Var.o.keySet());
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str = (String) obj;
            Object i2 = i(bw5Var.j(str));
            if (i2 != null) {
                hashMap.put(str, i2);
            }
        }
        return hashMap;
    }

    public static void k(m40 m40Var) {
        int g = g(m40Var.u("runtime.counter").i().doubleValue() + 1.0d);
        if (g <= 1000000) {
            m40Var.s("runtime.counter", new ys5(Double.valueOf(g)));
        } else {
            kp.w("Instructions allowed exceeded");
        }
    }
}
