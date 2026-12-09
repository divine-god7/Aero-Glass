package defpackage;

import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class a30 implements pg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ int r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ a30(boolean z, List list, int i, ZonedDateTime zonedDateTime, boolean z2) {
        this.o = (byte) 0;
        this.p = z;
        this.s = list;
        this.r = i;
        this.t = zonedDateTime;
        this.q = z2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        boolean z;
        ArrayList arrayList;
        ar3 ar3Var;
        byte b = this.o;
        t45 t45Var = t45.a;
        boolean z2 = true;
        int i = this.r;
        Object obj3 = this.t;
        Object obj4 = this.s;
        switch (b) {
            case u42.s /* 0 */:
                List list = (List) obj4;
                hp4 hp4Var = (hp4) obj;
                hp4Var.getClass();
                long j = ((od0) obj2).a;
                long b2 = pd0.b(0, od0.h(j), 0, 0, 13);
                int d0 = hp4Var.d0(4.0f);
                List O = hp4Var.O(new ab0(1693931503, true, new c30(list, i, (ZonedDateTime) obj3, this.q)), "pills");
                ArrayList arrayList2 = new ArrayList(w70.s(O, 10));
                Iterator it = O.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((d33) it.next()).e(b2));
                }
                boolean z3 = this.p;
                int i2 = (!z3 || list.size() <= 1) ? 0 : ((d33) v70.v0(hp4Var.O(new ab0(1701033279, true, new iz4(list, (byte) 2)), "probe"))).e(b2).p;
                int g = od0.c(j) ? od0.g(j) : Integer.MAX_VALUE;
                cz3 cz3Var = new cz3();
                int i3 = 0;
                while (true) {
                    if (cz3Var.o < arrayList2.size()) {
                        int i4 = cz3Var.o;
                        int i5 = (i4 > 0 ? d0 : 0) + i3 + ((ar3) arrayList2.get(i4)).p;
                        int size = list.size();
                        z = z2;
                        int i6 = cz3Var.o;
                        if (((!z3 || (size - i6) + (-1) <= 0) ? 0 : d0 + i2) + i5 <= g) {
                            cz3Var.o = i6 + 1;
                            i3 = i5;
                            z2 = z;
                        }
                    } else {
                        z = z2;
                    }
                }
                int size2 = list.size();
                int i7 = cz3Var.o;
                int i8 = size2 - i7;
                if (!z3 || i8 <= 0 || i7 <= 0) {
                    arrayList = arrayList2;
                    ar3Var = null;
                } else {
                    Integer num = ((z20) list.get(i7)).e;
                    arrayList = arrayList2;
                    ar3Var = ((d33) v70.v0(hp4Var.O(new ab0(-1349269811, z, new d30(i8, num != null ? x92.b(num.intValue()) : ps1.g)), "more"))).e(b2);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                hm0.i((a00) obj4, (m42) obj3, this.p, this.q, (ih1) obj, e44.Z(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                hm0.d((a00) obj4, (t01) obj3, this.p, this.q, (ih1) obj, e44.Z(i | 1));
                break;
        }
        return t45Var;
    }

    public /* synthetic */ a30(a00 a00Var, Enum r2, boolean z, boolean z2, int i, byte b) {
        this.o = b;
        this.s = a00Var;
        this.t = r2;
        this.p = z;
        this.q = z2;
        this.r = i;
    }
}
