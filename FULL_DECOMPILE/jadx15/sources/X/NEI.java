package X;

import android.net.Uri;
import android.text.format.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEI implements NTJ {
    private final String A00(String str, Date date, Locale locale) {
        String bestDateTimePattern = DateFormat.getBestDateTimePattern(locale, str);
        csz.A0a(bestDateTimePattern);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(bestDateTimePattern, locale);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        String str2 = simpleDateFormat.format(date);
        csz.A0a(str2);
        return str2;
    }

    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        boolean z;
        String strA00;
        String strA0E;
        String upperCase;
        String strA0E2;
        Long lA0A;
        String strA12;
        int length;
        boolean z2 = false;
        Date date = null;
        csz.A0q(c5146Mhl, 0);
        AbstractC4550MUb abstractC4550MUb = c5146Mhl.A04;
        String strA01 = null;
        if ((abstractC4550MUb instanceof NQE) && (lm3 = ((NQE) abstractC4550MUb).A00) != null && 4HX.A04(lm3) == 1626671347) {
            C1891LJs c1891LJs = new C1891LJs(lm3.A00);
            if (!QJX.A19(c1891LJs.A0F("name"))) {
                Locale locale = Locale.getDefault();
                String strA0E3 = c1891LJs.A0E("start_local");
                if (strA0E3 == null || (strA12 = 4HW.A12(strA0E3)) == null || (length = strA12.length()) <= 0) {
                    z = false;
                } else {
                    boolean zA1B = QJX.A1B(strA12, 'T');
                    String strA02 = zA1B ? "yyyy-MM-dd'T'HH:mm:ss" : 18j.A00(227);
                    Locale locale2 = Locale.US;
                    csz.A0b(locale2);
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(strA02, locale2);
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
                    simpleDateFormat.setLenient(false);
                    ParsePosition parsePosition = new ParsePosition(0);
                    Date date2 = simpleDateFormat.parse(strA12, parsePosition);
                    if (date2 == null || parsePosition.getIndex() != length) {
                        0sS.A0F("EventDetailsItemImpl", "Event row start_local is not an ISO local date or date-time; showing no date");
                        z = false;
                    } else {
                        date = date2;
                        z2 = zA1B;
                        z = true;
                    }
                }
                String strA0E4 = c1891LJs.A0E("url");
                if (strA0E4 == null || QJX.A19(strA0E4)) {
                    strA0E4 = null;
                }
                String strA0E5 = c1891LJs.A0E("image_url");
                Uri uri = (strA0E5 == null || QJX.A19(strA0E5)) ? null : Uri.parse(strA0E5);
                boolean zA1W = 001.A1W(c1891LJs.A0C("item_type", MG6.UNSET_OR_UNRECOGNIZED_ENUM_VALUE), MG6.WEB_EVENT);
                String strA0F = c1891LJs.A0F("name");
                if (z) {
                    String str = z2 ? "EEEMMMdjmm" : "EEEMMMd";
                    csz.A0p(locale);
                    strA00 = A00(str, date, locale);
                } else {
                    strA00 = null;
                }
                String strA0E6 = c1891LJs.A0E("venue_name");
                if (strA0E6 == null || QJX.A19(strA0E6)) {
                    strA0E6 = null;
                }
                long jLongValue = 0;
                if (!zA1W && (strA0E2 = c1891LJs.A0E("event_id")) != null && (lA0A = 39F.A0A(strA0E2)) != null) {
                    jLongValue = lA0A.longValue();
                }
                Integer num = 0Rv.A01;
                if (zA1W) {
                    strA0E = strA0E4 != null ? 0SF.A0b("web_event:", strA0E4) : null;
                } else {
                    strA0E = c1891LJs.A0E("event_id");
                }
                String strA0E7 = c1891LJs.A0E("summary");
                if (strA0E7 == null || QJX.A19(strA0E7)) {
                    strA0E7 = null;
                }
                if (z) {
                    csz.A0p(locale);
                    upperCase = A00("MMM", date, locale).toUpperCase(locale);
                    strA01 = A00("d", date, locale);
                } else {
                    upperCase = null;
                }
                return C5307Mm5.A02(new N6J(uri, null, null, num, strA0F, strA00, strA0E6, strA0E4, strA0E, null, null, strA0E7, upperCase, strA01, jLongValue, false, false, true));
            }
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        return null;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        return null;
    }
}
