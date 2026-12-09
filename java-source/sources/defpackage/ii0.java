package defpackage;

import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ii0 implements FilenameFilter {
    public final /* synthetic */ byte a;

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        switch (this.a) {
            case u42.s /* 0 */:
                break;
            case 1:
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Object[] objArr = {"trigger-heap-dump-generated", "trigger-heap-dump-collection-enabled"};
                ArrayList arrayList = new ArrayList(2);
                for (int i = 0; i < 2; i++) {
                    Object obj = objArr[i];
                    Objects.requireNonNull(obj);
                    arrayList.add(obj);
                }
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                if (!str.startsWith("event") || str.endsWith("_")) {
                    break;
                }
                break;
            default:
                if (!str.toLowerCase().endsWith(".hprof") && !str.toLowerCase().endsWith(".perfetto-java-heap-dump")) {
                    break;
                }
                break;
        }
        return false;
    }
}
