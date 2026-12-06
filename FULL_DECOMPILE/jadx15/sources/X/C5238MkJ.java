package X;

import android.net.Uri;
import com.facebook.graphql.enums.EnumHelper;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MkJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5238MkJ {
    public static final C5238MkJ A00 = new C5238MkJ();

    /* JADX WARN: Code duplicated, block: B:135:0x0380 A[Catch: Exception -> 0x000a, TryCatch #0 {Exception -> 0x000a, blocks: (B:6:0x0016, B:8:0x0029, B:10:0x002f, B:12:0x0040, B:13:0x004b, B:14:0x0050, B:16:0x0059, B:18:0x005f, B:20:0x0065, B:22:0x0073, B:23:0x007a, B:160:0x0413, B:161:0x041b, B:25:0x00a8, B:27:0x00ae, B:29:0x00b4, B:31:0x00bf, B:32:0x00c7, B:34:0x00cd, B:36:0x00d9, B:37:0x00e1, B:39:0x00e7, B:41:0x00f4, B:42:0x00f8, B:44:0x00fe, B:47:0x0106, B:49:0x0131, B:50:0x0135, B:55:0x0155, B:57:0x015c, B:35:0x00d7, B:58:0x0167, B:60:0x016d, B:62:0x0173, B:63:0x0182, B:65:0x0188, B:67:0x018e, B:69:0x0197, B:72:0x01a4, B:73:0x01ae, B:71:0x019d, B:74:0x01b2, B:76:0x01b8, B:78:0x01be, B:79:0x01e2, B:81:0x01e8, B:83:0x01ee, B:84:0x0241, B:86:0x0247, B:88:0x024d, B:89:0x0253, B:91:0x025c, B:93:0x0262, B:95:0x0268, B:96:0x0295, B:98:0x029e, B:100:0x02a7, B:102:0x02b0, B:104:0x02b8, B:119:0x0305, B:121:0x030b, B:166:0x043c, B:122:0x031d, B:124:0x0326, B:125:0x0338, B:127:0x0340, B:129:0x0361, B:133:0x037c, B:135:0x0380, B:136:0x038b, B:140:0x039b, B:144:0x03b0, B:147:0x03b7, B:151:0x03c6, B:155:0x03d5, B:154:0x03d1, B:150:0x03c2, B:143:0x03a8, B:139:0x0397, B:131:0x0379, B:107:0x02c9, B:109:0x02d1, B:111:0x02de, B:156:0x03ee, B:158:0x03f6, B:167:0x0441, B:169:0x0449, B:164:0x0428), top: B:178:0x0016, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0395  */
    /* JADX WARN: Code duplicated, block: B:139:0x0397 A[Catch: Exception -> 0x000a, TryCatch #0 {Exception -> 0x000a, blocks: (B:6:0x0016, B:8:0x0029, B:10:0x002f, B:12:0x0040, B:13:0x004b, B:14:0x0050, B:16:0x0059, B:18:0x005f, B:20:0x0065, B:22:0x0073, B:23:0x007a, B:160:0x0413, B:161:0x041b, B:25:0x00a8, B:27:0x00ae, B:29:0x00b4, B:31:0x00bf, B:32:0x00c7, B:34:0x00cd, B:36:0x00d9, B:37:0x00e1, B:39:0x00e7, B:41:0x00f4, B:42:0x00f8, B:44:0x00fe, B:47:0x0106, B:49:0x0131, B:50:0x0135, B:55:0x0155, B:57:0x015c, B:35:0x00d7, B:58:0x0167, B:60:0x016d, B:62:0x0173, B:63:0x0182, B:65:0x0188, B:67:0x018e, B:69:0x0197, B:72:0x01a4, B:73:0x01ae, B:71:0x019d, B:74:0x01b2, B:76:0x01b8, B:78:0x01be, B:79:0x01e2, B:81:0x01e8, B:83:0x01ee, B:84:0x0241, B:86:0x0247, B:88:0x024d, B:89:0x0253, B:91:0x025c, B:93:0x0262, B:95:0x0268, B:96:0x0295, B:98:0x029e, B:100:0x02a7, B:102:0x02b0, B:104:0x02b8, B:119:0x0305, B:121:0x030b, B:166:0x043c, B:122:0x031d, B:124:0x0326, B:125:0x0338, B:127:0x0340, B:129:0x0361, B:133:0x037c, B:135:0x0380, B:136:0x038b, B:140:0x039b, B:144:0x03b0, B:147:0x03b7, B:151:0x03c6, B:155:0x03d5, B:154:0x03d1, B:150:0x03c2, B:143:0x03a8, B:139:0x0397, B:131:0x0379, B:107:0x02c9, B:109:0x02d1, B:111:0x02de, B:156:0x03ee, B:158:0x03f6, B:167:0x0441, B:169:0x0449, B:164:0x0428), top: B:178:0x0016, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:143:0x03a8 A[Catch: Exception -> 0x000a, TryCatch #0 {Exception -> 0x000a, blocks: (B:6:0x0016, B:8:0x0029, B:10:0x002f, B:12:0x0040, B:13:0x004b, B:14:0x0050, B:16:0x0059, B:18:0x005f, B:20:0x0065, B:22:0x0073, B:23:0x007a, B:160:0x0413, B:161:0x041b, B:25:0x00a8, B:27:0x00ae, B:29:0x00b4, B:31:0x00bf, B:32:0x00c7, B:34:0x00cd, B:36:0x00d9, B:37:0x00e1, B:39:0x00e7, B:41:0x00f4, B:42:0x00f8, B:44:0x00fe, B:47:0x0106, B:49:0x0131, B:50:0x0135, B:55:0x0155, B:57:0x015c, B:35:0x00d7, B:58:0x0167, B:60:0x016d, B:62:0x0173, B:63:0x0182, B:65:0x0188, B:67:0x018e, B:69:0x0197, B:72:0x01a4, B:73:0x01ae, B:71:0x019d, B:74:0x01b2, B:76:0x01b8, B:78:0x01be, B:79:0x01e2, B:81:0x01e8, B:83:0x01ee, B:84:0x0241, B:86:0x0247, B:88:0x024d, B:89:0x0253, B:91:0x025c, B:93:0x0262, B:95:0x0268, B:96:0x0295, B:98:0x029e, B:100:0x02a7, B:102:0x02b0, B:104:0x02b8, B:119:0x0305, B:121:0x030b, B:166:0x043c, B:122:0x031d, B:124:0x0326, B:125:0x0338, B:127:0x0340, B:129:0x0361, B:133:0x037c, B:135:0x0380, B:136:0x038b, B:140:0x039b, B:144:0x03b0, B:147:0x03b7, B:151:0x03c6, B:155:0x03d5, B:154:0x03d1, B:150:0x03c2, B:143:0x03a8, B:139:0x0397, B:131:0x0379, B:107:0x02c9, B:109:0x02d1, B:111:0x02de, B:156:0x03ee, B:158:0x03f6, B:167:0x0441, B:169:0x0449, B:164:0x0428), top: B:178:0x0016, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:149:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:150:0x03c2 A[Catch: Exception -> 0x000a, TryCatch #0 {Exception -> 0x000a, blocks: (B:6:0x0016, B:8:0x0029, B:10:0x002f, B:12:0x0040, B:13:0x004b, B:14:0x0050, B:16:0x0059, B:18:0x005f, B:20:0x0065, B:22:0x0073, B:23:0x007a, B:160:0x0413, B:161:0x041b, B:25:0x00a8, B:27:0x00ae, B:29:0x00b4, B:31:0x00bf, B:32:0x00c7, B:34:0x00cd, B:36:0x00d9, B:37:0x00e1, B:39:0x00e7, B:41:0x00f4, B:42:0x00f8, B:44:0x00fe, B:47:0x0106, B:49:0x0131, B:50:0x0135, B:55:0x0155, B:57:0x015c, B:35:0x00d7, B:58:0x0167, B:60:0x016d, B:62:0x0173, B:63:0x0182, B:65:0x0188, B:67:0x018e, B:69:0x0197, B:72:0x01a4, B:73:0x01ae, B:71:0x019d, B:74:0x01b2, B:76:0x01b8, B:78:0x01be, B:79:0x01e2, B:81:0x01e8, B:83:0x01ee, B:84:0x0241, B:86:0x0247, B:88:0x024d, B:89:0x0253, B:91:0x025c, B:93:0x0262, B:95:0x0268, B:96:0x0295, B:98:0x029e, B:100:0x02a7, B:102:0x02b0, B:104:0x02b8, B:119:0x0305, B:121:0x030b, B:166:0x043c, B:122:0x031d, B:124:0x0326, B:125:0x0338, B:127:0x0340, B:129:0x0361, B:133:0x037c, B:135:0x0380, B:136:0x038b, B:140:0x039b, B:144:0x03b0, B:147:0x03b7, B:151:0x03c6, B:155:0x03d5, B:154:0x03d1, B:150:0x03c2, B:143:0x03a8, B:139:0x0397, B:131:0x0379, B:107:0x02c9, B:109:0x02d1, B:111:0x02de, B:156:0x03ee, B:158:0x03f6, B:167:0x0441, B:169:0x0449, B:164:0x0428), top: B:178:0x0016, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:154:0x03d1 A[Catch: Exception -> 0x000a, TryCatch #0 {Exception -> 0x000a, blocks: (B:6:0x0016, B:8:0x0029, B:10:0x002f, B:12:0x0040, B:13:0x004b, B:14:0x0050, B:16:0x0059, B:18:0x005f, B:20:0x0065, B:22:0x0073, B:23:0x007a, B:160:0x0413, B:161:0x041b, B:25:0x00a8, B:27:0x00ae, B:29:0x00b4, B:31:0x00bf, B:32:0x00c7, B:34:0x00cd, B:36:0x00d9, B:37:0x00e1, B:39:0x00e7, B:41:0x00f4, B:42:0x00f8, B:44:0x00fe, B:47:0x0106, B:49:0x0131, B:50:0x0135, B:55:0x0155, B:57:0x015c, B:35:0x00d7, B:58:0x0167, B:60:0x016d, B:62:0x0173, B:63:0x0182, B:65:0x0188, B:67:0x018e, B:69:0x0197, B:72:0x01a4, B:73:0x01ae, B:71:0x019d, B:74:0x01b2, B:76:0x01b8, B:78:0x01be, B:79:0x01e2, B:81:0x01e8, B:83:0x01ee, B:84:0x0241, B:86:0x0247, B:88:0x024d, B:89:0x0253, B:91:0x025c, B:93:0x0262, B:95:0x0268, B:96:0x0295, B:98:0x029e, B:100:0x02a7, B:102:0x02b0, B:104:0x02b8, B:119:0x0305, B:121:0x030b, B:166:0x043c, B:122:0x031d, B:124:0x0326, B:125:0x0338, B:127:0x0340, B:129:0x0361, B:133:0x037c, B:135:0x0380, B:136:0x038b, B:140:0x039b, B:144:0x03b0, B:147:0x03b7, B:151:0x03c6, B:155:0x03d5, B:154:0x03d1, B:150:0x03c2, B:143:0x03a8, B:139:0x0397, B:131:0x0379, B:107:0x02c9, B:109:0x02d1, B:111:0x02de, B:156:0x03ee, B:158:0x03f6, B:167:0x0441, B:169:0x0449, B:164:0x0428), top: B:178:0x0016, inners: #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:182:0x0428 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static final C4853Mck A00(String str, List list) {
        Object obj;
        Object c3984M7h;
        ArrayList arrayListA02;
        M7W m7w;
        C3981M7e c3981M7eA00;
        String str2;
        L76 l76;
        String strOptString;
        MG9 mg9;
        Enum enumA01;
        String strOptString2;
        String strOptString3;
        Object obj2;
        String strA03 = str;
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LMN lmn = (LMN) it.next();
            try {
                String strA0F = lmn.A0F("key");
                LMO lmoA0H = lmn.A0H();
                if (lmoA0H.A0I() != null) {
                    C1877LJe c1877LJeA0I = lmoA0H.A0I();
                    if (c1877LJeA0I != null && ((MFJ) c1877LJeA0I.A0C("value_type", MFJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)).ordinal() == 1) {
                        Integer num = 0Rv.A00;
                        M7V m7v = new M7V();
                        m7v.A00 = num;
                        m7v.A01 = strA0F;
                        obj = m7v;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c3984M7h = obj;
                        arrayListA0z.add(c3984M7h);
                    }
                } else if (4HW.A01(lmoA0H) == 231272452) {
                    JSONObject jSONObject = lmoA0H.A00;
                    if (4HW.A01(lmoA0H) == 231272452) {
                        String strA16 = 4HW.A16(jSONObject, "entity");
                        String strA17 = 4HW.A16(jSONObject, "prompt");
                        String strA18 = 4HW.A16(jSONObject, "prompt_id");
                        C3979M7c c3979M7c = new C3979M7c();
                        c3979M7c.A00 = strA16;
                        c3979M7c.A02 = strA17;
                        c3979M7c.A03 = strA18;
                        c3979M7c.A01 = strA0F;
                        obj2 = c3979M7c;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c3984M7h = obj2;
                        arrayListA0z.add(c3984M7h);
                    }
                } else if (lmoA0H.A0L() != null) {
                    LML lmlA0L = lmoA0H.A0L();
                    if (lmlA0L != null) {
                        Uri uriA00 = MT6.A00(lmlA0L.A0H());
                        LMP lmpA0H = lmlA0L.A0H();
                        c3984M7h = new C3984M7h(MT2.A00(uriA00, lmlA0L.A0H(), 4HW.A1Z("baseline_from_bottom", lmlA0L.A00) ? Double.valueOf(lmlA0L.A03("baseline_from_bottom")) : null, lmlA0L.A0F("latex_expression"), lmpA0H != null ? lmpA0H.A0E("mime_type") : null, lmlA0L.A0E("content_hash"), lmlA0L.A03("font_height"), lmlA0L.A03("padding")), strA0F);
                        arrayListA0z.add(c3984M7h);
                    }
                } else if (lmoA0H.A0N() != null) {
                    LLD lldA0N = lmoA0H.A0N();
                    if (lldA0N != null) {
                        ImmutableList immutableListA09 = lldA0N.A09("sources", LLC.class);
                        if (immutableListA09 != null) {
                            arrayListA02 = 39B.A02(immutableListA09);
                            Iterator it2 = immutableListA09.iterator();
                            while (it2.hasNext()) {
                                LMQ.A02((LLC) it2.next(), arrayListA02);
                            }
                        } else {
                            arrayListA02 = QJa.A00;
                        }
                        ArrayList arrayListA0z2 = 001.A0z();
                        for (Object obj3 : arrayListA02) {
                            if (((C4831McN) obj3).A01 != 0Rv.A1P) {
                                arrayListA0z2.add(obj3);
                            }
                        }
                        if (arrayListA02.isEmpty() || !arrayListA0z2.isEmpty()) {
                            int iOptInt = lldA0N.A00.optInt("reference_id");
                            String strA0F2 = lldA0N.A0F("reference_title");
                            String strA0F3 = lldA0N.A0F("reference_url");
                            String strA0E = lldA0N.A0E("reference_display_name");
                            LLB llb = (LLB) lldA0N.A05(LLB.class, "reference_favicon");
                            C5152Mhr c5152MhrA01 = AbstractC4948MeI.A01(llb != null ? LMP.A02(llb) : null, null);
                            C4444MPt c4444MPt = new C4444MPt();
                            c4444MPt.A00 = iOptInt;
                            c4444MPt.A02 = strA0F2;
                            c4444MPt.A03 = strA0F3;
                            c4444MPt.A01 = strA0E;
                            c4444MPt.A05 = c5152MhrA01;
                            c4444MPt.A04 = arrayListA0z2;
                            c4444MPt.A06 = !(arrayListA0z2.size() > 1);
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            M7U m7u = new M7U();
                            m7u.A00 = c4444MPt;
                            m7u.A01 = strA0F;
                            obj = m7u;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c3984M7h = obj;
                            arrayListA0z.add(c3984M7h);
                        }
                    }
                } else if (lmoA0H.A0P() != null) {
                    LM2 lm2A0P = lmoA0H.A0P();
                    if (lm2A0P != null) {
                        MOW mowA00 = MT5.A00(lm2A0P);
                        M7Y m7y = new M7Y();
                        m7y.A00 = mowA00;
                        m7y.A01 = strA0F;
                        obj = m7y;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c3984M7h = obj;
                        arrayListA0z.add(c3984M7h);
                    }
                } else if (lmoA0H.A0J() != null) {
                    C1887LJo c1887LJoA0J = lmoA0H.A0J();
                    if (c1887LJoA0J != null) {
                        String strA0E2 = c1887LJoA0J.A0E("android_deeplink_url");
                        if (strA0E2 == null || strA0E2.length() == 0) {
                            strA0E2 = c1887LJoA0J.A0F("deeplink_url");
                        }
                        csz.A0n(strA0E2);
                        M7W m7w2 = new M7W();
                        m7w2.A00 = strA0E2;
                        m7w = m7w2;
                        m7w.A01 = strA0F;
                        obj2 = m7w;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c3984M7h = obj2;
                        arrayListA0z.add(c3984M7h);
                    }
                } else if (lmoA0H.A0K() != null) {
                    LKE lkeA0K = lmoA0H.A0K();
                    if (lkeA0K != null) {
                        String strA0F4 = lkeA0K.A0F("display_name");
                        String strA0F5 = lkeA0K.A0F("url");
                        boolean zA0G = lkeA0K.A0G("is_trusted");
                        C3978M7b c3978M7b = new C3978M7b();
                        c3978M7b.A01 = strA0F;
                        c3978M7b.A00 = strA0F4;
                        c3978M7b.A02 = strA0F5;
                        c3978M7b.A03 = zA0G;
                        obj2 = c3978M7b;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c3984M7h = obj2;
                        arrayListA0z.add(c3984M7h);
                    }
                } else if (lmoA0H.A0O() != null) {
                    C1927LLc c1927LLcA0O = lmoA0H.A0O();
                    if (c1927LLcA0O != null) {
                        String strA0F6 = c1927LLcA0O.A0F("entity_id");
                        String strA0F7 = c1927LLcA0O.A0F("entity_name");
                        String strA0E3 = c1927LLcA0O.A0E("entity_full_name");
                        String strA0F8 = c1927LLcA0O.A0F("entity_picture_url");
                        String strA0F9 = c1927LLcA0O.A0F("entity_url");
                        String string = ((EnumC4188MFg) c1927LLcA0O.A0C("entity_type", EnumC4188MFg.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)).toString();
                        boolean zA0G2 = c1927LLcA0O.A0G("is_verified");
                        csz.A0i(string);
                        C3982M7f c3982M7f = new C3982M7f();
                        c3982M7f.A01 = strA0F6;
                        c3982M7f.A02 = strA0F7;
                        c3982M7f.A00 = strA0E3;
                        c3982M7f.A03 = strA0F8;
                        c3982M7f.A05 = strA0F9;
                        c3982M7f.A04 = string;
                        c3982M7f.A07 = zA0G2;
                        c3982M7f.A06 = strA0F;
                        obj2 = c3982M7f;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c3984M7h = obj2;
                        arrayListA0z.add(c3984M7h);
                    }
                } else if (lmoA0H.A0H() != null) {
                    LJK ljkA0H = lmoA0H.A0H();
                    if (ljkA0H != null && (c3981M7eA00 = MT4.A00(ljkA0H, strA0F)) != null) {
                        c3984M7h = c3981M7eA00;
                        arrayListA0z.add(c3984M7h);
                    }
                } else if (4HW.A01(lmoA0H) == 783855542) {
                    JSONObject jSONObject2 = lmoA0H.A00;
                    if (4HW.A01(lmoA0H) == 783855542) {
                        String strA19 = 4HW.A16(jSONObject2, "text");
                        String strA110 = 4HW.A16(jSONObject2, "prompt");
                        C3977M7a c3977M7a = new C3977M7a();
                        c3977M7a.A02 = strA19;
                        c3977M7a.A01 = strA110;
                        c3977M7a.A00 = strA0F;
                        obj = c3977M7a;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c3984M7h = obj;
                        arrayListA0z.add(c3984M7h);
                    }
                } else if (lmoA0H.A0M() != null) {
                    C1915LKq c1915LKqA0M = lmoA0H.A0M();
                    if (c1915LKqA0M != null) {
                        String strA0F10 = c1915LKqA0M.A0F("place_id");
                        String strA0F11 = c1915LKqA0M.A0F("name");
                        String strA0E4 = c1915LKqA0M.A0E("image_url");
                        String strA0E5 = c1915LKqA0M.A0E("motivation");
                        C3980M7d c3980M7d = new C3980M7d();
                        c3980M7d.A04 = strA0F10;
                        c3980M7d.A03 = strA0F11;
                        c3980M7d.A00 = strA0E4;
                        c3980M7d.A02 = strA0E5;
                        c3980M7d.A01 = strA0F;
                        obj2 = c3980M7d;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c3984M7h = obj2;
                        arrayListA0z.add(c3984M7h);
                    }
                } else if (4HW.A01(lmoA0H) == -118355624) {
                    JSONObject jSONObject3 = lmoA0H.A00;
                    if (4HW.A01(lmoA0H) == -118355624) {
                        String strA111 = 4HW.A16(jSONObject3, "event_id");
                        if (!QJX.A19(strA111)) {
                            String strA0o = 0SF.A0o("https://www.facebook.com/events/", strA111, "/");
                            csz.A0n(strA0o);
                            M7W m7w3 = new M7W();
                            m7w3.A00 = strA0o;
                            m7w = m7w3;
                            m7w.A01 = strA0F;
                            obj2 = m7w;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c3984M7h = obj2;
                            arrayListA0z.add(c3984M7h);
                        }
                    }
                } else if (4HW.A01(lmoA0H) == 2135161709) {
                    JSONObject jSONObject4 = lmoA0H.A00;
                    if (4HW.A01(lmoA0H) == 2135161709) {
                        String strA112 = 4HW.A16(jSONObject4, "product_id");
                        String strA113 = 4HW.A16(jSONObject4, "title");
                        String strA114 = 4HW.A16(jSONObject4, "product_url");
                        JSONObject jSONObjectOptJSONObject = jSONObject4.optJSONObject("image_url");
                        if (jSONObjectOptJSONObject != null) {
                            try {
                                l76 = (L76) C1918LKt.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                                L76.A02 = e;
                                l76 = null;
                            }
                            C1918LKt c1918LKt = (C1918LKt) l76;
                            String strA0E6 = c1918LKt != null ? LMP.A02(c1918LKt).A0E("url") : null;
                            if (jSONObject4.isNull("price")) {
                                strOptString = null;
                            } else {
                                strOptString = jSONObject4.optString("price");
                            }
                            mg9 = MG9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                            if (jSONObject4.isNull("source_type")) {
                                enumA01 = null;
                            } else {
                                enumA01 = EnumHelper.A01(jSONObject4.optString("source_type"), mg9);
                            }
                            boolean z = ((MG9) enumA01) == MG9.MARKETPLACE;
                            if (jSONObject4.isNull("catalog_id")) {
                                strOptString2 = null;
                            } else {
                                strOptString2 = jSONObject4.optString("catalog_id");
                            }
                            if (jSONObject4.isNull("checkout_eligibility_type")) {
                                strOptString3 = null;
                            } else {
                                strOptString3 = jSONObject4.optString("checkout_eligibility_type");
                            }
                            C3983M7g c3983M7g = new C3983M7g();
                            c3983M7g.A05 = strA112;
                            c3983M7g.A07 = strA113;
                            c3983M7g.A06 = strA114;
                            c3983M7g.A02 = strA0E6;
                            c3983M7g.A04 = strOptString;
                            c3983M7g.A08 = z;
                            c3983M7g.A03 = strA0F;
                            c3983M7g.A00 = strOptString2;
                            c3983M7g.A01 = strOptString3;
                            obj = c3983M7g;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c3984M7h = obj;
                            arrayListA0z.add(c3984M7h);
                        }
                        l76 = null;
                        C1918LKt c1918LKt2 = (C1918LKt) l76;
                        if (c1918LKt2 != null) {
                        }
                        if (jSONObject4.isNull("price")) {
                            strOptString = null;
                        } else {
                            strOptString = jSONObject4.optString("price");
                        }
                        mg9 = MG9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                        if (jSONObject4.isNull("source_type")) {
                            enumA01 = null;
                        } else {
                            enumA01 = EnumHelper.A01(jSONObject4.optString("source_type"), mg9);
                        }
                        if (((MG9) enumA01) == MG9.MARKETPLACE) {
                        }
                        if (jSONObject4.isNull("catalog_id")) {
                            strOptString2 = null;
                        } else {
                            strOptString2 = jSONObject4.optString("catalog_id");
                        }
                        if (jSONObject4.isNull("checkout_eligibility_type")) {
                            strOptString3 = null;
                        } else {
                            strOptString3 = jSONObject4.optString("checkout_eligibility_type");
                        }
                        C3983M7g c3983M7g2 = new C3983M7g();
                        c3983M7g2.A05 = strA112;
                        c3983M7g2.A07 = strA113;
                        c3983M7g2.A06 = strA114;
                        c3983M7g2.A02 = strA0E6;
                        c3983M7g2.A04 = strOptString;
                        c3983M7g2.A08 = z;
                        c3983M7g2.A03 = strA0F;
                        c3983M7g2.A00 = strOptString2;
                        c3983M7g2.A01 = strOptString3;
                        obj = c3983M7g2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c3984M7h = obj;
                        arrayListA0z.add(c3984M7h);
                    }
                } else if (4HW.A01(lmoA0H) == 1472757746) {
                    JSONObject jSONObject5 = lmoA0H.A00;
                    if (4HW.A01(lmoA0H) == 1472757746) {
                        String strA115 = 4HW.A16(jSONObject5, "widget_type");
                        int iHashCode = strA115.hashCode();
                        if (iHashCode != -1846407326) {
                            if (iHashCode == -1749065999) {
                                str2 = "VowelCanvasUI";
                            } else if (iHashCode == 1259896018) {
                                str2 = "vowel_canvas";
                            } else {
                                try {
                                    csz.A0a(jSONObject5.optString("widget_type"));
                                    csz.A0a(jSONObject5.optString("data"));
                                } catch (Throwable th) {
                                    04M.A00(th);
                                }
                            }
                            if (strA115.equals(str2)) {
                                String strA116 = 4HW.A16(jSONObject5, "data");
                                M7Z m7z = new M7Z();
                                m7z.A01 = strA116;
                                m7z.A00 = strA0F;
                                obj = m7z;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c3984M7h = obj;
                                arrayListA0z.add(c3984M7h);
                            } else {
                                csz.A0a(jSONObject5.optString("widget_type"));
                                csz.A0a(jSONObject5.optString("data"));
                            }
                        } else if (strA115.equals("mks_endless_scroll")) {
                            String strA117 = 4HW.A16(jSONObject5, "data");
                            M7X m7x = new M7X();
                            m7x.A01 = strA117;
                            m7x.A00 = strA0F;
                            obj = m7x;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c3984M7h = obj;
                            arrayListA0z.add(c3984M7h);
                        } else {
                            csz.A0a(jSONObject5.optString("widget_type"));
                            csz.A0a(jSONObject5.optString("data"));
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        if (C5285MlC.A02.A09(strA03)) {
            strA03 = C5285MlC.A01.A03(strA03, "$2");
        }
        return new C4853Mck(QJX.A0x(strA03.toString(), new char[]{' '}), arrayListA0z);
    }

    public final N6B A01(C1873LJa c1873LJa) {
        ArrayList arrayListA02;
        ImmutableList immutableListA09 = c1873LJa.A09("inline_entities", LJZ.class);
        if (immutableListA09 != null) {
            arrayListA02 = 39B.A02(immutableListA09);
            Iterator it = immutableListA09.iterator();
            while (it.hasNext()) {
                arrayListA02.add(new LMN(4HW.A1F(it)));
            }
        } else {
            arrayListA02 = QJa.A00;
        }
        return new N6B(A00(c1873LJa.A0F("text"), arrayListA02), null, null, null, null, null, null, false);
    }

    public final N6B A02(LKT lkt) {
        ArrayList arrayListA02;
        String strA0F;
        String strA0E;
        String strA0E2;
        String strA0E3;
        Enum enumA0D;
        Integer numA0n;
        ImmutableList immutableListA09 = lkt.A09("inline_entities", LKS.class);
        if (immutableListA09 != null) {
            arrayListA02 = 39B.A02(immutableListA09);
            Iterator it = immutableListA09.iterator();
            while (it.hasNext()) {
                arrayListA02.add(new LMN(4HW.A1F(it)));
            }
        } else {
            arrayListA02 = QJa.A00;
        }
        L76 l76A05 = lkt.A05(LKR.class, "html_artifact_sandbox");
        C1878LJf c1878LJf = l76A05 != null ? new C1878LJf(l76A05.A00) : null;
        String strA0F2 = lkt.A0F("text");
        String strA0E4 = null;
        if (c1878LJf != null) {
            strA0F = c1878LJf.A0F("url");
            strA0E = c1878LJf.A0E("uuid");
            strA0E2 = c1878LJf.A0E("thumbnail_url");
            strA0E3 = c1878LJf.A0E("xma_thumbnail_url");
            enumA0D = c1878LJf.A0D("clippy_artifact_type", MG4.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        } else {
            strA0F = null;
            strA0E = null;
            strA0E2 = null;
            strA0E3 = null;
            enumA0D = null;
        }
        boolean zA1W = 001.A1W(enumA0D, MG4.MINI_APP);
        if (c1878LJf != null) {
            numA0n = 4HW.A0n("blob_version", c1878LJf.A00);
            strA0E4 = c1878LJf.A0E("title");
        } else {
            numA0n = null;
        }
        return new N6B(A00(strA0F2, arrayListA02), numA0n, strA0F, strA0E, strA0E2, strA0E3, strA0E4, zA1W);
    }

    public final C4853Mck A03(C1948LLx c1948LLx) {
        ArrayList arrayListA02;
        csz.A0n(c1948LLx);
        String strA0F = c1948LLx.A0F("text");
        ImmutableList immutableListA09 = c1948LLx.A09("inline_entities", C1947LLw.class);
        if (immutableListA09 != null) {
            arrayListA02 = 39B.A02(immutableListA09);
            Iterator it = immutableListA09.iterator();
            while (it.hasNext()) {
                arrayListA02.add(new LMN(4HW.A1F(it)));
            }
        } else {
            arrayListA02 = QJa.A00;
        }
        return A00(strA0F, arrayListA02);
    }
}
