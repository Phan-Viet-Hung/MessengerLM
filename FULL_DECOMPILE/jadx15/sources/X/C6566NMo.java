package X;

import android.net.Uri;
import android.util.LruCache;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.facebook.messaging.closefriendsfeed.components.CloseFriendsFeedGalleryCounterVisibilityState;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NMo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6566NMo extends Vuw implements Function0 {
    public final int $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6566NMo(int i) {
        super(0);
        this.$t = i;
    }

    public static 2ac A00(int i) {
        return new 2ac(new C6566NMo(i));
    }

    public static 1Pz A01(2Gk r1, Object[] objArr, int i) {
        1Pz r0 = (1Pz) 2Gp.A00(r1, new C6566NMo(i), objArr);
        r1.A07();
        return r0;
    }

    public static 2np A02(2Gk r1, int i) {
        2np r0 = 2nn.A00(r1, new C6566NMo(i));
        r1.A07();
        return r0;
    }

    public static 2Vu A03(2Gk r1, Object[] objArr, int i) {
        2Vu r0 = 2Vk.A01(r1, new C6566NMo(i), objArr);
        r1.A07();
        return r0;
    }

    public static 2Vu A04(2Gk r1, Object[] objArr, int i) {
        2Vu r0 = 2Vk.A01(r1, new C6566NMo(i), objArr);
        r1.A07();
        return r0;
    }

    public static Object A05(2Gk r1, Object[] objArr, int i) {
        return 2Gp.A00(r1, new C6566NMo(i), objArr);
    }

    public static 0UG A06(int i) {
        return 0Uz.A01(new C6566NMo(i));
    }

    public static C6566NMo A07(int i) {
        return new C6566NMo(i);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
                return new LruCache(64);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 68:
            case 80:
            case 89:
                return 001.A07();
            case 3:
                return "AgenticSheetEntrypointComponent-view-binder";
            case 4:
            case 7:
            case 13:
            case 14:
            case 38:
            case 49:
            case 50:
            case 51:
            case 70:
            case 71:
            case 72:
            case 103:
            case 104:
            case 107:
            case 108:
            case 109:
            case 110:
            case 111:
            case 120:
            case 122:
            case 123:
            case 146:
                return Unit.INSTANCE;
            case 5:
            case 6:
            case 10:
            case 12:
            case 27:
            case 28:
            case 29:
            case 30:
            case 40:
            case 42:
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
            case 46:
            case 47:
            case 48:
            case 52:
            case 53:
            case 62:
            case 63:
            case 66:
            case 75:
            case 76:
            case 82:
            case 91:
            case 94:
            case 105:
            case 114:
            case 115:
            case 131:
            case 144:
            case 153:
            case 155:
            case 156:
            case 166:
            case 167:
            case 168:
                return 001.A0L();
            case 8:
            case 9:
            case 11:
            case 15:
            case 17:
            case 19:
            case 21:
            case 23:
            case 25:
            case 31:
            case 34:
            case 36:
            case 39:
            case 41:
            case 43:
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                return new 1Pz();
            case 16:
            case 18:
            case 20:
            case 22:
            case 24:
            case 26:
            case 32:
            case 35:
            case 37:
                return "";
            case 33:
            case 54:
            case 74:
            case 77:
            case 78:
            case 81:
            case 129:
            case 132:
            case 133:
            case 134:
            case 135:
            case 140:
            case 143:
            case 147:
            case 154:
            case 162:
            case 165:
                return null;
            case 45:
            case 142:
                return 18l.A0X();
            case 55:
            case 56:
                return 195.A02(147685);
            case 57:
            case 58:
                return new WeakHashMap();
            case 59:
            case 60:
            case 61:
                return "Loading...";
            case 64:
            case 65:
            case 118:
                return ((34y) 190.A03(114798)).A01(0ZN.A00(), 34z.A03);
            case 67:
            case 112:
                return 001.A0M();
            case 69:
                return Fv3.A0t(18k.A1Y(AbstractC1603L6w.A0S(), 72339107687170132L));
            case 73:
                return EnumC4091MBl.INITIALIZING;
            case 79:
                return new MYN();
            case 83:
                return new 2o2();
            case 84:
                return 18m.A0O(((1kI) AbstractC5011MfK.A01.DRE()).A00(), 72339107684614213L);
            case 85:
                return Long.valueOf(18k.A0J(((1kI) AbstractC5011MfK.A01.DRE()).A00(), 72620582661259282L));
            case 86:
                return Long.valueOf(18k.A0J(((1kI) AbstractC5011MfK.A01.DRE()).A00(), 72620582661193745L));
            case 87:
                return Float.valueOf((float) ((1kI) AbstractC5011MfK.A01.DRE()).A00().BXy(73183910556663882L));
            case 88:
            case 96:
                return new AtomicReference(null);
            case 90:
            case 92:
            case 93:
            case 95:
                return 7Bs.A13();
            case 97:
                return 001.A12();
            case 98:
                return new 04O(2);
            case 99:
                return ((34y) 190.A03(114798)).A01(0ZN.A00(), 34z.A02);
            case 101:
                return "focus-change-handler";
            case 102:
                return new C3899M3p();
            case 106:
                return new MYI();
            case 113:
            case 116:
                return new XLx();
            case 117:
                return new C4026M8x();
            case 119:
                return new C3909M3z();
            case 121:
            case 127:
                return 195.A02(98841);
            case 124:
                return new C4602MWb();
            case 125:
                return 195.A02(81950);
            case 126:
                return 190.A03(115495);
            case 128:
                return new ed4((Uri) null, ImageView.ScaleType.FIT_CENTER, Fv4.A0S(2QL.A04(1Rt.A02), C3497Lu1.A00), 2131951798, (Integer) null, (Integer) null);
            case 130:
                return MBG.NONE;
            case 136:
                return 2WM.A00().A04();
            case 137:
                return 8fL.A01();
            case 138:
                return C2522Ldn.A02;
            case 139:
                return MC0.INTRO;
            case 141:
                CloseFriendsFeedGalleryCounterVisibilityState closeFriendsFeedGalleryCounterVisibilityState = new CloseFriendsFeedGalleryCounterVisibilityState();
                closeFriendsFeedGalleryCounterVisibilityState.A00 = 4000L;
                3Bf r0 = Dhh.A0z(false);
                closeFriendsFeedGalleryCounterVisibilityState.A02 = r0;
                closeFriendsFeedGalleryCounterVisibilityState.A03 = r0;
                closeFriendsFeedGalleryCounterVisibilityState.A01 = 1wP.A01(0, 1);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return closeFriendsFeedGalleryCounterVisibilityState;
            case 145:
                return new LAD();
            case 148:
                return 001.A0z();
            case 149:
                return QJa.A00;
            case 150:
            case 158:
                return QJZ.A00;
            case 151:
            case 152:
                return 4HW.A18();
            case 157:
                return new C4612MWl();
            case 159:
                return 18k.A13();
            case 160:
                return Fv6.A0H(0.5f);
            case 161:
                return Fv6.A0H(1.0f);
            case 163:
            case 164:
                return Fv6.A0H(0.0f);
            case 169:
                return new C4629MXd();
            default:
                return null;
        }
    }
}
