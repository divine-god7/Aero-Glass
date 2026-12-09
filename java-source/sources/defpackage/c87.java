package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class c87 extends fo5 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c87(String str, Class cls, boolean z, boolean z2, byte b) {
        super(str, cls, z, z2);
        this.f = b;
    }

    @Override // defpackage.fo5
    public void a(Iterator it, wo5 wo5Var) {
        switch (this.f) {
            case u42.s /* 0 */:
                if (it.hasNext()) {
                    Object next = it.next();
                    boolean hasNext = it.hasNext();
                    String str = this.a;
                    if (!hasNext) {
                        wo5Var.a(next, str);
                        break;
                    } else {
                        StringBuilder sb = new StringBuilder("[");
                        sb.append(next);
                        do {
                            sb.append(',');
                            sb.append(it.next());
                        } while (it.hasNext());
                        sb.append(']');
                        wo5Var.a(sb.toString(), str);
                        break;
                    }
                }
                break;
            default:
                super.a(it, wo5Var);
                break;
        }
    }

    @Override // defpackage.fo5
    public void b(Object obj, wo5 wo5Var) {
        switch (this.f) {
            case 1:
                jq5 jq5Var = (jq5) obj;
                if (jq5Var != null) {
                    hq5 hq5Var = jq5Var.a.q;
                    hq5Var.getClass();
                    int i = 0;
                    while (true) {
                        if (!(i < hq5Var.d() - hq5Var.b())) {
                            break;
                        } else if (i >= hq5Var.d() - hq5Var.b()) {
                            kp.u();
                            break;
                        } else {
                            iq5 iq5Var = hq5Var.p;
                            int b = hq5Var.b() + i;
                            i++;
                            Map.Entry entry = (Map.Entry) iq5Var.o[b];
                            if (((Set) entry.getValue()).isEmpty()) {
                                wo5Var.a(null, (String) entry.getKey());
                            } else {
                                Iterator it = ((Set) entry.getValue()).iterator();
                                while (it.hasNext()) {
                                    wo5Var.a(it.next(), (String) entry.getKey());
                                }
                            }
                        }
                    }
                }
                break;
            default:
                super.b(obj, wo5Var);
                break;
        }
    }
}
