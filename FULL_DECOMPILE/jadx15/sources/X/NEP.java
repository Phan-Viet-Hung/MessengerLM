package X;

import android.content.Context;
import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NEP implements NTJ, DY2 {
    /* JADX WARN: Code duplicated, block: B:123:0x03d4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v11, types: [X.M7Y, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12, types: [X.M7W, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v13, types: [X.M7d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v15, types: [X.M7f, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v16, types: [X.M7e] */
    /* JADX WARN: Type inference failed for: r9v17, types: [X.M7c, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v19, types: [X.M7b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7, types: [X.M7h] */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        ArrayList arrayListA02;
        ImmutableList immutableListOf;
        QJa qJaA0z;
        ?? c3984M7h;
        ArrayList arrayListA03;
        LKE lkeA0K;
        csz.A0q(c5146Mhl, 0);
        AbstractC4550MUb abstractC4550MUb = c5146Mhl.A04;
        if (!(abstractC4550MUb instanceof NQE) || (lm3 = ((NQE) abstractC4550MUb).A00) == null || 4HW.A01(lm3) != -160222681) {
            return null;
        }
        LMK lmk = new LMK(lm3.A00);
        ImmutableList immutableListA0A = lmk.A0A("rows", LMJ.class);
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = immutableListA0A.iterator();
        while (it.hasNext()) {
            LM0 lm0 = new LM0(4HW.A1F(it));
            ImmutableList immutableListA09 = lm0.A09("markdown_cells", C1950LLz.class);
            if (immutableListA09 != null) {
                arrayListA02 = 39B.A02(immutableListA09);
                Iterator it2 = immutableListA09.iterator();
                while (it2.hasNext()) {
                    JSONObject jSONObjectA1F = 4HW.A1F(it2);
                    JSONArray jSONArrayOptJSONArray = jSONObjectA1F.optJSONArray("inline_entities");
                    if (jSONArrayOptJSONArray != null) {
                        try {
                            Constructor constructor = C1949LLy.class.getConstructor(JSONObject.class);
                            ImmutableList.Builder builderA0q = 7Br.A0q();
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null) {
                                    try {
                                        builderA0q.add(constructor.newInstance(jSONObjectOptJSONObject));
                                    } catch (InstantiationException | InvocationTargetException unused) {
                                    }
                                }
                            }
                            immutableListOf = builderA0q.build();
                            if (immutableListOf != null) {
                                qJaA0z = 001.A0z();
                                Iterator it3 = immutableListOf.iterator();
                                while (it3.hasNext()) {
                                    LMN lmn = new LMN(4HW.A1F(it3));
                                    String strA0F = lmn.A0F("key");
                                    if (lmn.A0H().A0I() != null) {
                                        C1877LJe c1877LJeA0I = lmn.A0H().A0I();
                                        if (c1877LJeA0I != null && ((MFJ) c1877LJeA0I.A0C("value_type", MFJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)).ordinal() == 1) {
                                            Integer num = 0Rv.A00;
                                            M7V m7v = new M7V();
                                            m7v.A00 = num;
                                            m7v.A01 = strA0F;
                                            c3984M7h = m7v;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            qJaA0z.add(c3984M7h);
                                        }
                                    } else if (lmn.A0H().A0L() != null) {
                                        LML lmlA0L = lmn.A0H().A0L();
                                        if (lmlA0L != null) {
                                            Uri uriA00 = MT6.A00(lmlA0L.A0H());
                                            LMP lmpA0H = lmlA0L.A0H();
                                            c3984M7h = new C3984M7h(MT2.A00(uriA00, lmlA0L.A0H(), 4HW.A1Z("baseline_from_bottom", lmlA0L.A00) ? Double.valueOf(lmlA0L.A03("baseline_from_bottom")) : null, lmlA0L.A0F("latex_expression"), lmpA0H != null ? lmpA0H.A0E("mime_type") : null, lmlA0L.A0E("content_hash"), lmlA0L.A03("font_height"), lmlA0L.A03("padding")), strA0F);
                                            qJaA0z.add(c3984M7h);
                                        }
                                    } else if (lmn.A0H().A0N() != null) {
                                        LLD lldA0N = lmn.A0H().A0N();
                                        if (lldA0N != null) {
                                            ImmutableList immutableListA010 = lldA0N.A09("sources", LLC.class);
                                            if (immutableListA010 != null) {
                                                arrayListA03 = 39B.A02(immutableListA010);
                                                Iterator it4 = immutableListA010.iterator();
                                                while (it4.hasNext()) {
                                                    LMQ.A02((L76) it4.next(), arrayListA03);
                                                }
                                            } else {
                                                arrayListA03 = QJa.A00;
                                            }
                                            ArrayList arrayListA0z2 = 001.A0z();
                                            for (Object obj : arrayListA03) {
                                                if (((C4831McN) obj).A01 != 0Rv.A1P) {
                                                    arrayListA0z2.add(obj);
                                                }
                                            }
                                            if (arrayListA03.isEmpty() || !arrayListA0z2.isEmpty()) {
                                                int iOptInt = lldA0N.A00.optInt("reference_id");
                                                String strA0F2 = lldA0N.A0F("reference_title");
                                                String strA0F3 = lldA0N.A0F("reference_url");
                                                String strA0E = lldA0N.A0E("reference_display_name");
                                                C5152Mhr c5152MhrA01 = AbstractC4948MeI.A01(L76.A00(lldA0N, LLB.class, "reference_favicon"), null);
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
                                                c3984M7h = m7u;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                qJaA0z.add(c3984M7h);
                                            }
                                        }
                                    } else if (lmn.A0H().A0P() != null) {
                                        LM2 lm2A0P = lmn.A0H().A0P();
                                        if (lm2A0P != null) {
                                            MOW mowA00 = MT5.A00(lm2A0P);
                                            c3984M7h = new M7Y();
                                            c3984M7h.A00 = mowA00;
                                            c3984M7h.A01 = strA0F;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            qJaA0z.add(c3984M7h);
                                        }
                                    } else if (lmn.A0H().A0J() != null) {
                                        C1887LJo c1887LJoA0J = lmn.A0H().A0J();
                                        if (c1887LJoA0J != null) {
                                            String strA0E2 = c1887LJoA0J.A0E("android_deeplink_url");
                                            if (strA0E2 == null || strA0E2.length() == 0) {
                                                strA0E2 = c1887LJoA0J.A0F("deeplink_url");
                                            }
                                            String strA0F4 = lmn.A0F("key");
                                            csz.A0n(strA0E2);
                                            c3984M7h = new M7W();
                                            c3984M7h.A00 = strA0E2;
                                            c3984M7h.A01 = strA0F4;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            qJaA0z.add(c3984M7h);
                                        }
                                    } else if (lmn.A0H().A0M() != null) {
                                        C1915LKq c1915LKqA0M = lmn.A0H().A0M();
                                        if (c1915LKqA0M != null) {
                                            String strA0F5 = c1915LKqA0M.A0F("place_id");
                                            String strA0F6 = c1915LKqA0M.A0F("name");
                                            String strA0E3 = c1915LKqA0M.A0E("image_url");
                                            String strA0E4 = c1915LKqA0M.A0E("motivation");
                                            String strA0F7 = lmn.A0F("key");
                                            c3984M7h = new C3980M7d();
                                            c3984M7h.A04 = strA0F5;
                                            c3984M7h.A03 = strA0F6;
                                            c3984M7h.A00 = strA0E3;
                                            c3984M7h.A02 = strA0E4;
                                            c3984M7h.A01 = strA0F7;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            qJaA0z.add(c3984M7h);
                                        }
                                    } else if (lmn.A0H().A0O() != null) {
                                        C1927LLc c1927LLcA0O = lmn.A0H().A0O();
                                        if (c1927LLcA0O != null) {
                                            String strA0F8 = c1927LLcA0O.A0F("entity_id");
                                            String strA0F9 = c1927LLcA0O.A0F("entity_name");
                                            String strA0E5 = c1927LLcA0O.A0E("entity_full_name");
                                            String strA0F10 = c1927LLcA0O.A0F("entity_picture_url");
                                            String strA0F11 = c1927LLcA0O.A0F("entity_url");
                                            String string = c1927LLcA0O.A0C("entity_type", EnumC4188MFg.UNSET_OR_UNRECOGNIZED_ENUM_VALUE).toString();
                                            boolean zA0G = c1927LLcA0O.A0G("is_verified");
                                            String strA0F12 = lmn.A0F("key");
                                            csz.A0i(string);
                                            c3984M7h = new C3982M7f();
                                            c3984M7h.A01 = strA0F8;
                                            c3984M7h.A02 = strA0F9;
                                            c3984M7h.A00 = strA0E5;
                                            c3984M7h.A03 = strA0F10;
                                            c3984M7h.A05 = strA0F11;
                                            c3984M7h.A04 = string;
                                            c3984M7h.A07 = zA0G;
                                            c3984M7h.A06 = strA0F12;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            qJaA0z.add(c3984M7h);
                                        }
                                    } else if (lmn.A0H().A0H() != null) {
                                        LJK ljkA0H = lmn.A0H().A0H();
                                        if (ljkA0H != null && (c3984M7h = MT4.A00(ljkA0H, strA0F)) != 0) {
                                            qJaA0z.add(c3984M7h);
                                        }
                                    } else {
                                        boolean z = 4HW.A01(lmn.A0H()) == 231272452;
                                        LMO lmoA0H = lmn.A0H();
                                        if (z) {
                                            if (4HW.A01(lmoA0H) == 231272452) {
                                                JSONObject jSONObject = lmoA0H.A00;
                                                String strA16 = 4HW.A16(jSONObject, "entity");
                                                String strA17 = 4HW.A16(jSONObject, "prompt");
                                                String strA18 = 4HW.A16(jSONObject, "prompt_id");
                                                String strA0F13 = lmn.A0F("key");
                                                c3984M7h = new C3979M7c();
                                                c3984M7h.A00 = strA16;
                                                c3984M7h.A02 = strA17;
                                                c3984M7h.A03 = strA18;
                                                c3984M7h.A01 = strA0F13;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                qJaA0z.add(c3984M7h);
                                            }
                                        } else if (lmoA0H.A0K() != null && (lkeA0K = lmn.A0H().A0K()) != null) {
                                            String strA0F14 = lmn.A0F("key");
                                            String strA0F15 = lkeA0K.A0F("display_name");
                                            String strA0F16 = lkeA0K.A0F("url");
                                            boolean zA0G2 = lkeA0K.A0G("is_trusted");
                                            c3984M7h = new C3978M7b();
                                            c3984M7h.A01 = strA0F14;
                                            c3984M7h.A00 = strA0F15;
                                            c3984M7h.A02 = strA0F16;
                                            c3984M7h.A03 = zA0G2;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            qJaA0z.add(c3984M7h);
                                        }
                                    }
                                }
                            } else {
                                qJaA0z = QJa.A00;
                            }
                        } catch (IllegalAccessException | NoSuchMethodException unused2) {
                            immutableListOf = ImmutableList.of();
                        }
                    } else {
                        qJaA0z = QJa.A00;
                    }
                    arrayListA02.add(new N6B(new C4853Mck(4HW.A16(jSONObjectA1F, "text"), qJaA0z), null, null, null, null, null, null, false));
                }
            } else {
                arrayListA02 = null;
            }
            boolean zA0G3 = lm0.A0G("is_header");
            ImmutableList immutableListA08 = lm0.A08("cells");
            if (immutableListA08 == null) {
                immutableListA08 = ImmutableList.of();
            }
            arrayListA0z.add(new C4786Mbd(immutableListA08, arrayListA02, zA0G3));
        }
        return C5307Mm5.A02(new N60(arrayListA0z, lmk.A0E("title")));
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        if (interfaceC6732NTa instanceof N60) {
            return Integer.valueOf(((N60) interfaceC6732NTa).A00.size() * 75);
        }
        return null;
    }

    public CharSequence DFf(Context context, CGZ cgz) {
        csz.A0n(cgz);
        if (4HX.A04(cgz) != -160222681) {
            return null;
        }
        return QJb.A15("\n", "", "", new LMK(cgz.A00).A0A("rows", LMJ.class), L82.A01(119));
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N60) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
