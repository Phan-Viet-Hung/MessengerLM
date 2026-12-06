package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.status.data.model.StatusAudioAssetStatus;
import com.facebook.presence.status.data.model.StatusElementType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L7B extends Vuw implements Function0 {
    public final int $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L7B(int i) {
        super(0);
        this.$t = i;
    }

    public static 2ac A00(int i) {
        return new 2ac(new L7B(i));
    }

    public static 2np A01(2Gk r1, int i) {
        2np r0 = 2nn.A00(r1, new L7B(i));
        r1.A07();
        return r0;
    }

    public static 2Vu A02(2Gk r2, int i) {
        2Vu r0 = 2Vk.A01(r2, new L7B(i), 1OA.A00);
        r2.A07();
        return r0;
    }

    public static 2Vu A03(2Gk r1, Object[] objArr, int i) {
        2Vu r0 = 2Vk.A01(r1, new L7B(i), objArr);
        r1.A07();
        return r0;
    }

    public static Object A04(2Gk r1, Object[] objArr, int i) {
        return 2Gp.A00(r1, new L7B(i), objArr);
    }

    public static 0V3 A05(Integer num, int i) {
        return 0Uz.A00(num, new L7B(i));
    }

    public static L7B A06(int i) {
        return new L7B(i);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 4:
            case 13:
            case 15:
            case 17:
            case 20:
            case 21:
            case 22:
            case 35:
            case 40:
            case 42:
            case 43:
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
            case 46:
            case 61:
            case 67:
            case 71:
            case 72:
            case 73:
            case 74:
            case 77:
            case 92:
            case 103:
            case 104:
            case 109:
            case 128:
            case 129:
            case 133:
            case 152:
            case 157:
                return 001.A0L();
            case TonePalette.NEUTRAL /* 1 */:
            case 47:
            case 48:
            case 62:
            case 75:
            case 76:
            case 131:
                return ANR.A0i();
            case 3:
            case 12:
            case 16:
            case 18:
            case 19:
            case 26:
            case 31:
            case 34:
            case 36:
            case 49:
            case 55:
            case 57:
            case 66:
            case 69:
            case 70:
            case 78:
            case 91:
            case 96:
            case 98:
            case 105:
            case 108:
            case 135:
            case 137:
            case 142:
            case 147:
            case 153:
            default:
                return null;
            case 5:
                return new 1Vl();
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
            case 23:
            case 32:
            case 33:
            case 37:
            case 38:
            case 50:
            case 51:
            case 52:
            case 53:
            case 56:
            case 63:
            case 64:
            case 65:
            case 87:
            case 88:
            case 89:
            case 90:
            case 99:
            case 102:
            case 110:
            case 111:
            case 112:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 132:
            case 134:
            case 136:
            case 141:
            case 162:
            case 166:
                return Unit.INSTANCE;
            case 8:
            case 155:
                return "";
            case 14:
                return 18m.A0b();
            case 24:
                return 6jp.A04(0ZN.A00(), 4MF.A00((4sq) null), MEL.HEADLINE4);
            case 25:
            case 58:
                return 6jp.A04(0ZN.A00(), 4MF.A00((4sq) null), MEL.HEADLINE4_EMPHASIZED);
            case 27:
            case 28:
            case 29:
            case 30:
            case 94:
            case 150:
            case 159:
            case 161:
                return 18l.A0X();
            case 39:
            case 41:
            case 45:
                return AbstractC1600L6t.A0u();
            case 54:
                return new C4662MYk();
            case 59:
                return ((34y) 190.A03(114798)).A01(0ZN.A00(), 34z.A02);
            case 60:
                return new MX1();
            case 68:
            case 79:
                return new 1Pz();
            case 80:
                return 4Or.A00("com.facebook.presence.status.data.model.StatusAudioAssetStatus", StatusAudioAssetStatus.values());
            case 81:
                return 4Or.A00("com.facebook.presence.note.settings.model.NotesAudienceControlType", NotesAudienceControlType.values());
            case 82:
                return 4Or.A00("com.facebook.analytics.structuredlogger.enums.MsgrNoteEntryPoint", MsgrNoteEntryPoint.values());
            case 83:
            case 84:
                return StatusElementType.A00.getValue();
            case 85:
                return StatusAudioAssetStatus.A00.getValue();
            case 86:
                return 4Or.A00("com.facebook.presence.status.data.model.StatusElementType", StatusElementType.values());
            case 93:
            case 95:
            case 97:
                return 001.A07();
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                return "status_carousel_back_gesture_exclusion";
            case 101:
                return "status_carousel_padding_scroll";
            case 106:
                return 7Br.A1A();
            case 107:
                return new WEv();
            case 127:
                return EnumC4075MAv.COLLAPSED;
            case 130:
                return Dhh.A10(new 1Eg((5Jf) null), 1GE.A00);
            case 138:
                return "Shimmer";
            case 139:
            case 154:
            case 164:
            case 165:
                return 001.A0M();
            case 140:
            case 145:
                return 195.A02(181165);
            case 143:
                return 190.A03(98665);
            case 144:
            case 148:
                return 190.A03(131392);
            case 146:
                return 190.A03(131393);
            case 149:
            case 169:
                return new H2J();
            case 151:
                return "stickyRailVisualPill";
            case 156:
                return "stickyRailWidthClip";
            case 158:
                return "slidingIndicatorTranslationX";
            case 160:
            case 163:
                return "on-key-event-listener";
            case 167:
                return 195.A02(16417);
            case 168:
                return new 1PX(18m.A0b());
        }
    }
}
