package defpackage;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class qp5 {
    public static final ab0 a = new ab0(-1131826196, false, new ce(9));

    public static final String a(pb5 pb5Var, boolean z) {
        pb5Var.getClass();
        StringBuilder sb = new StringBuilder("https://api.open-meteo.com/v1/forecast");
        sb.append(String.format(Locale.ROOT, "?latitude=%.4f&longitude=%.4f", Arrays.copyOf(new Object[]{Double.valueOf(pb5Var.c), Double.valueOf(pb5Var.d)}, 2)));
        sb.append("&current=temperature_2m,weather_code,is_day&hourly=temperature_2m,weather_code,is_day&daily=weather_code,temperature_2m_max,temperature_2m_min&timezone=auto&forecast_days=6");
        if (z) {
            sb.append("&temperature_unit=fahrenheit");
        }
        return sb.toString();
    }

    public static final List b(String str) {
        JSONArray optJSONArray = new JSONObject(str).optJSONArray("results");
        if (optJSONArray == null) {
            return s31.o;
        }
        w82 g0 = b33.g0(0, optJSONArray.length());
        ArrayList arrayList = new ArrayList(w70.s(g0, 10));
        Iterator it = g0.iterator();
        while (true) {
            v82 v82Var = (v82) it;
            if (!v82Var.q) {
                return arrayList;
            }
            JSONObject jSONObject = optJSONArray.getJSONObject(v82Var.nextInt());
            List R = w70.R(jSONObject.optString("admin1"), jSONObject.optString("country"));
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : R) {
                String str2 = (String) obj;
                str2.getClass();
                if (!ko4.C(str2) && !str2.equals(jSONObject.getString("name"))) {
                    arrayList2.add(obj);
                }
            }
            String A0 = v70.A0(v70.q0(arrayList2), ", ", null, null, null, 62);
            String string = jSONObject.getString("name");
            string.getClass();
            if (A0.length() == 0) {
                A0 = null;
            }
            arrayList.add(new pb5(string, A0, jSONObject.getDouble("latitude"), jSONObject.getDouble("longitude")));
        }
    }

    public static final ve1 c(String str, pb5 pb5Var, boolean z, long j) {
        t57 t57Var;
        Object obj;
        str.getClass();
        pb5Var.getClass();
        JSONObject jSONObject = new JSONObject(str);
        JSONObject jSONObject2 = jSONObject.getJSONObject("current");
        LocalDateTime truncatedTo = LocalDateTime.parse(jSONObject2.getString("time")).truncatedTo(ChronoUnit.HOURS);
        JSONObject jSONObject3 = jSONObject.getJSONObject("hourly");
        JSONArray jSONArray = jSONObject3.getJSONArray("time");
        JSONArray jSONArray2 = jSONObject3.getJSONArray("temperature_2m");
        JSONArray jSONArray3 = jSONObject3.getJSONArray("weather_code");
        JSONArray jSONArray4 = jSONObject3.getJSONArray("is_day");
        w82 g0 = b33.g0(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(w70.s(g0, 10));
        Iterator it = g0.iterator();
        while (true) {
            v82 v82Var = (v82) it;
            boolean z2 = v82Var.q;
            t57Var = qb5.o;
            if (!z2) {
                break;
            }
            int nextInt = v82Var.nextInt();
            LocalDateTime parse = LocalDateTime.parse(jSONArray.getString(nextInt));
            parse.getClass();
            JSONArray jSONArray5 = jSONArray;
            int V = b33.V(jSONArray2.getDouble(nextInt));
            int i = jSONArray3.getInt(nextInt);
            t57Var.getClass();
            JSONArray jSONArray6 = jSONArray2;
            qb5 v = t57.v(i);
            JSONArray jSONArray7 = jSONArray4;
            arrayList.add(new j22(parse, V, v, jSONArray4.getInt(nextInt) == 1));
            jSONArray = jSONArray5;
            jSONArray4 = jSONArray7;
            jSONArray2 = jSONArray6;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            if (((j22) obj2).a.isAfter(truncatedTo)) {
                arrayList2.add(obj2);
            }
        }
        List K0 = v70.K0(arrayList2, 6);
        JSONObject jSONObject4 = jSONObject.getJSONObject("daily");
        JSONArray jSONArray8 = jSONObject4.getJSONArray("time");
        JSONArray jSONArray9 = jSONObject4.getJSONArray("weather_code");
        JSONArray jSONArray10 = jSONObject4.getJSONArray("temperature_2m_max");
        JSONArray jSONArray11 = jSONObject4.getJSONArray("temperature_2m_min");
        w82 g02 = b33.g0(0, jSONArray8.length());
        ArrayList arrayList3 = new ArrayList(w70.s(g02, 10));
        Iterator it2 = g02.iterator();
        while (true) {
            v82 v82Var2 = (v82) it2;
            if (!v82Var2.q) {
                break;
            }
            int nextInt2 = v82Var2.nextInt();
            LocalDate parse2 = LocalDate.parse(jSONArray8.getString(nextInt2));
            parse2.getClass();
            int i3 = jSONArray9.getInt(nextInt2);
            t57Var.getClass();
            arrayList3.add(new hp0(parse2, t57.v(i3), b33.V(jSONArray11.getDouble(nextInt2)), b33.V(jSONArray10.getDouble(nextInt2))));
        }
        int size2 = arrayList3.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                obj = null;
                break;
            }
            obj = arrayList3.get(i4);
            i4++;
            if (((hp0) obj).a.equals(truncatedTo.toLocalDate())) {
                break;
            }
        }
        hp0 hp0Var = (hp0) obj;
        if (hp0Var == null) {
            hp0Var = (hp0) v70.v0(arrayList3);
        }
        int V2 = b33.V(jSONObject2.getDouble("temperature_2m"));
        int i5 = jSONObject2.getInt("weather_code");
        t57Var.getClass();
        qb5 v2 = t57.v(i5);
        boolean z3 = jSONObject2.getInt("is_day") == 1;
        int i6 = hp0Var.d;
        int i7 = hp0Var.c;
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        int i8 = 0;
        while (i8 < size3) {
            Object obj3 = arrayList3.get(i8);
            i8++;
            if (!((hp0) obj3).a.isBefore(hp0Var.a)) {
                arrayList4.add(obj3);
            }
        }
        return new ve1(pb5Var, V2, v2, z3, i6, i7, K0, arrayList4, z, j);
    }
}
