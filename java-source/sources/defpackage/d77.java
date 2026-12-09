package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.UUID;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class d77 {
    public static final WeakHashMap a = new WeakHashMap();
    public static final WeakHashMap b = new WeakHashMap();

    public static void a(Throwable th) {
        Throwable th2;
        ya6 ya6Var;
        a77 a77Var;
        WeakHashMap weakHashMap = b;
        synchronized (weakHashMap) {
            th2 = th;
            while (th2 != null) {
                try {
                    if (weakHashMap.containsKey(th2)) {
                        break;
                    } else {
                        th2 = th2.getCause();
                    }
                } finally {
                }
            }
            weakHashMap.put(th, Boolean.valueOf(th2 != null));
        }
        if (th2 != null) {
            return;
        }
        WeakHashMap weakHashMap2 = a;
        synchronized (weakHashMap2) {
            Throwable th3 = th;
            while (th3 != null) {
                try {
                    if (weakHashMap2.containsKey(th3)) {
                        break;
                    } else {
                        th3 = th3.getCause();
                    }
                } finally {
                }
            }
            if (th3 == null) {
                ya6Var = null;
            } else {
                weakHashMap2.put(th, (b77) weakHashMap2.get(th3));
                ya6Var = new ya6((byte) 7);
            }
        }
        if (ya6Var != null || (a77Var = i77.c().b) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (a77Var = i77.c().b; a77Var != null; a77Var = a77Var.o) {
            arrayList.add(a77Var);
        }
        UUID uuid = ((a77) arrayList.get(0)).p;
        ((a77) arrayList.get(0)).getClass();
        int size = arrayList.size();
        n52 n52Var = t52.p;
        er6.a(size, "expectedSize");
        er6.a(size, "initialCapacity");
        Object[] objArr = new Object[size];
        int size2 = arrayList.size();
        er6.a(size2, "expectedSize");
        er6.a(size2, "initialCapacity");
        Object[] objArr2 = new Object[size2];
        int i = 0;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        for (a77 a77Var2 : o37.a(arrayList)) {
            String str = a77Var2.r;
            int c = x52.c(objArr2.length, i2 + 1);
            if (c > objArr2.length || z2) {
                objArr2 = Arrays.copyOf(objArr2, c);
                z2 = false;
            }
            int i3 = i2 + 1;
            objArr2[i2] = str;
            p77 e = a77Var2.e();
            e.getClass();
            int c2 = x52.c(objArr.length, i + 1);
            if (c2 > objArr.length || z) {
                objArr = Arrays.copyOf(objArr, c2);
                z = false;
            }
            objArr[i] = e;
            i++;
            i2 = i3;
        }
        WeakHashMap weakHashMap3 = a;
        synchronized (weakHashMap3) {
            try {
                kz3 l = t52.l(i2, objArr2);
                if (l == null) {
                    throw new NullPointerException("Null spansNames");
                }
                kz3 l2 = t52.l(i, objArr);
                if (l2 == null) {
                    throw new NullPointerException("Null extras");
                }
                weakHashMap3.put(th, new b77(l, l2, uuid));
            } finally {
            }
        }
    }
}
