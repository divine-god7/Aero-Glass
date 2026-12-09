package defpackage;

import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class g44 {
    public final int a;
    public final String b;
    public final String c;

    public g44(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    public void a(b54 b54Var) {
        b54Var.getClass();
        or4.s(b54Var, "CREATE TABLE IF NOT EXISTS `apps` (`packageName` TEXT NOT NULL, `activityName` TEXT NOT NULL, `profileId` INTEGER NOT NULL, `label` TEXT NOT NULL, `state` TEXT NOT NULL, `loadingProgress` REAL NOT NULL, `lastUpdated` INTEGER NOT NULL, `category` TEXT, `installed` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`packageName`, `activityName`, `profileId`))");
        or4.s(b54Var, "CREATE TABLE IF NOT EXISTS `profiles` (`id` INTEGER NOT NULL, `kind` TEXT NOT NULL, `isAvailable` INTEGER NOT NULL, `isEntryHidden` INTEGER NOT NULL, `position` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        or4.s(b54Var, "CREATE TABLE IF NOT EXISTS `home_pages` (`id` INTEGER NOT NULL, `position` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        or4.s(b54Var, "CREATE TABLE IF NOT EXISTS `home_items` (`id` INTEGER NOT NULL, `container` TEXT NOT NULL, `containerId` INTEGER NOT NULL, `position` INTEGER NOT NULL, `type` TEXT NOT NULL, `packageName` TEXT, `activityName` TEXT, `profileId` INTEGER, `shortcutId` TEXT, `title` TEXT, `spanColumns` INTEGER NOT NULL, `spanRows` INTEGER NOT NULL, `appWidgetId` INTEGER, `widgetConfig` TEXT, `depth` TEXT, `cellColumn` INTEGER, `cellRow` INTEGER, PRIMARY KEY(`id`))");
        or4.s(b54Var, "CREATE INDEX IF NOT EXISTS `index_home_items_container_containerId_position` ON `home_items` (`container`, `containerId`, `position`)");
        or4.s(b54Var, "CREATE TABLE IF NOT EXISTS `launches` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `key` TEXT NOT NULL, `time` INTEGER NOT NULL)");
        or4.s(b54Var, "CREATE INDEX IF NOT EXISTS `index_launches_key` ON `launches` (`key`)");
        or4.s(b54Var, "CREATE INDEX IF NOT EXISTS `index_launches_time` ON `launches` (`time`)");
        or4.s(b54Var, "CREATE TABLE IF NOT EXISTS `app_overrides` (`packageName` TEXT NOT NULL, `activityName` TEXT NOT NULL, `profileId` INTEGER NOT NULL, `label` TEXT, `hidden` INTEGER NOT NULL, `icon` TEXT, PRIMARY KEY(`packageName`, `activityName`, `profileId`))");
        or4.s(b54Var, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        or4.s(b54Var, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '6ba213f0b12e9bbe5c511a2e26d7e6ef')");
    }

    public void b(b54 b54Var) {
        b54Var.getClass();
        or4.s(b54Var, "DROP TABLE IF EXISTS `apps`");
        or4.s(b54Var, "DROP TABLE IF EXISTS `profiles`");
        or4.s(b54Var, "DROP TABLE IF EXISTS `home_pages`");
        or4.s(b54Var, "DROP TABLE IF EXISTS `home_items`");
        or4.s(b54Var, "DROP TABLE IF EXISTS `launches`");
        or4.s(b54Var, "DROP TABLE IF EXISTS `app_overrides`");
    }

    public void c(b54 b54Var) {
        b54Var.getClass();
    }

    public void d(b54 b54Var) {
        b54Var.getClass();
        throw new IllegalStateException("NOP delegate should never be called");
    }

    public void e(b54 b54Var) {
        b54Var.getClass();
    }

    public void f(b54 b54Var) {
        b54Var.getClass();
        rt6.a(b54Var);
    }

    public d4 g(b54 b54Var) {
        b54Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("packageName", new pr4("packageName", "TEXT", true, 1, null, 1));
        linkedHashMap.put("activityName", new pr4("activityName", "TEXT", true, 2, null, 1));
        linkedHashMap.put("profileId", new pr4("profileId", "INTEGER", true, 3, null, 1));
        linkedHashMap.put("label", new pr4("label", "TEXT", true, 0, null, 1));
        linkedHashMap.put("state", new pr4("state", "TEXT", true, 0, null, 1));
        linkedHashMap.put("loadingProgress", new pr4("loadingProgress", "REAL", true, 0, null, 1));
        linkedHashMap.put("lastUpdated", new pr4("lastUpdated", "INTEGER", true, 0, null, 1));
        linkedHashMap.put("category", new pr4("category", "TEXT", false, 0, null, 1));
        linkedHashMap.put("installed", new pr4("installed", "INTEGER", true, 0, "0", 1));
        sr4 sr4Var = new sr4("apps", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
        sr4 a = rg6.a(b54Var, "apps");
        if (!sr4Var.equals(a)) {
            return new d4(false, "apps(com.siddastic.launcher.core.database.AppEntity).\n Expected:\n" + sr4Var + "\n Found:\n" + a);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("id", new pr4("id", "INTEGER", true, 1, null, 1));
        linkedHashMap2.put("kind", new pr4("kind", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("isAvailable", new pr4("isAvailable", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("isEntryHidden", new pr4("isEntryHidden", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("position", new pr4("position", "INTEGER", true, 0, null, 1));
        sr4 sr4Var2 = new sr4("profiles", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
        sr4 a2 = rg6.a(b54Var, "profiles");
        if (!sr4Var2.equals(a2)) {
            return new d4(false, "profiles(com.siddastic.launcher.core.database.ProfileEntity).\n Expected:\n" + sr4Var2 + "\n Found:\n" + a2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("id", new pr4("id", "INTEGER", true, 1, null, 1));
        linkedHashMap3.put("position", new pr4("position", "INTEGER", true, 0, null, 1));
        sr4 sr4Var3 = new sr4("home_pages", linkedHashMap3, new LinkedHashSet(), new LinkedHashSet());
        sr4 a3 = rg6.a(b54Var, "home_pages");
        if (!sr4Var3.equals(a3)) {
            return new d4(false, "home_pages(com.siddastic.launcher.core.database.HomePageEntity).\n Expected:\n" + sr4Var3 + "\n Found:\n" + a3);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("id", new pr4("id", "INTEGER", true, 1, null, 1));
        linkedHashMap4.put("container", new pr4("container", "TEXT", true, 0, null, 1));
        linkedHashMap4.put("containerId", new pr4("containerId", "INTEGER", true, 0, null, 1));
        linkedHashMap4.put("position", new pr4("position", "INTEGER", true, 0, null, 1));
        linkedHashMap4.put("type", new pr4("type", "TEXT", true, 0, null, 1));
        linkedHashMap4.put("packageName", new pr4("packageName", "TEXT", false, 0, null, 1));
        linkedHashMap4.put("activityName", new pr4("activityName", "TEXT", false, 0, null, 1));
        linkedHashMap4.put("profileId", new pr4("profileId", "INTEGER", false, 0, null, 1));
        linkedHashMap4.put("shortcutId", new pr4("shortcutId", "TEXT", false, 0, null, 1));
        linkedHashMap4.put("title", new pr4("title", "TEXT", false, 0, null, 1));
        linkedHashMap4.put("spanColumns", new pr4("spanColumns", "INTEGER", true, 0, null, 1));
        linkedHashMap4.put("spanRows", new pr4("spanRows", "INTEGER", true, 0, null, 1));
        linkedHashMap4.put("appWidgetId", new pr4("appWidgetId", "INTEGER", false, 0, null, 1));
        linkedHashMap4.put("widgetConfig", new pr4("widgetConfig", "TEXT", false, 0, null, 1));
        linkedHashMap4.put("depth", new pr4("depth", "TEXT", false, 0, null, 1));
        linkedHashMap4.put("cellColumn", new pr4("cellColumn", "INTEGER", false, 0, null, 1));
        linkedHashMap4.put("cellRow", new pr4("cellRow", "INTEGER", false, 0, null, 1));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new rr4("index_home_items_container_containerId_position", false, w70.R("container", "containerId", "position"), w70.R("ASC", "ASC", "ASC")));
        sr4 sr4Var4 = new sr4("home_items", linkedHashMap4, linkedHashSet, linkedHashSet2);
        sr4 a4 = rg6.a(b54Var, "home_items");
        if (!sr4Var4.equals(a4)) {
            return new d4(false, "home_items(com.siddastic.launcher.core.database.HomeItemEntity).\n Expected:\n" + sr4Var4 + "\n Found:\n" + a4);
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("id", new pr4("id", "INTEGER", true, 1, null, 1));
        linkedHashMap5.put("key", new pr4("key", "TEXT", true, 0, null, 1));
        linkedHashMap5.put("time", new pr4("time", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new rr4("index_launches_key", false, w70.Q("key"), w70.Q("ASC")));
        linkedHashSet4.add(new rr4("index_launches_time", false, w70.Q("time"), w70.Q("ASC")));
        sr4 sr4Var5 = new sr4("launches", linkedHashMap5, linkedHashSet3, linkedHashSet4);
        sr4 a5 = rg6.a(b54Var, "launches");
        if (!sr4Var5.equals(a5)) {
            return new d4(false, "launches(com.siddastic.launcher.core.database.LaunchEntity).\n Expected:\n" + sr4Var5 + "\n Found:\n" + a5);
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put("packageName", new pr4("packageName", "TEXT", true, 1, null, 1));
        linkedHashMap6.put("activityName", new pr4("activityName", "TEXT", true, 2, null, 1));
        linkedHashMap6.put("profileId", new pr4("profileId", "INTEGER", true, 3, null, 1));
        linkedHashMap6.put("label", new pr4("label", "TEXT", false, 0, null, 1));
        linkedHashMap6.put("hidden", new pr4("hidden", "INTEGER", true, 0, null, 1));
        linkedHashMap6.put("icon", new pr4("icon", "TEXT", false, 0, null, 1));
        sr4 sr4Var6 = new sr4("app_overrides", linkedHashMap6, new LinkedHashSet(), new LinkedHashSet());
        sr4 a6 = rg6.a(b54Var, "app_overrides");
        if (sr4Var6.equals(a6)) {
            return new d4(true, null);
        }
        return new d4(false, "app_overrides(com.siddastic.launcher.core.database.AppOverrideEntity).\n Expected:\n" + sr4Var6 + "\n Found:\n" + a6);
    }
}
