package defpackage;

import android.graphics.RuntimeShader;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class av1 implements pa0, s32, nz, vi4, kd3, q15, mp, qh0, f71, pm4, d5, d70, q06 {
    public static av1 C;
    public static volatile RuntimeShader t;
    public final /* synthetic */ byte o;
    public static final av1 p = new av1(1);
    public static final av1 q = new av1(2);
    public static final av1 r = new av1(3);
    public static final av1 s = new av1(5);
    public static final av1 u = new av1(6);
    public static final av1 v = new av1(7);
    public static final av1 w = new av1(8);
    public static final av1 x = new av1(9);
    public static final g24 y = new g24((byte) 16);
    public static final /* synthetic */ av1 z = new av1(11);
    public static final /* synthetic */ av1 A = new av1(12);
    public static final /* synthetic */ av1 B = new av1(13);
    public static final /* synthetic */ av1 D = new av1(28);
    public static final /* synthetic */ av1 E = new av1(29);

    public /* synthetic */ av1(byte b) {
        this.o = b;
    }

    public static ArrayList A(JSONArray jSONArray) {
        w82 g0 = b33.g0(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator it = g0.iterator();
        while (true) {
            v82 v82Var = (v82) it;
            if (!v82Var.q) {
                return arrayList;
            }
            JSONObject optJSONObject = jSONArray.optJSONObject(v82Var.nextInt());
            if (optJSONObject != null) {
                arrayList.add(optJSONObject);
            }
        }
    }

    public static void B(File file) {
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return;
        }
        if (parentFile.exists() && !parentFile.isDirectory() && x92.j(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
            jp.c(parentFile, "Failed to delete conflicting file: ");
            return;
        }
        if (parentFile.isDirectory()) {
            return;
        }
        try {
            Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
        } catch (Exception e) {
            throw new IOException("Failed to create directory: " + parentFile, e);
        }
    }

    public static xf2 C(JSONObject jSONObject) {
        zm1 zm1Var;
        kb5 kb5Var;
        qx0 qx0Var;
        yy1 yy1Var;
        yy1 yy1Var2;
        yy1 yy1Var3;
        yy1 yy1Var4;
        m42 m42Var;
        boolean z2;
        boolean z3;
        n32 n32Var;
        v42 v42Var;
        ww4 ww4Var;
        q1 q1Var;
        xu1 xu1Var;
        fb2 fb2Var;
        o50 o50Var;
        cz1 cz1Var;
        t01 t01Var;
        ra5 ra5Var;
        f70 f70Var;
        ss4 ss4Var;
        w70.R(sz2.o, sz2.p);
        boolean optBoolean = jSONObject.optBoolean("reduceTransparency", false);
        String optString = jSONObject.optString("glassPreference");
        optString.getClass();
        zm1[] values = zm1.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                zm1Var = null;
                break;
            }
            zm1Var = values[i];
            if (x92.j(zm1Var.name(), optString)) {
                break;
            }
            i++;
        }
        if (zm1Var == null) {
            zm1Var = zm1.o;
        }
        zm1 zm1Var2 = zm1Var;
        String optString2 = jSONObject.optString("wallpaperTarget");
        optString2.getClass();
        kb5[] values2 = kb5.values();
        int length2 = values2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length2) {
                kb5Var = null;
                break;
            }
            kb5Var = values2[i2];
            if (x92.j(kb5Var.name(), optString2)) {
                break;
            }
            i2++;
        }
        if (kb5Var == null) {
            kb5Var = kb5.p;
        }
        kb5 kb5Var2 = kb5Var;
        boolean optBoolean2 = jSONObject.optBoolean("autoAddNewApps", false);
        boolean optBoolean3 = jSONObject.optBoolean("layoutLocked", false);
        boolean optBoolean4 = jSONObject.optBoolean("notificationDots", false);
        boolean optBoolean5 = jSONObject.optBoolean("notificationCounts", false);
        boolean optBoolean6 = jSONObject.optBoolean("dockMagnification", true);
        String optString3 = jSONObject.optString("dockSize");
        optString3.getClass();
        qx0[] values3 = qx0.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                qx0Var = null;
                break;
            }
            qx0Var = values3[i3];
            if (x92.j(qx0Var.name(), optString3)) {
                break;
            }
            i3++;
        }
        if (qx0Var == null) {
            qx0Var = qx0.p;
        }
        qx0 qx0Var2 = qx0Var;
        int y2 = b33.y(jSONObject.optInt("dockApps", 4), 4, 5);
        boolean optBoolean7 = jSONObject.optBoolean("dockGlass", true);
        long optLong = jSONObject.optLong("defaultPageId", 0L);
        boolean optBoolean8 = jSONObject.optBoolean("widgetGlass", true);
        String optString4 = jSONObject.optString("swipeDown");
        optString4.getClass();
        yy1[] values4 = yy1.values();
        int length4 = values4.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length4) {
                yy1Var = null;
                break;
            }
            yy1Var = values4[i4];
            int i5 = length4;
            if (x92.j(yy1Var.name(), optString4)) {
                break;
            }
            i4++;
            length4 = i5;
        }
        if (yy1Var == null) {
            yy1Var = yy1.q;
        }
        String optString5 = jSONObject.optString("swipeDownEnd");
        optString5.getClass();
        yy1[] values5 = yy1.values();
        int length5 = values5.length;
        int i6 = 0;
        while (true) {
            if (i6 >= length5) {
                yy1Var2 = null;
                break;
            }
            yy1Var2 = values5[i6];
            yy1[] yy1VarArr = values5;
            if (x92.j(yy1Var2.name(), optString5)) {
                break;
            }
            i6++;
            values5 = yy1VarArr;
        }
        if (yy1Var2 == null) {
            yy1Var2 = yy1.r;
        }
        String optString6 = jSONObject.optString("doubleTap");
        optString6.getClass();
        yy1[] values6 = yy1.values();
        int length6 = values6.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length6) {
                yy1Var3 = null;
                break;
            }
            yy1Var3 = values6[i7];
            yy1[] yy1VarArr2 = values6;
            if (x92.j(yy1Var3.name(), optString6)) {
                break;
            }
            i7++;
            values6 = yy1VarArr2;
        }
        yy1 yy1Var5 = yy1.o;
        if (yy1Var3 == null) {
            yy1Var3 = yy1Var5;
        }
        String optString7 = jSONObject.optString("pinch");
        optString7.getClass();
        yy1[] values7 = yy1.values();
        int length7 = values7.length;
        int i8 = 0;
        while (true) {
            if (i8 >= length7) {
                yy1Var4 = null;
                break;
            }
            yy1Var4 = values7[i8];
            int i9 = i8;
            if (x92.j(yy1Var4.name(), optString7)) {
                break;
            }
            i8 = i9 + 1;
        }
        yy1 yy1Var6 = yy1Var4 == null ? yy1Var5 : yy1Var4;
        boolean optBoolean9 = jSONObject.optBoolean("hiddenAppsLocked", true);
        String optString8 = jSONObject.optString("iconPack");
        if (optString8.length() <= 0) {
            optString8 = null;
        }
        String optString9 = jSONObject.optString("iconShape");
        optString9.getClass();
        yy1 yy1Var7 = yy1Var6;
        m42[] values8 = m42.values();
        int length8 = values8.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length8) {
                m42Var = null;
                break;
            }
            m42Var = values8[i10];
            int i11 = i10;
            if (x92.j(m42Var.name(), optString9)) {
                break;
            }
            i10 = i11 + 1;
        }
        if (m42Var == null) {
            m42Var = m42.o;
        }
        boolean optBoolean10 = jSONObject.optBoolean("themedIcons", false);
        if (jSONObject.has("glassEdge")) {
            z2 = optBoolean10;
            z3 = jSONObject.optBoolean("glassEdge", true);
        } else {
            z2 = optBoolean10;
            z3 = !(jSONObject.has("originalIcons") || jSONObject.has("packOutline")) || (!jSONObject.optBoolean("originalIcons", false) && jSONObject.optBoolean("packOutline", true));
        }
        String optString10 = jSONObject.optString("iconAppearance");
        optString10.getClass();
        n32[] values9 = n32.values();
        int length9 = values9.length;
        int i12 = 0;
        while (true) {
            if (i12 >= length9) {
                n32Var = null;
                break;
            }
            n32Var = values9[i12];
            int i13 = i12;
            if (x92.j(n32Var.name(), optString10)) {
                break;
            }
            i12 = i13 + 1;
        }
        if (n32Var == null) {
            n32Var = n32.o;
        }
        String optString11 = jSONObject.optString("iconTone");
        optString11.getClass();
        v42[] values10 = v42.values();
        int length10 = values10.length;
        int i14 = 0;
        while (true) {
            if (i14 >= length10) {
                v42Var = null;
                break;
            }
            v42Var = values10[i14];
            int i15 = i14;
            if (x92.j(v42Var.name(), optString11)) {
                break;
            }
            i14 = i15 + 1;
        }
        if (v42Var == null) {
            v42Var = v42.q;
        }
        Integer valueOf = jSONObject.has("iconTint") ? Integer.valueOf(jSONObject.optInt("iconTint")) : null;
        String optString12 = jSONObject.optString("themeMode");
        optString12.getClass();
        ww4[] values11 = ww4.values();
        Integer num = valueOf;
        int length11 = values11.length;
        yy1 yy1Var8 = yy1Var;
        int i16 = 0;
        while (true) {
            if (i16 >= length11) {
                ww4Var = null;
                break;
            }
            ww4Var = values11[i16];
            int i17 = length11;
            if (x92.j(ww4Var.name(), optString12)) {
                break;
            }
            i16++;
            length11 = i17;
        }
        if (ww4Var == null) {
            ww4Var = ww4.o;
        }
        String optString13 = jSONObject.optString("accent");
        optString13.getClass();
        q1[] values12 = q1.values();
        int length12 = values12.length;
        int i18 = 0;
        while (true) {
            if (i18 >= length12) {
                q1Var = null;
                break;
            }
            q1Var = values12[i18];
            q1[] q1VarArr = values12;
            if (x92.j(q1Var.name(), optString13)) {
                break;
            }
            i18++;
            values12 = q1VarArr;
        }
        if (q1Var == null) {
            q1Var = q1.o;
        }
        float x2 = b33.x((float) jSONObject.optDouble("glassClarity", 0.5d), 0.0f, 1.0f);
        boolean optBoolean11 = jSONObject.optBoolean("tiltLight", false);
        boolean optBoolean12 = jSONObject.optBoolean("liquidLens", true);
        String optString14 = jSONObject.optString("glassTuning");
        if (optString14.length() <= 0) {
            optString14 = null;
        }
        jp1 a = lz6.a(optString14);
        boolean optBoolean13 = jSONObject.optBoolean("reduceMotion", false);
        String optString15 = jSONObject.optString("hapticStrength");
        optString15.getClass();
        xu1[] values13 = xu1.values();
        int length13 = values13.length;
        int i19 = 0;
        while (true) {
            if (i19 >= length13) {
                xu1Var = null;
                break;
            }
            xu1Var = values13[i19];
            int i20 = length13;
            if (x92.j(xu1Var.name(), optString15)) {
                break;
            }
            i19++;
            length13 = i20;
        }
        if (xu1Var == null) {
            xu1Var = xu1.STANDARD;
        }
        String optString16 = jSONObject.optString("islandMode");
        optString16.getClass();
        fb2[] values14 = fb2.values();
        int length14 = values14.length;
        int i21 = 0;
        while (true) {
            if (i21 >= length14) {
                fb2Var = null;
                break;
            }
            fb2Var = values14[i21];
            fb2[] fb2VarArr = values14;
            if (x92.j(fb2Var.name(), optString16)) {
                break;
            }
            i21++;
            values14 = fb2VarArr;
        }
        if (fb2Var == null) {
            fb2Var = fb2.p;
        }
        String optString17 = jSONObject.optString("chargingAnimation");
        optString17.getClass();
        o50[] values15 = o50.values();
        int length15 = values15.length;
        int i22 = 0;
        while (true) {
            if (i22 >= length15) {
                o50Var = null;
                break;
            }
            o50Var = values15[i22];
            o50[] o50VarArr = values15;
            if (x92.j(o50Var.name(), optString17)) {
                break;
            }
            i22++;
            values15 = o50VarArr;
        }
        if (o50Var == null) {
            o50Var = o50.o;
        }
        boolean optBoolean14 = jSONObject.optBoolean("volumeHud", true);
        boolean optBoolean15 = jSONObject.optBoolean("homeWallpaperBlur", false);
        boolean optBoolean16 = jSONObject.optBoolean("statusBar", false);
        boolean optBoolean17 = jSONObject.optBoolean("islandEverywhere", false);
        boolean optBoolean18 = jSONObject.optBoolean("volumeEverywhere", false);
        boolean optBoolean19 = jSONObject.optBoolean("chargingEverywhere", false);
        boolean optBoolean20 = jSONObject.optBoolean("sounds", true);
        boolean optBoolean21 = jSONObject.optBoolean("lockSound", true);
        String optString18 = jSONObject.optString("homeGrid");
        optString18.getClass();
        cz1[] values16 = cz1.values();
        int length16 = values16.length;
        int i23 = 0;
        while (true) {
            if (i23 >= length16) {
                cz1Var = null;
                break;
            }
            cz1Var = values16[i23];
            int i24 = i23;
            if (x92.j(cz1Var.name(), optString18)) {
                break;
            }
            i23 = i24 + 1;
        }
        if (cz1Var == null) {
            cz1Var = cz1.q;
        }
        boolean optBoolean22 = jSONObject.optBoolean("largeIcons", false);
        boolean optBoolean23 = jSONObject.optBoolean("showLabels", true);
        String optString19 = jSONObject.optString("drawerStyle");
        optString19.getClass();
        t01[] values17 = t01.values();
        int length17 = values17.length;
        int i25 = 0;
        while (true) {
            if (i25 >= length17) {
                t01Var = null;
                break;
            }
            t01Var = values17[i25];
            int i26 = i25;
            if (x92.j(t01Var.name(), optString19)) {
                break;
            }
            i25 = i26 + 1;
        }
        if (t01Var == null) {
            t01Var = t01.o;
        }
        boolean optBoolean24 = jSONObject.optBoolean("drawerKeyboard", false);
        boolean optBoolean25 = jSONObject.optBoolean("drawerSuggestions", true);
        boolean optBoolean26 = jSONObject.optBoolean("dimWallpaperInDark", false);
        boolean optBoolean27 = jSONObject.optBoolean("depthEffect", true);
        boolean optBoolean28 = jSONObject.optBoolean("wallpaperEffects", true);
        String optString20 = jSONObject.optString("wallpaperShuffle");
        optString20.getClass();
        ra5[] values18 = ra5.values();
        int length18 = values18.length;
        int i27 = 0;
        while (true) {
            if (i27 >= length18) {
                ra5Var = null;
                break;
            }
            ra5Var = values18[i27];
            int i28 = i27;
            if (x92.j(ra5Var.name(), optString20)) {
                break;
            }
            i27 = i28 + 1;
        }
        if (ra5Var == null) {
            ra5Var = ra5.p;
        }
        ra5 ra5Var2 = ra5Var;
        String optString21 = jSONObject.optString("lockLook");
        if (optString21.length() <= 0) {
            optString21 = null;
        }
        cz2 a2 = m47.a(optString21);
        boolean optBoolean29 = jSONObject.optBoolean("lockDepth", true);
        boolean optBoolean30 = jSONObject.optBoolean("lockAdaptiveTime", true);
        String optString22 = jSONObject.optString("clockFormat");
        optString22.getClass();
        f70[] values19 = f70.values();
        int length19 = values19.length;
        int i29 = 0;
        while (true) {
            if (i29 >= length19) {
                f70Var = null;
                break;
            }
            f70Var = values19[i29];
            int i30 = i29;
            if (x92.j(f70Var.name(), optString22)) {
                break;
            }
            i29 = i30 + 1;
        }
        if (f70Var == null) {
            f70Var = f70.AUTOMATIC;
        }
        String optString23 = jSONObject.optString("temperatureUnit");
        optString23.getClass();
        ss4[] values20 = ss4.values();
        int length20 = values20.length;
        int i31 = 0;
        while (true) {
            if (i31 >= length20) {
                ss4Var = null;
                break;
            }
            ss4 ss4Var2 = values20[i31];
            ss4[] ss4VarArr = values20;
            if (x92.j(ss4Var2.name(), optString23)) {
                ss4Var = ss4Var2;
                break;
            }
            i31++;
            values20 = ss4VarArr;
        }
        if (ss4Var == null) {
            ss4Var = ss4.AUTOMATIC;
        }
        return new xf2(optBoolean, zm1Var2, kb5Var2, optBoolean2, optBoolean3, optBoolean4, optBoolean5, optBoolean6, qx0Var2, y2, optBoolean7, optLong, optBoolean8, yy1Var8, yy1Var2, yy1Var3, yy1Var7, optBoolean9, optString8, m42Var, z2, z3, n32Var, v42Var, num, ww4Var, q1Var, x2, optBoolean11, optBoolean12, a, optBoolean13, xu1Var, optBoolean20, optBoolean21, fb2Var, o50Var, optBoolean14, optBoolean15, optBoolean16, optBoolean17, optBoolean18, optBoolean19, cz1Var, optBoolean22, optBoolean23, t01Var, optBoolean24, optBoolean25, optBoolean26, optBoolean27, optBoolean28, a2, optBoolean29, optBoolean30, ra5Var2, f70Var, ss4Var, 276561928, 1879310336, 28668);
    }

    public static JSONObject D(JSONObject jSONObject, jk4 jk4Var) {
        JSONObject put = jSONObject.put("columns", jk4Var.a).put("rows", jk4Var.b);
        put.getClass();
        return put;
    }

    public static JSONObject E(i95 i95Var) {
        if (i95Var instanceof g95) {
            JSONObject put = new JSONObject().put("bundled", ((g95) i95Var).a.name());
            put.getClass();
            return put;
        }
        if (!(i95Var instanceof h95)) {
            g24.c();
            return null;
        }
        JSONObject put2 = new JSONObject().put("picture", Base64.getEncoder().encodeToString(((h95) i95Var).a));
        put2.getClass();
        return put2;
    }

    public static i95 F(JSONObject jSONObject) {
        Object obj;
        if (jSONObject.has("bundled")) {
            x41 x41Var = d20.M;
            x41Var.getClass();
            i0 i0Var = new i0(x41Var);
            while (true) {
                if (!i0Var.hasNext()) {
                    obj = null;
                    break;
                }
                obj = i0Var.next();
                if (x92.j(((d20) obj).name(), jSONObject.getString("bundled"))) {
                    break;
                }
            }
            d20 d20Var = (d20) obj;
            if (d20Var != null) {
                return new g95(d20Var);
            }
        } else if (jSONObject.has("picture")) {
            byte[] decode = Base64.getDecoder().decode(jSONObject.getString("picture"));
            decode.getClass();
            return new h95(decode);
        }
        return null;
    }

    public static Map q(JSONArray jSONArray) {
        LinkedHashMap linkedHashMap;
        if (jSONArray != null) {
            ArrayList A2 = A(jSONArray);
            int Y = v23.Y(w70.s(A2, 10));
            if (Y < 16) {
                Y = 16;
            }
            linkedHashMap = new LinkedHashMap(Y);
            int size = A2.size();
            int i = 0;
            while (i < size) {
                Object obj = A2.get(i);
                i++;
                JSONObject jSONObject = (JSONObject) obj;
                linkedHashMap.put(Long.valueOf(jSONObject.getLong("id")), new p40(jSONObject.getInt("column"), jSONObject.getInt("row")));
            }
        } else {
            linkedHashMap = null;
        }
        return linkedHashMap == null ? t31.o : linkedHashMap;
    }

    public static ep0 u(cc4 cc4Var, tz5 tz5Var, me0 me0Var, zf1 zf1Var) {
        s31 s31Var = s31.o;
        byte b = 4;
        ne0 ne0Var = null;
        try {
            System.loadLibrary("datastore_shared_counter");
            return new ep0(new k71(cc4Var, new iz1(me0Var, (byte) 18), zf1Var), w70.Q(new h9(s31Var, ne0Var, b)), tz5Var, me0Var);
        } catch (SecurityException | UnsatisfiedLinkError unused) {
            return new ep0(new k71(cc4Var, new j1((byte) 20), zf1Var), w70.Q(new h9(s31Var, ne0Var, b)), tz5Var, me0Var);
        }
    }

    public static vw v(String str) {
        int optInt;
        str.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (x92.j(jSONObject.optString("format"), "com.siddastic.launcher.backup") && 1 <= (optInt = jSONObject.optInt("version")) && optInt < 2) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("layout");
                JSONArray jSONArray = jSONObject2.getJSONArray("pages");
                jSONArray.getClass();
                ArrayList A2 = A(jSONArray);
                ArrayList arrayList = new ArrayList(w70.s(A2, 10));
                int size = A2.size();
                int i = 0;
                while (i < size) {
                    Object obj = A2.get(i);
                    i++;
                    JSONObject jSONObject3 = (JSONObject) obj;
                    long j = jSONObject3.getLong("id");
                    JSONArray jSONArray2 = jSONObject3.getJSONArray("items");
                    jSONArray2.getClass();
                    arrayList.add(new pz1(j, z(jSONArray2), q(jSONObject3.optJSONArray("cells"))));
                }
                boolean isEmpty = arrayList.isEmpty();
                Collection collection = arrayList;
                if (isEmpty) {
                    collection = w70.Q(new pz1(1L));
                }
                ArrayList arrayList2 = (List) collection;
                JSONArray jSONArray3 = jSONObject2.getJSONArray("dock");
                jSONArray3.getClass();
                ArrayList z2 = z(jSONArray3);
                int optInt2 = jSONObject2.optInt("dockCapacity", 4);
                JSONArray optJSONArray = jSONObject2.optJSONArray("today");
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                }
                jz1 jz1Var = new jz1(arrayList2, z2, optInt2, z(optJSONArray));
                JSONObject optJSONObject = jSONObject.optJSONObject("settings");
                if (optJSONObject == null) {
                    optJSONObject = new JSONObject();
                }
                xf2 C2 = C(optJSONObject);
                JSONObject optJSONObject2 = jSONObject.optJSONObject("wallpaper");
                i95 F = optJSONObject2 != null ? F(optJSONObject2) : null;
                JSONObject optJSONObject3 = jSONObject.optJSONObject("settings");
                boolean z3 = optJSONObject3 != null && optJSONObject3.has("lockLook");
                JSONObject optJSONObject4 = jSONObject.optJSONObject("lockWallpaper");
                return new vw(jz1Var, C2, F, z3, optJSONObject4 != null ? F(optJSONObject4) : null);
            }
        } catch (IllegalArgumentException | JSONException unused) {
        }
        return null;
    }

    public static dc5 w(JSONObject jSONObject) {
        Object obj;
        x41 x41Var = dc5.r;
        x41Var.getClass();
        i0 i0Var = new i0(x41Var);
        while (true) {
            if (!i0Var.hasNext()) {
                obj = null;
                break;
            }
            obj = i0Var.next();
            if (x92.j(((dc5) obj).name(), jSONObject.optString("depth"))) {
                break;
            }
        }
        return (dc5) obj;
    }

    public static String x(jz1 jz1Var, xf2 xf2Var, i95 i95Var, i95 i95Var2) {
        jz1Var.getClass();
        xf2Var.getClass();
        JSONObject put = new JSONObject().put("format", "com.siddastic.launcher.backup").put("version", 1);
        JSONObject jSONObject = new JSONObject();
        List<pz1> list = jz1Var.a;
        ArrayList arrayList = new ArrayList(w70.s(list, 10));
        for (pz1 pz1Var : list) {
            JSONObject put2 = new JSONObject().put("id", pz1Var.a).put("items", y(pz1Var.b));
            Map map = pz1Var.c;
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                long longValue = ((Number) entry.getKey()).longValue();
                p40 p40Var = (p40) entry.getValue();
                arrayList2.add(new JSONObject().put("id", longValue).put("column", p40Var.a).put("row", p40Var.b));
            }
            arrayList.add(put2.put("cells", new JSONArray((Collection) arrayList2)));
        }
        JSONObject put3 = put.put("layout", jSONObject.put("pages", new JSONArray((Collection) arrayList)).put("dock", y(jz1Var.b)).put("dockCapacity", jz1Var.c).put("today", y(jz1Var.d)));
        JSONObject put4 = new JSONObject().put("reduceTransparency", xf2Var.a).put("glassPreference", xf2Var.b.name()).put("wallpaperTarget", xf2Var.c.name()).put("autoAddNewApps", xf2Var.e).put("layoutLocked", xf2Var.f).put("notificationDots", xf2Var.g).put("notificationCounts", xf2Var.h).put("dockMagnification", xf2Var.i).put("dockSize", xf2Var.j.name()).put("dockApps", xf2Var.k).put("dockGlass", xf2Var.l).put("defaultPageId", xf2Var.m).put("widgetGlass", xf2Var.n).put("swipeDown", xf2Var.o.name()).put("swipeDownEnd", xf2Var.p.name()).put("doubleTap", xf2Var.q.name()).put("pinch", xf2Var.r.name()).put("hiddenAppsLocked", xf2Var.x).put("iconPack", xf2Var.y).put("iconShape", xf2Var.z.name()).put("themedIcons", xf2Var.A).put("glassEdge", xf2Var.B).put("iconAppearance", xf2Var.D.name()).put("iconTone", xf2Var.E.name()).put("iconTint", xf2Var.F).put("themeMode", xf2Var.G.name()).put("accent", xf2Var.H.name()).put("glassClarity", xf2Var.I).put("tiltLight", xf2Var.J).put("liquidLens", xf2Var.K).put("glassTuning", xf2Var.L.a()).put("reduceMotion", xf2Var.M).put("hapticStrength", xf2Var.N.name()).put("islandMode", xf2Var.Q.name()).put("chargingAnimation", xf2Var.R.name()).put("volumeHud", xf2Var.S).put("homeWallpaperBlur", xf2Var.T).put("statusBar", xf2Var.U).put("islandEverywhere", xf2Var.V).put("volumeEverywhere", xf2Var.W).put("chargingEverywhere", xf2Var.X).put("sounds", xf2Var.O).put("lockSound", xf2Var.P).put("homeGrid", xf2Var.Z.name()).put("largeIcons", xf2Var.a0).put("showLabels", xf2Var.b0).put("drawerStyle", xf2Var.c0.name()).put("drawerKeyboard", xf2Var.d0).put("drawerSuggestions", xf2Var.e0).put("dimWallpaperInDark", xf2Var.f0).put("depthEffect", xf2Var.g0).put("wallpaperEffects", xf2Var.h0).put("wallpaperShuffle", xf2Var.y0.name()).put("lockLook", xf2Var.l0.b()).put("lockDepth", xf2Var.m0).put("lockAdaptiveTime", xf2Var.n0).put("clockFormat", xf2Var.B0.name()).put("temperatureUnit", xf2Var.C0.name());
        put4.getClass();
        String jSONObject2 = put3.put("settings", put4).put("wallpaper", i95Var != null ? E(i95Var) : JSONObject.NULL).put("lockWallpaper", i95Var2 != null ? E(i95Var2) : JSONObject.NULL).toString(2);
        jSONObject2.getClass();
        return jSONObject2;
    }

    public static JSONArray y(List list) {
        JSONObject D2;
        JSONObject put;
        List<gz1> list2 = list;
        ArrayList arrayList = new ArrayList(w70.s(list2, 10));
        for (gz1 gz1Var : list2) {
            JSONObject put2 = new JSONObject().put("id", gz1Var.getId());
            if (gz1Var instanceof tk) {
                JSONObject put3 = put2.put("type", "app");
                uk ukVar = ((tk) gz1Var).b;
                put = put3.put("package", ukVar.a).put("activity", ukVar.b).put("profile", ukVar.c);
                put.getClass();
            } else if (gz1Var instanceof wg4) {
                JSONObject put4 = put2.put("type", "shortcut");
                wg4 wg4Var = (wg4) gz1Var;
                xg4 xg4Var = wg4Var.b;
                put = put4.put("package", xg4Var.a).put("shortcut", xg4Var.b).put("profile", xg4Var.c).put("label", wg4Var.c);
                put.getClass();
            } else if (gz1Var instanceof m61) {
                put = put2.put("type", "feature").put("feature", ((m61) gz1Var).b.name());
                put.getClass();
            } else if (gz1Var instanceof id1) {
                id1 id1Var = (id1) gz1Var;
                put = put2.put("type", "folder").put("title", id1Var.b).put("items", y(id1Var.c));
                put.getClass();
            } else if (gz1Var instanceof jc5) {
                JSONObject put5 = put2.put("type", "widget");
                jc5 jc5Var = (jc5) gz1Var;
                fd5 fd5Var = jc5Var.c;
                JSONObject put6 = put5.put("package", fd5Var.a).put("provider", fd5Var.b).put("profile", fd5Var.c);
                put6.getClass();
                D2 = D(put6, jc5Var.d);
                dc5 dc5Var = jc5Var.e;
                if (dc5Var != null) {
                    put = D2.put("depth", dc5Var.name());
                    put.getClass();
                }
                put = D2;
            } else if (gz1Var instanceof tq1) {
                tq1 tq1Var = (tq1) gz1Var;
                JSONObject put7 = put2.put("type", "glassWidget").put("kind", tq1Var.b.name());
                Object obj = tq1Var.d;
                if (obj == null) {
                    obj = JSONObject.NULL;
                }
                JSONObject put8 = put7.put("config", obj);
                put8.getClass();
                D2 = D(put8, tq1Var.c);
                dc5 dc5Var2 = tq1Var.e;
                if (dc5Var2 != null) {
                    put = D2.put("depth", dc5Var2.name());
                    put.getClass();
                }
                put = D2;
            } else {
                if (!(gz1Var instanceof pd5)) {
                    g24.c();
                    return null;
                }
                pd5 pd5Var = (pd5) gz1Var;
                JSONObject put9 = put2.put("type", "stack").put("widgets", y(pd5Var.c)).put("shown", pd5Var.d);
                put9.getClass();
                D2 = D(put9, pd5Var.b);
                dc5 dc5Var3 = pd5Var.e;
                if (dc5Var3 != null) {
                    put = D2.put("depth", dc5Var3.name());
                    put.getClass();
                }
                put = D2;
            }
            arrayList.add(put);
        }
        return new JSONArray((Collection) arrayList);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static ArrayList z(JSONArray jSONArray) {
        Object obj;
        Object jc5Var;
        Object obj2;
        ArrayList A2 = A(jSONArray);
        ArrayList arrayList = new ArrayList();
        int size = A2.size();
        int i = 0;
        while (i < size) {
            Object obj3 = A2.get(i);
            i++;
            JSONObject jSONObject = (JSONObject) obj3;
            long optLong = jSONObject.optLong("id", -1L);
            Long valueOf = Long.valueOf(optLong);
            Object obj4 = null;
            if (optLong < 0) {
                valueOf = null;
            }
            if (valueOf != null) {
                long longValue = valueOf.longValue();
                int optInt = jSONObject.optInt("columns", 1);
                if (optInt < 1) {
                    optInt = 1;
                }
                int optInt2 = jSONObject.optInt("rows", 1);
                if (optInt2 < 1) {
                    optInt2 = 1;
                }
                jk4 jk4Var = new jk4(optInt, optInt2);
                String optString = jSONObject.optString("type");
                if (optString != null) {
                    switch (optString.hashCode()) {
                        case -1268966290:
                            if (optString.equals("folder")) {
                                String string = jSONObject.getString("title");
                                string.getClass();
                                JSONArray jSONArray2 = jSONObject.getJSONArray("items");
                                jSONArray2.getClass();
                                ArrayList z2 = z(jSONArray2);
                                ArrayList arrayList2 = new ArrayList();
                                int size2 = z2.size();
                                int i2 = 0;
                                while (i2 < size2) {
                                    Object obj5 = z2.get(i2);
                                    i2++;
                                    if (obj5 instanceof ne2) {
                                        arrayList2.add(obj5);
                                    }
                                }
                                Object id1Var = new id1(longValue, string, arrayList2);
                                if (!arrayList2.isEmpty()) {
                                    obj4 = id1Var;
                                    break;
                                }
                            }
                            break;
                        case -979207434:
                            if (optString.equals("feature")) {
                                Iterator it = kf2.t.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        obj = it.next();
                                        if (x92.j(((kf2) obj).name(), jSONObject.optString("feature"))) {
                                        }
                                    } else {
                                        obj = null;
                                    }
                                }
                                kf2 kf2Var = (kf2) obj;
                                if (kf2Var != null) {
                                    obj4 = new m61(longValue, kf2Var);
                                    break;
                                }
                            }
                            break;
                        case -788047292:
                            if (optString.equals("widget")) {
                                String string2 = jSONObject.getString("package");
                                string2.getClass();
                                String string3 = jSONObject.getString("provider");
                                string3.getClass();
                                jc5Var = new jc5(longValue, 0, new fd5(jSONObject.getLong("profile"), string2, string3), jk4Var, w(jSONObject));
                                obj4 = jc5Var;
                                break;
                            }
                            break;
                        case -342500282:
                            if (optString.equals("shortcut")) {
                                String string4 = jSONObject.getString("package");
                                string4.getClass();
                                String string5 = jSONObject.getString("shortcut");
                                string5.getClass();
                                xg4 xg4Var = new xg4(jSONObject.getLong("profile"), string4, string5);
                                String string6 = jSONObject.getString("label");
                                string6.getClass();
                                obj4 = new wg4(longValue, xg4Var, string6);
                                break;
                            }
                            break;
                        case 96801:
                            if (optString.equals("app")) {
                                String string7 = jSONObject.getString("package");
                                string7.getClass();
                                String string8 = jSONObject.getString("activity");
                                string8.getClass();
                                obj4 = new tk(longValue, new uk(jSONObject.getLong("profile"), string7, string8));
                                break;
                            }
                            break;
                        case 109757064:
                            if (optString.equals("stack")) {
                                JSONArray jSONArray3 = jSONObject.getJSONArray("widgets");
                                jSONArray3.getClass();
                                ArrayList z3 = z(jSONArray3);
                                ArrayList arrayList3 = new ArrayList();
                                int size3 = z3.size();
                                int i3 = 0;
                                while (i3 < size3) {
                                    Object obj6 = z3.get(i3);
                                    i3++;
                                    if (obj6 instanceof qm4) {
                                        arrayList3.add(obj6);
                                    }
                                }
                                ArrayList arrayList4 = new ArrayList(w70.s(arrayList3, 10));
                                int size4 = arrayList3.size();
                                int i4 = 0;
                                while (i4 < size4) {
                                    Object obj7 = arrayList3.get(i4);
                                    i4++;
                                    arrayList4.add(((qm4) obj7).b(jk4Var));
                                }
                                int size5 = arrayList4.size();
                                if (size5 != 0) {
                                    if (size5 == 1) {
                                        obj4 = (gz1) v70.H0(arrayList4);
                                        break;
                                    } else {
                                        obj4 = new pd5(longValue, jk4Var, arrayList4, w(jSONObject), 8).d(jSONObject.optInt("shown"));
                                        break;
                                    }
                                }
                            }
                            break;
                        case 753778912:
                            if (optString.equals("glassWidget")) {
                                Iterator it2 = uq1.L.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        obj2 = it2.next();
                                        if (x92.j(((uq1) obj2).name(), jSONObject.optString("kind"))) {
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                }
                                uq1 uq1Var = (uq1) obj2;
                                if (uq1Var != null) {
                                    jc5Var = new tq1(longValue, uq1Var, jk4Var, !jSONObject.isNull("config") ? jSONObject.optString("config") : null, w(jSONObject));
                                    obj4 = jc5Var;
                                    break;
                                }
                            }
                            break;
                    }
                }
            }
            if (obj4 != null) {
                arrayList.add(obj4);
            }
        }
        return arrayList;
    }

    @Override // defpackage.q15
    public Object apply(Object obj) {
        switch (this.o) {
        }
        return (byte[]) obj;
    }

    @Override // defpackage.f71
    public String e() {
        return null;
    }

    @Override // defpackage.nz
    public long f(eh1 eh1Var, int i) {
        String str = ((qv4) eh1Var.e).a.a.p;
        return im4.a(if6.b(str, i), if6.a(str, i));
    }

    @Override // defpackage.mp
    public void i(tu0 tu0Var, int i, int[] iArr, pk2 pk2Var, int[] iArr2) {
        int i2 = 0;
        int i3 = 0;
        for (int i4 : iArr) {
            i3 += i4;
        }
        int length = iArr.length;
        int i5 = i - i3;
        int i6 = 0;
        while (i2 < length) {
            int i7 = iArr[i2];
            iArr2[i6] = i5;
            i5 += i7;
            i2++;
            i6++;
        }
    }

    @Override // defpackage.d70
    public long j() {
        return System.currentTimeMillis();
    }

    @Override // defpackage.pm4
    public StackTraceElement[] k(StackTraceElement[] stackTraceElementArr) {
        int i;
        HashMap hashMap = new HashMap();
        StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[stackTraceElementArr.length];
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < stackTraceElementArr.length) {
            StackTraceElement stackTraceElement = stackTraceElementArr[i2];
            Integer num = (Integer) hashMap.get(stackTraceElement);
            if (num != null) {
                int intValue = num.intValue();
                int i5 = i2 - intValue;
                if (i2 + i5 <= stackTraceElementArr.length) {
                    for (int i6 = 0; i6 < i5; i6++) {
                        if (stackTraceElementArr[intValue + i6].equals(stackTraceElementArr[i2 + i6])) {
                        }
                    }
                    int intValue2 = i2 - num.intValue();
                    if (i4 < 10) {
                        System.arraycopy(stackTraceElementArr, i2, stackTraceElementArr2, i3, intValue2);
                        i3 += intValue2;
                        i4++;
                    }
                    i = (intValue2 - 1) + i2;
                    hashMap.put(stackTraceElement, Integer.valueOf(i2));
                    i2 = i + 1;
                }
            }
            stackTraceElementArr2[i3] = stackTraceElementArr[i2];
            i3++;
            i4 = 1;
            i = i2;
            hashMap.put(stackTraceElement, Integer.valueOf(i2));
            i2 = i + 1;
        }
        StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[i3];
        System.arraycopy(stackTraceElementArr2, 0, stackTraceElementArr3, 0, i3);
        return i3 < stackTraceElementArr.length ? stackTraceElementArr3 : stackTraceElementArr;
    }

    @Override // defpackage.s32
    public Object m(bk bkVar, int i, ne0 ne0Var) {
        return null;
    }

    @Override // defpackage.s32
    public z8 o(bk bkVar, int i) {
        bkVar.getClass();
        return null;
    }

    @Override // defpackage.vi4
    public int p(int i, int i2, int i3, int i4) {
        return (((i - i3) - i4) / 2) - (i2 / 2);
    }

    @Override // defpackage.pa0
    public Object r(sh shVar) {
        z4 lambda$getComponents$0;
        switch (this.o) {
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Object g = shVar.g(new jx3(qw.class, Executor.class));
                g.getClass();
                return e44.F((Executor) g);
            default:
                lambda$getComponents$0 = AnalyticsConnectorRegistrar.lambda$getComponents$0(shVar);
                return lambda$getComponents$0;
        }
    }

    @Override // defpackage.d5
    public void s(Bundle bundle) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
    }

    @Override // defpackage.kd3
    public void t(Exception exc) {
        rv0 rv0Var = b53.s;
        if (Log.isLoggable(rv0Var.a, 6)) {
            String str = rv0Var.b;
            Log.e("MobileVisionBase", str != null ? str.concat("Error preloading model resource") : "Error preloading model resource", exc);
        }
    }

    public String toString() {
        switch (this.o) {
            case 9:
                return "Center";
            case ho4.e /* 15 */:
                return "AbsoluteArrangement#Right";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.q06
    public Object zza() {
        return new Boolean(((Boolean) ru5.a.get()).booleanValue());
    }

    @Override // defpackage.f71
    public void n(String str, long j) {
    }

    @Override // defpackage.f71
    public void a() {
    }
}
