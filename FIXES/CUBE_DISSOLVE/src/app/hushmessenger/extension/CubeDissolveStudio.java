package app.hushmessenger.extension;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/**
 * MessengerLM Studio section for the {@link CubeDissolve} transition.
 *
 * <p>Adds a "Cube dissolve" tile to the feature group grid and opens a native settings page with
 * the toggle, direction toggles and the three tuning sliders.</p>
 */
public final class CubeDissolveStudio {

    private static final String TAG = "MessengerLM";

    private static WeakReference<View> openView = new WeakReference<View>(null);
    private static WeakReference<Activity> openOwner = new WeakReference<Activity>(null);

    private CubeDissolveStudio() {
    }

    // ------------------------------------------------------------------ feature grid tile

    /** Called from {@code SettingsActivity.buildControls} after the category grid is built. */
    public static void addTile(SettingsActivity activity) {
        try {
            if (activity == null || activity.ui == null) {
                return;
            }
            final SettingsUi ui = activity.ui;
            final SettingsText text = activity.text;
            final boolean vietnamese = text != null && text.isVietnamese();
            LinearLayout categoryList = (LinearLayout) field(activity, "categoryList");
            if (categoryList == null) {
                return;
            }
            Object search = field(activity, "search");
            if (search instanceof EditText && ((EditText) search).length() > 0) {
                // The grid is filtered while the user types; the extra tile would ignore the query.
                return;
            }

            LinearLayout row = ui.row();
            row.setGravity(48);
            ui.add(categoryList, row, 10);

            LinearLayout tile = ui.column();
            tile.setGravity(16);
            tile.setTag("category_cube_dissolve");
            tile.setMinimumHeight(ui.dp(92));
            tile.setPaddingRelative(ui.dp(13), ui.dp(10), ui.dp(12), ui.dp(10));
            tile.setBackground(ui.interactive(ui.card, ui.light ? -1840392 : -14141616, 19));

            LinearLayout top = ui.row();
            CubeIconView icon = new CubeIconView(activity, ui);
            top.addView(icon, new LinearLayout.LayoutParams(ui.dp(31), ui.dp(31)));
            top.addView(new View(activity), new LinearLayout.LayoutParams(0, 0, 1.0f));
            TextView arrow = ui.text("\u203a", 18, ui.muted, false);
            if (text != null && text.layoutDirection() == 1) {
                arrow.setScaleX(-1.0f);
            }
            top.addView(arrow, new LinearLayout.LayoutParams(-2, -2));
            ui.add(tile, top, 0);
            ui.add(tile, ui.text("Cube dissolve", 14, ui.text, true), 7);

            tile.setFocusable(true);
            tile.setScreenReaderFocusable(true);
            tile.setContentDescription(vietnamese
                    ? "Cube dissolve. Hiệu ứng vỡ khối khi mở hoặc thoát chat."
                    : "Cube dissolve. Cube effect when opening or leaving a chat.");
            tile.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    open(activity);
                }
            });

            if (ui.largeText) {
                row.addView(tile, new LinearLayout.LayoutParams(-1, -1));
            } else {
                row.addView(tile, new LinearLayout.LayoutParams(0, -1, 1.0f));
                row.addView(new View(activity), new LinearLayout.LayoutParams(0, -1, 1.0f));
            }
        } catch (Throwable error) {
            Log.e(TAG, "cube tile failed", error);
        }
    }

    // ------------------------------------------------------------------ page

    public static void open(final SettingsActivity activity) {
        if (activity == null || activity.ui == null) {
            return;
        }
        close();
        final SettingsUi ui = activity.ui;
        final SettingsText text = activity.text;
        final boolean vietnamese = text != null && text.isVietnamese();
        final SharedPreferences prefs = CubeDissolve.prefs(activity);
        final TextView restartHint = ui.text(vietnamese
                        ? "Cần khởi động lại Messenger để áp dụng thay đổi."
                        : "Restart Messenger to apply the change.",
                12, ui.accent, false);
        restartHint.setVisibility(CubeDissolve.restartPending(activity) ? View.VISIBLE : View.GONE);
        final Runnable restartNotice = new Runnable() {
            @Override
            public void run() {
                boolean pending = CubeDissolve.restartPending(activity);
                restartHint.setVisibility(pending ? View.VISIBLE : View.GONE);
                if (pending) {
                    Toast.makeText(activity, vietnamese
                                    ? "Đã lưu. Khởi động lại Messenger để áp dụng."
                                    : "Saved. Restart Messenger to apply.",
                            Toast.LENGTH_SHORT).show();
                }
            }
        };

        FrameLayout page = new FrameLayout(activity);
        page.setTag("cube_dissolve_page");
        page.setBackgroundColor(ui.background);
        page.setClickable(true);
        page.setFocusable(true);

        LinearLayout root = ui.column();
        page.addView(root, new FrameLayout.LayoutParams(-1, -1));

        // Header ---------------------------------------------------------
        LinearLayout header = ui.row();
        header.setGravity(16);
        header.setPadding(ui.dp(8), ui.dp(8), ui.dp(14), ui.dp(6));
        Button back = ui.button("\u2190");
        back.setTextSize(20);
        back.setMinWidth(0);
        back.setMinimumWidth(0);
        back.setPadding(ui.dp(12), ui.dp(4), ui.dp(12), ui.dp(4));
        back.setContentDescription(vietnamese ? "Quay lại" : "Back");
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                close();
            }
        });
        header.addView(back, new LinearLayout.LayoutParams(-2, -2));

        LinearLayout titles = ui.column();
        titles.setPadding(ui.dp(8), 0, 0, 0);
        titles.addView(ui.title("Cube dissolve", 21));
        titles.addView(ui.text(vietnamese
                        ? "Vỡ khối và bị hút vào chỗ vừa ấn"
                        : "Breaks apart and is pulled into the tap point",
                12, ui.muted, false));
        header.addView(titles, new LinearLayout.LayoutParams(0, -2, 1.0f));
        root.addView(header, new LinearLayout.LayoutParams(-1, -2));

        // Scrollable content ---------------------------------------------
        ScrollView scroll = new ScrollView(activity);
        scroll.setFillViewport(true);
        LinearLayout content = ui.column();
        content.setPadding(ui.dp(14), ui.dp(2), ui.dp(14), ui.dp(28));
        scroll.addView(content, new ScrollView.LayoutParams(-1, -2));
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1.0f));

        ui.add(content, restartHint, 4);

        LinearLayout main = panel(ui, content,
                vietnamese ? "Hiệu ứng" : "Effect",
                vietnamese
                        ? "Chụp màn hình cũ, vỡ thành hạt bụi hoặc khối, rồi hút vào chỗ vừa ấn (kiểu Telegram xoá tin nhắn)."
                        : "Snapshots the old screen, breaks it into dust or cubes, then pulls it into the tap point (like Telegram's delete animation).");
        toggleRow(ui, main, prefs, CubeDissolve.KEY_ENABLED,
                vietnamese ? "Bật hiệu ứng chuyển cảnh" : "Enable the transition effect",
                vietnamese ? "Tắt để quay lại chuyển cảnh mặc định." : "Turn off to use the default transition.",
                true, restartNotice);
        toggleRow(ui, main, prefs, CubeDissolve.KEY_DUST,
                vietnamese ? "Kiểu Telegram (hạt bụi)" : "Telegram style (dust)",
                vietnamese
                        ? "Bật: mờ dần rồi tan thành hạt bụi. Tắt: vỡ thành các khối vuông lớn."
                        : "On: fade and dissolve into dust. Off: break into large cubes.",
                true, restartNotice);
        toggleRow(ui, main, prefs, CubeDissolve.KEY_SUCK,
                vietnamese ? "Hút vào điểm chạm" : "Suck into the tap point",
                vietnamese
                        ? "Mở chat: hút vào dòng vừa ấn. Thoát chat: hút vào nút quay lại ở góc trên bên trái. Tắt: hạt/khối chỉ bay ra như cũ."
                        : "Opening a chat: pulled into the row you pressed. Leaving: pulled into the top-left back button. Off: fragments only drift outwards.",
                true, restartNotice);
        LinearLayout shapeRow = ui.row();
        shapeRow.setGravity(16);
        LinearLayout shapeLabels = ui.column();
        shapeLabels.addView(ui.text(vietnamese ? "Kiểu hút" : "Suction shape", 15, ui.text, false));
        shapeLabels.addView(ui.text(vietnamese
                        ? "Bật: hút xoáy. Tắt: hút vuông thẳng vào đích."
                        : "On: spiral suction. Off: square suction, straight into the target.",
                12, ui.muted, false));
        shapeRow.addView(shapeLabels, new LinearLayout.LayoutParams(0, -2, 1.0f));
        final Switch shapeSwitch = ui.toggle(CubeDissolve.KEY_SUCK_SHAPE,
                vietnamese ? "Hút xoáy / hút vuông" : "Suck: spiral / square",
                vietnamese
                        ? "Hút vuông: khối/hạt tụ thẳng vào đích sau khi vỡ."
                        : "Square: the dust/cubes pull straight into the target after breaking.",
                prefs.getInt(CubeDissolve.KEY_SUCK_SHAPE, 0) != 0);
        shapeRow.addView(shapeSwitch);
        shapeSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                prefs.edit().putInt(CubeDissolve.KEY_SUCK_SHAPE, isChecked ? 1 : 0).apply();
                restartNotice.run();
            }
        });
        ui.add(main, shapeRow, 8);

        LinearLayout recoverRow = ui.row();
        recoverRow.setGravity(16);
        LinearLayout recoverLabels = ui.column();
        recoverLabels.addView(ui.text(vietnamese ? "Hiệu ứng thu hồi tin nhắn" : "Message recall", 15, ui.text, false));
        recoverLabels.addView(ui.text(vietnamese
                        ? "Thu hồi cho mọi người: khối vỡ ra rồi ghép lại thành dòng \"đã thu hồi\". Thu hồi cho tôi: tin nhắn vỡ tan như Telegram."
                        : "Recall for everyone: the bubble shatters, then the tombstone reassembles. Delete for me: the bubble shatters and drifts away like Telegram.",
                12, ui.muted, false));
        recoverRow.addView(recoverLabels, new LinearLayout.LayoutParams(0, -2, 1.0f));
        final Switch recoverSwitch = ui.toggle(CubeDissolve.KEY_RECOVER,
                vietnamese ? "Thu hồi / Recall" : "Recall / unsend",
                vietnamese ? "Bật: chạy hiệu ứng khi tin nhắn bị thu hồi hoặc xoá."
                        : "On: animate a recalled or deleted message.",
                prefs.getBoolean(CubeDissolve.KEY_RECOVER, true));
        recoverRow.addView(recoverSwitch);
        recoverSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                prefs.edit().putBoolean(CubeDissolve.KEY_RECOVER, isChecked).apply();
                restartNotice.run();
            }
        });
        ui.add(main, recoverRow, 8);
        toggleRow(ui, main, prefs, CubeDissolve.KEY_ALL,
                vietnamese ? "Mọi màn hình" : "Every screen",
                vietnamese
                        ? "Bật: chạy cho mọi lần chuyển màn hình (chat, ảnh, cài đặt...). Tắt: chỉ chat ↔ danh sách chat."
                        : "On: animate every screen change (chat, media, settings...). Off: only chat ↔ chat list.",
                true, restartNotice);

        LinearLayout directions = panel(ui, content,
                vietnamese ? "Áp dụng cho" : "Apply to",
                vietnamese ? "Có thể bật riêng từng chiều." : "Each direction can be enabled separately.");
        toggleRow(ui, directions, prefs, CubeDissolve.KEY_ENTER,
                vietnamese ? "Khi mở chat" : "When opening a chat",
                vietnamese ? "Danh sách chat vỡ ra và hút vào dòng vừa ấn để lộ đoạn chat."
                        : "The chat list breaks up and is pulled into the row you pressed.",
                true, restartNotice);
        toggleRow(ui, directions, prefs, CubeDissolve.KEY_EXIT,
                vietnamese ? "Khi thoát chat" : "When leaving a chat",
                vietnamese ? "Đoạn chat vỡ ra và hút vào nút quay lại để lộ danh sách chat."
                        : "The chat breaks up and is pulled into the back button.",
                true, restartNotice);
        LinearLayout exitModeRow = ui.row();
        exitModeRow.setGravity(16);
        LinearLayout exitModeLabels = ui.column();
        exitModeLabels.addView(ui.text(vietnamese
                ? "Chạy ngay khi bấm nút quay lại" : "Animate on the back tap", 15, ui.text, false));
        exitModeLabels.addView(ui.text(vietnamese
                        ? "Bật: hiệu ứng chạy đúng lúc bấm nút quay lại. Tắt: chờ chat đóng rồi chạy với ảnh chụp đồng bộ."
                        : "On: the dissolve runs on the tap itself. Off: it waits for the chat to close and uses a synchronous screenshot.",
                12, ui.muted, false));
        exitModeRow.addView(exitModeLabels, new LinearLayout.LayoutParams(0, -2, 1.0f));
        final Switch exitModeSwitch = ui.toggle(CubeDissolve.KEY_EXIT_MODE,
                vietnamese ? "Thoát chat: bấm nút / chờ đóng" : "Exit: tap / pause",
                vietnamese ? "Áp dụng ngay, không cần khởi động lại."
                        : "Applies immediately, no restart needed.",
                prefs.getInt(CubeDissolve.KEY_EXIT_MODE, 0) != 0);
        exitModeRow.addView(exitModeSwitch);
        exitModeSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                prefs.edit().putInt(CubeDissolve.KEY_EXIT_MODE, isChecked ? 1 : 0).apply();
            }
        });
        ui.add(directions, exitModeRow, 8);

        LinearLayout tuning = panel(ui, content,
                vietnamese ? "Tinh chỉnh" : "Tuning",
                vietnamese ? "Thay đổi được ngay, không cần khởi động lại."
                        : "Changes apply immediately, no restart needed.");
        slider(ui, tuning, prefs, CubeDissolve.KEY_DURATION,
                vietnamese ? "Thời gian" : "Duration", 200, 900,
                CubeDissolve.DEFAULT_DURATION, " ms", vietnamese);
        slider(ui, tuning, prefs, CubeDissolve.KEY_SIZE,
                vietnamese ? "Kích thước khối" : "Cube size", 12, 48,
                CubeDissolve.DEFAULT_SIZE, " dp", vietnamese);
        slider(ui, tuning, prefs, CubeDissolve.KEY_SPREAD,
                vietnamese ? "Độ tản" : "Scatter", 0, 100,
                CubeDissolve.DEFAULT_SPREAD, "%", vietnamese);

        Button preview = ui.primaryButton(vietnamese ? "Xem thử hiệu ứng" : "Preview effect");
        preview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                CubeDissolve.preview(activity);
            }
        });
        ui.add(content, preview, 6);

        Button reset = ui.button(vietnamese ? "Khôi phục mặc định" : "Restore defaults");
        reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                prefs.edit()
                        .putBoolean(CubeDissolve.KEY_ENABLED, true)
                        .putBoolean(CubeDissolve.KEY_ENTER, true)
                        .putBoolean(CubeDissolve.KEY_EXIT, true)
                        .putBoolean(CubeDissolve.KEY_DUST, true)
                        .putBoolean(CubeDissolve.KEY_SUCK, true)
                        .putBoolean(CubeDissolve.KEY_ALL, true)
                        .putInt(CubeDissolve.KEY_DURATION, CubeDissolve.DEFAULT_DURATION)
                        .putInt(CubeDissolve.KEY_SIZE, CubeDissolve.DEFAULT_SIZE)
                        .putInt(CubeDissolve.KEY_SPREAD, CubeDissolve.DEFAULT_SPREAD)
                        .apply();
                close();
                open(activity);
            }
        });
        ui.add(content, reset, 6);

        ui.add(content, ui.text(vietnamese
                        ? "Lưu ý: hiệu ứng dùng ảnh chụp màn hình. Máy chậm có thể thấy nháy trắng nếu đoạn chat lâu vẽ xong; giảm thời gian hoặc tắt một chiều nếu bị."
                        : "Note: the effect uses a screenshot. On slow devices the chat may not be drawn yet, so a short white flash can appear; lower the duration or disable one direction.",
                12, ui.muted, false), 12);

        // Diagnostics ----------------------------------------------------
        LinearLayout diagnosticsPanel = panel(ui, content,
                vietnamese ? "Chẩn đoán" : "Diagnostics",
                vietnamese
                        ? "Mở một đoạn chat rồi quay lại, sau đó bấm Làm mới để xem hook có chạy không."
                        : "Open a chat, come back, then tap Refresh to see whether the hook ran.");
        final TextView diagnosticsText =
                ui.text(CubeDissolve.diagnostics(activity), 11, ui.muted, false);
        diagnosticsText.setTypeface(Typeface.MONOSPACE);
        diagnosticsText.setTextIsSelectable(true);
        diagnosticsPanel.addView(diagnosticsText, new LinearLayout.LayoutParams(-1, -2));
        Button refresh = ui.button(vietnamese ? "Làm mới" : "Refresh");
        refresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                diagnosticsText.setText(CubeDissolve.diagnostics(activity));
            }
        });
        ui.add(diagnosticsPanel, refresh, 8);

        // Attach ---------------------------------------------------------
        ViewGroup decor = (ViewGroup) activity.getWindow().getDecorView();
        decor.addView(page, new FrameLayout.LayoutParams(-1, -1));
        page.bringToFront();
        page.setAlpha(0f);
        page.animate().alpha(1f).setDuration(140L).start();

        openView = new WeakReference<View>(page);
        openOwner = new WeakReference<Activity>(activity);
    }

    public static boolean closeIfOpen(Activity activity) {
        View view = openView.get();
        Activity owner = openOwner.get();
        if (view == null || owner == null || owner != activity) {
            return false;
        }
        close();
        return true;
    }

    private static void close() {
        View view = openView.get();
        openView = new WeakReference<View>(null);
        openOwner = new WeakReference<Activity>(null);
        if (view != null && view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
    }

    // ------------------------------------------------------------------ widgets

    private static LinearLayout panel(SettingsUi ui, LinearLayout parent, String title, String subtitle) {
        LinearLayout panel = ui.panel();
        panel.setClipChildren(false);
        panel.setClipToPadding(false);
        ui.add(panel, ui.text(title, 17, ui.text, true), 0);
        if (subtitle != null && subtitle.length() > 0) {
            ui.add(panel, ui.text(subtitle, 12, ui.muted, false), 3);
        }
        ui.add(parent, panel, 14);
        return panel;
    }

    private static void toggleRow(SettingsUi ui, LinearLayout panel, final SharedPreferences prefs,
                                  final String key, String title, String description, boolean fallback,
                                  final Runnable afterChange) {
        LinearLayout row = ui.row();
        row.setGravity(16);
        LinearLayout labels = ui.column();
        labels.addView(ui.text(title, 15, ui.text, false));
        if (description != null && description.length() > 0) {
            labels.addView(ui.text(description, 12, ui.muted, false));
        }
        row.addView(labels, new LinearLayout.LayoutParams(0, -2, 1.0f));
        final Switch toggle = ui.toggle(key, title, description == null ? "" : description,
                prefs.getBoolean(key, fallback));
        row.addView(toggle);
        labels.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                toggle.toggle();
            }
        });
        toggle.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                prefs.edit().putBoolean(key, isChecked).apply();
                if (afterChange != null) {
                    afterChange.run();
                }
            }
        });
        ui.add(panel, row, 8);
    }

    private static void slider(SettingsUi ui, LinearLayout panel, final SharedPreferences prefs,
                               final String key, String label, final int min, final int max,
                               final int fallback, final String unit, boolean vietnamese) {
        LinearLayout header = ui.row();
        header.setGravity(16);
        header.addView(ui.text(label, 14, ui.text, false), new LinearLayout.LayoutParams(0, -2, 1.0f));
        final TextView value = ui.text("", 13, ui.accent, true);
        header.addView(value);
        Button reset = ui.button(vietnamese ? "Khôi phục" : "Reset");
        reset.setMinWidth(0);
        reset.setMinimumWidth(0);
        reset.setPadding(ui.dp(8), ui.dp(4), ui.dp(8), ui.dp(4));
        header.addView(reset);
        ui.add(panel, header, 10);

        final StudioControls.GlassSlider bar = new StudioControls.GlassSlider(ui.context, ui);
        bar.setTag("cube_" + key);
        bar.setMin(min);
        bar.setMax(max);
        bar.setContentDescription(label);
        int current = Math.max(min, Math.min(max, prefs.getInt(key, fallback)));
        bar.setProgress(current);
        value.setText(current + unit);
        bar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                value.setText(progress + unit);
                if (fromUser) {
                    prefs.edit().putInt(key, progress).apply();
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                prefs.edit().putInt(key, seekBar.getProgress()).apply();
            }
        });
        ui.add(panel, bar, 0);

        reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                prefs.edit().putInt(key, fallback).apply();
                bar.setProgress(fallback);
                value.setText(fallback + unit);
            }
        });
    }

    // ------------------------------------------------------------------ icon

    /** Small isometric cube drawn with the Studio accent colours. */
    static final class CubeIconView extends View {

        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Path path = new Path();
        private final int topColor;
        private final int leftColor;
        private final int rightColor;

        CubeIconView(Context context, SettingsUi ui) {
            super(context);
            int accent = ui.accent;
            topColor = mix(accent, Color.WHITE, 0.42f);
            leftColor = mix(accent, Color.BLACK, 0.12f);
            rightColor = mix(accent, Color.BLACK, 0.34f);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float width = getWidth();
            float height = getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            float cx = width / 2f;
            float cy = height / 2f;
            float size = Math.min(width, height) * 0.40f;
            float half = size * 0.87f;

            path.reset();
            path.moveTo(cx, cy - size);
            path.lineTo(cx + half, cy - size * 0.5f);
            path.lineTo(cx, cy);
            path.lineTo(cx - half, cy - size * 0.5f);
            path.close();
            paint.setColor(topColor);
            canvas.drawPath(path, paint);

            path.reset();
            path.moveTo(cx - half, cy - size * 0.5f);
            path.lineTo(cx, cy);
            path.lineTo(cx, cy + size);
            path.lineTo(cx - half, cy + size * 0.5f);
            path.close();
            paint.setColor(leftColor);
            canvas.drawPath(path, paint);

            path.reset();
            path.moveTo(cx + half, cy - size * 0.5f);
            path.lineTo(cx, cy);
            path.lineTo(cx, cy + size);
            path.lineTo(cx + half, cy + size * 0.5f);
            path.close();
            paint.setColor(rightColor);
            canvas.drawPath(path, paint);
        }

        private static int mix(int from, int to, float amount) {
            float inverse = 1f - amount;
            return Color.rgb(
                    (int) (Color.red(from) * inverse + Color.red(to) * amount),
                    (int) (Color.green(from) * inverse + Color.green(to) * amount),
                    (int) (Color.blue(from) * inverse + Color.blue(to) * amount));
        }
    }

    // ------------------------------------------------------------------ reflection

    private static Object field(Object target, String name) {
        try {
            Field field = target.getClass().getDeclaredField(name);
            field.setAccessible(true);
            return field.get(target);
        } catch (Throwable error) {
            Log.e(TAG, "cube field " + name + " failed", error);
            return null;
        }
    }
}
