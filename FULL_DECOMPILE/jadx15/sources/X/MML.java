package X;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MML {
    public 0Iz A00;

    public final void A00(long j, String str, long j2, String str2) {
        0K2 r2 = this.A00.A5Z(18j.A00(2352));
        if (r2.isSampled()) {
            r2.A9w("local_call_id", str);
            r2.A8Y("star_rating", Long.valueOf(j2));
            r2.A8Y("rating_style", 1L);
            r2.A8Y("peer_id", Long.valueOf(j));
            r2.A9w("shared_call_id", str2);
            r2.EAs();
        }
    }

    public final void A01(String str, String str2, String str3, String str4, List list, long j) {
        csz.A0n(list);
        0K2 r2 = this.A00.A5Z(18j.A00(2351));
        if (r2.isSampled()) {
            r2.AAF("rtc_end_call_survey_selected_options", 001.A11(list));
            r2.A9w("rtc_end_call_survey_issue", str);
            r2.A9w("local_call_id", str3);
            r2.A9w("shared_call_id", str4);
            r2.A8Y("peer_id", Long.valueOf(j));
            if (str2 != null) {
                r2.A9w("rtc_end_call_survey_freeform", str2);
            }
            r2.EAs();
        }
    }
}
