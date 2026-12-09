package defpackage;

import android.media.AudioManager;
import android.os.Build;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class o85 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ s85 p;
    public final /* synthetic */ c23 q;

    public /* synthetic */ o85(s85 s85Var, c23 c23Var, byte b) {
        this.o = b;
        this.p = s85Var;
        this.q = c23Var;
    }

    /* JADX WARN: Type inference failed for: r6v2, types: [fc, java.lang.Object] */
    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        final byte b2 = 0;
        t45 t45Var = t45.a;
        c23 c23Var = this.q;
        final s85 s85Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                final c23 k = s85Var.k(c23Var);
                s85Var.h(new zf1() { // from class: p85
                    @Override // defpackage.zf1
                    public final Object a() {
                        byte b3 = b2;
                        t45 t45Var2 = t45.a;
                        c23 c23Var2 = k;
                        s85 s85Var2 = s85Var;
                        switch (b3) {
                            case u42.s /* 0 */:
                                s85Var2.a(c23Var2);
                                break;
                            default:
                                s85Var2.a(c23Var2);
                                break;
                        }
                        return t45Var2;
                    }
                });
                break;
            case 1:
                s85Var.j(c23Var);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                if (s85Var.s == null) {
                    gc gcVar = null;
                    try {
                        Executor executor = s85Var.b;
                        o85 o85Var = new o85(s85Var, c23Var, (byte) 3);
                        c23Var.getClass();
                        if (Build.VERSION.SDK_INT >= 31) {
                            ?? r6 = new AudioManager.OnModeChangedListener() { // from class: fc
                                @Override // android.media.AudioManager.OnModeChangedListener
                                public final void onModeChanged(int i) {
                                    o85.this.a();
                                }
                            };
                            ((AudioManager) c23Var.p).addOnModeChangedListener(executor, r6);
                            gcVar = new gc(c23Var, r6, (byte) 0);
                        }
                    } catch (RuntimeException unused) {
                    }
                    s85Var.s = gcVar;
                }
                s85Var.j(c23Var);
                final c23 k2 = s85Var.k(c23Var);
                final byte b3 = 1;
                s85Var.h(new zf1() { // from class: p85
                    @Override // defpackage.zf1
                    public final Object a() {
                        byte b32 = b3;
                        t45 t45Var2 = t45.a;
                        c23 c23Var2 = k2;
                        s85 s85Var2 = s85Var;
                        switch (b32) {
                            case u42.s /* 0 */:
                                s85Var2.a(c23Var2);
                                break;
                            default:
                                s85Var2.a(c23Var2);
                                break;
                        }
                        return t45Var2;
                    }
                });
                break;
            default:
                s85Var.j(c23Var);
                break;
        }
        return t45Var;
    }
}
