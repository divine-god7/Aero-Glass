package defpackage;

import java.io.File;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ox0 implements rb4 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final Object c;

    public ox0(File file, x71 x71Var) {
        this.a = (byte) 1;
        file.getClass();
        this.b = file;
        this.c = x71Var;
    }

    @Override // defpackage.rb4
    public final Iterator iterator() {
        switch (this.a) {
            case u42.s /* 0 */:
                return new nx0(new r15((s15) this.b), (mn) this.c);
            case 1:
                return new v71(this);
            default:
                return new f81(this);
        }
    }

    public /* synthetic */ ox0(rb4 rb4Var, bg1 bg1Var, byte b) {
        this.a = b;
        this.b = rb4Var;
        this.c = bg1Var;
    }
}
