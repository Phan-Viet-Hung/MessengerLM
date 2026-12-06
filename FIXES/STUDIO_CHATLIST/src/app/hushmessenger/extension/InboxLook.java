package app.hushmessenger.extension;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.VideoView;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/**
 * Chat-list backdrop and Liquid Glass for the MessengerLM home tab root.
 *
 * <p>A full-screen image or looping video can sit behind the chat list, or a
 * Studio-styled Liquid Glass layer can be applied. Opaque theme backgrounds on
 * the wrapped root and its descendants are cleared so the backdrop shows.
 *
 * <p>Liquid Glass has adjustable glass strength, scattering/refraction,
 * transparency, depth and border. Every slider has a per-slider restore-default
 * button. Presets are editable: saved presets plus built-in auto suggestions.
 */
public final class InboxLook {
    public static final int REQUEST_IMAGE = 7111;
    public static final int REQUEST_VIDEO = 7112;

    public static final String PREFS = "hushmessenger";
    public static final String KEY_MODE = "inbox_mode";
    public static final String KEY_GLASS = "inbox_glass";
    public static final String KEY_IMAGE = "inbox_image";
    public static final String KEY_VIDEO = "inbox_video";

    public static final String KEY_STRENGTH = "inbox_glass_strength";
    public static final String KEY_SCATTERING = "inbox_scattering";
    public static final String KEY_TRANSPARENCY = "inbox_transparency";
    public static final String KEY_DEPTH = "inbox_depth";
    public static final String KEY_BORDER = "inbox_border";
    public static final String KEY_PRESET = "inbox_preset";
    public static final String KEY_CUSTOM_PRESETS = "inbox_custom_presets";

    public static final String MODE_NONE = "none";
    public static final String MODE_IMAGE = "image";
    public static final String MODE_VIDEO = "video";
    public static final String MODE_GLASS = "glass";

    public static final int DEFAULT_STRENGTH = 100;
    public static final int DEFAULT_SCATTERING = 35;
    public static final int DEFAULT_TRANSPARENCY = 18;
    public static final int DEFAULT_DEPTH = 12;
    public static final boolean DEFAULT_BORDER = true;

    private static final String TAG_BACKGROUND = "messengerlm_inbox_background";
    private static final String TAG_GLASS = "messengerlm_inbox_glass";
    private static final String TAG_WRAP = "messengerlm_inbox_wrap";
    private static final String IMAGE_FILE = "inbox_look_image";
    private static final String VIDEO_FILE = "inbox_look_video";

    private static final List<WeakReference<View>> ATTACHED = new ArrayList<WeakReference<View>>();

    private InboxLook() {
    }

    // ------------------------------------------------------------------ attach

