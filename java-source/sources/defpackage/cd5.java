package defpackage;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cd5 extends rq4 implements rg1 {
    public /* synthetic */ List s;
    public /* synthetic */ nh t;
    public /* synthetic */ String u;
    public final /* synthetic */ rn v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cd5(rn rnVar, ne0 ne0Var) {
        super(4, ne0Var);
        this.v = rnVar;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        cd5 cd5Var = new cd5(this.v, (ne0) obj4);
        cd5Var.s = (List) obj;
        cd5Var.t = (nh) obj2;
        cd5Var.u = (String) obj3;
        return cd5Var.t(t45.a);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Map map;
        List list;
        Object obj2;
        bk bkVar;
        nh nhVar;
        String str;
        Object obj3;
        List list2;
        List list3 = this.s;
        nh nhVar2 = this.t;
        String str2 = this.u;
        u42.R(obj);
        str2.getClass();
        rn rnVar = this.v;
        rnVar.getClass();
        if (list3 == null) {
            return zc5.a;
        }
        Collator collator = Collator.getInstance();
        if (nhVar2 == null || (list2 = nhVar2.a) == null) {
            map = null;
        } else {
            List<aw3> list4 = list2;
            int Y = v23.Y(w70.s(list4, 10));
            if (Y < 16) {
                Y = 16;
            }
            map = new LinkedHashMap(Y);
            for (aw3 aw3Var : list4) {
                map.put(Long.valueOf(aw3Var.a), aw3Var.b);
            }
        }
        if (map == null) {
            map = t31.o;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj4 : list3) {
            fd5 fd5Var = ((ic5) obj4).a;
            dm3 dm3Var = new dm3(fd5Var.a, Long.valueOf(fd5Var.c));
            Object obj5 = linkedHashMap.get(dm3Var);
            if (obj5 == null) {
                obj5 = new ArrayList();
                linkedHashMap.put(dm3Var, obj5);
            }
            ((List) obj5).add(obj4);
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            dm3 dm3Var2 = (dm3) entry.getKey();
            List list5 = (List) entry.getValue();
            String str3 = (String) dm3Var2.o;
            long longValue = ((Number) dm3Var2.p).longValue();
            if (nhVar2 != null) {
                Iterator it = nhVar2.b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        list = list5;
                        obj2 = null;
                        obj3 = null;
                        break;
                    }
                    obj3 = it.next();
                    obj2 = null;
                    bk bkVar2 = (bk) obj3;
                    if (x92.j(bkVar2.a.a, str3)) {
                        list = list5;
                        if (bkVar2.a.c == longValue) {
                            break;
                        }
                    } else {
                        list = list5;
                    }
                    list5 = list;
                }
                bkVar = (bk) obj3;
            } else {
                list = list5;
                obj2 = null;
                bkVar = null;
            }
            if (bkVar == null || (str = bkVar.b) == null) {
                List list6 = list;
                collator.getClass();
                list6.getClass();
                Iterator it2 = list6.iterator();
                if (!it2.hasNext()) {
                    kp.u();
                    return obj2;
                }
                Object next = it2.next();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    nh nhVar3 = nhVar2;
                    if (collator.compare(((ic5) next).b, ((ic5) next2).b) > 0) {
                        next = next2;
                    }
                    nhVar2 = nhVar3;
                }
                nhVar = nhVar2;
                str = ((ic5) next).b;
            } else {
                nhVar = nhVar2;
            }
            fw3 fw3Var = (fw3) map.get(Long.valueOf(longValue));
            collator.getClass();
            arrayList.add(new fc5(str, bkVar, fw3Var, o35.Y(v70.J0(list, new yc5(collator, (byte) 1)))));
            nhVar2 = nhVar;
        }
        collator.getClass();
        List<fc5> J0 = v70.J0(arrayList, new yc5(collator, (byte) 0));
        if (ko4.C(str2)) {
            return new ad5(str2, o35.Y(J0));
        }
        Set Q0 = v70.Q0(rnVar.b(str2, J0, new mn((byte) 1), new hc5((byte) 3)));
        Set Q02 = v70.Q0(rnVar.b(str2, list3, new mn((byte) 1), new hc5((byte) 4)));
        ArrayList arrayList2 = new ArrayList();
        for (fc5 fc5Var : J0) {
            if (!Q0.contains(fc5Var)) {
                s52 s52Var = fc5Var.d;
                ArrayList arrayList3 = new ArrayList();
                for (Object obj6 : s52Var) {
                    if (Q02.contains((ic5) obj6)) {
                        arrayList3.add(obj6);
                    }
                }
                s52 Y2 = o35.Y(arrayList3);
                String str4 = fc5Var.a;
                bk bkVar3 = fc5Var.b;
                fw3 fw3Var2 = fc5Var.c;
                str4.getClass();
                Y2.getClass();
                fc5Var = !Y2.isEmpty() ? new fc5(str4, bkVar3, fw3Var2, Y2) : null;
            }
            if (fc5Var != null) {
                arrayList2.add(fc5Var);
            }
        }
        return new ad5(str2, o35.Y(arrayList2));
    }
}
