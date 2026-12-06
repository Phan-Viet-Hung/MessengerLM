package X;

import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MgI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5062MgI {
    public static final C5062MgI A00 = new C5062MgI();

    public final NEV A00(LMF lmf) {
        String strA0E;
        C4829McL c4829McL;
        LMP lmpA00 = L76.A00(lmf, LME.class, "video");
        if (lmpA00 == null || (strA0E = lmpA00.A0E("url")) == null) {
            return null;
        }
        String strA0E2 = lmpA00.A0E("url_fallback");
        String strA0E3 = lmpA00.A0E("mime_type");
        if (strA0E3 == null) {
            strA0E3 = "video/mp4";
        }
        JSONObject jSONObject = lmpA00.A00;
        float fOptInt = jSONObject.optInt("width");
        float fOptInt2 = jSONObject.optInt("height");
        long jA04 = lmpA00.A04("expiration_timestamp_ms");
        String strA0E4 = lmpA00.A0E("media_id");
        Integer numA0n = 4HW.A0n("duration", jSONObject);
        if (!4HW.A1Z("duration", jSONObject) || jSONObject.optInt("duration") <= 0) {
            numA0n = null;
        }
        MQ1 mq1 = new MQ1();
        mq1.A06 = strA0E;
        mq1.A07 = strA0E2;
        mq1.A05 = strA0E3;
        mq1.A01 = fOptInt;
        mq1.A00 = fOptInt2;
        mq1.A02 = jA04;
        mq1.A04 = strA0E4;
        mq1.A03 = numA0n;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C5152Mhr c5152MhrA01 = AbstractC4948MeI.A01(L76.A00(lmf, LMD.class, "thumbnail"), null);
        Boolean boolValueOf = Boolean.valueOf(lmf.A0G("is_lip_sync"));
        C4741Mat c4741Mat = null;
        if (!4HW.A1Z("is_lip_sync", lmf.A00)) {
            boolValueOf = null;
        }
        L76 l76A05 = lmf.A05(LMB.class, "music_clip_info");
        if (l76A05 != null) {
            LMA lma = new LMA(l76A05.A00);
            Boolean boolValueOf2 = Boolean.valueOf(lma.A0G("has_music"));
            JSONObject jSONObject2 = lma.A00;
            Boolean bool = null;
            if (4HW.A1Z("has_music", jSONObject2)) {
                bool = boolValueOf2;
            }
            String strA0E5 = lma.A0E(4HV.A00(800));
            String strA0E6 = lma.A0E("artist_name");
            String strA0E7 = lma.A0E(fv3.A00(39));
            String strA0E8 = lma.A0E("progressive_uri");
            String strA0E9 = lma.A0E("cover_image_uri");
            String strA00 = fv3.A00(160);
            Integer numA0n2 = 4HW.A0n(strA00, jSONObject2);
            Integer num = null;
            if (4HW.A1Z(strA00, jSONObject2)) {
                num = numA0n2;
            }
            Integer numA0n3 = 4HW.A0n("audio_end_time_ms", jSONObject2);
            Integer num2 = null;
            if (4HW.A1Z("audio_end_time_ms", jSONObject2)) {
                num2 = numA0n3;
            }
            Boolean boolValueOf3 = 4HW.A1Z("is_lipsync", jSONObject2) ? Boolean.valueOf(lma.A0G("is_lipsync")) : null;
            c4829McL = new C4829McL();
            c4829McL.A00 = bool;
            c4829McL.A08 = strA0E5;
            c4829McL.A04 = strA0E6;
            c4829McL.A05 = strA0E7;
            c4829McL.A07 = strA0E8;
            c4829McL.A06 = strA0E9;
            c4829McL.A03 = num;
            c4829McL.A02 = num2;
            c4829McL.A01 = boolValueOf3;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c4829McL = null;
        }
        L76 l76A06 = lmf.A05(LMC.class, "text_to_speech_info");
        if (l76A06 != null) {
            JSONObject jSONObject3 = l76A06.A00;
            Boolean boolValueOf4 = Boolean.valueOf(jSONObject3.optBoolean("has_voiceover", 18m.A1G(jSONObject3.optInt("has_voiceover"))));
            if (!4HW.A1Z("has_voiceover", jSONObject3)) {
                boolValueOf4 = null;
            }
            c4741Mat = new C4741Mat();
            c4741Mat.A00 = boolValueOf4;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        String strA0E10 = lmf.A0E("filename");
        C4798Mbp c4798Mbp = new C4798Mbp();
        c4798Mbp.A00 = boolValueOf;
        c4798Mbp.A02 = c4829McL;
        c4798Mbp.A03 = c4741Mat;
        c4798Mbp.A01 = strA0E10;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        NEV nev = new NEV();
        nev.A00 = c5152MhrA01;
        nev.A01 = mq1;
        nev.A02 = c4798Mbp;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return nev;
    }
}
