package defpackage;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class iq5 extends AbstractMap {
    public static final fk5 t = new fk5((byte) 2);
    public final Object[] o;
    public final int[] p;
    public final hq5 q;
    public Integer r;
    public String s;

    /* JADX WARN: Code restructure failed: missing block: B:59:0x016d, code lost:
    
        if (r8 < 0) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [iq5, java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r0v1, types: [iq5] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public iq5(defpackage.iq5 r21, defpackage.iq5 r22) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iq5.<init>(iq5, iq5):void");
    }

    public static boolean b(int i, int i2) {
        return i > 16 && i * 9 > i2 * 10;
    }

    public final int a(Map.Entry entry, int i, int i2, Object[] objArr, int[] iArr) {
        hq5 hq5Var = (hq5) entry.getValue();
        int d = hq5Var.d() - hq5Var.b();
        System.arraycopy(hq5Var.p.o, hq5Var.b(), objArr, i2, d);
        objArr[i] = new AbstractMap.SimpleImmutableEntry((String) entry.getKey(), new hq5(this, i));
        int i3 = i2 + d;
        iArr[i + 1] = i3;
        return i3;
    }

    public final Map.Entry c(int i) {
        if (i < this.p[0]) {
            return (Map.Entry) this.o[i];
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return this.q;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        Integer num = this.r;
        if (num == null) {
            num = Integer.valueOf(super.hashCode());
            this.r = num;
        }
        return num.intValue();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        String str = this.s;
        if (str != null) {
            return str;
        }
        String abstractMap = super.toString();
        this.s = abstractMap;
        return abstractMap;
    }

    public iq5() {
        List list = Collections.EMPTY_LIST;
        this.q = new hq5(this, -1);
        this.r = null;
        this.s = null;
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            int size = list.size();
            Object[] objArr = new Object[size];
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                int[] iArr = {0};
                this.o = b(size, 0) ? Arrays.copyOf(objArr, 0) : objArr;
                this.p = iArr;
                return;
            } else {
                it2.next().getClass();
                kp.x();
                throw null;
            }
        }
        it.next().getClass();
        kp.x();
        throw null;
    }
}
