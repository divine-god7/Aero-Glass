package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class c04 {
    public final ArrayList a;

    public c04(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final c04 a(int i) {
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(w70.s(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            int i4 = i2 + 1;
            if (i2 < 0) {
                w70.g0();
                throw null;
            }
            b04 b04Var = (b04) obj;
            if (i2 == i) {
                b04Var = b04.a(b04Var, null, !b04Var.b, 1);
            }
            arrayList2.add(b04Var);
            i2 = i4;
        }
        return new c04(arrayList2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c04) && this.a.equals(((c04) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Reminders(items=" + this.a + ")";
    }
}
