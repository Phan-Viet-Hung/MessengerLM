package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.dsp.core.ColorData;
import com.facebook.dsp.core.DspSpectrumRef;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class L94 implements InterfaceC6735NTd {
    public static final L94 A00 = new L94();

    @Override // X.InterfaceC6735NTd
    public C1627L7u AB3(Integer num) {
        return AbstractC1600L6t.A0M(num).AB3(num);
    }

    @Override // X.InterfaceC6735NTd
    public C1661L9c ASO(Integer num) {
        return AbstractC1600L6t.A0M(num).ASO(num);
    }

    @Override // X.InterfaceC6735NTd
    public ColorData AYT(3IL r4) {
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
                i = -15658734;
                i2 = -789259;
                return 7Br.A0M(i, i2);
            case TonePalette.NEUTRAL /* 1 */:
                i = 2131824914;
                i2 = 1727263989;
                return 7Br.A0M(i, i2);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                dspSpectrumRef = null;
                i3 = -16777216;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 3:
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
                i = 420548882;
                i2 = 436207615;
                return 7Br.A0M(i, i2);
            case 5:
            case 115:
            case 125:
                i = -12368312;
                i2 = -2039068;
                return 7Br.A0M(i, i2);
            case 6:
                i = -789259;
                i2 = -13092035;
                return 7Br.A0M(i, i2);
            case 7:
            case 26:
            case 71:
            case 96:
            case 139:
            case 245:
                i = -2039068;
                i2 = -11842225;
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
                i = -789259;
                i2 = -15658734;
                return 7Br.A0M(i, i2);
            case 9:
            case 185:
                i = -1;
                i2 = -15658734;
                return 7Br.A0M(i, i2);
            case 10:
            case 30:
                dspSpectrumRef = null;
                i3 = -1306583264;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 11:
                i = -201595;
                i2 = -10670588;
                return 7Br.A0M(i, i2);
            case 12:
                i = -1447189;
                i2 = -11381674;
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
                i = -1447189;
                i2 = -13092035;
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
            case 127:
            case 149:
            case 153:
            case 215:
            case 220:
                i = -15658734;
                i2 = -1;
                return 7Br.A0M(i, i2);
            case 21:
            case 188:
            case 240:
            case 242:
            case 249:
            case 253:
            case 306:
                i = -16751392;
                i2 = -16743685;
                return 7Br.A0M(i, i2);
            case 22:
            case 230:
            case 231:
            case 232:
            case 259:
                i = -16751392;
                i2 = -11818498;
                return 7Br.A0M(i, i2);
            case 23:
            case 25:
            case 33:
            case 35:
            case 38:
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 172:
            case 173:
            case 174:
            case 175:
            case 180:
            case 181:
            case 189:
            case 190:
            case 191:
            case 198:
            case 203:
            case 204:
            case 205:
            case 206:
            case 207:
            case 236:
            case 237:
            case 310:
            case 312:
            case 317:
            default:
                return L99.A00.AYT(r4);
            case 24:
            case 120:
            case 261:
                i = -9934226;
                i2 = -5460046;
                return 7Br.A0M(i, i2);
            case 27:
                i = -8289145;
                i2 = -3025963;
                return 7Br.A0M(i, i2);
            case 28:
                i = -1292634891;
                i2 = -1306583264;
                return 7Br.A0M(i, i2);
            case 29:
                i = -1292634891;
                i2 = 1713315616;
                return 7Br.A0M(i, i2);
            case 31:
                dspSpectrumRef = null;
                i3 = 1713315616;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 32:
                dspSpectrumRef = null;
                i3 = -1292634891;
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
                i3 = -15658734;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 40:
            case 183:
            case 201:
                i = 638652690;
                i2 = 653522165;
                return 7Br.A0M(i, i2);
            case 41:
            case 196:
            case 202:
                dspSpectrumRef = null;
                i3 = 653522165;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 42:
            case 199:
                dspSpectrumRef = null;
                i3 = 638652690;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 46:
            case 63:
            case 208:
            case 210:
            case 265:
            case 275:
                i = -789259;
                i2 = -14145237;
                return 7Br.A0M(i, i2);
            case 47:
            case 48:
            case 222:
                i = -14145237;
                i2 = -4868165;
                return 7Br.A0M(i, i2);
            case 55:
            case 146:
                i = -1;
                i2 = -13487051;
                return 7Br.A0M(i, i2);
            case 56:
                i = -13487051;
                i2 = -789259;
                return 7Br.A0M(i, i2);
            case 58:
            case 64:
            case 248:
                i = -1;
                i2 = -14737632;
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
                i = 872415231;
                i2 = -14737632;
                return 7Br.A0M(i, i2);
            case 67:
                i = -14145237;
                i2 = -3025963;
                return 7Br.A0M(i, i2);
            case 70:
                i = -2039068;
                i2 = -11381674;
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
                dspSpectrumRef = null;
                i3 = -16743685;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 75:
            case 145:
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
                i = -6183768;
                i2 = -9934226;
                return 7Br.A0M(i, i2);
            case 99:
            case 244:
            case 247:
            case 255:
                i = -7368042;
                i2 = -9934226;
                return 7Br.A0M(i, i2);
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                dspSpectrumRef = null;
                i3 = -1711276033;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 101:
                dspSpectrumRef = null;
                i3 = 504434962;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 102:
            case 128:
            case 133:
            case 224:
            case 225:
            case 226:
                i = -2944720;
                i2 = -295545;
                return 7Br.A0M(i, i2);
            case 103:
                i = -2039068;
                i2 = -12368312;
                return 7Br.A0M(i, i2);
            case 104:
                i = -15173646;
                i2 = -1;
                return 7Br.A0M(i, i2);
            case 105:
                i = -11381674;
                i2 = -2039068;
                return 7Br.A0M(i, i2);
            case 106:
            case 112:
                i = -13092035;
                i2 = -3881271;
                return 7Br.A0M(i, i2);
            case 107:
                i = 1068281778;
                i2 = 436207615;
                return 7Br.A0M(i, i2);
            case 108:
                i = 866955186;
                i2 = 352321535;
                return 7Br.A0M(i, i2);
            case 109:
                i = 648851378;
                i2 = 268435455;
                return 7Br.A0M(i, i2);
            case 110:
                i = 430747570;
                i2 = 184549375;
                return 7Br.A0M(i, i2);
            case 111:
                i = 212643762;
                i2 = 100663295;
                return 7Br.A0M(i, i2);
            case 113:
            case 134:
                i = 1929379839;
                i2 = 1913721106;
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
                i = 420548882;
                i2 = 435418357;
                return 7Br.A0M(i, i2);
            case 122:
                i = 1276186898;
                i2 = 1291845631;
                return 7Br.A0M(i, i2);
            case 123:
                dspSpectrumRef = null;
                i3 = -16089857;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 126:
                i = -2039068;
                i2 = -13487051;
                return 7Br.A0M(i, i2);
            case 129:
                i = -10021;
                i2 = 1727757703;
                return 7Br.A0M(i, i2);
            case 131:
                i = 638652690;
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
                i3 = 672207122;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 138:
            case 140:
            case 233:
            case 234:
            case 262:
                i = -9934226;
                i2 = -6183768;
                return 7Br.A0M(i, i2);
            case 141:
                i = 2131824914;
                i2 = 1291845631;
                return 7Br.A0M(i, i2);
            case 142:
            case 235:
                dspSpectrumRef = null;
                i3 = -3025963;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 143:
                i = -1;
                i2 = -14145237;
                return 7Br.A0M(i, i2);
            case 144:
                i = -15434967;
                i2 = -12796894;
                return 7Br.A0M(i, i2);
            case 148:
            case 152:
            case 195:
            case 216:
            case 221:
                dspSpectrumRef = null;
                i3 = -789259;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 158:
                dspSpectrumRef = null;
                i3 = -2944720;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 161:
                i = 1276186898;
                i2 = 1291056373;
                return 7Br.A0M(i, i2);
            case 162:
                i = -1510738699;
                i2 = -15658734;
                return 7Br.A0M(i, i2);
            case 170:
                i = -1;
                i2 = 856756498;
                return 7Br.A0M(i, i2);
            case 171:
            case 177:
            case 276:
                i = -2039068;
                i2 = -14145237;
                return 7Br.A0M(i, i2);
            case 176:
            case 179:
            case 192:
            case 194:
                i = -3025963;
                i2 = -12368312;
                return 7Br.A0M(i, i2);
            case 184:
                dspSpectrumRef = null;
                i3 = 872415231;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 187:
                i = -3025963;
                i2 = -9934226;
                return 7Br.A0M(i, i2);
            case 197:
                i = -789259;
                i2 = -90714;
                return 7Br.A0M(i, i2);
            case 209:
            case 223:
            case 260:
                i = 872415231;
                i2 = 857677600;
                return 7Br.A0M(i, i2);
            case 211:
                i = -1447189;
                i2 = -13487051;
                return 7Br.A0M(i, i2);
            case 212:
                i = -1447189;
                i2 = -14737632;
                return 7Br.A0M(i, i2);
            case 218:
            case 227:
            case 229:
                i = -3025963;
                i2 = -11381674;
                return 7Br.A0M(i, i2);
            case 228:
                i = 2144457685;
                i2 = 2136101974;
                return 7Br.A0M(i, i2);
            case 238:
                i = 428839574;
                i2 = 865047190;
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
                i = -1447189;
                i2 = -9341833;
                return 7Br.A0M(i, i2);
            case 258:
                dspSpectrumRef = null;
                i3 = -1447189;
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
                i = -10723743;
                i2 = -8289145;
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
            case 299:
            case 307:
                dspSpectrumRef = null;
                i3 = -13487051;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 300:
                dspSpectrumRef = null;
                i3 = -11818498;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 305:
                i = -7368042;
                i2 = -8289145;
                return 7Br.A0M(i, i2);
            case 311:
                i = -14145237;
                i2 = -1447189;
                return 7Br.A0M(i, i2);
            case 315:
                dspSpectrumRef = null;
                i3 = 1728053247;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 316:
                i = -6922749;
                i2 = -2713596;
                return 7Br.A0M(i, i2);
            case 318:
                dspSpectrumRef = null;
                i3 = -7543191;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
        }
    }

    @Override // X.InterfaceC6735NTd
    public int Aao(Integer num) {
        return AbstractC1600L6t.A0M(num).Aao(num);
    }

    @Override // X.InterfaceC6735NTd
    public boolean Aqf(Integer num) {
        return AbstractC1600L6t.A0M(num).Aqf(num);
    }

    @Override // X.InterfaceC6735NTd
    public float FuV(Integer num) {
        return AbstractC1600L6t.A0M(num).FuV(num);
    }

    @Override // X.InterfaceC6735NTd
    public float FvC(MGQ mgq) {
        return AbstractC1600L6t.A0M(mgq).FvC(mgq);
    }

    @Override // X.InterfaceC6735NTd
    public 2RE G1L(Integer num) {
        return AbstractC1600L6t.A0M(num).G1L(num);
    }
}
