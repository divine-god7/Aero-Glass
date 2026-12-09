package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hd0 extends b13 {
    public final /* synthetic */ byte g = 0;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd0(ki6 ki6Var) {
        super(20);
        this.h = ki6Var;
    }

    @Override // defpackage.b13
    public final Object a(Object obj) {
        LinkedHashMap linkedHashMap;
        switch (this.g) {
            case u42.s /* 0 */:
                String str = (String) obj;
                str.getClass();
                return ((id0) this.h).o.E(str);
            default:
                String str2 = (String) obj;
                o35.q(str2);
                ki6 ki6Var = (ki6) this.h;
                ki6Var.T();
                o35.q(str2);
                da6 da6Var = ki6Var.p.q;
                xx6.V(da6Var);
                ki0 Z = da6Var.Z(str2);
                if (Z == null) {
                    return null;
                }
                gf6 gf6Var = ((ui6) ki6Var.o).t;
                ui6.m(gf6Var);
                gf6Var.B.b(str2, "Populate EES config from database on cache miss. appId");
                ki6Var.Z(str2, ki6Var.a0(str2, (byte[]) Z.p));
                hd0 hd0Var = ki6Var.y;
                synchronized (hd0Var.c) {
                    Set entrySet = hd0Var.b.b.entrySet();
                    entrySet.getClass();
                    linkedHashMap = new LinkedHashMap(entrySet.size());
                    Set<Map.Entry> entrySet2 = hd0Var.b.b.entrySet();
                    entrySet2.getClass();
                    for (Map.Entry entry : entrySet2) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                return (j06) linkedHashMap.get(str2);
        }
    }

    @Override // defpackage.b13
    public void b(Object obj, Object obj2, Object obj3) {
        switch (this.g) {
            case u42.s /* 0 */:
                ((String) obj).getClass();
                ((i54) obj2).close();
                break;
            default:
                super.b(obj, obj2, obj3);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd0(id0 id0Var) {
        super(25);
        this.h = id0Var;
    }
}
