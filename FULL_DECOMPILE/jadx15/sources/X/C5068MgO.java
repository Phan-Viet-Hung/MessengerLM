package X;

import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: renamed from: X.MgO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5068MgO {
    public static final C5068MgO A00 = new C5068MgO();
    public static final 19A A01 = Dhg.A0x("@\\[\\d+(?::\\d+)?:([^\\]]+)\\]");

    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    public final C4831McN A00(LMQ lmq) {
        Uri uriA04;
        Integer num;
        long jA04 = lmq.A04("source_timestamp_ms");
        Long lValueOf = Long.valueOf(jA04);
        String strA17 = null;
        Long l = null;
        if (jA04 > 0) {
            l = lValueOf;
        }
        String strA0E = lmq.A0E(4HV.A00(1830));
        String strA0E2 = lmq.A0E(4HV.A00(1832));
        String strA05 = strA0E2 != null ? A01.A05(strA0E2, L82.A01(120)) : null;
        String strA0E3 = lmq.A0E("source_url");
        if (strA0E3 != null) {
            uriA04 = null;
            try {
                uriA04 = 09E.A04(strA0E3);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 == null) {
                Enum enumA0D = lmq.A0D("source_type", MGK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (enumA0D == MGK.WEARABLES_ACS_JOURNAL || enumA0D == MGK.WEARABLES_ACS_RECOMMENDATION || enumA0D == MGK.WEARABLES_ACS_SPACE || enumA0D == MGK.WEARABLES_ACS_ACTIVITY) {
                    uriA04 = null;
                    try {
                        uriA04 = 09E.A04(QJX.A0e("https://", strA0E3));
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                } else {
                    uriA04 = null;
                }
            }
        } else {
            uriA04 = null;
        }
        MGK mgk = (MGK) lmq.A0D("source_type", MGK.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        if (mgk != null) {
            switch (mgk.ordinal()) {
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    num = 0Rv.A0Y;
                    break;
                case 3:
                    num = 0Rv.A00;
                    break;
                case 4:
                    num = 0Rv.A1P;
                    break;
                case 5:
                case 7:
                case 8:
                case 10:
                case 11:
                case 16:
                default:
                    num = 0Rv.A0N;
                    break;
                case 6:
                    num = 0Rv.A01;
                    break;
                case 9:
                    num = 0Rv.A0C;
                    break;
                case 12:
                    num = 0Rv.A0u;
                    break;
                case 13:
                    num = 0Rv.A0j;
                    break;
                case 14:
                    num = 0Rv.A15;
                    break;
                case 15:
                    num = 0Rv.A1G;
                    break;
                case 17:
                    num = 0Rv.A02;
                    break;
            }
        } else {
            num = 0Rv.A0N;
        }
        C5152Mhr c5152MhrA01 = AbstractC4948MeI.A01(L76.A00(lmq, C1928LLd.class, "favicon"), null);
        C5152Mhr c5152MhrA02 = AbstractC4948MeI.A01(L76.A00(lmq, C1929LLe.class, "source_author_media"), null);
        C5152Mhr c5152MhrA03 = AbstractC4948MeI.A01(L76.A00(lmq, C1930LLf.class, "source_media_preview"), null);
        if (l != null) {
            strA17 = AbstractC1602L6v.A17("MMM d", new Date(l.longValue()), Locale.US);
            csz.A0a(strA17);
        }
        return new C4831McN(uriA04, num, l, strA0E, strA05, strA17, lmq.A0E("source_entity_id"), c5152MhrA01, c5152MhrA02, c5152MhrA03);
    }
}
