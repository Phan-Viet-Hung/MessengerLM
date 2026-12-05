package app.hushmessenger.extension;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.text.InputFilter;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes17.dex */
final class SettingsUi {
    static final int CALL_RIPPLE = 1090519039;
    static final int CALL_SCRIM = -434101980;
    static final int CARD_RADIUS = 23;
    static final int RECORDING = -2937041;
    final int accent;
    final int accentFill;
    final int background;
    final int card;
    final Context context;
    final int dialog;
    final int error;
    final int heading;
    final int hint;
    final int iconSurface;
    final int infoBorder;
    final int infoSurface;
    final boolean largeText;
    final boolean light;
    final int line;
    final int muted;
    final int onAccent;
    final int outline;
    final int ripple;
    final int selected;
    final int selectedText;
    final int selection;
    final int surface;
    final int switchOff;
    final int text;
    final int thumb;
    final int track;
    final int warning;
    final int warningBorder;
    final int warningSurface;

    SettingsUi(Context context, boolean z) {
        this(context, z, null);
    }

    SettingsUi(Context context, MessageLogLook messageLogLook) {
        this(context, messageLogLook.light, messageLogLook);
    }

    private SettingsUi(Context context, boolean z, MessageLogLook messageLogLook) {
        int i;
        this.context = context;
        this.light = z;
        boolean z2 = context instanceof SettingsActivity;
        boolean z3 = true;
        boolean z4 = z2 && messageLogLook == null;
        this.background = messageLogLook != null ? messageLogLook.ground : z ? z4 ? -788742 : -854793 : z4 ? -15459806 : -15723752;
        int i2 = -1;
        if (messageLogLook != null) {
            i = messageLogLook.ground;
        } else {
            i = z ? -1 : -14933461;
        }
        this.surface = i;
        this.card = messageLogLook != null ? messageLogLook.raised : this.surface;
        this.dialog = this.surface;
        this.text = messageLogLook != null ? messageLogLook.text : z ? z4 ? -15260878 : -16448251 : -788999;
        this.muted = messageLogLook != null ? messageLogLook.muted : z ? z4 ? -10456441 : -10131605 : -5853250;
        this.hint = messageLogLook != null ? messageLogLook.muted : z ? -9933967 : -7629403;
        this.accent = messageLogLook != null ? messageLogLook.link : z ? -16751392 : -12215809;
        this.heading = this.accent;
        this.accentFill = messageLogLook != null ? messageLogLook.fill : -16226561;
        this.onAccent = messageLogLook != null ? messageLogLook.onFill : -1;
        this.line = messageLogLook != null ? messageLogLook.raised : z ? 409302151 : 810512023;
        this.switchOff = messageLogLook != null ? messageLogLook.muted : z ? -8091764 : -9734780;
        this.outline = this.switchOff;
        this.selected = this.accentFill;
        this.warning = z ? -8892160 : -13209;
        this.warningSurface = z ? -4155 : -13293568;
        this.warningBorder = z ? -862836 : -10729984;
        this.track = half(this.switchOff);
        if (z && !z2) {
            i2 = this.text;
        }
        this.thumb = i2;
        this.ripple = (this.accent & 16777215) | 855638016;
        this.infoSurface = messageLogLook != null ? messageLogLook.raised : z ? -1575937 : -15786962;
        this.iconSurface = this.infoSurface;
        this.infoBorder = messageLogLook != null ? messageLogLook.raised : z ? -3152901 : -14863536;
        this.selectedText = this.onAccent;
        this.error = messageLogLook != null ? messageLogLook.error : z ? -5036514 : -19285;
        this.selection = (this.accent & 16777215) | 1426063360;
        if (context.getResources().getConfiguration().fontScale <= 1.3f && context.getResources().getConfiguration().screenWidthDp >= 360 && !new SettingsText(context).isPseudo()) {
            z3 = false;
        }
        this.largeText = z3;
    }

    int dp(int i) {
        return Math.round(i * this.context.getResources().getDisplayMetrics().density);
    }

    LinearLayout column() {
        LinearLayout linearLayout = new LinearLayout(this.context);
        linearLayout.setOrientation(1);
        return linearLayout;
    }

    LinearLayout row() {
        LinearLayout linearLayout = new LinearLayout(this.context);
        linearLayout.setGravity(16);
        return linearLayout;
    }

    TitleLine titleLine() {
        TitleLine titleLine = new TitleLine(this.context, dp(8), this.largeText);
        titleLine.setGravity(16);
        return titleLine;
    }

