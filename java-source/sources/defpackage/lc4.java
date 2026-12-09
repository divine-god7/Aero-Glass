package defpackage;

import java.io.FileInputStream;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lc4 implements cc4 {
    public final vc4 o;

    public lc4(vc4 vc4Var) {
        vc4Var.getClass();
        this.o = vc4Var;
    }

    @Override // defpackage.cc4
    public final Object f() {
        return new kc4(this.o.a(null), null, null);
    }

    @Override // defpackage.cc4
    public final void l(Object obj, l45 l45Var) {
        byte[] bytes = hc2.d.b(kc4.Companion.serializer(), (kc4) obj).getBytes(c60.a);
        bytes.getClass();
        l45Var.o.write(bytes);
    }

    @Override // defpackage.cc4
    public final Object s(FileInputStream fileInputStream) {
        try {
            hc2 hc2Var = hc2.d;
            String str = new String(pp6.b(fileInputStream), c60.a);
            av6 av6Var = hc2Var.b;
            return (kc4) hc2Var.a(kc4.Companion.serializer(), str);
        } catch (Exception e) {
            throw new fi0("Cannot parse session data", e);
        }
    }
}
