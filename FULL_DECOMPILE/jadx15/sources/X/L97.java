package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.dsp.core.ColorData;
import com.facebook.dsp.core.DspSpectrumRef;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L97 implements InterfaceC6735NTd {
    public static final L97 A00 = new L97();

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC6735NTd
    public C1627L7u AB3(Integer num) throws 0Up {
        float f = 0.6f;
        switch (AbstractC1601L6u.A06(num)) {
            case 0:
                return new C1627L7u(0.0f, 0.0f, 1.0f, 1.0f);
            case TonePalette.NEUTRAL /* 1 */:
                return new C1627L7u(0.6f, 0.0f, 0.7f, 0.0f);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return new C1627L7u(0.0f, 0.1f, 0.4f, 1.0f);
            case 3:
                return new C1627L7u(0.25f, 1.4f, 0.5f, 1.0f);
            case 4:
                return new C1627L7u(0.45f, 0.0f, 0.75f, -0.43f);
            case 5:
                return new C1627L7u(0.17f, 0.89f, 0.32f, 1.27f);
            case 6:
                return new C1627L7u(0.0f, 1.2f, 0.4f, 1.0f);
            case 7:
                break;
            case 8:
                f = 0.9f;
                break;
            case 9:
                return new C1627L7u(0.8f, 0.0f, 0.64f, 1.0f);
            case 10:
                return new C1627L7u(0.64f, 0.0f, 0.67f, 1.0f);
            case 11:
                return new C1627L7u(0.1f, 1.0f, 0.36f, 1.0f);
            case 12:
                return new C1627L7u(0.0f, 1.0f, 0.2f, 1.0f);
            case 13:
                return new C1627L7u(0.04f, 0.0f, 0.0f, 1.0f);
            default:
                throw 18k.A1A();
        }
        return new C1627L7u(f, 0.0f, 0.1f, 1.0f);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC6735NTd
    public C1661L9c ASO(Integer num) throws 0Up {
        3IL r1;
        3IL r2;
        switch (AbstractC1601L6u.A06(num)) {
            case 0:
                r1 = 3IL.A0D;
                return new C1661L9c(r1, 1.0f);
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 4:
            case 11:
                r2 = 3IL.A0c;
                return new C1661L9c(r2, 0.0f);
            case 3:
                r2 = 3IL.A0R;
                return new C1661L9c(r2, 0.0f);
            case 5:
                r1 = 3IL.A0d;
                return new C1661L9c(r1, 1.0f);
            case 6:
                r1 = 3IL.A0f;
                return new C1661L9c(r1, 1.0f);
            case 7:
                r1 = 3IL.A0g;
                return new C1661L9c(r1, 1.0f);
            case 8:
                r2 = 3IL.A0Z;
                return new C1661L9c(r2, 0.0f);
            case 9:
                r2 = 3IL.A0a;
                return new C1661L9c(r2, 0.0f);
            case 10:
                r2 = 3IL.A0b;
                return new C1661L9c(r2, 0.0f);
            case 12:
            case 13:
                r1 = 3IL.A0H;
                return new C1661L9c(r1, 1.0f);
            case 14:
                r1 = 3IL.A0K;
                return new C1661L9c(r1, 1.0f);
            case 15:
                r1 = 3IL.A0A;
                return new C1661L9c(r1, 1.0f);
            case 16:
                r1 = 3IL.A0B;
                return new C1661L9c(r1, 1.0f);
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC6735NTd
    public ColorData AYT(3IL r4) throws 0Up {
        int i;
        int i2;
        DspSpectrumRef dspSpectrumRef;
        int i3;
        switch (4HW.A03(r4)) {
            case 0:
            case 93:
            case 97:
            case 155:
            case 163:
            case 167:
            case 178:
            case 182:
            case 186:
            case 193:
            case 200:
            case 214:
            case 219:
            case 246:
            case 302:
                i = -16116969;
                i2 = -920329;
                return 7Br.A0M(i, i2);
            case TonePalette.NEUTRAL /* 1 */:
                i = 2131366679;
                i2 = 1727132919;
                return 7Br.A0M(i, i2);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                dspSpectrumRef = null;
                i3 = -16777216;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 3:
            case 35:
            case 38:
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
            case 98:
            case 147:
            case 159:
            case 160:
            case 165:
            case 169:
            case 250:
            case 251:
            case 256:
            case 257:
            case 301:
            case 313:
            case 314:
                dspSpectrumRef = null;
                i3 = -1;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 4:
            case 69:
            case 130:
                i = 420090647;
                i2 = 436207615;
                return 7Br.A0M(i, i2);
            case 5:
            case 115:
            case 125:
                i = -13285291;
                i2 = -2235672;
                return 7Br.A0M(i, i2);
            case 6:
                i = -920329;
                i2 = -13943482;
                return 7Br.A0M(i, i2);
            case 7:
            case 26:
            case 71:
            case 96:
            case 139:
            case 245:
                i = -2235672;
                i2 = -12759204;
                return 7Br.A0M(i, i2);
            case 8:
            case 20:
            case 57:
            case 118:
            case 156:
            case 157:
            case 266:
            case 303:
            case 304:
                i = -920329;
                i2 = -16116969;
                return 7Br.A0M(i, i2);
            case 9:
            case 185:
                i = -1;
                i2 = -16116969;
                return 7Br.A0M(i, i2);
            case 10:
            case 30:
                dspSpectrumRef = null;
                i3 = -1307238105;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 11:
                i = -201595;
                i2 = -10670588;
                return 7Br.A0M(i, i2);
            case 12:
                i = -5260860;
                i2 = -12298652;
                return 7Br.A0M(i, i2);
            case 13:
                i = -72474;
                i2 = -8715760;
                return 7Br.A0M(i, i2);
            case 14:
                i = -2364161;
                i2 = -16502889;
                return 7Br.A0M(i, i2);
            case 15:
                i = -1643537;
                i2 = -13943482;
                return 7Br.A0M(i, i2);
            case 16:
                i = -5000962;
                i2 = -12253271;
                return 7Br.A0M(i, i2);
            case 17:
                i = -3868487;
                i2 = -16169953;
                return 7Br.A0M(i, i2);
            case 18:
            case 66:
            case 68:
            case 78:
            case 114:
            case 119:
            case 124:
            case 151:
            case 166:
            case 217:
            case 308:
                dspSpectrumRef = null;
                i3 = 16777215;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 19:
            case 34:
            case 37:
            case 43:
            case 149:
            case 153:
            case 215:
            case 220:
                i = -16116969;
                i2 = -1;
                return 7Br.A0M(i, i2);
            case 21:
            case 25:
            case 172:
            case 188:
            case 240:
            case 242:
            case 249:
            case 253:
            case 306:
            case 310:
                i = -16751392;
                i2 = -16743685;
                return 7Br.A0M(i, i2);
            case 22:
            case 180:
            case 191:
            case 230:
            case 231:
            case 232:
            case 259:
                i = -16751392;
                i2 = -11818498;
                return 7Br.A0M(i, i2);
            case 23:
                i = 2130732256;
                i2 = 2135665150;
                return 7Br.A0M(i, i2);
            case 24:
            case 120:
            case 261:
                i = -10654597;
                i2 = -5984068;
                return 7Br.A0M(i, i2);
            case 27:
            case 142:
            case 235:
                dspSpectrumRef = null;
                i3 = -3353637;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 28:
                i = -1292765961;
                i2 = -1307238105;
                return 7Br.A0M(i, i2);
            case 29:
                i = -1292765961;
                i2 = 1712660775;
                return 7Br.A0M(i, i2);
            case 31:
                dspSpectrumRef = null;
                i3 = 1712660775;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 32:
                dspSpectrumRef = null;
                i3 = -1292765961;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 33:
                dspSpectrumRef = null;
                i3 = 268435455;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 36:
            case 39:
            case 45:
            case 150:
            case 154:
            case 164:
            case 168:
            case 213:
            case 309:
                dspSpectrumRef = null;
                i3 = -16116969;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 40:
            case 179:
            case 183:
            case 194:
            case 201:
                i = 638194455;
                i2 = 653391095;
                return 7Br.A0M(i, i2);
            case 41:
            case 196:
            case 198:
            case 202:
                dspSpectrumRef = null;
                i3 = 653391095;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 42:
            case 199:
                dspSpectrumRef = null;
                i3 = 638194455;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 46:
            case 63:
            case 208:
            case 210:
            case 265:
            case 275:
                i = -920329;
                i2 = -14931149;
                return 7Br.A0M(i, i2);
            case 47:
            case 48:
            case 222:
                i = -14931149;
                i2 = -5260860;
                return 7Br.A0M(i, i2);
            case 49:
                i = -69134;
                i2 = -10878713;
                return 7Br.A0M(i, i2);
            case 50:
            case 51:
            case 203:
                i = -2944720;
                i2 = -90714;
                return 7Br.A0M(i, i2);
            case 52:
                i = -1247745;
                i2 = -16769419;
                return 7Br.A0M(i, i2);
            case 53:
            case 54:
            case 205:
                i = -16492597;
                i2 = -8864001;
                return 7Br.A0M(i, i2);
            case 55:
            case 146:
                i = -1;
                i2 = -14338497;
                return 7Br.A0M(i, i2);
            case 56:
                i = -14338497;
                i2 = -920329;
                return 7Br.A0M(i, i2);
            case 58:
            case 64:
            case 248:
                i = -1;
                i2 = -15392473;
                return 7Br.A0M(i, i2);
            case 59:
                i = -3545601;
                i2 = -16694347;
                return 7Br.A0M(i, i2);
            case 60:
                i = -5900656;
                i2 = -15967964;
                return 7Br.A0M(i, i2);
            case 61:
                i = -2105345;
                i2 = -10811176;
                return 7Br.A0M(i, i2);
            case 62:
                i = -6033178;
                i2 = -16231074;
                return 7Br.A0M(i, i2);
            case 65:
            case 209:
            case 223:
            case 260:
                i = 872415231;
                i2 = 857022759;
                return 7Br.A0M(i, i2);
            case 67:
                i = -14931149;
                i2 = -3353637;
                return 7Br.A0M(i, i2);
            case 70:
                i = -2235672;
                i2 = -12298652;
                return 7Br.A0M(i, i2);
            case 72:
                dspSpectrumRef = null;
                i3 = -6894593;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 73:
                dspSpectrumRef = null;
                i3 = -10111746;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 74:
            case 173:
                dspSpectrumRef = null;
                i3 = -16743685;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 75:
            case 145:
            case 174:
                dspSpectrumRef = null;
                i3 = -16751392;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 76:
                dspSpectrumRef = null;
                i3 = -15890906;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 77:
                dspSpectrumRef = null;
                i3 = -16290519;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 79:
                dspSpectrumRef = null;
                i3 = -154551;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 80:
                dspSpectrumRef = null;
                i3 = -489961;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 81:
                dspSpectrumRef = null;
                i3 = -1689421;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 82:
                dspSpectrumRef = null;
                i3 = -4185452;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 83:
            case 207:
                dspSpectrumRef = null;
                i3 = -8826113;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 84:
                dspSpectrumRef = null;
                i3 = -9756931;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 85:
                dspSpectrumRef = null;
                i3 = -38793;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 86:
                dspSpectrumRef = null;
                i3 = -706225;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 87:
                dspSpectrumRef = null;
                i3 = -14826567;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 88:
                dspSpectrumRef = null;
                i3 = -16405334;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 89:
                dspSpectrumRef = null;
                i3 = -5613057;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 90:
                dspSpectrumRef = null;
                i3 = -6742535;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 91:
                dspSpectrumRef = null;
                i3 = -274941;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 92:
                dspSpectrumRef = null;
                i3 = -1462520;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 94:
            case 95:
            case 241:
            case 243:
                i = -6904140;
                i2 = -10654597;
                return 7Br.A0M(i, i2);
            case 99:
            case 244:
            case 247:
            case 255:
                i = -8088413;
                i2 = -10654597;
                return 7Br.A0M(i, i2);
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                dspSpectrumRef = null;
                i3 = -1711276033;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 101:
                dspSpectrumRef = null;
                i3 = 503976727;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 102:
            case 128:
            case 133:
            case 189:
            case 224:
            case 225:
            case 226:
                i = -2944720;
                i2 = -295545;
                return 7Br.A0M(i, i2);
            case 103:
                i = -2235672;
                i2 = -13285291;
                return 7Br.A0M(i, i2);
            case 104:
                i = -15173646;
                i2 = -1;
                return 7Br.A0M(i, i2);
            case 105:
                i = -12298652;
                i2 = -2235672;
                return 7Br.A0M(i, i2);
            case 106:
            case 112:
                i = -13943482;
                i2 = -4208688;
                return 7Br.A0M(i, i2);
            case 107:
                i = 1067757756;
                i2 = 436207615;
                return 7Br.A0M(i, i2);
            case 108:
                i = 866431164;
                i2 = 352321535;
                return 7Br.A0M(i, i2);
            case 109:
                i = 648327356;
                i2 = 268435455;
                return 7Br.A0M(i, i2);
            case 110:
                i = 430223548;
                i2 = 184549375;
                return 7Br.A0M(i, i2);
            case 111:
                i = 212119740;
                i2 = 100663295;
                return 7Br.A0M(i, i2);
            case 113:
            case 134:
                i = 1929379839;
                i2 = 1913262871;
                return 7Br.A0M(i, i2);
            case 116:
            case 263:
                i = 201326592;
                i2 = 436207615;
                return 7Br.A0M(i, i2);
            case 117:
                dspSpectrumRef = null;
                i3 = 419430400;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 121:
                i = 420090647;
                i2 = 435287287;
                return 7Br.A0M(i, i2);
            case 122:
                i = 1275728663;
                i2 = 1291845631;
                return 7Br.A0M(i, i2);
            case 123:
                dspSpectrumRef = null;
                i3 = -16089857;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 126:
                i = -2364161;
                i2 = -13943482;
                return 7Br.A0M(i, i2);
            case 127:
                i = -16751392;
                i2 = -1;
                return 7Br.A0M(i, i2);
            case 129:
                i = -10021;
                i2 = 1727757703;
                return 7Br.A0M(i, i2);
            case 131:
                i = 638194455;
                i2 = 872415231;
                return 7Br.A0M(i, i2);
            case 132:
                dspSpectrumRef = null;
                i3 = 1291845631;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 135:
                dspSpectrumRef = null;
                i3 = -1308622848;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 136:
                dspSpectrumRef = null;
                i3 = -1728053248;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 137:
                dspSpectrumRef = null;
                i3 = 671748887;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 138:
            case 140:
            case 233:
            case 234:
            case 262:
                i = -10654597;
                i2 = -6904140;
                return 7Br.A0M(i, i2);
            case 141:
                i = 2131366679;
                i2 = 1291845631;
                return 7Br.A0M(i, i2);
            case 143:
                i = -1;
                i2 = -14931149;
                return 7Br.A0M(i, i2);
            case 144:
                i = -15434967;
                i2 = -12796894;
                return 7Br.A0M(i, i2);
            case 148:
            case 152:
            case 195:
            case 197:
            case 216:
            case 221:
                dspSpectrumRef = null;
                i3 = -920329;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 158:
                dspSpectrumRef = null;
                i3 = -2944720;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 161:
                i = 1275728663;
                i2 = 1290925303;
                return 7Br.A0M(i, i2);
            case 162:
                i = -1510869769;
                i2 = -16116969;
                return 7Br.A0M(i, i2);
            case 170:
                i = -1;
                i2 = 856298263;
                return 7Br.A0M(i, i2);
            case 171:
            case 177:
            case 276:
                i = -2235672;
                i2 = -14931149;
                return 7Br.A0M(i, i2);
            case 175:
                dspSpectrumRef = null;
                i3 = -14248706;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 176:
                i = -3353637;
                i2 = -13285291;
                return 7Br.A0M(i, i2);
            case 181:
            case 192:
                i = 637560032;
                i2 = 642492926;
                return 7Br.A0M(i, i2);
            case 184:
                dspSpectrumRef = null;
                i3 = 872415231;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 187:
                i = -3353637;
                i2 = -10654597;
                return 7Br.A0M(i, i2);
            case 190:
                i = 651366704;
                i2 = 654015879;
                return 7Br.A0M(i, i2);
            case 204:
                i = 651366704;
                i2 = 654220710;
                return 7Br.A0M(i, i2);
            case 206:
                i = 637818827;
                i2 = 645447423;
                return 7Br.A0M(i, i2);
            case 211:
                i = -1643537;
                i2 = -14338497;
                return 7Br.A0M(i, i2);
            case 212:
                i = -1643537;
                i2 = -15392473;
                return 7Br.A0M(i, i2);
            case 218:
            case 227:
            case 229:
                i = -3353637;
                i2 = -12298652;
                return 7Br.A0M(i, i2);
            case 228:
                i = 2144130011;
                i2 = 2135184996;
                return 7Br.A0M(i, i2);
            case 236:
                i = -1;
                i2 = 872415231;
                return 7Br.A0M(i, i2);
            case 237:
                i = 335544320;
                i2 = 654311423;
                return 7Br.A0M(i, i2);
            case 238:
                i = 428119203;
                i2 = 864326819;
                return 7Br.A0M(i, i2);
            case 239:
                dspSpectrumRef = null;
                i3 = 1912602624;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 252:
                dspSpectrumRef = null;
                i3 = -5253121;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 254:
                i = -1643537;
                i2 = -10193275;
                return 7Br.A0M(i, i2);
            case 258:
                dspSpectrumRef = null;
                i3 = -1643537;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 264:
                i = -1247745;
                i2 = -16775100;
                return 7Br.A0M(i, i2);
            case 267:
                i = -2294570;
                i2 = -16771576;
                return 7Br.A0M(i, i2);
            case 268:
                i = -3356;
                i2 = -14219519;
                return 7Br.A0M(i, i2);
            case 269:
                i = -723969;
                i2 = -15203778;
                return 7Br.A0M(i, i2);
            case 270:
                i = -3850;
                i2 = -13893364;
                return 7Br.A0M(i, i2);
            case 271:
                i = -2622216;
                i2 = -16706532;
                return 7Br.A0M(i, i2);
            case 272:
                i = -133446;
                i2 = -14546174;
                return 7Br.A0M(i, i2);
            case 273:
            case 290:
                i = -16492597;
                i2 = -16743685;
                return 7Br.A0M(i, i2);
            case 274:
                i = -3545601;
                i2 = -16769419;
                return 7Br.A0M(i, i2);
            case 277:
                i = -5900656;
                i2 = -16437224;
                return 7Br.A0M(i, i2);
            case 278:
                i = -9287;
                i2 = -11659768;
                return 7Br.A0M(i, i2);
            case 279:
                i = -2105345;
                i2 = -13564293;
                return 7Br.A0M(i, i2);
            case 280:
                i = -206363;
                i2 = -11009506;
                return 7Br.A0M(i, i2);
            case 281:
                i = -6033178;
                i2 = -16372424;
                return 7Br.A0M(i, i2);
            case 282:
                i = -7862;
                i2 = -12247549;
                return 7Br.A0M(i, i2);
            case 283:
            case 291:
                i = -11640721;
                i2 = -9140587;
                return 7Br.A0M(i, i2);
            case 284:
            case 292:
                i = -16290519;
                i2 = -16017121;
                return 7Br.A0M(i, i2);
            case 285:
            case 293:
                i = -6209788;
                i2 = -2727680;
                return 7Br.A0M(i, i2);
            case 286:
            case 294:
                i = -9756931;
                i2 = -8033025;
                return 7Br.A0M(i, i2);
            case 287:
            case 295:
                i = -4519868;
                i2 = -642200;
                return 7Br.A0M(i, i2);
            case 288:
            case 296:
                i = -15767441;
                i2 = -15953261;
                return 7Br.A0M(i, i2);
            case 289:
            case 297:
                i = -7712767;
                i2 = -4950272;
                return 7Br.A0M(i, i2);
            case 298:
            case 307:
                dspSpectrumRef = null;
                i3 = -14338497;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 299:
                dspSpectrumRef = null;
                i3 = -14141117;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 300:
                dspSpectrumRef = null;
                i3 = -11818498;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 305:
                i = -8088413;
                i2 = -9140587;
                return 7Br.A0M(i, i2);
            case 311:
                i = -14931149;
                i2 = -1643537;
                return 7Br.A0M(i, i2);
            case 312:
                i = -2364161;
                i2 = 1711309563;
                return 7Br.A0M(i, i2);
            case 315:
                dspSpectrumRef = null;
                i3 = 1728053247;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 316:
                i = -6922749;
                i2 = -2713596;
                return 7Br.A0M(i, i2);
            case 317:
                i = -14833055;
                i2 = -14565277;
                return 7Br.A0M(i, i2);
            case 318:
                dspSpectrumRef = null;
                i3 = -7543191;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC6735NTd
    public int Aao(Integer num) throws 0Up {
        switch (AbstractC1600L6t.A09(num)) {
            case 0:
            case 6:
            case 7:
            case 13:
            case 14:
            case 16:
            case 18:
            case 20:
            case 21:
            case 22:
            case 26:
            case 28:
            case 34:
            case 35:
                return 16;
            case TonePalette.NEUTRAL /* 1 */:
                return 1000;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 9:
            case 23:
            case 31:
                return 24;
            case 4:
                return 22;
            case 5:
                return 18;
            case 8:
            case 12:
                return 32;
            case 10:
            case 15:
            case 19:
            case 30:
                return 8;
            case 11:
                return 4;
            case 17:
            case 24:
            case 27:
            case 29:
                return 12;
            case 25:
                return 0;
            case 32:
                return 9999;
            case 33:
                return 20;
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC6735NTd
    public boolean Aqf(Integer num) throws 0Up {
        switch (AbstractC1600L6t.A09(num)) {
            case 0:
            case TonePalette.NEUTRAL /* 1 */:
            case 7:
                return false;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
                return true;
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC6735NTd
    public float FuV(Integer num) throws 0Up {
        switch (AbstractC1601L6u.A06(num)) {
            case 0:
            case 5:
            case 30:
                return 28.0f;
            case TonePalette.NEUTRAL /* 1 */:
            case 27:
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                return 2.0f;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 8:
            case 46:
                return 44.0f;
            case 3:
            case 33:
                return 36.0f;
            case 4:
            case 15:
            case 19:
            case 32:
            case 45:
                return 32.0f;
            case 6:
                return 70.0f;
            case 7:
            case 17:
            case 39:
                return 60.0f;
            case 9:
                return 14.0f;
            case 10:
            case 36:
                return 48.0f;
            case 11:
                return 77.0f;
            case 12:
                return 360.0f;
            case 13:
                return 280.0f;
            case 14:
            case 16:
            case 29:
            case 42:
            case 47:
                return 24.0f;
            case 18:
            case 35:
                return 40.0f;
            case 20:
                return 0.0f;
            case 21:
                return 10.0f;
            case 22:
                return 112.0f;
            case 23:
                return 12.0f;
            case 24:
                return 132.0f;
            case 25:
                return 16.0f;
            case 26:
                return 18.0f;
            case 28:
            case 43:
                return 20.0f;
            case 31:
                return 30.0f;
            case 34:
                return 4.0f;
            case 37:
                return 52.0f;
            case 38:
                return 56.0f;
            case 40:
                return 72.0f;
            case 41:
                return 8.0f;
            case 48:
                return 22.0f;
            case 49:
                return 5.0f;
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC6735NTd
    public float FvC(MGQ mgq) throws 0Up {
        switch (4HW.A03(mgq)) {
            case 0:
            case 3:
            case 4:
            case 7:
            case 14:
            case 19:
            case 38:
            case 45:
            case 55:
            case 56:
            case 61:
            case 69:
            case 73:
            case 74:
            case 75:
            case 77:
            case 79:
            case 95:
            case 107:
                return 12.0f;
            case TonePalette.NEUTRAL /* 1 */:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 11:
            case 16:
            case 22:
            case 23:
            case 25:
            case 30:
            case 31:
            case 37:
            case 39:
            case 40:
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
            case 46:
            case 47:
            case 48:
            case 50:
            case 51:
            case 54:
            case 58:
            case 63:
            case 76:
            case 80:
            case 81:
            case 85:
            case 89:
            case 90:
            case 93:
            case 94:
            case 99:
            case 101:
            case 103:
            case 104:
            case 105:
                return 16.0f;
            case 5:
            case 10:
            case 12:
            case 17:
            case 28:
            case 29:
            case 32:
            case 57:
            case 64:
            case 70:
            case 86:
                return 8.0f;
            case 6:
            case 9:
            case 15:
            case 65:
            case 96:
            case 97:
            case 108:
                return 6.0f;
            case 8:
            case 18:
            case 34:
            case 36:
            case 71:
            case 98:
                return 4.0f;
            case 13:
            case 20:
            case 27:
            case 62:
            case 72:
            case 84:
            case 88:
            case 91:
            case 92:
            case 102:
                return 20.0f;
            case 21:
            case 26:
            case 78:
                return 24.0f;
            case 24:
            case 109:
            case 110:
                return 10.0f;
            case 33:
                return 3.0f;
            case 35:
                return 75.0f;
            case 41:
            case 60:
                return 0.0f;
            case 42:
            case 52:
                return 52.0f;
            case 43:
                return 36.0f;
            case 49:
                return 5.0f;
            case 53:
                return 44.0f;
            case 59:
                return 96.0f;
            case 66:
            case 87:
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                return 14.0f;
            case 67:
                return 2.0f;
            case 68:
                return 1.0f;
            case 82:
                return 18.0f;
            case 83:
                return 60.0f;
            case 106:
                return 9.0f;
            default:
                throw 18k.A1A();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.InterfaceC6735NTd
    public 2RE G1L(Integer num) throws 0Up {
        6IX r3;
        Integer num2;
        C1662L9d c1662L9dA00;
        float f;
        float f2 = 1.0001f;
        switch (AbstractC1601L6u.A06(num)) {
            case 0:
            case 4:
                r3 = 6IX.A08;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.0002f);
                f = 15.6f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case TonePalette.NEUTRAL /* 1 */:
            case 5:
                r3 = 6IX.A08;
                num2 = 0Rv.A0N;
                c1662L9dA00 = C1662L9d.A00(1.0002f);
                f = 15.6f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 22:
            case 24:
            case 30:
            case 31:
                r3 = 6IX.A08;
                num2 = 0Rv.A01;
                c1662L9dA00 = C1662L9d.A00(1.0001f);
                f = 15.2f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 3:
            case 23:
            case 25:
            case 32:
                r3 = 6IX.A08;
                num2 = 0Rv.A0N;
                c1662L9dA00 = C1662L9d.A00(1.0001f);
                f = 15.2f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 6:
            case 28:
                r3 = 6IX.A08;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.0001f);
                f = 13.5f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 7:
            case 29:
                r3 = 6IX.A08;
                num2 = 0Rv.A0N;
                c1662L9dA00 = C1662L9d.A00(1.0001f);
                f = 13.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 8:
                r3 = 6IX.A08;
                num2 = 0Rv.A0C;
                c1662L9dA00 = C1662L9d.A00(f2);
                f = 48.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 9:
                r3 = 6IX.A08;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(0.9485621f);
                f = 27.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 10:
                r3 = 6IX.A08;
                num2 = 0Rv.A00;
                f2 = 0.8892769f;
                c1662L9dA00 = C1662L9d.A00(f2);
                f = 48.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 11:
                r3 = 6IX.A08;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(0.9024375f);
                f = 43.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 12:
                r3 = 6IX.A08;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(0.9358808f);
                f = 34.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 13:
            case 14:
            case 17:
                r3 = 6IX.A08;
                num2 = 0Rv.A0C;
                c1662L9dA00 = C1662L9d.A00(1.0001f);
                f = 24.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 15:
            case 16:
            case 18:
            case 19:
                r3 = 6IX.A08;
                num2 = 0Rv.A0C;
                c1662L9dA00 = C1662L9d.A00(1.0001f);
                f = 17.1f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 20:
            case 21:
            case 35:
                r3 = 6IX.A08;
                num2 = 0Rv.A01;
                c1662L9dA00 = C1662L9d.A00(1.0001f);
                f = 11.1f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 26:
            case 33:
                r3 = 6IX.A08;
                num2 = 0Rv.A01;
                c1662L9dA00 = C1662L9d.A00(1.0001f);
                f = 13.5f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 27:
            case 34:
                r3 = 6IX.A08;
                num2 = 0Rv.A0N;
                c1662L9dA00 = C1662L9d.A00(1.0001f);
                f = 13.5f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            default:
                throw 18k.A1A();
        }
    }
}
