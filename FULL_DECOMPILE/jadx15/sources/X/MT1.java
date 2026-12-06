package X;

import com.google.common.collect.ImmutableList;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MT1 {
    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bb  */
    public static final N6F A00(LK9 lk9) {
        Integer num;
        boolean z;
        ArrayList arrayListA02;
        ArrayList arrayListA03;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        ImmutableList immutableListOf;
        Enum enumA0D = lk9.A0D(ANQ.A00(684), MFR.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
        C1916LKr c1916LKr = null;
        if (enumA0D != null) {
            String string = enumA0D.toString();
            if (string.equals("FETCHING")) {
                num = 0Rv.A00;
            } else if (string.equals("FETCHED")) {
                num = 0Rv.A01;
            } else {
                if (!string.equals("FAILED")) {
                    throw 001.A0O(string);
                }
                num = 0Rv.A0C;
            }
        } else {
            num = null;
        }
        if (num != 0Rv.A00) {
            z = num == 0Rv.A0C;
        }
        L76 l76A05 = lk9.A05(LK8.class, "preview_image");
        if (l76A05 != null) {
            LMP lmpA02 = LMP.A02(l76A05);
            C5152Mhr c5152MhrA00 = z ? AbstractC4948MeI.A00(lmpA02) : AbstractC4948MeI.A01(lmpA02, null);
            if (c5152MhrA00 != null) {
                L76 l76A06 = lk9.A05(LK5.class, "dark_mode_preview_image");
                C5152Mhr c5152MhrA01 = l76A06 != null ? AbstractC4948MeI.A00(LMP.A02(l76A06)) : null;
                L76 l76A07 = lk9.A05(LK4.class, "dark_mode_full_image");
                C5152Mhr c5152MhrA02 = l76A07 != null ? AbstractC4948MeI.A00(LMP.A02(l76A07)) : null;
                L76 l76A08 = lk9.A05(CFa.class, 4HV.A00(647));
                if (l76A08 != null) {
                    LMP lmpA03 = LMP.A02(l76A08);
                    C5152Mhr c5152MhrA03 = z ? AbstractC4948MeI.A00(lmpA03) : AbstractC4948MeI.A01(lmpA03, null);
                    if (c5152MhrA03 != null) {
                        L76 l76A09 = lk9.A05(CFb.class, "source");
                        C4831McN c4831McNA00 = l76A09 != null ? C5068MgO.A00.A00(new LMQ(l76A09.A00)) : null;
                        ImmutableList immutableListA09 = lk9.A09("follow_up_pills", LK6.class);
                        if (immutableListA09 != null) {
                            arrayListA02 = 39B.A02(immutableListA09);
                            Iterator it = immutableListA09.iterator();
                            while (it.hasNext()) {
                                JSONObject jSONObjectA1F = 4HW.A1F(it);
                                String strA16 = 4HW.A16(jSONObjectA1F, "prompt_text");
                                Enum enumA0b = 4HX.A0b(MFO.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "category", jSONObjectA1F);
                                arrayListA02.add(new N67(null, null, strA16, enumA0b != null ? enumA0b.toString() : null, null, null));
                            }
                        } else {
                            arrayListA02 = null;
                        }
                        String strA00 = Yor.A00(451);
                        L76 l76A010 = lk9.A05(LK7.class, strA00);
                        if (l76A010 == null || (jSONObjectOptJSONObject2 = l76A010.A00.optJSONObject("conversation_starter")) == null) {
                            arrayListA03 = null;
                        } else {
                            try {
                                L76 l76 = (L76) LKV.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject2);
                                if (l76 == null || (jSONArrayOptJSONArray = l76.A00.optJSONArray("conversation_starter_args")) == null) {
                                    arrayListA03 = null;
                                } else {
                                    try {
                                        Constructor constructor = C1886LJn.class.getConstructor(JSONObject.class);
                                        ImmutableList.Builder builderA0q = 7Br.A0q();
                                        int length = jSONArrayOptJSONArray.length();
                                        for (int i = 0; i < length; i++) {
                                            JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                                            if (jSONObjectOptJSONObject3 != null) {
                                                try {
                                                    builderA0q.add(constructor.newInstance(jSONObjectOptJSONObject3));
                                                } catch (InstantiationException | InvocationTargetException unused) {
                                                }
                                            }
                                        }
                                        immutableListOf = builderA0q.build();
                                        if (immutableListOf != null) {
                                            arrayListA03 = 39B.A02(immutableListOf);
                                            Iterator it2 = immutableListOf.iterator();
                                            while (it2.hasNext()) {
                                                JSONObject jSONObjectA1F2 = 4HW.A1F(it2);
                                                String strA17 = 4HW.A16(jSONObjectA1F2, "key");
                                                String strA18 = 4HW.A16(jSONObjectA1F2, "value");
                                                C4389MNq c4389MNq = new C4389MNq();
                                                c4389MNq.A00 = strA17;
                                                c4389MNq.A01 = strA18;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                arrayListA03.add(c4389MNq);
                                            }
                                        } else {
                                            arrayListA03 = null;
                                        }
                                    } catch (IllegalAccessException | NoSuchMethodException unused2) {
                                        immutableListOf = ImmutableList.of();
                                    }
                                }
                            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                                L76.A02 = e;
                            }
                        }
                        String strA0E = lk9.A0E("content_hash");
                        L76 l76A011 = lk9.A05(LK7.class, strA00);
                        if (l76A011 != null && (jSONObjectOptJSONObject = l76A011.A00.optJSONObject("portrait_studio")) != null) {
                            try {
                                L76 l77 = (L76) LKW.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                                if (l77 != null) {
                                    c1916LKr = new C1916LKr(l77.A00);
                                }
                            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
                                L76.A02 = e2;
                            }
                        }
                        return new N6F((MFS) lk9.A0D(Nc0.A00(187), MFS.UNSET_OR_UNRECOGNIZED_ENUM_VALUE), c1916LKr, num, strA0E, arrayListA02, arrayListA03, c5152MhrA00, c5152MhrA03, c5152MhrA01, c5152MhrA02, c4831McNA00);
                    }
                }
            }
        }
        return null;
    }
}
