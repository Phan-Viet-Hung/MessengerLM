package X;

import com.google.common.collect.ImmutableList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: X.MeJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4949MeJ {
    public static final N6L A00(C1917LKs c1917LKs) {
        Integer num;
        List listA1O;
        String strA0E = c1917LKs.A0E("post_id");
        String strA0F = c1917LKs.A0F(Fv2.A00(62));
        String strA0E2 = c1917LKs.A0E("post_deeplink");
        String strA0F2 = c1917LKs.A0F("thumbnail_url");
        String strA0F3 = c1917LKs.A0F(Nc0.A00(2));
        String strA0F4 = c1917LKs.A0F("username");
        String strA0E3 = c1917LKs.A0E("post_caption");
        boolean zA0G = c1917LKs.A0G("is_carousel");
        boolean zA0G2 = c1917LKs.A0G("is_verified");
        JSONObject jSONObject = c1917LKs.A00;
        int iOptInt = jSONObject.optInt("likes_count");
        int iOptInt2 = jSONObject.optInt("comments_count");
        int iOptInt3 = jSONObject.optInt("shares_count");
        String strA0E4 = c1917LKs.A0E("title");
        String strA0E5 = c1917LKs.A0E("subtitle");
        int iA0L = Dhi.A0L((EnumC4184MFc) c1917LKs.A0D("orientation", EnumC4184MFc.UNSET_OR_UNRECOGNIZED_ENUM_VALUE));
        Integer num2 = null;
        if (iA0L != 1) {
            num = iA0L != 2 ? null : 0Rv.A01;
        } else {
            num = 0Rv.A00;
        }
        abj abjVarA0D = c1917LKs.A0D("post_type", abj.A02);
        if (abjVarA0D != null) {
            int iOrdinal = abjVarA0D.ordinal();
            if (iOrdinal == 1) {
                num2 = 0Rv.A00;
            } else if (iOrdinal == 2) {
                num2 = 0Rv.A01;
            }
        }
        String strA0E6 = c1917LKs.A0E("footer_icon");
        String strA0E7 = c1917LKs.A0E("footer_label");
        EnumC4084MBe enumC4084MBeA00 = MT3.A00((EnumC4189MFh) c1917LKs.A0D("source_app", EnumC4189MFh.UNSET_OR_UNRECOGNIZED_ENUM_VALUE));
        ImmutableList immutableListA08 = c1917LKs.A08("thumbnail_urls");
        if (immutableListA08 == null || (listA1O = QJb.A1O(immutableListA08)) == null) {
            listA1O = QJa.A00;
        }
        String strA0E8 = c1917LKs.A0E("timestamp");
        String strA0E9 = c1917LKs.A0E("story_graphql_id");
        abm abmVarA0D = c1917LKs.A0D("immersive_post_content_type", abm.A02);
        boolean zA1W = 001.A1W(c1917LKs.A0D("inform_treatment_rendering_type", GrN.A02), GrN.A03);
        String strA00 = 7Bq.A00(34);
        int iOptInt4 = 4HW.A1Z(strA00, jSONObject) ? jSONObject.optInt(strA00) : 0;
        String strA01 = 7Bq.A00(135);
        return new N6L(abmVarA0D, enumC4084MBeA00, num2, num, strA0E, strA0F, strA0E2, strA0F2, strA0F3, strA0F4, strA0E3, strA0E4, strA0E5, strA0E6, strA0E7, strA0E8, strA0E9, c1917LKs.A0E("tracking_code"), null, null, listA1O, iOptInt, iOptInt2, iOptInt3, iOptInt4, 4HW.A1Z(strA01, jSONObject) ? jSONObject.optInt(strA01) : 0, zA0G, zA0G2, false, zA1W, c1917LKs.A0G("is_unavailable"));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0112  */
    public static final N6L A01(LL5 ll5) {
        boolean z;
        String strA0n;
        ImmutableList immutableListA01;
        L76 l76;
        JSONObject jSONObject = null;
        L76 l76A05 = ll5.A05(LL4.class, "video_delivery_response");
        if (l76A05 != null) {
            jSONObject = l76A05.A00;
            z = true;
        } else {
            z = false;
        }
        String strA0E = ll5.A0E("post_id");
        String strA0F = ll5.A0F("reels_url");
        String strA0E2 = ll5.A0E("reels_deeplink");
        String strA0F2 = ll5.A0F("thumbnail_url");
        String strA0F3 = ll5.A0F("avatar_url");
        String strA0F4 = ll5.A0F("creator");
        String strA0E3 = ll5.A0E("reels_title");
        boolean zA0G = ll5.A0G("is_verified");
        JSONObject jSONObject2 = ll5.A00;
        int iOptInt = jSONObject2.optInt("likes_count");
        int iOptInt2 = jSONObject2.optInt("comments_count");
        int iOptInt3 = jSONObject2.optInt("shares_count");
        Integer num = 0Rv.A01;
        EnumC4084MBe enumC4084MBeA00 = MT3.A00((EnumC4189MFh) ll5.A0D("source_app", EnumC4189MFh.UNSET_OR_UNRECOGNIZED_ENUM_VALUE));
        String strA0E4 = ll5.A0E("timestamp");
        String strA0E5 = ll5.A0E("story_graphql_id");
        boolean zA1W = 001.A1W(ll5.A0D("inform_treatment_rendering_type", GrN.A02), GrN.A03);
        String strA00 = 7Bq.A00(34);
        int iOptInt4 = 4HW.A1Z(strA00, jSONObject2) ? jSONObject2.optInt(strA00) : 0;
        String strA01 = 7Bq.A00(135);
        int iOptInt5 = 4HW.A1Z(strA01, jSONObject2) ? jSONObject2.optInt(strA01) : 0;
        String strA0E6 = ll5.A0E("tracking_code");
        boolean zA0G2 = ll5.A0G("is_unavailable");
        String strA0n2 = null;
        if (z) {
            ImmutableList immutableListA02 = L76.A01(LM9.class, "progressive_urls", jSONObject);
            if (immutableListA02 == null) {
                immutableListA02 = ImmutableList.of();
            }
            L76 l77 = (L76) QJb.A0y(immutableListA02);
            if (l77 != null) {
                strA0n = 4HX.A0n(l77.A00, "progressive_url");
            } else {
                strA0n = null;
                if (z) {
                }
            }
            immutableListA01 = L76.A01(LM8.class, "dash_manifests", jSONObject);
            if (immutableListA01 != null) {
                strA0n2 = 4HX.A0n(l76.A00, "manifest_xml");
            }
        } else {
            strA0n = null;
            if (z) {
                immutableListA01 = L76.A01(LM8.class, "dash_manifests", jSONObject);
                if (immutableListA01 != null && (l76 = (L76) QJb.A0y(immutableListA01)) != null) {
                    strA0n2 = 4HX.A0n(l76.A00, "manifest_xml");
                }
            }
        }
        return new N6L(null, enumC4084MBeA00, null, num, strA0E, strA0F, strA0E2, strA0F2, strA0F3, strA0F4, strA0E3, null, null, null, null, strA0E4, strA0E5, strA0E6, strA0n, strA0n2, QJa.A00, iOptInt, iOptInt2, iOptInt3, iOptInt4, iOptInt5, false, zA0G, true, zA1W, zA0G2);
    }
}
