package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cz2 {
    public final pu2 a;
    public final float b;
    public final iu2 c;
    public final float d;
    public final boolean e;
    public final float f;
    public final List g;
    public final ju2 h;
    public final ju2 i;
    public final Set j;
    public final boolean k;

    public /* synthetic */ cz2() {
        this(pu2.p, 0.681f, iu2.p, 0.9f, false, 1.0f, w70.R(sz2.o, sz2.p), ju2.o, ju2.p, x31.o, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v18, types: [java.util.List] */
    public static cz2 a(cz2 cz2Var, pu2 pu2Var, float f, iu2 iu2Var, float f2, boolean z, float f3, ArrayList arrayList, ju2 ju2Var, ju2 ju2Var2, Set set, int i) {
        if ((i & 1) != 0) {
            pu2Var = cz2Var.a;
        }
        pu2 pu2Var2 = pu2Var;
        if ((i & 2) != 0) {
            f = cz2Var.b;
        }
        float f4 = f;
        if ((i & 4) != 0) {
            iu2Var = cz2Var.c;
        }
        iu2 iu2Var2 = iu2Var;
        float f5 = (i & 8) != 0 ? cz2Var.d : f2;
        boolean z2 = (i & 16) != 0 ? cz2Var.e : z;
        float f6 = (i & 32) != 0 ? cz2Var.f : f3;
        ArrayList arrayList2 = (i & 64) != 0 ? cz2Var.g : arrayList;
        ju2 ju2Var3 = (i & 128) != 0 ? cz2Var.h : ju2Var;
        ju2 ju2Var4 = (i & 256) != 0 ? cz2Var.i : ju2Var2;
        Set set2 = (i & 512) != 0 ? cz2Var.j : set;
        boolean z3 = (i & 1024) != 0 ? cz2Var.k : true;
        cz2Var.getClass();
        pu2Var2.getClass();
        iu2Var2.getClass();
        arrayList2.getClass();
        ju2Var3.getClass();
        ju2Var4.getClass();
        set2.getClass();
        return new cz2(pu2Var2, f4, iu2Var2, f5, z2, f6, arrayList2, ju2Var3, ju2Var4, set2, z3);
    }

    public final String b() {
        dm3 dm3Var = new dm3("font", this.a.name());
        dm3 dm3Var2 = new dm3("wght", String.valueOf(this.b));
        dm3 dm3Var3 = new dm3("color", this.c.name());
        dm3 dm3Var4 = new dm3("opacity", String.valueOf(this.d));
        dm3 dm3Var5 = new dm3("solid", String.valueOf(this.e));
        dm3 dm3Var6 = new dm3("height", String.valueOf(this.f));
        List list = this.g;
        dm3 dm3Var7 = new dm3("widgets", v70.A0(list, ",", null, null, new ku2((byte) 17), 30));
        dm3 dm3Var8 = new dm3("leading", this.h.name());
        dm3 dm3Var9 = new dm3("trailing", this.i.name());
        Set set = this.j;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            if (list.contains((sz2) obj)) {
                arrayList.add(obj);
            }
        }
        return v70.A0(w70.R(dm3Var, dm3Var2, dm3Var3, dm3Var4, dm3Var5, dm3Var6, dm3Var7, dm3Var8, dm3Var9, new dm3("wide", v70.A0(arrayList, ",", null, null, new ku2((byte) 18), 30)), new dm3("sized", String.valueOf(this.k))), ";", null, null, new ku2((byte) 19), 30);
    }

    public final int c() {
        Iterator it = this.g.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += this.j.contains((sz2) it.next()) ? 2 : 1;
        }
        return i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cz2)) {
            return false;
        }
        cz2 cz2Var = (cz2) obj;
        return this.a == cz2Var.a && Float.compare(this.b, cz2Var.b) == 0 && this.c == cz2Var.c && Float.compare(this.d, cz2Var.d) == 0 && this.e == cz2Var.e && Float.compare(this.f, cz2Var.f) == 0 && x92.j(this.g, cz2Var.g) && this.h == cz2Var.h && this.i == cz2Var.i && x92.j(this.j, cz2Var.j) && this.k == cz2Var.k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.k) + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + yk2.e(this.g, ge.c(this.f, yk2.c(ge.c(this.d, (this.c.hashCode() + ge.c(this.b, this.a.hashCode() * 31, 31)) * 31, 31), 31, this.e), 31), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LockScreenLook(font=");
        sb.append(this.a);
        sb.append(", weight=");
        sb.append(this.b);
        sb.append(", color=");
        sb.append(this.c);
        sb.append(", opacity=");
        sb.append(this.d);
        sb.append(", solid=");
        sb.append(this.e);
        sb.append(", height=");
        sb.append(this.f);
        sb.append(", widgets=");
        sb.append(this.g);
        sb.append(", leading=");
        sb.append(this.h);
        sb.append(", trailing=");
        sb.append(this.i);
        sb.append(", wide=");
        sb.append(this.j);
        sb.append(", sized=");
        return yk2.g(sb, this.k, ")");
    }

    public cz2(pu2 pu2Var, float f, iu2 iu2Var, float f2, boolean z, float f3, List list, ju2 ju2Var, ju2 ju2Var2, Set set, boolean z2) {
        this.a = pu2Var;
        this.b = f;
        this.c = iu2Var;
        this.d = f2;
        this.e = z;
        this.f = f3;
        this.g = list;
        this.h = ju2Var;
        this.i = ju2Var2;
        this.j = set;
        this.k = z2;
    }
}
