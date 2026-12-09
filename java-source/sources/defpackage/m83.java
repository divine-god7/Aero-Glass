package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class m83 {
    public final LinkedHashMap a;
    public final m04 b;

    public m83(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new m04(z);
    }

    public final Map a() {
        dm3 dm3Var;
        Set<Map.Entry> entrySet = this.a.entrySet();
        int Y = v23.Y(w70.s(entrySet, 10));
        if (Y < 16) {
            Y = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Y);
        for (Map.Entry entry : entrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                dm3Var = new dm3(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                dm3Var = new dm3(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(dm3Var.o, dm3Var.p);
        }
        Map unmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        unmodifiableMap.getClass();
        return unmodifiableMap;
    }

    public final void b() {
        if (((AtomicBoolean) this.b.p).get()) {
            kp.w("Do mutate preferences once returned to DataStore.");
        }
    }

    public final Object c(iu3 iu3Var) {
        iu3Var.getClass();
        Object obj = this.a.get(iu3Var);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final void d(iu3 iu3Var) {
        iu3Var.getClass();
        b();
        this.a.remove(iu3Var);
    }

    public final void e(iu3 iu3Var, Object obj) {
        iu3Var.getClass();
        f(iu3Var, obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[LOOP:0: B:10:0x002a->B:24:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.m83
            r1 = 0
            if (r0 != 0) goto L6
            goto L60
        L6:
            m83 r6 = (defpackage.m83) r6
            java.util.LinkedHashMap r6 = r6.a
            java.util.LinkedHashMap r5 = r5.a
            r0 = 1
            if (r6 != r5) goto L10
            goto L61
        L10:
            int r2 = r6.size()
            int r3 = r5.size()
            if (r2 == r3) goto L1b
            goto L60
        L1b:
            boolean r2 = r6.isEmpty()
            if (r2 == 0) goto L22
            goto L61
        L22:
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L2a:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L61
            java.lang.Object r2 = r6.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Object r3 = r5.get(r3)
            if (r3 == 0) goto L5d
            java.lang.Object r2 = r2.getValue()
            boolean r4 = r2 instanceof byte[]
            if (r4 == 0) goto L58
            boolean r4 = r3 instanceof byte[]
            if (r4 == 0) goto L5d
            byte[] r2 = (byte[]) r2
            byte[] r3 = (byte[]) r3
            boolean r2 = java.util.Arrays.equals(r2, r3)
            if (r2 == 0) goto L5d
            r2 = r0
            goto L5e
        L58:
            boolean r2 = defpackage.x92.j(r2, r3)
            goto L5e
        L5d:
            r2 = r1
        L5e:
            if (r2 != 0) goto L2a
        L60:
            return r1
        L61:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m83.equals(java.lang.Object):boolean");
    }

    public final void f(iu3 iu3Var, Object obj) {
        iu3Var.getClass();
        b();
        if (obj == null) {
            d(iu3Var);
            return;
        }
        boolean z = obj instanceof Set;
        LinkedHashMap linkedHashMap = this.a;
        if (z) {
            Set unmodifiableSet = Collections.unmodifiableSet(v70.Q0((Set) obj));
            unmodifiableSet.getClass();
            linkedHashMap.put(iu3Var, unmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(iu3Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(iu3Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    public final int hashCode() {
        Iterator it = this.a.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            i += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return i;
    }

    public final String toString() {
        return v70.A0(this.a.entrySet(), ",\n", "{\n", "\n}", new ku2((byte) 26), 24);
    }

    public /* synthetic */ m83(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
