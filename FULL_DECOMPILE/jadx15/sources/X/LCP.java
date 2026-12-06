package X;

import android.os.Bundle;
import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.montage.viewer.StoryPreviewPopupActivity;
import com.facebook.presence.status.creation.voice.StatusVoiceRecorderSheetFragment;
import org.json.JSONException;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCP extends 0SC {
    public final int $t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LCP(StatusVoiceRecorderSheetFragment statusVoiceRecorderSheetFragment) {
        super(false);
        this.$t = 2;
        this.A00 = statusVoiceRecorderSheetFragment;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public void A04() throws JSONException, 0S4, 0Up {
        switch (this.$t) {
            case 0:
                C1733LCc c1733LCc = (C1733LCc) this.A00;
                c1733LCc.A00.A06(false);
                0YG parentFragmentManager = c1733LCc.getParentFragmentManager();
                Bundle bundleA06 = 001.A06();
                bundleA06.putString("action", "back");
                parentFragmentManager.A1T("fb_link_friction_warning_result", bundleA06);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                StoryPreviewPopupActivity storyPreviewPopupActivity = (StoryPreviewPopupActivity) this.A00;
                StoryPreviewPopupActivity.A1I(storyPreviewPopupActivity);
                storyPreviewPopupActivity.finish();
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                StatusVoiceRecorderSheetFragment statusVoiceRecorderSheetFragment = (StatusVoiceRecorderSheetFragment) this.A00;
                4OV r0 = StatusVoiceRecorderSheetFragment.A03;
                StatusVoiceRecorderSheetFragment.A05(statusVoiceRecorderSheetFragment, AbstractC1600L6t.A14(statusVoiceRecorderSheetFragment, 57));
                break;
            case 3:
                C4021M8s.A00((C4021M8s) this.A00);
                break;
            default:
                ((AbstractC1734LCd) this.A00).A0B();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LCP(Object obj, int i) {
        super(true);
        this.$t = i;
        this.A00 = obj;
    }
}
