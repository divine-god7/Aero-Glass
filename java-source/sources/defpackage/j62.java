package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class j62 implements Iterable, uc2 {
    public final /* synthetic */ byte o;
    public final Object p;

    public /* synthetic */ j62(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new k62((Iterator) ((zf1) obj).a());
            default:
                return new wr0((xr0) obj);
        }
    }
}
