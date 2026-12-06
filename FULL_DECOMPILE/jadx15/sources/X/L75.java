package X;

import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.text.InputFilter;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.Collections;
import java.util.Timer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L75 extends Vuw implements Function0 {
    public final int $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L75(int i) {
        super(0);
        this.$t = i;
    }

    public static 2np A00(2Gk r1, int i) {
        2np r0 = 2nn.A00(r1, new L75(i));
        r1.A07();
        return r0;
    }

    public static 2Vu A01(2Gk r2, int i) {
        2Vu r0 = 2Vk.A01(r2, new L75(i), 1OA.A00);
        r2.A07();
        return r0;
    }

    public static Object A02(2Gk r1, Object[] objArr, int i) {
        return 2Gp.A00(r1, new L75(i), objArr);
    }

    public static 0V3 A03(Integer num, int i) {
        return 0Uz.A00(num, new L75(i));
    }

    public static L75 A04(int i) {
        return new L75(i);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        Object obj;
        switch (this.$t) {
            case 0:
                return 7Bs.A0d();
            case TonePalette.NEUTRAL /* 1 */:
            case 22:
            case 30:
            case 34:
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
            case 48:
            case 50:
            case 58:
            case 73:
            case 78:
            case 87:
            case 88:
            case 93:
            case 99:
            case 106:
            case 107:
            case 118:
            case 120:
            case 121:
            case 123:
            case 129:
            case 130:
            case 131:
            case 133:
            case 141:
            case 146:
            case 147:
            case 167:
                return 001.A0L();
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 8:
            case 10:
            case 25:
            case 32:
            case 35:
            case 43:
            case 46:
            case 47:
            case 54:
            case 55:
            case 61:
            case 71:
            case 72:
            case 94:
            case 96:
            case 105:
            case 109:
            case 134:
            case 135:
            case 139:
            case 154:
            case 163:
            default:
                return null;
            case 4:
            case 15:
            case 63:
            case 91:
            case 98:
            case 114:
                return 18l.A0X();
            case 5:
                return new C4681MZi();
            case 6:
            case 12:
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
            case 101:
            case 102:
            case 108:
                return Fv6.A0H(1.0f);
            case 7:
                Handler handlerA07 = 001.A07();
                C4664MYm c4664MYm = new C4664MYm();
                c4664MYm.A00 = handlerA07;
                obj = c4664MYm;
                break;
            case 9:
            case 11:
            case 13:
            case 14:
            case 103:
            case 104:
                return Fv6.A0H(0.0f);
            case 16:
                return 4NS.A0N();
            case 17:
                return new C5075MgX(NIW.A00);
            case 18:
                PlayerOrigin playerOrigin = TkZ.A0n;
                return new GradientDrawable(GradientDrawable.Orientation.TL_BR, L8N.A00);
            case 19:
                return C2498Ld9.A02;
            case 20:
                return 190.A03(16394);
            case 21:
                return 19H.A00(131325);
            case 23:
            case 38:
            case 39:
            case 45:
            case 66:
            case 80:
            case 82:
            case 90:
            case 92:
            case 95:
            case 97:
            case 110:
            case 111:
            case 112:
            case 115:
            case 126:
            case 137:
            case 138:
            case 159:
            case 160:
            case 162:
                return Unit.INSTANCE;
            case 24:
                return "FriendshipButtonPressedStateScaleX";
            case 26:
                return QJb.A18(QJb.A1O(3Bc.A0J(eY0.A00)), 4);
            case 27:
            case 84:
                return 001.A07();
            case 28:
            case 33:
            case 57:
            case 59:
            case 76:
            case 128:
                return new 1Pz();
            case 29:
                return "active_now_upsell_hidden";
            case 31:
            case 62:
            case 69:
            case 83:
            case 132:
            case 140:
                return 001.A0M();
            case 36:
            case 37:
            case 67:
            case 68:
                return 7Bs.A13();
            case 40:
                C4605MWe c4605MWe = new C4605MWe();
                7jE r0 = (7jE) 190.A03(115023);
                csz.A0n(r0);
                c4605MWe.A00 = r0;
                return c4605MWe;
            case 41:
                return new MRV();
            case 42:
            case 143:
            case 152:
                return AbstractC1600L6t.A0u();
            case 49:
                return 2WM.A00().A04();
            case 51:
                return 195.A02(147757);
            case 52:
            case 53:
                return 195.A02(163871);
            case 56:
                return Long.valueOf(002.A08());
            case 60:
            case 75:
            case 89:
                return "";
            case 64:
                Handler handlerA08 = 001.A07();
                C5037Mfo c5037Mfo = new C5037Mfo();
                c5037Mfo.A01 = handlerA08;
                c5037Mfo.A02 = new RunnableC6248N8b(c5037Mfo);
                obj = c5037Mfo;
                break;
            case 65:
                try {
                    return Integer.valueOf(Class.forName("com.facebook.R$id").getField("content_view_manager_tag").getInt(null));
                } catch (Exception e) {
                    0sS.A0O(QJC.A00(134), e, "ContentViewManager tag missing");
                    return null;
                }
            case 70:
                return new 62i();
            case 74:
                return Collections.singletonList(new InputFilter.LengthFilter(500));
            case 77:
                C3833LzX c3833LzX = new C3833LzX();
                c3833LzX.A00 = 5500;
                obj = c3833LzX;
                break;
            case 79:
                return new C3832LzW();
            case 81:
                return Fv6.A08(GradientDrawable.Orientation.BOTTOM_TOP, 1879048192, 0);
            case 85:
                return 4HW.A18();
            case 86:
                return 18m.A0b();
            case 113:
                return 001.A12();
            case 116:
                return 195.A02(164811);
            case 117:
                return 195.A02(147554);
            case 119:
                return new MWW();
            case 122:
                return "on-key-event-listener";
            case 124:
                return 2RF.A03.A00(0ZN.A00());
            case 125:
                return new 2lj();
            case 127:
                return 195.A02(131119);
            case 136:
                return "US P2P original source row";
            case 142:
                return new LE6(1);
            case 144:
                return 4Or.A00("com.facebook.presence.note.presentation.models.NotePresentationDecoration.Type", 8dp.values());
            case 145:
                return 4Or.A00("com.facebook.presence.note.presentation.models.NotePresentationDecoration.Use", 8do.values());
            case 148:
            case 153:
                return new Timer();
            case 149:
                return ANR.A0i();
            case 150:
                C4352MLz c4352MLz = new C4352MLz();
                c4352MLz.A00 = 0.0f;
                return c4352MLz;
            case 151:
            case 155:
                return 190.A03(82008);
            case 156:
                return 190.A03(131416);
            case 157:
                return 190.A03(131442);
            case 158:
                return 190.A03(98853);
            case 161:
                return "moods-note-inline-picker-ime-animation";
            case 164:
            case 165:
            case 166:
            case 168:
            case 169:
                return 001.A0V();
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return obj;
    }
}
