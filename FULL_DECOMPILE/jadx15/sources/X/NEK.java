package X;

import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEK implements NTJ {
    /* JADX WARN: Code duplicated, block: B:102:0x0221  */
    /* JADX WARN: Code duplicated, block: B:105:0x0235  */
    /* JADX WARN: Code duplicated, block: B:107:0x0240  */
    /* JADX WARN: Code duplicated, block: B:111:0x025a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0261 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0263  */
    /* JADX WARN: Code duplicated, block: B:117:0x0270  */
    /* JADX WARN: Code duplicated, block: B:120:0x0284  */
    /* JADX WARN: Code duplicated, block: B:123:0x0298  */
    /* JADX WARN: Code duplicated, block: B:125:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:128:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:129:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:130:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:131:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:132:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:134:0x0192 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0143 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0065 A[PHI: r10
      0x0065: PHI (r10v9 java.lang.String) = (r10v0 java.lang.String), (r10v10 java.lang.String) binds: [B:21:0x0063, B:19:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[PHI: r10
      0x0074: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v9 java.lang.String), (r10v9 java.lang.String) binds: [B:21:0x0063, B:23:0x006c, B:25:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0099  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:63:0x010e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0117  */
    /* JADX WARN: Code duplicated, block: B:69:0x0126  */
    /* JADX WARN: Code duplicated, block: B:72:0x0134  */
    /* JADX WARN: Code duplicated, block: B:76:0x015b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0185  */
    /* JADX WARN: Code duplicated, block: B:84:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:89:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:92:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:94:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:95:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:96:0x0201  */
    /* JADX WARN: Code duplicated, block: B:97:0x0205  */
    /* JADX WARN: Code duplicated, block: B:98:0x0208  */
    /* JADX WARN: Code duplicated, block: B:99:0x020b A[PHI: r10 r11 r12
      0x020b: PHI (r10v7 java.lang.String) = (r10v2 java.lang.String), (r10v8 java.lang.String) binds: [B:33:0x008a, B:31:0x0087] A[DONT_GENERATE, DONT_INLINE]
      0x020b: PHI (r11v6 java.lang.String) = (r11v1 java.lang.String), (r11v7 java.lang.String) binds: [B:33:0x008a, B:31:0x0087] A[DONT_GENERATE, DONT_INLINE]
      0x020b: PHI (r12v8 java.lang.String) = (r12v0 java.lang.String), (r12v9 java.lang.String) binds: [B:33:0x008a, B:31:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:123:0x0298, please report this as an issue */
    private final C4843Mca A00(LMM lmm, String str, int i) {
        boolean z;
        String strA0n;
        String strA0n2;
        LKM lkmA0H;
        Float fValueOf;
        LKM lkmA0H2;
        Float fValueOf2;
        L76 l76A05;
        String strA16;
        L76 l76A06;
        String strA17;
        EnumC4182MFa enumC4182MFa;
        Integer num;
        MFZ mfz;
        Integer num2;
        ImmutableList immutableListA09;
        ArrayList arrayListA02;
        L76 l76A07;
        Double dValueOf;
        EnumC4183MFb enumC4183MFb;
        Integer num3;
        L76 l76A08;
        String strA0E;
        L76 l76A09;
        boolean z2;
        int iOrdinal;
        JSONObject jSONObject;
        double dOptDouble;
        Iterator it;
        JSONObject jSONObjectOptJSONObject;
        L76 l76;
        C4382MNj c4382MNj;
        JSONObject jSONObjectOptJSONObject2;
        L76 l77;
        C4382MNj c4382MNj2;
        int iOrdinal2;
        int iOrdinal3;
        String strA0E2 = str;
        JSONObject jSONObject2 = null;
        LKM lkmA0H3 = lmm.A0H();
        if (lkmA0H3 != null) {
            lkmA0H3.A03("latitude");
            LKM lkmA0H4 = lmm.A0H();
            if (lkmA0H4 != null) {
                lkmA0H4.A03("longitude");
                L76 l76A010 = lmm.A05(C1907LKi.class, "address");
                if (l76A010 != null) {
                    jSONObject2 = l76A010.A00;
                    z = true;
                } else {
                    z = false;
                }
                String strA0E3 = lmm.A0E("id");
                String strA0F = lmm.A0F("name");
                String strA0F2 = lmm.A0F("description");
                String strA0n3 = z ? 4HX.A0n(jSONObject2, css.A00(571)) : null;
                if (strA0n3 == null) {
                    strA0n3 = "";
                }
                if (z && !jSONObject2.isNull("region") && (strOptString = jSONObject2.optString("region")) != null) {
                    if (jSONObject2.isNull("country")) {
                        String strOptString = "";
                        if (z) {
                        }
                        C5144Mhj c5144Mhj = new C5144Mhj(strA0n3, strOptString, strOptString, strOptString, strA0n, strA0n2);
                        lkmA0H = lmm.A0H();
                        if (lkmA0H != null) {
                            fValueOf = Float.valueOf((float) lkmA0H.A03("latitude"));
                        } else {
                            fValueOf = null;
                        }
                        lkmA0H2 = lmm.A0H();
                        if (lkmA0H2 != null) {
                            fValueOf2 = Float.valueOf((float) lkmA0H2.A03("longitude"));
                        } else {
                            fValueOf2 = null;
                        }
                        int i2 = i + 1;
                        if (str == null) {
                            strA0E2 = lmm.A0E("motivation");
                        }
                        l76A05 = lmm.A05(C1908LKj.class, "category");
                        if (l76A05 != null) {
                            strA16 = 4HW.A16(l76A05.A00, "display_name");
                        } else {
                            strA16 = null;
                        }
                        l76A06 = lmm.A05(C1908LKj.class, "category");
                        if (l76A06 != null) {
                            strA17 = 4HW.A16(l76A06.A00, 18j.A00(692));
                        } else {
                            strA17 = null;
                        }
                        enumC4182MFa = (EnumC4182MFa) lmm.A0D("price_level", EnumC4182MFa.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                        if (enumC4182MFa == null) {
                            num = null;
                        } else {
                            iOrdinal3 = enumC4182MFa.ordinal();
                            if (iOrdinal3 != 1) {
                                num = 0Rv.A00;
                            } else if (iOrdinal3 != 3) {
                                num = 0Rv.A01;
                            } else if (iOrdinal3 != 2) {
                                num = 0Rv.A0C;
                            } else if (iOrdinal3 == 4) {
                                num = 0Rv.A0N;
                            } else {
                                num = null;
                            }
                        }
                        mfz = (MFZ) lmm.A0D("opening_status", MFZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                        if (mfz == null) {
                            num2 = null;
                        } else {
                            iOrdinal2 = mfz.ordinal();
                            if (iOrdinal2 != 2) {
                                num2 = 0Rv.A00;
                            } else if (iOrdinal2 == 1) {
                                num2 = 0Rv.A01;
                            } else {
                                num2 = null;
                            }
                        }
                        immutableListA09 = lmm.A09("opening_hours", C1911LKm.class);
                        if (immutableListA09 != null) {
                            arrayListA02 = 39B.A02(immutableListA09);
                            it = immutableListA09.iterator();
                            while (it.hasNext()) {
                                JSONObject jSONObjectA1F = 4HW.A1F(it);
                                jSONObjectOptJSONObject = jSONObjectA1F.optJSONObject("open");
                                if (jSONObjectOptJSONObject != null) {
                                    l76 = (L76) C1914LKp.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                                    if (l76 != null) {
                                        JSONObject jSONObject3 = l76.A00;
                                        MCM mcm = (MCM) 18r.A06(MCM.values(), jSONObject3.optInt("day"));
                                        String strA18 = 4HW.A16(jSONObject3, "time");
                                        c4382MNj = new C4382MNj();
                                        c4382MNj.A00 = mcm;
                                        c4382MNj.A01 = strA18;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    } else {
                                        c4382MNj = null;
                                    }
                                } else {
                                    c4382MNj = null;
                                }
                                jSONObjectOptJSONObject2 = jSONObjectA1F.optJSONObject("close");
                                if (jSONObjectOptJSONObject2 != null) {
                                    l77 = (L76) C1913LKo.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject2);
                                    if (l77 != null) {
                                        JSONObject jSONObject4 = l77.A00;
                                        MCM mcm2 = (MCM) 18r.A06(MCM.values(), jSONObject4.optInt("day"));
                                        String strA19 = 4HW.A16(jSONObject4, "time");
                                        c4382MNj2 = new C4382MNj();
                                        c4382MNj2.A00 = mcm2;
                                        c4382MNj2.A01 = strA19;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    } else {
                                        c4382MNj2 = null;
                                    }
                                } else {
                                    c4382MNj2 = null;
                                }
                                C4381MNi c4381MNi = new C4381MNi();
                                c4381MNi.A01 = c4382MNj;
                                c4381MNi.A00 = c4382MNj2;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA02.add(c4381MNi);
                            }
                        } else {
                            arrayListA02 = null;
                        }
                        String strA0E4 = lmm.A0E("timezone");
                        l76A07 = lmm.A05(C1912LKn.class, "rating");
                        if (l76A07 != null) {
                            jSONObject = l76A07.A00;
                            if (jSONObject.isNull("avg_rating")) {
                                dOptDouble = 0.0d;
                            } else {
                                dOptDouble = jSONObject.optDouble("avg_rating");
                            }
                            dValueOf = Double.valueOf(dOptDouble);
                        } else {
                            dValueOf = null;
                        }
                        String strA0E5 = lmm.A0E("image_url");
                        enumC4183MFb = (EnumC4183MFb) lmm.A0D("item_type", EnumC4183MFb.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                        if (enumC4183MFb == null) {
                            num3 = null;
                        } else {
                            iOrdinal = enumC4183MFb.ordinal();
                            if (iOrdinal != 2) {
                                num3 = 0Rv.A00;
                            } else if (iOrdinal == 1) {
                                num3 = 0Rv.A01;
                            } else {
                                num3 = null;
                            }
                        }
                        l76A08 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                        if (l76A08 != null) {
                            strA0E = new LKU(l76A08.A00).A0E("price");
                        } else {
                            strA0E = null;
                        }
                        L76 l76A011 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                        if (l76A011 != null) {
                        }
                        l76A09 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                        if (l76A09 != null) {
                            if (new LKU(l76A09.A00).A0G("is_unavailable")) {
                            }
                        }
                        return new C4843Mca(c5144Mhj, dValueOf, fValueOf, fValueOf2, num, num2, num3, strA0E3, strA0F, strA0F2, strA0E2, strA16, strA17, strA0E4, strA0E5, strA0E, strA0E, arrayListA02, i2, z2);
                    }
                    String strOptString2 = "";
                    if (z) {
                    }
                    C5144Mhj c5144Mhj2 = new C5144Mhj(strA0n3, strOptString, strOptString2, strOptString, strA0n, strA0n2);
                    lkmA0H = lmm.A0H();
                    if (lkmA0H != null) {
                        fValueOf = Float.valueOf((float) lkmA0H.A03("latitude"));
                    } else {
                        fValueOf = null;
                    }
                    lkmA0H2 = lmm.A0H();
                    if (lkmA0H2 != null) {
                        fValueOf2 = Float.valueOf((float) lkmA0H2.A03("longitude"));
                    } else {
                        fValueOf2 = null;
                    }
                    int i3 = i + 1;
                    if (str == null) {
                        strA0E2 = lmm.A0E("motivation");
                    }
                    l76A05 = lmm.A05(C1908LKj.class, "category");
                    if (l76A05 != null) {
                        strA16 = 4HW.A16(l76A05.A00, "display_name");
                    } else {
                        strA16 = null;
                    }
                    l76A06 = lmm.A05(C1908LKj.class, "category");
                    if (l76A06 != null) {
                        strA17 = 4HW.A16(l76A06.A00, 18j.A00(692));
                    } else {
                        strA17 = null;
                    }
                    enumC4182MFa = (EnumC4182MFa) lmm.A0D("price_level", EnumC4182MFa.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    if (enumC4182MFa == null) {
                        num = null;
                    } else {
                        iOrdinal3 = enumC4182MFa.ordinal();
                        if (iOrdinal3 != 1) {
                            num = 0Rv.A00;
                        } else if (iOrdinal3 != 3) {
                            num = 0Rv.A01;
                        } else if (iOrdinal3 != 2) {
                            num = 0Rv.A0C;
                        } else if (iOrdinal3 == 4) {
                            num = 0Rv.A0N;
                        } else {
                            num = null;
                        }
                    }
                    mfz = (MFZ) lmm.A0D("opening_status", MFZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    if (mfz == null) {
                        num2 = null;
                    } else {
                        iOrdinal2 = mfz.ordinal();
                        if (iOrdinal2 != 2) {
                            num2 = 0Rv.A00;
                        } else if (iOrdinal2 == 1) {
                            num2 = 0Rv.A01;
                        } else {
                            num2 = null;
                        }
                    }
                    immutableListA09 = lmm.A09("opening_hours", C1911LKm.class);
                    if (immutableListA09 != null) {
                        arrayListA02 = 39B.A02(immutableListA09);
                        it = immutableListA09.iterator();
                        while (it.hasNext()) {
                            JSONObject jSONObjectA1F2 = 4HW.A1F(it);
                            jSONObjectOptJSONObject = jSONObjectA1F2.optJSONObject("open");
                            if (jSONObjectOptJSONObject != null) {
                                l76 = (L76) C1914LKp.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                                if (l76 != null) {
                                    JSONObject jSONObject5 = l76.A00;
                                    MCM mcm3 = (MCM) 18r.A06(MCM.values(), jSONObject5.optInt("day"));
                                    String strA110 = 4HW.A16(jSONObject5, "time");
                                    c4382MNj = new C4382MNj();
                                    c4382MNj.A00 = mcm3;
                                    c4382MNj.A01 = strA110;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    c4382MNj = null;
                                }
                            } else {
                                c4382MNj = null;
                            }
                            jSONObjectOptJSONObject2 = jSONObjectA1F2.optJSONObject("close");
                            if (jSONObjectOptJSONObject2 != null) {
                                l77 = (L76) C1913LKo.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject2);
                                if (l77 != null) {
                                    JSONObject jSONObject6 = l77.A00;
                                    MCM mcm4 = (MCM) 18r.A06(MCM.values(), jSONObject6.optInt("day"));
                                    String strA111 = 4HW.A16(jSONObject6, "time");
                                    c4382MNj2 = new C4382MNj();
                                    c4382MNj2.A00 = mcm4;
                                    c4382MNj2.A01 = strA111;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    c4382MNj2 = null;
                                }
                            } else {
                                c4382MNj2 = null;
                            }
                            C4381MNi c4381MNi2 = new C4381MNi();
                            c4381MNi2.A01 = c4382MNj;
                            c4381MNi2.A00 = c4382MNj2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA02.add(c4381MNi2);
                        }
                    } else {
                        arrayListA02 = null;
                    }
                    String strA0E6 = lmm.A0E("timezone");
                    l76A07 = lmm.A05(C1912LKn.class, "rating");
                    if (l76A07 != null) {
                        jSONObject = l76A07.A00;
                        if (jSONObject.isNull("avg_rating")) {
                            dOptDouble = 0.0d;
                        } else {
                            dOptDouble = jSONObject.optDouble("avg_rating");
                        }
                        dValueOf = Double.valueOf(dOptDouble);
                    } else {
                        dValueOf = null;
                    }
                    String strA0E7 = lmm.A0E("image_url");
                    enumC4183MFb = (EnumC4183MFb) lmm.A0D("item_type", EnumC4183MFb.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    if (enumC4183MFb == null) {
                        num3 = null;
                    } else {
                        iOrdinal = enumC4183MFb.ordinal();
                        if (iOrdinal != 2) {
                            num3 = 0Rv.A00;
                        } else if (iOrdinal == 1) {
                            num3 = 0Rv.A01;
                        } else {
                            num3 = null;
                        }
                    }
                    l76A08 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                    if (l76A08 != null) {
                        strA0E = new LKU(l76A08.A00).A0E("price");
                    } else {
                        strA0E = null;
                    }
                    L76 l76A012 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                    if (l76A012 != null) {
                    }
                    l76A09 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                    if (l76A09 != null) {
                        if (new LKU(l76A09.A00).A0G("is_unavailable")) {
                        }
                    }
                    return new C4843Mca(c5144Mhj2, dValueOf, fValueOf, fValueOf2, num, num2, num3, strA0E3, strA0F, strA0F2, strA0E2, strA16, strA17, strA0E6, strA0E7, strA0E, strA0E, arrayListA02, i3, z2);
                    String strOptString3 = "";
                    if (z) {
                        strA0n = 4HX.A0n(jSONObject2, "locality");
                        strA0n2 = 4HX.A0n(jSONObject2, "street");
                    } else {
                        strA0n = null;
                        strA0n2 = null;
                    }
                    C5144Mhj c5144Mhj3 = new C5144Mhj(strA0n3, strOptString, strOptString2, strOptString3, strA0n, strA0n2);
                    lkmA0H = lmm.A0H();
                    if (lkmA0H != null) {
                        fValueOf = Float.valueOf((float) lkmA0H.A03("latitude"));
                    } else {
                        fValueOf = null;
                    }
                    lkmA0H2 = lmm.A0H();
                    if (lkmA0H2 != null) {
                        fValueOf2 = Float.valueOf((float) lkmA0H2.A03("longitude"));
                    } else {
                        fValueOf2 = null;
                    }
                    int i4 = i + 1;
                    if (str == null) {
                        strA0E2 = lmm.A0E("motivation");
                    }
                    l76A05 = lmm.A05(C1908LKj.class, "category");
                    if (l76A05 != null) {
                        strA16 = 4HW.A16(l76A05.A00, "display_name");
                    } else {
                        strA16 = null;
                    }
                    l76A06 = lmm.A05(C1908LKj.class, "category");
                    if (l76A06 != null) {
                        strA17 = 4HW.A16(l76A06.A00, 18j.A00(692));
                    } else {
                        strA17 = null;
                    }
                    enumC4182MFa = (EnumC4182MFa) lmm.A0D("price_level", EnumC4182MFa.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    if (enumC4182MFa == null) {
                        num = null;
                    } else {
                        iOrdinal3 = enumC4182MFa.ordinal();
                        if (iOrdinal3 != 1) {
                            num = 0Rv.A00;
                        } else if (iOrdinal3 != 3) {
                            num = 0Rv.A01;
                        } else if (iOrdinal3 != 2) {
                            num = 0Rv.A0C;
                        } else if (iOrdinal3 == 4) {
                            num = 0Rv.A0N;
                        } else {
                            num = null;
                        }
                    }
                    mfz = (MFZ) lmm.A0D("opening_status", MFZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    if (mfz == null) {
                        num2 = null;
                    } else {
                        iOrdinal2 = mfz.ordinal();
                        if (iOrdinal2 != 2) {
                            num2 = 0Rv.A00;
                        } else if (iOrdinal2 == 1) {
                            num2 = 0Rv.A01;
                        } else {
                            num2 = null;
                        }
                    }
                    immutableListA09 = lmm.A09("opening_hours", C1911LKm.class);
                    if (immutableListA09 != null) {
                        arrayListA02 = 39B.A02(immutableListA09);
                        it = immutableListA09.iterator();
                        while (it.hasNext()) {
                            JSONObject jSONObjectA1F3 = 4HW.A1F(it);
                            jSONObjectOptJSONObject = jSONObjectA1F3.optJSONObject("open");
                            if (jSONObjectOptJSONObject != null) {
                                l76 = (L76) C1914LKp.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                                if (l76 != null) {
                                    JSONObject jSONObject7 = l76.A00;
                                    MCM mcm5 = (MCM) 18r.A06(MCM.values(), jSONObject7.optInt("day"));
                                    String strA112 = 4HW.A16(jSONObject7, "time");
                                    c4382MNj = new C4382MNj();
                                    c4382MNj.A00 = mcm5;
                                    c4382MNj.A01 = strA112;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    c4382MNj = null;
                                }
                            } else {
                                c4382MNj = null;
                            }
                            jSONObjectOptJSONObject2 = jSONObjectA1F3.optJSONObject("close");
                            if (jSONObjectOptJSONObject2 != null) {
                                l77 = (L76) C1913LKo.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject2);
                                if (l77 != null) {
                                    JSONObject jSONObject8 = l77.A00;
                                    MCM mcm6 = (MCM) 18r.A06(MCM.values(), jSONObject8.optInt("day"));
                                    String strA113 = 4HW.A16(jSONObject8, "time");
                                    c4382MNj2 = new C4382MNj();
                                    c4382MNj2.A00 = mcm6;
                                    c4382MNj2.A01 = strA113;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    c4382MNj2 = null;
                                }
                            } else {
                                c4382MNj2 = null;
                            }
                            C4381MNi c4381MNi3 = new C4381MNi();
                            c4381MNi3.A01 = c4382MNj;
                            c4381MNi3.A00 = c4382MNj2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA02.add(c4381MNi3);
                        }
                    } else {
                        arrayListA02 = null;
                    }
                    String strA0E8 = lmm.A0E("timezone");
                    l76A07 = lmm.A05(C1912LKn.class, "rating");
                    if (l76A07 != null) {
                        jSONObject = l76A07.A00;
                        if (jSONObject.isNull("avg_rating")) {
                            dOptDouble = 0.0d;
                        } else {
                            dOptDouble = jSONObject.optDouble("avg_rating");
                        }
                        dValueOf = Double.valueOf(dOptDouble);
                    } else {
                        dValueOf = null;
                    }
                    String strA0E9 = lmm.A0E("image_url");
                    enumC4183MFb = (EnumC4183MFb) lmm.A0D("item_type", EnumC4183MFb.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    if (enumC4183MFb == null) {
                        num3 = null;
                    } else {
                        iOrdinal = enumC4183MFb.ordinal();
                        if (iOrdinal != 2) {
                            num3 = 0Rv.A00;
                        } else if (iOrdinal == 1) {
                            num3 = 0Rv.A01;
                        } else {
                            num3 = null;
                        }
                    }
                    l76A08 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                    if (l76A08 != null) {
                        strA0E = new LKU(l76A08.A00).A0E("price");
                    } else {
                        strA0E = null;
                    }
                    L76 l76A013 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                    if (l76A013 != null) {
                    }
                    l76A09 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                    if (l76A09 != null) {
                        if (new LKU(l76A09.A00).A0G("is_unavailable")) {
                        }
                    }
                    return new C4843Mca(c5144Mhj3, dValueOf, fValueOf, fValueOf2, num, num2, num3, strA0E3, strA0F, strA0F2, strA0E2, strA16, strA17, strA0E8, strA0E9, strA0E, strA0E, arrayListA02, i4, z2);
                }
                String strOptString4 = "";
                if (!z) {
                    String strOptString5 = "";
                    if (z) {
                    }
                    C5144Mhj c5144Mhj4 = new C5144Mhj(strA0n3, strOptString4, strOptString5, strOptString3, strA0n, strA0n2);
                    lkmA0H = lmm.A0H();
                    if (lkmA0H != null) {
                        fValueOf = Float.valueOf((float) lkmA0H.A03("latitude"));
                    } else {
                        fValueOf = null;
                    }
                    lkmA0H2 = lmm.A0H();
                    if (lkmA0H2 != null) {
                        fValueOf2 = Float.valueOf((float) lkmA0H2.A03("longitude"));
                    } else {
                        fValueOf2 = null;
                    }
                    int i5 = i + 1;
                    if (str == null) {
                        strA0E2 = lmm.A0E("motivation");
                    }
                    l76A05 = lmm.A05(C1908LKj.class, "category");
                    if (l76A05 != null) {
                        strA16 = 4HW.A16(l76A05.A00, "display_name");
                    } else {
                        strA16 = null;
                    }
                    l76A06 = lmm.A05(C1908LKj.class, "category");
                    if (l76A06 != null) {
                        strA17 = 4HW.A16(l76A06.A00, 18j.A00(692));
                    } else {
                        strA17 = null;
                    }
                    enumC4182MFa = (EnumC4182MFa) lmm.A0D("price_level", EnumC4182MFa.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    if (enumC4182MFa == null) {
                        num = null;
                    } else {
                        iOrdinal3 = enumC4182MFa.ordinal();
                        if (iOrdinal3 != 1) {
                            num = 0Rv.A00;
                        } else if (iOrdinal3 != 3) {
                            num = 0Rv.A01;
                        } else if (iOrdinal3 != 2) {
                            num = 0Rv.A0C;
                        } else if (iOrdinal3 == 4) {
                            num = 0Rv.A0N;
                        } else {
                            num = null;
                        }
                    }
                    mfz = (MFZ) lmm.A0D("opening_status", MFZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    if (mfz == null) {
                        num2 = null;
                    } else {
                        iOrdinal2 = mfz.ordinal();
                        if (iOrdinal2 != 2) {
                            num2 = 0Rv.A00;
                        } else if (iOrdinal2 == 1) {
                            num2 = 0Rv.A01;
                        } else {
                            num2 = null;
                        }
                    }
                    immutableListA09 = lmm.A09("opening_hours", C1911LKm.class);
                    if (immutableListA09 != null) {
                        arrayListA02 = 39B.A02(immutableListA09);
                        it = immutableListA09.iterator();
                        while (it.hasNext()) {
                            JSONObject jSONObjectA1F4 = 4HW.A1F(it);
                            jSONObjectOptJSONObject = jSONObjectA1F4.optJSONObject("open");
                            if (jSONObjectOptJSONObject != null) {
                                l76 = (L76) C1914LKp.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                                if (l76 != null) {
                                    JSONObject jSONObject9 = l76.A00;
                                    MCM mcm7 = (MCM) 18r.A06(MCM.values(), jSONObject9.optInt("day"));
                                    String strA114 = 4HW.A16(jSONObject9, "time");
                                    c4382MNj = new C4382MNj();
                                    c4382MNj.A00 = mcm7;
                                    c4382MNj.A01 = strA114;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    c4382MNj = null;
                                }
                            } else {
                                c4382MNj = null;
                            }
                            jSONObjectOptJSONObject2 = jSONObjectA1F4.optJSONObject("close");
                            if (jSONObjectOptJSONObject2 != null) {
                                l77 = (L76) C1913LKo.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject2);
                                if (l77 != null) {
                                    JSONObject jSONObject10 = l77.A00;
                                    MCM mcm8 = (MCM) 18r.A06(MCM.values(), jSONObject10.optInt("day"));
                                    String strA115 = 4HW.A16(jSONObject10, "time");
                                    c4382MNj2 = new C4382MNj();
                                    c4382MNj2.A00 = mcm8;
                                    c4382MNj2.A01 = strA115;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    c4382MNj2 = null;
                                }
                            } else {
                                c4382MNj2 = null;
                            }
                            C4381MNi c4381MNi4 = new C4381MNi();
                            c4381MNi4.A01 = c4382MNj;
                            c4381MNi4.A00 = c4382MNj2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA02.add(c4381MNi4);
                        }
                    } else {
                        arrayListA02 = null;
                    }
                    String strA0E10 = lmm.A0E("timezone");
                    l76A07 = lmm.A05(C1912LKn.class, "rating");
                    if (l76A07 != null) {
                        jSONObject = l76A07.A00;
                        if (jSONObject.isNull("avg_rating")) {
                            dOptDouble = 0.0d;
                        } else {
                            dOptDouble = jSONObject.optDouble("avg_rating");
                        }
                        dValueOf = Double.valueOf(dOptDouble);
                    } else {
                        dValueOf = null;
                    }
                    String strA0E11 = lmm.A0E("image_url");
                    enumC4183MFb = (EnumC4183MFb) lmm.A0D("item_type", EnumC4183MFb.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    if (enumC4183MFb == null) {
                        num3 = null;
                    } else {
                        iOrdinal = enumC4183MFb.ordinal();
                        if (iOrdinal != 2) {
                            num3 = 0Rv.A00;
                        } else if (iOrdinal == 1) {
                            num3 = 0Rv.A01;
                        } else {
                            num3 = null;
                        }
                    }
                    l76A08 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                    if (l76A08 != null) {
                        strA0E = new LKU(l76A08.A00).A0E("price");
                    } else {
                        strA0E = null;
                    }
                    L76 l76A014 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                    if (l76A014 != null) {
                    }
                    l76A09 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                    if (l76A09 != null) {
                        if (new LKU(l76A09.A00).A0G("is_unavailable")) {
                        }
                    }
                    return new C4843Mca(c5144Mhj4, dValueOf, fValueOf, fValueOf2, num, num2, num3, strA0E3, strA0F, strA0F2, strA0E2, strA16, strA17, strA0E10, strA0E11, strA0E, strA0E, arrayListA02, i5, z2);
                }
                if (jSONObject2.isNull("country") || (strOptString5 = jSONObject2.optString("country")) == null) {
                    String strOptString6 = "";
                    if (z) {
                    }
                    C5144Mhj c5144Mhj5 = new C5144Mhj(strA0n3, strOptString4, strOptString6, strOptString3, strA0n, strA0n2);
                    lkmA0H = lmm.A0H();
                    if (lkmA0H != null) {
                        fValueOf = Float.valueOf((float) lkmA0H.A03("latitude"));
                    } else {
                        fValueOf = null;
                    }
                    lkmA0H2 = lmm.A0H();
                    if (lkmA0H2 != null) {
                        fValueOf2 = Float.valueOf((float) lkmA0H2.A03("longitude"));
                    } else {
                        fValueOf2 = null;
                    }
                    int i6 = i + 1;
                    if (str == null) {
                        strA0E2 = lmm.A0E("motivation");
                    }
                    l76A05 = lmm.A05(C1908LKj.class, "category");
                    if (l76A05 != null) {
                        strA16 = 4HW.A16(l76A05.A00, "display_name");
                    } else {
                        strA16 = null;
                    }
                    l76A06 = lmm.A05(C1908LKj.class, "category");
                    if (l76A06 != null) {
                        strA17 = 4HW.A16(l76A06.A00, 18j.A00(692));
                    } else {
                        strA17 = null;
                    }
                    enumC4182MFa = (EnumC4182MFa) lmm.A0D("price_level", EnumC4182MFa.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    if (enumC4182MFa == null) {
                        num = null;
                    } else {
                        iOrdinal3 = enumC4182MFa.ordinal();
                        if (iOrdinal3 != 1) {
                            num = 0Rv.A00;
                        } else if (iOrdinal3 != 3) {
                            num = 0Rv.A01;
                        } else if (iOrdinal3 != 2) {
                            num = 0Rv.A0C;
                        } else if (iOrdinal3 == 4) {
                            num = 0Rv.A0N;
                        } else {
                            num = null;
                        }
                    }
                    mfz = (MFZ) lmm.A0D("opening_status", MFZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    if (mfz == null) {
                        num2 = null;
                    } else {
                        iOrdinal2 = mfz.ordinal();
                        if (iOrdinal2 != 2) {
                            num2 = 0Rv.A00;
                        } else if (iOrdinal2 == 1) {
                            num2 = 0Rv.A01;
                        } else {
                            num2 = null;
                        }
                    }
                    immutableListA09 = lmm.A09("opening_hours", C1911LKm.class);
                    if (immutableListA09 != null) {
                        arrayListA02 = 39B.A02(immutableListA09);
                        it = immutableListA09.iterator();
                        while (it.hasNext()) {
                            JSONObject jSONObjectA1F5 = 4HW.A1F(it);
                            jSONObjectOptJSONObject = jSONObjectA1F5.optJSONObject("open");
                            if (jSONObjectOptJSONObject != null) {
                                try {
                                    l76 = (L76) C1914LKp.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                                    if (l76 != null) {
                                        JSONObject jSONObject11 = l76.A00;
                                        MCM mcm9 = (MCM) 18r.A06(MCM.values(), jSONObject11.optInt("day"));
                                        String strA116 = 4HW.A16(jSONObject11, "time");
                                        c4382MNj = new C4382MNj();
                                        c4382MNj.A00 = mcm9;
                                        c4382MNj.A01 = strA116;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    } else {
                                        c4382MNj = null;
                                    }
                                } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                                    L76.A02 = e;
                                }
                            } else {
                                c4382MNj = null;
                            }
                            jSONObjectOptJSONObject2 = jSONObjectA1F5.optJSONObject("close");
                            if (jSONObjectOptJSONObject2 != null) {
                                try {
                                    l77 = (L76) C1913LKo.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject2);
                                    if (l77 != null) {
                                        JSONObject jSONObject12 = l77.A00;
                                        MCM mcm10 = (MCM) 18r.A06(MCM.values(), jSONObject12.optInt("day"));
                                        String strA117 = 4HW.A16(jSONObject12, "time");
                                        c4382MNj2 = new C4382MNj();
                                        c4382MNj2.A00 = mcm10;
                                        c4382MNj2.A01 = strA117;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    } else {
                                        c4382MNj2 = null;
                                    }
                                } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
                                    L76.A02 = e2;
                                }
                            } else {
                                c4382MNj2 = null;
                            }
                            C4381MNi c4381MNi5 = new C4381MNi();
                            c4381MNi5.A01 = c4382MNj;
                            c4381MNi5.A00 = c4382MNj2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA02.add(c4381MNi5);
                        }
                    } else {
                        arrayListA02 = null;
                    }
                    String strA0E12 = lmm.A0E("timezone");
                    l76A07 = lmm.A05(C1912LKn.class, "rating");
                    if (l76A07 != null) {
                        jSONObject = l76A07.A00;
                        if (jSONObject.isNull("avg_rating")) {
                            dOptDouble = 0.0d;
                        } else {
                            dOptDouble = jSONObject.optDouble("avg_rating");
                        }
                        dValueOf = Double.valueOf(dOptDouble);
                    } else {
                        dValueOf = null;
                    }
                    String strA0E13 = lmm.A0E("image_url");
                    enumC4183MFb = (EnumC4183MFb) lmm.A0D("item_type", EnumC4183MFb.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    if (enumC4183MFb == null) {
                        num3 = null;
                    } else {
                        iOrdinal = enumC4183MFb.ordinal();
                        if (iOrdinal != 2) {
                            num3 = 0Rv.A00;
                        } else if (iOrdinal == 1) {
                            num3 = 0Rv.A01;
                        } else {
                            num3 = null;
                        }
                    }
                    l76A08 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                    if (l76A08 != null) {
                        strA0E = new LKU(l76A08.A00).A0E("price");
                    } else {
                        strA0E = null;
                    }
                    L76 l76A015 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                    String strA0E14 = l76A015 != null ? new LKU(l76A015.A00).A0E("sale_price") : null;
                    l76A09 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                    if (l76A09 != null) {
                        z2 = new LKU(l76A09.A00).A0G("is_unavailable");
                    }
                    return new C4843Mca(c5144Mhj5, dValueOf, fValueOf, fValueOf2, num, num2, num3, strA0E3, strA0F, strA0F2, strA0E2, strA16, strA17, strA0E12, strA0E13, strA0E, strA0E14, arrayListA02, i6, z2);
                }
                strA0n = 4HX.A0n(jSONObject2, "locality");
                strA0n2 = 4HX.A0n(jSONObject2, "street");
                C5144Mhj c5144Mhj6 = new C5144Mhj(strA0n3, strOptString4, strOptString6, strOptString3, strA0n, strA0n2);
                lkmA0H = lmm.A0H();
                if (lkmA0H != null) {
                    fValueOf = Float.valueOf((float) lkmA0H.A03("latitude"));
                } else {
                    fValueOf = null;
                }
                lkmA0H2 = lmm.A0H();
                if (lkmA0H2 != null) {
                    fValueOf2 = Float.valueOf((float) lkmA0H2.A03("longitude"));
                } else {
                    fValueOf2 = null;
                }
                int i7 = i + 1;
                if (str == null) {
                    strA0E2 = lmm.A0E("motivation");
                }
                l76A05 = lmm.A05(C1908LKj.class, "category");
                if (l76A05 != null) {
                    strA16 = 4HW.A16(l76A05.A00, "display_name");
                } else {
                    strA16 = null;
                }
                l76A06 = lmm.A05(C1908LKj.class, "category");
                if (l76A06 != null) {
                    strA17 = 4HW.A16(l76A06.A00, 18j.A00(692));
                } else {
                    strA17 = null;
                }
                enumC4182MFa = (EnumC4182MFa) lmm.A0D("price_level", EnumC4182MFa.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (enumC4182MFa == null) {
                    num = null;
                } else {
                    iOrdinal3 = enumC4182MFa.ordinal();
                    if (iOrdinal3 != 1) {
                        num = 0Rv.A00;
                    } else if (iOrdinal3 != 3) {
                        num = 0Rv.A01;
                    } else if (iOrdinal3 != 2) {
                        num = 0Rv.A0C;
                    } else if (iOrdinal3 == 4) {
                        num = 0Rv.A0N;
                    } else {
                        num = null;
                    }
                }
                mfz = (MFZ) lmm.A0D("opening_status", MFZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (mfz == null) {
                    num2 = null;
                } else {
                    iOrdinal2 = mfz.ordinal();
                    if (iOrdinal2 != 2) {
                        num2 = 0Rv.A00;
                    } else if (iOrdinal2 == 1) {
                        num2 = 0Rv.A01;
                    } else {
                        num2 = null;
                    }
                }
                immutableListA09 = lmm.A09("opening_hours", C1911LKm.class);
                if (immutableListA09 != null) {
                    arrayListA02 = 39B.A02(immutableListA09);
                    it = immutableListA09.iterator();
                    while (it.hasNext()) {
                        JSONObject jSONObjectA1F6 = 4HW.A1F(it);
                        jSONObjectOptJSONObject = jSONObjectA1F6.optJSONObject("open");
                        if (jSONObjectOptJSONObject != null) {
                            l76 = (L76) C1914LKp.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                            if (l76 != null) {
                                JSONObject jSONObject13 = l76.A00;
                                MCM mcm11 = (MCM) 18r.A06(MCM.values(), jSONObject13.optInt("day"));
                                String strA118 = 4HW.A16(jSONObject13, "time");
                                c4382MNj = new C4382MNj();
                                c4382MNj.A00 = mcm11;
                                c4382MNj.A01 = strA118;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } else {
                                c4382MNj = null;
                            }
                        } else {
                            c4382MNj = null;
                        }
                        jSONObjectOptJSONObject2 = jSONObjectA1F6.optJSONObject("close");
                        if (jSONObjectOptJSONObject2 != null) {
                            l77 = (L76) C1913LKo.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject2);
                            if (l77 != null) {
                                JSONObject jSONObject14 = l77.A00;
                                MCM mcm12 = (MCM) 18r.A06(MCM.values(), jSONObject14.optInt("day"));
                                String strA119 = 4HW.A16(jSONObject14, "time");
                                c4382MNj2 = new C4382MNj();
                                c4382MNj2.A00 = mcm12;
                                c4382MNj2.A01 = strA119;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } else {
                                c4382MNj2 = null;
                            }
                        } else {
                            c4382MNj2 = null;
                        }
                        C4381MNi c4381MNi6 = new C4381MNi();
                        c4381MNi6.A01 = c4382MNj;
                        c4381MNi6.A00 = c4382MNj2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA02.add(c4381MNi6);
                    }
                } else {
                    arrayListA02 = null;
                }
                String strA0E15 = lmm.A0E("timezone");
                l76A07 = lmm.A05(C1912LKn.class, "rating");
                if (l76A07 != null) {
                    jSONObject = l76A07.A00;
                    if (jSONObject.isNull("avg_rating")) {
                        dOptDouble = 0.0d;
                    } else {
                        dOptDouble = jSONObject.optDouble("avg_rating");
                    }
                    dValueOf = Double.valueOf(dOptDouble);
                } else {
                    dValueOf = null;
                }
                String strA0E16 = lmm.A0E("image_url");
                enumC4183MFb = (EnumC4183MFb) lmm.A0D("item_type", EnumC4183MFb.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (enumC4183MFb == null) {
                    num3 = null;
                } else {
                    iOrdinal = enumC4183MFb.ordinal();
                    if (iOrdinal != 2) {
                        num3 = 0Rv.A00;
                    } else if (iOrdinal == 1) {
                        num3 = 0Rv.A01;
                    } else {
                        num3 = null;
                    }
                }
                l76A08 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                if (l76A08 != null) {
                    strA0E = new LKU(l76A08.A00).A0E("price");
                } else {
                    strA0E = null;
                }
                L76 l76A016 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                if (l76A016 != null) {
                }
                l76A09 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                if (l76A09 != null) {
                    if (new LKU(l76A09.A00).A0G("is_unavailable")) {
                    }
                }
                return new C4843Mca(c5144Mhj6, dValueOf, fValueOf, fValueOf2, num, num2, num3, strA0E3, strA0F, strA0F2, strA0E2, strA16, strA17, strA0E15, strA0E16, strA0E, strA0E14, arrayListA02, i7, z2);
                String strOptString7 = "";
                if (z) {
                    strA0n = null;
                    strA0n2 = null;
                } else {
                    strA0n = 4HX.A0n(jSONObject2, "locality");
                    strA0n2 = 4HX.A0n(jSONObject2, "street");
                }
                C5144Mhj c5144Mhj7 = new C5144Mhj(strA0n3, strOptString4, strOptString6, strOptString7, strA0n, strA0n2);
                lkmA0H = lmm.A0H();
                if (lkmA0H != null) {
                    fValueOf = Float.valueOf((float) lkmA0H.A03("latitude"));
                } else {
                    fValueOf = null;
                }
                lkmA0H2 = lmm.A0H();
                if (lkmA0H2 != null) {
                    fValueOf2 = Float.valueOf((float) lkmA0H2.A03("longitude"));
                } else {
                    fValueOf2 = null;
                }
                int i8 = i + 1;
                if (str == null) {
                    strA0E2 = lmm.A0E("motivation");
                }
                l76A05 = lmm.A05(C1908LKj.class, "category");
                if (l76A05 != null) {
                    strA16 = 4HW.A16(l76A05.A00, "display_name");
                } else {
                    strA16 = null;
                }
                l76A06 = lmm.A05(C1908LKj.class, "category");
                if (l76A06 != null) {
                    strA17 = 4HW.A16(l76A06.A00, 18j.A00(692));
                } else {
                    strA17 = null;
                }
                enumC4182MFa = (EnumC4182MFa) lmm.A0D("price_level", EnumC4182MFa.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (enumC4182MFa == null) {
                    num = null;
                } else {
                    iOrdinal3 = enumC4182MFa.ordinal();
                    if (iOrdinal3 != 1) {
                        num = 0Rv.A00;
                    } else if (iOrdinal3 != 3) {
                        num = 0Rv.A01;
                    } else if (iOrdinal3 != 2) {
                        num = 0Rv.A0C;
                    } else if (iOrdinal3 == 4) {
                        num = 0Rv.A0N;
                    } else {
                        num = null;
                    }
                }
                mfz = (MFZ) lmm.A0D("opening_status", MFZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (mfz == null) {
                    num2 = null;
                } else {
                    iOrdinal2 = mfz.ordinal();
                    if (iOrdinal2 != 2) {
                        num2 = 0Rv.A00;
                    } else if (iOrdinal2 == 1) {
                        num2 = 0Rv.A01;
                    } else {
                        num2 = null;
                    }
                }
                immutableListA09 = lmm.A09("opening_hours", C1911LKm.class);
                if (immutableListA09 != null) {
                    arrayListA02 = 39B.A02(immutableListA09);
                    it = immutableListA09.iterator();
                    while (it.hasNext()) {
                        JSONObject jSONObjectA1F7 = 4HW.A1F(it);
                        jSONObjectOptJSONObject = jSONObjectA1F7.optJSONObject("open");
                        if (jSONObjectOptJSONObject != null) {
                            l76 = (L76) C1914LKp.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                            if (l76 != null) {
                                JSONObject jSONObject15 = l76.A00;
                                MCM mcm13 = (MCM) 18r.A06(MCM.values(), jSONObject15.optInt("day"));
                                String strA1110 = 4HW.A16(jSONObject15, "time");
                                c4382MNj = new C4382MNj();
                                c4382MNj.A00 = mcm13;
                                c4382MNj.A01 = strA1110;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } else {
                                c4382MNj = null;
                            }
                        } else {
                            c4382MNj = null;
                        }
                        jSONObjectOptJSONObject2 = jSONObjectA1F7.optJSONObject("close");
                        if (jSONObjectOptJSONObject2 != null) {
                            l77 = (L76) C1913LKo.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject2);
                            if (l77 != null) {
                                JSONObject jSONObject16 = l77.A00;
                                MCM mcm14 = (MCM) 18r.A06(MCM.values(), jSONObject16.optInt("day"));
                                String strA1111 = 4HW.A16(jSONObject16, "time");
                                c4382MNj2 = new C4382MNj();
                                c4382MNj2.A00 = mcm14;
                                c4382MNj2.A01 = strA1111;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } else {
                                c4382MNj2 = null;
                            }
                        } else {
                            c4382MNj2 = null;
                        }
                        C4381MNi c4381MNi7 = new C4381MNi();
                        c4381MNi7.A01 = c4382MNj;
                        c4381MNi7.A00 = c4382MNj2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA02.add(c4381MNi7);
                    }
                } else {
                    arrayListA02 = null;
                }
                String strA0E17 = lmm.A0E("timezone");
                l76A07 = lmm.A05(C1912LKn.class, "rating");
                if (l76A07 != null) {
                    jSONObject = l76A07.A00;
                    if (jSONObject.isNull("avg_rating")) {
                        dOptDouble = 0.0d;
                    } else {
                        dOptDouble = jSONObject.optDouble("avg_rating");
                    }
                    dValueOf = Double.valueOf(dOptDouble);
                } else {
                    dValueOf = null;
                }
                String strA0E18 = lmm.A0E("image_url");
                enumC4183MFb = (EnumC4183MFb) lmm.A0D("item_type", EnumC4183MFb.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (enumC4183MFb == null) {
                    num3 = null;
                } else {
                    iOrdinal = enumC4183MFb.ordinal();
                    if (iOrdinal != 2) {
                        num3 = 0Rv.A00;
                    } else if (iOrdinal == 1) {
                        num3 = 0Rv.A01;
                    } else {
                        num3 = null;
                    }
                }
                l76A08 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                if (l76A08 != null) {
                    strA0E = new LKU(l76A08.A00).A0E("price");
                } else {
                    strA0E = null;
                }
                L76 l76A017 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                if (l76A017 != null) {
                }
                l76A09 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                if (l76A09 != null) {
                    if (new LKU(l76A09.A00).A0G("is_unavailable")) {
                    }
                }
                return new C4843Mca(c5144Mhj7, dValueOf, fValueOf, fValueOf2, num, num2, num3, strA0E3, strA0F, strA0F2, strA0E2, strA16, strA17, strA0E17, strA0E18, strA0E, strA0E14, arrayListA02, i8, z2);
                String strA00 = 18j.A00(128);
                if (jSONObject2.isNull(strA00) || (strOptString7 = jSONObject2.optString(strA00)) == null) {
                    String strOptString8 = "";
                    if (z) {
                        strA0n = null;
                        strA0n2 = null;
                    } else {
                        strA0n = 4HX.A0n(jSONObject2, "locality");
                        strA0n2 = 4HX.A0n(jSONObject2, "street");
                    }
                } else {
                    strA0n = 4HX.A0n(jSONObject2, "locality");
                    strA0n2 = 4HX.A0n(jSONObject2, "street");
                }
                C5144Mhj c5144Mhj8 = new C5144Mhj(strA0n3, strOptString4, strOptString6, strOptString8, strA0n, strA0n2);
                lkmA0H = lmm.A0H();
                if (lkmA0H != null) {
                    fValueOf = Float.valueOf((float) lkmA0H.A03("latitude"));
                } else {
                    fValueOf = null;
                }
                lkmA0H2 = lmm.A0H();
                if (lkmA0H2 != null) {
                    fValueOf2 = Float.valueOf((float) lkmA0H2.A03("longitude"));
                } else {
                    fValueOf2 = null;
                }
                int i9 = i + 1;
                if (str == null) {
                    strA0E2 = lmm.A0E("motivation");
                }
                l76A05 = lmm.A05(C1908LKj.class, "category");
                if (l76A05 != null) {
                    strA16 = 4HW.A16(l76A05.A00, "display_name");
                } else {
                    strA16 = null;
                }
                l76A06 = lmm.A05(C1908LKj.class, "category");
                if (l76A06 != null) {
                    strA17 = 4HW.A16(l76A06.A00, 18j.A00(692));
                } else {
                    strA17 = null;
                }
                enumC4182MFa = (EnumC4182MFa) lmm.A0D("price_level", EnumC4182MFa.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (enumC4182MFa == null) {
                    num = null;
                } else {
                    iOrdinal3 = enumC4182MFa.ordinal();
                    if (iOrdinal3 != 1) {
                        num = 0Rv.A00;
                    } else if (iOrdinal3 != 3) {
                        num = 0Rv.A01;
                    } else if (iOrdinal3 != 2) {
                        num = 0Rv.A0C;
                    } else if (iOrdinal3 == 4) {
                        num = 0Rv.A0N;
                    } else {
                        num = null;
                    }
                }
                mfz = (MFZ) lmm.A0D("opening_status", MFZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (mfz == null) {
                    num2 = null;
                } else {
                    iOrdinal2 = mfz.ordinal();
                    if (iOrdinal2 != 2) {
                        num2 = 0Rv.A00;
                    } else if (iOrdinal2 == 1) {
                        num2 = 0Rv.A01;
                    } else {
                        num2 = null;
                    }
                }
                immutableListA09 = lmm.A09("opening_hours", C1911LKm.class);
                if (immutableListA09 != null) {
                    arrayListA02 = 39B.A02(immutableListA09);
                    it = immutableListA09.iterator();
                    while (it.hasNext()) {
                        JSONObject jSONObjectA1F8 = 4HW.A1F(it);
                        jSONObjectOptJSONObject = jSONObjectA1F8.optJSONObject("open");
                        if (jSONObjectOptJSONObject != null) {
                            l76 = (L76) C1914LKp.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                            if (l76 != null) {
                                JSONObject jSONObject17 = l76.A00;
                                MCM mcm15 = (MCM) 18r.A06(MCM.values(), jSONObject17.optInt("day"));
                                String strA1112 = 4HW.A16(jSONObject17, "time");
                                c4382MNj = new C4382MNj();
                                c4382MNj.A00 = mcm15;
                                c4382MNj.A01 = strA1112;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } else {
                                c4382MNj = null;
                            }
                        } else {
                            c4382MNj = null;
                        }
                        jSONObjectOptJSONObject2 = jSONObjectA1F8.optJSONObject("close");
                        if (jSONObjectOptJSONObject2 != null) {
                            l77 = (L76) C1913LKo.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject2);
                            if (l77 != null) {
                                JSONObject jSONObject18 = l77.A00;
                                MCM mcm16 = (MCM) 18r.A06(MCM.values(), jSONObject18.optInt("day"));
                                String strA1113 = 4HW.A16(jSONObject18, "time");
                                c4382MNj2 = new C4382MNj();
                                c4382MNj2.A00 = mcm16;
                                c4382MNj2.A01 = strA1113;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } else {
                                c4382MNj2 = null;
                            }
                        } else {
                            c4382MNj2 = null;
                        }
                        C4381MNi c4381MNi8 = new C4381MNi();
                        c4381MNi8.A01 = c4382MNj;
                        c4381MNi8.A00 = c4382MNj2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA02.add(c4381MNi8);
                    }
                } else {
                    arrayListA02 = null;
                }
                String strA0E19 = lmm.A0E("timezone");
                l76A07 = lmm.A05(C1912LKn.class, "rating");
                if (l76A07 != null) {
                    jSONObject = l76A07.A00;
                    if (jSONObject.isNull("avg_rating")) {
                        dOptDouble = 0.0d;
                    } else {
                        dOptDouble = jSONObject.optDouble("avg_rating");
                    }
                    dValueOf = Double.valueOf(dOptDouble);
                } else {
                    dValueOf = null;
                }
                String strA0E110 = lmm.A0E("image_url");
                enumC4183MFb = (EnumC4183MFb) lmm.A0D("item_type", EnumC4183MFb.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (enumC4183MFb == null) {
                    num3 = null;
                } else {
                    iOrdinal = enumC4183MFb.ordinal();
                    if (iOrdinal != 2) {
                        num3 = 0Rv.A00;
                    } else if (iOrdinal == 1) {
                        num3 = 0Rv.A01;
                    } else {
                        num3 = null;
                    }
                }
                l76A08 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                if (l76A08 != null) {
                    strA0E = new LKU(l76A08.A00).A0E("price");
                } else {
                    strA0E = null;
                }
                L76 l76A018 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                if (l76A018 != null) {
                }
                l76A09 = lmm.A05(C1910LKl.class, "marketplace_metadata");
                if (l76A09 != null) {
                    if (new LKU(l76A09.A00).A0G("is_unavailable")) {
                    }
                }
                return new C4843Mca(c5144Mhj8, dValueOf, fValueOf, fValueOf2, num, num2, num3, strA0E3, strA0F, strA0F2, strA0E2, strA16, strA17, strA0E19, strA0E110, strA0E, strA0E14, arrayListA02, i9, z2);
            }
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) throws 0S4 {
        LM3 lm3;
        EnumC4083MBd enumC4083MBdA1C;
        EnumC4083MBd enumC4083MBd;
        String strA0E;
        C4843Mca c4843McaA00;
        csz.A0q(c5146Mhl, 0);
        AbstractC4550MUb abstractC4550MUb = c5146Mhl.A04;
        if ((abstractC4550MUb instanceof NQE) && (lm3 = ((NQE) abstractC4550MUb).A00) != null) {
            if (4HW.A01(lm3) != -68488605) {
                if (4HW.A01(lm3) != 1428573286 || (c4843McaA00 = A00(new LMM(lm3.A00), null, 0)) == null) {
                    return null;
                }
                return C5307Mm5.A02(new C6188N5s(new N5H(EnumC4083MBd.FETCHED, null, null, Collections.singletonList(c4843McaA00), true)));
            }
            LKQ lkq = new LKQ(lm3.A00);
            Enum enumA0D = lkq.A0D("map_query_status", MFT.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
            if (enumA0D != null) {
                try {
                    enumC4083MBdA1C = EnumC4083MBd.valueOf(enumA0D.toString());
                } catch (Throwable th) {
                    enumC4083MBdA1C = 4HW.A1C(th);
                }
                if (enumC4083MBdA1C instanceof 04K) {
                    enumC4083MBdA1C = null;
                }
                enumC4083MBd = enumC4083MBdA1C;
            } else {
                enumC4083MBd = null;
            }
            L76 l76A05 = lkq.A05(LKP.class, "static_map");
            if (l76A05 == null || (strA0E = new LKN(l76A05.A00).A0E("default_url")) == null) {
                return null;
            }
            L76 l76A06 = lkq.A05(LKP.class, "static_map");
            String strA0E2 = l76A06 != null ? new LKN(l76A06.A00).A0E("dark_theme_url") : null;
            ImmutableList immutableListA0A = lkq.A0A("items", LKO.class);
            ArrayList arrayListA0z = 001.A0z();
            int i = 0;
            for (Object obj : immutableListA0A) {
                int i2 = i + 1;
                if (i < 0) {
                    3Bc.A0L();
                    throw 0S4.createAndThrow();
                }
                C4843Mca c4843McaA01 = A00(new LMM(((L76) obj).A00), lkq.A0E("motivation"), i);
                if (c4843McaA01 != null) {
                    arrayListA0z.add(c4843McaA01);
                }
                i = i2;
            }
            return C5307Mm5.A02(new C6188N5s(new N5H(enumC4083MBd, strA0E, strA0E2, arrayListA0z, false)));
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        return !(interfaceC6732NTa instanceof C6188N5s) ? null : 300;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof C6188N5s) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
