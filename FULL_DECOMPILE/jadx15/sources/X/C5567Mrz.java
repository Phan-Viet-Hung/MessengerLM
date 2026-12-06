package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.dsp.core.ColorData;
import com.facebook.dsp.core.DspSpectrumRef;
import com.facebook.fds.dualprofilephoto.FDSDualProfilePhoto;

/* JADX INFO: renamed from: X.Mrz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5567Mrz implements InterfaceC6735NTd {
    public static final C5567Mrz A00 = new C5567Mrz();

    @Override // X.InterfaceC6735NTd
    public C1627L7u AB3(Integer num) {
        return AbstractC1604L6x.A08(num);
    }

    @Override // X.InterfaceC6735NTd
    public C1661L9c ASO(Integer num) {
        3IL r1;
        float f;
        int iA06 = AbstractC1601L6u.A06(num);
        if (iA06 == 12) {
            r1 = 3IL.A0H;
            f = 1.0f;
        } else {
            if (iA06 != 13) {
                return L97.A00.ASO(num);
            }
            r1 = 3IL.A0Y;
            f = 0.0f;
        }
        return new C1661L9c(r1, f);
    }

    @Override // X.InterfaceC6735NTd
    public ColorData AYT(3IL r4) {
        int i;
        int i2;
        int i3;
        int i4;
        DspSpectrumRef dspSpectrumRef;
        int i5;
        switch (4HW.A03(r4)) {
            case 0:
                i = -14931149;
                i4 = -3419431;
                return 7Br.A0M(i, i4);
            case TonePalette.NEUTRAL /* 1 */:
                i2 = 2132552499;
                i3 = 1724633817;
                return 7Br.A0M(i2, i3);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                i = -16777216;
                i4 = -16777216;
                return 7Br.A0M(i, i4);
            case 3:
            case 57:
            case 98:
            case 106:
            case 147:
            case 148:
            case 152:
            case 159:
            case 160:
            case 165:
            case 169:
            case 216:
            case 221:
            case 313:
            case 314:
                i = -1;
                i4 = -1;
                return 7Br.A0M(i, i4);
            case 4:
            case 69:
            case 121:
            case 130:
                i = 421276467;
                i4 = 436207615;
                return 7Br.A0M(i, i4);
            case 5:
            case 115:
            case 125:
                i2 = -13350828;
                i3 = -2169879;
                return 7Br.A0M(i2, i3);
            case 6:
                i = -920329;
                i4 = -14141117;
                return 7Br.A0M(i, i4);
            case 7:
            case 71:
                i = -2169879;
                i4 = -13350828;
                return 7Br.A0M(i, i4);
            case 8:
                i = -920329;
                i4 = -15787746;
                return 7Br.A0M(i, i4);
            case 9:
                i2 = -1;
                i3 = -15787746;
                return 7Br.A0M(i2, i3);
            case 10:
                i = -1307238105;
                i4 = -1307238105;
                return 7Br.A0M(i, i4);
            case 11:
                i = -3155;
                i4 = 2142198272;
                return 7Br.A0M(i, i4);
            case 12:
            case 16:
            case 18:
            case 23:
            case 25:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case FDSDualProfilePhoto.MIN_TOUCH_TARGET_SIZE_DP /* 44 */:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 59:
            case 60:
            case 61:
            case 62:
            case 66:
            case 67:
            case 72:
            case 73:
            case 74:
            case 75:
            case 76:
            case 77:
            case 78:
            case 79:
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
            case 91:
            case 92:
            case 103:
            case 104:
            case 105:
            case 117:
            case 119:
            case 123:
            case 141:
            case 164:
            case 168:
            case 171:
            case 173:
            case 174:
            case 175:
            case 176:
            case 177:
            case 178:
            case 179:
            case 180:
            case 181:
            case 182:
            case 183:
            case 186:
            case 187:
            case 189:
            case 190:
            case 191:
            case 192:
            case 193:
            case 194:
            case 195:
            case 196:
            case 197:
            case 198:
            case 199:
            case 200:
            case 201:
            case 202:
            case 203:
            case 204:
            case 205:
            case 206:
            case 207:
            case 210:
            case 211:
            case 222:
            case 236:
            case 237:
            case 238:
            case 254:
            case 261:
            case 263:
            case 264:
            case 265:
            case 266:
            case 267:
            case 268:
            case 269:
            case 270:
            case 271:
            case 272:
            case 273:
            case 274:
            case 275:
            case 276:
            case 277:
            case 278:
            case 279:
            case 280:
            case 281:
            case 282:
            case 283:
            case 284:
            case 285:
            case 286:
            case 287:
            case 288:
            case 289:
            case 290:
            case 291:
            case 292:
            case 293:
            case 294:
            case 295:
            case 296:
            case 297:
            case 299:
            case 301:
            case 308:
            case 310:
            case 311:
            case 312:
            default:
                return L97.A00.AYT(r4);
            case 13:
                i = -20041;
                i4 = 2141850142;
                return 7Br.A0M(i, i4);
            case 14:
                i2 = -5253121;
                i3 = 2130725817;
                return 7Br.A0M(i2, i3);
            case 15:
                i = -1643537;
                i4 = -13943482;
                return 7Br.A0M(i, i4);
            case 17:
                i = -4590166;
                i4 = 2130738462;
                return 7Br.A0M(i, i4);
            case 19:
            case 93:
            case 155:
            case 163:
            case 167:
            case 214:
            case 219:
                i = -14931149;
                i4 = -1;
                return 7Br.A0M(i, i4);
            case 20:
            case 118:
            case 156:
            case 157:
            case 185:
            case 303:
            case 304:
                i2 = -1;
                i3 = -14931149;
                return 7Br.A0M(i2, i3);
            case 21:
            case 22:
            case 172:
            case 188:
            case 240:
            case 242:
            case 249:
            case 250:
            case 306:
                i = -16751392;
                i4 = -12081670;
                return 7Br.A0M(i, i4);
            case 24:
            case 140:
                i = -9996150;
                i4 = -8022620;
                return 7Br.A0M(i, i4);
            case 26:
            case 218:
                i2 = -3419431;
                i3 = -12166551;
                return 7Br.A0M(i2, i3);
            case 27:
            case 253:
                i = -3419431;
                i4 = -3419431;
                return 7Br.A0M(i, i4);
            case 55:
                i = -1;
                i4 = -14141117;
                return 7Br.A0M(i, i4);
            case 56:
                i = -14931149;
                i4 = -12166551;
                return 7Br.A0M(i, i4);
            case 58:
            case 64:
            case 65:
            case 143:
            case 248:
            case 260:
                i = -1;
                i4 = -14931149;
                return 7Br.A0M(i, i4);
            case 63:
                i = -920329;
                i4 = -14931149;
                return 7Br.A0M(i, i4);
            case 68:
                i = 422856788;
                i4 = 1712265502;
                return 7Br.A0M(i, i4);
            case 70:
            case 139:
            case 245:
                i = -2169879;
                i4 = -12166551;
                return 7Br.A0M(i, i4);
            case 94:
                i = -3419431;
                i4 = -13350828;
                return 7Br.A0M(i, i4);
            case 95:
                i = 1058810675;
                i4 = 654311423;
                return 7Br.A0M(i, i4);
            case 96:
                i2 = -2169879;
                i3 = -14141117;
                return 7Br.A0M(i2, i3);
            case 97:
                i = -16116969;
                i4 = -920329;
                return 7Br.A0M(i, i4);
            case 99:
                i = -8088413;
                i4 = -10654597;
                return 7Br.A0M(i, i4);
            case FDSDualProfilePhoto.RELEASE_ANIMATION_DURATION_MS /* 100 */:
                dspSpectrumRef = null;
                i5 = -1711276033;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i5, i5);
            case 101:
                i = 859064404;
                i4 = -1727063778;
                return 7Br.A0M(i, i4);
            case 102:
            case 133:
                i = -2345156;
                i4 = -1024151;
                return 7Br.A0M(i, i4);
            case 107:
                i2 = 1073741823;
                i3 = 436207615;
                return 7Br.A0M(i2, i3);
            case 108:
                i = 872415231;
                i4 = 352321535;
                return 7Br.A0M(i, i4);
            case 109:
                i = 654311423;
                i4 = 268435455;
                return 7Br.A0M(i, i4);
            case 110:
                i = 436207615;
                i4 = 184549375;
                return 7Br.A0M(i, i4);
            case 111:
                i2 = 218103807;
                i3 = 100663295;
                return 7Br.A0M(i2, i3);
            case 112:
                i = -14931149;
                i4 = -920329;
                return 7Br.A0M(i, i4);
            case 113:
            case 134:
                i = 1929379839;
                i4 = 1914448691;
                return 7Br.A0M(i, i4);
            case 114:
            case 124:
            case 126:
            case 127:
            case 151:
            case 209:
            case 217:
                i = 16777215;
                i4 = 16777215;
                return 7Br.A0M(i, i4);
            case 116:
                i = 201326592;
                i4 = 436207615;
                return 7Br.A0M(i, i4);
            case 120:
                i = -9996150;
                i4 = -5786689;
                return 7Br.A0M(i, i4);
            case 122:
            case 161:
                i = 1276914483;
                i4 = 1291845631;
                return 7Br.A0M(i, i4);
            case 128:
                i = -3667416;
                i4 = -1024151;
                return 7Br.A0M(i, i4);
            case 129:
                i = -10535;
                i4 = 1727029097;
                return 7Br.A0M(i, i4);
            case 131:
                i = 639380275;
                i4 = 872415231;
                return 7Br.A0M(i, i4);
            case 132:
                i = 1291845631;
                i4 = 1291845631;
                return 7Br.A0M(i, i4);
            case 135:
            case 136:
                i = -1728053248;
                i4 = -1728053248;
                return 7Br.A0M(i, i4);
            case 137:
                i = 204752980;
                i4 = -1727063778;
                return 7Br.A0M(i, i4);
            case 138:
            case 244:
                i2 = -8022620;
                i3 = -9996150;
                return 7Br.A0M(i2, i3);
            case 142:
                i = 1929379839;
                i4 = 1929379839;
                return 7Br.A0M(i, i4);
            case 144:
                i = -16745186;
                i4 = -14101966;
                return 7Br.A0M(i, i4);
            case 145:
                i = -16751392;
                i4 = -16751392;
                return 7Br.A0M(i, i4);
            case 146:
                i = -1;
                i4 = -14338497;
                return 7Br.A0M(i, i4);
            case 149:
            case 153:
            case 215:
            case 220:
                i = -16116969;
                i4 = -1;
                return 7Br.A0M(i, i4);
            case 150:
            case 154:
            case 213:
                i = -14931149;
                i4 = -14931149;
                return 7Br.A0M(i, i4);
            case 158:
                i = -2944720;
                i4 = -2944720;
                return 7Br.A0M(i, i4);
            case 162:
                i = -1509949441;
                i4 = -14931149;
                return 7Br.A0M(i, i4);
            case 166:
                i = 204752980;
                i4 = 856627486;
                return 7Br.A0M(i, i4);
            case 170:
                i = -1;
                i4 = 855638016;
                return 7Br.A0M(i, i4);
            case 184:
                i = 872415231;
                i4 = 872415231;
                return 7Br.A0M(i, i4);
            case 208:
                i = 167772160;
                i4 = 822083583;
                return 7Br.A0M(i, i4);
            case 212:
                i2 = -1643537;
                i3 = -15392473;
                return 7Br.A0M(i2, i3);
            case 223:
                i = 872415231;
                i4 = 857022759;
                return 7Br.A0M(i, i4);
            case 224:
                i = -2944720;
                i4 = -295545;
                return 7Br.A0M(i, i4);
            case 225:
            case 226:
                i2 = -2944720;
                i3 = -295545;
                return 7Br.A0M(i2, i3);
            case 227:
            case 229:
            case 255:
                i = -3419431;
                i4 = -12166551;
                return 7Br.A0M(i, i4);
            case 228:
                i = 2144064217;
                i4 = 2135317097;
                return 7Br.A0M(i, i4);
            case 230:
            case 231:
            case 232:
                i = -16751392;
                i4 = -11818498;
                return 7Br.A0M(i, i4);
            case 233:
            case 234:
            case 262:
                i2 = -12166551;
                i3 = -3419431;
                return 7Br.A0M(i2, i3);
            case 235:
                i = -1291845633;
                i4 = -1291845633;
                return 7Br.A0M(i, i4);
            case 239:
                i = 1913262871;
                i4 = 1913262871;
                return 7Br.A0M(i, i4);
            case 241:
            case 243:
                i = -5786689;
                i4 = -8022620;
                return 7Br.A0M(i, i4);
            case 246:
                i = -13350828;
                i4 = -3419431;
                return 7Br.A0M(i, i4);
            case 247:
                i = 1714702420;
                i4 = 1724633817;
                return 7Br.A0M(i, i4);
            case 251:
                i = 1711301856;
                i4 = 1715971578;
                return 7Br.A0M(i, i4);
            case 252:
                i2 = 1711301856;
                i3 = 1715971578;
                return 7Br.A0M(i2, i3);
            case 256:
                i = -920329;
                i4 = -10258294;
                return 7Br.A0M(i, i4);
            case 257:
                i2 = -394244;
                i3 = -12100758;
                return 7Br.A0M(i2, i3);
            case 258:
                i = -1380880;
                i4 = -12890276;
                return 7Br.A0M(i, i4);
            case 259:
                i = -16752224;
                i4 = -8209946;
                return 7Br.A0M(i, i4);
            case 298:
            case 307:
                i = -14141117;
                i4 = -14141117;
                return 7Br.A0M(i, i4);
            case 300:
                i = -12081670;
                i4 = -12081670;
                return 7Br.A0M(i, i4);
            case 302:
                i = -14931149;
                i4 = -2169879;
                return 7Br.A0M(i, i4);
            case 305:
                i = -8022620;
                i4 = -5786689;
                return 7Br.A0M(i, i4);
            case 309:
                i = -15787746;
                i4 = -15787746;
                return 7Br.A0M(i, i4);
            case 315:
                dspSpectrumRef = null;
                i5 = 1728053247;
                return new ColorData(dspSpectrumRef, dspSpectrumRef, i5, i5);
            case 316:
                i = -5285376;
                i4 = -9166;
                return 7Br.A0M(i, i4);
        }
    }

    @Override // X.InterfaceC6735NTd
    public int Aao(Integer num) {
        switch (AbstractC1601L6u.A06(num)) {
            case 0:
            case 7:
            case 13:
            case 14:
            case 18:
            case 20:
            case 22:
            case 26:
            case 27:
            case 28:
            case 31:
            case 34:
            case 35:
                return 12;
            case TonePalette.NEUTRAL /* 1 */:
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
            case 19:
            case 21:
            case 23:
            case 24:
            case 25:
            case 32:
            default:
                return L97.A00.Aao(num);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 3:
                return 16;
            case 10:
            case 16:
            case 29:
                return 8;
            case 11:
            case 15:
            case 17:
            case 30:
            case 33:
                return 4;
            case 12:
                return 24;
        }
    }

    @Override // X.InterfaceC6735NTd
    public boolean Aqf(Integer num) {
        int iA09 = AbstractC1600L6t.A09(num);
        if (iA09 == 0) {
            return true;
        }
        if (iA09 == 4 || iA09 == 5 || iA09 == 9) {
            return false;
        }
        return L97.A00.Aqf(num);
    }

    @Override // X.InterfaceC6735NTd
    public float FuV(Integer num) {
        return AbstractC1604L6x.A02(num);
    }

    @Override // X.InterfaceC6735NTd
    public float FvC(MGQ mgq) {
        if (4HW.A03(mgq) == 5) {
            return 6.0f;
        }
        return L97.A00.FvC(mgq);
    }

    @Override // X.InterfaceC6735NTd
    public 2RE G1L(Integer num) {
        6IX r7;
        Integer num2;
        C1662L9d c1662L9dA00;
        float f;
        float f2;
        switch (AbstractC1601L6u.A06(num)) {
            case 0:
            case 4:
                r7 = 6IX.A07;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.04f);
                f = 15.0f;
                f2 = -0.02f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
            case TonePalette.NEUTRAL /* 1 */:
            case 5:
                r7 = 6IX.A05;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.04f);
                f = 15.0f;
                f2 = -0.02f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            case 22:
            case 24:
            case 30:
            case 31:
                r7 = 6IX.A06;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(0.96f);
                f = 16.0f;
                f2 = -0.1f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
            case 3:
            case 23:
            case 25:
            case 32:
                r7 = 6IX.A05;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(0.96f);
                f = 16.0f;
                f2 = -0.1f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
            case 6:
            case 28:
                r7 = 6IX.A07;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.1f);
                f = 13.0f;
                f2 = -0.04f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
            case 7:
            case 29:
                r7 = 6IX.A05;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.06f);
                f = 13.0f;
                f2 = -0.04f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
            case 8:
                r7 = 6IX.A08;
                num2 = 0Rv.A0C;
                c1662L9dA00 = C1662L9d.A00(1.0001f);
                f = 48.0f;
                f2 = 0.9f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
            case 9:
            case 10:
            case 11:
            case 12:
            default:
                return L97.A00.G1L(num);
            case 13:
            case 14:
            case 17:
                r7 = 6IX.A03;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(0.96f);
                f = 24.0f;
                f2 = 0.12f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
            case 15:
            case 16:
            case 18:
            case 19:
                r7 = 6IX.A05;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.001f);
                f = 17.0f;
                f2 = 0.06f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
            case 20:
            case 21:
            case 35:
                r7 = 6IX.A04;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.27f);
                f = 11.0f;
                f2 = -0.04f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
            case 26:
            case 33:
                r7 = 6IX.A06;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.04f);
                f = 15.0f;
                f2 = -0.06f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
            case 27:
            case 34:
                r7 = 6IX.A05;
                num2 = 0Rv.A00;
                c1662L9dA00 = C1662L9d.A00(1.04f);
                f = 15.0f;
                f2 = -0.06f;
                return new 2RE(c1662L9dA00, num2, r7, f, f2);
        }
    }
}
