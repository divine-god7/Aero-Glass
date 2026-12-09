package defpackage;

import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class w8 extends ah1 implements bg1 {
    public final /* synthetic */ byte v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(x8 x8Var) {
        super(1, x8Var, x8.class, "load", "load(Ljava/lang/String;)Lcom/siddastic/launcher/core/data/icons/IconPack;", 0);
        this.v = (byte) 0;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        dm3 dm3Var;
        Object value;
        byte b = this.v;
        ne0 ne0Var = null;
        t45 t45Var = t45.a;
        Object obj2 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                String str = (String) obj;
                str.getClass();
                x8 x8Var = (x8) obj2;
                x8Var.getClass();
                try {
                    Resources resourcesForApplication = x8Var.a.getPackageManager().getResourcesForApplication(str);
                    resourcesForApplication.getClass();
                    try {
                        int identifier = resourcesForApplication.getIdentifier("appfilter", "xml", str);
                        if (identifier != 0) {
                            XmlResourceParser xml = resourcesForApplication.getXml(identifier);
                            try {
                                dm3Var = ck.a(xml);
                                b33.u(xml, null);
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    b33.u(xml, th);
                                    throw th2;
                                }
                            }
                        } else {
                            InputStream open = resourcesForApplication.getAssets().open("appfilter.xml");
                            try {
                                iz3 iz3Var = ck.a;
                                XmlPullParser newPullParser = Xml.newPullParser();
                                newPullParser.setInput(open, null);
                                dm3Var = ck.a(newPullParser);
                                kp0.w(open, null);
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } catch (Throwable th4) {
                                    kp0.w(open, th3);
                                    throw th4;
                                }
                            }
                        }
                    } catch (IOException | XmlPullParserException unused) {
                        dm3Var = null;
                    }
                    if (dm3Var == null) {
                        return null;
                    }
                    return new t32(str, (Map) dm3Var.o, (List) dm3Var.p, new kk3(resourcesForApplication, str, x8Var));
                } catch (PackageManager.NameNotFoundException unused2) {
                    return null;
                }
            case 1:
                ((ca) obj2).d((b40) obj);
                return t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                String str2 = (String) obj;
                str2.getClass();
                fn fnVar = (fn) obj2;
                fnVar.getClass();
                kn4 kn4Var = fnVar.h;
                kn4Var.getClass();
                kn4Var.k(null, str2);
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                bk bkVar = (bk) obj;
                bkVar.getClass();
                fn fnVar2 = (fn) obj2;
                fnVar2.getClass();
                kp0.M(x92.D(fnVar2), null, new n((Object) fnVar2, (Object) bkVar, ne0Var, (byte) 5), 3);
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                double doubleValue = ((Number) obj).doubleValue();
                ((y20) obj2).getClass();
                if (doubleValue >= 0.0d) {
                    return Double.valueOf(Math.sqrt(doubleValue));
                }
                kp.q("The root of a negative number");
                return null;
            case 5:
                double doubleValue2 = ((Number) obj).doubleValue();
                ((y20) obj2).getClass();
                if (doubleValue2 >= 0.0d) {
                    return Double.valueOf(Math.sqrt(doubleValue2));
                }
                kp.q("The root of a negative number");
                return null;
            case 6:
                float floatValue = ((Number) obj).floatValue();
                dc dcVar = ((qg0) obj2).b;
                dcVar.getClass();
                float x = b33.x(floatValue, 0.0f, 1.0f);
                kn4 kn4Var2 = dcVar.h;
                do {
                    value = kn4Var2.getValue();
                } while (!kn4Var2.i(value, tg0.a((tg0) value, 0.0f, x, 4091)));
                if (dcVar.m.getAndSet(Float.valueOf(x)) == null) {
                    dcVar.a().post(new xb(dcVar, (byte) 2));
                }
                return t45Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((rd4) obj2).s(((Boolean) obj).booleanValue());
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ((rd4) obj2).Q(((Boolean) obj).booleanValue());
                return t45Var;
            case 9:
                ((rd4) obj2).v(((Boolean) obj).booleanValue());
                return t45Var;
            case 10:
                ((rd4) obj2).f(((Boolean) obj).booleanValue());
                return t45Var;
            case 11:
                ((rd4) obj2).F(((Boolean) obj).booleanValue());
                return t45Var;
            case w17.c /* 12 */:
                ((rd4) obj2).K(((Boolean) obj).booleanValue());
                return t45Var;
            case 13:
                ((rd4) obj2).E(((Boolean) obj).booleanValue());
                return t45Var;
            case 14:
                ((rd4) obj2).O(((Boolean) obj).booleanValue());
                return t45Var;
            case ho4.e /* 15 */:
                yy1 yy1Var = (yy1) obj;
                yy1Var.getClass();
                ((rd4) obj2).r(yy1Var);
                return t45Var;
            case 16:
                yy1 yy1Var2 = (yy1) obj;
                yy1Var2.getClass();
                ((rd4) obj2).i(yy1Var2);
                return t45Var;
            case 17:
                yy1 yy1Var3 = (yy1) obj;
                yy1Var3.getClass();
                ((rd4) obj2).R(yy1Var3);
                return t45Var;
            case 18:
                yy1 yy1Var4 = (yy1) obj;
                yy1Var4.getClass();
                ((rd4) obj2).h(yy1Var4);
                return t45Var;
            case 19:
                ((rd4) obj2).t(((Number) obj).floatValue());
                return t45Var;
            case 20:
                ((rd4) obj2).G(((Boolean) obj).booleanValue());
                return t45Var;
            case 21:
                ((rd4) obj2).I(((Boolean) obj).booleanValue());
                return t45Var;
            case 22:
                ((rd4) obj2).j(((Boolean) obj).booleanValue());
                return t45Var;
            case 23:
                ((rd4) obj2).N(((Boolean) obj).booleanValue());
                return t45Var;
            case 24:
                ((rd4) obj2).g(((Boolean) obj).booleanValue());
                return t45Var;
            case 25:
                ((rd4) obj2).z(((Boolean) obj).booleanValue());
                return t45Var;
            case 26:
                ((rd4) obj2).P(((Boolean) obj).booleanValue());
                return t45Var;
            case 27:
                ((rd4) obj2).e(((Boolean) obj).booleanValue());
                return t45Var;
            case 28:
                ((rd4) obj2).J(((Boolean) obj).booleanValue());
                return t45Var;
            default:
                ((rd4) obj2).S(((Boolean) obj).booleanValue());
                return t45Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w8(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.v = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(ca caVar) {
        super(1, caVar, ca.class, "paint", "paint(Landroidx/compose/ui/graphics/Canvas;)V", 0);
        this.v = (byte) 1;
    }
}
