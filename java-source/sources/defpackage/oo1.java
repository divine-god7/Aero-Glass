package defpackage;

import android.app.UiModeManager;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class oo1 implements bg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ w83 q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ oo1(zf1 zf1Var, boolean z, w83 w83Var, hn4 hn4Var) {
        this.r = zf1Var;
        this.p = z;
        this.q = w83Var;
        this.s = hn4Var;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, qo1] */
    @Override // defpackage.bg1
    public final Object k(Object obj) {
        Object icVar;
        long floatToRawIntBits;
        int floatToRawIntBits2;
        byte b = this.o;
        Object obj2 = this.s;
        w83 w83Var = this.q;
        boolean z = this.p;
        Object obj3 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                Context context = (Context) obj3;
                zm1 zm1Var = (zm1) obj2;
                ((ex0) obj).getClass();
                ro1 ro1Var = new ro1(zm1Var, z, w83Var);
                o35.V(context, ro1Var, new IntentFilter("android.os.action.POWER_SAVE_MODE_CHANGED"), null, 4);
                final po1 po1Var = new po1(context, zm1Var, z, w83Var);
                if (Build.VERSION.SDK_INT < 34) {
                    icVar = new oc0((byte) 15);
                } else {
                    UiModeManager uiModeManager = (UiModeManager) context.getSystemService(UiModeManager.class);
                    if (uiModeManager == null) {
                        icVar = new oc0((byte) 16);
                    } else {
                        ?? r2 = new UiModeManager.ContrastChangeListener() { // from class: qo1
                            @Override // android.app.UiModeManager.ContrastChangeListener
                            public final void onContrastChanged(float f) {
                                po1.this.a();
                            }
                        };
                        uiModeManager.addContrastChangeListener(context.getMainExecutor(), r2);
                        icVar = new ic(uiModeManager, r2, (byte) 5);
                    }
                }
                return new so1(context, ro1Var, icVar, (byte) 0);
            default:
                hn4 hn4Var = (hn4) obj2;
                t24 t24Var = (t24) obj;
                t24Var.getClass();
                Object a = ((zf1) obj3).a();
                if ((((qc3) a).a & 9223372034707292159L) == 9205357640488583168L || x92.j((vy3) w83Var.getValue(), vy3.e) || z) {
                    a = null;
                }
                qc3 qc3Var = (qc3) a;
                qc3 qc3Var2 = qc3Var != null ? new qc3(qc3.e(qc3Var.a, ((vy3) w83Var.getValue()).c())) : null;
                if (qc3Var2 != null) {
                    long j = qc3Var2.a;
                    float intBitsToFloat = Float.intBitsToFloat((int) (t24Var.F >> 32));
                    float d = qc3.d(j);
                    if (d != 0.0f && intBitsToFloat > 0.0f) {
                        float f = d / intBitsToFloat;
                        if (f > 1.0f) {
                            f = 1.0f;
                        }
                        float f2 = f * 0.1f;
                        if (Math.abs(Float.intBitsToFloat((int) (j >> 32))) >= Math.abs(Float.intBitsToFloat((int) (j & 4294967295L)))) {
                            floatToRawIntBits = Float.floatToRawIntBits(f2 + 1.0f);
                            floatToRawIntBits2 = Float.floatToRawIntBits(1.0f - (f2 / 2.0f));
                        } else {
                            floatToRawIntBits = Float.floatToRawIntBits(1.0f - (f2 / 2.0f));
                            floatToRawIntBits2 = Float.floatToRawIntBits(f2 + 1.0f);
                        }
                    } else {
                        floatToRawIntBits = Float.floatToRawIntBits(1.0f);
                        floatToRawIntBits2 = Float.floatToRawIntBits(1.0f);
                    }
                } else {
                    floatToRawIntBits = Float.floatToRawIntBits(1.0f);
                    floatToRawIntBits2 = Float.floatToRawIntBits(1.0f);
                }
                long j2 = (floatToRawIntBits << 32) | (floatToRawIntBits2 & 4294967295L);
                t24Var.p(Float.intBitsToFloat((int) (j2 >> 32)) * ((Number) hn4Var.getValue()).floatValue());
                t24Var.q(Float.intBitsToFloat((int) (j2 & 4294967295L)) * ((Number) hn4Var.getValue()).floatValue());
                t24Var.I(((Number) hn4Var.getValue()).floatValue() * (qc3Var2 != null ? Float.intBitsToFloat((int) (qc3Var2.a >> 32)) : 0.0f) * 0.12f);
                t24Var.K(((Number) hn4Var.getValue()).floatValue() * (qc3Var2 != null ? Float.intBitsToFloat((int) (qc3Var2.a & 4294967295L)) : 0.0f) * 0.12f);
                t24Var.c(((Number) hn4Var.getValue()).floatValue());
                return t45.a;
        }
    }

    public /* synthetic */ oo1(Context context, zm1 zm1Var, boolean z, w83 w83Var) {
        this.r = context;
        this.s = zm1Var;
        this.p = z;
        this.q = w83Var;
    }
}
