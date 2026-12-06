package X;

import app.hushmessenger.extension.MaterialYouTheme;

/* JADX INFO: renamed from: X.MQk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4459MQk {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    public static final void A00(AbstractC1833LGz abstractC1833LGz, 1PS r7, Vln vln, 9Ae r9) {
        MEC mec;
        csz.A0f(vln);
        csz.A0g(r9);
        String string = vln.getString(48);
        if (string == null || string.length() == 0) {
            string = vln.getString(71);
        }
        String strD9y = vln.D9y(58, "FLEXIBLE");
        csz.A0a(strD9y);
        abstractC1833LGz.A06 = strD9y.equals("FLEXIBLE") ? EnumC4139MDi.A03 : EnumC4139MDi.A02;
        String strD9y2 = vln.D9y(43, "");
        if (strD9y2 != null) {
            switch (strD9y2) {
                case "SECONDARY_ON_COLOR":
                    mec = MEC.A07;
                    break;
                case "SECONDARY_ON_MEDIA":
                    mec = MEC.A08;
                    break;
                case "PRIMARY_ON_MEDIA":
                    mec = MEC.A05;
                    break;
                case "PRIMARY_DEEMPHASIZED":
                    mec = MEC.A03;
                    break;
                case "SECONDARY":
                    mec = MEC.A06;
                    break;
                default:
                    mec = MEC.A02;
                    break;
            }
        } else {
            mec = MEC.A02;
        }
        abstractC1833LGz.A05 = mec;
        String strD9y3 = vln.D9y(54, "MEDIUM");
        csz.A0a(strD9y3);
        abstractC1833LGz.A0W(MDy.valueOf(strD9y3));
        abstractC1833LGz.A0a(vln.getString(49));
        abstractC1833LGz.A00 = AbstractC4465MQq.A00(r7, string);
        abstractC1833LGz.A0B = !vln.getBoolean(44, false);
        abstractC1833LGz.A03 = vln.getBoolean(59, false) ? C5000Mf9.A01 : null;
        if (vln.getLong(63, 0L) >= 1) {
            int iBI7 = vln.BI7(r9, 69, 70, 0);
            int iBI8 = vln.BI7(r9, 77, 78, 0);
            if (iBI7 != 0 || iBI8 != 0) {
                C5224Mk3 c5224Mk3 = new C5224Mk3(MaterialYouTheme.parseColor("#1F203E5C"), 436207615);
                if (iBI7 != 0) {
                    c5224Mk3 = new C5224Mk3(iBI7, iBI7);
                }
                abstractC1833LGz.A02 = new C5033Mfk(AbstractC4566MUr.A00, c5224Mk3, iBI8 != 0 ? new C5224Mk3(iBI8, iBI8) : null);
            }
        }
        Uut uutA04 = Ssq.A04(vln, r9, 55);
        abstractC1833LGz.A07 = uutA04 == null ? null : ANR.A0T(C6610NOh.A03(uutA04, 96));
        AbstractC4464MQp.A00(abstractC1833LGz, vln);
        if (vln.getString(38) != null) {
            abstractC1833LGz.A0P(vln.getString(38));
        }
    }
}
