package X;

import android.content.Context;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NES implements NTJ, DY2 {
    public static C1939LLo A00(L76 l76, Class cls, String str) {
        L76 l76A05 = l76.A05(cls, str);
        if (l76A05 != null) {
            return new C1939LLo(l76A05.A00);
        }
        return null;
    }

    public static final C4785Mbc A01(C1939LLo c1939LLo) {
        String strA0E;
        C4393MNu c4393MNu = null;
        String strA0E2 = null;
        if (c1939LLo == null) {
            return null;
        }
        String strA0F = c1939LLo.A0F("name");
        String strA0E3 = c1939LLo.A0E("abbreviation");
        L76 l76A05 = c1939LLo.A05(C1938LLn.class, "icon");
        if (l76A05 != null) {
            C1937LLm c1937LLm = new C1937LLm(l76A05.A00);
            String strA0E4 = c1937LLm.A0E(18j.A00(172));
            L76 l76A06 = c1937LLm.A05(C1936LLl.class, "image");
            if (l76A06 == null || (strA0E = LMP.A02(l76A06).A0E("url")) == null) {
                L76 l76A07 = c1937LLm.A05(C1936LLl.class, "image");
                if (l76A07 != null) {
                    strA0E2 = LMP.A02(l76A07).A0E("url_fallback");
                }
            } else {
                strA0E2 = strA0E;
            }
            C4393MNu c4393MNu2 = new C4393MNu();
            c4393MNu2.A00 = strA0E4;
            c4393MNu2.A01 = strA0E2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c4393MNu = c4393MNu2;
        }
        return new C4785Mbc(c4393MNu, strA0F, strA0E3);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0140  */
    /* JADX WARN: Code duplicated, block: B:44:0x0143  */
    /* JADX WARN: Code duplicated, block: B:46:0x0146  */
    /* JADX WARN: Code duplicated, block: B:49:0x0153  */
    /* JADX WARN: Code duplicated, block: B:52:0x016d  */
    /* JADX WARN: Code duplicated, block: B:55:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:62:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:68:0x01fb  */
    private final C6182N5m A02(C1943LLs c1943LLs) {
        C4785Mbc c4785MbcA01;
        InterfaceC6688NRi interfaceC6688NRi;
        int iOrdinal;
        Integer num;
        Long lValueOf;
        L76 l76A05;
        MP4 mp4;
        L76 l76A06;
        String strA0n;
        C4785Mbc c4785MbcA02;
        MOV mov;
        MOV mov2;
        L76 l76A07 = c1943LLs.A06(C1940LLp.class, "content");
        if (4HW.A01(l76A07) == 1035972230) {
            C1926LLb c1926LLb = new C1926LLb(l76A07.A00);
            C4785Mbc c4785MbcA03 = A01(A00(c1926LLb, C1925LLa.class, "home_team"));
            if (c4785MbcA03 != null && (c4785MbcA01 = A01(A00(c1926LLb, LLZ.class, "away_team"))) != null) {
                JSONObject jSONObject = c1926LLb.A00;
                Integer numA0n = 4HW.A1Z("home_score", jSONObject) ? 4HW.A0n("home_score", jSONObject) : null;
                Integer numA0n2 = 4HW.A1Z("away_score", jSONObject) ? 4HW.A0n("away_score", jSONObject) : null;
                MP3 mp3 = new MP3();
                mp3.A01 = c4785MbcA03;
                mp3.A00 = c4785MbcA01;
                mp3.A03 = numA0n;
                mp3.A02 = numA0n2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                N5O n5o = new N5O();
                n5o.A00 = mp3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC6688NRi = n5o;
                String strA0E = c1943LLs.A0E("game_id");
                Integer numA04 = A04(c1943LLs);
                iOrdinal = ((EnumC4192MFk) c1943LLs.A0C("status", EnumC4192MFk.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)).ordinal();
                if (iOrdinal != 3) {
                    num = 0Rv.A00;
                } else if (iOrdinal != 2) {
                    num = 0Rv.A01;
                } else if (iOrdinal != 1) {
                    num = 0Rv.A0N;
                } else {
                    num = 0Rv.A0C;
                }
                if (4HW.A1Z("start_time_utc_seconds", c1943LLs.A00)) {
                    lValueOf = Long.valueOf(c1943LLs.A04("start_time_utc_seconds"));
                } else {
                    lValueOf = null;
                }
                String strA0E2 = c1943LLs.A0E("status_detail");
                l76A05 = c1943LLs.A05(C1942LLr.class, "venue");
                if (l76A05 != null) {
                    JSONObject jSONObject2 = l76A05.A00;
                    String strA0n2 = 4HX.A0n(jSONObject2, "name");
                    String strA0n3 = 4HX.A0n(jSONObject2, "city");
                    String strA0n4 = 4HX.A0n(jSONObject2, "state");
                    String strA0n5 = 4HX.A0n(jSONObject2, "country");
                    mp4 = new MP4();
                    mp4.A02 = strA0n2;
                    mp4.A00 = strA0n3;
                    mp4.A03 = strA0n4;
                    mp4.A01 = strA0n5;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    mp4 = null;
                }
                l76A06 = c1943LLs.A05(C1941LLq.class, "group");
                if (l76A06 != null) {
                    strA0n = 4HX.A0n(l76A06.A00, 18j.A00(115));
                } else {
                    strA0n = null;
                }
                L76 l76A08 = c1943LLs.A05(C1941LLq.class, "group");
                if (l76A08 != null) {
                }
                C6182N5m c6182N5m = new C6182N5m();
                c6182N5m.A06 = strA0E;
                c6182N5m.A02 = numA04;
                c6182N5m.A03 = num;
                c6182N5m.A04 = lValueOf;
                c6182N5m.A09 = strA0E2;
                c6182N5m.A00 = mp4;
                c6182N5m.A07 = strA0n;
                c6182N5m.A01 = interfaceC6688NRi;
                c6182N5m.A08 = strA0n;
                c6182N5m.A05 = "sports_widget";
                c6182N5m.A0A = QJa.A00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c6182N5m;
            }
            return null;
        }
        if (4HW.A01(l76A07) == 96321474) {
            LJP ljp = new LJP(l76A07.A00);
            C4785Mbc c4785MbcA04 = A01(A00(ljp, LJO.class, "home_team"));
            if (c4785MbcA04 != null && (c4785MbcA02 = A01(A00(ljp, LJM.class, "away_team"))) != null) {
                JSONObject jSONObject3 = ljp.A00;
                Integer numA0n3 = 4HW.A1Z("home_score", jSONObject3) ? 4HW.A0n("home_score", jSONObject3) : null;
                Integer numA0n4 = 4HW.A1Z("away_score", jSONObject3) ? 4HW.A0n("away_score", jSONObject3) : null;
                L76 l76A09 = ljp.A05(LJN.class, "home_record");
                if (l76A09 != null) {
                    JSONObject jSONObject4 = l76A09.A00;
                    if (4HW.A1Z("wins", jSONObject4) && 4HW.A1Z("losses", jSONObject4)) {
                        int iOptInt = jSONObject4.optInt("wins");
                        int iOptInt2 = jSONObject4.optInt("losses");
                        Integer numA0n5 = 4HW.A1Z("ties", jSONObject4) ? 4HW.A0n("ties", jSONObject4) : null;
                        mov = new MOV();
                        mov.A01 = iOptInt;
                        mov.A00 = iOptInt2;
                        mov.A02 = numA0n5;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        mov = null;
                    }
                } else {
                    mov = null;
                }
                L76 l76A010 = ljp.A05(LJL.class, "away_record");
                if (l76A010 != null) {
                    JSONObject jSONObject5 = l76A010.A00;
                    if (4HW.A1Z("wins", jSONObject5) && 4HW.A1Z("losses", jSONObject5)) {
                        int iOptInt3 = jSONObject5.optInt("wins");
                        int iOptInt4 = jSONObject5.optInt("losses");
                        Integer numA0n6 = 4HW.A1Z("ties", jSONObject5) ? 4HW.A0n("ties", jSONObject5) : null;
                        mov2 = new MOV();
                        mov2.A01 = iOptInt3;
                        mov2.A00 = iOptInt4;
                        mov2.A02 = numA0n6;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        mov2 = null;
                    }
                } else {
                    mov2 = null;
                }
                Integer numA03 = A03((EnumC4194MFm) ljp.A0D("season_type", EnumC4194MFm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE));
                Integer numA0n7 = 4HW.A1Z("week", jSONObject3) ? 4HW.A0n("week", jSONObject3) : null;
                C4448MPy c4448MPy = new C4448MPy();
                c4448MPy.A01 = c4785MbcA04;
                c4448MPy.A00 = c4785MbcA02;
                c4448MPy.A05 = numA0n3;
                c4448MPy.A04 = numA0n4;
                c4448MPy.A03 = mov;
                c4448MPy.A02 = mov2;
                c4448MPy.A06 = numA03;
                c4448MPy.A07 = numA0n7;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                N5N n5n = new N5N();
                n5n.A00 = c4448MPy;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC6688NRi = n5n;
                String strA0E3 = c1943LLs.A0E("game_id");
                Integer numA05 = A04(c1943LLs);
                iOrdinal = ((EnumC4192MFk) c1943LLs.A0C("status", EnumC4192MFk.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)).ordinal();
                if (iOrdinal != 3) {
                    num = 0Rv.A00;
                } else if (iOrdinal != 2) {
                    num = 0Rv.A01;
                } else if (iOrdinal != 1) {
                    num = 0Rv.A0N;
                } else {
                    num = 0Rv.A0C;
                }
                if (4HW.A1Z("start_time_utc_seconds", c1943LLs.A00)) {
                    lValueOf = Long.valueOf(c1943LLs.A04("start_time_utc_seconds"));
                } else {
                    lValueOf = null;
                }
                String strA0E4 = c1943LLs.A0E("status_detail");
                l76A05 = c1943LLs.A05(C1942LLr.class, "venue");
                if (l76A05 != null) {
                    JSONObject jSONObject6 = l76A05.A00;
                    String strA0n6 = 4HX.A0n(jSONObject6, "name");
                    String strA0n7 = 4HX.A0n(jSONObject6, "city");
                    String strA0n8 = 4HX.A0n(jSONObject6, "state");
                    String strA0n9 = 4HX.A0n(jSONObject6, "country");
                    mp4 = new MP4();
                    mp4.A02 = strA0n6;
                    mp4.A00 = strA0n7;
                    mp4.A03 = strA0n8;
                    mp4.A01 = strA0n9;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    mp4 = null;
                }
                l76A06 = c1943LLs.A05(C1941LLq.class, "group");
                if (l76A06 != null) {
                    strA0n = 4HX.A0n(l76A06.A00, 18j.A00(115));
                } else {
                    strA0n = null;
                }
                L76 l76A011 = c1943LLs.A05(C1941LLq.class, "group");
                String strA0n10 = l76A011 != null ? 4HX.A0n(l76A011.A00, "name") : null;
                C6182N5m c6182N5m2 = new C6182N5m();
                c6182N5m2.A06 = strA0E3;
                c6182N5m2.A02 = numA05;
                c6182N5m2.A03 = num;
                c6182N5m2.A04 = lValueOf;
                c6182N5m2.A09 = strA0E4;
                c6182N5m2.A00 = mp4;
                c6182N5m2.A07 = strA0n;
                c6182N5m2.A01 = interfaceC6688NRi;
                c6182N5m2.A08 = strA0n10;
                c6182N5m2.A05 = "sports_widget";
                c6182N5m2.A0A = QJa.A00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c6182N5m2;
            }
        }
        return null;
    }

    public static final Integer A03(EnumC4194MFm enumC4194MFm) {
        int iOrdinal;
        if (enumC4194MFm == null || (iOrdinal = enumC4194MFm.ordinal()) == -1) {
            return null;
        }
        if (iOrdinal == 2) {
            return 0Rv.A00;
        }
        if (iOrdinal != 3) {
            return iOrdinal != 1 ? 0Rv.A0N : 0Rv.A0C;
        }
        return 0Rv.A01;
    }

    public static Integer A04(L76 l76) {
        int iOrdinal = ((EnumC4193MFl) l76.A0C("league", EnumC4193MFl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)).ordinal();
        if (iOrdinal == 4) {
            return 0Rv.A00;
        }
        if (iOrdinal != 1) {
            return iOrdinal != 3 ? 0Rv.A0N : 0Rv.A0C;
        }
        return 0Rv.A01;
    }

    public static final String A05(C1943LLs c1943LLs) {
        C1939LLo c1939LLo;
        String str;
        Class cls;
        L76 l76A06 = c1943LLs.A06(C1940LLp.class, "content");
        L76 c1926LLb = 4HW.A01(l76A06) != 1035972230 ? null : new C1926LLb(l76A06.A00);
        if (c1926LLb != null) {
            L76 l76A05 = c1926LLb.A05(C1925LLa.class, "home_team");
            c1939LLo = l76A05 != null ? new C1939LLo(l76A05.A00) : null;
            str = "away_team";
            cls = LLZ.class;
        } else {
            if (4HW.A01(l76A06) != 96321474) {
                return null;
            }
            c1926LLb = new LJP(l76A06.A00);
            L76 l76A07 = c1926LLb.A05(LJO.class, "home_team");
            c1939LLo = l76A07 != null ? new C1939LLo(l76A07.A00) : null;
            str = "away_team";
            cls = LJM.class;
        }
        L76 l76A08 = c1926LLb.A05(cls, str);
        02y r3 = 02y.A00(c1939LLo, l76A08 != null ? new C1939LLo(l76A08.A00) : null);
        L76 l76 = (L76) r3.first;
        if (l76 == null) {
            return null;
        }
        String strA0F = l76.A0F("name");
        L76 l77 = (L76) r3.second;
        if (l77 != null) {
            return 0SF.A0o(strA0F, " vs ", l77.A0F("name"));
        }
        return null;
    }

    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        C6182N5m c6182N5mA02;
        AbstractC4550MUb abstractC4550MUbA00 = C5146Mhl.A00(c5146Mhl);
        if (!(abstractC4550MUbA00 instanceof NQE) || (lm3 = ((NQE) abstractC4550MUbA00).A00) == null) {
            return null;
        }
        if (4HW.A01(lm3) != -639684491) {
            if (4HW.A01(lm3) != 339576076 || (c6182N5mA02 = A02(new C1943LLs(lm3.A00))) == null) {
                return null;
            }
            return C5307Mm5.A02(c6182N5mA02);
        }
        C1935LLk c1935LLk = new C1935LLk(lm3.A00);
        ImmutableList immutableListA0A = c1935LLk.A0A("games", C1934LLj.class);
        ArrayList arrayListA02 = 39B.A02(immutableListA0A);
        Iterator it = immutableListA0A.iterator();
        while (it.hasNext()) {
            C6182N5m c6182N5mA03 = A02(new C1943LLs(4HW.A1F(it)));
            if (c6182N5mA03 == null) {
                return null;
            }
            arrayListA02.add(c6182N5mA03);
        }
        if (arrayListA02.isEmpty()) {
            return null;
        }
        Integer numA04 = A04(c1935LLk);
        Integer numA03 = A03((EnumC4194MFm) c1935LLk.A0D("season_type", EnumC4194MFm.UNSET_OR_UNRECOGNIZED_ENUM_VALUE));
        JSONObject jSONObject = c1935LLk.A00;
        Integer numA0n = 4HW.A1Z("week", jSONObject) ? 4HW.A0n("week", jSONObject) : null;
        C6176N5g c6176N5g = new C6176N5g();
        c6176N5g.A00 = numA04;
        c6176N5g.A01 = numA03;
        c6176N5g.A02 = numA0n;
        c6176N5g.A03 = arrayListA02;
        c6176N5g.A04 = QJa.A00;
        return C5307Mm5.A03(c6176N5g);
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        return null;
    }

    public CharSequence DFf(Context context, CGZ cgz) {
        csz.A0n(cgz);
        C1935LLk c1935LLk = 4HW.A01(cgz) != -639684491 ? null : new C1935LLk(cgz.A00);
        if (c1935LLk != null) {
            ImmutableList immutableListA0A = c1935LLk.A0A("games", C1934LLj.class);
            ArrayList arrayListA02 = 39B.A02(immutableListA0A);
            Iterator it = immutableListA0A.iterator();
            while (it.hasNext()) {
                String strA05 = A05(new C1943LLs(4HW.A1F(it)));
                if (strA05 != null) {
                    arrayListA02.add(strA05);
                }
            }
            return 39B.A01("\n", arrayListA02);
        }
        if (4HW.A01(cgz) == 339576076) {
            return A05(new C1943LLs(cgz.A00));
        }
        return null;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        InterfaceC6732NTa interfaceC6732NTaA01 = C5307Mm5.A01(c4797Mbo);
        if ((interfaceC6732NTaA01 instanceof C6182N5m) || (interfaceC6732NTaA01 instanceof C6176N5g)) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
