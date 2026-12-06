package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.creation.audience.ui.fragment.MsgrQuicksnapAudiencePickerFragment;

/* JADX INFO: renamed from: X.Mg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5049Mg2 {
    public static final Integer A00(0YG r12, 7Hn r13, FbUserSession fbUserSession, 6V4 r15, String str, String str2, boolean z, boolean z2) {
        if (r12.A0B) {
            return 0Rv.A0Y;
        }
        if (r12.A0a(QJC.A00(127)) != null) {
            return 0Rv.A0C;
        }
        try {
            MsgrQuicksnapAudiencePickerFragment.A06(r12, r13, fbUserSession, R4b.A02, r15, z ? null : R6J.A01(), str2, str, QJa.A00, z, z2, false);
            return 0Rv.A00;
        } catch (IllegalStateException unused) {
            return 0Rv.A0Y;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:8:0x0011  */
    public Integer A01(0YG r9, FbUserSession fbUserSession, NTO nto) throws 0Up {
        boolean z;
        7Hn r1;
        int iIntValue;
        if (nto instanceof C5831MwF) {
            C5831MwF c5831MwF = (C5831MwF) nto;
            if (c5831MwF.A01 != null || c5831MwF.A04) {
            }
        } else {
            if (nto instanceof C5832MwG) {
                z = ((C5832MwG) nto).A01 == null;
            } else if (!(nto instanceof C5830MwE)) {
                throw 18k.A1A();
            }
        }
        boolean zE2W = nto.E2W();
        String strCsh = nto.Csh();
        String strBOa = nto.BOa();
        Integer numD5L = nto.D5L();
        if (numD5L == null || (iIntValue = numD5L.intValue()) == -1) {
            r1 = null;
        } else if (iIntValue == 0) {
            r1 = 7Hn.A0S;
        } else {
            if (iIntValue != 1) {
                throw 18k.A1A();
            }
            r1 = 7Hn.A0T;
        }
        return A00(r9, r1, fbUserSession, nto instanceof C5832MwG ? 6V4.A03 : 6V4.A02, strCsh, strBOa, z, zE2W);
    }
}
