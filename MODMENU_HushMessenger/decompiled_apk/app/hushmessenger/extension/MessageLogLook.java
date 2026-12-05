package app.hushmessenger.extension;

import android.R;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class MessageLogLook {
    static final int BLUE = -16226561;
    static final int DARK_ERROR = -19285;
    static final int DARK_FACE = -11645104;
    static final int DARK_FIGURE = -7697007;
    static final int DARK_GROUND = -14935011;
    static final int DARK_LINK = -10835969;
    static final int DARK_MUTED = -5196872;
    static final int DARK_RAISED = -13421772;
    static final int DARK_TEXT = -1775893;
    static final int LIGHT_ERROR = -5036514;
    static final int LIGHT_FACE = -3552047;
    static final int LIGHT_FIGURE = -1;
    static final int LIGHT_GROUND = -1;
    static final int LIGHT_LINK = -16751392;
    static final int LIGHT_MUTED = -10131605;
    static final int LIGHT_RAISED = -986896;
    static final int LIGHT_TEXT = -16448251;
    static final double READABLE = 4.5d;
    final int error;
    final int face;
    final int figure;
    final int fill;
    final int ground;
    final boolean light;
    final int link;
    final int muted;
    final int onFill;
    final int picked;
    final int pickedText;
    final int raised;
    final int text;

    static MessageLogLook current() {
        boolean zChatIsLight = MaterialYouTheme.chatIsLight();
        SharedPreferences sharedPreferences = Settings.preferences;
        if (sharedPreferences == null || !Settings.wouldUse("material_you")) {
            return new MessageLogLook(zChatIsLight, null, false, false, false);
        }
        return new MessageLogLook(zChatIsLight, MaterialYouTheme.palette(), sharedPreferences.getBoolean("material_you_black", false), sharedPreferences.getBoolean("material_you_light", false), sharedPreferences.getBoolean("material_you_light_grays", false));
    }

    MessageLogLook(boolean z, TonePalette tonePalette, boolean z2, boolean z3, boolean z4) {
        int iGrey;
        this.light = z;
        TonePalette tonePalette2 = null;
        TonePalette tonePalette3 = (tonePalette == null || (z && !z4)) ? null : tonePalette;
        if (tonePalette != null && (!z || z3)) {
            tonePalette2 = tonePalette;
        }
        if (z || tonePalette == null || !z2) {
            iGrey = grey(tonePalette3, z ? -1 : DARK_GROUND);
        } else {
            iGrey = -16777216;
        }
        this.ground = iGrey;
        this.raised = grey(tonePalette3, z ? LIGHT_RAISED : DARK_RAISED);
        this.fill = readable(blue(tonePalette2, BLUE), READABLE, -1);
        this.onFill = -1;
        this.picked = mix(this.fill, this.ground, z ? 0.14d : 0.32d);
        this.text = readable(grey(tonePalette3, z ? LIGHT_TEXT : DARK_TEXT), READABLE, this.ground, this.raised, this.picked);
        this.muted = readable(grey(tonePalette3, z ? LIGHT_MUTED : DARK_MUTED), READABLE, this.ground, this.raised);
        this.link = readable(blue(tonePalette2, z ? LIGHT_LINK : DARK_LINK), READABLE, this.ground, this.raised);
        this.pickedText = readable(this.link, READABLE, this.picked);
        this.error = readable(z ? LIGHT_ERROR : DARK_ERROR, READABLE, this.ground, this.raised);
        this.face = grey(tonePalette3, z ? LIGHT_FACE : DARK_FACE);
        this.figure = grey(tonePalette3, z ? -1 : DARK_FIGURE);
    }

    private static int grey(TonePalette tonePalette, int i) {
        return tonePalette == null ? i : tonePalette.sameLightness(1, i);
    }

    private static int blue(TonePalette tonePalette, int i) {
        return tonePalette == null ? i : tonePalette.sameLightness(0, i);
    }

    static double contrast(int i, int i2) {
        double dLuminance = TonePalette.luminance(i);
        double dLuminance2 = TonePalette.luminance(i2);
        return (Math.max(dLuminance, dLuminance2) + 0.05d) / (Math.min(dLuminance, dLuminance2) + 0.05d);
    }

    static int readable(int i, double d, int... iArr) {
        int i2 = TonePalette.luminance(iArr[0]) < 0.18d ? -1 : -16777216;
        for (int i3 = 0; i3 <= 40; i3++) {
            int iMix = mix(i2, i, ((double) i3) / 40.0d);
            boolean z = true;
            for (int i4 : iArr) {
                z &= contrast(iMix, i4) >= d;
            }
            if (z) {
                return iMix;
            }
        }
        return i2;
    }

    static int mix(int i, int i2, double d) {
        double d2 = 1.0d - d;
        return ((int) Math.round((((double) (i & 255)) * d) + (((double) (i2 & 255)) * d2))) | (-16777216) | (((int) Math.round((((double) ((i >> 16) & 255)) * d) + (((double) ((i2 >> 16) & 255)) * d2))) << 16) | (((int) Math.round((((double) ((i >> 8) & 255)) * d) + (((double) ((i2 >> 8) & 255)) * d2))) << 8);
    }

    Drawable pill(SettingsUi settingsUi, int i, int i2) {
        int iDp = settingsUi.dp(24);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i);
        float f = iDp;
        gradientDrawable.setCornerRadius(f);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(i);
        gradientDrawable2.setCornerRadius(f);
        gradientDrawable2.setStroke(settingsUi.dp(2), this.link);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_focused}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(-1);
        gradientDrawable3.setCornerRadius(f);
        return new InsetDrawable((Drawable) new RippleDrawable(ColorStateList.valueOf((this.link & 16777215) | 855638016), stateListDrawable, gradientDrawable3), 0, settingsUi.dp(i2), 0, settingsUi.dp(i2));
    }

    Drawable bubble(SettingsUi settingsUi) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(this.raised);
        gradientDrawable.setCornerRadius(settingsUi.dp(18));
        return gradientDrawable;
    }

    MessageLogFace face(boolean z) {
        return new MessageLogFace(this.face, this.figure, this.ground, z);
    }
}
