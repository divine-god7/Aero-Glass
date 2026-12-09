package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class du0 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ du0(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                float a = ((fu0) obj).a();
                float f = eu0.k.c;
                float i = nz5.i(a, f, f + 140.0f);
                float f2 = eu0.l.c;
                float i2 = nz5.i(a, f2, 140.0f + f2);
                float i3 = nz5.i(a, 3300.0f, 3650.0f);
                long j = b80.d;
                List list = eu0.m;
                return new b80(x92.G(x92.G(x92.G(j, ((b80) list.get(2)).a, i), ((b80) list.get(3)).a, i2), j, i3));
            default:
                ((w83) obj).setValue(null);
                return t45.a;
        }
    }
}
