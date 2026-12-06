package X;

import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDS implements NTJ {
    /* JADX WARN: Code duplicated, block: B:19:0x0092  */
    /* JADX WARN: Code duplicated, block: B:21:0x009f  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00df  */
    /* JADX WARN: Code duplicated, block: B:33:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ea  */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        Integer num;
        EnumC4197MFp enumC4197MFp;
        String strName;
        int iHashCode;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        Integer num2 = null;
        if ((abstractC4550MUbA00 instanceof NQE) && (lm3 = ((NQE) abstractC4550MUbA00).A00) != null && 4HX.A04(lm3) == -1659326938) {
            JSONObject jSONObject = lm3.A00;
            String strName2 = ((MFM) AbstractC1602L6v.A0y(MFM.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "action", jSONObject)).name();
            int iHashCode2 = strName2.hashCode();
            if (iHashCode2 == -2064668593) {
                if (strName2.equals("ADD_ACCOUNT")) {
                    num = 0Rv.A0C;
                    String strA16 = 4HW.A16(jSONObject, "card_id");
                    String strA17 = 4HW.A16(jSONObject, "connector_id");
                    String strA18 = 4HW.A16(jSONObject, "title");
                    String strA0n = 4HX.A0n(jSONObject, "subtitle");
                    String strA0n2 = 4HX.A0n(jSONObject, "image_url");
                    String strA0n3 = 4HX.A0n(jSONObject, "cta_label");
                    String strA19 = 4HW.A16(jSONObject, "action_url");
                    String strA0n4 = 4HX.A0n(jSONObject, "scope_key");
                    String strA0n5 = 4HX.A0n(jSONObject, "account_id");
                    enumC4197MFp = (EnumC4197MFp) 4HX.A0b(EnumC4197MFp.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "status", jSONObject);
                    if (enumC4197MFp != null) {
                        strName = enumC4197MFp.name();
                        iHashCode = strName.hashCode();
                        if (iHashCode != -2049336807) {
                            if (iHashCode != -1757359925) {
                                if (iHashCode == 566463986) {
                                    num2 = 0Rv.A0C;
                                }
                            } else if (strName.equals("INITIATED")) {
                                num2 = 0Rv.A00;
                            }
                        } else if (strName.equals("LINKED")) {
                            num2 = 0Rv.A01;
                        }
                    }
                    C6183N5n c6183N5n = new C6183N5n();
                    c6183N5n.A04 = strA16;
                    c6183N5n.A00 = num;
                    c6183N5n.A05 = strA17;
                    c6183N5n.A0A = strA18;
                    c6183N5n.A09 = strA0n;
                    c6183N5n.A07 = strA0n2;
                    c6183N5n.A06 = strA0n3;
                    c6183N5n.A03 = strA19;
                    c6183N5n.A08 = strA0n4;
                    c6183N5n.A02 = strA0n5;
                    c6183N5n.A01 = num2;
                    c6183N5n.A0B = QJa.A00;
                    return C5307Mm5.A03(c6183N5n);
                }
                0sS.A0F("ConnectorActionCardImpl", 0SF.A0b("Unsupported connector action: ", strName2));
            } else if (iHashCode2 != -249200394) {
                if (iHashCode2 == 1669334218 && strName2.equals("CONNECT")) {
                    num = 0Rv.A00;
                    String strA110 = 4HW.A16(jSONObject, "card_id");
                    String strA111 = 4HW.A16(jSONObject, "connector_id");
                    String strA112 = 4HW.A16(jSONObject, "title");
                    String strA0n6 = 4HX.A0n(jSONObject, "subtitle");
                    String strA0n7 = 4HX.A0n(jSONObject, "image_url");
                    String strA0n8 = 4HX.A0n(jSONObject, "cta_label");
                    String strA113 = 4HW.A16(jSONObject, "action_url");
                    String strA0n9 = 4HX.A0n(jSONObject, "scope_key");
                    String strA0n10 = 4HX.A0n(jSONObject, "account_id");
                    enumC4197MFp = (EnumC4197MFp) 4HX.A0b(EnumC4197MFp.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "status", jSONObject);
                    if (enumC4197MFp != null) {
                        strName = enumC4197MFp.name();
                        iHashCode = strName.hashCode();
                        if (iHashCode != -2049336807) {
                            if (iHashCode != -1757359925) {
                                if (iHashCode == 566463986 && strName.equals("UNLINKED")) {
                                    num2 = 0Rv.A0C;
                                }
                            } else if (strName.equals("INITIATED")) {
                                num2 = 0Rv.A00;
                            }
                        } else if (strName.equals("LINKED")) {
                            num2 = 0Rv.A01;
                        }
                    }
                    C6183N5n c6183N5n2 = new C6183N5n();
                    c6183N5n2.A04 = strA110;
                    c6183N5n2.A00 = num;
                    c6183N5n2.A05 = strA111;
                    c6183N5n2.A0A = strA112;
                    c6183N5n2.A09 = strA0n6;
                    c6183N5n2.A07 = strA0n7;
                    c6183N5n2.A06 = strA0n8;
                    c6183N5n2.A03 = strA113;
                    c6183N5n2.A08 = strA0n9;
                    c6183N5n2.A02 = strA0n10;
                    c6183N5n2.A01 = num2;
                    c6183N5n2.A0B = QJa.A00;
                    return C5307Mm5.A03(c6183N5n2);
                }
                0sS.A0F("ConnectorActionCardImpl", 0SF.A0b("Unsupported connector action: ", strName2));
            } else {
                if (strName2.equals("ADD_SCOPE")) {
                    num = 0Rv.A01;
                    String strA114 = 4HW.A16(jSONObject, "card_id");
                    String strA115 = 4HW.A16(jSONObject, "connector_id");
                    String strA116 = 4HW.A16(jSONObject, "title");
                    String strA0n11 = 4HX.A0n(jSONObject, "subtitle");
                    String strA0n12 = 4HX.A0n(jSONObject, "image_url");
                    String strA0n13 = 4HX.A0n(jSONObject, "cta_label");
                    String strA117 = 4HW.A16(jSONObject, "action_url");
                    String strA0n14 = 4HX.A0n(jSONObject, "scope_key");
                    String strA0n15 = 4HX.A0n(jSONObject, "account_id");
                    enumC4197MFp = (EnumC4197MFp) 4HX.A0b(EnumC4197MFp.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "status", jSONObject);
                    if (enumC4197MFp != null) {
                        strName = enumC4197MFp.name();
                        iHashCode = strName.hashCode();
                        if (iHashCode != -2049336807) {
                            if (iHashCode != -1757359925) {
                                if (iHashCode == 566463986) {
                                    num2 = 0Rv.A0C;
                                }
                            } else if (strName.equals("INITIATED")) {
                                num2 = 0Rv.A00;
                            }
                        } else if (strName.equals("LINKED")) {
                            num2 = 0Rv.A01;
                        }
                    }
                    C6183N5n c6183N5n3 = new C6183N5n();
                    c6183N5n3.A04 = strA114;
                    c6183N5n3.A00 = num;
                    c6183N5n3.A05 = strA115;
                    c6183N5n3.A0A = strA116;
                    c6183N5n3.A09 = strA0n11;
                    c6183N5n3.A07 = strA0n12;
                    c6183N5n3.A06 = strA0n13;
                    c6183N5n3.A03 = strA117;
                    c6183N5n3.A08 = strA0n14;
                    c6183N5n3.A02 = strA0n15;
                    c6183N5n3.A01 = num2;
                    c6183N5n3.A0B = QJa.A00;
                    return C5307Mm5.A03(c6183N5n3);
                }
                0sS.A0F("ConnectorActionCardImpl", 0SF.A0b("Unsupported connector action: ", strName2));
            }
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof C6183N5n) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof C6183N5n) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
