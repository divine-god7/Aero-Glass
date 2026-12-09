package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uw3 implements a41 {
    public final HashMap o;
    public final HashMap p;

    public uw3() {
        this.o = new HashMap();
        this.p = new HashMap();
    }

    @Override // defpackage.a41
    public /* bridge */ /* synthetic */ a41 a(Class cls, ec3 ec3Var) {
        this.o.put(cls, ec3Var);
        this.p.remove(cls);
        return this;
    }

    public void b(z60 z60Var, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap hashMap = this.p;
        HashMap hashMap2 = this.o;
        tw3 tw3Var = new tw3(byteArrayOutputStream, hashMap2, hashMap);
        ec3 ec3Var = (ec3) hashMap2.get(z60.class);
        if (ec3Var != null) {
            ec3Var.a(z60Var, tw3Var);
        } else {
            throw new c41("No encoder for " + z60.class);
        }
    }

    public uw3(HashMap hashMap, HashMap hashMap2) {
        this.o = hashMap;
        this.p = hashMap2;
    }
}
