package X;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NE2 implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        CGd cGd;
        N6L n6lA01;
        N6F n6f;
        Integer num;
        Integer num2;
        Integer num3;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if ((abstractC4550MUbA00 instanceof NQD) && (cGd = ((NQD) abstractC4550MUbA00).A00) != null && 4HW.A01(cGd) == -1480182923) {
            LL9 ll9 = new LL9(cGd.A00);
            L76 l76A06 = ll9.A06(LL7.class, 7Bq.A00(1380));
            if (4HW.A01(l76A06) != -1015686283) {
                n6lA01 = 4HW.A01(l76A06) != -97676369 ? null : AbstractC4949MeJ.A00(new C1917LKs(l76A06.A00));
            } else {
                n6lA01 = AbstractC4949MeJ.A01(new LL5(l76A06.A00));
            }
            L76 l76A05 = ll9.A05(LL8.class, Yor.A00(37));
            if (l76A05 != null) {
                N6B n6bA02 = C5238MkJ.A00.A02(new LKT(l76A05.A00));
                if (4HW.A01(l76A06) != 1506934596 || (n6f = MT1.A00(new LK9(l76A06.A00))) == null) {
                    if (n6lA01 != null) {
                        C5152Mhr c5152Mhr = new C5152Mhr(n6lA01.A0K, null, null, null, null, n6lA01.A03, n6lA01.A02, 0L);
                        n6f = new N6F(null, null, null, null, null, null, c5152Mhr, c5152Mhr, null, null, null);
                    }
                }
                String string = ll9.A0C("media_horizontal_alignment", MFU.UNSET_OR_UNRECOGNIZED_ENUM_VALUE).toString();
                if (string.equals("START")) {
                    num = 0Rv.A00;
                } else {
                    if (!string.equals("END")) {
                        throw 001.A0O(string);
                    }
                    num = 0Rv.A01;
                }
                String string2 = ll9.A0C("media_vertical_alignment", MFX.UNSET_OR_UNRECOGNIZED_ENUM_VALUE).toString();
                if (string2.equals("TOP")) {
                    num2 = 0Rv.A00;
                } else {
                    if (!string2.equals("CENTER")) {
                        throw 001.A0O(string2);
                    }
                    num2 = 0Rv.A01;
                }
                String string3 = ll9.A0C("media_shape", MFW.UNSET_OR_UNRECOGNIZED_ENUM_VALUE).toString();
                if (string3.equals("CIRCLE")) {
                    num3 = 0Rv.A00;
                } else if (string3.equals("SQUARE")) {
                    num3 = 0Rv.A01;
                } else {
                    if (!string3.equals("VERTICAL")) {
                        throw 001.A0O(string3);
                    }
                    num3 = 0Rv.A0C;
                }
                MFV mfv = (MFV) ll9.A0D("media_placement", MFV.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                Integer num4 = (mfv == null || mfv.ordinal() != 1) ? 0Rv.A00 : 0Rv.A01;
                C6180N5k c6180N5k = new C6180N5k();
                c6180N5k.A00 = n6bA02;
                c6180N5k.A02 = n6f;
                c6180N5k.A03 = num;
                c6180N5k.A06 = num2;
                c6180N5k.A05 = num3;
                c6180N5k.A04 = num4;
                c6180N5k.A01 = n6lA01;
                c6180N5k.A07 = "rich_list_item_layout";
                c6180N5k.A08 = n6f.BqX();
                return C5307Mm5.A03(c6180N5k);
            }
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        return !(interfaceC6732NTa instanceof C6180N5k) ? null : 100;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof C6180N5k) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
