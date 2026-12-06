package X;

import com.google.common.collect.ImmutableList;
import org.json.JSONArray;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NDn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6389NDn implements NTJ {
    /* JADX WARN: Code duplicated, block: B:68:0x0170  */
    /* JADX WARN: Code duplicated, block: B:93:0x0210  */
    /* JADX WARN: Code duplicated, block: B:95:0x0216  */
    /* JADX WARN: Code duplicated, block: B:98:0x0233  */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        boolean z;
        Integer num;
        Long lValueOf;
        MQ0 mq0;
        L76 l76A05;
        N6E n6e;
        String strOptString;
        ImmutableList immutableListBuild;
        LMP lmpA02;
        LMP lmpA03;
        LMP lmpA04;
        JSONObject jSONObject = null;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != -672376407) {
            return null;
        }
        LKD lkd = new LKD(lm3.A00);
        long j = c5146Mhl.A00;
        L76 l76A06 = lkd.A05(CFc.class, "status");
        if (l76A06 != null) {
            jSONObject = l76A06.A00;
            csz.A0n(jSONObject);
            z = true;
        } else {
            z = false;
        }
        String strA0n = null;
        int iOrdinal = z ? ((MG7) AbstractC1602L6v.A0y(MG7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "status", jSONObject)).ordinal() : -1;
        if (iOrdinal == 2) {
            num = 0Rv.A00;
        } else if (iOrdinal == 1) {
            num = 0Rv.A0C;
        } else if (iOrdinal == 3) {
            num = 0Rv.A01;
        } else {
            num = 0Rv.A00;
        }
        int iOrdinal2 = ((MG8) lkd.A0C(fv3.A00(89), MG8.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)).ordinal();
        Integer num2 = iOrdinal2 != 2 ? iOrdinal2 != 1 ? 0Rv.A0C : 0Rv.A01 : 0Rv.A00;
        L76 l76A07 = lkd.A05(LKB.class, "media");
        String strA0E = (l76A07 == null || (lmpA04 = LMP.A02(l76A07)) == null) ? null : lmpA04.A0E("mime_type");
        L76 l76A08 = lkd.A05(LKB.class, "media");
        Integer numA0n = (l76A08 == null || (lmpA03 = LMP.A02(l76A08)) == null) ? null : 4HW.A0n("file_length", lmpA03.A00);
        L76 l76A09 = lkd.A05(LKC.class, "thumbnail");
        String strA0n2 = l76A09 != null ? 4HX.A0n(l76A09.A00, "raw_media") : null;
        L76 l76A010 = lkd.A05(LKB.class, "media");
        Integer numA0n2 = (l76A010 == null || (lmpA02 = LMP.A02(l76A010)) == null) ? null : 4HW.A0n("duration", lmpA02.A00);
        L76 l76A011 = lkd.A05(CFc.class, "status");
        if (l76A011 != null) {
            JSONObject jSONObject2 = l76A011.A00;
            csz.A0n(jSONObject2);
            lValueOf = 4HW.A1Z("estimated_completion_time", jSONObject2) ? Long.valueOf(HqB.A01(jSONObject2.optInt("estimated_completion_time"))) : null;
        } else {
            lValueOf = null;
        }
        L76 l76A012 = lkd.A05(LKA.class, "encryption_data");
        if (l76A012 != null) {
            JSONObject jSONObject3 = l76A012.A00;
            String strA16 = 4HW.A16(jSONObject3, "media_key");
            int iOptInt = jSONObject3.optInt("media_key_timestamp");
            String strA17 = 4HW.A16(jSONObject3, "direct_path");
            String strA18 = 4HW.A16(jSONObject3, "file_sha256");
            String strA19 = 4HW.A16(jSONObject3, "file_enc_sha256");
            int iOptInt2 = jSONObject3.optInt("file_length");
            if (jSONObject3.isNull("scans_sidecar") || (strOptString = jSONObject3.optString("scans_sidecar")) == null) {
                strOptString = "";
            }
            JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray(7Bq.A00(1618));
            if (jSONArrayOptJSONArray != null) {
                ImmutableList.Builder builderA0q = 7Br.A0q();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    builderA0q.add(Integer.valueOf(jSONArrayOptJSONArray.optInt(i)));
                }
                immutableListBuild = builderA0q.build();
                if (immutableListBuild == null) {
                    immutableListBuild = QJa.A00;
                }
            } else {
                immutableListBuild = QJa.A00;
            }
            csz.A0k(immutableListBuild);
            mq0 = new MQ0();
            mq0.A05 = strA16;
            mq0.A01 = iOptInt;
            mq0.A02 = strA17;
            mq0.A04 = strA18;
            mq0.A03 = strA19;
            mq0.A00 = iOptInt2;
            mq0.A06 = strOptString;
            mq0.A07 = immutableListBuild;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            mq0 = null;
        }
        L76 l76A013 = lkd.A05(LKB.class, "media");
        C5152Mhr c5152MhrA01 = AbstractC4948MeI.A01(l76A013 != null ? LMP.A02(l76A013) : null, mq0);
        Integer num3 = 0Rv.A0C;
        if (num == num3) {
            l76A05 = lkd.A05(CFc.class, "status");
            if (l76A05 != null) {
                JSONObject jSONObject4 = l76A05.A00;
                csz.A0n(jSONObject4);
                strA0n = 4HX.A0n(jSONObject4, "update_text");
            }
            n6e = new N6E(null, num3, num2, numA0n, numA0n2, null, strA0n, strA0E, strA0n2, j);
        } else if (c5152MhrA01 != null) {
            N6F n6f = new N6F(null, null, null, null, null, null, c5152MhrA01, c5152MhrA01, null, null, null);
            L76 l76A014 = lkd.A05(CFc.class, "status");
            if (l76A014 != null) {
                JSONObject jSONObject5 = l76A014.A00;
                csz.A0n(jSONObject5);
                strA0n = 4HX.A0n(jSONObject5, "update_text");
            }
            n6e = new N6E(n6f, num, num2, numA0n, numA0n2, lValueOf, strA0n, strA0E, strA0n2, j);
        } else if (num != 0Rv.A01) {
            Integer num4 = 0Rv.A00;
            L76 l76A015 = lkd.A05(CFc.class, "status");
            if (l76A015 != null) {
                JSONObject jSONObject6 = l76A015.A00;
                csz.A0n(jSONObject6);
                strA0n = 4HX.A0n(jSONObject6, "update_text");
            }
            n6e = new N6E(null, num4, num2, numA0n, numA0n2, lValueOf, strA0n, strA0E, strA0n2, j);
        } else {
            l76A05 = lkd.A05(CFc.class, "status");
            if (l76A05 != null) {
                JSONObject jSONObject7 = l76A05.A00;
                csz.A0n(jSONObject7);
                strA0n = 4HX.A0n(jSONObject7, "update_text");
            }
            n6e = new N6E(null, num3, num2, numA0n, numA0n2, null, strA0n, strA0E, strA0n2, j);
        }
        return C5307Mm5.A02(n6e);
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        return !(interfaceC6732NTa instanceof N6E) ? null : 400;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N6E) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
