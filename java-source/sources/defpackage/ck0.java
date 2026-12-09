package defpackage;

import android.util.Base64;
import android.util.JsonReader;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ck0 {
    public static final k44 a;

    static {
        mc2 mc2Var = new mc2();
        cr crVar = cr.a;
        mc2Var.a(ak0.class, crVar);
        mc2Var.a(ws.class, crVar);
        kr krVar = kr.a;
        mc2Var.a(zj0.class, krVar);
        mc2Var.a(jt.class, krVar);
        hr hrVar = hr.a;
        mc2Var.a(hj0.class, hrVar);
        mc2Var.a(kt.class, hrVar);
        ir irVar = ir.a;
        mc2Var.a(gj0.class, irVar);
        mc2Var.a(lt.class, irVar);
        as asVar = as.a;
        mc2Var.a(yj0.class, asVar);
        mc2Var.a(ku.class, asVar);
        zr zrVar = zr.a;
        mc2Var.a(xj0.class, zrVar);
        mc2Var.a(ju.class, zrVar);
        jr jrVar = jr.a;
        mc2Var.a(ij0.class, jrVar);
        mc2Var.a(nt.class, jrVar);
        ur urVar = ur.a;
        mc2Var.a(wj0.class, urVar);
        mc2Var.a(pt.class, urVar);
        lr lrVar = lr.a;
        mc2Var.a(qj0.class, lrVar);
        mc2Var.a(rt.class, lrVar);
        nr nrVar = nr.a;
        mc2Var.a(oj0.class, nrVar);
        mc2Var.a(st.class, nrVar);
        qr qrVar = qr.a;
        mc2Var.a(nj0.class, qrVar);
        mc2Var.a(wt.class, qrVar);
        rr rrVar = rr.a;
        mc2Var.a(mj0.class, rrVar);
        mc2Var.a(yt.class, rrVar);
        or orVar = or.a;
        mc2Var.a(kj0.class, orVar);
        mc2Var.a(ut.class, orVar);
        ar arVar = ar.a;
        mc2Var.a(aj0.class, arVar);
        mc2Var.a(zs.class, arVar);
        zq zqVar = zq.a;
        mc2Var.a(zi0.class, zqVar);
        mc2Var.a(at.class, zqVar);
        fr frVar = fr.a;
        mc2Var.a(fj0.class, frVar);
        mc2Var.a(et.class, frVar);
        gr grVar = gr.a;
        mc2Var.a(ej0.class, grVar);
        mc2Var.a(gt.class, grVar);
        pr prVar = pr.a;
        mc2Var.a(lj0.class, prVar);
        mc2Var.a(vt.class, prVar);
        mr mrVar = mr.a;
        mc2Var.a(jj0.class, mrVar);
        mc2Var.a(tt.class, mrVar);
        br brVar = br.a;
        mc2Var.a(bj0.class, brVar);
        mc2Var.a(bt.class, brVar);
        sr srVar = sr.a;
        mc2Var.a(pj0.class, srVar);
        mc2Var.a(au.class, srVar);
        tr trVar = tr.a;
        mc2Var.a(rj0.class, trVar);
        mc2Var.a(cu.class, trVar);
        vr vrVar = vr.a;
        mc2Var.a(sj0.class, vrVar);
        mc2Var.a(du.class, vrVar);
        yr yrVar = yr.a;
        mc2Var.a(vj0.class, yrVar);
        mc2Var.a(hu.class, yrVar);
        wr wrVar = wr.a;
        mc2Var.a(uj0.class, wrVar);
        mc2Var.a(fu.class, wrVar);
        xr xrVar = xr.a;
        mc2Var.a(tj0.class, xrVar);
        mc2Var.a(gu.class, xrVar);
        dr drVar = dr.a;
        mc2Var.a(dj0.class, drVar);
        mc2Var.a(ct.class, drVar);
        er erVar = er.a;
        mc2Var.a(cj0.class, erVar);
        mc2Var.a(dt.class, erVar);
        mc2Var.r = true;
        a = new k44(mc2Var);
    }

    public static zs a(JsonReader jsonReader) {
        ys ysVar = new ys();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "buildIdMappingForArch":
                    ysVar.i = b(jsonReader, new jp((byte) 4));
                    break;
                case "pid":
                    ysVar.a = jsonReader.nextInt();
                    ysVar.j = (byte) (ysVar.j | 1);
                    break;
                case "pss":
                    ysVar.e = jsonReader.nextLong();
                    ysVar.j = (byte) (ysVar.j | 8);
                    break;
                case "rss":
                    ysVar.f = jsonReader.nextLong();
                    ysVar.j = (byte) (ysVar.j | 16);
                    break;
                case "timestamp":
                    ysVar.g = jsonReader.nextLong();
                    ysVar.j = (byte) (ysVar.j | 32);
                    break;
                case "processName":
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        kp.t("Null processName");
                        return null;
                    }
                    ysVar.b = nextString;
                    break;
                case "reasonCode":
                    ysVar.c = jsonReader.nextInt();
                    ysVar.j = (byte) (ysVar.j | 2);
                    break;
                case "traceFile":
                    ysVar.h = jsonReader.nextString();
                    break;
                case "importance":
                    ysVar.d = jsonReader.nextInt();
                    ysVar.j = (byte) (ysVar.j | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return ysVar.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x023e, code lost:
    
        r2 = new java.lang.StringBuilder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0243, code lost:
    
        if (r3 != null) goto L152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0245, code lost:
    
        r2.append(" rolloutId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x024a, code lost:
    
        if (r4 != null) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x024c, code lost:
    
        r2.append(" variantId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0251, code lost:
    
        defpackage.kp.w(defpackage.ge.i("Missing required properties:", r2));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List b(android.util.JsonReader r22, defpackage.jp r23) {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck0.b(android.util.JsonReader, jp):java.util.List");
    }

    public static bt c(JsonReader jsonReader) {
        jsonReader.beginObject();
        String str = null;
        String str2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (nextName.equals("key")) {
                str = jsonReader.nextString();
                if (str == null) {
                    kp.t("Null key");
                    return null;
                }
            } else if (nextName.equals("value")) {
                str2 = jsonReader.nextString();
                if (str2 == null) {
                    kp.t("Null value");
                    return null;
                }
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (str != null && str2 != null) {
            return new bt(str, str2);
        }
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            sb.append(" key");
        }
        if (str2 == null) {
            sb.append(" value");
        }
        kp.w(ge.i("Missing required properties:", sb));
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static pt d(JsonReader jsonReader) {
        char c;
        char c2;
        char c3;
        byte b;
        char c4;
        byte b2;
        char c5;
        ot otVar = new ot();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName.hashCode()) {
                case -1335157162:
                    if (nextName.equals("device")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -259312414:
                    if (nextName.equals("rollouts")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case 96801:
                    if (nextName.equals("app")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 107332:
                    if (nextName.equals("log")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3575610:
                    if (nextName.equals("type")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 55126294:
                    if (nextName.equals("timestamp")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            byte b3 = 8;
            switch (c) {
                case u42.s /* 0 */:
                    bu buVar = new bu();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.getClass();
                        switch (nextName2.hashCode()) {
                            case -1708606089:
                                if (nextName2.equals("batteryLevel")) {
                                    c2 = 0;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1455558134:
                                if (nextName2.equals("batteryVelocity")) {
                                    c2 = 1;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1439500848:
                                if (nextName2.equals("orientation")) {
                                    c2 = 2;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 279795450:
                                if (nextName2.equals("diskUsed")) {
                                    c2 = 3;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 976541947:
                                if (nextName2.equals("ramUsed")) {
                                    c2 = 4;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 1516795582:
                                if (nextName2.equals("proximityOn")) {
                                    c2 = 5;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            default:
                                c2 = 65535;
                                break;
                        }
                        switch (c2) {
                            case u42.s /* 0 */:
                                buVar.a = Double.valueOf(jsonReader.nextDouble());
                                break;
                            case 1:
                                buVar.b = jsonReader.nextInt();
                                buVar.g = (byte) (buVar.g | 1);
                                break;
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                buVar.d = jsonReader.nextInt();
                                buVar.g = (byte) (buVar.g | 4);
                                break;
                            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                                buVar.f = jsonReader.nextLong();
                                buVar.g = (byte) (buVar.g | 16);
                                break;
                            case su3.LONG_FIELD_NUMBER /* 4 */:
                                buVar.e = jsonReader.nextLong();
                                buVar.g = (byte) (buVar.g | 8);
                                break;
                            case 5:
                                buVar.c = jsonReader.nextBoolean();
                                buVar.g = (byte) (buVar.g | 2);
                                break;
                            default:
                                jsonReader.skipValue();
                                break;
                        }
                    }
                    jsonReader.endObject();
                    otVar.d = buVar.a();
                    break;
                case 1:
                    jsonReader.beginObject();
                    List list = null;
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.getClass();
                        if (nextName3.equals("assignments")) {
                            list = b(jsonReader, new jp((byte) 6));
                            if (list == null) {
                                kp.t("Null rolloutAssignments");
                                return null;
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (list == null) {
                        kp.w("Missing required properties: rolloutAssignments");
                        return null;
                    }
                    otVar.f = new hu(list);
                    break;
                case su3.FLOAT_FIELD_NUMBER /* 2 */:
                    jsonReader.beginObject();
                    boolean z = false;
                    int i = 0;
                    st stVar = null;
                    List list2 = null;
                    List list3 = null;
                    Boolean bool = null;
                    au auVar = null;
                    List list4 = null;
                    while (jsonReader.hasNext()) {
                        String nextName4 = jsonReader.nextName();
                        nextName4.getClass();
                        switch (nextName4.hashCode()) {
                            case -1405314732:
                                if (nextName4.equals("appProcessDetails")) {
                                    c3 = 0;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1332194002:
                                if (nextName4.equals("background")) {
                                    c3 = 1;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -1090974952:
                                if (nextName4.equals("execution")) {
                                    c3 = 2;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case -80231855:
                                if (nextName4.equals("internalKeys")) {
                                    c3 = 3;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 555169704:
                                if (nextName4.equals("customAttributes")) {
                                    c3 = 4;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 928737948:
                                if (nextName4.equals("uiOrientation")) {
                                    c3 = 5;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            case 1847730860:
                                if (nextName4.equals("currentProcessDetails")) {
                                    c3 = 6;
                                    break;
                                }
                                c3 = 65535;
                                break;
                            default:
                                c3 = 65535;
                                break;
                        }
                        switch (c3) {
                            case u42.s /* 0 */:
                                b = b3;
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(g(jsonReader));
                                }
                                jsonReader.endArray();
                                list4 = Collections.unmodifiableList(arrayList);
                                b3 = b;
                            case 1:
                                b = b3;
                                bool = Boolean.valueOf(jsonReader.nextBoolean());
                                b3 = b;
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                jsonReader.beginObject();
                                List list5 = null;
                                ut utVar = null;
                                zs zsVar = null;
                                et etVar = null;
                                vt vtVar = null;
                                List list6 = null;
                                while (jsonReader.hasNext()) {
                                    String nextName5 = jsonReader.nextName();
                                    nextName5.getClass();
                                    switch (nextName5.hashCode()) {
                                        case -1375141843:
                                            if (nextName5.equals("appExitInfo")) {
                                                c4 = 0;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        case -1337936983:
                                            if (nextName5.equals("threads")) {
                                                c4 = 1;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        case -902467928:
                                            if (nextName5.equals("signal")) {
                                                c4 = 2;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        case 937615455:
                                            if (nextName5.equals("binaries")) {
                                                c4 = 3;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        case 1467719157:
                                            if (nextName5.equals("profilingManagerInfo")) {
                                                c4 = 4;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        case 1481625679:
                                            if (nextName5.equals("exception")) {
                                                c4 = 5;
                                                break;
                                            }
                                            c4 = 65535;
                                            break;
                                        default:
                                            c4 = 65535;
                                            break;
                                    }
                                    switch (c4) {
                                        case u42.s /* 0 */:
                                            b2 = b3;
                                            zsVar = a(jsonReader);
                                            b3 = b2;
                                        case 1:
                                            b2 = b3;
                                            list5 = b(jsonReader, new jp((byte) 7));
                                            b3 = b2;
                                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                            jsonReader.beginObject();
                                            long j = 0;
                                            b2 = b3;
                                            byte b4 = 0;
                                            String str = null;
                                            String str2 = null;
                                            while (jsonReader.hasNext()) {
                                                String nextName6 = jsonReader.nextName();
                                                nextName6.getClass();
                                                switch (nextName6.hashCode()) {
                                                    case -1147692044:
                                                        if (nextName6.equals("address")) {
                                                            c5 = 0;
                                                            break;
                                                        }
                                                        c5 = 65535;
                                                        break;
                                                    case 3059181:
                                                        if (nextName6.equals("code")) {
                                                            c5 = 1;
                                                            break;
                                                        }
                                                        c5 = 65535;
                                                        break;
                                                    case 3373707:
                                                        if (nextName6.equals("name")) {
                                                            c5 = 2;
                                                            break;
                                                        }
                                                        c5 = 65535;
                                                        break;
                                                    default:
                                                        c5 = 65535;
                                                        break;
                                                }
                                                switch (c5) {
                                                    case u42.s /* 0 */:
                                                        b4 = (byte) (b4 | 1);
                                                        j = jsonReader.nextLong();
                                                        break;
                                                    case 1:
                                                        str2 = jsonReader.nextString();
                                                        if (str2 == null) {
                                                            kp.t("Null code");
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                    case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                                        str = jsonReader.nextString();
                                                        if (str == null) {
                                                            kp.t("Null name");
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                    default:
                                                        jsonReader.skipValue();
                                                        break;
                                                }
                                            }
                                            jsonReader.endObject();
                                            if (b4 != 1 || str == null || str2 == null) {
                                                StringBuilder sb = new StringBuilder();
                                                if (str == null) {
                                                    sb.append(" name");
                                                }
                                                if (str2 == null) {
                                                    sb.append(" code");
                                                }
                                                if ((b4 & 1) == 0) {
                                                    sb.append(" address");
                                                }
                                                kp.w(ge.i("Missing required properties:", sb));
                                                break;
                                            } else {
                                                vtVar = new vt(j, str, str2);
                                                b3 = b2;
                                            }
                                            break;
                                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                                            list6 = b(jsonReader, new jp(b3));
                                            if (list6 == null) {
                                                kp.t("Null binaries");
                                                break;
                                            }
                                            b2 = b3;
                                            b3 = b2;
                                        case su3.LONG_FIELD_NUMBER /* 4 */:
                                            etVar = h(jsonReader);
                                            b2 = b3;
                                            b3 = b2;
                                        case 5:
                                            utVar = e(jsonReader);
                                            b2 = b3;
                                            b3 = b2;
                                        default:
                                            jsonReader.skipValue();
                                            b2 = b3;
                                            b3 = b2;
                                    }
                                }
                                b = b3;
                                jsonReader.endObject();
                                if (vtVar == null || list6 == null) {
                                    StringBuilder sb2 = new StringBuilder();
                                    if (vtVar == null) {
                                        sb2.append(" signal");
                                    }
                                    if (list6 == null) {
                                        sb2.append(" binaries");
                                    }
                                    kp.w(ge.i("Missing required properties:", sb2));
                                    break;
                                } else {
                                    stVar = new st(list5, utVar, zsVar, etVar, vtVar, list6);
                                    b3 = b;
                                }
                                break;
                            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                                ArrayList arrayList2 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList2.add(c(jsonReader));
                                }
                                jsonReader.endArray();
                                list3 = Collections.unmodifiableList(arrayList2);
                                b = b3;
                                b3 = b;
                            case su3.LONG_FIELD_NUMBER /* 4 */:
                                ArrayList arrayList3 = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList3.add(c(jsonReader));
                                }
                                jsonReader.endArray();
                                list2 = Collections.unmodifiableList(arrayList3);
                                b = b3;
                                b3 = b;
                            case 5:
                                i = jsonReader.nextInt();
                                b = b3;
                                z = true;
                                b3 = b;
                            case 6:
                                auVar = g(jsonReader);
                                b = b3;
                                b3 = b;
                            default:
                                jsonReader.skipValue();
                                b = b3;
                                b3 = b;
                        }
                        return null;
                        break;
                    }
                    jsonReader.endObject();
                    if (z && stVar != null) {
                        otVar.c = new rt(stVar, list2, list3, bool, auVar, list4, i);
                        break;
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        if (stVar == null) {
                            sb3.append(" execution");
                        }
                        if (!z) {
                            sb3.append(" uiOrientation");
                        }
                        kp.w(ge.i("Missing required properties:", sb3));
                        return null;
                    }
                case su3.INTEGER_FIELD_NUMBER /* 3 */:
                    jsonReader.beginObject();
                    String str3 = null;
                    while (jsonReader.hasNext()) {
                        if (jsonReader.nextName().equals("content")) {
                            str3 = jsonReader.nextString();
                            if (str3 == null) {
                                kp.t("Null content");
                                return null;
                            }
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (str3 == null) {
                        kp.w("Missing required properties: content");
                        return null;
                    }
                    otVar.e = new du(str3);
                    break;
                case su3.LONG_FIELD_NUMBER /* 4 */:
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        kp.t("Null type");
                        return null;
                    }
                    otVar.b = nextString;
                    break;
                case 5:
                    otVar.a = jsonReader.nextLong();
                    otVar.g = (byte) (otVar.g | 1);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return otVar.a();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x004a, code lost:
    
        if (r3.equals("reason") == false) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.ut e(android.util.JsonReader r12) {
        /*
            r12.beginObject()
            r0 = 0
            r1 = 0
            r2 = r0
            r8 = r2
            r4 = r1
            r5 = r4
            r6 = r5
            r7 = r6
        Lb:
            boolean r3 = r12.hasNext()
            r9 = 1
            if (r3 == 0) goto L91
            java.lang.String r3 = r12.nextName()
            r3.getClass()
            int r10 = r3.hashCode()
            r11 = -1
            switch(r10) {
                case -1266514778: goto L4d;
                case -934964668: goto L44;
                case 3575610: goto L39;
                case 91997906: goto L2e;
                case 581754413: goto L23;
                default: goto L21;
            }
        L21:
            r9 = r11
            goto L57
        L23:
            java.lang.String r9 = "overflowCount"
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L2c
            goto L21
        L2c:
            r9 = 4
            goto L57
        L2e:
            java.lang.String r9 = "causedBy"
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L37
            goto L21
        L37:
            r9 = 3
            goto L57
        L39:
            java.lang.String r9 = "type"
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L42
            goto L21
        L42:
            r9 = 2
            goto L57
        L44:
            java.lang.String r10 = "reason"
            boolean r3 = r3.equals(r10)
            if (r3 != 0) goto L57
            goto L21
        L4d:
            java.lang.String r9 = "frames"
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L56
            goto L21
        L56:
            r9 = r0
        L57:
            switch(r9) {
                case 0: goto L7d;
                case 1: goto L78;
                case 2: goto L6b;
                case 3: goto L66;
                case 4: goto L5e;
                default: goto L5a;
            }
        L5a:
            r12.skipValue()
            goto Lb
        L5e:
            int r8 = r12.nextInt()
            r2 = r2 | 1
            byte r2 = (byte) r2
            goto Lb
        L66:
            ut r7 = e(r12)
            goto Lb
        L6b:
            java.lang.String r4 = r12.nextString()
            if (r4 == 0) goto L72
            goto Lb
        L72:
            java.lang.String r12 = "Null type"
            defpackage.kp.t(r12)
            return r1
        L78:
            java.lang.String r5 = r12.nextString()
            goto Lb
        L7d:
            jp r3 = new jp
            r6 = 9
            r3.<init>(r6)
            java.util.List r6 = b(r12, r3)
            if (r6 == 0) goto L8b
            goto Lb
        L8b:
            java.lang.String r12 = "Null frames"
            defpackage.kp.t(r12)
            return r1
        L91:
            r12.endObject()
            if (r2 != r9) goto La1
            if (r4 == 0) goto La1
            if (r6 != 0) goto L9b
            goto La1
        L9b:
            ut r3 = new ut
            r3.<init>(r4, r5, r6, r7, r8)
            return r3
        La1:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            if (r4 != 0) goto Lad
            java.lang.String r0 = " type"
            r12.append(r0)
        Lad:
            if (r6 != 0) goto Lb4
            java.lang.String r0 = " frames"
            r12.append(r0)
        Lb4:
            r0 = r2 & 1
            if (r0 != 0) goto Lbd
            java.lang.String r0 = " overflowCount"
            r12.append(r0)
        Lbd:
            java.lang.String r0 = "Missing required properties:"
            java.lang.String r12 = defpackage.ge.i(r0, r12)
            defpackage.kp.w(r12)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ck0.e(android.util.JsonReader):ut");
    }

    public static yt f(JsonReader jsonReader) {
        xt xtVar = new xt();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "offset":
                    xtVar.d = jsonReader.nextLong();
                    xtVar.f = (byte) (xtVar.f | 2);
                    break;
                case "symbol":
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        kp.t("Null symbol");
                        return null;
                    }
                    xtVar.b = nextString;
                    break;
                case "pc":
                    xtVar.a = jsonReader.nextLong();
                    xtVar.f = (byte) (xtVar.f | 1);
                    break;
                case "file":
                    xtVar.c = jsonReader.nextString();
                    break;
                case "importance":
                    xtVar.e = jsonReader.nextInt();
                    xtVar.f = (byte) (xtVar.f | 4);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return xtVar.a();
    }

    public static au g(JsonReader jsonReader) {
        zt ztVar = new zt();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName) {
                case "pid":
                    ztVar.b = jsonReader.nextInt();
                    ztVar.e = (byte) (ztVar.e | 1);
                    break;
                case "processName":
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        kp.t("Null processName");
                        return null;
                    }
                    ztVar.a = nextString;
                    break;
                case "defaultProcess":
                    ztVar.d = jsonReader.nextBoolean();
                    ztVar.e = (byte) (ztVar.e | 4);
                    break;
                case "importance":
                    ztVar.c = jsonReader.nextInt();
                    ztVar.e = (byte) (ztVar.e | 2);
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return ztVar.a();
    }

    public static et h(JsonReader jsonReader) {
        jsonReader.beginObject();
        gt gtVar = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            if (nextName.equals("profilingTrigger")) {
                ft ftVar = new ft();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String nextName2 = jsonReader.nextName();
                    nextName2.getClass();
                    switch (nextName2) {
                        case "trigger":
                            ftVar.a = jsonReader.nextInt();
                            ftVar.d = (byte) (ftVar.d | 1);
                            break;
                        case "wasHeapDumpGenerated":
                            ftVar.c = jsonReader.nextBoolean();
                            ftVar.d = (byte) (ftVar.d | 4);
                            break;
                        case "isHeapDumpCollectionEnabled":
                            ftVar.b = jsonReader.nextBoolean();
                            ftVar.d = (byte) (ftVar.d | 2);
                            break;
                        default:
                            jsonReader.skipValue();
                            break;
                    }
                }
                jsonReader.endObject();
                gtVar = ftVar.a();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        if (gtVar != null) {
            return new et(gtVar);
        }
        kp.w("Missing required properties: profilingTrigger");
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static ws i(JsonReader jsonReader) {
        char c;
        char c2;
        char c3;
        boolean z;
        boolean z2;
        Charset charset = ak0.a;
        vs vsVar = new vs();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName.hashCode()) {
                case -2118372775:
                    if (nextName.equals("ndkPayload")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1962630338:
                    if (nextName.equals("sdkVersion")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1907185581:
                    if (nextName.equals("appQualitySessionId")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case -1375141843:
                    if (nextName.equals("appExitInfo")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case -911706486:
                    if (nextName.equals("buildVersion")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case -401988390:
                    if (nextName.equals("firebaseAuthenticationToken")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 344431858:
                    if (nextName.equals("gmpAppId")) {
                        c = 6;
                        break;
                    }
                    c = 65535;
                    break;
                case 719853845:
                    if (nextName.equals("installationUuid")) {
                        c = 7;
                        break;
                    }
                    c = 65535;
                    break;
                case 1047652060:
                    if (nextName.equals("firebaseInstallationId")) {
                        c = '\b';
                        break;
                    }
                    c = 65535;
                    break;
                case 1874684019:
                    if (nextName.equals("platform")) {
                        c = '\t';
                        break;
                    }
                    c = 65535;
                    break;
                case 1975623094:
                    if (nextName.equals("displayVersion")) {
                        c = '\n';
                        break;
                    }
                    c = 65535;
                    break;
                case 1984987798:
                    if (nextName.equals("session")) {
                        c = 11;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case u42.s /* 0 */:
                    jsonReader.beginObject();
                    List list = null;
                    String str = null;
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.getClass();
                        if (nextName2.equals("files")) {
                            list = b(jsonReader, new jp((byte) 5));
                            if (list == null) {
                                kp.t("Null files");
                                return null;
                            }
                        } else if (nextName2.equals("orgId")) {
                            str = jsonReader.nextString();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    if (list == null) {
                        kp.w("Missing required properties: files");
                        return null;
                    }
                    vsVar.k = new ct(list, str);
                    continue;
                case 1:
                    String nextString = jsonReader.nextString();
                    if (nextString == null) {
                        kp.t("Null sdkVersion");
                        return null;
                    }
                    vsVar.a = nextString;
                    break;
                case su3.FLOAT_FIELD_NUMBER /* 2 */:
                    vsVar.g = jsonReader.nextString();
                    break;
                case su3.INTEGER_FIELD_NUMBER /* 3 */:
                    vsVar.l = a(jsonReader);
                    break;
                case su3.LONG_FIELD_NUMBER /* 4 */:
                    String nextString2 = jsonReader.nextString();
                    if (nextString2 == null) {
                        kp.t("Null buildVersion");
                        return null;
                    }
                    vsVar.h = nextString2;
                    break;
                case 5:
                    vsVar.f = jsonReader.nextString();
                    break;
                case 6:
                    String nextString3 = jsonReader.nextString();
                    if (nextString3 == null) {
                        kp.t("Null gmpAppId");
                        return null;
                    }
                    vsVar.b = nextString3;
                    break;
                case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                    String nextString4 = jsonReader.nextString();
                    if (nextString4 == null) {
                        kp.t("Null installationUuid");
                        return null;
                    }
                    vsVar.d = nextString4;
                    break;
                case su3.BYTES_FIELD_NUMBER /* 8 */:
                    vsVar.e = jsonReader.nextString();
                    break;
                case '\t':
                    vsVar.c = jsonReader.nextInt();
                    vsVar.m = (byte) (vsVar.m | 1);
                    break;
                case '\n':
                    String nextString5 = jsonReader.nextString();
                    if (nextString5 == null) {
                        kp.t("Null displayVersion");
                        return null;
                    }
                    vsVar.i = nextString5;
                    break;
                case 11:
                    ht htVar = new ht();
                    htVar.f = false;
                    htVar.m = (byte) (htVar.m | 2);
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.getClass();
                        switch (nextName3.hashCode()) {
                            case -2128794476:
                                if (nextName3.equals("startedAt")) {
                                    c2 = 0;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1907185581:
                                if (nextName3.equals("appQualitySessionId")) {
                                    c2 = 1;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1618432855:
                                if (nextName3.equals("identifier")) {
                                    c2 = 2;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1606742899:
                                if (nextName3.equals("endedAt")) {
                                    c2 = 3;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1335157162:
                                if (nextName3.equals("device")) {
                                    c2 = 4;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case -1291329255:
                                if (nextName3.equals("events")) {
                                    c2 = 5;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 3556:
                                if (nextName3.equals("os")) {
                                    c2 = 6;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 96801:
                                if (nextName3.equals("app")) {
                                    c2 = 7;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 3599307:
                                if (nextName3.equals("user")) {
                                    c2 = '\b';
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 286956243:
                                if (nextName3.equals("generator")) {
                                    c2 = '\t';
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 1025385094:
                                if (nextName3.equals("crashed")) {
                                    c2 = '\n';
                                    break;
                                }
                                c2 = 65535;
                                break;
                            case 2047016109:
                                if (nextName3.equals("generatorType")) {
                                    c2 = 11;
                                    break;
                                }
                                c2 = 65535;
                                break;
                            default:
                                c2 = 65535;
                                break;
                        }
                        switch (c2) {
                            case u42.s /* 0 */:
                                htVar.d = jsonReader.nextLong();
                                htVar.m = (byte) (htVar.m | 1);
                            case 1:
                                htVar.c = jsonReader.nextString();
                            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                htVar.b = new String(Base64.decode(jsonReader.nextString(), 2), ak0.a);
                            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                                htVar.e = Long.valueOf(jsonReader.nextLong());
                            case su3.LONG_FIELD_NUMBER /* 4 */:
                                mt mtVar = new mt();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName4 = jsonReader.nextName();
                                    nextName4.getClass();
                                    switch (nextName4.hashCode()) {
                                        case -1981332476:
                                            if (nextName4.equals("simulator")) {
                                                c3 = 0;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case -1969347631:
                                            if (nextName4.equals("manufacturer")) {
                                                c3 = 1;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 112670:
                                            if (nextName4.equals("ram")) {
                                                c3 = 2;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 3002454:
                                            if (nextName4.equals("arch")) {
                                                c3 = 3;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 81784169:
                                            if (nextName4.equals("diskSpace")) {
                                                c3 = 4;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 94848180:
                                            if (nextName4.equals("cores")) {
                                                c3 = 5;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 104069929:
                                            if (nextName4.equals("model")) {
                                                c3 = 6;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 109757585:
                                            if (nextName4.equals("state")) {
                                                c3 = 7;
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        case 2078953423:
                                            if (nextName4.equals("modelClass")) {
                                                c3 = '\b';
                                                break;
                                            }
                                            c3 = 65535;
                                            break;
                                        default:
                                            c3 = 65535;
                                            break;
                                    }
                                    switch (c3) {
                                        case u42.s /* 0 */:
                                            mtVar.f = jsonReader.nextBoolean();
                                            mtVar.j = (byte) (mtVar.j | 16);
                                            break;
                                        case 1:
                                            String nextString6 = jsonReader.nextString();
                                            if (nextString6 == null) {
                                                kp.t("Null manufacturer");
                                                break;
                                            } else {
                                                mtVar.h = nextString6;
                                                break;
                                            }
                                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                            mtVar.d = jsonReader.nextLong();
                                            mtVar.j = (byte) (mtVar.j | 4);
                                            break;
                                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                                            mtVar.a = jsonReader.nextInt();
                                            mtVar.j = (byte) (mtVar.j | 1);
                                            break;
                                        case su3.LONG_FIELD_NUMBER /* 4 */:
                                            mtVar.e = jsonReader.nextLong();
                                            mtVar.j = (byte) (mtVar.j | 8);
                                            break;
                                        case 5:
                                            mtVar.c = jsonReader.nextInt();
                                            mtVar.j = (byte) (mtVar.j | 2);
                                            break;
                                        case 6:
                                            String nextString7 = jsonReader.nextString();
                                            if (nextString7 == null) {
                                                kp.t("Null model");
                                                break;
                                            } else {
                                                mtVar.b = nextString7;
                                                break;
                                            }
                                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                                            mtVar.g = jsonReader.nextInt();
                                            mtVar.j = (byte) (mtVar.j | 32);
                                            break;
                                        case su3.BYTES_FIELD_NUMBER /* 8 */:
                                            String nextString8 = jsonReader.nextString();
                                            if (nextString8 == null) {
                                                kp.t("Null modelClass");
                                                break;
                                            } else {
                                                mtVar.i = nextString8;
                                                break;
                                            }
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                htVar.j = mtVar.a();
                            case 5:
                                ArrayList arrayList = new ArrayList();
                                jsonReader.beginArray();
                                while (jsonReader.hasNext()) {
                                    arrayList.add(d(jsonReader));
                                }
                                jsonReader.endArray();
                                htVar.k = Collections.unmodifiableList(arrayList);
                            case 6:
                                iu iuVar = new iu();
                                jsonReader.beginObject();
                                while (jsonReader.hasNext()) {
                                    String nextName5 = jsonReader.nextName();
                                    nextName5.getClass();
                                    switch (nextName5.hashCode()) {
                                        case -911706486:
                                            if (nextName5.equals("buildVersion")) {
                                                z = false;
                                                break;
                                            }
                                            z = -1;
                                            break;
                                        case -293026577:
                                            if (nextName5.equals("jailbroken")) {
                                                z = true;
                                                break;
                                            }
                                            z = -1;
                                            break;
                                        case 351608024:
                                            if (nextName5.equals("version")) {
                                                z = 2;
                                                break;
                                            }
                                            z = -1;
                                            break;
                                        case 1874684019:
                                            if (nextName5.equals("platform")) {
                                                z = 3;
                                                break;
                                            }
                                            z = -1;
                                            break;
                                        default:
                                            z = -1;
                                            break;
                                    }
                                    switch (z) {
                                        case u42.s /* 0 */:
                                            String nextString9 = jsonReader.nextString();
                                            if (nextString9 == null) {
                                                kp.t("Null buildVersion");
                                                break;
                                            } else {
                                                iuVar.c = nextString9;
                                                break;
                                            }
                                        case true:
                                            iuVar.d = jsonReader.nextBoolean();
                                            iuVar.e = (byte) (iuVar.e | 2);
                                            break;
                                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                            String nextString10 = jsonReader.nextString();
                                            if (nextString10 == null) {
                                                kp.t("Null version");
                                                break;
                                            } else {
                                                iuVar.b = nextString10;
                                                break;
                                            }
                                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                                            iuVar.a = jsonReader.nextInt();
                                            iuVar.e = (byte) (iuVar.e | 1);
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                htVar.i = iuVar.a();
                            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                                jsonReader.beginObject();
                                String str2 = null;
                                String str3 = null;
                                String str4 = null;
                                String str5 = null;
                                String str6 = null;
                                String str7 = null;
                                while (jsonReader.hasNext()) {
                                    String nextName6 = jsonReader.nextName();
                                    nextName6.getClass();
                                    switch (nextName6.hashCode()) {
                                        case -1618432855:
                                            if (nextName6.equals("identifier")) {
                                                z2 = false;
                                                break;
                                            }
                                            z2 = -1;
                                            break;
                                        case -519438642:
                                            if (nextName6.equals("developmentPlatform")) {
                                                z2 = true;
                                                break;
                                            }
                                            z2 = -1;
                                            break;
                                        case 213652010:
                                            if (nextName6.equals("developmentPlatformVersion")) {
                                                z2 = 2;
                                                break;
                                            }
                                            z2 = -1;
                                            break;
                                        case 351608024:
                                            if (nextName6.equals("version")) {
                                                z2 = 3;
                                                break;
                                            }
                                            z2 = -1;
                                        case 719853845:
                                            if (nextName6.equals("installationUuid")) {
                                                z2 = 4;
                                                break;
                                            }
                                            z2 = -1;
                                        case 1975623094:
                                            if (nextName6.equals("displayVersion")) {
                                                z2 = 5;
                                                break;
                                            }
                                            z2 = -1;
                                        default:
                                            z2 = -1;
                                            break;
                                    }
                                    switch (z2) {
                                        case u42.s /* 0 */:
                                            str7 = jsonReader.nextString();
                                            if (str7 == null) {
                                                kp.t("Null identifier");
                                                break;
                                            } else {
                                                break;
                                            }
                                        case true:
                                            str5 = jsonReader.nextString();
                                            break;
                                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                                            str6 = jsonReader.nextString();
                                            break;
                                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                                            str2 = jsonReader.nextString();
                                            if (str2 == null) {
                                                kp.t("Null version");
                                                break;
                                            } else {
                                                break;
                                            }
                                        case su3.LONG_FIELD_NUMBER /* 4 */:
                                            str4 = jsonReader.nextString();
                                            break;
                                        case true:
                                            str3 = jsonReader.nextString();
                                            break;
                                        default:
                                            jsonReader.skipValue();
                                            break;
                                    }
                                }
                                jsonReader.endObject();
                                if (str7 == null || str2 == null) {
                                    StringBuilder sb = new StringBuilder();
                                    if (str7 == null) {
                                        sb.append(" identifier");
                                    }
                                    if (str2 == null) {
                                        sb.append(" version");
                                    }
                                    kp.w(ge.i("Missing required properties:", sb));
                                    break;
                                } else {
                                    htVar.g = new kt(str7, str2, str3, str4, str5, str6);
                                }
                                break;
                            case su3.BYTES_FIELD_NUMBER /* 8 */:
                                jsonReader.beginObject();
                                String str8 = null;
                                while (jsonReader.hasNext()) {
                                    if (jsonReader.nextName().equals("identifier")) {
                                        str8 = jsonReader.nextString();
                                        if (str8 == null) {
                                            kp.t("Null identifier");
                                            break;
                                        }
                                    } else {
                                        jsonReader.skipValue();
                                    }
                                }
                                jsonReader.endObject();
                                if (str8 == null) {
                                    kp.w("Missing required properties: identifier");
                                    break;
                                } else {
                                    htVar.h = new ku(str8);
                                }
                            case '\t':
                                String nextString11 = jsonReader.nextString();
                                if (nextString11 == null) {
                                    kp.t("Null generator");
                                    break;
                                } else {
                                    htVar.a = nextString11;
                                }
                            case '\n':
                                htVar.f = jsonReader.nextBoolean();
                                htVar.m = (byte) (htVar.m | 2);
                            case 11:
                                htVar.l = jsonReader.nextInt();
                                htVar.m = (byte) (htVar.m | 4);
                            default:
                                jsonReader.skipValue();
                        }
                        return null;
                        break;
                    }
                    jsonReader.endObject();
                    vsVar.j = htVar.a();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return vsVar.a();
    }

    public static ws j(String str) {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                ws i = i(jsonReader);
                jsonReader.close();
                return i;
            } finally {
            }
        } catch (IllegalStateException e) {
            throw new IOException(e);
        }
    }
}
