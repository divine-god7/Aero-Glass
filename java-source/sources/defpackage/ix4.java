package defpackage;

import java.io.File;
import java.io.FileFilter;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ix4 implements FileFilter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ix4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                String name = file.getName();
                name.getClass();
                return name.startsWith(((l40) obj).a.concat("."));
            default:
                Set set = (Set) obj;
                file.getClass();
                String name2 = file.getName();
                name2.getClass();
                int lastIndexOf = name2.lastIndexOf(46, name2.length() - 1);
                return (lastIndexOf == -1 ? "" : name2.substring(lastIndexOf + 1, name2.length())).equals("jpg") && !set.contains(file);
        }
    }
}
