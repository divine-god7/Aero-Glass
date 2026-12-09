package defpackage;

import android.os.Bundle;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class a46 extends a76 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ a86 t;
    public final /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a46(a86 a86Var, Boolean bool) {
        super(a86Var, true);
        this.s = (byte) 1;
        this.u = bool;
        Objects.requireNonNull(a86Var);
        this.t = a86Var;
    }

    @Override // defpackage.a76
    public final void a() {
        switch (this.s) {
            case u42.s /* 0 */:
                u16 u16Var = this.t.f;
                o35.t(u16Var);
                u16Var.setConditionalUserProperty((Bundle) this.u, this.o);
                break;
            case 1:
                u16 u16Var2 = this.t.f;
                o35.t(u16Var2);
                u16Var2.setMeasurementEnabled(((Boolean) this.u).booleanValue(), this.o);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                u16 u16Var3 = this.t.f;
                o35.t(u16Var3);
                u16Var3.retrieveAndUploadBatches(new b56(this, (m30) this.u));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                u16 u16Var4 = this.t.f;
                o35.t(u16Var4);
                u16Var4.logHealthData(5, "Error with data collection. Data lost.", new jc3((Throwable) this.u), new jc3(null), new jc3(null));
                break;
            default:
                u16 u16Var5 = this.t.f;
                o35.t(u16Var5);
                u16Var5.registerOnMeasurementEventListener((f76) this.u);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a46(a86 a86Var, Object obj, byte b) {
        super(a86Var, true);
        this.s = b;
        this.u = obj;
        this.t = a86Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a46(a86 a86Var, Throwable th) {
        super(a86Var, false);
        this.s = (byte) 3;
        this.u = th;
        this.t = a86Var;
    }
}
