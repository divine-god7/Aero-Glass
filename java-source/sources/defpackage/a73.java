package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class a73 extends pe0 {
    public m93 r;
    public FileInputStream s;
    public FileLock t;
    public boolean u;
    public /* synthetic */ Object v;
    public final /* synthetic */ b73 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a73(b73 b73Var, pe0 pe0Var) {
        super(pe0Var);
        this.w = b73Var;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.d(null, this);
    }
}
