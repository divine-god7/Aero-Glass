package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class en extends rq4 implements sg1 {
    public /* synthetic */ nh s;
    public /* synthetic */ List t;
    public /* synthetic */ String u;
    public /* synthetic */ Set v;
    public final /* synthetic */ fn w;
    public final /* synthetic */ rn x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en(fn fnVar, rn rnVar, ne0 ne0Var) {
        super(5, ne0Var);
        this.w = fnVar;
        this.x = rnVar;
    }

    @Override // defpackage.sg1
    public final Object l(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        en enVar = new en(this.w, this.x, (ne0) obj5);
        enVar.s = (nh) obj;
        enVar.t = (List) obj2;
        enVar.u = (String) obj3;
        enVar.v = (Set) obj4;
        return enVar.t(t45.a);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        nh nhVar = this.s;
        List list = this.t;
        String str = this.u;
        Set set = this.v;
        u42.R(obj);
        List a = nhVar.a();
        List K0 = v70.K0(list, 7);
        long longValue = ((Number) this.w.d.a()).longValue();
        List list2 = (List) nhVar.e.getValue();
        a.getClass();
        str.getClass();
        rn rnVar = this.x;
        rnVar.getClass();
        list2.getClass();
        x41 x41Var = kf2.t;
        x41Var.getClass();
        set.getClass();
        ws2 x = w70.x();
        if (!K0.isEmpty()) {
            x.add(new gq2(lq2.a, o35.Y(K0)));
        }
        List list3 = a;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list3) {
            long j = ((bk) obj2).g;
            if (j > 0 && longValue - j <= 1209600000) {
                arrayList.add(obj2);
            }
        }
        List J0 = v70.J0(arrayList, new cd1((byte) 13));
        if (!J0.isEmpty()) {
            x.add(new gq2(kq2.a, o35.Y(J0)));
        }
        if (!x41Var.isEmpty()) {
            x.add(new gq2(jq2.a, gi4.p, o35.Y(x41Var)));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj3 : list3) {
            ph phVar = ((bk) obj3).f;
            Object obj4 = linkedHashMap.get(phVar);
            if (obj4 == null) {
                obj4 = new ArrayList();
                linkedHashMap.put(phVar, obj4);
            }
            ((List) obj4).add(obj3);
        }
        for (Map.Entry entry : v70.J0(linkedHashMap.entrySet(), new tm(new tm(new cd1((byte) 11), (byte) 2), (byte) 1))) {
            x.add(new gq2(new hq2((ph) entry.getKey()), o35.Y(v70.J0((List) entry.getValue(), new cd1((byte) 14)))));
        }
        if (!list2.isEmpty()) {
            x.add(new gq2(iq2.a, o35.Y(v70.J0(list2, new cd1((byte) 12)))));
        }
        return new um(o35.Y(w70.q(x)), str, o35.Y(ko4.C(str) ? v70.J0(list3, new tm(rnVar, (byte) 0)) : rnVar.b(str, a, new mn((byte) 1), new w5((byte) 28))), set);
    }
}
