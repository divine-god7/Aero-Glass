package com.aeroglass.launcher;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.BatteryManager;
import android.os.Bundle;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.TextClock;
import android.widget.Toast;
import android.widget.ViewFlipper;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public final class HomeActivity extends Activity {
    private static final int COLOR_TEXT = Color.rgb(239, 244, 255);
    private static final int COLOR_MUTED = Color.rgb(163, 178, 204);
    private static final int COLOR_ACCENT = Color.rgb(61, 218, 125);

    private LauncherAdapter gridAdapter;
    private LauncherAdapter libraryAdapter;
    private SwipeViewFlipper pages;
    private EditText librarySearch;
    private GridLayout libraryCategories;
    private GridView libraryAppGrid;
    private TextView libraryBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        configureSystemBars();
        setContentView(createContent());
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (gridAdapter != null) {
            List<LauncherEntry> apps = loadLaunchableApps();
            gridAdapter.replaceItems(apps);
            libraryAdapter.replaceItems(apps);
        }
    }

    private void configureSystemBars() {
        Window window = getWindow();
        window.setStatusBarColor(Color.TRANSPARENT);
        window.setNavigationBarColor(Color.TRANSPARENT);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.setNavigationBarContrastEnforced(false);
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            window.setDecorFitsSystemWindows(false);
        }
    }

    private View createContent() {
        FrameLayout root = new FrameLayout(this);
        root.addView(new MarbleWallpaperView(), new FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));

        pages = new SwipeViewFlipper();
        root.addView(pages, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        gridAdapter = new LauncherAdapter();
        libraryAdapter = new LauncherAdapter();
        List<LauncherEntry> apps = loadLaunchableApps();
        gridAdapter.replaceItems(apps);
        libraryAdapter.replaceItems(apps);
        pages.addView(createHomePage());
        pages.addView(createAppsPage());
        pages.addView(createLibraryPage());
        pages.addView(createWidgetEditorPage());
        applySystemInsets(root);
        return root;
    }

    private View createHomePage() {
        LinearLayout page = pageColumn();
        LinearLayout topRow = new LinearLayout(this);
        topRow.setOrientation(LinearLayout.HORIZONTAL);
        page.addView(topRow, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(180)));

        LinearLayout music = new LinearLayout(this);
        music.setOrientation(LinearLayout.VERTICAL);
        music.setGravity(Gravity.CENTER_VERTICAL);
        music.setPadding(dp(16), dp(14), dp(14), dp(14));
        music.setBackground(glassCard());
        topRow.addView(music, new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.MATCH_PARENT, 2.8f));
        TextView musicIcon = text("♪", 34, COLOR_TEXT, Typeface.NORMAL);
        musicIcon.setGravity(Gravity.CENTER);
        musicIcon.setBackground(rounded(Color.argb(95, 220, 234, 226), dp(18)));
        LinearLayout.LayoutParams musicIconParams = new LinearLayout.LayoutParams(dp(54), dp(54));
        music.addView(musicIcon, musicIconParams);
        TextView nowPlaying = text("Now Playing", 18, COLOR_TEXT, Typeface.BOLD);
        LinearLayout.LayoutParams nowPlayingParams = matchWrap();
        nowPlayingParams.topMargin = dp(10);
        music.addView(nowPlaying, nowPlayingParams);
        TextView musicHint = text("Tap to connect music", 13, COLOR_MUTED, Typeface.NORMAL);
        music.addView(musicHint, matchWrap());
        music.setOnLongClickListener(view -> {
            showPage(3);
            return true;
        });

        LinearLayout shortcuts = new LinearLayout(this);
        shortcuts.setOrientation(LinearLayout.VERTICAL);
        shortcuts.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams shortcutsParams = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.MATCH_PARENT, 1.2f);
        shortcutsParams.leftMargin = dp(12);
        topRow.addView(shortcuts, shortcutsParams);
        shortcuts.addView(createFolderShortcut("Liquid OS", false),
                new LinearLayout.LayoutParams(dp(76), 0, 1));
        shortcuts.addView(createFolderShortcut("Liquid OS 27", true),
                new LinearLayout.LayoutParams(dp(76), 0, 1));

        LinearLayout clockPanel = new LinearLayout(this);
        clockPanel.setOrientation(LinearLayout.VERTICAL);
        clockPanel.setGravity(Gravity.CENTER);
        clockPanel.setBackground(glassCard());
        LinearLayout.LayoutParams clockPanelParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(184));
        clockPanelParams.topMargin = dp(16);
        page.addView(clockPanel, clockPanelParams);
        TextClock clock = new TextClock(this);
        clock.setFormat12Hour("h:mm");
        clock.setFormat24Hour("H:mm");
        clock.setTextColor(Color.WHITE);
        clock.setTextSize(66);
        clock.setTypeface(Typeface.create("sans-serif-light", Typeface.NORMAL));
        clockPanel.addView(clock, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        TextClock date = new TextClock(this);
        date.setFormat12Hour("EEEE, MMMM d");
        date.setFormat24Hour("EEEE, MMMM d");
        date.setTextColor(Color.WHITE);
        date.setTextSize(17);
        date.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        clockPanel.addView(date, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        clockPanel.setOnLongClickListener(view -> {
            showPage(3);
            return true;
        });

        page.addView(new View(this), new LinearLayout.LayoutParams(1, 0, 1));
        page.addView(createSearchButton(), centeredButtonParams(dp(152), dp(44), dp(16)));
        page.addView(createDock(), new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(98)));
        return page;
    }

    private View createAppsPage() {
        LinearLayout page = pageColumn();
        LinearLayout widgets = new LinearLayout(this);
        widgets.setOrientation(LinearLayout.HORIZONTAL);
        LinearLayout.LayoutParams widgetsParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(182));
        widgetsParams.bottomMargin = dp(12);
        page.addView(widgets, widgetsParams);
        widgets.addView(createCalendarWidget(), new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.MATCH_PARENT, 1));
        LinearLayout battery = createBatteryWidget();
        LinearLayout.LayoutParams batteryParams = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.MATCH_PARENT, 1);
        batteryParams.leftMargin = dp(12);
        widgets.addView(battery, batteryParams);

        GridView appGrid = createAppGrid(gridAdapter);
        page.addView(appGrid, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1));
        page.addView(createSearchButton(), centeredButtonParams(dp(152), dp(42), dp(12)));
        page.addView(createDock(), new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(94)));
        return page;
    }

    private View createLibraryPage() {
        LinearLayout page = pageColumn();
        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        page.addView(header, new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, dp(44)));
        libraryBack = text("‹", 28, COLOR_TEXT, Typeface.NORMAL);
        libraryBack.setGravity(Gravity.CENTER);
        libraryBack.setVisibility(View.GONE);
        header.addView(libraryBack, new LinearLayout.LayoutParams(dp(42), dp(44)));
        header.addView(text("App Library", 24, COLOR_TEXT, Typeface.NORMAL),
            new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1));
        libraryBack.setOnClickListener(view -> showLibraryCategories());

        librarySearch = new EditText(this);
        librarySearch.setSingleLine(true);
        librarySearch.setTextSize(16);
        librarySearch.setTextColor(COLOR_TEXT);
        librarySearch.setHintTextColor(COLOR_MUTED);
        librarySearch.setHint("Search apps");
        librarySearch.setImeOptions(EditorInfo.IME_ACTION_SEARCH);
        librarySearch.setInputType(android.text.InputType.TYPE_CLASS_TEXT
                | android.text.InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);
        librarySearch.setPadding(dp(18), 0, dp(18), 0);
        librarySearch.setBackground(glassCard());
        LinearLayout.LayoutParams searchParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, dp(50));
        searchParams.topMargin = dp(8);
        page.addView(librarySearch, searchParams);

        FrameLayout content = new FrameLayout(this);
        LinearLayout.LayoutParams contentParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1);
        contentParams.topMargin = dp(14);
        page.addView(content, contentParams);
        ScrollView categoryScroll = new ScrollView(this);
        libraryCategories = new GridLayout(this);
        libraryCategories.setColumnCount(2);
        libraryCategories.setUseDefaultMargins(false);
        libraryCategories.setPadding(0, 0, 0, dp(8));
        String[] categories = {"Recently Added", "Liquid OS", "Productivity", "Social",
            "Games", "Music & Audio"};
        for (int index = 0; index < categories.length; index++) {
            GridLayout.LayoutParams categoryParams = new GridLayout.LayoutParams(
                GridLayout.spec(index / 2), GridLayout.spec(index % 2, 1, 1f));
            categoryParams.width = 0;
            categoryParams.height = dp(150);
            categoryParams.setMargins(0, 0, dp(10), dp(12));
            libraryCategories.addView(createLibraryFolder(categories[index]), categoryParams);
        }
        categoryScroll.addView(libraryCategories);
        content.addView(categoryScroll, new FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        libraryAppGrid = createAppGrid(libraryAdapter);
        libraryAppGrid.setVisibility(View.GONE);
        content.addView(libraryAppGrid, new FrameLayout.LayoutParams(
            FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        librarySearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length() > 0) {
                    showLibraryApps();
                } else if (libraryBack.getVisibility() == View.VISIBLE) {
                    libraryAdapter.replaceItems(loadLaunchableApps());
                }
                libraryAdapter.getFilter().filter(s);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
        page.addView(createDock(), new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(94)));
        return page;
    }

    private View createLibraryFolder(String category) {
        LinearLayout folder = widgetPanel();
        TextView label = text(category, 14, COLOR_TEXT, Typeface.BOLD);
        folder.addView(label, matchWrap());
        GridLayout icons = new GridLayout(this);
        icons.setColumnCount(2);
        LinearLayout.LayoutParams iconsParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, 0, 1);
        iconsParams.gravity = Gravity.CENTER;
        iconsParams.topMargin = dp(6);
        folder.addView(icons, iconsParams);
        List<LauncherEntry> matches = appsForCategory(category);
        for (int index = 0; index < Math.min(4, matches.size()); index++) {
            ImageView icon = new ImageView(this);
            icon.setImageDrawable(matches.get(index).info.loadIcon(getPackageManager()));
            GridLayout.LayoutParams iconParams = new GridLayout.LayoutParams();
            iconParams.width = dp(38);
            iconParams.height = dp(38);
            iconParams.setMargins(dp(3), dp(2), dp(3), dp(2));
            icons.addView(icon, iconParams);
        }
        folder.setOnClickListener(view -> {
            libraryAdapter.replaceItems(matches);
            librarySearch.setText("");
            librarySearch.setHint("Search " + category);
            showLibraryApps();
        });
        return folder;
    }

    private List<LauncherEntry> appsForCategory(String category) {
        List<LauncherEntry> apps = loadLaunchableApps();
        List<LauncherEntry> matches = new ArrayList<>();
        if ("Recently Added".equals(category)) {
            return apps.subList(0, Math.min(8, apps.size()));
        }
        for (LauncherEntry app : apps) {
            String label = app.label.toLowerCase(Locale.ROOT);
            String packageName = app.info.activityInfo.packageName.toLowerCase(Locale.ROOT);
            int appCategory = app.info.activityInfo.applicationInfo.category;
            boolean match;
            switch (category) {
                case "Games":
                    match = appCategory == android.content.pm.ApplicationInfo.CATEGORY_GAME
                            || label.contains("game");
                    break;
                case "Social":
                    match = appCategory == android.content.pm.ApplicationInfo.CATEGORY_SOCIAL
                            || hasWord(label, packageName, "social", "chat", "messag", "whatsapp", "instagram");
                    break;
                case "Music & Audio":
                    match = appCategory == android.content.pm.ApplicationInfo.CATEGORY_AUDIO
                            || hasWord(label, packageName, "music", "audio", "spotify", "sound");
                    break;
                case "Productivity":
                    match = appCategory == android.content.pm.ApplicationInfo.CATEGORY_PRODUCTIVITY
                            || hasWord(label, packageName, "mail", "calendar", "office", "docs", "drive");
                    break;
                default:
                    match = label.contains("liquid") || packageName.contains("siddastic");
                    break;
            }
            if (match) {
                matches.add(app);
            }
        }
        return matches;
    }

    private boolean hasWord(String label, String packageName, String... words) {
        for (String word : words) {
            if (label.contains(word) || packageName.contains(word)) {
                return true;
            }
        }
        return false;
    }

    private void showLibraryApps() {
        libraryCategories.setVisibility(View.GONE);
        libraryAppGrid.setVisibility(View.VISIBLE);
        libraryBack.setVisibility(View.VISIBLE);
    }

    private void showLibraryCategories() {
        librarySearch.setText("");
        librarySearch.setHint("Search apps");
        libraryAdapter.replaceItems(loadLaunchableApps());
        libraryCategories.setVisibility(View.VISIBLE);
        libraryAppGrid.setVisibility(View.GONE);
        libraryBack.setVisibility(View.GONE);
    }

    private View createWidgetEditorPage() {
        LinearLayout page = pageColumn();
        TextView title = text("Edit widgets", 24, COLOR_TEXT, Typeface.BOLD);
        page.addView(title, matchWrap());
        TextView hint = text("Touch and hold a widget to move it", 14, COLOR_MUTED, Typeface.NORMAL);
        LinearLayout.LayoutParams hintParams = matchWrap();
        hintParams.topMargin = dp(6);
        page.addView(hint, hintParams);

        LinearLayout previews = new LinearLayout(this);
        previews.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams previewsParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1);
        previewsParams.topMargin = dp(20);
        page.addView(previews, previewsParams);
        previews.addView(text("Now Playing", 18, COLOR_TEXT, Typeface.BOLD),
                widgetPreviewParams());
        previews.addView(text("8:11\nTuesday, December 8", 24, COLOR_TEXT, Typeface.BOLD),
                widgetPreviewParams());

        TextView addWidget = text("+  Add Widget", 16, COLOR_TEXT, Typeface.BOLD);
        addWidget.setGravity(Gravity.CENTER);
        addWidget.setBackground(glassCard());
        page.addView(addWidget, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(54)));
        addWidget.setOnClickListener(view -> new AlertDialog.Builder(this)
                .setTitle("Choose a widget")
                .setItems(new String[]{"Calendar", "Battery", "Now Playing"}, (dialog, which) -> {
                    String[] labels = {"Calendar", "Battery", "Now Playing"};
                    previews.addView(text(labels[which], 17, COLOR_TEXT, Typeface.BOLD),
                            widgetPreviewParams());
                })
                .show());
        TextView done = text("DONE", 13, COLOR_ACCENT, Typeface.BOLD);
        done.setGravity(Gravity.CENTER);
        done.setOnClickListener(view -> showPage(0));
        page.addView(done, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(48)));
        return page;
    }

    private LinearLayout createCalendarWidget() {
        LinearLayout panel = widgetPanel();
        Calendar calendar = Calendar.getInstance();
        TextView month = text(calendar.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.getDefault())
                .toUpperCase(Locale.getDefault()), 15, Color.rgb(255, 104, 96), Typeface.BOLD);
        panel.addView(month, matchWrap());

        GridLayout days = new GridLayout(this);
        days.setColumnCount(7);
        LinearLayout.LayoutParams daysParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1);
        daysParams.topMargin = dp(8);
        panel.addView(days, daysParams);
        String[] headings = {"S", "M", "T", "W", "T", "F", "S"};
        for (String heading : headings) {
            TextView day = text(heading, 10, COLOR_MUTED, Typeface.BOLD);
            day.setGravity(Gravity.CENTER);
            days.addView(day, calendarCellParams());
        }
        int firstDay = calendar.get(Calendar.DAY_OF_WEEK) - 1;
        int daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        for (int index = 0; index < 35; index++) {
            int date = index - firstDay + 1;
            TextView day = text(date > 0 && date <= daysInMonth ? String.valueOf(date) : "",
                    11, date == calendar.get(Calendar.DAY_OF_MONTH) ? Color.rgb(255, 104, 96) : COLOR_TEXT,
                    date == calendar.get(Calendar.DAY_OF_MONTH) ? Typeface.BOLD : Typeface.NORMAL);
            day.setGravity(Gravity.CENTER);
            days.addView(day, calendarCellParams());
        }
        return panel;
    }

    private LinearLayout createBatteryWidget() {
        LinearLayout panel = widgetPanel();
        panel.setGravity(Gravity.CENTER);
        BatteryManager battery = (BatteryManager) getSystemService(BATTERY_SERVICE);
        int level = battery == null ? 0 : battery.getIntProperty(BatteryManager.BATTERY_PROPERTY_CAPACITY);
        TextView percentage = text(level > 0 ? level + "%" : "--%", 34, COLOR_TEXT, Typeface.NORMAL);
        panel.addView(percentage, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
        TextView hint = text("Tap to show your devices", 13, COLOR_MUTED, Typeface.NORMAL);
        LinearLayout.LayoutParams hintParams = matchWrap();
        hintParams.topMargin = dp(22);
        panel.addView(hint, hintParams);
        return panel;
    }

    private GridView createAppGrid(LauncherAdapter adapter) {
        GridView grid = new GridView(this);
        grid.setNumColumns(4);
        grid.setHorizontalSpacing(dp(4));
        grid.setVerticalSpacing(dp(12));
        grid.setStretchMode(GridView.STRETCH_COLUMN_WIDTH);
        grid.setSelector(android.R.color.transparent);
        grid.setVerticalScrollBarEnabled(false);
        grid.setAdapter(adapter);
        grid.setOnItemClickListener((parent, view, position, id) -> launchApp(adapter.getItem(position)));
        return grid;
    }

    private View createSearchButton() {
        LinearLayout search = new LinearLayout(this);
        search.setGravity(Gravity.CENTER);
        search.setOrientation(LinearLayout.HORIZONTAL);
        search.setPadding(dp(18), 0, dp(18), 0);
        search.setBackground(glassCard());
        ImageView icon = new ImageView(this);
        icon.setImageResource(android.R.drawable.ic_menu_search);
        icon.setColorFilter(Color.WHITE);
        LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(dp(20), dp(20));
        iconParams.rightMargin = dp(8);
        search.addView(icon, iconParams);
        search.addView(text("Search", 15, COLOR_TEXT, Typeface.BOLD),
                new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT));
        search.setClickable(true);
        search.setFocusable(true);
        search.setOnClickListener(view -> showPage(2));
        return search;
    }

    private View createDock() {
        LinearLayout dock = new LinearLayout(this);
        dock.setGravity(Gravity.CENTER);
        dock.setPadding(dp(10), dp(10), dp(10), dp(10));
        dock.setBackground(glassCard());
        List<LauncherEntry> entries = preferredDockEntries();
        for (LauncherEntry entry : entries) {
            ImageView icon = new ImageView(this);
            icon.setImageDrawable(entry.info.loadIcon(getPackageManager()));
            icon.setContentDescription(entry.label);
            icon.setScaleType(ImageView.ScaleType.FIT_CENTER);
            icon.setPadding(dp(5), dp(5), dp(5), dp(5));
            icon.setClickable(true);
            icon.setFocusable(true);
            icon.setOnClickListener(view -> launchApp(entry));
            LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(0,
                    LinearLayout.LayoutParams.MATCH_PARENT, 1);
            iconParams.setMargins(dp(5), 0, dp(5), 0);
            dock.addView(icon, iconParams);
        }
        return dock;
    }

    private List<LauncherEntry> preferredDockEntries() {
        List<LauncherEntry> apps = loadLaunchableApps();
        List<LauncherEntry> dock = new ArrayList<>();
        String[] preferred = {"contacts", "whatsapp", "chrome", "camera"};
        for (String keyword : preferred) {
            for (LauncherEntry app : apps) {
                String packageName = app.info.activityInfo.packageName.toLowerCase(Locale.ROOT);
                String label = app.label.toLowerCase(Locale.ROOT);
                if ((packageName.contains(keyword) || label.contains(keyword)) && !dock.contains(app)) {
                    dock.add(app);
                    break;
                }
            }
        }
        for (LauncherEntry app : apps) {
            if (dock.size() == 4) {
                break;
            }
            if (!dock.contains(app)) {
                dock.add(app);
            }
        }
        return dock;
    }

    private View createFolderShortcut(String label, boolean number) {
        LinearLayout shortcut = new LinearLayout(this);
        shortcut.setOrientation(LinearLayout.VERTICAL);
        shortcut.setGravity(Gravity.CENTER);
        TextView icon = text(number ? "27" : "✦", number ? 32 : 20,
                Color.WHITE, Typeface.BOLD);
        icon.setGravity(Gravity.CENTER);
        icon.setBackground(rounded(Color.argb(145, 30, 42, 43), dp(22)));
        shortcut.addView(icon, new LinearLayout.LayoutParams(dp(58), dp(58)));
        TextView title = text(label, 11, COLOR_TEXT, Typeface.NORMAL);
        title.setGravity(Gravity.CENTER);
        title.setSingleLine(true);
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        titleParams.topMargin = dp(5);
        shortcut.addView(title, titleParams);
        shortcut.setOnClickListener(view -> showPage(2));
        return shortcut;
    }

    private LinearLayout widgetPanel() {
        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(dp(14), dp(12), dp(14), dp(10));
        panel.setBackground(glassCard());
        return panel;
    }

    private LinearLayout pageColumn() {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        return page;
    }

    private LinearLayout.LayoutParams centeredButtonParams(int width, int height, int bottomMargin) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(width, height);
        params.gravity = Gravity.CENTER_HORIZONTAL;
        params.bottomMargin = bottomMargin;
        return params;
    }

    private LinearLayout.LayoutParams widgetPreviewParams() {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(130));
        params.bottomMargin = dp(14);
        return params;
    }

    private GridLayout.LayoutParams calendarCellParams() {
        GridLayout.LayoutParams params = new GridLayout.LayoutParams();
        params.width = 0;
        params.height = dp(18);
        params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
        return params;
    }

    private void showPage(int page) {
        if (pages != null && page >= 0 && page < pages.getChildCount()) {
            pages.setDisplayedChild(page);
        }
    }

    private void applySystemInsets(View root) {
        root.setOnApplyWindowInsetsListener((view, insets) -> {
            int top;
            int bottom;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                android.graphics.Insets bars = insets.getInsets(WindowInsets.Type.systemBars());
                top = bars.top;
                bottom = bars.bottom;
            } else {
                top = insets.getSystemWindowInsetTop();
                bottom = insets.getSystemWindowInsetBottom();
            }
            pages.setPadding(dp(18), dp(8) + top, dp(18), dp(10) + bottom);
            return insets;
        });
    }

    private void openHomeSettings() {
        try {
            startActivity(new Intent(Settings.ACTION_HOME_SETTINGS));
        } catch (ActivityNotFoundException exception) {
            Toast.makeText(this, "Open Home app settings to choose Aero Glass", Toast.LENGTH_LONG).show();
        }
    }

    private List<LauncherEntry> loadLaunchableApps() {
        Intent query = new Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER);
        PackageManager packageManager = getPackageManager();
        List<ResolveInfo> resolved = packageManager.queryIntentActivities(query, 0);
        List<LauncherEntry> apps = new ArrayList<>(resolved.size());
        for (ResolveInfo info : resolved) {
            CharSequence appLabel = info.loadLabel(packageManager);
            String label = appLabel == null ? info.activityInfo.packageName : appLabel.toString();
            apps.add(new LauncherEntry(label, info));
        }
        Collator collator = Collator.getInstance(Locale.getDefault());
        apps.sort((first, second) -> collator.compare(first.label, second.label));
        return apps;
    }

    private void launchApp(LauncherEntry entry) {
        if (getPackageName().equals(entry.info.activityInfo.packageName)) {
            showPage(0);
            return;
        }
        Intent launch = new Intent(Intent.ACTION_MAIN)
                .addCategory(Intent.CATEGORY_LAUNCHER)
                .setClassName(entry.info.activityInfo.packageName, entry.info.activityInfo.name)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        try {
            startActivity(launch);
        } catch (ActivityNotFoundException exception) {
            Toast.makeText(this, "This app is no longer available", Toast.LENGTH_SHORT).show();
            List<LauncherEntry> apps = loadLaunchableApps();
            gridAdapter.replaceItems(apps);
            libraryAdapter.replaceItems(apps);
        }
    }

    private GradientDrawable glassCard() {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(Color.argb(112, 7, 18, 19));
        drawable.setCornerRadius(dp(24));
        drawable.setStroke(dp(1), Color.argb(115, 226, 244, 232));
        return drawable;
    }

    private final class MarbleWallpaperView extends View {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

        MarbleWallpaperView() {
            super(HomeActivity.this);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float width = getWidth();
            float height = getHeight();
            paint.setShader(new LinearGradient(0, 0, width, height,
                    new int[]{Color.rgb(2, 8, 10), Color.rgb(3, 35, 29), Color.rgb(1, 8, 9)},
                    null, Shader.TileMode.CLAMP));
            canvas.drawRect(0, 0, width, height, paint);

            Path greenRibbon = new Path();
            greenRibbon.moveTo(-width * 0.1f, height * 0.14f);
            greenRibbon.cubicTo(width * 0.18f, height * 0.18f,
                    width * 0.32f, height * 0.07f, width * 0.54f, height * 0.22f);
            greenRibbon.cubicTo(width * 0.79f, height * 0.39f,
                    width * 0.78f, height * 0.53f, width * 1.1f, height * 0.50f);
            greenRibbon.lineTo(width * 1.1f, height * 0.73f);
            greenRibbon.cubicTo(width * 0.68f, height * 0.75f,
                    width * 0.76f, height * 0.49f, width * 0.43f, height * 0.42f);
            greenRibbon.cubicTo(width * 0.17f, height * 0.35f,
                    width * 0.11f, height * 0.53f, -width * 0.1f, height * 0.44f);
            greenRibbon.close();
            paint.setShader(new LinearGradient(0, height * 0.1f, width, height * 0.7f,
                    new int[]{Color.rgb(2, 30, 25), Color.rgb(4, 88, 65), Color.rgb(0, 18, 18)},
                    null, Shader.TileMode.CLAMP));
            canvas.drawPath(greenRibbon, paint);

            Path goldRibbon = new Path();
            goldRibbon.moveTo(-width * 0.08f, height * 0.58f);
            goldRibbon.cubicTo(width * 0.2f, height * 0.45f,
                    width * 0.32f, height * 0.69f, width * 0.58f, height * 0.66f);
            goldRibbon.cubicTo(width * 0.78f, height * 0.62f,
                    width * 0.88f, height * 0.83f, width * 1.08f, height * 0.72f);
            goldRibbon.lineTo(width * 1.08f, height * 0.93f);
            goldRibbon.cubicTo(width * 0.82f, height * 1.02f,
                    width * 0.72f, height * 0.78f, width * 0.46f, height * 0.84f);
            goldRibbon.cubicTo(width * 0.18f, height * 0.91f,
                    width * 0.1f, height * 0.72f, -width * 0.08f, height * 0.79f);
            goldRibbon.close();
            paint.setShader(new LinearGradient(0, height * 0.56f, width, height * 0.92f,
                    new int[]{Color.rgb(7, 57, 41), Color.rgb(115, 91, 29), Color.rgb(4, 49, 37)},
                    null, Shader.TileMode.CLAMP));
            canvas.drawPath(goldRibbon, paint);

            paint.setShader(null);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeCap(Paint.Cap.ROUND);
            int[] veinColors = {
                    Color.argb(155, 25, 117, 78), Color.argb(165, 188, 148, 55),
                    Color.argb(135, 14, 88, 67), Color.argb(150, 203, 174, 87)
            };
            for (int index = 0; index < 18; index++) {
                float y = height * (0.08f + index * 0.052f);
                Path vein = new Path();
                vein.moveTo(-width * 0.08f, y);
                vein.cubicTo(width * 0.22f, y + height * 0.13f,
                        width * 0.5f, y - height * 0.09f, width * 1.08f,
                        y + height * 0.05f);
                paint.setColor(veinColors[index % veinColors.length]);
                paint.setStrokeWidth(dp(index % 5 == 0 ? 2 : 1));
                canvas.drawPath(vein, paint);
            }
            paint.setStyle(Paint.Style.FILL);
            paint.setShader(null);
        }
    }

    private final class SwipeViewFlipper extends ViewFlipper {
        private float startX;
        private float startY;

        SwipeViewFlipper() {
            super(HomeActivity.this);
            setClipToPadding(false);
        }

        @Override
        public boolean onInterceptTouchEvent(MotionEvent event) {
            if (event.getAction() == MotionEvent.ACTION_DOWN) {
                startX = event.getX();
                startY = event.getY();
            } else if (event.getAction() == MotionEvent.ACTION_MOVE) {
                float deltaX = event.getX() - startX;
                float deltaY = event.getY() - startY;
                if (Math.abs(deltaX) > dp(42) && Math.abs(deltaX) > Math.abs(deltaY)) {
                    return true;
                }
            }
            return super.onInterceptTouchEvent(event);
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            if (event.getAction() == MotionEvent.ACTION_UP) {
                float deltaX = event.getX() - startX;
                if (Math.abs(deltaX) > dp(42)) {
                    int next = getDisplayedChild() + (deltaX < 0 ? 1 : -1);
                    showPage(Math.max(0, Math.min(next, getChildCount() - 1)));
                }
                return true;
            }
            return true;
        }
    }

    private TextView text(String value, int sizeSp, int color, int style) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(sizeSp);
        view.setTextColor(color);
        view.setTypeface(Typeface.DEFAULT, style);
        return view;
    }

    private GradientDrawable rounded(int color, int radiusDp) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radiusDp));
        return drawable;
    }

    private LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private static final class LauncherEntry {
        final String label;
        final ResolveInfo info;

        LauncherEntry(String label, ResolveInfo info) {
            this.label = label;
            this.info = info;
        }
    }

    private final class LauncherAdapter extends BaseAdapter implements android.widget.Filterable {
        private final List<LauncherEntry> allItems = new ArrayList<>();
        private final List<LauncherEntry> visibleItems = new ArrayList<>();
        private Runnable onDataChanged;
        private android.widget.Filter filter;

        void setOnDataChanged(Runnable callback) {
            onDataChanged = callback;
        }

        void replaceItems(List<LauncherEntry> items) {
            allItems.clear();
            allItems.addAll(items);
            visibleItems.clear();
            visibleItems.addAll(items);
            notifyDataSetChanged();
            notifyChanged();
        }

        private void notifyChanged() {
            if (onDataChanged != null) {
                onDataChanged.run();
            }
        }

        @Override
        public int getCount() {
            return visibleItems.size();
        }

        @Override
        public LauncherEntry getItem(int position) {
            return visibleItems.get(position);
        }

        @Override
        public long getItemId(int position) {
            return getItem(position).info.activityInfo.name.hashCode();
        }

        @Override
        public boolean hasStableIds() {
            return true;
        }

        @Override
        public View getView(int position, View convertView, android.view.ViewGroup parent) {
            LinearLayout cell;
            ImageView icon;
            TextView label;
            if (convertView instanceof LinearLayout && ((LinearLayout) convertView).getChildCount() == 2) {
                cell = (LinearLayout) convertView;
                icon = (ImageView) cell.getChildAt(0);
                label = (TextView) cell.getChildAt(1);
            } else {
                cell = new LinearLayout(HomeActivity.this);
                cell.setGravity(Gravity.CENTER_HORIZONTAL);
                cell.setOrientation(LinearLayout.VERTICAL);
                cell.setPadding(dp(2), dp(2), dp(2), dp(2));
                cell.setMinimumHeight(dp(92));

                icon = new ImageView(HomeActivity.this);
                icon.setScaleType(ImageView.ScaleType.FIT_CENTER);
                cell.addView(icon, new LinearLayout.LayoutParams(dp(58), dp(58)));

                label = text("", 11, COLOR_TEXT, Typeface.NORMAL);
                label.setGravity(Gravity.CENTER);
                label.setMaxLines(1);
                label.setEllipsize(android.text.TextUtils.TruncateAt.END);
                LinearLayout.LayoutParams labelParams = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, dp(26));
                labelParams.topMargin = dp(4);
                cell.addView(label, labelParams);
            }
            LauncherEntry entry = getItem(position);
            label.setText(entry.label);
            icon.setImageDrawable(entry.info.loadIcon(getPackageManager()));
            icon.setContentDescription(entry.label);
            return cell;
        }

        @Override
        public android.widget.Filter getFilter() {
            if (filter == null) {
                filter = new android.widget.Filter() {
                    @Override
                    protected FilterResults performFiltering(CharSequence constraint) {
                        String query = constraint == null
                                ? "" : constraint.toString().trim().toLowerCase(Locale.getDefault());
                        List<LauncherEntry> matches = new ArrayList<>();
                        for (LauncherEntry item : allItems) {
                            if (item.label.toLowerCase(Locale.getDefault()).contains(query)) {
                                matches.add(item);
                            }
                        }
                        FilterResults results = new FilterResults();
                        results.values = matches;
                        results.count = matches.size();
                        return results;
                    }

                    @Override
                    @SuppressWarnings("unchecked")
                    protected void publishResults(CharSequence constraint, FilterResults results) {
                        visibleItems.clear();
                        visibleItems.addAll((List<LauncherEntry>) results.values);
                        notifyDataSetChanged();
                        notifyChanged();
                    }
                };
            }
            return filter;
        }
    }
}
