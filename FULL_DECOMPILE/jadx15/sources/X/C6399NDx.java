package X;

import java.util.ArrayList;
import java.util.Arrays;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NDx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6399NDx implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        String strA12;
        String strA0E;
        String strA0E2;
        csz.A0q(c5146Mhl, 0);
        AbstractC4550MUb abstractC4550MUb = c5146Mhl.A04;
        C4392MNt c4392MNt = null;
        if ((abstractC4550MUb instanceof NQE) && (lm3 = ((NQE) abstractC4550MUb).A00) != null && 4HX.A04(lm3) == 1822478764) {
            C1923LKy c1923LKy = new C1923LKy(lm3.A00);
            String strA0F = c1923LKy.A0F("title");
            if (strA0F.length() > 0) {
                String strA0F2 = c1923LKy.A0F("body");
                if (strA0F2.length() > 0) {
                    String strA0F3 = c1923LKy.A0F("primary_label");
                    if (strA0F3.length() > 0) {
                        String strA0F4 = c1923LKy.A0F("secondary_label");
                        if (strA0F4.length() > 0) {
                            String strA0E3 = c1923LKy.A0E("provider_label");
                            String strA0E4 = c1923LKy.A0E("provider_icon_url");
                            Integer num = ((EnumC4186MFe) c1923LKy.A0C("status", EnumC4186MFe.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)).ordinal() == 1 ? 0Rv.A01 : 0Rv.A00;
                            EnumC4185MFd enumC4185MFd = (EnumC4185MFd) c1923LKy.A0D("consent_mode", EnumC4185MFd.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                            Integer num2 = (enumC4185MFd == null || enumC4185MFd.ordinal() != 1) ? null : 0Rv.A00;
                            String strA0E5 = c1923LKy.A0E("cta_label");
                            String strA0E6 = c1923LKy.A0E("allowed_label");
                            String strA0E7 = c1923LKy.A0E("description");
                            String strA0E8 = c1923LKy.A0E("allowed_provider_label");
                            String strA0E9 = c1923LKy.A0E("allowed_description");
                            String strA0E10 = c1923LKy.A0E("subtitle");
                            C5059MgF c5059MgF = C5059MgF.A00;
                            ArrayList arrayListA00 = c5059MgF.A00(strA0F2, Arrays.asList(new C4776MbT("%{meta_ai_terms_link}", c1923LKy.A0E("meta_ai_terms_label"), c1923LKy.A0E("meta_ai_terms_url")), new C4776MbT("%{commercial_terms_link}", c1923LKy.A0E("commercial_terms_label"), c1923LKy.A0E("commercial_terms_url")), new C4776MbT("%{ai_at_meta_link}", c1923LKy.A0E("ai_at_meta_label"), c1923LKy.A0E("ai_at_meta_url"))));
                            String strA0E11 = c1923LKy.A0E("regional_body");
                            ArrayList arrayListA01 = (strA0E11 == null || strA0E11.length() <= 0) ? QJa.A00 : c5059MgF.A00(strA0E11, Arrays.asList(new C4776MbT("%{privacy_policy_link}", c1923LKy.A0E("privacy_policy_label"), c1923LKy.A0E("privacy_policy_url")), new C4776MbT("%{rights_link}", c1923LKy.A0E("rights_label"), c1923LKy.A0E("rights_url")), new C4776MbT("%{object_link}", c1923LKy.A0E("object_label"), c1923LKy.A0E("object_url"))));
                            String strA0E12 = c1923LKy.A0E("assets_section_header");
                            String strA0E13 = c1923LKy.A0E("assets_footer");
                            String strA0E14 = c1923LKy.A0E("learn_more_label");
                            if (strA0E14 == null || (strA0E2 = c1923LKy.A0E("learn_more_url")) == null || strA0E2.length() == 0) {
                                strA0E14 = null;
                            }
                            String strA0E15 = c1923LKy.A0E("learn_more_url");
                            if (strA0E15 == null || (strA0E = c1923LKy.A0E("learn_more_label")) == null || strA0E.length() == 0) {
                                strA0E15 = null;
                            }
                            String strA0E16 = c1923LKy.A0E("allowed_primary_label");
                            String strA0E17 = c1923LKy.A0E("original_prompt");
                            if (strA0E17 == null || (strA12 = 4HW.A12(strA0E17)) == null || strA12.length() <= 0) {
                                strA12 = null;
                            }
                            L76 l76A05 = c1923LKy.A05(C1922LKx.class, "pending_tool_call");
                            if (l76A05 != null) {
                                LJ1 lj1 = new LJ1(l76A05.A00);
                                String strA0F5 = lj1.A0F("tool_call_id");
                                String strA0F6 = lj1.A0F("tool_name");
                                c4392MNt = new C4392MNt();
                                c4392MNt.A00 = strA0F5;
                                c4392MNt.A01 = strA0F6;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            return C5307Mm5.A02(new N6K(c4392MNt, num, num2, strA0E3, strA0E4, strA0E5, strA0E6, strA0E7, strA0E8, strA0E9, strA0F, strA0E10, strA0E12, strA0E13, strA0E14, strA0E15, strA0F3, strA0F4, strA0E16, strA12, arrayListA00, arrayListA01));
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof N6K) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N6K) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
