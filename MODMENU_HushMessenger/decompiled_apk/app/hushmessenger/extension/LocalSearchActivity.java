package app.hushmessenger.extension;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.format.DateUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import java.io.File;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class LocalSearchActivity extends Activity {
    static final String EXTRA_CHAT = "hush_chat";
    static final String EXTRA_CHAT_KEY = "hush_chat_key";
    static final String EXTRA_WORDS = "hush_words";
    private static final String OPENED_FROM = "MESSAGE_SEARCH";
    private static final int SEARCH_LENGTH = 200;
    private static final int SHOWN_TEXT = 400;
    private static final String THREAD_VIEW = "com.facebook.orca.threadview.ThreadViewActivity";
    private long chat;
    private EditText field;
    private AtomicBoolean running;
    private Button search;
    private TextView status;
    private SettingsText text;
    private SettingsUi ui;
    private final List<LocalSearchStore.Hit> hits = new ArrayList();
    private final Hits adapter = new Hits();

    static boolean present(Context context) {
        try {
            context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), LocalSearchActivity.class.getName()), 0);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        HostScreens.start(this);
        Settings.initialize(this);
        boolean z = Settings.preferences.getBoolean("light", false);
        setTheme(z ? R.style.Theme.Material.Light.NoActionBar : R.style.Theme.Material.NoActionBar);
        super.onCreate(bundle);
        this.chat = LocalSearchStore.chatNumber(getIntent().getStringExtra(EXTRA_CHAT_KEY));
        if (!Settings.enabled("local_chat_search") || this.chat < 0) {
            finish();
            return;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            setRecentsScreenshotEnabled(false);
        } else {
            getWindow().addFlags(8192);
        }
        this.ui = new SettingsUi(this, z);
        this.text = new SettingsText(this);
        getWindow().setStatusBarColor(this.ui.background);
        getWindow().setNavigationBarColor(this.ui.background);
        getWindow().getDecorView().setSystemUiVisibility(z ? 8208 : 0);
        setContentView(content());
        this.status.setText(this.text.get("local_search_help", new Object[0]));
        if (bundle != null) {
            return;
        }
        this.field.setText(getIntent().getStringExtra(EXTRA_WORDS));
        if (LocalSearchStore.words(this.field.getText().toString()).length > 0) {
            start();
        }
    }

    private View content() {
        LinearLayout linearLayoutColumn = this.ui.column();
        linearLayoutColumn.setBackgroundColor(this.ui.background);
        linearLayoutColumn.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: app.hushmessenger.extension.LocalSearchActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return this.f$0.m156lambda$0$apphushmessengerextensionLocalSearchActivity(view, windowInsets);
            }
        });
        linearLayoutColumn.addView(this.ui.title(this.text.get("local_search_title", new Object[0]), 22));
        this.field = this.ui.field(this.text.get("local_search_hint", new Object[0]), SEARCH_LENGTH, true);
        this.field.setTag("local_search_field");
        this.field.setImeOptions(3);
        this.field.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: app.hushmessenger.extension.LocalSearchActivity$$ExternalSyntheticLambda1
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return this.f$0.m157lambda$1$apphushmessengerextensionLocalSearchActivity(textView, i, keyEvent);
            }
        });
        this.ui.add(linearLayoutColumn, this.field, 12);
        this.search = this.ui.primaryButton(this.text.get("local_search_run", new Object[0]));
        this.search.setTag("local_search_run");
        this.search.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.LocalSearchActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m158lambda$2$apphushmessengerextensionLocalSearchActivity(view);
            }
        });
        this.ui.add(linearLayoutColumn, this.search, 8);
        this.status = this.ui.text("", 13, this.ui.muted, false);
        this.status.setTag("local_search_status");
        this.status.setAccessibilityLiveRegion(1);
        this.ui.add(linearLayoutColumn, this.status, 10);
        ListView listView = new ListView(this);
        listView.setTag("local_search_hits");
        listView.setDivider(new ColorDrawable(0));
        listView.setDividerHeight(this.ui.dp(8));
        listView.setSelector(new ColorDrawable(0));
        listView.setClipToPadding(false);
        listView.setAdapter((ListAdapter) this.adapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: app.hushmessenger.extension.LocalSearchActivity$$ExternalSyntheticLambda3
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i, long j) throws PackageManager.NameNotFoundException {
                this.f$0.m159lambda$3$apphushmessengerextensionLocalSearchActivity(adapterView, view, i, j);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
        layoutParams.topMargin = this.ui.dp(8);
        linearLayoutColumn.addView(listView, layoutParams);
        return linearLayoutColumn;
    }

    /* JADX INFO: renamed from: lambda$0$app-hushmessenger-extension-LocalSearchActivity, reason: not valid java name */
    /* synthetic */ WindowInsets m156lambda$0$apphushmessengerextensionLocalSearchActivity(View view, WindowInsets windowInsets) {
        view.setPadding(windowInsets.getSystemWindowInsetLeft() + this.ui.dp(16), windowInsets.getSystemWindowInsetTop() + this.ui.dp(12), windowInsets.getSystemWindowInsetRight() + this.ui.dp(16), windowInsets.getSystemWindowInsetBottom() + this.ui.dp(8));
        return windowInsets;
    }

    /* JADX INFO: renamed from: lambda$1$app-hushmessenger-extension-LocalSearchActivity, reason: not valid java name */
    /* synthetic */ boolean m157lambda$1$apphushmessengerextensionLocalSearchActivity(TextView textView, int i, KeyEvent keyEvent) {
        if (i != 3) {
            return false;
        }
        start();
        return true;
    }

    /* JADX INFO: renamed from: lambda$2$app-hushmessenger-extension-LocalSearchActivity, reason: not valid java name */
    /* synthetic */ void m158lambda$2$apphushmessengerextensionLocalSearchActivity(View view) {
        if (this.running == null) {
            start();
        } else {
            this.running.set(true);
        }
    }

    /* JADX INFO: renamed from: lambda$3$app-hushmessenger-extension-LocalSearchActivity, reason: not valid java name */
    /* synthetic */ void m159lambda$3$apphushmessengerextensionLocalSearchActivity(AdapterView adapterView, View view, int i, long j) throws PackageManager.NameNotFoundException {
        open(this.hits.get(i));
    }

    private void start() {
        final String string = this.field.getText().toString();
        if (this.running != null) {
            return;
        }
        if (LocalSearchStore.words(string).length == 0) {
            this.status.setText(this.text.get("local_search_empty", new Object[0]));
            this.field.requestFocus();
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(this.field.getWindowToken(), 0);
        }
        this.hits.clear();
        this.adapter.notifyDataSetChanged();
        this.status.setText(this.text.get("local_search_running", new Object[0]));
        this.search.setText(this.text.get("local_search_stop", new Object[0]));
        final AtomicBoolean atomicBoolean = new AtomicBoolean();
        this.running = atomicBoolean;
        final File parentFile = getDatabasePath("x").getParentFile();
        Thread thread = new Thread(new Runnable() { // from class: app.hushmessenger.extension.LocalSearchActivity$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() throws PackageManager.NameNotFoundException {
                this.f$0.m160lambda$4$apphushmessengerextensionLocalSearchActivity(parentFile, string, atomicBoolean);
            }
        }, "MessengerLM-local-search");
        thread.setDaemon(true);
        thread.start();
    }

    /* JADX INFO: renamed from: lambda$4$app-hushmessenger-extension-LocalSearchActivity, reason: not valid java name */
    /* synthetic */ void m160lambda$4$apphushmessengerextensionLocalSearchActivity(File file, String str, final AtomicBoolean atomicBoolean) throws PackageManager.NameNotFoundException {
        final LocalSearchStore.Result result;
        try {
            result = read(file, str, atomicBoolean);
        } catch (RuntimeException e) {
            Settings.hookFailedPrivately("local_chat_search", "Couldn't read the saved messages", e);
            result = null;
        }
        runOnUiThread(new Runnable() { // from class: app.hushmessenger.extension.LocalSearchActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m161lambda$5$apphushmessengerextensionLocalSearchActivity(atomicBoolean, result);
            }
        });
    }

    private LocalSearchStore.Result read(File file, String str, AtomicBoolean atomicBoolean) {
        Throwable th = null;
        File fileDatabase = file == null ? null : LocalSearchStore.database(file);
        if (fileDatabase == null) {
            return null;
        }
        try {
            SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(fileDatabase.getPath(), null, 17);
            try {
                return LocalSearchStore.search(sQLiteDatabaseOpenDatabase, this.chat, str, atomicBoolean);
            } finally {
                if (sQLiteDatabaseOpenDatabase != null) {
                    sQLiteDatabaseOpenDatabase.close();
                }
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null != th2) {
                th.addSuppressed(th2);
            }
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: finished, reason: merged with bridge method [inline-methods] */
    public void m161lambda$5$apphushmessengerextensionLocalSearchActivity(AtomicBoolean atomicBoolean, LocalSearchStore.Result result) {
        if (this.running != atomicBoolean || isDestroyed()) {
            return;
        }
        this.running = null;
        this.search.setText(this.text.get("local_search_run", new Object[0]));
        if (result == null) {
            this.status.setText(this.text.get("local_search_failed", new Object[0]));
            return;
        }
        this.hits.addAll(result.hits);
        this.adapter.notifyDataSetChanged();
        this.status.setText(coverage(result));
    }

    private String coverage(LocalSearchStore.Result result) {
        String str;
        if (result.searched == 0) {
            return this.text.get("local_search_nothing", new Object[0]);
        }
        String dateTime = DateUtils.formatDateTime(this, result.oldest, 20);
        SettingsText settingsText = this.text;
        if (result.full) {
            str = "local_search_full";
        } else {
            str = result.stopped ? "local_search_stopped" : "local_search_done";
        }
        return settingsText.get(str, Integer.valueOf(result.hits.size()), Integer.valueOf(result.searched), dateTime);
    }

    private void open(LocalSearchStore.Hit hit) throws PackageManager.NameNotFoundException {
        try {
            startActivity(chatAt(this, chatKey(), hit.messageId));
        } catch (LinkageError | ReflectiveOperationException | RuntimeException e) {
            Settings.hookFailedPrivately("local_chat_search", "Couldn't open the saved message", e);
            Toast.makeText(getApplicationContext(), this.text.get("local_search_open_failed", new Object[0]), 0).show();
        }
    }

    private Parcelable chatKey() {
        Intent intent = getIntent();
        intent.setExtrasClassLoader(getClassLoader());
        return intent.getParcelableExtra(EXTRA_CHAT);
    }

    static Intent chatAt(Context context, Object obj, String str) throws ReflectiveOperationException {
        if (obj == null) {
            throw new NoSuchMethodException("no chat");
        }
        for (Method method : Class.forName(THREAD_VIEW, false, context.getClassLoader()).getDeclaredMethods()) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (Modifier.isStatic(method.getModifiers()) && method.getReturnType() == Intent.class && parameterTypes.length == 4 && parameterTypes[0] == Context.class && parameterTypes[1].isInstance(obj) && parameterTypes[2].isEnum() && parameterTypes[3] == String.class) {
                for (Object obj2 : parameterTypes[2].getEnumConstants()) {
                    if (OPENED_FROM.equals(((Enum) obj2).name())) {
                        method.setAccessible(true);
                        return (Intent) method.invoke(null, context, obj, obj2, str);
                    }
                }
            }
        }
        throw new NoSuchMethodException("chat opener");
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        if (this.running != null) {
            this.running.set(true);
        }
        this.running = null;
        super.onDestroy();
    }

    private final class Hits extends BaseAdapter {
        private Hits() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return LocalSearchActivity.this.hits.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return LocalSearchActivity.this.hits.get(i);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            LinearLayout linearLayoutColumn;
            TextView textViewText;
            TextView textViewText2;
            if (view instanceof LinearLayout) {
                linearLayoutColumn = (LinearLayout) view;
                textViewText = (TextView) linearLayoutColumn.getChildAt(0);
                textViewText2 = (TextView) linearLayoutColumn.getChildAt(1);
            } else {
                linearLayoutColumn = LocalSearchActivity.this.ui.column();
                linearLayoutColumn.setTag("local_search_hit");
                linearLayoutColumn.setMinimumHeight(LocalSearchActivity.this.ui.dp(48));
                linearLayoutColumn.setPadding(LocalSearchActivity.this.ui.dp(16), LocalSearchActivity.this.ui.dp(12), LocalSearchActivity.this.ui.dp(16), LocalSearchActivity.this.ui.dp(12));
                linearLayoutColumn.setBackground(LocalSearchActivity.this.ui.interactive(LocalSearchActivity.this.ui.card, LocalSearchActivity.this.ui.line, 18));
                textViewText = LocalSearchActivity.this.ui.text("", 12, LocalSearchActivity.this.ui.muted, true);
                textViewText2 = LocalSearchActivity.this.ui.text("", 15, LocalSearchActivity.this.ui.text, false);
                linearLayoutColumn.addView(textViewText);
                LocalSearchActivity.this.ui.add(linearLayoutColumn, textViewText2, 4);
            }
            LocalSearchStore.Hit hit = (LocalSearchStore.Hit) LocalSearchActivity.this.hits.get(i);
            String dateTime = DateUtils.formatDateTime(LocalSearchActivity.this, hit.time, 21);
            if (hit.sender != null && !hit.sender.isEmpty()) {
                dateTime = hit.sender + ", " + dateTime;
            }
            textViewText.setText(dateTime);
            int length = hit.text.length();
            String str = hit.text;
            if (length > LocalSearchActivity.SHOWN_TEXT) {
                str = str.substring(0, LocalSearchActivity.SHOWN_TEXT) + "…";
            }
            textViewText2.setText(str);
            return linearLayoutColumn;
        }
    }
}
