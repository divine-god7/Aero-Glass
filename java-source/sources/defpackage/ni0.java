package defpackage;

import java.io.File;
import java.util.function.Predicate;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ni0 implements Predicate {
    public final /* synthetic */ byte a;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        File file = (File) obj;
        switch (this.a) {
            case u42.s /* 0 */:
                return file.getName().contains("trigger-heap-dump-collection-enabled");
            case 1:
                return file.getName().contains("trigger-heap-dump-generated");
            default:
                return file.exists();
        }
    }
}
