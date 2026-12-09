package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class d46 extends a76 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ a86 v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d46(a86 a86Var, s36 s36Var, String str, String str2) {
        super(a86Var, true);
        this.s = (byte) 2;
        this.w = s36Var;
        this.t = str;
        this.u = str2;
        Objects.requireNonNull(a86Var);
        this.v = a86Var;
    }

    @Override // defpackage.a76
    public final void a() {
        switch (this.s) {
            case u42.s /* 0 */:
                u16 u16Var = this.v.f;
                o35.t(u16Var);
                u16Var.clearConditionalUserProperty(this.t, this.u, (Bundle) this.w);
                break;
            case 1:
                u16 u16Var2 = this.v.f;
                o35.t(u16Var2);
                u16Var2.getConditionalUserProperties(this.t, this.u, (l16) this.w);
                break;
            default:
                u16 u16Var3 = this.v.f;
                o35.t(u16Var3);
                u16Var3.setCurrentScreenByScionActivityInfo((s36) this.w, this.t, this.u, this.o);
                break;
        }
    }

    @Override // defpackage.a76
    public void b() {
        switch (this.s) {
            case 1:
                ((l16) this.w).r(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d46(a86 a86Var, String str, String str2, Object obj, byte b) {
        super(a86Var, true);
        this.s = b;
        this.t = str;
        this.u = str2;
        this.w = obj;
        this.v = a86Var;
    }
}
