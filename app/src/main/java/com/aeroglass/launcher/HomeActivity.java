package com.aeroglass.launcher;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.inputmethod.EditorInfo;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HomeActivity extends Activity {
    private static final int COLOR_TEXT = Color.rgb(239, 244, 255);
    private static final int COLOR_MUTED = Color.rgb(163, 178, 204);
    private static final int COLOR_ACCENT = Color.rgb(151, 190, 255);

    private LauncherAdapter adapter;
    private TextView emptyState;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        configureSystemBars();
        setContentView(createContent());
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (adapter != null) {
            adapter.replaceItems(loadLaunchableApps());
        }
    }

    private void configureSystemBars() {
        Window window = getWindow();
        window.setStatusBarColor(Color.rgb(17, 26, 43));
        window.setNavigationBarColor(Color.rgb(11, 17, 32));
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            window.setNavigationBarContrastEnforced(false);
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            window.setDecorFitsSystemWindows(false);
        }
    }

    private View createContent() {
        FrameLayout root = new FrameLayout(this);
        root.setBackground(new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{Color.rgb(27, 42, 68), Color.rgb(11, 17, 32), Color.rgb(9, 14, 26)}));

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        int sidePadding = dp(20);
        content.setPadding(sidePadding, dp(18), sidePadding, dp(12));
        root.addView(content, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        applySystemInsets(root, content, sidePadding);

        TextView eyebrow = text("AERO / HOME", 12, COLOR_ACCENT, Typeface.BOLD);
        content.addView(eyebrow, matchWrap());

        TextView title = text("Aero Glass", 30, COLOR_TEXT, Typeface.BOLD);
        LinearLayout.LayoutParams titleParams = matchWrap();
        titleParams.topMargin = dp(6);
        content.addView(title, titleParams);

        TextView subtitle = text("A calm, lightweight home screen", 14, COLOR_MUTED, Typeface.NORMAL);
        LinearLayout.LayoutParams subtitleParams = matchWrap();
        subtitleParams.topMargin = dp(4);
        content.addView(subtitle, subtitleParams);

        TextView chooseHome = text("Choose default Home app", 14, COLOR_ACCENT, Typeface.BOLD);
        chooseHome.setGravity(Gravity.CENTER);
        chooseHome.setPadding(dp(16), 0, dp(16), 0);
        chooseHome.setBackground(rounded(Color.rgb(31, 48, 75), dp(14)));
        chooseHome.setClickable(true);
        chooseHome.setFocusable(true);
        chooseHome.setOnClickListener(view -> openHomeSettings());
        LinearLayout.LayoutParams chooseParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(48));
        chooseParams.topMargin = dp(20);
        content.addView(chooseHome, chooseParams);

        EditText search = new EditText(this);
        search.setSingleLine(true);
        search.setTextSize(15);
        search.setTextColor(COLOR_TEXT);
        search.setHintTextColor(COLOR_MUTED);
        search.setHint("Search apps");
        search.setImeOptions(EditorInfo.IME_ACTION_SEARCH);
        search.setInputType(android.text.InputType.TYPE_CLASS_TEXT
                | android.text.InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);
        search.setPadding(dp(16), 0, dp(16), 0);
        search.setBackground(rounded(Color.rgb(24, 37, 59), dp(14)));
        LinearLayout.LayoutParams searchParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(50));
        searchParams.topMargin = dp(16);
        content.addView(search, searchParams);

        TextView appsLabel = text("YOUR APPS", 11, COLOR_MUTED, Typeface.BOLD);
        LinearLayout.LayoutParams labelParams = matchWrap();
        labelParams.topMargin = dp(20);
        labelParams.bottomMargin = dp(8);
        content.addView(appsLabel, labelParams);

        FrameLayout listArea = new FrameLayout(this);
        content.addView(listArea, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1));

        ListView appList = new ListView(this);
        appList.setDivider(new android.graphics.drawable.ColorDrawable(Color.TRANSPARENT));
        appList.setDividerHeight(dp(8));
        appList.setSelector(android.R.color.transparent);
        appList.setClipToPadding(false);
        appList.setPadding(0, 0, 0, dp(4));
        adapter = new LauncherAdapter();
        appList.setAdapter(adapter);
        appList.setOnItemClickListener((parent, view, position, id) ->
                launchApp(adapter.getItem(position)));
        listArea.addView(appList, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));

        emptyState = text("No matching apps", 14, COLOR_MUTED, Typeface.NORMAL);
        emptyState.setGravity(Gravity.CENTER);
        emptyState.setVisibility(View.GONE);
        listArea.addView(emptyState, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));

        search.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                adapter.getFilter().filter(s);
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });
        adapter.setOnDataChanged(() ->
                emptyState.setVisibility(adapter.getCount() == 0 ? View.VISIBLE : View.GONE));
        adapter.replaceItems(loadLaunchableApps());
        return root;
    }

    private void applySystemInsets(View root, LinearLayout content, int sidePadding) {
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
            content.setPadding(sidePadding, dp(18) + top, sidePadding, dp(12) + bottom);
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
            if (getPackageName().equals(info.activityInfo.packageName)) {
                continue;
            }
            CharSequence appLabel = info.loadLabel(packageManager);
            String label = appLabel == null ? info.activityInfo.packageName : appLabel.toString();
            apps.add(new LauncherEntry(label, info));
        }
        Collator collator = Collator.getInstance(Locale.getDefault());
        apps.sort((first, second) -> collator.compare(first.label, second.label));
        return apps;
    }

    private void launchApp(LauncherEntry entry) {
        Intent launch = new Intent(Intent.ACTION_MAIN)
                .addCategory(Intent.CATEGORY_LAUNCHER)
                .setClassName(entry.info.activityInfo.packageName, entry.info.activityInfo.name)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        try {
            startActivity(launch);
        } catch (ActivityNotFoundException exception) {
            Toast.makeText(this, "This app is no longer available", Toast.LENGTH_SHORT).show();
            adapter.replaceItems(loadLaunchableApps());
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
            LinearLayout row;
            ImageView icon;
            TextView label;
            if (convertView instanceof LinearLayout) {
                row = (LinearLayout) convertView;
                icon = (ImageView) row.getChildAt(0);
                label = (TextView) row.getChildAt(1);
            } else {
                row = new LinearLayout(HomeActivity.this);
                row.setGravity(Gravity.CENTER_VERTICAL);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setPadding(dp(14), dp(10), dp(14), dp(10));
                row.setBackground(rounded(Color.rgb(24, 37, 59), dp(15)));

                icon = new ImageView(HomeActivity.this);
                LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(dp(42), dp(42));
                row.addView(icon, iconParams);

                label = text("", 15, COLOR_TEXT, Typeface.NORMAL);
                label.setTypeface(Typeface.create("sans-serif-medium", Typeface.NORMAL));
                LinearLayout.LayoutParams labelParams = new LinearLayout.LayoutParams(
                        0, LinearLayout.LayoutParams.WRAP_CONTENT, 1);
                labelParams.leftMargin = dp(14);
                row.addView(label, labelParams);
            }
            LauncherEntry entry = getItem(position);
            label.setText(entry.label);
            label.setSingleLine(true);
            label.setEllipsize(android.text.TextUtils.TruncateAt.END);
            icon.setImageDrawable(entry.info.loadIcon(getPackageManager()));
            icon.setContentDescription(entry.label);
            return row;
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
