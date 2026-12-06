package app.hushmessenger.extension;

import android.content.Context;
import android.widget.SeekBar;

final class StudioControls {
    private StudioControls() {}
    static final class GlassSlider extends SeekBar {
        GlassSlider(Context context, SettingsUi ui) { super(context); }
    }
}
