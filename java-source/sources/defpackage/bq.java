package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bq implements rb4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bq(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.rb4
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                return new k62((Object[]) obj);
            case 1:
                return ((Iterable) obj).iterator();
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return o35.S((pg1) obj);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return (Iterator) obj;
            default:
                return new es2((CharSequence) obj);
        }
    }
}
