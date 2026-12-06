package X;

import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEJ implements NTJ {
    public static C4434MPj A00(L76 l76, Class cls, String str) {
        L76 l76A05 = l76.A05(cls, str);
        if (l76A05 == null) {
            return null;
        }
        C1890LJr c1890LJr = new C1890LJr(l76A05.A00);
        String strA0F = c1890LJr.A0F("direct_path");
        String strA0F2 = c1890LJr.A0F("media_key");
        String strA0F3 = c1890LJr.A0F("file_sha256");
        String strA0F4 = c1890LJr.A0F("file_enc_sha256");
        String strA0F5 = c1890LJr.A0F("mime_type");
        long jA04 = c1890LJr.A04("file_length");
        C4434MPj c4434MPj = new C4434MPj();
        c4434MPj.A01 = strA0F;
        c4434MPj.A04 = strA0F2;
        c4434MPj.A03 = strA0F3;
        c4434MPj.A02 = strA0F4;
        c4434MPj.A05 = strA0F5;
        c4434MPj.A00 = jA04;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4434MPj;
    }

    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        String strA0E;
        String strA0E2;
        String strA0E3;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if ((abstractC4550MUbA00 instanceof NQE) && (lm3 = ((NQE) abstractC4550MUbA00).A00) != null && 4HX.A04(lm3) == -77634103) {
            C1933LLi c1933LLi = new C1933LLi(lm3.A00);
            String strA0F = c1933LLi.A0F("display_name");
            if (strA0F.length() != 0) {
                String strA0F2 = c1933LLi.A0F("artifact_ref");
                EnumC4190MFi enumC4190MFi = EnumC4190MFi.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                String strName = ((EnumC4190MFi) c1933LLi.A0C("source", enumC4190MFi)).name();
                String strA0E4 = c1933LLi.A0E("slug");
                String strA0E5 = c1933LLi.A0E("source_url");
                String strA0E6 = c1933LLi.A0E("share_url");
                String strName2 = ((EnumC4191MFj) c1933LLi.A0C("status", EnumC4191MFj.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)).name();
                boolean z = c1933LLi.A0G("can_open") && !(((strA0E = c1933LLi.A0E("share_url")) == null || strA0E.length() == 0) && ((!((EnumC4190MFi) c1933LLi.A0C("source", enumC4190MFi)).name().equals("LOCAL") || (strA0E3 = c1933LLi.A0E("slug")) == null || strA0E3.length() == 0) && (!((EnumC4190MFi) c1933LLi.A0C("source", enumC4190MFi)).name().equals("SAVED") || (strA0E2 = c1933LLi.A0E("source_url")) == null || strA0E2.length() == 0)));
                String strA0E7 = c1933LLi.A0E("xmds_icon");
                L76 l76A05 = c1933LLi.A05(C1931LLg.class, "icon");
                if (l76A05 != null) {
                    new C1890LJr(l76A05.A00);
                    strA0E7 = null;
                }
                return C5307Mm5.A02(new N6I(A00(c1933LLi, C1931LLg.class, "icon"), A00(c1933LLi, C1932LLh.class, "thumbnail"), null, null, strA0F, "", "html", null, strA0F2, strName, strA0E4, strA0E5, strA0E6, strName2, strA0E7, true, z));
            }
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        return (!(interfaceC6732NTa instanceof N6I) || ((N6I) interfaceC6732NTa).A08 == null) ? null : 200;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        InterfaceC6732NTa interfaceC6732NTaA01 = C5307Mm5.A01(c4797Mbo);
        if (!(interfaceC6732NTaA01 instanceof N6I) || ((N6I) interfaceC6732NTaA01).A08 == null) {
            return null;
        }
        return C4797Mbo.A00(c4797Mbo);
    }
}
