package defpackage;

import android.content.Context;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class l91 implements y4 {
    public final Context a;
    public final ExecutorService b;
    public final gr4 c;
    public final gr4 d;
    public final gr4 e;
    public final ConcurrentHashMap f;

    public l91(Context context) {
        final byte b = 0;
        ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor(new k91((byte) 0));
        newSingleThreadExecutor.getClass();
        this.a = context;
        this.b = newSingleThreadExecutor;
        this.c = new gr4(new zf1(this) { // from class: j91
            public final /* synthetic */ l91 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b2 = b;
                l91 l91Var = this.p;
                switch (b2) {
                    case u42.s /* 0 */:
                        try {
                            return n81.e(l91Var.a);
                        } catch (RuntimeException unused) {
                            return null;
                        }
                    case 1:
                        if (((n81) l91Var.c.getValue()) == null) {
                            return null;
                        }
                        try {
                            return FirebaseAnalytics.getInstance(l91Var.a);
                        } catch (RuntimeException unused2) {
                            return null;
                        }
                    default:
                        if (((n81) l91Var.c.getValue()) == null) {
                            return null;
                        }
                        try {
                            n81 b3 = n81.b();
                            b3.a();
                            o81 o81Var = (o81) b3.d.a(o81.class);
                            if (o81Var != null) {
                                return o81Var;
                            }
                            throw new NullPointerException("FirebaseCrashlytics component is not present.");
                        } catch (RuntimeException unused3) {
                            return null;
                        }
                }
            }
        });
        final byte b2 = 1;
        this.d = new gr4(new zf1(this) { // from class: j91
            public final /* synthetic */ l91 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b22 = b2;
                l91 l91Var = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        try {
                            return n81.e(l91Var.a);
                        } catch (RuntimeException unused) {
                            return null;
                        }
                    case 1:
                        if (((n81) l91Var.c.getValue()) == null) {
                            return null;
                        }
                        try {
                            return FirebaseAnalytics.getInstance(l91Var.a);
                        } catch (RuntimeException unused2) {
                            return null;
                        }
                    default:
                        if (((n81) l91Var.c.getValue()) == null) {
                            return null;
                        }
                        try {
                            n81 b3 = n81.b();
                            b3.a();
                            o81 o81Var = (o81) b3.d.a(o81.class);
                            if (o81Var != null) {
                                return o81Var;
                            }
                            throw new NullPointerException("FirebaseCrashlytics component is not present.");
                        } catch (RuntimeException unused3) {
                            return null;
                        }
                }
            }
        });
        final byte b3 = 2;
        this.e = new gr4(new zf1(this) { // from class: j91
            public final /* synthetic */ l91 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b22 = b3;
                l91 l91Var = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        try {
                            return n81.e(l91Var.a);
                        } catch (RuntimeException unused) {
                            return null;
                        }
                    case 1:
                        if (((n81) l91Var.c.getValue()) == null) {
                            return null;
                        }
                        try {
                            return FirebaseAnalytics.getInstance(l91Var.a);
                        } catch (RuntimeException unused2) {
                            return null;
                        }
                    default:
                        if (((n81) l91Var.c.getValue()) == null) {
                            return null;
                        }
                        try {
                            n81 b32 = n81.b();
                            b32.a();
                            o81 o81Var = (o81) b32.d.a(o81.class);
                            if (o81Var != null) {
                                return o81Var;
                            }
                            throw new NullPointerException("FirebaseCrashlytics component is not present.");
                        } catch (RuntimeException unused3) {
                            return null;
                        }
                }
            }
        });
        this.f = new ConcurrentHashMap();
    }

    @Override // defpackage.y4
    public final void a(c5 c5Var) {
        this.b.execute(new h7(this, c5Var, (byte) 5));
    }

    @Override // defpackage.y4
    public final void b(v55 v55Var, String str) {
        v55Var.getClass();
        ConcurrentHashMap concurrentHashMap = this.f;
        if (x92.j(concurrentHashMap.get(v55Var), str == null ? "" : str)) {
            return;
        }
        concurrentHashMap.put(v55Var, str != null ? str : "");
        this.b.execute(new oc(this, v55Var, str, (byte) 1));
    }
}
