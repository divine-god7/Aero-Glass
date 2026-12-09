package defpackage;

import java.io.File;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class lx4 extends ah1 implements bg1 {
    public static final lx4 v = new lx4(1, File.class, "isFile", "isFile()Z", 0);

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        File file = (File) obj;
        file.getClass();
        return Boolean.valueOf(file.isFile());
    }
}
