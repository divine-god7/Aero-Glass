package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class iq0 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ List p;

    public /* synthetic */ iq0(List list, byte b) {
        this.o = b;
        this.p = list;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        List list = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Object obj = list.get(2);
                obj.getClass();
                return (Integer) obj;
            default:
                return Integer.valueOf(list.size());
        }
    }
}
