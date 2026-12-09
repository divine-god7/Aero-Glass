package defpackage;

import java.io.File;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class cv0 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ fv0 p;

    public /* synthetic */ cv0(fv0 fv0Var, byte b) {
        this.o = b;
        this.p = fv0Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        fv0 fv0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new p03(new File(fv0Var.a.getNoBackupFilesDir(), "depth_looking"), new la(fv0Var, (byte) 16));
            default:
                return tt6.b(fv0Var.a);
        }
    }
}
