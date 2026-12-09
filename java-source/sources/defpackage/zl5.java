package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zl5 {
    public final /* synthetic */ byte a;

    public /* synthetic */ zl5(byte b) {
        this.a = b;
    }

    public static final void a(final g53 g53Var, h4 h4Var, final ab0 ab0Var, ih1 ih1Var, final int i, final int i2) {
        int i3;
        ih1Var.e0(-1157908081);
        if ((i & 6) == 0) {
            i3 = (ih1Var.f(g53Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= ih1Var.f(h4Var) ? 32 : 16;
        }
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            if (i4 != 0) {
                h4Var = g70.p;
            }
            boolean z = (i3 & 112) == 32;
            Object P = ih1Var.P();
            if (z || P == yb0.a) {
                P = new dm2(ab0Var, h4Var, (byte) 22);
                ih1Var.m0(P);
            }
            ux5.c(g53Var, (pg1) P, ih1Var, i3 & 14);
        } else {
            ih1Var.X();
        }
        final h4 h4Var2 = h4Var;
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: ec5
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    zl5.a(g53.this, h4Var2, ab0Var, (ih1) obj, e44.Z(i | 1), i2);
                    return t45.a;
                }
            };
        }
    }

    public static final iw4 b(iw4 iw4Var, float f) {
        long j = iw4Var.a.b;
        wn4.a(j);
        long j2 = wn4.j(lw4.c(j) / f, j & 1095216660480L);
        long j3 = iw4Var.b.c;
        wn4.a(j3);
        return iw4.a(iw4Var, 0L, j2, null, null, 0L, null, wn4.j(lw4.c(j3) / f, 1095216660480L & j3), null, 0, 16646141);
    }

    public bh c(Context context, Looper looper, sh shVar, Object obj, kt1 kt1Var, lt1 lt1Var) {
        byte b = this.a;
        switch (b) {
            case u42.s /* 0 */:
                Object obj2 = shVar.e;
                Integer num = (Integer) shVar.f;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new dh4(context, looper, shVar, bundle, kt1Var, lt1Var);
            case 1:
                throw ge.g(obj);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
            default:
                em5 em5Var = (em5) kt1Var;
                em5 em5Var2 = (em5) lt1Var;
                switch (b) {
                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                        return new gn5(context, looper, shVar, (rs4) obj, em5Var, em5Var2);
                    case su3.INTEGER_FIELD_NUMBER /* 3 */:
                        return new ln5(context, looper, 308, shVar, em5Var, em5Var2);
                    default:
                        throw new UnsupportedOperationException("buildClient must be implemented");
                }
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new cv6(context, looper, 51, shVar, kt1Var, lt1Var);
        }
    }
}
