package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class f11 extends rq4 implements sg1 {
    public /* synthetic */ nh s;
    public /* synthetic */ String t;
    public /* synthetic */ u01 u;
    public /* synthetic */ List v;
    public final /* synthetic */ rn w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f11(rn rnVar, ne0 ne0Var) {
        super(5, ne0Var);
        this.w = rnVar;
    }

    @Override // defpackage.sg1
    public final Object l(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        f11 f11Var = new f11(this.w, (ne0) obj5);
        f11Var.s = (nh) obj;
        f11Var.t = (String) obj2;
        f11Var.u = (u01) obj3;
        f11Var.v = (List) obj4;
        return f11Var.t(t45.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [rp3] */
    /* JADX WARN: Type inference failed for: r1v8, types: [rp3] */
    /* JADX WARN: Type inference failed for: r4v17, types: [rp3] */
    @Override // defpackage.ax
    public final Object t(Object obj) {
        s52 s52Var;
        Object obj2;
        sp3 sp3Var;
        char charValue;
        u01 u01Var;
        nh nhVar = this.s;
        String str = this.t;
        u01 u01Var2 = this.u;
        List list = this.v;
        u42.R(obj);
        s01 s01Var = s01.j;
        str.getClass();
        u01Var2.getClass();
        rn rnVar = this.w;
        rnVar.getClass();
        list.getClass();
        if (nhVar == null) {
            s01 s01Var2 = s01.j;
            boolean z = s01Var2.a;
            s52 s52Var2 = s01Var2.b;
            u01 u01Var3 = s01Var2.c;
            s52 s52Var3 = s01Var2.e;
            s52 s52Var4 = s01Var2.f;
            aw3 aw3Var = s01Var2.g;
            rp3 rp3Var = s01Var2.h;
            s52 s52Var5 = s01Var2.i;
            s52Var2.getClass();
            u01Var3.getClass();
            s52Var3.getClass();
            s52Var4.getClass();
            rp3Var.getClass();
            s52Var5.getClass();
            return new s01(z, s52Var2, u01Var3, str, s52Var3, s52Var4, aw3Var, rp3Var, s52Var5);
        }
        List list2 = nhVar.a;
        ArrayList arrayList = new ArrayList();
        Iterator it = u01.s.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            u01 u01Var4 = (u01) next;
            List<aw3> list3 = list2;
            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                for (aw3 aw3Var2 : list3) {
                    s01 s01Var3 = s01.j;
                    if (vu6.a(aw3Var2.b) == u01Var4 && (aw3Var2.b != fw3.q || aw3Var2.c || !aw3Var2.d)) {
                        arrayList.add(next);
                        break;
                    }
                }
            }
        }
        boolean isEmpty = arrayList.isEmpty();
        u01 u01Var5 = u01.o;
        Collection collection = arrayList;
        if (isEmpty) {
            collection = w70.Q(u01Var5);
        }
        ArrayList arrayList2 = (List) collection;
        if (!arrayList2.contains(u01Var2)) {
            u01Var2 = u01Var5;
        }
        List<aw3> list4 = list2;
        int Y = v23.Y(w70.s(list4, 10));
        if (Y < 16) {
            Y = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Y);
        for (Object obj3 : list4) {
            linkedHashMap.put(Long.valueOf(((aw3) obj3).a), obj3);
        }
        List a = nhVar.a();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : a) {
            aw3 aw3Var3 = (aw3) linkedHashMap.get(Long.valueOf(((bk) obj4).a.c));
            if (aw3Var3 != null) {
                s01 s01Var4 = s01.j;
                u01Var = vu6.a(aw3Var3.b);
            } else {
                u01Var = null;
            }
            if (u01Var == u01Var2) {
                arrayList3.add(obj4);
            }
        }
        s52 Y2 = o35.Y(arrayList2);
        boolean C = ko4.C(str);
        s52 s52Var6 = gi4.p;
        if (C) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            int size = arrayList3.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj5 = arrayList3.get(i2);
                i2++;
                s01 s01Var5 = s01.j;
                String a2 = rnVar.a(((bk) obj5).b);
                Character valueOf = a2.length() == 0 ? null : Character.valueOf(a2.charAt(i));
                String str2 = "#";
                if (valueOf != null && 'a' <= (charValue = valueOf.charValue()) && charValue < '{') {
                    String valueOf2 = String.valueOf(charValue);
                    valueOf2.getClass();
                    str2 = valueOf2.toUpperCase(Locale.ROOT);
                    str2.getClass();
                }
                String str3 = str2;
                Object obj6 = linkedHashMap2.get(str3);
                if (obj6 == null) {
                    obj6 = new ArrayList();
                    linkedHashMap2.put(str3, obj6);
                }
                ((List) obj6).add(obj5);
                i = 0;
            }
            TreeMap treeMap = new TreeMap(new tm(new cd1((byte) 19), (byte) 8));
            treeMap.putAll(linkedHashMap2);
            ArrayList arrayList4 = new ArrayList(treeMap.size());
            for (Map.Entry entry : treeMap.entrySet()) {
                String str4 = (String) entry.getKey();
                List list5 = (List) entry.getValue();
                str4.getClass();
                list5.getClass();
                arrayList4.add(new r01(str4, o35.Y(list5)));
            }
            s52Var = o35.Y(arrayList4);
        } else {
            s52Var = s52Var6;
        }
        s52 Y3 = ko4.C(str) ? s52Var6 : o35.Y(rnVar.b(str, nhVar.a(), new mn((byte) 1), new cu0((byte) 24)));
        Iterator it2 = list4.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it2.next();
            s01 s01Var6 = s01.j;
            if (vu6.a(((aw3) obj2).b) == u01Var2) {
                break;
            }
        }
        aw3 aw3Var4 = (aw3) obj2;
        int Y4 = v23.Y(w70.s(list4, 10));
        Map linkedHashMap3 = new LinkedHashMap(Y4 >= 16 ? Y4 : 16);
        for (aw3 aw3Var5 : list4) {
            linkedHashMap3.put(Long.valueOf(aw3Var5.a), aw3Var5.b);
        }
        sp3 sp3Var2 = linkedHashMap3 instanceof rp3 ? (rp3) linkedHashMap3 : null;
        if (sp3Var2 == null) {
            qp3 qp3Var = linkedHashMap3 instanceof qp3 ? (qp3) linkedHashMap3 : null;
            ?? build = qp3Var != null ? qp3Var.build() : null;
            if (build != null) {
                sp3Var = build;
                if (ko4.C(str) && u01Var2 == u01Var5) {
                    s52Var6 = o35.Y(list);
                }
                return new s01(false, Y2, u01Var2, str, s52Var, Y3, aw3Var4, sp3Var, s52Var6);
            }
            sp3Var2 = sp3.r;
            sp3Var2.getClass();
            if (!linkedHashMap3.isEmpty()) {
                tp3 tp3Var = new tp3(sp3Var2);
                tp3Var.putAll(linkedHashMap3);
                sp3Var2 = tp3Var.build();
            }
        }
        sp3Var = sp3Var2;
        if (ko4.C(str)) {
            s52Var6 = o35.Y(list);
        }
        return new s01(false, Y2, u01Var2, str, s52Var, Y3, aw3Var4, sp3Var, s52Var6);
    }
}
