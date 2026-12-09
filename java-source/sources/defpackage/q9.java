package defpackage;

import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.os.Bundle;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class q9 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ y9 p;

    public /* synthetic */ q9(y9 y9Var, byte b) {
        this.o = b;
        this.p = y9Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        Boolean bool;
        MediaController.TransportControls transportControls;
        u04 u04Var;
        MediaController.TransportControls transportControls2;
        MediaController.TransportControls transportControls3;
        byte b = this.o;
        int i = 1;
        t45 t45Var = t45.a;
        y9 y9Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                zb3 zb3Var = (zb3) y9Var.e.getValue();
                if (zb3Var != null && (bool = zb3Var.k) != null) {
                    boolean booleanValue = bool.booleanValue();
                    try {
                        q72 q72Var = y9Var.h;
                        if (q72Var != null) {
                            u33 n = q72Var.n();
                            int i2 = !booleanValue ? 1 : 0;
                            Bundle bundle = new Bundle();
                            bundle.putInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE", i2);
                            n.a("android.support.v4.media.session.action.SET_SHUFFLE_MODE", bundle);
                            break;
                        }
                    } catch (RuntimeException unused) {
                        break;
                    }
                }
                break;
            case 1:
                MediaController mediaController = y9Var.g;
                if (mediaController != null && (transportControls = mediaController.getTransportControls()) != null) {
                    transportControls.skipToNext();
                    break;
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                zb3 zb3Var2 = (zb3) y9Var.e.getValue();
                if (zb3Var2 != null && (u04Var = zb3Var2.l) != null) {
                    int ordinal = u04Var.ordinal();
                    if (ordinal == 0) {
                        i = 2;
                    } else if (ordinal != 1) {
                        if (ordinal != 2) {
                            g24.c();
                            break;
                        } else {
                            i = 0;
                        }
                    }
                    try {
                        q72 q72Var2 = y9Var.h;
                        if (q72Var2 != null) {
                            u33 n2 = q72Var2.n();
                            Bundle bundle2 = new Bundle();
                            bundle2.putInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE", i);
                            n2.a("android.support.v4.media.session.action.SET_REPEAT_MODE", bundle2);
                        }
                    } catch (RuntimeException unused2) {
                    }
                }
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                int i3 = y9Var.j - 1;
                y9Var.j = i3;
                if (i3 == 0) {
                    MediaSessionManager mediaSessionManager = y9Var.c;
                    if (mediaSessionManager != null) {
                        mediaSessionManager.removeOnActiveSessionsChangedListener(y9Var.m);
                    }
                    MediaController mediaController2 = y9Var.g;
                    if (mediaController2 != null) {
                        mediaController2.unregisterCallback(y9Var.n);
                    }
                    y9Var.g = null;
                    q72 q72Var3 = y9Var.h;
                    if (q72Var3 != null) {
                        try {
                            q72Var3.K(y9Var.i);
                        } catch (RuntimeException unused3) {
                        }
                    }
                    y9Var.h = null;
                    break;
                }
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                MediaController mediaController3 = y9Var.g;
                if (mediaController3 != null && (transportControls2 = mediaController3.getTransportControls()) != null) {
                    transportControls2.skipToPrevious();
                    break;
                }
                break;
            default:
                MediaController mediaController4 = y9Var.g;
                if (mediaController4 != null && (transportControls3 = mediaController4.getTransportControls()) != null) {
                    zb3 zb3Var3 = (zb3) y9Var.e.getValue();
                    if (zb3Var3 != null && zb3Var3.d) {
                        transportControls3.pause();
                        break;
                    } else {
                        transportControls3.play();
                        break;
                    }
                }
                break;
        }
        return t45Var;
        return t45Var;
    }
}
