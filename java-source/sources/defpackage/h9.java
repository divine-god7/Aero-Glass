package defpackage;

import android.app.WallpaperColors;
import android.app.WallpaperManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.LauncherApps;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class h9 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h9(Object obj, Object obj2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
        this.v = obj2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        bi0 bi0Var = bi0.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((h9) r((ne0) obj2, (zv3) obj)).t(t45Var);
            case 1:
                return ((h9) r((ne0) obj2, (zv3) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((h9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return ((h9) r((ne0) obj2, (zv3) obj)).t(t45Var);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((h9) r((ne0) obj2, (io0) obj)).t(t45Var);
            case 5:
                return ((h9) r((ne0) obj2, (d43) obj)).t(t45Var);
            case 6:
                return ((h9) r((ne0) obj2, (zv3) obj)).t(t45Var);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((h9) r((ne0) obj2, (w83) obj)).t(t45Var);
                return bi0Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return ((h9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 9:
                return ((h9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 10:
                return ((h9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 11:
                return ((h9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case w17.c /* 12 */:
                return ((h9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 13:
                ((h9) r((ne0) obj2, (yv3) obj)).t(t45Var);
                return bi0Var;
            case 14:
                return ((h9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case ho4.e /* 15 */:
                ((h9) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return bi0Var;
            case 16:
                return ((h9) r((ne0) obj2, (j15) obj)).t(t45Var);
            case 17:
                return ((h9) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((h9) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.v;
        switch (b) {
            case u42.s /* 0 */:
                h9 h9Var = new h9((y8) obj2, ne0Var, (byte) 0);
                h9Var.u = obj;
                return h9Var;
            case 1:
                h9 h9Var2 = new h9((f44) obj2, ne0Var, (byte) 1);
                h9Var2.u = obj;
                return h9Var2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new h9((gp) this.u, (nh) obj2, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                h9 h9Var3 = new h9((w40) obj2, ne0Var, (byte) 3);
                h9Var3.u = obj;
                return h9Var3;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                h9 h9Var4 = new h9((List) obj2, ne0Var, (byte) 4);
                h9Var4.u = obj;
                return h9Var4;
            case 5:
                h9 h9Var5 = new h9((ep0) obj2, ne0Var, (byte) 5);
                h9Var5.u = obj;
                return h9Var5;
            case 6:
                h9 h9Var6 = new h9((ta1) obj2, ne0Var, (byte) 6);
                h9Var6.u = obj;
                return h9Var6;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                h9 h9Var7 = new h9((Context) obj2, ne0Var, (byte) 7);
                h9Var7.u = obj;
                return h9Var7;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new h9((y02) this.u, (md5) obj2, ne0Var, (byte) 8);
            case 9:
                return new h9((y02) this.u, (kc5) obj2, ne0Var, (byte) 9);
            case 10:
                return new h9((View) this.u, (r12) obj2, ne0Var, (byte) 10);
            case 11:
                h9 h9Var8 = new h9((e42) obj2, ne0Var, (byte) 11);
                h9Var8.u = obj;
                return h9Var8;
            case w17.c /* 12 */:
                return new h9((pg1) this.u, (dn3) obj2, ne0Var, (byte) 12);
            case 13:
                h9 h9Var9 = new h9((ContentResolver) obj2, ne0Var, (byte) 13);
                h9Var9.u = obj;
                return h9Var9;
            case 14:
                h9 h9Var10 = new h9((pg1) obj2, ne0Var, (byte) 14);
                h9Var10.u = obj;
                return h9Var10;
            case ho4.e /* 15 */:
                return new h9((s42) this.u, (l14) obj2, ne0Var, (byte) 15);
            case 16:
                h9 h9Var11 = new h9((h35) obj2, ne0Var, (byte) 16);
                h9Var11.u = obj;
                return h9Var11;
            case 17:
                return new h9((h35) this.u, (zf1) obj2, ne0Var, (byte) 17);
            default:
                return new h9((ly3) this.u, (View) obj2, ne0Var, (byte) 18);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ax
    public final Object t(Object obj) {
        Object b;
        byte b2 = this.s;
        byte b3 = 4;
        byte b4 = 2;
        int i = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        Object obj2 = this.v;
        byte b5 = 1;
        ne0 ne0Var = null;
        switch (b2) {
            case u42.s /* 0 */:
                y8 y8Var = (y8) obj2;
                zv3 zv3Var = (zv3) this.u;
                boolean z = this.t;
                if (z) {
                    if (z) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                zj3 zj3Var = new zj3(new e9(zv3Var, objArr3 == true ? 1 : 0));
                ((LauncherApps) y8Var.b).registerCallback(zj3Var);
                g9 g9Var = new g9(zv3Var, objArr2 == true ? 1 : 0);
                Context context = (Context) y8Var.a;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.MANAGED_PROFILE_ADDED");
                intentFilter.addAction("android.intent.action.MANAGED_PROFILE_REMOVED");
                intentFilter.addAction("android.intent.action.MANAGED_PROFILE_AVAILABLE");
                intentFilter.addAction("android.intent.action.MANAGED_PROFILE_UNAVAILABLE");
                intentFilter.addAction("android.intent.action.MANAGED_PROFILE_UNLOCKED");
                if (Build.VERSION.SDK_INT >= 35) {
                    intentFilter.addAction("android.intent.action.PROFILE_ADDED");
                    intentFilter.addAction("android.intent.action.PROFILE_REMOVED");
                    intentFilter.addAction("android.intent.action.PROFILE_AVAILABLE");
                    intentFilter.addAction("android.intent.action.PROFILE_UNAVAILABLE");
                }
                o35.V(context, g9Var, intentFilter, null, 4);
                f9 f9Var = new f9(y8Var, zj3Var, g9Var, objArr == true ? 1 : 0);
                this.u = null;
                this.t = true;
                return w70.l(zv3Var, f9Var, this) == bi0Var ? bi0Var : t45Var;
            case 1:
                f44 f44Var = (f44) obj2;
                final zv3 zv3Var2 = (zv3) this.u;
                boolean z2 = this.t;
                if (z2) {
                    if (z2) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                WallpaperManager.OnColorsChangedListener onColorsChangedListener = new WallpaperManager.OnColorsChangedListener() { // from class: hc
                    @Override // android.app.WallpaperManager.OnColorsChangedListener
                    public final void onColorsChanged(WallpaperColors wallpaperColors, int i2) {
                        if ((i2 & 3) != 0) {
                            zv3.this.c(t45.a);
                        }
                    }
                };
                ((WallpaperManager) f44Var.p).addOnColorsChangedListener(onColorsChangedListener, new Handler(Looper.getMainLooper()));
                ic icVar = new ic(f44Var, onColorsChangedListener, objArr4 == true ? 1 : 0);
                this.u = null;
                this.t = true;
                return w70.l(zv3Var2, icVar, this) == bi0Var ? bi0Var : t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                boolean z3 = this.t;
                if (z3) {
                    if (z3) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                n13 n13Var = ((gp) this.u).b;
                nh nhVar = (nh) obj2;
                this.t = true;
                k40 k40Var = (k40) n13Var.o;
                List list = nhVar.a;
                ArrayList arrayList = new ArrayList(w70.s(list, 10));
                Iterator it = list.iterator();
                while (true) {
                    int i2 = i;
                    if (!it.hasNext()) {
                        List list2 = nhVar.b;
                        ArrayList arrayList2 = new ArrayList(w70.s(list2, 10));
                        Iterator it2 = list2.iterator();
                        while (it2.hasNext()) {
                            bk bkVar = (bk) it2.next();
                            uk ukVar = bkVar.a;
                            String str = ukVar.a;
                            String str2 = ukVar.b;
                            long j = ukVar.c;
                            String str3 = bkVar.b;
                            String name = bkVar.c.name();
                            float f = bkVar.d;
                            long j2 = bkVar.e;
                            Iterator it3 = it2;
                            ph phVar = bkVar.f;
                            arrayList2.add(new ak(str, str2, j, str3, name, f, j2, phVar != null ? phVar.name() : null, bkVar.g));
                            it2 = it3;
                        }
                        Object M = or4.M(k40Var.a, new j40(k40Var, arrayList, arrayList2, null, (byte) 0), this);
                        if (M != bi0Var) {
                            M = t45Var;
                        }
                        if (M != bi0Var) {
                            M = t45Var;
                        }
                        return M == bi0Var ? bi0Var : t45Var;
                    }
                    Object next = it.next();
                    i = i2 + 1;
                    if (i2 < 0) {
                        w70.g0();
                        throw null;
                    }
                    aw3 aw3Var = (aw3) next;
                    arrayList.add(new bw3(aw3Var.a, aw3Var.b.name(), aw3Var.c, aw3Var.d, i2));
                }
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                zv3 zv3Var3 = (zv3) this.u;
                boolean z4 = this.t;
                if (!z4) {
                    u42.R(obj);
                    this.u = null;
                    this.t = true;
                    return ((w40) obj2).d(zv3Var3, this) == bi0Var ? bi0Var : t45Var;
                }
                if (z4) {
                    u42.R(obj);
                    return t45Var;
                }
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                boolean z5 = this.t;
                if (!z5) {
                    u42.R(obj);
                    io0 io0Var = (io0) this.u;
                    this.t = true;
                    return x92.g.h((List) obj2, io0Var, this) == bi0Var ? bi0Var : t45Var;
                }
                if (z5) {
                    u42.R(obj);
                    return t45Var;
                }
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                boolean z6 = this.t;
                if (!z6) {
                    u42.R(obj);
                    d43 d43Var = (d43) this.u;
                    this.t = true;
                    return ((ep0) obj2).e(d43Var, this) == bi0Var ? bi0Var : t45Var;
                }
                if (z6) {
                    u42.R(obj);
                    return t45Var;
                }
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                zv3 zv3Var4 = (zv3) this.u;
                boolean z7 = this.t;
                if (z7) {
                    if (z7) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                uo0 uo0Var = new uo0(zv3Var4, b5);
                this.u = null;
                this.t = true;
                return ((ta1) obj2).b(uo0Var, this) == bi0Var ? bi0Var : t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                w83 w83Var = (w83) this.u;
                boolean z8 = this.t;
                if (z8) {
                    if (!z8) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        u42.R(obj);
                        kp.o();
                    }
                    return null;
                }
                u42.R(obj);
                e6 e6Var = new e6(w83Var, (byte) 7);
                this.u = null;
                this.t = true;
                ps1.W((Context) obj2, e6Var, this);
                return bi0Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                y02 y02Var = (y02) this.u;
                boolean z9 = this.t;
                if (z9) {
                    if (z9) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                ha1 b6 = y02Var.e.b();
                lx0 lx0Var = new lx0(y02Var, (md5) obj2, b3);
                this.t = true;
                return b6.b(lx0Var, this) == bi0Var ? bi0Var : t45Var;
            case 9:
                boolean z10 = this.t;
                if (z10) {
                    if (z10) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                y02 y02Var2 = (y02) this.u;
                ha1 z11 = w70.z(new p02(new ya1(y02Var2.p, (byte) 1), y02Var2, (byte) 0));
                uo0 uo0Var2 = new uo0((kc5) obj2, (byte) 3);
                this.t = true;
                return z11.b(uo0Var2, this) == bi0Var ? bi0Var : t45Var;
            case 10:
                View view = (View) this.u;
                boolean z12 = this.t;
                if (z12) {
                    if (z12) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                WallpaperManager wallpaperManager = WallpaperManager.getInstance(view.getContext());
                po0 W = o35.W(new e9((r12) obj2, (byte) 9));
                lx0 lx0Var2 = new lx0((Object) view, (Object) wallpaperManager, (byte) 5);
                this.t = true;
                return W.b(lx0Var2, this) == bi0Var ? bi0Var : t45Var;
            case 11:
                ai0 ai0Var = (ai0) this.u;
                boolean z13 = this.t;
                if (z13) {
                    if (z13) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                cz3 cz3Var = new cz3();
                e42 e42Var = (e42) obj2;
                bg4 bg4Var = e42Var.C.a;
                bb1 bb1Var = new bb1(cz3Var, e42Var, ai0Var, b4);
                this.u = null;
                this.t = true;
                bg4Var.b(bb1Var, this);
                return bi0Var;
            case w17.c /* 12 */:
                boolean z14 = this.t;
                if (!z14) {
                    u42.R(obj);
                    this.t = true;
                    Object f2 = ((pg1) this.u).f((dn3) obj2, this);
                    return f2 == bi0Var ? bi0Var : f2;
                }
                if (z14) {
                    u42.R(obj);
                    return obj;
                }
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 13:
                ContentResolver contentResolver = (ContentResolver) obj2;
                yv3 yv3Var = (yv3) this.u;
                boolean z15 = this.t;
                if (z15) {
                    if (!z15) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        u42.R(obj);
                        kp.o();
                    }
                    return null;
                }
                u42.R(obj);
                yy3 yy3Var = new yy3(yv3Var, contentResolver, new Handler(Looper.getMainLooper()));
                contentResolver.registerContentObserver(Settings.Global.getUriFor("animator_duration_scale"), false, yy3Var);
                ic icVar2 = new ic(contentResolver, yy3Var, (byte) 12);
                this.u = null;
                this.t = true;
                yv3Var.b(icVar2, this);
                return bi0Var;
            case 14:
                boolean z16 = this.t;
                if (!z16) {
                    u42.R(obj);
                    ai0 ai0Var2 = (ai0) this.u;
                    this.t = true;
                    return ((pg1) obj2).f(ai0Var2, this) == bi0Var ? bi0Var : t45Var;
                }
                if (z16) {
                    u42.R(obj);
                    return t45Var;
                }
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            case ho4.e /* 15 */:
                boolean z17 = this.t;
                if (!z17) {
                    u42.R(obj);
                    ay3 ay3Var = ((s42) this.u).b;
                    uo0 uo0Var3 = new uo0((l14) obj2, b3);
                    this.t = true;
                    if (ay3Var.o.b(uo0Var3, this) == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z17) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                kp.o();
                return null;
            case 16:
                boolean z18 = this.t;
                if (z18) {
                    if (z18) {
                        u42.R(obj);
                        return obj;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                j15 j15Var = (j15) this.u;
                this.t = true;
                Object a = ((h35) obj2).a(j15Var, this);
                return a == bi0Var ? bi0Var : a;
            case 17:
                zf1 zf1Var = (zf1) obj2;
                boolean z19 = this.t;
                try {
                    if (!z19) {
                        u42.R(obj);
                        h35 h35Var = (h35) this.u;
                        this.t = true;
                        b = h35Var.b(this);
                        if (b == bi0Var) {
                            return bi0Var;
                        }
                    } else {
                        if (!z19) {
                            kp.w("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        u42.R(obj);
                        b = obj;
                    }
                    return t45Var;
                } finally {
                    zf1Var.a();
                }
            default:
                ly3 ly3Var = (ly3) this.u;
                View view2 = (View) obj2;
                boolean z20 = this.t;
                try {
                    if (!z20) {
                        u42.R(obj);
                        this.t = true;
                        Object B = e44.B(ly3Var.u, new lo0(b4, ne0Var, b4), this);
                        if (B != bi0Var) {
                            B = t45Var;
                        }
                        if (B == bi0Var) {
                            return bi0Var;
                        }
                    } else {
                        if (!z20) {
                            kp.w("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        u42.R(obj);
                    }
                    if (cg5.a(view2) != ly3Var) {
                        return t45Var;
                    }
                    view2.setTag(2131296324, null);
                    return t45Var;
                } finally {
                    if (cg5.a(view2) == ly3Var) {
                        view2.setTag(2131296324, null);
                    }
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h9(Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
    }
}