    static final class TitleLine extends LinearLayout {
        private TextView badge;
        private final int gap;
        private final boolean stacked;

        TitleLine(Context context, int i, boolean z) {
            super(context);
            this.gap = i;
            this.stacked = z;
            setOrientation(z ? 1 : 0);
        }

        void badge(TextView textView) {
            this.badge = textView;
            textView.setSingleLine(true);
            addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }

        boolean sideBySide() {
            return getOrientation() == 0;
        }

        @Override // android.widget.LinearLayout, android.view.View
        protected void onMeasure(int i, int i2) {
            if (this.badge != null && getChildCount() == 2) {
                int i3 = !this.stacked ? 1 : 0;
                if (i3 != 0 && View.MeasureSpec.getMode(i) != 0) {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                    View childAt = getChildAt(0);
                    childAt.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    this.badge.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    i3 = (childAt.getMeasuredWidth() + this.gap) + this.badge.getMeasuredWidth() > (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight() ? 0 : 1;
                }
                setOrientation(i3 ^ 1);
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.badge.getLayoutParams();
                layoutParams.setMarginStart(i3 != 0 ? this.gap : 0);
                layoutParams.topMargin = i3 == 0 ? this.gap / 2 : 0;
                layoutParams.resolveLayoutDirection(getLayoutDirection());
            }
            super.onMeasure(i, i2);
        }
    }

    TextView text(String str, int i, int i2, boolean z) {
        Typeface typefaceCreate;
        TextView textView = new TextView(this.context);
        textView.setText(str);
        textView.setTextSize(i);
        textView.setTextColor(i2);
        textView.setFontFeatureSettings("kern");
        String str2 = "sans-serif";
        if (this.context instanceof SettingsActivity) {
            typefaceCreate = Typeface.create(Typeface.create("sans-serif", 0), z ? 600 : 400, false);
        } else {
            if (z && i < 18) {
                str2 = "sans-serif-medium";
            }
            typefaceCreate = Typeface.create(str2, (!z || i < 18) ? 0 : 1);
        }
        textView.setTypeface(typefaceCreate);
        textView.setIncludeFontPadding(false);
        textView.setLineSpacing(dp(2), 1.0f);
        return textView;
    }

    TextView title(String str, int i) {
        TextView textViewText = text(str, i, this.text, true);
        ShimmerTitle.wear(textViewText, this.light);
        return textViewText;
    }

    TextView heading(String str) {
        TextView textViewText = text(str.toUpperCase(Locale.ROOT), 12, this.heading, true);
        textViewText.setLetterSpacing(0.055f);
        textViewText.setAccessibilityHeading(true);
        return textViewText;
    }

    GradientDrawable shape(int i, int i2, int i3) {
        return shape(i, i2, i3, 1);
    }

    GradientDrawable shape(int i, int i2, int i3, int i4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(dp(i3));
        if (i2 != 0) {
            gradientDrawable.setStroke(dp(i4), i2);
        }
        return gradientDrawable;
    }

    GradientDrawable paddedShape(int i, int i2, final int i3, final int i4) {
        GradientDrawable gradientDrawable = new GradientDrawable() { // from class: app.hushmessenger.extension.SettingsUi.1
            @Override // android.graphics.drawable.GradientDrawable, android.graphics.drawable.Drawable
            public boolean getPadding(Rect rect) {
                rect.set(i3, i4, i3, i4);
                return true;
            }
        };
        gradientDrawable.setColor(i);
        gradientDrawable.setCornerRadius(dp(i2));
        return gradientDrawable;
    }

    static int half(int i) {
        return ((i >>> 25) << 24) | (16777215 & i);
    }

    static ColorStateList dimmedWhenDisabled(int i) {
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{(16777215 & i) | 1627389952, i});
    }

    Drawable interactive(int i, int i2, int i3) {
        return interactive(i, i2, i3, this.accent);
    }

    Drawable interactive(int i, int i2, int i3, int i4) {
        return interactive(i, i2, i3, i4, 1);
    }

