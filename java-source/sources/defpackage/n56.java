package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class n56 extends a76 {
    public final /* synthetic */ byte s = 1;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ a86 w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n56(a86 a86Var, String str, String str2, boolean z, l16 l16Var) {
        super(a86Var, true);
        this.t = str;
        this.u = str2;
        this.v = z;
        this.x = l16Var;
        this.w = a86Var;
    }

    @Override // defpackage.a76
    public final void a() {
        switch (this.s) {
            case u42.s /* 0 */:
                u16 u16Var = this.w.f;
                o35.t(u16Var);
                u16Var.getUserProperties(this.t, this.u, this.v, (l16) this.x);
                break;
            default:
                long j = this.o;
                a86 a86Var = this.w;
                if (a86Var.g < 157) {
                    u16 u16Var2 = a86Var.f;
                    o35.t(u16Var2);
                    u16Var2.logEvent(this.t, this.u, (Bundle) this.x, this.v, true, j);
                    break;
                } else {
                    long j2 = this.p;
                    u16 u16Var3 = a86Var.f;
                    o35.t(u16Var3);
                    u16Var3.logEventWithElapsedTime(this.t, this.u, (Bundle) this.x, this.v, true, j, j2);
                    break;
                }
        }
    }

    @Override // defpackage.a76
    public void b() {
        switch (this.s) {
            case u42.s /* 0 */:
                ((l16) this.x).r(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n56(a86 a86Var, String str, String str2, Bundle bundle, boolean z) {
        super(a86Var, true);
        this.t = str;
        this.u = str2;
        this.x = bundle;
        this.v = z;
        this.w = a86Var;
    }
}
