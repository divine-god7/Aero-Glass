package defpackage;

import android.app.Activity;
import android.app.LocaleManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class xk {
    public static final List a = w70.R(new vk("en", "English"), new vk("pt", "Português (Brasil)"), new vk("es", "Español (Latinoamérica)"), new vk("in", "Bahasa Indonesia"), new vk("ar", "العربية"), new vk("tr", "Türkçe"), new vk("vi", "Tiếng Việt"), new vk("ru", "Русский"), new vk("de", "Deutsch"), new vk("fr", "Français"), new vk("ja", "日本語"));
    public static volatile k44 b;

    public static void a(la0 la0Var) {
        if (d()) {
            return;
        }
        Context baseContext = la0Var.getBaseContext();
        baseContext.getClass();
        String h = h(baseContext);
        if (h == null) {
            return;
        }
        Locale forLanguageTag = Locale.forLanguageTag(h);
        Configuration configuration = new Configuration();
        configuration.setLocales(new LocaleList(forLanguageTag));
        configuration.setLayoutDirection(forLanguageTag);
        la0Var.applyOverrideConfiguration(configuration);
    }

    public static String b(Context context) {
        context.getClass();
        if (!d()) {
            return h(context);
        }
        LocaleManager b2 = e3.b(context.getSystemService(e3.l()));
        LocaleList applicationLocales = b2 != null ? b2.getApplicationLocales() : null;
        if (applicationLocales == null || applicationLocales.isEmpty()) {
            return null;
        }
        return c(applicationLocales);
    }

    public static String c(LocaleList localeList) {
        String str;
        Object obj;
        Iterator it = b33.g0(0, localeList.size()).iterator();
        do {
            v82 v82Var = (v82) it;
            str = null;
            if (!v82Var.q) {
                break;
            }
            Locale locale = localeList.get(v82Var.nextInt());
            locale.getClass();
            String language = x92.j(locale.getLanguage(), "id") ? "in" : locale.getLanguage();
            Iterator it2 = a.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (((vk) obj).a.equals(language)) {
                    break;
                }
            }
            vk vkVar = (vk) obj;
            if (vkVar != null) {
                str = vkVar.a;
            }
        } while (str == null);
        return str;
    }

    public static boolean d() {
        return Build.VERSION.SDK_INT >= 33;
    }

    public static String e(Context context) {
        Object k24Var;
        LocaleList localeList;
        String c;
        context.getClass();
        if (d()) {
            try {
                LocaleManager b2 = e3.b(context.getSystemService(e3.l()));
                k24Var = b2 != null ? b2.getSystemLocales() : null;
            } catch (Throwable th) {
                k24Var = new k24(th);
            }
            if (k24Var instanceof k24) {
                k24Var = null;
            }
            localeList = (LocaleList) k24Var;
        } else {
            localeList = null;
        }
        if (localeList != null) {
            LocaleList localeList2 = localeList.isEmpty() ? null : localeList;
            if (localeList2 != null && (c = c(localeList2)) != null) {
                return c;
            }
        }
        LocaleList locales = Resources.getSystem().getConfiguration().getLocales();
        locales.getClass();
        String c2 = c(locales);
        return c2 == null ? "en" : c2;
    }

    public static void f(Activity activity, String str) {
        activity.getClass();
        if (str != null) {
            List list = a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((vk) it.next()).a.equals(str)) {
                    }
                }
            }
            k64.a("Not a language the launcher is in: ".concat(str));
            return;
        }
        if (!d()) {
            if (x92.j(h(activity), str)) {
                return;
            }
            g(activity, str);
            activity.recreate();
            return;
        }
        LocaleManager b2 = e3.b(activity.getSystemService(e3.l()));
        if (b2 == null) {
            return;
        }
        try {
            b2.setApplicationLocales(str == null ? LocaleList.getEmptyLocaleList() : LocaleList.forLanguageTags(str));
        } catch (IllegalStateException unused) {
        }
    }

    public static void g(Context context, String str) {
        b = new k44(str);
        SharedPreferences sharedPreferences = context.getSharedPreferences("app_language", 0);
        sharedPreferences.getClass();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.getClass();
        if (str == null) {
            edit.remove("tag");
        } else {
            edit.putString("tag", str);
        }
        edit.apply();
    }

    public static String h(Context context) {
        context.getClass();
        k44 k44Var = b;
        if (k44Var != null) {
            return (String) k44Var.o;
        }
        String str = null;
        String string = context.getSharedPreferences("app_language", 0).getString("tag", null);
        if (string != null) {
            List list = a;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((vk) it.next()).a.equals(string)) {
                        str = string;
                        break;
                    }
                }
            }
        }
        b = new k44(str);
        return str;
    }

    public static Context i(Context context) {
        return d() ? context : new wk(context);
    }
}
