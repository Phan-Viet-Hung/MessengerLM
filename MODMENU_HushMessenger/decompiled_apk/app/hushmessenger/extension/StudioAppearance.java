package app.hushmessenger.extension;

import android.R;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.Shader;
import android.os.Build;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes17.dex */
final class StudioAppearance {
    static final String AUTO_COMPACT = "auto_compact";
    static final String ENABLED = "glass";
    static final String STORE = "messengerlm_studio";
    static final int[] DEFAULT = {18, 7, 100, 88, 64, 8};
    static final String OPACITY = "opacity";
    static final String BLUR = "blur";
    static final String REFRACTION = "refraction";
    static final String WIDTH = "width";
    static final String HEIGHT = "height";
    static final String GAP = "gap";
    private static final String[] KEYS = {OPACITY, BLUR, REFRACTION, WIDTH, HEIGHT, GAP};
    private static final String[] ICONS = {"app.messengerlm.LaunchDefault", "app.messengerlm.LaunchMoon", "app.messengerlm.LaunchSun"};
    private static final String[] ICON_NAMES = {"Mặc định", "La bàn", "Thư"};
    private static final int[][] PRESETS = {new int[]{7, 2, 125}, new int[]{18, 7, 100}, new int[]{34, 14, 85}};
    private static final String[] CAPTIONS_EN = {"Tint opacity", "Blur", "Refraction", "Width", "Height", "Bottom gap"};
    private static final String[] CAPTIONS = {"Độ đục", "Độ mờ", "Khúc xạ", "Chiều rộng", "Chiều cao", "Khoảng cách đáy"};
    private static final String[] UNITS = {"%", " dp", "%", "%", " dp", " dp"};
    private static final int[] MIN = {0, 0, 30, 75, 48, 0};
    private static final int[] MAX = {75, 22, 180, 98, 72, 20};

    private StudioAppearance() {
    }

