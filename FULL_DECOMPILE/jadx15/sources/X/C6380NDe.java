package X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NDe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6380NDe implements NTJ {
    /* JADX WARN: Code duplicated, block: B:139:0x039b  */
    /* JADX WARN: Code duplicated, block: B:142:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:144:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:62:0x0156  */
    /* JADX WARN: Code duplicated, block: B:65:0x0160  */
    /* JADX WARN: Code duplicated, block: B:67:0x0168  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b9  */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        C5307Mm5 c5307Mm5;
        LMP lmpA02;
        Uri uriA00;
        EnumC4102MBw enumC4102MBw;
        Integer num;
        Integer num2;
        MOS mos;
        InterfaceC6732NTa interfaceC6732NTa;
        ArrayList arrayListA02;
        List listA0E;
        ArrayList arrayListA03;
        EnumC4102MBw enumC4102MBw2;
        Integer num3;
        Integer num4;
        MOS mos2;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null || 4HW.A01(lm3) != 221485911) {
            return null;
        }
        LJ7 lj7 = new LJ7(lm3.A00);
        L76 l76A06 = lj7.A06(LJ6.class, "header");
        LJA lja = 4HW.A01(l76A06) != 616112954 ? null : new LJA(l76A06.A00);
        L76 l76A07 = lj7.A06(LJ5.class, "body");
        if (4HW.A01(l76A07) == 1364054867) {
            C1865LIs c1865LIs = new C1865LIs(l76A07.A00);
            ImmutableList immutableListA0A = c1865LIs.A0A("ctas", C1864LIr.class);
            ArrayList<L76> arrayListA0z = 001.A0z();
            Iterator it = immutableListA0A.iterator();
            while (it.hasNext()) {
                arrayListA0z.add(new LJ4(4HW.A1F(it)));
            }
            ArrayList arrayListA04 = 39B.A02(arrayListA0z);
            for (L76 l76 : arrayListA0z) {
                String strA0F = l76.A0F("label");
                int iOrdinal = ((MFD) l76.A0C("state", MFD.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)).ordinal();
                if (iOrdinal == 3) {
                    enumC4102MBw = EnumC4102MBw.PENDING;
                } else if (iOrdinal == 2) {
                    enumC4102MBw = EnumC4102MBw.CONFIRMED;
                } else if (iOrdinal == 1) {
                    enumC4102MBw = EnumC4102MBw.CANCELED;
                } else {
                    enumC4102MBw = EnumC4102MBw.PENDING;
                }
                MFC mfc = (MFC) l76.A0D("kind", MFC.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (mfc == null) {
                    num = 0Rv.A0C;
                } else {
                    int iOrdinal2 = mfc.ordinal();
                    if (iOrdinal2 == 2) {
                        num = 0Rv.A00;
                    } else if (iOrdinal2 == 1) {
                        num = 0Rv.A01;
                    } else {
                        num = 0Rv.A0C;
                    }
                }
                String strA0F2 = l76.A0F("tool_call_id");
                L76 l76A05 = l76.A05(LJ3.class, "toast");
                String strA16 = l76A05 != null ? 4HW.A16(l76A05.A00, "label") : null;
                MFB mfb = (MFB) l76.A0D("analytics_action", MFB.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                if (mfb == null) {
                    num2 = 0Rv.A0N;
                } else {
                    int iOrdinal3 = mfb.ordinal();
                    if (iOrdinal3 == 2) {
                        num2 = 0Rv.A00;
                    } else if (iOrdinal3 == 1) {
                        num2 = 0Rv.A01;
                    } else if (iOrdinal3 == 3) {
                        num2 = 0Rv.A0C;
                    } else {
                        num2 = 0Rv.A0N;
                    }
                }
                String strA0E = l76.A0E("prompt");
                String strA0F3 = l76.A0F("tool_name");
                L76 l76A08 = l76.A05(LJ2.class, "logging_context");
                if (l76A08 != null) {
                    JSONObject jSONObject = l76A08.A00;
                    String strA17 = 4HW.A16(jSONObject, "origin_request_id");
                    String strA18 = 4HW.A16(jSONObject, "tool_call_id");
                    String strA19 = 4HW.A16(jSONObject, "client_exchange_id");
                    mos = new MOS();
                    mos.A01 = strA17;
                    mos.A02 = strA18;
                    mos.A00 = strA19;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    mos = null;
                }
                arrayListA04.add(new C5157Mhw(mos, enumC4102MBw, num, num2, strA0F, strA0F2, strA16, strA0E, strA0F3));
            }
            c5307Mm5 = null;
            if (!arrayListA04.isEmpty()) {
                String strA0F4 = lja != null ? lja.A0F("title") : null;
                String strA0F5 = c1865LIs.A0F("title");
                String strA0E2 = c1865LIs.A0E("subtitle");
                if (lja != null) {
                    ImmutableList immutableListA09 = lja.A09("leading_items", LJ9.class);
                    if (immutableListA09 != null) {
                        ArrayList arrayListA0z2 = 001.A0z();
                        Iterator it2 = immutableListA09.iterator();
                        while (it2.hasNext()) {
                            arrayListA0z2.add(new LMP(4HW.A1F(it2)));
                        }
                        Iterator it3 = arrayListA0z2.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                uriA00 = MT6.A00((LMP) it3.next());
                                if (uriA00 != null) {
                                }
                            }
                            NEX nex = new NEX();
                            nex.A01 = strA0F4;
                            nex.A03 = strA0F5;
                            nex.A02 = strA0E2;
                            nex.A04 = arrayListA04;
                            nex.A00 = uriA00;
                            nex.A05 = QJa.A00;
                            interfaceC6732NTa = nex;
                            return C5307Mm5.A03(interfaceC6732NTa);
                        }
                    }
                    L76 l76A09 = lja.A05(LJ8.class, "leading");
                    lmpA02 = l76A09 != null ? LMP.A02(l76A09) : null;
                } else {
                    lmpA02 = null;
                }
                uriA00 = MT6.A00(lmpA02);
                if (uriA00 == null) {
                    String strA0E3 = lj7.A0E("icon_url");
                    if (strA0E3 == null || QJX.A19(strA0E3)) {
                        uriA00 = null;
                    } else {
                        uriA00 = null;
                        try {
                            uriA00 = 09E.A04(strA0E3);
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                    }
                }
                NEX nex2 = new NEX();
                nex2.A01 = strA0F4;
                nex2.A03 = strA0F5;
                nex2.A02 = strA0E2;
                nex2.A04 = arrayListA04;
                nex2.A00 = uriA00;
                nex2.A05 = QJa.A00;
                interfaceC6732NTa = nex2;
                return C5307Mm5.A03(interfaceC6732NTa);
            }
            return c5307Mm5;
        }
        c5307Mm5 = null;
        L76 l76A010 = lj7.A06(LJ5.class, "body");
        LJ0 lj0 = 4HW.A01(l76A010) != -88908786 ? null : new LJ0(l76A010.A00);
        if (lja != null && lj0 != null) {
            ImmutableList immutableListA010 = lj0.A09("ctas", C1871LIy.class);
            if (immutableListA010 != null) {
                ArrayList<L76> arrayListA0z3 = 001.A0z();
                Iterator it4 = immutableListA010.iterator();
                while (it4.hasNext()) {
                    arrayListA0z3.add(new LJ4(4HW.A1F(it4)));
                }
                arrayListA02 = 39B.A02(arrayListA0z3);
                for (L76 l77 : arrayListA0z3) {
                    String strA0F6 = l77.A0F("label");
                    int iOrdinal4 = ((MFD) l77.A0C("state", MFD.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)).ordinal();
                    if (iOrdinal4 == 3) {
                        enumC4102MBw2 = EnumC4102MBw.PENDING;
                    } else if (iOrdinal4 == 2) {
                        enumC4102MBw2 = EnumC4102MBw.CONFIRMED;
                    } else if (iOrdinal4 == 1) {
                        enumC4102MBw2 = EnumC4102MBw.CANCELED;
                    } else {
                        enumC4102MBw2 = EnumC4102MBw.PENDING;
                    }
                    MFC mfc2 = (MFC) l77.A0D("kind", MFC.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    if (mfc2 == null) {
                        num3 = 0Rv.A0C;
                    } else {
                        int iOrdinal5 = mfc2.ordinal();
                        if (iOrdinal5 == 2) {
                            num3 = 0Rv.A00;
                        } else if (iOrdinal5 == 1) {
                            num3 = 0Rv.A01;
                        } else {
                            num3 = 0Rv.A0C;
                        }
                    }
                    String strA0F7 = l77.A0F("tool_call_id");
                    L76 l76A011 = l77.A05(LJ3.class, "toast");
                    String strA110 = l76A011 != null ? 4HW.A16(l76A011.A00, "label") : null;
                    MFB mfb2 = (MFB) l77.A0D("analytics_action", MFB.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                    if (mfb2 == null) {
                        num4 = 0Rv.A0N;
                    } else {
                        int iOrdinal6 = mfb2.ordinal();
                        if (iOrdinal6 == 2) {
                            num4 = 0Rv.A00;
                        } else if (iOrdinal6 == 1) {
                            num4 = 0Rv.A01;
                        } else if (iOrdinal6 == 3) {
                            num4 = 0Rv.A0C;
                        } else {
                            num4 = 0Rv.A0N;
                        }
                    }
                    String strA0F8 = l77.A0F("tool_name");
                    L76 l76A012 = l77.A05(LJ2.class, "logging_context");
                    if (l76A012 != null) {
                        JSONObject jSONObject2 = l76A012.A00;
                        String strA111 = 4HW.A16(jSONObject2, "origin_request_id");
                        String strA112 = 4HW.A16(jSONObject2, "tool_call_id");
                        String strA113 = 4HW.A16(jSONObject2, "client_exchange_id");
                        mos2 = new MOS();
                        mos2.A01 = strA111;
                        mos2.A02 = strA112;
                        mos2.A00 = strA113;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        mos2 = null;
                    }
                    arrayListA02.add(new C5157Mhw(mos2, enumC4102MBw2, num3, num4, strA0F6, strA0F7, strA110, null, strA0F8));
                }
            } else {
                arrayListA02 = QJa.A00;
            }
            String strA0F9 = lja.A0F("title");
            ImmutableList immutableListA011 = lja.A09("leading_items", LJ9.class);
            if (immutableListA011 != null) {
                ArrayList arrayListA0z4 = 001.A0z();
                Iterator it5 = immutableListA011.iterator();
                while (it5.hasNext()) {
                    arrayListA0z4.add(new LMP(4HW.A1F(it5)));
                }
                ArrayList arrayListA0z5 = 001.A0z();
                Iterator it6 = arrayListA0z4.iterator();
                while (it6.hasNext()) {
                    Uri uriA01 = MT6.A00((LMP) it6.next());
                    if (uriA01 != null) {
                        arrayListA0z5.add(uriA01);
                    }
                }
                boolean zIsEmpty = arrayListA0z5.isEmpty();
                listA0E = arrayListA0z5;
                if (zIsEmpty) {
                    listA0E = 3Bc.A0E(MT6.A00(L76.A00(lja, LJ8.class, "leading")));
                }
            } else {
                listA0E = 3Bc.A0E(MT6.A00(L76.A00(lja, LJ8.class, "leading")));
            }
            ImmutableList immutableListA0A2 = lj0.A0A("sections", C1872LIz.class);
            ArrayList arrayListA05 = 39B.A02(immutableListA0A2);
            Iterator it7 = immutableListA0A2.iterator();
            while (it7.hasNext()) {
                C1868LIv c1868LIv = new C1868LIv(4HW.A1F(it7));
                String strA0F10 = c1868LIv.A0F("date");
                ImmutableList immutableListA0A3 = c1868LIv.A0A("events", C1867LIu.class);
                ArrayList arrayListA06 = 39B.A02(immutableListA0A3);
                Iterator it8 = immutableListA0A3.iterator();
                while (it8.hasNext()) {
                    C1870LIx c1870LIx = new C1870LIx(4HW.A1F(it8));
                    String strA0F11 = c1870LIx.A0F("title");
                    String strA0F12 = c1870LIx.A0F(000.A00(341));
                    String strA0E4 = c1870LIx.A0E("end_time");
                    String strA0E5 = c1870LIx.A0E("location");
                    String strA0E6 = c1870LIx.A0E("recurrence_text");
                    String strA0E7 = c1870LIx.A0E("deeplink");
                    String strA0E8 = c1870LIx.A0E("description");
                    ImmutableList immutableListA012 = c1870LIx.A09("attendees", C1869LIw.class);
                    if (immutableListA012 != null) {
                        arrayListA03 = 39B.A02(immutableListA012);
                        Iterator it9 = immutableListA012.iterator();
                        while (it9.hasNext()) {
                            C1866LIt c1866LIt = new C1866LIt(4HW.A1F(it9));
                            arrayListA03.add(new H8f(c1866LIt.A0F("email"), c1866LIt.A0E("display_name")));
                        }
                    } else {
                        arrayListA03 = QJa.A00;
                    }
                    arrayListA06.add(new C4824McG(strA0F11, strA0F12, strA0E4, strA0E5, strA0E6, strA0E7, strA0E8, arrayListA03));
                }
                C4388MNp c4388MNp = new C4388MNp();
                c4388MNp.A00 = strA0F10;
                c4388MNp.A01 = arrayListA06;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA05.add(c4388MNp);
            }
            csz.A0o(listA0E);
            C6174N5e c6174N5e = new C6174N5e();
            c6174N5e.A00 = strA0F9;
            c6174N5e.A02 = listA0E;
            c6174N5e.A04 = arrayListA05;
            c6174N5e.A01 = arrayListA02;
            c6174N5e.A03 = QJa.A00;
            interfaceC6732NTa = c6174N5e;
            return C5307Mm5.A03(interfaceC6732NTa);
        }
        return c5307Mm5;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return ((interfaceC6732NTa instanceof C6174N5e) || (interfaceC6732NTa instanceof NEX)) ? 0 : null;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        InterfaceC6732NTa interfaceC6732NTaA01 = C5307Mm5.A01(c4797Mbo);
        if ((interfaceC6732NTaA01 instanceof C6174N5e) || (interfaceC6732NTaA01 instanceof NEX)) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
