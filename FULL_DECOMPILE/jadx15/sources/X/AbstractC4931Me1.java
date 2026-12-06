package X;

import com.facebook.auth.usersession.FbUserSession;

/* JADX INFO: renamed from: X.Me1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4931Me1 {
    public static final void A00(EnumC4231MHg enumC4231MHg, EnumC4238MHn enumC4238MHn, FbUserSession fbUserSession, MIS mis) {
        MHK mhk;
        0K2 r2 = 1Nf.A00(fbUserSession).A5Z("close_friends_status_curation_event");
        if (r2.isSampled()) {
            r2.A7o(enumC4238MHn, "event");
            r2.A7o(MHX.CONSUMPTION_BOTTOM_SHEET, "surface");
            if (mis instanceof M1K) {
                mhk = MHK.NO_CF_LIST;
            } else if (mis instanceof M1L) {
                mhk = MHK.ADD_TO_LIST;
            } else {
                if (!(mis instanceof M1J)) {
                    throw 18k.A1A();
                }
                mhk = MHK.MUTUAL;
            }
            r2.A7o(mhk, "variant");
            if (enumC4231MHg != null) {
                Fv3.A1J(enumC4231MHg, r2);
            }
            r2.EAs();
        }
    }

    public static final void A01(EnumC4238MHn enumC4238MHn, FbUserSession fbUserSession) {
        0K2 r2 = 1Nf.A00(fbUserSession).A5Z("close_friends_status_curation_event");
        if (r2.isSampled()) {
            r2.A7o(enumC4238MHn, "event");
            r2.A7o(MHX.STATUS_VIEWER_FRIEND, "surface");
            AbstractC1601L6u.A1M(EnumC4231MHg.VIEWER_HEADER, r2);
        }
    }
}
