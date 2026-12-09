package defpackage;

import com.siddastic.launcher.HomeActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yv1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ sy1 p;

    public /* synthetic */ yv1(sy1 sy1Var, byte b) {
        this.o = b;
        this.p = sy1Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        sy1 sy1Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                int i = HomeActivity.J0;
                return Float.valueOf(sy1Var != null ? ((Number) sy1Var.a.d()).floatValue() : 0.0f);
            case 1:
                return Boolean.valueOf(sy1Var == null || ((Number) sy1Var.a.d()).floatValue() >= 1.0f);
            default:
                return Boolean.valueOf(((Number) sy1Var.a.d()).floatValue() >= 1.0f);
        }
    }
}
