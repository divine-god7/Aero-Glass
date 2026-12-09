package defpackage;

import java.text.Collator;
import java.util.Comparator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yc5 implements Comparator {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Collator p;

    public /* synthetic */ yc5(Collator collator, byte b) {
        this.o = b;
        this.p = collator;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.o;
        Collator collator = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return collator.compare(((fc5) obj).a, ((fc5) obj2).a);
            default:
                return collator.compare(((ic5) obj).b, ((ic5) obj2).b);
        }
    }
}
