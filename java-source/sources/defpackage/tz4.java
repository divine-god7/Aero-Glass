package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class tz4 {
    public static final List a;

    static {
        bz4 bz4Var = bz4.q;
        zy4 zy4Var = new zy4(wd4.o);
        os0 os0Var = os0.W;
        vy4 vy4Var = new vy4("make_it_your_home", bz4Var, 2131755886, 2131755885, (List) null, os0Var, zy4Var, 144);
        rz1 rz1Var = rz1.o;
        xy4 xy4Var = new xy4(rz1Var);
        os0 os0Var2 = os0.C;
        vy4 vy4Var2 = new vy4("search_above_dock", bz4Var, 2131755906, 2131755905, (List) null, os0Var2, xy4Var, 144);
        vy4 vy4Var3 = new vy4("make_a_folder", bz4Var, 2131755884, 2131755883, (List) null, os0.p, (az4) null, 208);
        vy4 vy4Var4 = new vy4("arrange_apps", bz4Var, 2131755777, 2131755776, (List) null, os0.q, (az4) null, 208);
        vy4 vy4Var5 = new vy4("swipe_up_all_apps", bz4Var, 2131755931, 2131755930, (List) null, os0.r, new xy4(rz1.p), 144);
        wd4 wd4Var = wd4.z;
        vy4 vy4Var6 = new vy4("liquid_os_folder", bz4Var, 2131755861, 2131755860, (List) null, os0.Z, new zy4(wd4Var), 16);
        zy4 zy4Var2 = new zy4(wd4.w);
        os0 os0Var3 = os0.a0;
        vy4 vy4Var7 = new vy4("choose_language", bz4Var, 2131755790, 2131755789, (List) null, os0Var3, zy4Var2, 16);
        bz4 bz4Var2 = bz4.s;
        rz1 rz1Var2 = rz1.t;
        xy4 xy4Var2 = new xy4(rz1Var2);
        os0 os0Var4 = os0.o;
        vy4 vy4Var8 = new vy4("edit_home_screen", bz4Var2, 2131755835, 2131755834, (List) null, os0Var4, xy4Var2, 16);
        vy4 vy4Var9 = new vy4("home_menu", bz4Var2, 2131755850, 2131755849, (List) null, os0Var4, new xy4(rz1Var2), 16);
        vy4 vy4Var10 = new vy4("today_view", bz4Var2, 2131755940, 2131755939, (List) null, os0.s, new xy4(rz1.q), 144);
        vy4 vy4Var11 = new vy4("app_library", bz4Var2, 2131755775, 2131755774, (List) null, os0.t, new xy4(rz1.r), 144);
        vy4 vy4Var12 = new vy4("larger_folder", bz4Var2, 2131755858, 2131755857, (List) null, os0.A, (az4) null, 208);
        wd4 wd4Var2 = wd4.A;
        vy4 vy4Var13 = new vy4("dock_magnify", bz4Var2, 2131755826, 2131755825, (List) null, os0.y, new zy4(wd4Var2), 144);
        vy4 vy4Var14 = new vy4("dock_size", bz4Var2, 2131755828, 2131755827, (List) null, os0Var, new zy4(wd4Var2), 16);
        vy4 vy4Var15 = new vy4("home_grid", bz4Var2, 2131755848, 2131755847, (List) null, os0Var3, new zy4(wd4Var), 144);
        zy4 zy4Var3 = new zy4(wd4Var);
        os0 os0Var5 = os0.V;
        vy4 vy4Var16 = new vy4("blur_wallpaper", bz4Var2, 2131755782, 2131755781, (List) null, os0Var5, zy4Var3, 16);
        bz4 bz4Var3 = bz4.t;
        os0 os0Var6 = os0.B;
        vy4 vy4Var17 = new vy4("hold_app_menu", bz4Var3, 2131755846, 2131755845, (List) null, os0Var6, (az4) null, 208);
        wd4 wd4Var3 = wd4.C;
        vy4 vy4Var18 = new vy4("customize_gestures", bz4Var3, 2131755824, 2131755823, (List) null, os0.v, new zy4(wd4Var3), 144);
        vy4 vy4Var19 = new vy4("double_tap_to_lock", bz4Var3, 2131755833, 2131755829, w70.R(2131755830, 2131755831, 2131755832), os0.w, (az4) new zy4(wd4Var3), true);
        vy4 vy4Var20 = new vy4("pinch_flashlight", bz4Var3, 2131755896, 2131755895, (List) null, os0.x, new zy4(wd4Var3), 16);
        vy4 vy4Var21 = new vy4("widget_stack", bz4Var3, 2131755950, 2131755949, (List) null, os0.z, (az4) null, 208);
        os0 os0Var7 = os0.L;
        vy4 vy4Var22 = new vy4("tap_the_island", bz4Var3, 2131755933, 2131755932, (List) null, os0Var7, (az4) null, 208);
        bz4 bz4Var4 = bz4.u;
        wd4 wd4Var4 = wd4.F;
        vy4 vy4Var23 = new vy4("lock_screen_turn_on", bz4Var4, 2131755878, 2131755877, (List) null, os0.G, new zy4(wd4Var4), 16);
        List R = w70.R(2131755867, 2131755868, 2131755869);
        rz1 rz1Var3 = rz1.x;
        xy4 xy4Var3 = new xy4(rz1Var3);
        os0 os0Var8 = os0.J;
        vy4 vy4Var24 = new vy4("lock_customize", bz4Var4, 2131755870, 2131755866, R, os0Var8, xy4Var3, 128);
        vy4 vy4Var25 = new vy4("lock_notifications", bz4Var4, 2131755872, 2131755871, (List) null, os0.H, new zy4(wd4Var4), 16);
        os0 os0Var9 = os0.I;
        vy4 vy4Var26 = new vy4("lock_camera_flashlight", bz4Var4, 2131755863, 2131755862, (List) null, os0Var9, (az4) null, 208);
        vy4 vy4Var27 = new vy4("lock_wide_widgets", bz4Var4, 2131755882, 2131755881, (List) null, os0Var8, new xy4(rz1Var3), 16);
        vy4 vy4Var28 = new vy4("lock_resize_time", bz4Var4, 2131755876, 2131755875, (List) null, os0Var8, new xy4(rz1Var3), 16);
        wy4 wy4Var = new wy4();
        os0 os0Var10 = os0.U;
        vy4 vy4Var29 = new vy4("lock_own_wallpaper", bz4Var4, 2131755874, 2131755873, (List) null, os0Var10, wy4Var, 16);
        os0 os0Var11 = os0.Q;
        vy4 vy4Var30 = new vy4("lock_charging_line", bz4Var4, 2131755865, 2131755864, (List) null, os0Var11, (az4) null, 80);
        bz4 bz4Var5 = bz4.v;
        rz1 rz1Var4 = rz1.s;
        vy4 vy4Var31 = new vy4("swipe_down_control_center", bz4Var5, 2131755929, 2131755928, (List) null, os0.u, new xy4(rz1Var4), 144);
        vy4 vy4Var32 = new vy4("control_center_new_controls", bz4Var5, 2131755822, 2131755821, (List) null, os0.M, new xy4(rz1Var4), 16);
        vy4 vy4Var33 = new vy4("control_center_edit", bz4Var5, 2131755820, 2131755816, w70.R(2131755817, 2131755818, 2131755819), os0.N, (az4) new xy4(rz1Var4), true);
        vy4 vy4Var34 = new vy4("screen_recording", bz4Var5, 2131755901, 2131755900, (List) null, os0.O, new xy4(rz1Var4), 16);
        wd4 wd4Var5 = wd4.G;
        vy4 vy4Var35 = new vy4("the_island", bz4Var5, 2131755935, 2131755934, (List) null, os0Var7, new zy4(wd4Var5), 144);
        vy4 vy4Var36 = new vy4("island_in_other_apps", bz4Var5, 2131755856, 2131755855, (List) null, os0Var7, new zy4(wd4Var5), 16);
        vy4 vy4Var37 = new vy4("volume_indicator", bz4Var5, 2131755943, 2131755942, (List) null, os0.P, new zy4(wd4.I), 16);
        vy4 vy4Var38 = new vy4("charging_animation", bz4Var5, 2131755786, 2131755785, (List) null, os0Var11, new zy4(wd4.J), 16);
        bz4 bz4Var6 = bz4.w;
        vy4 vy4Var39 = new vy4("spotlight_sums", bz4Var6, 2131755925, 2131755924, (List) null, os0.D, new xy4(rz1Var), 144);
        vy4 vy4Var40 = new vy4("spotlight_currency", bz4Var6, 2131755916, 2131755915, (List) null, os0.E, new xy4(rz1Var), 16);
        vy4 vy4Var41 = new vy4("spotlight_pin", bz4Var6, 2131755921, 2131755917, w70.R(2131755918, 2131755919, 2131755920), os0.F, (az4) new xy4(rz1Var), true);
        vy4 vy4Var42 = new vy4("spotlight_settings_shortcuts", bz4Var6, 2131755923, 2131755922, (List) null, os0Var2, new xy4(rz1Var), 144);
        vy4 vy4Var43 = new vy4("spotlight_contacts", bz4Var6, 2131755914, 2131755913, (List) null, os0Var2, new xy4(rz1Var), 144);
        bz4 bz4Var7 = bz4.x;
        List R2 = w70.R(2131755770, 2131755771, 2131755772);
        rz1 rz1Var5 = rz1.u;
        xy4 xy4Var4 = new xy4(rz1Var5);
        os0 os0Var12 = os0.R;
        vy4 vy4Var44 = new vy4("add_widget", bz4Var7, 2131755773, 2131755769, R2, os0Var12, xy4Var4, 128);
        vy4 vy4Var45 = new vy4("widget_sizes", bz4Var7, 2131755948, 2131755947, (List) null, os0Var12, new xy4(rz1Var5), 16);
        vy4 vy4Var46 = new vy4("clock_faces", bz4Var7, 2131755792, 2131755791, (List) null, os0Var12, new xy4(rz1Var5), 16);
        vy4 vy4Var47 = new vy4("send_behind_subject", bz4Var7, 2131755908, 2131755907, (List) null, os0.K, (az4) null, 208);
        vy4 vy4Var48 = new vy4("photos_one_at_a_time", bz4Var7, 2131755894, 2131755893, (List) null, os0Var12, (az4) null, 80);
        bz4 bz4Var8 = bz4.y;
        vy4 vy4Var49 = new vy4("wallpaper_your_photo", bz4Var8, 2131755945, 2131755944, (List) null, os0Var10, new wy4(), 144);
        rz1 rz1Var6 = rz1.v;
        xy4 xy4Var5 = new xy4(rz1Var6);
        os0 os0Var13 = os0.S;
        vy4 vy4Var50 = new vy4("icon_styles", bz4Var8, 2131755854, 2131755853, (List) null, os0Var13, xy4Var5, 144);
        vy4 vy4Var51 = new vy4("tinted_eyedropper", bz4Var8, 2131755937, 2131755936, (List) null, os0Var13, new xy4(rz1Var6), 16);
        xy4 xy4Var6 = new xy4(rz1.w);
        os0 os0Var14 = os0.T;
        vy4 vy4Var52 = new vy4("icon_packs", bz4Var8, 2131755852, 2131755851, (List) null, os0Var14, xy4Var6, 16);
        vy4 vy4Var53 = new vy4("choose_icon", bz4Var8, 2131755788, 2131755787, (List) null, os0Var6, (az4) null, 208);
        vy4 vy4Var54 = new vy4("change_wallpaper", bz4Var8, 2131755784, 2131755783, (List) null, os0Var10, new wy4(), 144);
        vy4 vy4Var55 = new vy4("glass_edge", bz4Var8, 2131755838, 2131755837, (List) null, os0Var14, new zy4(wd4.D), 16);
        vy4 vy4Var56 = new vy4("glass_settings", bz4Var8, 2131755840, 2131755839, (List) null, os0Var5, new zy4(wd4.t), 144);
        bz4 bz4Var9 = bz4.z;
        vy4 vy4Var57 = new vy4("notification_dots", bz4Var9, 2131755891, 2131755890, (List) null, os0.Y, new zy4(wd4.E), 144);
        vy4 vy4Var58 = new vy4("lock_today_view", bz4Var9, 2131755880, 2131755879, (List) null, os0Var9, (az4) null, 208);
        vy4 vy4Var59 = new vy4("reminders_widget", bz4Var9, 2131755899, 2131755898, (List) null, os0Var12, new xy4(rz1Var5), 16);
        vy4 vy4Var60 = new vy4("shortcuts_widget", bz4Var9, 2131755912, 2131755911, (List) null, os0Var12, new xy4(rz1Var5), 16);
        vy4 vy4Var61 = new vy4("screen_time_widget", bz4Var9, 2131755903, 2131755902, (List) null, os0Var12, new xy4(rz1Var5), 16);
        vy4 vy4Var62 = new vy4("backup_layout", bz4Var9, 2131755780, 2131755779, (List) null, os0Var3, new zy4(wd4.L), 144);
        bz4 bz4Var10 = bz4.A;
        os0 os0Var15 = os0.X;
        List R3 = w70.R(vy4Var, vy4Var2, vy4Var3, vy4Var4, vy4Var5, vy4Var6, vy4Var7, vy4Var8, vy4Var9, vy4Var10, vy4Var11, vy4Var12, vy4Var13, vy4Var14, vy4Var15, vy4Var16, vy4Var17, vy4Var18, vy4Var19, vy4Var20, vy4Var21, vy4Var22, vy4Var23, vy4Var24, vy4Var25, vy4Var26, vy4Var27, vy4Var28, vy4Var29, vy4Var30, vy4Var31, vy4Var32, vy4Var33, vy4Var34, vy4Var35, vy4Var36, vy4Var37, vy4Var38, vy4Var39, vy4Var40, vy4Var41, vy4Var42, vy4Var43, vy4Var44, vy4Var45, vy4Var46, vy4Var47, vy4Var48, vy4Var49, vy4Var50, vy4Var51, vy4Var52, vy4Var53, vy4Var54, vy4Var55, vy4Var56, vy4Var57, vy4Var58, vy4Var59, vy4Var60, vy4Var61, vy4Var62, new vy4("hide_app", bz4Var10, 2131755844, 2131755843, (List) null, os0Var15, (az4) null, 208), new vy4("hidden_require_lock", bz4Var10, 2131755842, 2131755841, (List) null, os0Var15, new zy4(wd4Var), 144), new vy4("stays_on_phone", bz4Var10, 2131755927, 2131755926, (List) null, os0Var2, (az4) null, 208), new vy4("share_analytics", bz4Var10, 2131755910, 2131755909, (List) null, os0Var3, new zy4(wd4.N), 144));
        a = R3;
        List list = R3;
        int Y = v23.Y(w70.s(list, 10));
        if (Y < 16) {
            Y = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Y);
        for (Object obj : list) {
            linkedHashMap.put(((vy4) obj).a, obj);
        }
        int size = linkedHashMap.size();
        List list2 = a;
        if (size != list2.size()) {
            kp.q("Every tip's id is its own");
            return;
        }
        List list3 = list2;
        if ((list3 instanceof Collection) && list3.isEmpty()) {
            return;
        }
        Iterator it = list3.iterator();
        while (it.hasNext()) {
            if (((vy4) it.next()).b == bz4.r) {
                kp.q("What's New lists the new tips; it has none of its own");
                return;
            }
        }
    }
}
