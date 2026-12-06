package X;

import java.util.List;

/* JADX INFO: renamed from: X.NDs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6394NDs implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        CGd cGd;
        LLY lly;
        int iOptInt;
        String strA0E;
        Long lValueOf;
        String strA0E2;
        String strA0E3;
        String strA0E4;
        String strA0E5;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        String strA0E6 = null;
        if (!(abstractC4550MUbA00 instanceof NQD) || (cGd = ((NQD) abstractC4550MUbA00).A00) == null || 4HW.A01(cGd) != 1696274001) {
            return null;
        }
        L76 l76A05 = new C1900LKb(cGd.A00).A05(C1899LKa.class, "metadata");
        if (l76A05 != null) {
            lly = 4HW.A01(l76A05) != -2072558230 ? null : new LLY(l76A05.A00);
        } else {
            lly = null;
        }
        List list = c5146Mhl.A03;
        String str = c5146Mhl.A02;
        if (lly != null) {
            iOptInt = lly.A00.optInt("survey_id");
            strA0E = lly.A0E("simon_session_fbid");
        } else {
            iOptInt = -1;
            strA0E = null;
        }
        if (strA0E == null) {
            strA0E = "";
        }
        if (lly != null) {
            strA0E6 = lly.A0E("response_otid");
            lValueOf = Long.valueOf(lly.A04("response_timestamp_ms"));
            strA0E2 = lly.A0E("thread_id");
            strA0E3 = lly.A0E("bot_id");
            strA0E4 = lly.A0E("tessa_session_fbid");
            strA0E5 = lly.A0E("test_arm_name");
            if (strA0E5 == null) {
            }
            return C5307Mm5.A02(new C6195N5z(new H8i(lValueOf, strA0E, str, strA0E6, strA0E2, strA0E3, strA0E4, strA0E5, iOptInt), list));
        }
        lValueOf = null;
        strA0E2 = null;
        strA0E3 = null;
        strA0E4 = null;
        strA0E5 = "";
        return C5307Mm5.A02(new C6195N5z(new H8i(lValueOf, strA0E, str, strA0E6, strA0E2, strA0E3, strA0E4, strA0E5, iOptInt), list));
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof C6195N5z) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof C6195N5z) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
