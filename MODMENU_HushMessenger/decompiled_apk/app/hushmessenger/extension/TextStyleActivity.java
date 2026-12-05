package app.hushmessenger.extension;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.util.Log;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class TextStyleActivity extends Activity {
    static final String BOLD = "app.hushmessenger.extension.BoldText";
    private static final int BOLD_DIGITS = 120812;
    static final int BOLD_ROW = 1207959553;
    static final int BOLD_STYLE = 1;
    static final String ITALIC = "app.hushmessenger.extension.ItalicText";
    static final int ITALIC_ROW = 1207959554;
    static final int ITALIC_STYLE = 2;
    static final String KEY = "text_style";
    private static final int ROW_ORDER = 6;
    private static Context listening;
    private static final int[] CAPITALS = {65, 120276, 120328, 120380};
    private static final int[] SMALL = {97, 120302, 120354, 120406};
    static Executor work = background();
    private static final SharedPreferences.OnSharedPreferenceChangeListener FOLLOW = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: app.hushmessenger.extension.TextStyleActivity$$ExternalSyntheticLambda1
        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            TextStyleActivity.lambda$0(sharedPreferences, str);
        }
    };
    private static final BroadcastReceiver CHANGED = new BroadcastReceiver() { // from class: app.hushmessenger.extension.TextStyleActivity.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            TextStyleActivity.refresh();
        }
    };

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) throws PackageManager.NameNotFoundException {
        String strStyledFor;
        super.onCreate(bundle);
        String strWhyUnchanged = null;
        try {
            strStyledFor = styledFor(getIntent());
            if (strStyledFor == null) {
                try {
                    strWhyUnchanged = whyUnchanged(getIntent());
                } catch (RuntimeException e) {
                    e = e;
                    Settings.hookFailedPrivately(KEY, "Can't style the selected text", e);
                }
            }
        } catch (RuntimeException e2) {
            e = e2;
            strStyledFor = null;
        }
        if (strStyledFor != null) {
            setResult(-1, new Intent().putExtra("android.intent.extra.PROCESS_TEXT", strStyledFor));
        } else {
            setResult(0);
            if (strWhyUnchanged != null) {
                Toast.makeText(getApplicationContext(), new SettingsText(this).get(strWhyUnchanged, new Object[0]), 0).show();
            }
        }
        finish();
    }

    static boolean readOnly(Intent intent) {
        return intent != null && intent.getBooleanExtra("android.intent.extra.PROCESS_TEXT_READONLY", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int style(Intent intent) {
        ComponentName component = intent == null ? null : intent.getComponent();
        if (component == null) {
            return 0;
        }
        if (BOLD.equals(component.getClassName())) {
            return 1;
        }
        return ITALIC.equals(component.getClassName()) ? 2 : 0;
    }

    static String styledFor(Intent intent) {
        String strRestyle;
        int iStyle = style(intent);
        CharSequence charSequenceExtra = iStyle == 0 ? null : intent.getCharSequenceExtra("android.intent.extra.PROCESS_TEXT");
        if (charSequenceExtra == null || readOnly(intent) || (strRestyle = restyle(charSequenceExtra, iStyle)) == null || !Settings.enabled(KEY)) {
            return null;
        }
        return strRestyle;
    }

    static String whyUnchanged(Intent intent) {
        if (intent == null || !Settings.wouldUse(KEY)) {
            return null;
        }
        if (readOnly(intent)) {
            return "text_style_read_only";
        }
        int iStyle = style(intent);
        CharSequence charSequenceExtra = iStyle == 0 ? null : intent.getCharSequenceExtra("android.intent.extra.PROCESS_TEXT");
        if (charSequenceExtra == null || charSequenceExtra.length() == 0 || restyle(charSequenceExtra, iStyle) != null) {
            return null;
        }
        return iStyle == 1 ? "text_style_bold_none" : "text_style_italic_none";
    }

    private static final class Piece {
        final int base;
        final String marks;
        final String original;
        final int style;

        Piece(String str, int i, int i2, String str2) {
            this.original = str;
            this.base = i;
            this.style = i2;
            this.marks = str2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00e8  */
    static String restyle(CharSequence charSequence, int i) {
        String strSubstring;
        Piece piece;
        String string = charSequence.toString();
        ArrayList<Piece> arrayList = new ArrayList();
        int i2 = 0;
        while (true) {
            int[] iArr = null;
            if (i2 >= string.length()) {
                break;
            }
            int iCodePointAt = string.codePointAt(i2);
            int iCharCount = Character.charCount(iCodePointAt) + i2;
            int[] iArrLetter = letter(iCodePointAt);
            if (iArrLetter != null) {
                strSubstring = "";
            } else {
                String strNormalize = Normalizer.normalize(string.substring(i2, iCharCount), Normalizer.Form.NFD);
                int iCodePointAt2 = strNormalize.codePointAt(0);
                int[] iArrLetter2 = letter(iCodePointAt2);
                strSubstring = strNormalize.substring(Character.charCount(iCodePointAt2));
                if (iArrLetter2 == null || iArrLetter2[1] != 0 || strSubstring.isEmpty() || !onlyMarks(strSubstring)) {
                    strSubstring = "";
                } else {
                    iArrLetter = iArrLetter2;
                }
            }
            if (iArrLetter != null) {
                while (iCharCount < string.length() && isMark(string.codePointAt(iCharCount))) {
                    int iCodePointAt3 = string.codePointAt(iCharCount);
                    strSubstring = strSubstring + new String(Character.toChars(iCodePointAt3));
                    iCharCount += Character.charCount(iCodePointAt3);
                }
            }
            if (strSubstring.indexOf(65039) < 0 && strSubstring.indexOf(8419) < 0) {
                iArr = iArrLetter;
            }
            if (iArr == null) {
                piece = new Piece(string.substring(i2, iCharCount), -1, 0, "");
            } else {
                piece = new Piece(string.substring(i2, iCharCount), iArr[0], iArr[1], strSubstring);
            }
            arrayList.add(piece);
            i2 = iCharCount;
        }
        boolean z = false;
        boolean z2 = true;
        for (Piece piece2 : arrayList) {
            if (takes(piece2, i)) {
                z2 &= (piece2.style & i) != 0;
                z = true;
            }
        }
        if (!z) {
            return null;
        }
        StringBuilder sb = new StringBuilder(string.length() * 2);
        for (Piece piece3 : arrayList) {
            if (!takes(piece3, i)) {
                sb.append(piece3.original);
            } else {
                int i3 = piece3.style;
                int i4 = z2 ? i3 & (~i) : i3 | i;
                String strNormalize2 = new String(Character.toChars(encode(piece3.base, i4))) + piece3.marks;
                if (i4 == 0 && !piece3.marks.isEmpty()) {
                    strNormalize2 = Normalizer.normalize(strNormalize2, Normalizer.Form.NFC);
                }
                sb.append(strNormalize2);
            }
        }
        return sb.toString();
    }

    private static boolean takes(Piece piece, int i) {
        if (piece.base >= 0) {
            return piece.base > 57 || i == 1;
        }
        return false;
    }

    private static int[] letter(int i) {
        if ((i >= 65 && i <= 90) || ((i >= 97 && i <= 122) || (i >= 48 && i <= 57))) {
            return new int[]{i, 0};
        }
        for (int i2 = 1; i2 < CAPITALS.length; i2++) {
            if (i >= CAPITALS[i2] && i < CAPITALS[i2] + 26) {
                return new int[]{(i + 65) - CAPITALS[i2], i2};
            }
            if (i >= SMALL[i2] && i < SMALL[i2] + 26) {
                return new int[]{(i + 97) - SMALL[i2], i2};
            }
        }
        if (i >= BOLD_DIGITS && i < 120822) {
            return new int[]{(i + 48) - BOLD_DIGITS, 1};
        }
        return null;
    }

    private static int encode(int i, int i2) {
        if (i <= 57) {
            return (i2 & 1) != 0 ? (i + BOLD_DIGITS) - 48 : i;
        }
        return i <= 90 ? (CAPITALS[i2] + i) - 65 : (SMALL[i2] + i) - 97;
    }

    private static boolean isMark(int i) {
        int type = Character.getType(i);
        return type == ROW_ORDER || type == 7 || type == 8;
    }

    private static boolean onlyMarks(String str) {
        int iCharCount = 0;
        while (iCharCount < str.length()) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!isMark(iCodePointAt)) {
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return true;
    }

    private static Executor background() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 5L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: app.hushmessenger.extension.TextStyleActivity$$ExternalSyntheticLambda3
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return TextStyleActivity.lambda$1(runnable);
            }
        });
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static /* synthetic */ Thread lambda$1(Runnable runnable) {
        Thread thread = new Thread(runnable, "MessengerLMTextStyle");
        thread.setDaemon(true);
        return thread;
    }

    static /* synthetic */ void lambda$0(SharedPreferences sharedPreferences, String str) {
        if (str == null || KEY.equals(str) || "paused".equals(str)) {
            refresh();
        }
    }

    static void watch() {
        SharedPreferences sharedPreferences = Settings.preferences;
        if (sharedPreferences != null) {
            sharedPreferences.registerOnSharedPreferenceChangeListener(FOLLOW);
        }
        Context context = Settings.appContext;
        if (context != null && context != listening) {
            IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_CHANGED");
            intentFilter.addDataScheme("package");
            intentFilter.addDataSchemeSpecificPart(context.getPackageName(), 0);
            try {
                context.registerReceiver(CHANGED, intentFilter);
                listening = context;
            } catch (RuntimeException e) {
                Settings.hookFailed(KEY, "Can't watch the Bold and Italic menu entries", e);
            }
        }
        refresh();
    }

    static void refresh() {
        final Context context = Settings.appContext;
        if (context != null) {
            work.execute(new Runnable() { // from class: app.hushmessenger.extension.TextStyleActivity$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() throws PackageManager.NameNotFoundException {
                    TextStyleActivity.sync(context);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void sync(Context context) throws PackageManager.NameNotFoundException {
        try {
            set(context, Settings.wouldUse(KEY) ? 1 : 0);
        } catch (RuntimeException e) {
            Settings.hookFailed(KEY, "Can't update the Bold and Italic menu entries", e);
        }
    }

    static void turnOff(final Context context) {
        work.execute(new Runnable() { // from class: app.hushmessenger.extension.TextStyleActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                TextStyleActivity.lambda$3(context);
            }
        });
    }

    static /* synthetic */ void lambda$3(Context context) {
        try {
            set(context, 0);
        } catch (RuntimeException e) {
            Log.w("MessengerLM", "Can't take the Bold and Italic menu entries out", e);
        }
    }

    private static void set(Context context, int i) {
        if (present(context)) {
            PackageManager packageManager = context.getPackageManager();
            String[] strArr = {BOLD, ITALIC};
            for (int i2 = 0; i2 < 2; i2++) {
                ComponentName componentName = new ComponentName(context.getPackageName(), strArr[i2]);
                if (packageManager.getComponentEnabledSetting(componentName) != i) {
                    packageManager.setComponentEnabledSetting(componentName, i, 1);
                }
            }
        }
    }

    public static void textFieldSelected(View view) throws PackageManager.NameNotFoundException {
        try {
            if ((view instanceof TextView) && Settings.wouldUse(KEY)) {
                TextView textView = (TextView) view;
                if (textView.hasSelection()) {
                    ActionMode.Callback customSelectionActionModeCallback = textView.getCustomSelectionActionModeCallback();
                    if (!(customSelectionActionModeCallback instanceof StyleRows)) {
                        textView.setCustomSelectionActionModeCallback(new StyleRows(customSelectionActionModeCallback, textView));
                    }
                }
            }
        } catch (Throwable th) {
            Settings.hookFailed(KEY, "Can't add Bold and Italic to a text field", th);
        }
    }

    private static final class StyleRows implements ActionMode.Callback {
        private final TextView field;
        private final ActionMode.Callback messengers;

        StyleRows(ActionMode.Callback callback, TextView textView) {
            this.messengers = callback;
            this.field = textView;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) throws PackageManager.NameNotFoundException {
            if (this.messengers != null && !this.messengers.onCreateActionMode(actionMode, menu)) {
                return false;
            }
            try {
                if (Settings.wouldUse(TextStyleActivity.KEY) && (this.field.getText() instanceof Editable)) {
                    SettingsText settingsText = new SettingsText(this.field.getContext());
                    TextStyleActivity.addRow(menu, this.field, TextStyleActivity.BOLD_ROW, settingsText.get("text_style_bold", new Object[0]), 1);
                    TextStyleActivity.addRow(menu, this.field, TextStyleActivity.ITALIC_ROW, settingsText.get("text_style_italic", new Object[0]), 2);
                }
            } catch (RuntimeException e) {
                Settings.hookFailed(TextStyleActivity.KEY, "Can't add the Bold and Italic rows", e);
            }
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            for (int size = menu.size() - 1; size >= 0; size--) {
                MenuItem item = menu.getItem(size);
                if (TextStyleActivity.style(item.getIntent()) != 0) {
                    item.setVisible(false);
                }
            }
            return this.messengers == null || this.messengers.onPrepareActionMode(actionMode, menu);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return this.messengers != null && this.messengers.onActionItemClicked(actionMode, menuItem);
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            if (this.messengers != null) {
                this.messengers.onDestroyActionMode(actionMode);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void addRow(Menu menu, final TextView textView, int i, String str, final int i2) {
        MenuItem menuItemAdd = menu.add(0, i, ROW_ORDER, str);
        menuItemAdd.setShowAsAction(1);
        menuItemAdd.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: app.hushmessenger.extension.TextStyleActivity$$ExternalSyntheticLambda4
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return TextStyleActivity.lambda$4(textView, i2, menuItem);
            }
        });
    }

    static /* synthetic */ boolean lambda$4(TextView textView, int i, MenuItem menuItem) throws PackageManager.NameNotFoundException {
        styleSelection(textView, i);
        return true;
    }

    static void styleSelection(TextView textView, int i) throws PackageManager.NameNotFoundException {
        try {
            CharSequence text = textView.getText();
            int iMin = Math.min(textView.getSelectionStart(), textView.getSelectionEnd());
            int iMax = Math.max(textView.getSelectionStart(), textView.getSelectionEnd());
            if ((text instanceof Editable) && iMin >= 0 && iMin != iMax && Settings.wouldUse(KEY)) {
                String strRestyle = restyle(text.subSequence(iMin, iMax), i);
                if (strRestyle == null) {
                    Toast.makeText(textView.getContext().getApplicationContext(), new SettingsText(textView.getContext()).get(i == 1 ? "text_style_bold_none" : "text_style_italic_none", new Object[0]), 0).show();
                } else if (Settings.enabled(KEY)) {
                    Editable editable = (Editable) text;
                    editable.replace(iMin, iMax, strRestyle);
                    Selection.setSelection(editable, Math.min(iMin + strRestyle.length(), editable.length()));
                }
            }
        } catch (RuntimeException e) {
            Settings.hookFailedPrivately(KEY, "Can't style the selected text", e);
        }
    }

    static boolean present(Context context) {
        try {
            context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), BOLD), 512);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }
}
