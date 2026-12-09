package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class vq6 {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.dm3 a(java.lang.String r5) {
        /*
            r5.getClass()
            r0 = 1
            char[] r1 = new char[r0]
            r2 = 0
            r3 = 47
            r1[r2] = r3
            r3 = 2
            java.util.List r5 = defpackage.ko4.K(r5, r1, r3)
            int r1 = r5.size()
            r4 = 0
            if (r1 != r3) goto L3e
            r1 = r5
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            boolean r3 = r1 instanceof java.util.Collection
            if (r3 == 0) goto L28
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L28
            goto L3f
        L28:
            java.util.Iterator r1 = r1.iterator()
        L2c:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L3f
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            boolean r3 = defpackage.ko4.C(r3)
            if (r3 == 0) goto L2c
        L3e:
            r5 = r4
        L3f:
            if (r5 == 0) goto L53
            java.lang.Object r1 = r5.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r5 = r5.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            dm3 r0 = new dm3
            r0.<init>(r1, r5)
            return r0
        L53:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vq6.a(java.lang.String):dm3");
    }

    public static iw5 b(yq5 yq5Var, m40 m40Var, ArrayList arrayList, boolean z) {
        iw5 iw5Var;
        je6.b("reduce", 1, arrayList);
        je6.c("reduce", 2, arrayList);
        iw5 d = ((lx5) m40Var.q).d(m40Var, (iw5) arrayList.get(0));
        if (!(d instanceof rt5)) {
            kp.q("Callback should be a method");
            return null;
        }
        if (arrayList.size() == 2) {
            iw5Var = ((lx5) m40Var.q).d(m40Var, (iw5) arrayList.get(1));
            if (iw5Var instanceof hs5) {
                kp.q("Failed to parse initial value");
                return null;
            }
        } else {
            if (yq5Var.r() == 0) {
                kp.w("Empty array with no initial value error");
                return null;
            }
            iw5Var = null;
        }
        rt5 rt5Var = (rt5) d;
        int r = yq5Var.r();
        int i = z ? 0 : r - 1;
        int i2 = z ? r - 1 : 0;
        int i3 = true == z ? 1 : -1;
        if (iw5Var == null) {
            iw5Var = yq5Var.s(i);
            i += i3;
        }
        while ((i2 - i) * i3 >= 0) {
            if (yq5Var.u(i)) {
                iw5Var = rt5Var.c(m40Var, Arrays.asList(iw5Var, yq5Var.s(i), new ys5(Double.valueOf(i)), yq5Var));
                if (iw5Var instanceof hs5) {
                    kp.w("Reduce operation failed");
                    return null;
                }
                i += i3;
            } else {
                i += i3;
            }
        }
        return iw5Var;
    }

    public static yq5 c(yq5 yq5Var, m40 m40Var, gw5 gw5Var, Boolean bool, Boolean bool2) {
        yq5 yq5Var2 = new yq5();
        Iterator q = yq5Var.q();
        while (q.hasNext()) {
            int intValue = ((Integer) q.next()).intValue();
            if (yq5Var.u(intValue)) {
                iw5 c = gw5Var.c(m40Var, Arrays.asList(yq5Var.s(intValue), new ys5(Double.valueOf(intValue)), yq5Var));
                if (c.d().equals(bool)) {
                    break;
                }
                if (bool2 == null || c.d().equals(bool2)) {
                    yq5Var2.t(intValue, c);
                }
            }
        }
        return yq5Var2;
    }
}
