package X;

import com.google.common.collect.ImmutableList;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NE0 implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        boolean z;
        String strA0n;
        ImmutableList immutableListA01;
        L76 l76;
        JSONObject jSONObject = null;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        String strA0n2 = null;
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HX.A04(lm3) != -1015686283) {
            return null;
        }
        LL5 ll5 = new LL5(lm3.A00);
        L76 l76A05 = ll5.A05(LL4.class, "video_delivery_response");
        if (l76A05 != null) {
            jSONObject = l76A05.A00;
            z = true;
            ImmutableList immutableListA02 = L76.A01(LM9.class, "progressive_urls", jSONObject);
            if (immutableListA02 == null) {
                immutableListA02 = ImmutableList.of();
            }
            L76 l77 = (L76) QJb.A0y(immutableListA02);
            if (l77 != null) {
                strA0n = 4HX.A0n(l77.A00, "progressive_url");
            }
            immutableListA01 = L76.A01(LM8.class, "dash_manifests", jSONObject);
            if (immutableListA01 != null && (l76 = (L76) QJb.A0y(immutableListA01)) != null) {
                strA0n2 = 4HX.A0n(l76.A00, "manifest_xml");
            }
            String strA0E = ll5.A0E("post_id");
            String strA0F = ll5.A0F("reels_url");
            String strA0F2 = ll5.A0F("thumbnail_url");
            String strA0F3 = ll5.A0F("creator");
            String strA0F4 = ll5.A0F("avatar_url");
            String strA0E2 = ll5.A0E("content_hash");
            JSONObject jSONObject2 = ll5.A00;
            return C5307Mm5.A02(new N6H(MT3.A00((EnumC4189MFh) ll5.A0D("source_app", EnumC4189MFh.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)), strA0E, strA0F, strA0F2, strA0F3, strA0F4, strA0E2, ll5.A0E("reels_title"), strA0n, strA0n2, ll5.A0E("tracking_code"), jSONObject2.optInt("likes_count"), jSONObject2.optInt("comments_count"), jSONObject2.optInt("shares_count"), ll5.A0G("is_verified")));
        }
        z = false;
        strA0n = null;
        if (z) {
            immutableListA01 = L76.A01(LM8.class, "dash_manifests", jSONObject);
            if (immutableListA01 != null) {
                strA0n2 = 4HX.A0n(l76.A00, "manifest_xml");
            }
        }
        String strA0E3 = ll5.A0E("post_id");
        String strA0F5 = ll5.A0F("reels_url");
        String strA0F6 = ll5.A0F("thumbnail_url");
        String strA0F7 = ll5.A0F("creator");
        String strA0F8 = ll5.A0F("avatar_url");
        String strA0E4 = ll5.A0E("content_hash");
        JSONObject jSONObject3 = ll5.A00;
        return C5307Mm5.A02(new N6H(MT3.A00((EnumC4189MFh) ll5.A0D("source_app", EnumC4189MFh.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)), strA0E3, strA0F5, strA0F6, strA0F7, strA0F8, strA0E4, ll5.A0E("reels_title"), strA0n, strA0n2, ll5.A0E("tracking_code"), jSONObject3.optInt("likes_count"), jSONObject3.optInt("comments_count"), jSONObject3.optInt("shares_count"), ll5.A0G("is_verified")));
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        return !(interfaceC6732NTa instanceof N6H) ? null : 300;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N6H) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