    static SharedPreferences prefs(Context context) {
        return context.getSharedPreferences(STORE, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v5, types: [android.view.View, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r15v3, types: [app.hushmessenger.extension.LiquidGlassTabsView] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r1v10, types: [android.view.View, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r30v0, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, app.hushmessenger.extension.LiquidGlassTabsView] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [app.hushmessenger.extension.SettingsUi] */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.widget.LinearLayout] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static void build(SettingsActivity settingsActivity, LinearLayout linearLayout) {
        String[] strArr;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        final SettingsActivity settingsActivity2 = settingsActivity;
        final ?? r7 = settingsActivity2.ui;
        SharedPreferences sharedPreferencesPrefs = prefs(settingsActivity);
        boolean zIsVietnamese = settingsActivity2.text.isVietnamese();
        String[] strArr2 = zIsVietnamese ? CAPTIONS : CAPTIONS_EN;
        LinearLayout linearLayoutColumn = r7.column();
        ?? r13 = 0;
        linearLayoutColumn.setClipChildren(false);
        int i = -1;
        linearLayout.addView(linearLayoutColumn, 0, new LinearLayout.LayoutParams(-1, -2));
        ?? Section = section(r7, linearLayoutColumn, zIsVietnamese ? "Thanh điều hướng" : "Tab bar", 0);
        final int[] iArr = new int[KEYS.length];
        int i2 = 0;
        while (true) {
            strArr = KEYS;
            if (i2 >= strArr.length) {
                break;
            }
            iArr[i2] = sharedPreferencesPrefs.getInt(strArr[i2], DEFAULT[i2]);
            i2++;
            i = i;
            r13 = 0;
            settingsActivity2 = settingsActivity;
        }
        ?? frameLayout = new FrameLayout(settingsActivity2);
        frameLayout.setBackground(r7.shape(r7.card, r13, 18));
        frameLayout.setClipToOutline(true);
        final PreviewScene previewScene = new PreviewScene(settingsActivity2);
        frameLayout.addView(previewScene, new FrameLayout.LayoutParams(i, i));
        final ?? liquidGlassTabsView = new LiquidGlassTabsView(settingsActivity2);
        liquidGlassTabsView.setLightTheme(r7.light);
        if (zIsVietnamese) {
            str = "Đoạn chat";
            str2 = "Mọi người";
        } else {
            str = "Chats";
            str2 = "People";
        }
        final String[] strArr3 = {str, str2, "Menu"};
        final String[] strArr4 = {"CHAT", "PEOPLE", "MENU"};
        liquidGlassTabsView.bind(new LiquidGlassTabsView.BackdropHost() { // from class: app.hushmessenger.extension.StudioAppearance.1
            @Override // app.hushmessenger.extension.LiquidGlassTabsView.BackdropHost
            public int selectedGlowColor() {
                return r7.accent;
            }

            @Override // app.hushmessenger.extension.LiquidGlassTabsView.BackdropHost
            public void drawLiveSource(View view, Canvas canvas) {
                previewScene.drawBehind(view, canvas, iArr[1]);
            }
        }, new LiquidGlassTabsView.TabIconRenderer() { // from class: app.hushmessenger.extension.StudioAppearance$$ExternalSyntheticLambda4
            @Override // app.hushmessenger.extension.LiquidGlassTabsView.TabIconRenderer
            public final void drawIcon(Canvas canvas, int i3, float f, float f2, float f3, int i4, Paint paint) {
                StudioTabIcons.draw(canvas, strArr4[i3], f, f2, f3, i4, paint);
            }
        }, new IntConsumer() { // from class: app.hushmessenger.extension.StudioAppearance$$ExternalSyntheticLambda6
            @Override // java.util.function.IntConsumer
            public final void accept(int i3) {
                liquidGlassTabsView.setTabs(strArr3, true, i3, false);
            }
        }, null);
        liquidGlassTabsView.setTabs(strArr3, true, r13, true);
        liquidGlassTabsView.setTag("glass_preview");
        liquidGlassTabsView.setContentDescription(zIsVietnamese ? "Kéo để thử thanh kính" : "Drag to preview the glass bar");
        frameLayout.addView(liquidGlassTabsView, new FrameLayout.LayoutParams(-1, r7.dp(122), 17));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, r7.dp(150));
        layoutParams.topMargin = r7.dp(12);
        Section.addView(frameLayout, layoutParams);
        previewScene.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: app.hushmessenger.extension.StudioAppearance$$ExternalSyntheticLambda7
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                liquidGlassTabsView.invalidateBackdrop();
            }
        });
        ?? Row = r7.row();
        Row.setClipChildren(r13);
        if (zIsVietnamese) {
            str3 = "Mặc định";
            str4 = "Mờ";
            str5 = "Trong";
        } else {
            str3 = "Default";
            str4 = "Frosted";
            str5 = "Clear";
        }
        String[] strArr5 = {str5, str3, str4};
        final Button[] buttonArr = new Button[PRESETS.length];
        SeekBar[] seekBarArr = new SeekBar[strArr.length];
        Runnable runnable = new Runnable() { // from class: app.hushmessenger.extension.StudioAppearance$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                StudioAppearance.lambda$3(liquidGlassTabsView, iArr, r7, buttonArr);
            }
        };
        ?? r2 = r13;
        ?? r6 = liquidGlassTabsView;
        while (r2 < strArr5.length) {
            final Runnable runnable2 = runnable;
            final SeekBar[] seekBarArr2 = seekBarArr;
            PreviewScene previewScene2 = previewScene;
            final int[] iArr2 = iArr;
            LinearLayout linearLayout2 = linearLayoutColumn;
            final SharedPreferences sharedPreferences = sharedPreferencesPrefs;
            ?? r15 = r6;
            final int[] iArr3 = PRESETS[r2];
            Button button = r7.button(strArr5[r2]);
            buttonArr[r2] = button;
            button.setTextSize(13.0f);
            button.setMinimumWidth(0);
            button.setMinWidth(0);
            button.setPadding(r7.dp(2), 0, r7.dp(2), 0);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, r7.dp(46), 1.0f);
            if (r2 > 0) {
                layoutParams2.setMarginStart(r7.dp(6));
            }
            Row.addView(button, layoutParams2);
            button.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.StudioAppearance$$ExternalSyntheticLambda9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StudioAppearance.lambda$4(sharedPreferences, iArr3, iArr2, seekBarArr2, runnable2, view);
                }
            });
            r6 = r15;
            buttonArr = buttonArr;
            linearLayoutColumn = linearLayout2;
            runnable = runnable2;
            iArr = iArr2;
            seekBarArr = seekBarArr2;
            previewScene = previewScene2;
            sharedPreferencesPrefs = sharedPreferences;
            settingsActivity2 = settingsActivity;
            r2 = (r2 == true ? 1 : 0) + 1;
        }
        r7.add(Section, Row, 10);
        LinearLayout linearLayoutSection = section(r7, linearLayoutColumn, zIsVietnamese ? "Điều chỉnh kính" : "Glass settings", 14);
        LinearLayout linearLayoutColumn2 = r7.column();
        LinearLayout linearLayoutColumn3 = r7.column();
        LinearLayout linearLayoutRow = r7.row();
        LinearLayout linearLayout3 = linearLayoutColumn3;
        Runnable runnable3 = runnable;
        linearLayoutRow.setPadding(r7.dp(2), r7.dp(2), r7.dp(2), r7.dp(2));
        linearLayoutRow.setBackground(r7.shape(r7.infoSurface, 0, 16));
        final Button button2 = r7.button(zIsVietnamese ? "Chất kính" : "Material");
        final Button button3 = r7.button(zIsVietnamese ? "Kích thước" : "Size");
        Button[] buttonArr2 = {button2, button3};
        int i3 = 0;
        ?? r8 = r6;
        while (i3 < 2) {
            SeekBar[] seekBarArr3 = seekBarArr;
            LinearLayout linearLayout4 = linearLayout3;
            Runnable runnable4 = runnable3;
            int[] iArr4 = iArr;
            LinearLayout linearLayout5 = linearLayoutRow;
            Button button4 = buttonArr2[i3];
            button4.setMinWidth(0);
            button4.setMinimumWidth(0);
            button4.setPadding(r7.dp(4), 0, r7.dp(4), 0);
            linearLayout5.addView(button4, new LinearLayout.LayoutParams(0, -2, 1.0f));
            i3++;
            settingsActivity2 = settingsActivity;
            linearLayoutRow = linearLayout5;
            iArr = iArr4;
            seekBarArr = seekBarArr3;
            previewScene = previewScene;
            linearLayoutColumn2 = linearLayoutColumn2;
            runnable3 = runnable4;
            linearLayout3 = linearLayout4;
            sharedPreferencesPrefs = sharedPreferencesPrefs;
            r8 = r8;
        }
        final LinearLayout linearLayout6 = linearLayout3;
        final Runnable runnable5 = runnable3;
        final int[] iArr5 = iArr;
        final LinearLayout linearLayout7 = linearLayoutColumn2;
        SeekBar[] seekBarArr4 = seekBarArr;
        PreviewScene previewScene3 = previewScene;
        LinearLayout linearLayout8 = linearLayoutColumn2;
        SharedPreferences sharedPreferences2 = sharedPreferencesPrefs;
        final ?? r16 = r8;
        final Runnable runnable6 = new Runnable() { // from class: app.hushmessenger.extension.StudioAppearance$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                StudioAppearance.lambda$5(button3, linearLayout7, linearLayout6, button2, r7);
            }
        };
        button2.setSelected(!settingsActivity2.studioSizing);
        button3.setSelected(settingsActivity2.studioSizing);
        button2.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.StudioAppearance$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudioAppearance.lambda$6(settingsActivity2, button2, button3, runnable6, view);
            }
        });
        button3.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.StudioAppearance$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudioAppearance.lambda$7(settingsActivity2, button2, button3, runnable6, view);
            }
        });
        r7.add(linearLayoutSection, linearLayoutRow, 8);
        int i4 = 3;
        r7.add(linearLayoutSection, linearLayout8, 3);
        LinearLayout linearLayout9 = linearLayout6;
        r7.add(linearLayoutSection, linearLayout9, 3);
        runnable6.run();
        int i5 = 0;
        while (true) {
            String[] strArr6 = KEYS;
            if (i5 >= strArr6.length) {
                break;
            }
            PreviewScene previewScene4 = previewScene3;
            final SharedPreferences sharedPreferences3 = sharedPreferences2;
            LinearLayout linearLayout10 = i5 < i4 ? linearLayout8 : linearLayout9;
            LinearLayout linearLayoutRow2 = r7.row();
            linearLayoutRow2.addView(r7.text(strArr2[i5], 14, r7.text, false), new LinearLayout.LayoutParams(0, -2, 1.0f));
            final TextView textViewText = r7.text("", 13, r7.accent, true);
            linearLayoutRow2.addView(textViewText);
            r7.add(linearLayout10, linearLayoutRow2, 9);
            StudioControls.GlassSlider glassSlider = new StudioControls.GlassSlider(settingsActivity2, r7);
            seekBarArr4[i5] = glassSlider;
            glassSlider.setTag("glass_" + strArr6[i5]);
            glassSlider.setMin(MIN[i5]);
            glassSlider.setMax(MAX[i5]);
            glassSlider.setContentDescription(strArr2[i5]);
            glassSlider.setProgress(iArr5[i5]);
            textViewText.setText(glassSlider.getProgress() + UNITS[i5]);
            previewScene3 = previewScene4;
            final int i6 = i5;
            glassSlider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: app.hushmessenger.extension.StudioAppearance.2
                private boolean dragging;

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar, int i7, boolean z) {
                    textViewText.setText(i7 + StudioAppearance.UNITS[i6]);
                    if (z) {
                        iArr5[i6] = i7;
                        if (!this.dragging) {
                            write();
                        }
                        r16.removeCallbacks(runnable5);
                        r16.postOnAnimation(runnable5);
                    }
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar) {
                    this.dragging = true;
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar) {
                    this.dragging = false;
                    write();
                }

                private void write() {
                    if (sharedPreferences3.getInt(StudioAppearance.KEYS[i6], StudioAppearance.DEFAULT[i6]) != iArr5[i6]) {
                        SharedPreferences.Editor editorEdit = sharedPreferences3.edit();
                        String[] strArr7 = StudioAppearance.KEYS;
                        int i7 = i6;
                        editorEdit.putInt(strArr7[i7], iArr5[i7]).apply();
                    }
                }
            });
            r7.add(linearLayout10, glassSlider, 0);
            i5++;
            settingsActivity2 = settingsActivity;
            linearLayoutColumn = linearLayoutColumn;
            linearLayout9 = linearLayout9;
            linearLayout8 = linearLayout8;
            i4 = 3;
            sharedPreferences2 = sharedPreferences3;
        }
        LinearLayout linearLayoutSection2 = section(r7, linearLayoutColumn, zIsVietnamese ? "Hiển thị" : "Display", 14);
        addToggle(r7, linearLayoutSection2, sharedPreferences2, ENABLED, "Thanh tab Liquid Glass", new Consumer() { // from class: app.hushmessenger.extension.StudioAppearance$$ExternalSyntheticLambda13
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                r16.setAlpha(((Boolean) obj).booleanValue() ? 1.0f : 0.42f);
            }
        });
        SharedPreferences sharedPreferences4 = sharedPreferences2;
        r16.setAlpha(sharedPreferences4.getBoolean(ENABLED, true) ? 1.0f : 0.42f);
        final PreviewScene previewScene5 = previewScene3;
        addToggle(r7, linearLayoutSection2, sharedPreferences4, AUTO_COMPACT, zIsVietnamese ? "Thu chữ khi cuộn" : "Hide labels while scrolling", new Consumer() { // from class: app.hushmessenger.extension.StudioAppearance$$ExternalSyntheticLambda14
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                StudioAppearance.lambda$9(r16, previewScene5, (Boolean) obj);
            }
        });
        if (!launcherChoices(settingsActivity).isEmpty()) {
            Button button5 = r7.button(zIsVietnamese ? "Đổi biểu tượng ứng dụng" : "Change app icon");
            button5.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.StudioAppearance$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StudioAppearance.showIcons(settingsActivity2);
                }
            });
            r7.add(linearLayoutSection2, button5, 10);
        }
        runnable5.run();
    }

    static /* synthetic */ void lambda$3(LiquidGlassTabsView liquidGlassTabsView, int[] iArr, SettingsUi settingsUi, Button[] buttonArr) {
        liquidGlassTabsView.setDockWidthPercent(iArr[3]);
        liquidGlassTabsView.setDockMetrics(iArr[4], 0, 0);
        liquidGlassTabsView.setTintOpacity(iArr[0]);
        liquidGlassTabsView.setOpticsStrength(iArr[2] / 100.0f);
        liquidGlassTabsView.setTranslationY((-settingsUi.dp(iArr[5] - DEFAULT[5])) * 0.65f);
        liquidGlassTabsView.invalidateBackdrop();
        for (int i = 0; i < buttonArr.length; i++) {
            boolean z = true;
            for (int i2 = 0; i2 < 3; i2++) {
                z &= iArr[i2] == PRESETS[i][i2];
            }
            Button button = buttonArr[i];
            if (button != null && (button.isSelected() != z || button.getTag() == null)) {
                button.setTag("preset_" + i);
                button.setSelected(z);
                button.setTextColor(z ? settingsUi.onAccent : settingsUi.text);
                button.setBackground(settingsUi.interactive(z ? settingsUi.accentFill : settingsUi.card, 0, 22));
            }
        }
    }

    static /* synthetic */ void lambda$4(SharedPreferences sharedPreferences, int[] iArr, int[] iArr2, SeekBar[] seekBarArr, Runnable runnable, View view) {
        sharedPreferences.edit().putInt(OPACITY, iArr[0]).putInt(BLUR, iArr[1]).putInt(REFRACTION, iArr[2]).apply();
        for (int i = 0; i < 3; i++) {
            iArr2[i] = iArr[i];
            seekBarArr[i].setProgress(iArr[i]);
        }
        runnable.run();
    }

    static /* synthetic */ void lambda$5(Button button, LinearLayout linearLayout, LinearLayout linearLayout2, Button button2, SettingsUi settingsUi) {
        boolean zIsSelected = button.isSelected();
        linearLayout.setVisibility(zIsSelected ? 8 : 0);
        linearLayout2.setVisibility(zIsSelected ? 0 : 8);
        Button[] buttonArr = {button2, button};
        for (int i = 0; i < 2; i++) {
            Button button3 = buttonArr[i];
            button3.setTextColor(button3.isSelected() ? settingsUi.onAccent : settingsUi.text);
            button3.setBackground(settingsUi.interactive(button3.isSelected() ? settingsUi.accentFill : 0, 0, 14));
        }
    }

    static /* synthetic */ void lambda$6(SettingsActivity settingsActivity, Button button, Button button2, Runnable runnable, View view) {
        settingsActivity.studioSizing = false;
        button.setSelected(true);
        button2.setSelected(false);
        runnable.run();
    }

    static /* synthetic */ void lambda$7(SettingsActivity settingsActivity, Button button, Button button2, Runnable runnable, View view) {
        settingsActivity.studioSizing = true;
        button.setSelected(false);
        button2.setSelected(true);
        runnable.run();
    }

    static /* synthetic */ void lambda$9(final LiquidGlassTabsView liquidGlassTabsView, PreviewScene previewScene, Boolean bool) {
        liquidGlassTabsView.setCollapsed(bool.booleanValue());
        liquidGlassTabsView.removeCallbacks(previewScene.expand);
        previewScene.expand = new Runnable() { // from class: app.hushmessenger.extension.StudioAppearance$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                liquidGlassTabsView.setCollapsed(false);
            }
        };
        liquidGlassTabsView.postDelayed(previewScene.expand, 950L);
    }

    private static LinearLayout section(SettingsUi settingsUi, LinearLayout linearLayout, String str, int i) {
        LinearLayout linearLayoutPanel = settingsUi.panel();
        linearLayoutPanel.setClipChildren(false);
        settingsUi.add(linearLayoutPanel, settingsUi.text(str, 17, settingsUi.text, true), 0);
        settingsUi.add(linearLayout, linearLayoutPanel, i);
        return linearLayoutPanel;
    }

    private static void addToggle(SettingsUi settingsUi, LinearLayout linearLayout, final SharedPreferences sharedPreferences, final String str, String str2, final Consumer<Boolean> consumer) {
        LinearLayout linearLayoutRow = settingsUi.row();
        TextView textViewText = settingsUi.text(str2, 15, settingsUi.text, false);
        linearLayoutRow.addView(textViewText, new LinearLayout.LayoutParams(0, -2, 1.0f));
        final Switch r10 = settingsUi.toggle(str, str2, "", sharedPreferences.getBoolean(str, true));
        r10.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: app.hushmessenger.extension.StudioAppearance$$ExternalSyntheticLambda2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                StudioAppearance.lambda$12(sharedPreferences, str, consumer, compoundButton, z);
            }
        });
        linearLayoutRow.addView(r10);
        textViewText.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.StudioAppearance$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r10.toggle();
            }
        });
        settingsUi.add(linearLayout, linearLayoutRow, 5);
    }

    static /* synthetic */ void lambda$12(SharedPreferences sharedPreferences, String str, Consumer consumer, CompoundButton compoundButton, boolean z) {
        sharedPreferences.edit().putBoolean(str, z).apply();
        consumer.accept(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class PreviewScene extends View {
        private int blurDp;
        private RenderNode blurred;
        private Runnable expand;
        private LinearGradient gradient;
        private final Path outline;
        private final Paint paint;

        static /* synthetic */ void lambda$0() {
        }

        PreviewScene(Context context) {
            super(context);
            this.paint = new Paint(1);
            this.outline = new Path();
            this.blurDp = -1;
            this.expand = new Runnable() { // from class: app.hushmessenger.extension.StudioAppearance$PreviewScene$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    StudioAppearance.PreviewScene.lambda$0();
                }
            };
        }

        @Override // android.view.View
        protected void onSizeChanged(int i, int i2, int i3, int i4) {
            float f = getResources().getDisplayMetrics().density * 18.0f;
            this.outline.rewind();
            this.outline.addRoundRect(new RectF(0.0f, 0.0f, i, i2), f, f, Path.Direction.CW);
            this.gradient = new LinearGradient(0.0f, 0.0f, Math.max(1, i), Math.max(1, i2), new int[]{-13148691, -14171202, -19349}, (float[]) null, Shader.TileMode.CLAMP);
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            int iSave = canvas.save();
            canvas.clipPath(this.outline);
            this.paint.setShader(this.gradient);
            this.paint.setColor(-1);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.paint);
            this.paint.setShader(null);
            this.paint.setColor(950001919);
            canvas.drawCircle(getWidth() * 0.26f, getHeight() * 0.68f, getHeight() * 0.46f, this.paint);
            this.paint.setColor(989852344);
            canvas.drawCircle(getWidth() * 0.77f, getHeight() * 0.23f, getHeight() * 0.54f, this.paint);
            canvas.restoreToCount(iSave);
        }

        void drawBehind(View view, Canvas canvas, int i) {
            if (i > 0 && Build.VERSION.SDK_INT >= 33 && canvas.isHardwareAccelerated()) {
                if (this.blurred == null) {
                    this.blurred = new RenderNode("MessengerLM Studio preview");
                }
                int width = view.getWidth();
                int height = view.getHeight();
                this.blurred.setPosition(0, 0, width, height);
                if (this.blurDp != i) {
                    this.blurDp = i;
                    float f = i * getResources().getDisplayMetrics().density;
                    this.blurred.setRenderEffect(RenderEffect.createBlurEffect(f, f, Shader.TileMode.CLAMP));
                }
                RecordingCanvas recordingCanvasBeginRecording = this.blurred.beginRecording(width, height);
                try {
                    recordingCanvasBeginRecording.translate(-view.getX(), -view.getY());
                    onDraw(recordingCanvasBeginRecording);
                    this.blurred.endRecording();
                    canvas.drawRenderNode(this.blurred);
                    return;
                } catch (Throwable th) {
                    this.blurred.endRecording();
                    throw th;
                }
            }
            int iSave = canvas.save();
            canvas.translate(-view.getX(), -view.getY());
            onDraw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    private static List<ActivityInfo> launcherChoices(Context context) {
        ArrayList arrayList = new ArrayList();
        PackageManager packageManager = context.getPackageManager();
        for (String str : ICONS) {
            try {
                arrayList.add(packageManager.getActivityInfo(new ComponentName(context, str), 512));
            } catch (PackageManager.NameNotFoundException e) {
                return Collections.emptyList();
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void showIcons(final SettingsActivity settingsActivity) {
        List<ActivityInfo> listLauncherChoices = launcherChoices(settingsActivity);
        if (listLauncherChoices.isEmpty()) {
            return;
        }
        PackageManager packageManager = settingsActivity.getPackageManager();
        LinearLayout linearLayout = new LinearLayout(settingsActivity);
        linearLayout.setPadding(settingsActivity.ui.dp(10), settingsActivity.ui.dp(12), settingsActivity.ui.dp(10), settingsActivity.ui.dp(8));
        final AlertDialog alertDialogCreate = new AlertDialog.Builder(settingsActivity, R.style.Theme.Material.Light.Dialog.Alert).setTitle("Đổi biểu tượng ứng dụng").setView(linearLayout).setNegativeButton("Đóng", (DialogInterface.OnClickListener) null).create();
        for (final int i = 0; i < listLauncherChoices.size(); i++) {
            LinearLayout linearLayout2 = new LinearLayout(settingsActivity);
            linearLayout2.setOrientation(1);
            linearLayout2.setGravity(17);
            linearLayout2.setPadding(0, settingsActivity.ui.dp(8), 0, settingsActivity.ui.dp(8));
            linearLayout2.setFocusable(true);
            String[] strArr = ICON_NAMES;
            linearLayout2.setContentDescription(strArr[i]);
            ImageView imageView = new ImageView(settingsActivity);
            imageView.setImageDrawable(listLauncherChoices.get(i).loadIcon(packageManager));
            imageView.setImportantForAccessibility(2);
            linearLayout2.addView(imageView, new LinearLayout.LayoutParams(settingsActivity.ui.dp(50), settingsActivity.ui.dp(50)));
            TextView textView = new TextView(settingsActivity);
            textView.setText(strArr[i]);
            textView.setTextColor(-15130057);
            textView.setImportantForAccessibility(2);
            linearLayout2.addView(textView);
            linearLayout.addView(linearLayout2, new LinearLayout.LayoutParams(0, -2, 1.0f));
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: app.hushmessenger.extension.StudioAppearance$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    StudioAppearance.lambda$14(settingsActivity, i, alertDialogCreate, view);
                }
            });
        }
        alertDialogCreate.show();
    }

    static /* synthetic */ void lambda$14(SettingsActivity settingsActivity, int i, AlertDialog alertDialog, View view) {
        try {
            setIcon(settingsActivity, i);
            HostScreens.refreshShortcuts(settingsActivity);
            alertDialog.dismiss();
        } catch (RuntimeException e) {
            Toast.makeText(settingsActivity, "Chưa đổi được biểu tượng", 0).show();
        }
    }

    private static void setIcon(Context context, int i) {
        PackageManager packageManager = context.getPackageManager();
        int i2 = 0;
        if (Build.VERSION.SDK_INT >= 33) {
            ArrayList arrayList = new ArrayList();
            while (true) {
                String[] strArr = ICONS;
                if (i2 < strArr.length) {
                    arrayList.add(new PackageManager.ComponentEnabledSetting(new ComponentName(context, strArr[i2]), i2 == i ? 1 : 2, 1));
                    i2++;
                } else {
                    packageManager.setComponentEnabledSettings(arrayList);
                    return;
                }
            }
        } else {
            packageManager.setComponentEnabledSetting(new ComponentName(context, ICONS[i]), 1, 1);
            while (true) {
                String[] strArr2 = ICONS;
                if (i2 < strArr2.length) {
                    if (i2 != i) {
                        packageManager.setComponentEnabledSetting(new ComponentName(context, strArr2[i2]), 2, 1);
                    }
                    i2++;
                } else {
                    return;
                }
            }
        }
    }
}
