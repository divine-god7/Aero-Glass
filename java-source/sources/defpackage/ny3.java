package defpackage;

import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ny3 implements rd4 {
    public final rd4 a;
    public final y4 b;
    public final boolean c;

    public ny3(rd4 rd4Var, y4 y4Var, boolean z) {
        y4Var.getClass();
        this.a = rd4Var;
        this.b = y4Var;
        this.c = z;
    }

    public static String U(boolean z) {
        return z ? "on" : "off";
    }

    @Override // defpackage.rd4
    public final void A(boolean z) {
        T("charging_everywhere", U(z), null);
        this.a.A(z);
    }

    @Override // defpackage.rd4
    public final void B(String str) {
        T("icon_pack", str == null ? "none" : "custom", Boolean.valueOf(this.c));
        this.a.B(str);
    }

    @Override // defpackage.rd4
    public final void C(boolean z) {
        T("reduce_motion", U(z), null);
        this.a.C(z);
    }

    @Override // defpackage.rd4
    public final void D(boolean z) {
        T("lock_sound", U(z), null);
        this.a.D(z);
    }

    @Override // defpackage.rd4
    public final void E(boolean z) {
        T("drawer_suggestions", U(z), null);
        this.a.E(z);
    }

    @Override // defpackage.rd4
    public final void F(boolean z) {
        T("notification_dots", U(z), null);
        this.a.F(z);
    }

    @Override // defpackage.rd4
    public final void G(boolean z) {
        T("liquid_lens", U(z), null);
        this.a.G(z);
    }

    @Override // defpackage.rd4
    public final void H(m42 m42Var) {
        m42Var.getClass();
        String lowerCase = m42Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        T("icon_shape", lowerCase, null);
        this.a.H(m42Var);
    }

    @Override // defpackage.rd4
    public final void I(boolean z) {
        T("tilt_light", U(z), null);
        this.a.I(z);
    }

    @Override // defpackage.rd4
    public final void J(boolean z) {
        T("auto_add_new_apps", U(z), null);
        this.a.J(z);
    }

    @Override // defpackage.rd4
    public final void K(boolean z) {
        T("notification_counts", U(z), null);
        this.a.K(z);
    }

    @Override // defpackage.rd4
    public final void L(boolean z) {
        T("volume_hud", U(z), null);
        this.a.L(z);
    }

    @Override // defpackage.rd4
    public final void M(zm1 zm1Var) {
        zm1Var.getClass();
        String lowerCase = zm1Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        T("glass_preference", lowerCase, null);
        this.a.M(zm1Var);
    }

    @Override // defpackage.rd4
    public final void N(boolean z) {
        T("large_icons", U(z), null);
        this.a.N(z);
    }

    @Override // defpackage.rd4
    public final void O(boolean z) {
        T("drawer_keyboard", U(z), null);
        this.a.O(z);
    }

    @Override // defpackage.rd4
    public final void P(boolean z) {
        T("wallpaper_blur", U(z), null);
        this.a.P(z);
    }

    @Override // defpackage.rd4
    public final void Q(boolean z) {
        T("glass_edge", U(z), Boolean.valueOf(this.c));
        this.a.Q(z);
    }

    @Override // defpackage.rd4
    public final void R(yy1 yy1Var) {
        String lowerCase = yy1Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        T("double_tap", lowerCase, null);
        this.a.R(yy1Var);
    }

    @Override // defpackage.rd4
    public final void S(boolean z) {
        T("hidden_apps_locked", U(z), null);
        this.a.S(z);
    }

    public final void T(String str, String str2, Boolean bool) {
        str2.getClass();
        s13 s13Var = new s13();
        s13Var.put("setting", str);
        s13Var.put("value", str2);
        if (bool != null) {
            s13Var.put("source", bool.booleanValue() ? "icon_packs" : "app_icons");
        }
        this.b.a(new c5("setting_change", s13Var.b()));
    }

    @Override // defpackage.rd4
    public final void a(cz1 cz1Var) {
        cz1Var.getClass();
        String lowerCase = cz1Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        T("home_grid", lowerCase, null);
        this.a.a(cz1Var);
    }

    @Override // defpackage.rd4
    public final void b(boolean z) {
        T("volume_everywhere", U(z), null);
        this.a.b(z);
    }

    @Override // defpackage.rd4
    public final void c(ww4 ww4Var) {
        ww4Var.getClass();
        String lowerCase = ww4Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        T("theme_mode", lowerCase, null);
        this.a.c(ww4Var);
    }

    @Override // defpackage.rd4
    public final void d(ss4 ss4Var) {
        ss4Var.getClass();
        String lowerCase = ss4Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        T("temperature_unit", lowerCase, null);
        this.a.d(ss4Var);
    }

    @Override // defpackage.rd4
    public final void e(boolean z) {
        T("layout_locked", U(z), null);
        this.a.e(z);
    }

    @Override // defpackage.rd4
    public final void f(boolean z) {
        T("dock_magnification", U(z), null);
        this.a.f(z);
    }

    @Override // defpackage.rd4
    public final void g(boolean z) {
        T("show_labels", U(z), null);
        this.a.g(z);
    }

    @Override // defpackage.rd4
    public final void h(yy1 yy1Var) {
        String lowerCase = yy1Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        T("pinch", lowerCase, null);
        this.a.h(yy1Var);
    }

    @Override // defpackage.rd4
    public final void i(yy1 yy1Var) {
        String lowerCase = yy1Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        T("swipe_down_end", lowerCase, null);
        this.a.i(yy1Var);
    }

    @Override // defpackage.rd4
    public final void j(boolean z) {
        T("reduce_transparency", U(z), null);
        this.a.j(z);
    }

    @Override // defpackage.rd4
    public final void k(t01 t01Var) {
        t01Var.getClass();
        String lowerCase = t01Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        T("drawer_style", lowerCase, null);
        this.a.k(t01Var);
    }

    @Override // defpackage.rd4
    public final void l(o50 o50Var) {
        o50Var.getClass();
        String lowerCase = o50Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        T("charging_animation", lowerCase, null);
        this.a.l(o50Var);
    }

    @Override // defpackage.rd4
    public final void m(boolean z) {
        T("status_bar", U(z), null);
        this.a.m(z);
    }

    @Override // defpackage.rd4
    public final void n(boolean z) {
        T("sounds", U(z), null);
        this.a.n(z);
    }

    @Override // defpackage.rd4
    public final void o(boolean z) {
        T("island_everywhere", U(z), null);
        this.a.o(z);
    }

    @Override // defpackage.rd4
    public final void p(int i) {
        T("dock_apps", String.valueOf(i), null);
        this.a.p(i);
    }

    @Override // defpackage.rd4
    public final void q(f70 f70Var) {
        f70Var.getClass();
        String lowerCase = f70Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        T("clock_format", lowerCase, null);
        this.a.q(f70Var);
    }

    @Override // defpackage.rd4
    public final void r(yy1 yy1Var) {
        String lowerCase = yy1Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        T("swipe_down", lowerCase, null);
        this.a.r(yy1Var);
    }

    @Override // defpackage.rd4
    public final void s(boolean z) {
        T("themed_icons", U(z), null);
        this.a.s(z);
    }

    @Override // defpackage.rd4
    public final void t(float f) {
        this.a.t(f);
    }

    @Override // defpackage.rd4
    public final void u(q1 q1Var) {
        q1Var.getClass();
        String lowerCase = q1Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        T("accent", lowerCase, null);
        this.a.u(q1Var);
    }

    @Override // defpackage.rd4
    public final void v(boolean z) {
        T("dock_glass", U(z), null);
        this.a.v(z);
    }

    @Override // defpackage.rd4
    public final void w(fb2 fb2Var) {
        fb2Var.getClass();
        String lowerCase = fb2Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        T("island_mode", lowerCase, null);
        this.a.w(fb2Var);
    }

    @Override // defpackage.rd4
    public final void x(qx0 qx0Var) {
        String lowerCase = qx0Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        T("dock_size", lowerCase, null);
        this.a.x(qx0Var);
    }

    @Override // defpackage.rd4
    public final void y(xu1 xu1Var) {
        xu1Var.getClass();
        String lowerCase = xu1Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        T("haptic_strength", lowerCase, null);
        this.a.y(xu1Var);
    }

    @Override // defpackage.rd4
    public final void z(boolean z) {
        T("widget_glass", U(z), null);
        this.a.z(z);
    }
}
