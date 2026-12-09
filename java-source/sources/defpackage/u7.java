package defpackage;

import android.app.role.RoleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.os.Build;
import com.siddastic.launcher.core.data.notifications.DotsListenerService;
import java.util.HashSet;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class u7 implements v21 {
    public final Context a;

    public u7(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // defpackage.v21
    public void a(final fv6 fv6Var) {
        tc0 tc0Var = new tc0("EmojiCompatInitializer");
        final ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), tc0Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new Runnable() { // from class: y21
            @Override // java.lang.Runnable
            public final void run() {
                u7 u7Var = u7.this;
                fv6 fv6Var2 = fv6Var;
                ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
                try {
                    ae1 x = kp0.x(u7Var.a);
                    if (x == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    zd1 zd1Var = (zd1) ((v21) x.b);
                    synchronized (zd1Var.c) {
                        zd1Var.e = threadPoolExecutor2;
                    }
                    ((v21) x.b).a(new z21(fv6Var2, threadPoolExecutor2));
                } catch (Throwable th) {
                    fv6Var2.a(th);
                    threadPoolExecutor2.shutdown();
                }
            }
        });
    }

    public Object b(Bitmap bitmap, z43 z43Var) {
        ib3 ib3Var = ib3.p;
        lq0 lq0Var = vw0.a;
        bq0 bq0Var = bq0.q;
        ib3Var.getClass();
        return kp0.Z(w70.Z(ib3Var, bq0Var), new p(this, bitmap, null, (byte) 20), z43Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(defpackage.pe0 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.y43
            if (r0 == 0) goto L13
            r0 = r6
            y43 r0 = (defpackage.y43) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            y43 r0 = new y43
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.r
            int r1 = r0.t
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 != r3) goto L26
            defpackage.u42.R(r6)
            goto L4e
        L26:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            return r2
        L2c:
            defpackage.u42.R(r6)
            ib3 r6 = defpackage.ib3.p
            lq0 r1 = defpackage.vw0.a
            bq0 r1 = defpackage.bq0.q
            r6.getClass()
            rh0 r6 = defpackage.w70.Z(r6, r1)
            gy1 r1 = new gy1
            r4 = 14
            r1.<init>(r5, r2, r4)
            r0.t = r3
            java.lang.Object r5 = defpackage.kp0.Z(r6, r1, r0)
            bi0 r6 = defpackage.bi0.o
            if (r5 != r6) goto L4e
            return r6
        L4e:
            t45 r5 = defpackage.t45.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u7.c(pe0):java.lang.Object");
    }

    public boolean d() {
        ActivityInfo activityInfo;
        Context context = this.a;
        RoleManager roleManager = (RoleManager) context.getSystemService(RoleManager.class);
        if (roleManager == null || !roleManager.isRoleHeld("android.app.role.HOME")) {
            return false;
        }
        Intent addCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME");
        addCategory.getClass();
        ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(addCategory, 65536);
        return x92.j((resolveActivity == null || (activityInfo = resolveActivity.activityInfo) == null) ? null : activityInfo.packageName, context.getPackageName());
    }

    public boolean e() {
        Context context = this.a;
        return ((HashSet) yb3.a(context)).contains(context.getPackageName());
    }

    public Intent f() {
        Context context = this.a;
        RoleManager roleManager = (RoleManager) context.getSystemService(RoleManager.class);
        if (roleManager == null || !roleManager.isRoleHeld("android.app.role.HOME")) {
            Build.MANUFACTURER.getClass();
            if (!yp0.a()) {
                RoleManager roleManager2 = (RoleManager) context.getSystemService(RoleManager.class);
                if (roleManager2 != null) {
                    if (!roleManager2.isRoleAvailable("android.app.role.HOME")) {
                        roleManager2 = null;
                    }
                    if (roleManager2 != null) {
                        return roleManager2.createRequestRoleIntent("android.app.role.HOME");
                    }
                }
                return null;
            }
        }
        return new Intent("android.settings.HOME_SETTINGS");
    }

    public Intent g() {
        Intent intent = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
        int i = Build.VERSION.SDK_INT;
        Context context = this.a;
        Intent putExtra = i >= 30 ? new Intent("android.settings.NOTIFICATION_LISTENER_DETAIL_SETTINGS").putExtra("android.provider.extra.NOTIFICATION_LISTENER_COMPONENT_NAME", new ComponentName(context, (Class<?>) DotsListenerService.class).flattenToString()) : null;
        if (putExtra != null) {
            Intent intent2 = context.getPackageManager().resolveActivity(putExtra, 0) != null ? putExtra : null;
            if (intent2 != null) {
                intent = intent2;
            }
        }
        Intent addFlags = intent.addFlags(268435456);
        addFlags.getClass();
        return addFlags;
    }

    public /* synthetic */ u7(Context context, boolean z) {
        this.a = context;
    }
}
