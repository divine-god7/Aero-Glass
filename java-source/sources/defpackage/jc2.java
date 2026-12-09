package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class jc2 implements ec3 {
    public final /* synthetic */ byte a;

    @Override // defpackage.z31
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case u42.s /* 0 */:
                throw new c41("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                fc3 fc3Var = (fc3) obj2;
                fc3Var.a(tw3.f, entry.getKey());
                fc3Var.a(tw3.g, entry.getValue());
                return;
            default:
                throw new c41("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
