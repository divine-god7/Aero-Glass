package defpackage;

import java.time.ZoneId;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class yn extends rq4 implements rg1 {
    public /* synthetic */ nh s;
    public /* synthetic */ Map t;
    public final /* synthetic */ zn u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn(zn znVar, ne0 ne0Var) {
        super(4, ne0Var);
        this.u = znVar;
    }

    @Override // defpackage.rg1
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        yn ynVar = new yn(this.u, (ne0) obj4);
        ynVar.s = (nh) obj;
        ynVar.t = (Map) obj2;
        return ynVar.t(t45.a);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        nh nhVar = this.s;
        Map map = this.t;
        u42.R(obj);
        List a = nhVar.a();
        int Y = v23.Y(w70.s(a, 10));
        if (Y < 16) {
            Y = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Y);
        for (Object obj2 : a) {
            linkedHashMap.put(z36.a(((bk) obj2).a), obj2);
        }
        zn znVar = this.u;
        qs1 qs1Var = new qs1((ZoneId) znVar.b.a());
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (linkedHashMap.containsKey((String) entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList l = qs1Var.l(linkedHashMap2, ((Number) znVar.c.a()).longValue());
        ArrayList arrayList = new ArrayList();
        int size = l.size();
        int i = 0;
        while (i < size) {
            Object obj3 = l.get(i);
            i++;
            bk bkVar = (bk) linkedHashMap.get((String) obj3);
            if (bkVar != null) {
                arrayList.add(bkVar);
            }
        }
        return arrayList;
    }
}