    public static View attach(View view) {
        if (view == null) {
            return null;
        }
        try {
            Context context = view.getContext();
            FrameLayout frame;
            if (view instanceof FrameLayout && !TAG_WRAP.equals(view.getTag())) {
                frame = (FrameLayout) view;
            } else {
                FrameLayout parent = view.getParent() instanceof FrameLayout
                        ? (FrameLayout) view.getParent()
                        : null;
                if (parent != null && TAG_WRAP.equals(parent.getTag())) {
                    frame = parent;
                } else {
                    frame = new FrameLayout(context);
                    frame.setTag(TAG_WRAP);
                    ViewGroup.LayoutParams params = view.getLayoutParams();
                    if (view.getParent() instanceof ViewGroup) {
                        ViewGroup old = (ViewGroup) view.getParent();
                        old.removeView(view);
                    }
                    frame.addView(view, new FrameLayout.LayoutParams(-1, -1));
                    if (params != null) {
                        frame.setLayoutParams(params);
                    }
                    register(frame);
                    apply(frame);
                    return frame;
                }
            }

            frame.setClipChildren(false);
            frame.setClipToPadding(false);

            // Background sits at index 0.
            View background = findTagged(frame, TAG_BACKGROUND);
            if (background == null) {
                FrameLayout backgroundFrame = new FrameLayout(context);
                backgroundFrame.setTag(TAG_BACKGROUND);
                backgroundFrame.setBackgroundColor(Color.TRANSPARENT);
                frame.addView(backgroundFrame, 0, new FrameLayout.LayoutParams(-1, -1));
                background = backgroundFrame;
            }

            // Glass sits on top, but below nothing else is required for chat list.
            View glass = findTagged(frame, TAG_GLASS);
            if (glass == null) {
                ChatGlassView glassView = new ChatGlassView(context);
                glassView.setTag(TAG_GLASS);
                glassView.setClickable(false);
                glassView.setFocusable(false);
                glassView.setFocusableInTouchMode(false);
                glassView.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);
                frame.addView(glassView, new FrameLayout.LayoutParams(-1, -1));
                glass = glassView;
            }

            register(frame);
            apply(frame);
            return frame;
        } catch (Throwable ignored) {
            ErrorLog.record("InboxLook.attach", ignored);
            return view;
        }
    }

    private static void register(View view) {
        synchronized (ATTACHED) {
            for (int i = ATTACHED.size() - 1; i >= 0; i--) {
                View v = ATTACHED.get(i).get();
                if (v == null || v == view) {
                    ATTACHED.remove(i);
                }
            }
            ATTACHED.add(new WeakReference<View>(view));
        }
    }

    public static void reapplyAll() {
        ArrayList<View> copy;
        synchronized (ATTACHED) {
            copy = new ArrayList<View>();
            for (WeakReference<View> ref : ATTACHED) {
                View v = ref.get();
                if (v != null) {
                    copy.add(v);
                }
            }
        }
        for (View v : copy) {
            apply(v);
        }
    }

    // ------------------------------------------------------------------ apply

    public static void apply(View root) {
        if (root == null) {
            return;
        }
        try {
            FrameLayout frame = root instanceof FrameLayout ? (FrameLayout) root : null;
            if (frame == null) {
                return;
            }
            Context context = root.getContext();
            SharedPreferences prefs = prefs(context);
            String mode = prefs.getString(KEY_MODE, MODE_NONE);

            View background = findTagged(frame, TAG_BACKGROUND);
            if (background != null) {
                applyBackground(background, context, prefs, mode);
            }

            View glass = findTagged(frame, TAG_GLASS);
            boolean glassOn = MODE_GLASS.equals(mode) || prefs.getBoolean(KEY_GLASS, false);
            if (glass != null) {
                glass.setVisibility(glassOn ? View.VISIBLE : View.GONE);
                glass.invalidate();
            }

            // Clear opaque theme backgrounds so image/video/glass shows.
            clearOpaque(frame, 0);

            // Blur chat content slightly for glass, keep text readable.
            View content = firstContentChild(frame);
            if (Build.VERSION.SDK_INT >= 31) {
                try {
                    if (glassOn && content != null) {
                        float strength = clamp(prefs.getInt(KEY_STRENGTH, DEFAULT_STRENGTH), 0, 100) / 100f;
                        float scattering = clamp(prefs.getInt(KEY_SCATTERING, DEFAULT_SCATTERING), 0, 100) / 100f;
                        float radius = (scattering * 14f + strength * 6f);
                        content.setRenderEffect(RenderEffect.createBlurEffect(radius, radius, Shader.TileMode.CLAMP));
                    } else if (content != null) {
                        content.setRenderEffect(null);
                    }
                } catch (Throwable ignored) {
                }
            }
        } catch (Throwable ignored) {
            ErrorLog.record("InboxLook.apply", ignored);
        }
    }

    private static void applyBackground(View background, Context context, SharedPreferences prefs, String mode) {
        background.setBackgroundColor(Color.TRANSPARENT);
        // Reset contents if rebuilding.
        if (background instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) background;
            group.removeAllViews();
        }

        if (MODE_IMAGE.equals(mode)) {
            File image = new File(context.getFilesDir(), IMAGE_FILE);
            Bitmap bitmap = decodeFile(image);
            if (bitmap != null) {
                ImageView imageView = new ImageView(context);
                imageView.setImageBitmap(bitmap);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imageView.setAdjustViewBounds(true);
                imageView.setBackgroundColor(Color.TRANSPARENT);
                if (background instanceof ViewGroup) {
                    ((ViewGroup) background).addView(imageView, new FrameLayout.LayoutParams(-1, -1));
                }
            }
        } else if (MODE_VIDEO.equals(mode)) {
            File video = new File(context.getFilesDir(), VIDEO_FILE);
            if (video.isFile() && video.length() > 0 && background instanceof ViewGroup) {
                VideoView videoView = new VideoView(context);
                videoView.setBackgroundColor(Color.TRANSPARENT);
                videoView.setVideoPath(video.getAbsolutePath());
                videoView.setZOrderOnTop(false);
                try {
                    videoView.setZOrderMediaOverlay(false);
                } catch (Throwable ignored) {
                }
                videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                    @Override
                    public void onPrepared(MediaPlayer mp) {
                        try {
                            mp.setLooping(true);
                            mp.setVolume(0f, 0f);
                        } catch (Throwable ignored) {
                        }
                        try {
                            mp.start();
                        } catch (Throwable ignored) {
                        }
                    }
                });
                videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    @Override
                    public void onCompletion(MediaPlayer mp) {
                        try {
                            mp.start();
                        } catch (Throwable ignored) {
                        }
                    }
                });
                ((ViewGroup) background).addView(videoView, new ViewGroup.LayoutParams(-1, -1));
            }
        }
    }

    private static Bitmap decodeFile(File file) {
        try {
            if (!file.isFile() || file.length() <= 0) {
                return null;
            }
            return BitmapFactory.decodeFile(file.getAbsolutePath());
        } catch (Throwable ignored) {
            ErrorLog.record("InboxLook.decodeFile", ignored);
            return null;
        }
    }

    private static View findTagged(View root, String tag) {
        if (root == null) {
            return null;
        }
        if (tag.equals(root.getTag())) {
            return root;
        }
        if (root instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) root;
            for (int i = 0; i < group.getChildCount(); i++) {
                View found = findTagged(group.getChildAt(i), tag);
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    private static View firstContentChild(FrameLayout frame) {
        for (int i = 0; i < frame.getChildCount(); i++) {
            View child = frame.getChildAt(i);
            if (child == null) {
                continue;
            }
            if (TAG_BACKGROUND.equals(child.getTag()) || TAG_GLASS.equals(child.getTag())) {
                continue;
            }
            return child;
        }
        return null;
    }

    private static void clearOpaque(View view, int depth) {
        if (view == null || depth > 24) {
            return;
        }
        if (TAG_GLASS.equals(view.getTag()) || TAG_BACKGROUND.equals(view.getTag()) || view instanceof ChatGlassView) {
            return;
        }
        // X.4w3.SwipeRefreshLayout.setEnabled(false) -> X.4w3.A07() calls
        // A0A.getBackground().setAlpha(255) on its X.1j6 ImageView. Clearing
        // that ImageView's ShapeDrawable causes NullPointerException in Litho.
        if (view instanceof android.widget.ImageView) {
            return;
        }
        try {
            Drawable background = view.getBackground();
            if (background != null) {
                view.setBackground(null);
            }
            view.setBackgroundColor(Color.TRANSPARENT);
        } catch (Throwable ignored) {
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            try {
                group.setClipChildren(false);
                group.setClipToPadding(false);
            } catch (Throwable ignored) {
            }
            int count = group.getChildCount();
            for (int i = 0; i < count; i++) {
                clearOpaque(group.getChildAt(i), depth + 1);
            }
        }
    }

    // ------------------------------------------------------------------ prefs

    public static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static void setMode(Context context, String mode) {
        if (mode == null) {
            mode = MODE_NONE;
        }
        prefs(context).edit().putString(KEY_MODE, mode).apply();
        reapplyAll();
    }

    public static String mode(Context context) {
        return prefs(context).getString(KEY_MODE, MODE_NONE);
    }

    // ------------------------------------------------------------------ pickers

    public static void startPickImage(Activity activity) {
        startPick(activity, "image/*", REQUEST_IMAGE);
    }

    public static void startPickVideo(Activity activity) {
        startPick(activity, "video/*", REQUEST_VIDEO);
    }

    private static void startPick(Activity activity, String mime, int requestCode) {
        if (activity == null) {
            return;
        }
        try {
            Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            intent.setType(mime);
            intent.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, false);
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            activity.startActivityForResult(intent, requestCode);
        } catch (Throwable ignored) {
            ErrorLog.record("InboxLook.startPick", ignored);
        }
    }

    public static boolean pictureResult(Context context, int requestCode, int resultCode, Intent data) {
        if (requestCode != REQUEST_IMAGE && requestCode != REQUEST_VIDEO) {
            return false;
        }
        try {
            if (resultCode == Activity.RESULT_OK && data != null && data.getData() != null && context != null) {
                Uri uri = data.getData();
                boolean video = requestCode == REQUEST_VIDEO;
                String targetName = video ? VIDEO_FILE : IMAGE_FILE;
                File target = new File(context.getFilesDir(), targetName);
                if (copyUri(context, uri, target)) {
                    SharedPreferences.Editor editor = prefs(context).edit();
                    if (video) {
                        editor.putString(KEY_VIDEO, target.getAbsolutePath());
                    } else {
                        editor.putString(KEY_IMAGE, target.getAbsolutePath());
                    }
                    editor.putString(KEY_MODE, video ? MODE_VIDEO : MODE_IMAGE);
                    editor.apply();
                    reapplyAll();
                }
            }
        } catch (Throwable ignored) {
            ErrorLog.record("InboxLook.pictureResult", ignored);
        }
        return true;
    }

    private static boolean copyUri(Context context, Uri uri, File target) {
        InputStream in = null;
        FileOutputStream out = null;
        try {
            in = context.getContentResolver().openInputStream(uri);
            if (in == null) {
                return false;
            }
            out = new FileOutputStream(target);
            byte[] buffer = new byte[8192];
            int n;
            while ((n = in.read(buffer)) > 0) {
                out.write(buffer, 0, n);
            }
            out.flush();
            try {
                out.getFD().sync();
            } catch (Throwable ignored) {
            }
            return target.isFile() && target.length() > 0;
        } catch (Throwable ignored) {
            ErrorLog.record("InboxLook.copyUri", ignored);
            return false;
        } finally {
            try {
                if (in != null) {
                    in.close();
                }
            } catch (Throwable ignored) {
            }
            try {
                if (out != null) {
                    out.close();
                }
            } catch (Throwable ignored) {
            }
        }
    }

    // ------------------------------------------------------------------ presets

    public static final class Preset {
        public final String name;
        public final int strength;
        public final int scattering;
        public final int transparency;
        public final int depth;
        public final boolean border;

        public Preset(String name, int strength, int scattering, int transparency, int depth, boolean border) {
            this.name = name == null ? "Preset" : name;
            this.strength = strength;
            this.scattering = scattering;
            this.transparency = transparency;
            this.depth = depth;
            this.border = border;
        }

        public String encode() {
            return name.replace('|', ' ').replace(';', ' ')
                    + "|" + strength + "|" + scattering + "|" + transparency + "|" + depth + "|" + border;
        }
    }

    /** Built-in auto suggestions. */
    public static List<Preset> builtInPresets() {
        ArrayList<Preset> list = new ArrayList<Preset>();
        list.add(new Preset("Clear glass", 100, 18, 28, 8, true));
        list.add(new Preset("Frosted", 72, 62, 12, 18, true));
        list.add(new Preset("Deep", 88, 45, 16, 34, true));
        list.add(new Preset("Minimal", 55, 10, 34, 4, false));
        return list;
    }

    /** Built-in suggestions plus editable saved presets. */
    public static List<Preset> suggestions(Context context) {
        ArrayList<Preset> list = new ArrayList<Preset>(builtInPresets());
        list.addAll(customPresets(context));
        return list;
    }

    public static List<Preset> customPresets(Context context) {
        ArrayList<Preset> out = new ArrayList<Preset>();
        String raw = prefs(context).getString(KEY_CUSTOM_PRESETS, "");
        if (raw == null || raw.isEmpty()) {
            return out;
        }
        for (String part : raw.split(";")) {
            Preset preset = parse(part);
            if (preset != null) {
                out.add(preset);
            }
        }
        return out;
    }

    private static Preset parse(String part) {
        if (part == null || part.isEmpty()) {
            return null;
        }
        String[] f = part.split("\\|");
        if (f.length < 6) {
            return null;
        }
        try {
            return new Preset(f[0], Integer.parseInt(f[1]), Integer.parseInt(f[2]),
                    Integer.parseInt(f[3]), Integer.parseInt(f[4]), Boolean.parseBoolean(f[5]));
        } catch (Throwable ignored) {
            return null;
        }
    }

    public static void savePreset(Context context, String name) {
        SharedPreferences prefs = prefs(context);
        Preset preset = currentPreset(context, name == null || name.isEmpty() ? "Custom" : name);
        List<Preset> custom = customPresets(context);
        custom.removeIf(new java.util.function.Predicate<Preset>() {
            @Override
            public boolean test(Preset p) {
                return p.name.equals(preset.name);
            }
        });
        custom.add(preset);
        StringBuilder encoded = new StringBuilder();
        for (Preset p : custom) {
            if (encoded.length() > 0) {
                encoded.append(';');
            }
            encoded.append(p.encode());
        }
        prefs.edit().putString(KEY_CUSTOM_PRESETS, encoded.toString()).putString(KEY_PRESET, preset.name).apply();
    }

    public static Preset currentPreset(Context context, String name) {
        SharedPreferences p = prefs(context);
        return new Preset(name,
                clamp(p.getInt(KEY_STRENGTH, DEFAULT_STRENGTH), 0, 100),
                clamp(p.getInt(KEY_SCATTERING, DEFAULT_SCATTERING), 0, 100),
                clamp(p.getInt(KEY_TRANSPARENCY, DEFAULT_TRANSPARENCY), 0, 90),
                clamp(p.getInt(KEY_DEPTH, DEFAULT_DEPTH), 0, 100),
                p.getBoolean(KEY_BORDER, DEFAULT_BORDER));
    }

    public static void applyPreset(Context context, Preset preset) {
        if (context == null || preset == null) {
            return;
        }
        prefs(context).edit()
                .putInt(KEY_STRENGTH, clamp(preset.strength, 0, 100))
                .putInt(KEY_SCATTERING, clamp(preset.scattering, 0, 100))
                .putInt(KEY_TRANSPARENCY, clamp(preset.transparency, 0, 90))
                .putInt(KEY_DEPTH, clamp(preset.depth, 0, 100))
                .putBoolean(KEY_BORDER, preset.border)
                .putString(KEY_PRESET, preset.name)
                .apply();
        reapplyAll();
    }

    /** Restore one slider to its default. */
    public static void resetDefault(Context context, String key, int defaultValue) {
        prefs(context).edit().putInt(key, defaultValue).apply();
        reapplyAll();
    }

    public static int defaultFor(String key) {
        if (KEY_SCATTERING.equals(key)) {
            return DEFAULT_SCATTERING;
        }
        if (KEY_TRANSPARENCY.equals(key)) {
            return DEFAULT_TRANSPARENCY;
        }
        if (KEY_DEPTH.equals(key)) {
            return DEFAULT_DEPTH;
        }
        return DEFAULT_STRENGTH;
    }

    // ------------------------------------------------------------------ Studio UI

    public static void addStudioSection(SettingsActivity activity, LinearLayout parent) {
        if (activity == null || parent == null) {
            return;
        }
        try {
            final SettingsUi ui = activity.ui;
            final Context context = activity;
            final boolean vietnamese = activity.text != null && activity.text.isVietnamese();
            final SharedPreferences prefs = prefs(context);

            final LinearLayout section = section(ui, parent,
                    vietnamese ? "Nền & Liquid Glass danh sách chat" : "Chat list background & Liquid Glass",
                    vietnamese ? "Chọn ảnh, video hoặc Liquid Glass; chỉnh kính và preset."
                            : "Choose image, video or Liquid Glass; adjust glass and presets.");

            // Mode buttons.
            LinearLayout modes = ui.row();
            modes.addView(modeButton(ui, prefs, context, MODE_NONE, vietnamese ? "Không" : "None"), rowParams(ui));
            modes.addView(modeButton(ui, prefs, context, MODE_IMAGE, vietnamese ? "Ảnh" : "Image"), rowParams(ui));
            modes.addView(modeButton(ui, prefs, context, MODE_VIDEO, vietnamese ? "Video" : "Video"), rowParams(ui));
            modes.addView(modeButton(ui, prefs, context, MODE_GLASS, "Liquid Glass"), rowParams(ui));
            ui.add(section, modes, 8);

            // Pickers.
            LinearLayout pickers = ui.row();
            Button pickImage = ui.button(vietnamese ? "Chọn ảnh" : "Choose image");
            Button pickVideo = ui.button(vietnamese ? "Chọn video" : "Choose video");
            pickers.addView(pickImage, rowParams(ui));
            pickers.addView(pickVideo, rowParams(ui));
            ui.add(section, pickers, 8);
            pickImage.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startPickImage(activity);
                }
            });
            pickVideo.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    startPickVideo(activity);
                }
            });

            // Border toggle for Liquid Glass.
            LinearLayout borderRow = ui.row();
            TextView borderLabel = ui.text(vietnamese ? "Viền kính" : "Glass border", 15, ui.text, false);
            borderRow.addView(borderLabel, new LinearLayout.LayoutParams(0, -2, 1.0f));
            final Switch borderSwitch = ui.toggle(KEY_BORDER, vietnamese ? "Viền kính" : "Glass border", "",
                    prefs.getBoolean(KEY_BORDER, DEFAULT_BORDER));
            borderRow.addView(borderSwitch);
            borderLabel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    borderSwitch.toggle();
                }
            });
            borderSwitch.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    prefs.edit().putBoolean(KEY_BORDER, isChecked).apply();
                    reapplyAll();
                }
            });
            ui.add(section, borderRow, 8);

            // Sliders with per-slider restore-default.
            addSlider(ui, section, context, prefs, KEY_STRENGTH,
                    vietnamese ? "Độ mạnh kính" : "Glass strength", 0, 100, DEFAULT_STRENGTH, "%", vietnamese);
            addSlider(ui, section, context, prefs, KEY_SCATTERING,
                    vietnamese ? "Phân tán / khúc xạ" : "Scattering / refraction", 0, 100, DEFAULT_SCATTERING, "%", vietnamese);
            addSlider(ui, section, context, prefs, KEY_TRANSPARENCY,
                    vietnamese ? "Độ trong suốt" : "Transparency", 0, 90, DEFAULT_TRANSPARENCY, "%", vietnamese);
            addSlider(ui, section, context, prefs, KEY_DEPTH,
                    vietnamese ? "Độ sâu" : "Depth", 0, 100, DEFAULT_DEPTH, "%", vietnamese);

            // Editable presets / auto suggestions.
            ui.add(section, ui.text(vietnamese ? "Preset & gợi ý tự động" : "Presets & auto suggestions",
                    15, ui.heading, true), 10);
            LinearLayout suggestions = ui.column();
            for (Preset preset : suggestions(context)) {
                final Preset finalPreset = preset;
                Button button = ui.button(preset.name + "  ·  " + preset.strength + "/" + preset.scattering + "/" + preset.transparency + "/" + preset.depth);
                button.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        applyPreset(context, finalPreset);
                    }
                });
                ui.add(suggestions, button, 5);
            }
            ui.add(section, suggestions, 4);

            Button savePreset = ui.button(vietnamese ? "Lưu preset hiện tại" : "Save current preset");
            savePreset.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    savePreset(context, (vietnamese ? "Tùy chỉnh " : "Custom ") + (customPresets(context).size() + 1));
                }
            });
            ui.add(section, savePreset, 8);

            Button resetAll = ui.button(vietnamese ? "Khôi phục mặc định kính" : "Restore glass defaults");
            resetAll.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    prefs.edit()
                            .putInt(KEY_STRENGTH, DEFAULT_STRENGTH)
                            .putInt(KEY_SCATTERING, DEFAULT_SCATTERING)
                            .putInt(KEY_TRANSPARENCY, DEFAULT_TRANSPARENCY)
                            .putInt(KEY_DEPTH, DEFAULT_DEPTH)
                            .putBoolean(KEY_BORDER, DEFAULT_BORDER)
                            .apply();
                    reapplyAll();
                }
            });
            ui.add(section, resetAll, 6);
        } catch (Throwable ignored) {
            ErrorLog.record("InboxLook.addStudioSection", ignored);
        }
    }

    private static Button modeButton(SettingsUi ui, final SharedPreferences prefs, final Context context,
                                     final String mode, String label) {
        Button button = ui.button(label);
        button.setMinWidth(0);
        button.setMinimumWidth(0);
        button.setPadding(ui.dp(6), ui.dp(6), ui.dp(6), ui.dp(6));
        styleSelected(ui, button, prefs.getString(KEY_MODE, MODE_NONE).equals(mode));
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefs.edit().putString(KEY_MODE, mode).apply();
                reapplyAll();
                if (v instanceof Button) {
                    styleSelected(ui, (Button) v, true);
                }
            }
        });
        return button;
    }

    private static void styleSelected(SettingsUi ui, Button button, boolean selected) {
        button.setSelected(selected);
        button.setTextColor(selected ? ui.onAccent : ui.text);
        button.setBackground(ui.interactive(selected ? ui.accentFill : ui.card, 0, 22));
    }

    private static void addSlider(SettingsUi ui, LinearLayout section, final Context context,
                                  final SharedPreferences prefs, final String key, String label,
                                  int min, int max, final int defaultValue, String unit, boolean vietnamese) {
        LinearLayout header = ui.row();
        header.addView(ui.text(label, 14, ui.text, false), new LinearLayout.LayoutParams(0, -2, 1.0f));
        final TextView value = ui.text("", 13, ui.accent, true);
        header.addView(value);
        Button reset = ui.button(vietnamese ? "Khôi phục" : "Reset");
        reset.setMinWidth(0);
        reset.setMinimumWidth(0);
        reset.setPadding(ui.dp(8), ui.dp(4), ui.dp(8), ui.dp(4));
        header.addView(reset);
        ui.add(section, header, 8);

        final StudioControls.GlassSlider slider = new StudioControls.GlassSlider(context, ui);
        slider.setTag("inbox_" + key);
        slider.setMin(min);
        slider.setMax(max);
        slider.setContentDescription(label);
        final int current = clamp(prefs.getInt(key, defaultValue), min, max);
        slider.setProgress(current);
        value.setText(current + unit);
        slider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            private boolean dragging;

            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                value.setText(progress + unit);
                if (fromUser) {
                    if (!dragging) {
                        write(progress);
                    }
                    reapplyAll();
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {
                dragging = true;
            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {
                dragging = false;
                write(seekBar.getProgress());
            }

            private void write(int progress) {
                if (prefs.getInt(key, defaultValue) != progress) {
                    prefs.edit().putInt(key, progress).apply();
                }
                reapplyAll();
            }
        });
        ui.add(section, slider, 0);

        reset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                prefs.edit().putInt(key, defaultValue).apply();
                slider.setProgress(defaultValue);
                value.setText(defaultValue + unit);
                reapplyAll();
            }
        });
    }

    private static LinearLayout section(SettingsUi ui, LinearLayout parent, String title, String subtitle) {
        LinearLayout panel = ui.panel();
        panel.setClipChildren(false);
        panel.setClipToPadding(false);
        ui.add(panel, ui.text(title, 17, ui.text, true), 0);
        if (subtitle != null && !subtitle.isEmpty()) {
            ui.add(panel, ui.text(subtitle, 12, ui.muted, false), 3);
        }
        ui.add(parent, panel, 14);
        return panel;
    }

    private static LinearLayout.LayoutParams rowParams(SettingsUi ui) {
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, -2, 1.0f);
        params.leftMargin = ui.dp(3);
        params.rightMargin = ui.dp(3);
        return params;
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }

    // ------------------------------------------------------------------ glass view

    public static final class ChatGlassView extends View {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final RectF rect = new RectF();

        public ChatGlassView(Context context) {
            super(context);
            setWillNotDraw(false);
            setBackgroundColor(Color.TRANSPARENT);
            try {
                setLayerType(View.LAYER_TYPE_SOFTWARE, null);
            } catch (Throwable ignored) {
            }
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            int width = getWidth();
            int height = getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            SharedPreferences prefs = prefs(getContext());
            int strength = clamp(prefs.getInt(KEY_STRENGTH, DEFAULT_STRENGTH), 0, 100);
            int scattering = clamp(prefs.getInt(KEY_SCATTERING, DEFAULT_SCATTERING), 0, 100);
            int transparency = clamp(prefs.getInt(KEY_TRANSPARENCY, DEFAULT_TRANSPARENCY), 0, 90);
            int depth = clamp(prefs.getInt(KEY_DEPTH, DEFAULT_DEPTH), 0, 100);
            boolean border = prefs.getBoolean(KEY_BORDER, DEFAULT_BORDER);

            int alpha = clamp((100 - transparency) * 255 / 100 * strength / 100, 18, 235);
            float radius = Math.max(width, height) * 0.04f + depth * 0.4f;
            rect.set(0, 0, width, height);

            // Glass tint.
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(Color.argb(alpha / 3, 255, 255, 255));
            paint.setShader(new LinearGradient(0, 0, width, height,
                    Color.argb(alpha / 2, 255, 255, 255),
                    Color.argb(alpha / 4, 235, 245, 255),
                    Shader.TileMode.CLAMP));
            canvas.drawRoundRect(rect, radius, radius, paint);
            paint.setShader(null);

            // Depth: subtle dark edge + shadow.
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(Color.argb(clamp(depth * 40 / 100, 0, 90), 0, 0, 0));
            canvas.drawRoundRect(new RectF(0, height * 0.35f, width, height), radius, radius, paint);
            if (depth > 0) {
                paint.setShadowLayer(depth * 0.5f, 0, depth * 0.15f, Color.argb(80, 0, 0, 0));
            } else {
                paint.clearShadowLayer();
            }

            // Scattering / refraction: light speckle and sheen.
            int speckles = clamp(scattering * 24 / 100, 0, 24);
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(Color.argb(clamp(scattering * 90 / 100, 0, 110), 255, 255, 255));
            for (int i = 0; i < speckles; i++) {
                float x = (float) (((i * 73 + scattering * 17) % Math.max(1, width)));
                float y = (float) (((i * 131 + scattering * 29) % Math.max(1, height)));
                canvas.drawCircle(x, y, 1.2f + scattering / 50f, paint);
            }
            paint.clearShadowLayer();

            // Border.
            if (border) {
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(1.5f + depth / 50f);
                paint.setColor(Color.argb(clamp(120 + strength / 2, 120, 200), 255, 255, 255));
                canvas.drawRoundRect(rect, radius, radius, paint);
                paint.setStyle(Paint.Style.FILL);
            }
        }
    }
}
