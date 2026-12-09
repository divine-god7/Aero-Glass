package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.LocaleList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class wk extends ContextWrapper {
    public ki0 a;

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Resources resources = super.getResources();
        List list = xk.a;
        Context baseContext = getBaseContext();
        baseContext.getClass();
        String h = xk.h(baseContext);
        if (h == null) {
            resources.getClass();
            return resources;
        }
        synchronized (this) {
            ki0 ki0Var = this.a;
            if (ki0Var != null && ((String) ki0Var.q).equals(h) && ((Configuration) ki0Var.p).equals((Object) resources.getConfiguration())) {
                return (Resources) ki0Var.r;
            }
            Locale forLanguageTag = Locale.forLanguageTag(h);
            Configuration configuration = new Configuration();
            configuration.setLocales(new LocaleList(forLanguageTag));
            configuration.setLayoutDirection(forLanguageTag);
            Resources resources2 = createConfigurationContext(configuration).getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            resources2.getClass();
            this.a = new ki0(h, configuration2, resources2);
            return resources2;
        }
    }
}
