package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.dsp.core.ColorData;
import com.facebook.dsp.core.DspSpectrumRef;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;

/* JADX INFO: renamed from: X.MsB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5579MsB implements InterfaceC6735NTd {
    public static final C5579MsB A00 = new C5579MsB();

    @Override // X.InterfaceC6735NTd
    public C1627L7u AB3(Integer num) {
        return AbstractC1604L6x.A08(num);
    }

    @Override // X.InterfaceC6735NTd
    public C1661L9c ASO(Integer num) {
        3IL r1;
        float f;
        int iA09 = AbstractC1600L6t.A09(num);
        if (iA09 == 0) {
            r1 = 3IL.A0D;
            f = 1.0f;
        } else {
            if (iA09 != 15) {
                return L97.A00.ASO(num);
            }
            r1 = 3IL.A0r;
            f = 2.0f;
        }
        return new C1661L9c(r1, f);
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
            case 3:
            case 18:
            case 25:
            case 50:
            case 51:
            case 61:
            case 66:
            case 68:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 80:
            case 81:
            case 82:
            case 83:
            case 84:
            case 85:
            case 86:
            case 87:
            case 88:
            case 89:
            case 90:
            case 92:
            case 98:
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
            case 102:
            case 104:
            case 114:
            case 116:
            case 117:
            case 119:
            case 123:
            case 124:
            case 128:
            case 129:
            case 132:
            case 133:
            case 135:
            case 136:
            case 144:
            case 147:
            case 151:
            case 158:
            case 159:
            case 160:
            case 165:
            case 166:
            case 169:
            case 173:
            case 174:
            case 184:
            case 188:
            case 189:
            case 190:
            case 203:
            case 204:
            case 207:
            case 217:
            case 224:
            case 225:
            case 226:
            case 236:
            case 237:
            case 239:
            case 250:
            case 251:
            case 256:
            case 257:
            case 263:
            case 284:
            case 285:
            case 286:
            case 287:
            case 288:
            case 289:
            case 292:
            case 293:
            case 294:
            case 295:
            case 296:
            case 297:
            case 301:
            case 308:
            case 310:
            default:
                return L97.A00.AYT(r4);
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
                i = -332892;
                i2 = -10801403;
                return 7Br.A0M(i, i2);
            case 12:
                i = -4868165;
                i2 = -11381674;
                return 7Br.A0M(i, i2);
            case 13:
                i = -72474;
                i2 = -9234918;
                return 7Br.A0M(i, i2);
            case 14:
                i = -2364161;
                i2 = -15059585;
                return 7Br.A0M(i, i2);
            case 15:
                i = -1447189;
                i2 = -13092035;
                return 7Br.A0M(i, i2);
            case 16:
                i = -5000962;
                i2 = -12768638;
                return 7Br.A0M(i, i2);
            case 17:
                i = -2428716;
                i2 = -15383775;
                return 7Br.A0M(i, i2);
            case 19:
            case 34:
            case 37:
            case 43:
            case 149:
            case 153:
            case 215:
            case 220:
                i = -15658734;
                i2 = -1;
                return 7Br.A0M(i, i2);
            case 21:
            case 172:
            case 240:
            case 242:
            case 249:
            case 253:
            case 273:
            case 290:
            case 306:
                i = -16760612;
                i2 = -16743685;
                return 7Br.A0M(i, i2);
            case 22:
            case 180:
            case 191:
            case 230:
            case 231:
            case 232:
            case 259:
                i = -16760612;
                i2 = -10967041;
                return 7Br.A0M(i, i2);
            case 23:
                i = 2130723036;
                i2 = 2136516607;
                return 7Br.A0M(i, i2);
            case 24:
            case 120:
                i = -9934226;
                i2 = -5460046;
                return 7Br.A0M(i, i2);
            case 27:
            case 142:
            case 235:
                dspSpectrumRef = null;
                i3 = -3025963;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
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
            case 33:
                dspSpectrumRef = null;
                i3 = 268435455;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 35:
            case 38:
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
                dspSpectrumRef = null;
                i3 = -1;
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
            case 179:
            case 183:
            case 194:
            case 201:
                i = 638652690;
                i2 = 653522165;
                return 7Br.A0M(i, i2);
            case 41:
            case 196:
            case 198:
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
            case 49:
                i = -3854;
                i2 = -12117220;
                return 7Br.A0M(i, i2);
            case 52:
                i = -1247745;
                i2 = -15128755;
                return 7Br.A0M(i, i2);
            case 53:
            case 54:
            case 205:
                i = -16760612;
                i2 = -8471297;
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
                i = -3283457;
                i2 = -14793557;
                return 7Br.A0M(i, i2);
            case 60:
                i = -3740483;
                i2 = -15967964;
                return 7Br.A0M(i, i2);
            case 62:
                i = -4723484;
                i2 = -16231074;
                return 7Br.A0M(i, i2);
            case 65:
            case 209:
            case 223:
            case 260:
                i = 872415231;
                i2 = 857677600;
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
                i3 = -6566913;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 73:
                dspSpectrumRef = null;
                i3 = -9522177;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 79:
                dspSpectrumRef = null;
                i3 = -23985;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 91:
                dspSpectrumRef = null;
                i3 = -602291;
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
            case 101:
                dspSpectrumRef = null;
                i3 = 504434962;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 103:
                i = -2039068;
                i2 = -12368312;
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
            case 121:
                i = 420548882;
                i2 = 435418357;
                return 7Br.A0M(i, i2);
            case 122:
                i = 1276186898;
                i2 = 1291845631;
                return 7Br.A0M(i, i2);
            case 126:
                i = -2364161;
                i2 = -13092035;
                return 7Br.A0M(i, i2);
            case 127:
                i = -16760612;
                i2 = -1;
                return 7Br.A0M(i, i2);
            case 131:
                i = 638652690;
                i2 = 872415231;
                return 7Br.A0M(i, i2);
            case 137:
                dspSpectrumRef = null;
                i3 = 672207122;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 138:
            case 140:
            case 233:
            case 234:
                i = -9934226;
                i2 = -6183768;
                return 7Br.A0M(i, i2);
            case 141:
                i = 2131824914;
                i2 = 1291845631;
                return 7Br.A0M(i, i2);
            case 143:
                i = -1;
                i2 = -14145237;
                return 7Br.A0M(i, i2);
            case 145:
                i = -16760612;
                i2 = -16751392;
                return 7Br.A0M(i, i2);
            case 148:
            case 152:
            case 195:
            case 197:
            case 216:
            case 221:
                dspSpectrumRef = null;
                i3 = -789259;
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
            case 175:
                dspSpectrumRef = null;
                i3 = -13658881;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 176:
                i = -3025963;
                i2 = -12368312;
                return 7Br.A0M(i, i2);
            case 181:
            case 192:
                i = 637550812;
                i2 = 643344383;
                return 7Br.A0M(i, i2);
            case 187:
                i = -3025963;
                i2 = -9934226;
                return 7Br.A0M(i, i2);
            case 206:
                i = 637550812;
                i2 = 645840127;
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
            case 252:
                dspSpectrumRef = null;
                i3 = -5056513;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 254:
                i = -1447189;
                i2 = -9341833;
                return 7Br.A0M(i, i2);
            case 258:
                dspSpectrumRef = null;
                i3 = -1447189;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 261:
            case 262:
                i = -16760612;
                i2 = -13658881;
                return 7Br.A0M(i, i2);
            case 264:
                i = -1247745;
                i2 = -16117468;
                return 7Br.A0M(i, i2);
            case 267:
                i = -1443611;
                i2 = -16444151;
                return 7Br.A0M(i, i2);
            case 268:
                i = -3356;
                i2 = -14676986;
                return 7Br.A0M(i, i2);
            case 269:
                i = -789506;
                i2 = -15593947;
                return 7Br.A0M(i, i2);
            case 270:
                i = -3850;
                i2 = -14677231;
                return 7Br.A0M(i, i2);
            case 271:
                i = -1705996;
                i2 = -16640999;
                return 7Br.A0M(i, i2);
            case 272:
                i = -264753;
                i2 = -14873083;
                return 7Br.A0M(i, i2);
            case 274:
                i = -3283457;
                i2 = -15128755;
                return 7Br.A0M(i, i2);
            case 277:
                i = -3740483;
                i2 = -15716583;
                return 7Br.A0M(i, i2);
            case 278:
                i = -9287;
                i2 = -12182258;
                return 7Br.A0M(i, i2);
            case 279:
                i = -2105345;
                i2 = -14080952;
                return 7Br.A0M(i, i2);
            case 280:
                i = -206363;
                i2 = -12117469;
                return 7Br.A0M(i, i2);
            case 281:
                i = -4723484;
                i2 = -16110284;
                return 7Br.A0M(i, i2);
            case 282:
                i = -531841;
                i2 = -12443643;
                return 7Br.A0M(i, i2);
            case 283:
            case 291:
                i = -10723743;
                i2 = -8289145;
                return 7Br.A0M(i, i2);
            case 298:
            case 299:
            case 307:
                dspSpectrumRef = null;
                i3 = -13487051;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 300:
                dspSpectrumRef = null;
                i3 = -10967041;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i3, i3);
            case 305:
                i = -7368042;
                i2 = -8289145;
                return 7Br.A0M(i, i2);
            case 311:
                i = -14145237;
                i2 = -1447189;
                return 7Br.A0M(i, i2);
        }
    }

    @Override // X.InterfaceC6735NTd
    public int Aao(Integer num) {
        return AbstractC1604L6x.A06(num);
    }

    @Override // X.InterfaceC6735NTd
    public boolean Aqf(Integer num) {
        if (AbstractC1601L6u.A06(num) != 7) {
            return L97.A00.Aqf(num);
        }
        return true;
    }

    @Override // X.InterfaceC6735NTd
    public float FuV(Integer num) {
        return AbstractC1604L6x.A02(num);
    }

    @Override // X.InterfaceC6735NTd
    public float FvC(MGQ mgq) {
        return AbstractC1604L6x.A01(mgq);
    }

    @Override // X.InterfaceC6735NTd
    public 2RE G1L(Integer num) {
        6IX r3;
        Integer num2;
        C1662L9d c1662L9dA00;
        float f;
        switch (AbstractC1601L6u.A06(num)) {
            case 0:
            case 4:
                r3 = 6IX.A02;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.062832f);
                f = 15.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case TonePalette.NEUTRAL /* 1 */:
            case 5:
            case 19:
                r3 = 6IX.A02;
                num2 = 0Rv.A0C;
                c1662L9dA00 = C1662L9d.A00(1.062832f);
                f = 15.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r3 = 6IX.A02;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.0315722f);
                f = 17.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 3:
            case 15:
            case 18:
                r3 = 6IX.A02;
                num2 = 0Rv.A0C;
                c1662L9dA00 = C1662L9d.A00(1.0315722f);
                f = 17.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 6:
            case 28:
                r3 = 6IX.A02;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.1037102f);
                f = 13.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 7:
            case 16:
            case 29:
                r3 = 6IX.A02;
                num2 = 0Rv.A0C;
                c1662L9dA00 = C1662L9d.A00(1.1037102f);
                f = 13.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 8:
            case 10:
                r3 = 6IX.A02;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(0.91521645f);
                f = 54.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 9:
                r3 = 6IX.A02;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(0.97426265f);
                f = 27.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 11:
                r3 = 6IX.A02;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(0.92688835f);
                f = 43.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 12:
                r3 = 6IX.A02;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(0.9612377f);
                f = 34.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 13:
            case 14:
            case 17:
                r3 = 6IX.A02;
                num2 = 0Rv.A0C;
                c1662L9dA00 = C1662L9d.A00(0.97426265f);
                f = 27.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 20:
                r3 = 6IX.A02;
                num2 = 0Rv.A01;
                c1662L9dA00 = C1662L9d.A00(1.159453f);
                f = 11.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 21:
                r3 = 6IX.A02;
                num2 = 0Rv.A0N;
                c1662L9dA00 = C1662L9d.A00(1.159453f);
                f = 11.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 22:
            case 30:
            case 31:
                r3 = 6IX.A02;
                num2 = 0Rv.A01;
                c1662L9dA00 = C1662L9d.A00(1.0315722f);
                f = 17.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 23:
            case 32:
                r3 = 6IX.A02;
                num2 = 0Rv.A0N;
                c1662L9dA00 = C1662L9d.A00(1.0315722f);
                f = 17.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 24:
            case 33:
                r3 = 6IX.A02;
                num2 = 0Rv.A01;
                c1662L9dA00 = C1662L9d.A00(1.062832f);
                f = 15.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 25:
            case 34:
                r3 = 6IX.A02;
                num2 = 0Rv.A0N;
                c1662L9dA00 = C1662L9d.A00(1.062832f);
                f = 15.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 26:
            case 35:
                r3 = 6IX.A02;
                num2 = 0Rv.A01;
                c1662L9dA00 = C1662L9d.A00(1.1037102f);
                f = 13.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            case 27:
                r3 = 6IX.A02;
                num2 = 0Rv.A0N;
                c1662L9dA00 = C1662L9d.A00(1.1037102f);
                f = 13.0f;
                return 7Bs.A0H(c1662L9dA00, num2, r3, f);
            default:
                return L97.A00.G1L(num);
        }
    }
}
