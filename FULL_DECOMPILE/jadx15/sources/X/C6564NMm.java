package X;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import app.hushmessenger.extension.TonePalette;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;
import com.meta.metaai.imagine.service.model.ImagineError;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NMm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6564NMm extends Vuw implements Function0 {
    public final int $t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6564NMm(int i) {
        super(0);
        this.$t = i;
    }

    public static 2np A00(2Gk r1, int i) {
        2np r0 = 2nn.A00(r1, new C6564NMm(i));
        r1.A07();
        return r0;
    }

    public static 2Vu A01(2Gk r2, int i) {
        2Vu r0 = 2Vk.A01(r2, new C6564NMm(i), 1OA.A00);
        r2.A07();
        return r0;
    }

    public static 2Vu A02(2Gk r1, Object[] objArr, int i) {
        2Vu r0 = 2Vk.A01(r1, new C6564NMm(i), objArr);
        r1.A07();
        return r0;
    }

    public static 2Vu A03(2Gk r1, Object[] objArr, int i) {
        2Vu r0 = 2Vk.A01(r1, new C6564NMm(i), objArr);
        r1.A07();
        return r0;
    }

    public static Object A04(2Gk r1, Object[] objArr, int i) {
        return 2Gp.A00(r1, new C6564NMm(i), objArr);
    }

    public static C6564NMm A05(int i) {
        return new C6564NMm(i);
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        int i;
        Object obj;
        String strReplace;
        switch (this.$t) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case 8:
            case 12:
            case 14:
            case 25:
            case 26:
            case 40:
            case 56:
            case 57:
            case 58:
            case 59:
            case 64:
            case 65:
            case 66:
            case 67:
            case 71:
            case 78:
            case 83:
            case 84:
            case 88:
            case 89:
            case 92:
            case 93:
            case 97:
            case 98:
            case 99:
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
            case 103:
            case 111:
            case 114:
            case 133:
            case 134:
            case 135:
            case 137:
            case 138:
            case 139:
            case 143:
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 4:
            case 9:
            case 11:
            case 16:
            case 23:
            case 29:
            case 32:
            case 33:
            case 34:
            case 37:
            case 46:
            case 47:
            case 48:
            case 62:
            case 68:
            case 75:
            case 76:
            case 85:
            case 86:
            case 90:
            case 91:
            case 108:
            case 118:
            case 123:
            case 124:
            case 129:
            case 130:
            case 132:
            case 136:
            case 142:
            case 149:
            case 150:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 158:
            case 164:
            case 165:
            case 167:
                return 001.A0L();
            case 3:
            case 15:
                return new 6ws();
            case 5:
            case 17:
            case 21:
            case 63:
                return new 62i();
            case 6:
            case 18:
            case 24:
            case 30:
            case 31:
            case 35:
            case 36:
            case 55:
            case 73:
            case 102:
            case 115:
            case 117:
            case 119:
            case 120:
            case 121:
            case 122:
            case 125:
            case 127:
            case 128:
            case 131:
            case 146:
            case 159:
            case 168:
            case 169:
                return null;
            case 7:
            case 19:
            case 20:
            case 61:
            case 77:
            case 140:
            case 141:
            case 148:
            case 161:
                return 18l.A0X();
            case 10:
            case 87:
            case 112:
            case 163:
                return 001.A0M();
            case 13:
                ColorDrawable colorDrawableA08 = Fv3.A08(-1);
                colorDrawableA08.setAlpha(0);
                return colorDrawableA08;
            case 22:
            case 69:
                return new C6232N7k();
            case 27:
                return "IMPLEMENTATION";
            case 28:
                return QJa.A00;
            case 38:
            case 42:
                return 7sI.A00.AsU();
            case 39:
                return new int[]{0, Color.argb(210, 0, 0, 0)};
            case 41:
                i = 0;
                MNW mnw = new MNW();
                mnw.A00 = 0;
                mnw.A01 = false;
                obj = mnw;
                break;
            case 43:
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
            case 45:
                ImagineError.InvalidResponse invalidResponse = new ImagineError.InvalidResponse();
                invalidResponse.A00 = null;
                i = 0;
                obj = invalidResponse;
                break;
            case 49:
                return C5110MhA.A00("ptt_mic_button");
            case 50:
            case 96:
                return "";
            case 51:
            case 53:
            case 54:
            case 166:
                return 18m.A0b();
            case 52:
            case 72:
                return ANR.A0i();
            case 60:
                return new C3817LzE();
            case 70:
                return C5110MhA.A00("imagine_video_anchor_handle_view_tag");
            case 74:
                return new H2J();
            case 79:
                return 10000L;
            case 80:
            case 110:
            case 116:
            case 144:
            case 145:
            case 156:
            case 157:
                return QJZ.A00;
            case 81:
            case 82:
                return MEI.A03;
            case 94:
                String[] availableIDs = TimeZone.getAvailableIDs();
                csz.A0a(availableIDs);
                ArrayList arrayListA0z = 001.A0z();
                for (String str : availableIDs) {
                    csz.A0p(str);
                    if (QJX.A1B(str, '/') && !str.startsWith("Etc/") && !str.startsWith("SystemV/")) {
                        arrayListA0z.add(str);
                    }
                }
                ArrayList arrayListA02 = 39B.A02(arrayListA0z);
                Iterator it = arrayListA0z.iterator();
                while (it.hasNext()) {
                    String strA0n = 001.A0n(it);
                    TimeZone timeZone = TimeZone.getTimeZone(strA0n);
                    csz.A0p(strA0n);
                    List listA14 = QJX.A14(strA0n, new char[]{'/'}, 0);
                    String str2 = (String) QJb.A0z(listA14);
                    csz.A0q(str2, 0);
                    String strReplace2 = str2.replace('_', ' ');
                    if (listA14.size() > 1) {
                        String str3 = (String) QJb.A0x(listA14);
                        csz.A0q(str3, 0);
                        strReplace = str3.replace('_', ' ');
                    } else {
                        strReplace = "";
                    }
                    csz.A0p(timeZone);
                    MOL mol = new MOL();
                    mol.A02 = timeZone;
                    mol.A00 = strReplace2;
                    mol.A01 = strReplace;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA02.add(mol);
                }
                return NCK.A00(arrayListA02, 21);
            case 95:
                return C5204Mjg.A01.getValue();
            case 101:
                return MEJ.Default;
            case 104:
            case 105:
            case 107:
                return new C3904M3u();
            case 106:
                throw 001.A0Q("MetaAiContainer TreeProp does not have a default value. ");
            case 109:
                return new MXG();
            case 113:
                return "descriptionEllipsisBinder";
            case 126:
                return -100;
            case 147:
            case 160:
                return 4NS.A0N();
            case 162:
                return new MU4();
            default:
                return null;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = i;
        return obj;
    }
}
