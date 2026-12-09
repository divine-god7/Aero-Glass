package defpackage;

import android.app.Application;
import android.app.PictureInPictureUiState;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class la0 extends ka0 implements i85, yu1, i64, gd3, p93, s3, yf1 {
    public final CopyOnWriteArrayList A;
    public final CopyOnWriteArrayList B;
    public final CopyOnWriteArrayList C;
    public final CopyOnWriteArrayList D;
    public boolean E;
    public boolean F;
    public final gr4 G;
    public final gr4 H;
    public final gr4 I;
    public final fe0 p = new fe0();
    public final m04 q = new m04(new aa0(this, (byte) 1));
    public final f44 r;
    public h85 s;
    public final ha0 t;
    public final gr4 u;
    public final AtomicInteger v;
    public final ja0 w;
    public final CopyOnWriteArrayList x;
    public final CopyOnWriteArrayList y;
    public final CopyOnWriteArrayList z;

    public la0() {
        byte b = 1;
        h64 h64Var = new h64(this, new e9(this, (byte) 26));
        f44 f44Var = new f44(h64Var);
        this.r = f44Var;
        this.t = new ha0(this);
        this.u = new gr4(new ca0(this, b));
        this.v = new AtomicInteger();
        this.w = new ja0(this);
        this.x = new CopyOnWriteArrayList();
        this.y = new CopyOnWriteArrayList();
        this.z = new CopyOnWriteArrayList();
        this.A = new CopyOnWriteArrayList();
        this.B = new CopyOnWriteArrayList();
        this.C = new CopyOnWriteArrayList();
        this.D = new CopyOnWriteArrayList();
        this.G = new gr4(new ca0(this, (byte) 2));
        er2 er2Var = this.o;
        if (er2Var == null) {
            kp.w("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
            throw null;
        }
        byte b2 = 0;
        er2Var.a(new da0(this, b2));
        this.o.a(new da0(this, b));
        this.o.a(new uy3(this, b));
        h64Var.a();
        or4.p(this);
        ((f44) f44Var.q).B("android:support:activity-result", new ea0(this, b2));
        j(new jd3() { // from class: fa0
            @Override // defpackage.jd3
            public final void a(la0 la0Var) {
                la0Var.getClass();
                la0 la0Var2 = la0.this;
                Bundle m = ((f44) la0Var2.r.q).m("android:support:activity-result");
                if (m != null) {
                    ja0 ja0Var = la0Var2.w;
                    LinkedHashMap linkedHashMap = ja0Var.b;
                    LinkedHashMap linkedHashMap2 = ja0Var.a;
                    Bundle bundle = ja0Var.g;
                    ArrayList<Integer> integerArrayList = m.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
                    ArrayList<String> stringArrayList = m.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
                    if (stringArrayList == null || integerArrayList == null) {
                        return;
                    }
                    ArrayList<String> stringArrayList2 = m.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
                    if (stringArrayList2 != null) {
                        ja0Var.d.addAll(stringArrayList2);
                    }
                    Bundle bundle2 = m.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
                    if (bundle2 != null) {
                        bundle.putAll(bundle2);
                    }
                    int size = stringArrayList.size();
                    for (int i = 0; i < size; i++) {
                        String str = stringArrayList.get(i);
                        if (linkedHashMap.containsKey(str)) {
                            Integer num = (Integer) linkedHashMap.remove(str);
                            if (!bundle.containsKey(str)) {
                                o35.k(linkedHashMap2).remove(num);
                            }
                        }
                        Integer num2 = integerArrayList.get(i);
                        num2.getClass();
                        int intValue = num2.intValue();
                        String str2 = stringArrayList.get(i);
                        str2.getClass();
                        String str3 = str2;
                        linkedHashMap2.put(Integer.valueOf(intValue), str3);
                        ja0Var.b.put(str3, Integer.valueOf(intValue));
                    }
                }
            }
        });
        this.H = new gr4(new ca0(this, (byte) 3));
        this.I = new gr4(new ca0(this, (byte) 4));
    }

    public static final void l(la0 la0Var) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e) {
            if (!x92.j(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e;
            }
        } catch (NullPointerException e2) {
            if (!x92.j(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e2;
            }
        }
    }

    @Override // defpackage.p93
    public final y8 a() {
        return b().a().c;
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        k();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.t.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.gd3
    public final fd3 b() {
        return (fd3) this.I.getValue();
    }

    @Override // defpackage.i64
    public final f44 c() {
        return (f44) this.r.q;
    }

    public f85 e() {
        return (f85) this.H.getValue();
    }

    @Override // defpackage.yu1
    public final nk0 f() {
        p73 p73Var = new p73(mk0.b);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = p73Var.a;
        if (application != null) {
            linkedHashMap.put(e85.d, getApplication());
        }
        linkedHashMap.put(or4.d, this);
        linkedHashMap.put(or4.e, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            linkedHashMap.put(or4.f, extras);
        }
        return p73Var;
    }

    @Override // defpackage.i85
    public final h85 g() {
        if (getApplication() == null) {
            kp.w("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
            return null;
        }
        h85 h85Var = this.s;
        if (h85Var == null) {
            ga0 ga0Var = (ga0) getLastNonConfigurationInstance();
            if (ga0Var != null) {
                this.s = ga0Var.a;
            }
            h85Var = this.s;
            if (h85Var == null) {
                h85Var = new h85((byte) 0);
                this.s = h85Var;
            }
        }
        h85Var.getClass();
        return h85Var;
    }

    @Override // defpackage.br2
    public final er2 h() {
        return this.o;
    }

    public final void j(jd3 jd3Var) {
        fe0 fe0Var = this.p;
        fe0Var.getClass();
        la0 la0Var = fe0Var.b;
        if (la0Var != null) {
            jd3Var.a(la0Var);
        }
        fe0Var.a.add(jd3Var);
    }

    public final void k() {
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        decorView.setTag(2131296469, this);
        View decorView2 = getWindow().getDecorView();
        decorView2.getClass();
        decorView2.setTag(2131296473, this);
        View decorView3 = getWindow().getDecorView();
        decorView3.getClass();
        decorView3.setTag(2131296472, this);
        View decorView4 = getWindow().getDecorView();
        decorView4.getClass();
        decorView4.setTag(2131296471, this);
        View decorView5 = getWindow().getDecorView();
        decorView5.getClass();
        decorView5.setTag(2131296403, this);
        View decorView6 = getWindow().getDecorView();
        decorView6.getClass();
        decorView6.setTag(2131296470, this);
    }

    public final o3 m(final c3 c3Var, final d7 d7Var) {
        final ja0 ja0Var = this.w;
        ja0Var.getClass();
        final String str = "activity_rq#" + this.v.getAndIncrement();
        LinkedHashMap linkedHashMap = ja0Var.c;
        er2 er2Var = this.o;
        if (er2Var.i.compareTo(rq2.r) >= 0) {
            StringBuilder sb = new StringBuilder("LifecycleOwner ");
            sb.append(this);
            rq2 rq2Var = er2Var.i;
            sb.append(" is attempting to register while current state is ");
            sb.append(rq2Var);
            sb.append(". LifecycleOwners must call register before they are STARTED.");
            throw new IllegalStateException(sb.toString().toString());
        }
        ja0Var.c(str);
        n3 n3Var = (n3) linkedHashMap.get(str);
        if (n3Var == null) {
            n3Var = new n3(er2Var);
        }
        zq2 zq2Var = new zq2() { // from class: k3
            @Override // defpackage.zq2
            public final void l(br2 br2Var, qq2 qq2Var) {
                qq2 qq2Var2 = qq2.ON_START;
                ja0 ja0Var2 = ja0.this;
                String str2 = str;
                if (qq2Var2 != qq2Var) {
                    if (qq2.ON_STOP == qq2Var) {
                        ja0Var2.e.remove(str2);
                        return;
                    } else {
                        if (qq2.ON_DESTROY == qq2Var) {
                            ja0Var2.d(str2);
                            return;
                        }
                        return;
                    }
                }
                LinkedHashMap linkedHashMap2 = ja0Var2.e;
                Bundle bundle = ja0Var2.g;
                LinkedHashMap linkedHashMap3 = ja0Var2.f;
                c3 c3Var2 = c3Var;
                d7 d7Var2 = d7Var;
                linkedHashMap2.put(str2, new m3(c3Var2, d7Var2));
                if (linkedHashMap3.containsKey(str2)) {
                    Object obj = linkedHashMap3.get(str2);
                    linkedHashMap3.remove(str2);
                    c3Var2.b(obj);
                }
                b3 b3Var = (b3) w70.H(bundle, str2, b3.class);
                if (b3Var != null) {
                    bundle.remove(str2);
                    c3Var2.b(d7Var2.G(b3Var.p, b3Var.o));
                }
            }
        };
        n3Var.a.a(zq2Var);
        n3Var.b.add(zq2Var);
        linkedHashMap.put(str, n3Var);
        return new o3(ja0Var, str, d7Var, (byte) 0);
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (this.w.a(i, i2, intent)) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ((lw0) this.G.getValue()).a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        Iterator it = this.x.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((qd0) it.next()).accept(configuration);
        }
    }

    @Override // defpackage.ka0, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.r.x(bundle);
        fe0 fe0Var = this.p;
        fe0Var.getClass();
        fe0Var.b = this;
        Iterator it = fe0Var.a.iterator();
        while (it.hasNext()) {
            ((jd3) it.next()).a(this);
        }
        super.onCreate(bundle);
        int i = b14.o;
        z04.b(this);
        getPackageManager().hasSystemFeature("android.software.picture_in_picture");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onCreatePanelMenu(i, menu);
        getMenuInflater();
        Iterator it = ((CopyOnWriteArrayList) this.q.p).iterator();
        while (it.hasNext()) {
            ((df1) it.next()).a();
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        menuItem.getClass();
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i != 0) {
            return false;
        }
        Iterator it = ((CopyOnWriteArrayList) this.q.p).iterator();
        while (it.hasNext()) {
            if (((df1) it.next()).c()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.E = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.E = false;
            Iterator it = this.A.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((qd0) it.next()).accept(new h73(z, configuration));
            }
        } catch (Throwable th) {
            this.E = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Iterator it = this.z.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((qd0) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        menu.getClass();
        Iterator it = ((CopyOnWriteArrayList) this.q.p).iterator();
        while (it.hasNext()) {
            ((df1) it.next()).b();
        }
        super.onPanelClosed(i, menu);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z, Configuration configuration) {
        configuration.getClass();
        this.F = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.F = false;
            Iterator it = this.B.iterator();
            it.getClass();
            while (it.hasNext()) {
                ((qd0) it.next()).accept(new nq3(z, configuration));
            }
        } catch (Throwable th) {
            this.F = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureUiStateChanged(PictureInPictureUiState pictureInPictureUiState) {
        pictureInPictureUiState.getClass();
        super.onPictureInPictureUiStateChanged(pictureInPictureUiState);
        av6 a = zx5.a(pictureInPictureUiState);
        Iterator it = this.C.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((qd0) it.next()).accept(a);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        menu.getClass();
        if (i != 0) {
            return true;
        }
        super.onPreparePanel(i, view, menu);
        Iterator it = ((CopyOnWriteArrayList) this.q.p).iterator();
        while (it.hasNext()) {
            ((df1) it.next()).d();
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        if (this.w.a(i, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        ga0 ga0Var;
        h85 h85Var = this.s;
        if (h85Var == null && (ga0Var = (ga0) getLastNonConfigurationInstance()) != null) {
            h85Var = ga0Var.a;
        }
        if (h85Var == null) {
            return null;
        }
        ga0 ga0Var2 = new ga0();
        ga0Var2.a = h85Var;
        return ga0Var2;
    }

    @Override // defpackage.ka0, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        er2 er2Var = this.o;
        if (er2Var != null) {
            er2Var.c("setCurrentState");
            er2Var.e(rq2.q);
        }
        super.onSaveInstanceState(bundle);
        this.r.y(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        Iterator it = this.y.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((qd0) it.next()).accept(Integer.valueOf(i));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.D.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (d15.a()) {
                w55.a("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            ((xf1) this.u.getValue()).a();
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i) {
        k();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.t.a(decorView);
        super.setContentView(i);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        intent.getClass();
        super.startActivityForResult(intent, i);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4) {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        k();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.t.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        k();
        View decorView = getWindow().getDecorView();
        decorView.getClass();
        this.t.a(decorView);
        super.setContentView(view, layoutParams);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        if (this.E) {
            return;
        }
        Iterator it = this.A.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((qd0) it.next()).accept(new h73(z));
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z) {
        if (this.F) {
            return;
        }
        Iterator it = this.B.iterator();
        it.getClass();
        while (it.hasNext()) {
            ((qd0) it.next()).accept(new nq3(z));
        }
    }
}
