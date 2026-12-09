package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class j17 {
    public static int a(List list, int i, int i2) {
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * i2, i);
        List list2 = list;
        int size = list2.size();
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            d33 d33Var = (d33) list.get(i4);
            float B = n63.B(n63.z(d33Var));
            if (B == 0.0f) {
                int min2 = Math.min(d33Var.g0(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - min);
                min += min2;
                i3 = Math.max(i3, d33Var.g(min2));
            } else if (B > 0.0f) {
                f += B;
            }
        }
        int round = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - min, 0) / f);
        int size2 = list2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            d33 d33Var2 = (d33) list.get(i5);
            float B2 = n63.B(n63.z(d33Var2));
            if (B2 > 0.0f) {
                i3 = Math.max(i3, d33Var2.g(round != Integer.MAX_VALUE ? Math.round(round * B2) : Integer.MAX_VALUE));
            }
        }
        return i3;
    }

    public static int b(List list, int i, int i2) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i3 = 0;
        int i4 = 0;
        float f = 0.0f;
        for (int i5 = 0; i5 < size; i5++) {
            d33 d33Var = (d33) list.get(i5);
            float B = n63.B(n63.z(d33Var));
            int g0 = d33Var.g0(i);
            if (B == 0.0f) {
                i4 += g0;
            } else if (B > 0.0f) {
                f += B;
                i3 = Math.max(i3, Math.round(g0 / B));
            }
        }
        return ((list.size() - 1) * i2) + Math.round(i3 * f) + i4;
    }

    public static int c(List list, int i, int i2) {
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * i2, i);
        List list2 = list;
        int size = list2.size();
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            d33 d33Var = (d33) list.get(i4);
            float B = n63.B(n63.z(d33Var));
            if (B == 0.0f) {
                int min2 = Math.min(d33Var.g0(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - min);
                min += min2;
                i3 = Math.max(i3, d33Var.j0(min2));
            } else if (B > 0.0f) {
                f += B;
            }
        }
        int round = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - min, 0) / f);
        int size2 = list2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            d33 d33Var2 = (d33) list.get(i5);
            float B2 = n63.B(n63.z(d33Var2));
            if (B2 > 0.0f) {
                i3 = Math.max(i3, d33Var2.j0(round != Integer.MAX_VALUE ? Math.round(round * B2) : Integer.MAX_VALUE));
            }
        }
        return i3;
    }

    public static int d(List list, int i, int i2) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i3 = 0;
        int i4 = 0;
        float f = 0.0f;
        for (int i5 = 0; i5 < size; i5++) {
            d33 d33Var = (d33) list.get(i5);
            float B = n63.B(n63.z(d33Var));
            int V = d33Var.V(i);
            if (B == 0.0f) {
                i4 += V;
            } else if (B > 0.0f) {
                f += B;
                i3 = Math.max(i3, Math.round(V / B));
            }
        }
        return ((list.size() - 1) * i2) + Math.round(i3 * f) + i4;
    }

    public static int e(List list, int i, int i2) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i3 = 0;
        int i4 = 0;
        float f = 0.0f;
        for (int i5 = 0; i5 < size; i5++) {
            d33 d33Var = (d33) list.get(i5);
            float B = n63.B(n63.z(d33Var));
            int g = d33Var.g(i);
            if (B == 0.0f) {
                i4 += g;
            } else if (B > 0.0f) {
                f += B;
                i3 = Math.max(i3, Math.round(g / B));
            }
        }
        return ((list.size() - 1) * i2) + Math.round(i3 * f) + i4;
    }

    public static int f(List list, int i, int i2) {
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * i2, i);
        List list2 = list;
        int size = list2.size();
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            d33 d33Var = (d33) list.get(i4);
            float B = n63.B(n63.z(d33Var));
            if (B == 0.0f) {
                int min2 = Math.min(d33Var.g(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - min);
                min += min2;
                i3 = Math.max(i3, d33Var.g0(min2));
            } else if (B > 0.0f) {
                f += B;
            }
        }
        int round = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - min, 0) / f);
        int size2 = list2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            d33 d33Var2 = (d33) list.get(i5);
            float B2 = n63.B(n63.z(d33Var2));
            if (B2 > 0.0f) {
                i3 = Math.max(i3, d33Var2.g0(round != Integer.MAX_VALUE ? Math.round(round * B2) : Integer.MAX_VALUE));
            }
        }
        return i3;
    }

    public static int g(List list, int i, int i2) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int i3 = 0;
        int i4 = 0;
        float f = 0.0f;
        for (int i5 = 0; i5 < size; i5++) {
            d33 d33Var = (d33) list.get(i5);
            float B = n63.B(n63.z(d33Var));
            int j0 = d33Var.j0(i);
            if (B == 0.0f) {
                i4 += j0;
            } else if (B > 0.0f) {
                f += B;
                i3 = Math.max(i3, Math.round(j0 / B));
            }
        }
        return ((list.size() - 1) * i2) + Math.round(i3 * f) + i4;
    }

    public static int h(List list, int i, int i2) {
        if (list.isEmpty()) {
            return 0;
        }
        int min = Math.min((list.size() - 1) * i2, i);
        List list2 = list;
        int size = list2.size();
        int i3 = 0;
        float f = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            d33 d33Var = (d33) list.get(i4);
            float B = n63.B(n63.z(d33Var));
            if (B == 0.0f) {
                int min2 = Math.min(d33Var.g(Integer.MAX_VALUE), i == Integer.MAX_VALUE ? Integer.MAX_VALUE : i - min);
                min += min2;
                i3 = Math.max(i3, d33Var.V(min2));
            } else if (B > 0.0f) {
                f += B;
            }
        }
        int round = f == 0.0f ? 0 : i == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.round(Math.max(i - min, 0) / f);
        int size2 = list2.size();
        for (int i5 = 0; i5 < size2; i5++) {
            d33 d33Var2 = (d33) list.get(i5);
            float B2 = n63.B(n63.z(d33Var2));
            if (B2 > 0.0f) {
                i3 = Math.max(i3, d33Var2.V(round != Integer.MAX_VALUE ? Math.round(round * B2) : Integer.MAX_VALUE));
            }
        }
        return i3;
    }
}