    Drawable interactive(int i, int i2, int i3, int i4, int i5) {
        Drawable drawable;
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (i == this.accentFill) {
            GradientDrawable gradientDrawableShape = shape(i, 0, i3);
            gradientDrawableShape.setStroke(dp(4), this.text);
            GradientDrawable gradientDrawableShape2 = shape(0, 0, Math.max(0, i3 - 2));
            gradientDrawableShape2.setStroke(dp(2), this.selectedText);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gradientDrawableShape, gradientDrawableShape2});
            layerDrawable.setLayerInset(1, dp(2), dp(2), dp(2), dp(2));
            drawable = layerDrawable;
        } else {
            GradientDrawable gradientDrawableShape3 = shape(i, i4, i3);
            gradientDrawableShape3.setStroke(dp(Math.max(2, i5)), i4);
            drawable = gradientDrawableShape3;
        }
        stateListDrawable.addState(new int[]{-16842910}, shape(i == this.accentFill ? (i & 16777215) | 1627389952 : i, i2 == 0 ? 0 : 1627389952 | (16777215 & this.line), i3, i5));
        stateListDrawable.addState(new int[]{R.attr.state_focused}, drawable);
        int[] iArr = {R.attr.state_hovered, R.attr.state_selected, R.attr.state_activated};
        for (int i6 = 0; i6 < 3; i6++) {
            stateListDrawable.addState(new int[]{iArr[i6]}, i == this.accentFill ? shape(i, i2, i3, i5) : shape(i, i4, i3, i5));
        }
        stateListDrawable.addState(new int[0], shape(i, i2, i3, i5));
        return new RippleDrawable(ColorStateList.valueOf(this.ripple), stateListDrawable, shape(-1, 0, i3));
    }

    Drawable studioTabBackground() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_focused}, shape(0, this.accent, 18, 2));
        stateListDrawable.addState(new int[0], shape(0, 0, 18));
        return new RippleDrawable(ColorStateList.valueOf(this.ripple), stateListDrawable, shape(-1, 0, 18));
    }

    Drawable choice(int i) {
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_checked}, new int[0]}, new int[]{(this.accent & 16777215) | 570425344, 0});
        StateListDrawable stateListDrawable = new StateListDrawable();
        int[] iArr = {R.attr.state_focused, R.attr.state_hovered, R.attr.state_selected, R.attr.state_activated};
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = iArr[i2];
            GradientDrawable gradientDrawableShape = shape(0, 0, i);
            gradientDrawableShape.setColor(colorStateList);
            gradientDrawableShape.setStroke(dp(i3 == 16842908 ? 2 : 1), this.heading);
            stateListDrawable.addState(new int[]{i3}, gradientDrawableShape);
        }
        GradientDrawable gradientDrawableShape2 = shape(0, 0, i);
        gradientDrawableShape2.setColor(colorStateList);
        stateListDrawable.addState(new int[0], gradientDrawableShape2);
        return new RippleDrawable(ColorStateList.valueOf(this.ripple), stateListDrawable, shape(-1, 0, i));
    }

    LayerDrawable rowParts(Drawable drawable, String str, int i, boolean z, int i2) {
        Drawable drawableIcon = SettingsIcons.icon(this.context, str, this.heading);
        LayerDrawable layerDrawable = new LayerDrawable(z ? new Drawable[]{drawable, drawableIcon, new Chevron(this.muted, dp(2))} : new Drawable[]{drawable, drawableIcon});
        layerDrawable.setLayerGravity(1, 8388627);
        layerDrawable.setLayerSize(1, dp(24), dp(24));
        layerDrawable.setLayerInsetRelative(1, dp(i), 0, 0, 0);
        if (z) {
            layerDrawable.setLayerGravity(2, 8388629);
            layerDrawable.setLayerSize(2, dp(16), dp(24));
            layerDrawable.setLayerInsetRelative(2, 0, 0, dp(i2), 0);
        }
        return layerDrawable;
    }

    GradientDrawable cardShape() {
        return shape(this.card, this.context instanceof SettingsActivity ? 0 : this.line, CARD_RADIUS);
    }

    Drawable topEdge(int i) {
        return new LayerDrawable(new Drawable[]{shape(this.line, 0, 0), new InsetDrawable((Drawable) shape(i, 0, 0), 0, dp(1), 0, 0)});
    }

    TextView notice(String str, boolean z) {
        int i;
        int i2;
        TextView textViewText = text(str, 13, z ? this.warning : this.muted, false);
        textViewText.setPadding(dp(12), dp(12), dp(12), dp(12));
        if (z) {
            i = this.warningSurface;
            i2 = this.warningBorder;
        } else {
            i = this.infoSurface;
            i2 = this.infoBorder;
        }
        textViewText.setBackground(shape(i, i2, 8));
        return textViewText;
    }

    Button button(String str) {
        StudioControls.GlassButton glassButton = new StudioControls.GlassButton(this.context);
        glassButton.setText(str);
        glassButton.setTextSize(16.0f);
        glassButton.setAllCaps(false);
        glassButton.setTypeface(Typeface.create("sans-serif-medium", 0));
        glassButton.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{this.muted, this.heading}));
        glassButton.setMinHeight(dp(48));
        glassButton.setMinimumHeight(dp(48));
        glassButton.setMinWidth(dp(64));
        glassButton.setMinimumWidth(dp(64));
        glassButton.setPadding(dp(12), dp(8), dp(12), dp(8));
        glassButton.setBackground(interactive(this.card, 905969663, 24, this.heading, 1));
        glassButton.setStateListAnimator(null);
        return glassButton;
    }

    Button primaryButton(String str) {
        Button button = button(str);
        button.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{this.muted, this.onAccent}));
        button.setBackground(interactive(this.accentFill, 0, 24));
        return button;
    }

    Button destructiveButton(String str) {
        Button button = button(str);
        button.setTextColor(new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{this.muted, this.error}));
        button.setBackground(interactive(this.card, this.line, 12, this.error, 2));
        return button;
    }

    EditText field(String str, int i, boolean z) {
        EditText editText = new EditText(this.context);
        editText.setId(View.generateViewId());
        editText.setHint(str);
        editText.setTextSize(16.0f);
        editText.setSingleLine(z);
        editText.setTextDirection(1);
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(i)});
        editText.setTextColor(this.text);
        editText.setHintTextColor(this.hint);
        editText.setHighlightColor(this.selection);
        editText.setMinHeight(dp(48));
        editText.setPadding(dp(12), dp(10), dp(12), dp(10));
        editText.setBackground(fieldBackground(false));
        if (Build.VERSION.SDK_INT >= 29) {
            Drawable textCursorDrawable = editText.getTextCursorDrawable();
            Drawable textSelectHandle = editText.getTextSelectHandle();
            Drawable textSelectHandleLeft = editText.getTextSelectHandleLeft();
            Drawable textSelectHandleRight = editText.getTextSelectHandleRight();
            if (textCursorDrawable != null) {
                editText.setTextCursorDrawable(tinted(textCursorDrawable));
            }
            if (textSelectHandle != null) {
                editText.setTextSelectHandle(tinted(textSelectHandle));
            }
            if (textSelectHandleLeft != null) {
                editText.setTextSelectHandleLeft(tinted(textSelectHandleLeft));
            }
            if (textSelectHandleRight != null) {
                editText.setTextSelectHandleRight(tinted(textSelectHandleRight));
            }
        }
        return editText;
    }

    Drawable fieldBackground(boolean z) {
        int i;
        int i2;
        int i3 = this.dialog;
        if (z) {
            i = this.error;
            i2 = this.error;
        } else {
            i = this.switchOff;
            i2 = this.heading;
        }
        return interactive(i3, i, 12, i2, 2);
    }

    private Drawable tinted(Drawable drawable) {
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setTint(this.accent);
        return drawableMutate;
    }

    LinearLayout panel() {
        LinearLayout linearLayoutColumn = column();
        linearLayoutColumn.setPadding(dp(16), dp(16), dp(16), dp(16));
        linearLayoutColumn.setBackground(cardShape());
        return linearLayoutColumn;
    }

    void add(LinearLayout linearLayout, View view, int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = dp(i);
        linearLayout.addView(view, layoutParams);
    }

    void rule(LinearLayout linearLayout, int i) {
        View view = new View(this.context);
        view.setBackgroundColor(this.line);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, dp(1));
        layoutParams.topMargin = dp(i);
        linearLayout.addView(view, layoutParams);
    }

    Switch toggle(String str, String str2, String str3, boolean z) {
        StudioControls.GlassSwitch glassSwitch = new StudioControls.GlassSwitch(this.context, this);
        glassSwitch.setTag(str);
        glassSwitch.setContentDescription(str2 + (str3.isEmpty() ? "" : ". " + str3));
        glassSwitch.setShowText(false);
        glassSwitch.setSplitTrack(false);
        glassSwitch.setSwitchMinWidth(dp(46));
        glassSwitch.setMinWidth(dp(92));
        glassSwitch.setMinHeight(dp(64));
        glassSwitch.setMinimumWidth(dp(92));
        glassSwitch.setMinimumHeight(dp(64));
        glassSwitch.setGravity(17);
        glassSwitch.setThumbTintList(null);
        glassSwitch.setTrackTintList(null);
        glassSwitch.setBackground(interactive(0, 0, 22));
        glassSwitch.setChecked(z);
        return glassSwitch;
    }
}
