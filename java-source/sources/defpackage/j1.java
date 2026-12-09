package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class j1 implements bg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ j1(byte b) {
        this.o = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bg1
    public final Object k(Object obj) {
        int i;
        Integer valueOf;
        int i2;
        int i3;
        Integer valueOf2;
        int i4;
        int i5;
        Integer valueOf3;
        switch (this.o) {
            case u42.s /* 0 */:
                return Boolean.valueOf(!(((gt3) obj) != null ? gt3.b(r0.d(), 2) : false));
            case 1:
                return Boolean.valueOf(e44.H((ya4) obj));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return (xr3) obj;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                to3 to3Var = (to3) obj;
                t11 t11Var = e7.a;
                to3Var.getClass();
                n63.N(to3Var, t11Var);
                return ((Context) n63.N(to3Var, e7.b)).getResources();
            case su3.LONG_FIELD_NUMBER /* 4 */:
                b54 b54Var = (b54) obj;
                b54Var.getClass();
                i54 E = b54Var.E("SELECT * FROM app_overrides");
                try {
                    int H = o35.H(E, "packageName");
                    int H2 = o35.H(E, "activityName");
                    int H3 = o35.H(E, "profileId");
                    int H4 = o35.H(E, "label");
                    int H5 = o35.H(E, "hidden");
                    int H6 = o35.H(E, "icon");
                    ArrayList arrayList = new ArrayList();
                    while (E.A()) {
                        arrayList.add(new ln(E.g(H), E.g(H2), E.getLong(H3), E.isNull(H4) ? null : E.g(H4), ((int) E.getLong(H5)) != 0, E.isNull(H6) ? null : E.g(H6)));
                    }
                    return arrayList;
                } finally {
                }
            case 5:
                return t45.a;
            case 6:
                return t45.a;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                to3 to3Var2 = (to3) obj;
                t11 t11Var2 = e7.b;
                to3Var2.getClass();
                if (((Context) n63.N(to3Var2, t11Var2)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return u00.b;
                }
                s00.a.getClass();
                return r00.c;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                b54 b54Var2 = (b54) obj;
                b54Var2.getClass();
                i54 E2 = b54Var2.E("SELECT * FROM apps");
                try {
                    int H7 = o35.H(E2, "packageName");
                    int H8 = o35.H(E2, "activityName");
                    int H9 = o35.H(E2, "profileId");
                    int H10 = o35.H(E2, "label");
                    int H11 = o35.H(E2, "state");
                    int H12 = o35.H(E2, "loadingProgress");
                    int H13 = o35.H(E2, "lastUpdated");
                    int H14 = o35.H(E2, "category");
                    int H15 = o35.H(E2, "installed");
                    ArrayList arrayList2 = new ArrayList();
                    while (E2.A()) {
                        arrayList2.add(new ak(E2.g(H7), E2.g(H8), E2.getLong(H9), E2.g(H10), E2.g(H11), (float) E2.getDouble(H12), E2.getLong(H13), E2.isNull(H14) ? null : E2.g(H14), E2.getLong(H15)));
                    }
                    return arrayList2;
                } finally {
                }
            case 9:
                b54 b54Var3 = (b54) obj;
                b54Var3.getClass();
                i54 E3 = b54Var3.E("DELETE FROM profiles");
                try {
                    E3.A();
                    E3.close();
                    return t45.a;
                } finally {
                }
            case 10:
                b54 b54Var4 = (b54) obj;
                b54Var4.getClass();
                i54 E4 = b54Var4.E("DELETE FROM apps");
                try {
                    E4.A();
                    E4.close();
                    return t45.a;
                } finally {
                }
            case 11:
                b54 b54Var5 = (b54) obj;
                b54Var5.getClass();
                i54 E5 = b54Var5.E("SELECT * FROM profiles ORDER BY position");
                try {
                    int H16 = o35.H(E5, "id");
                    int H17 = o35.H(E5, "kind");
                    int H18 = o35.H(E5, "isAvailable");
                    int H19 = o35.H(E5, "isEntryHidden");
                    int H20 = o35.H(E5, "position");
                    ArrayList arrayList3 = new ArrayList();
                    while (E5.A()) {
                        arrayList3.add(new bw3(E5.getLong(H16), E5.g(H17), ((int) E5.getLong(H18)) != 0, ((int) E5.getLong(H19)) != 0, (int) E5.getLong(H20)));
                    }
                    return arrayList3;
                } finally {
                }
            case w17.c /* 12 */:
                sb0 sb0Var = (sb0) obj;
                gl2 gl2Var = sb0Var instanceof gl2 ? (gl2) sb0Var : null;
                if (gl2Var != null && gl2Var.e0) {
                    h72.b("Apply is called on deactivated node " + sb0Var);
                }
                return t45.a;
            case 13:
                return Boolean.valueOf(!(((e53) obj) instanceof xb0));
            case 14:
                to3 to3Var3 = (to3) obj;
                t11 t11Var3 = h22.a;
                to3Var3.getClass();
                View view = ((j85) n63.N(to3Var3, t11Var3)).a;
                while (view != null) {
                    Object tag = view.getTag(2131296473);
                    if (tag != null) {
                        return tag;
                    }
                    ViewParent b = ho4.b(view);
                    view = b instanceof View ? (View) b : null;
                }
                return null;
            case ho4.e /* 15 */:
                ph0 ph0Var = (ph0) obj;
                if (ph0Var instanceof th0) {
                    return (th0) ph0Var;
                }
                return null;
            case 16:
                List list = (List) obj;
                Object obj2 = list.get(0);
                obj2.getClass();
                int intValue = ((Integer) obj2).intValue();
                Object obj3 = list.get(1);
                obj3.getClass();
                return new jq0(((Float) obj3).floatValue(), intValue, new iq0(list, (byte) 0));
            case 17:
                return t45.a;
            case 18:
                return Boolean.valueOf(or4.g(obj));
            case 19:
                return t45.a;
            case 20:
                File file = (File) obj;
                file.getClass();
                String absolutePath = file.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new nh4(absolutePath);
            case 21:
                return 150L;
            case 22:
                return obj;
            case 23:
                synchronized (ej4.c) {
                    List list2 = ej4.i;
                    int size = list2.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        ((bg1) list2.get(i6)).k(obj);
                    }
                }
                return t45.a;
            case 24:
                b54 b54Var6 = (b54) obj;
                b54Var6.getClass();
                i54 E6 = b54Var6.E("SELECT * FROM home_items ORDER BY container, containerId, position");
                try {
                    int H21 = o35.H(E6, "id");
                    int H22 = o35.H(E6, "container");
                    int H23 = o35.H(E6, "containerId");
                    int H24 = o35.H(E6, "position");
                    int H25 = o35.H(E6, "type");
                    int H26 = o35.H(E6, "packageName");
                    int H27 = o35.H(E6, "activityName");
                    int H28 = o35.H(E6, "profileId");
                    int H29 = o35.H(E6, "shortcutId");
                    int H30 = o35.H(E6, "title");
                    int H31 = o35.H(E6, "spanColumns");
                    int H32 = o35.H(E6, "spanRows");
                    int H33 = o35.H(E6, "appWidgetId");
                    int H34 = o35.H(E6, "widgetConfig");
                    int H35 = o35.H(E6, "depth");
                    int H36 = o35.H(E6, "cellColumn");
                    int H37 = o35.H(E6, "cellRow");
                    ArrayList arrayList4 = new ArrayList();
                    while (E6.A()) {
                        long j = E6.getLong(H21);
                        String g = E6.g(H22);
                        long j2 = E6.getLong(H23);
                        int i7 = H22;
                        ArrayList arrayList5 = arrayList4;
                        int i8 = (int) E6.getLong(H24);
                        String g2 = E6.g(H25);
                        String g3 = E6.isNull(H26) ? null : E6.g(H26);
                        String g4 = E6.isNull(H27) ? null : E6.g(H27);
                        Long valueOf4 = E6.isNull(H28) ? null : Long.valueOf(E6.getLong(H28));
                        String g5 = E6.isNull(H29) ? null : E6.g(H29);
                        String g6 = E6.isNull(H30) ? null : E6.g(H30);
                        int i9 = (int) E6.getLong(H31);
                        int i10 = (int) E6.getLong(H32);
                        if (E6.isNull(H33)) {
                            i = i10;
                            valueOf = null;
                        } else {
                            i = i10;
                            valueOf = Integer.valueOf((int) E6.getLong(H33));
                        }
                        String g7 = E6.isNull(H34) ? null : E6.g(H34);
                        int i11 = H35;
                        String g8 = E6.isNull(i11) ? null : E6.g(i11);
                        int i12 = H36;
                        if (E6.isNull(i12)) {
                            i2 = H23;
                            i3 = H24;
                            valueOf2 = null;
                        } else {
                            i2 = H23;
                            i3 = H24;
                            valueOf2 = Integer.valueOf((int) E6.getLong(i12));
                        }
                        int i13 = H37;
                        if (E6.isNull(i13)) {
                            i4 = i11;
                            i5 = i12;
                            valueOf3 = null;
                        } else {
                            i4 = i11;
                            i5 = i12;
                            valueOf3 = Integer.valueOf((int) E6.getLong(i13));
                        }
                        arrayList4 = arrayList5;
                        arrayList4.add(new hz1(j, g, j2, i8, g2, g3, g4, valueOf4, g5, g6, i9, i, valueOf, g7, g8, valueOf2, valueOf3));
                        H23 = i2;
                        H35 = i4;
                        H24 = i3;
                        H36 = i5;
                        H37 = i13;
                        H22 = i7;
                    }
                    return arrayList4;
                } finally {
                }
            case 25:
                b54 b54Var7 = (b54) obj;
                b54Var7.getClass();
                i54 E7 = b54Var7.E("SELECT * FROM home_pages ORDER BY position");
                try {
                    int H38 = o35.H(E7, "id");
                    int H39 = o35.H(E7, "position");
                    ArrayList arrayList6 = new ArrayList();
                    while (E7.A()) {
                        arrayList6.add(new qz1((int) E7.getLong(H39), E7.getLong(H38)));
                    }
                    return arrayList6;
                } finally {
                }
            case 26:
                return t45.a;
            case 27:
                hn3 hn3Var = (hn3) obj;
                hn3Var.getClass();
                vf2.a(hn3Var, 10.8f, 17.2f, 3.2f);
                return t45.a;
            case 28:
                ru3.x((hn3) obj, 13.25f, 17.0f, 13.25f, 4.2f);
                return t45.a;
            default:
                hn3 hn3Var2 = (hn3) obj;
                hn3Var2.getClass();
                vf2.d(hn3Var2, new float[]{12.5f, 3.4f, 19.5f, 5.4f, 19.5f, 9.4f, 12.5f, 7.4f}, 0.6f);
                return t45.a;
        }
    }
}
