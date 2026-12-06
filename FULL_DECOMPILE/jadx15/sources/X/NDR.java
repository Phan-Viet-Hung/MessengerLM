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
public final class NDR implements NTJ {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:10:0x005e  */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        Integer num;
        ImmutableList immutableListOf;
        csz.A0q(c5146Mhl, 0);
        AbstractC4550MUb abstractC4550MUb = c5146Mhl.A04;
        C4386MNn c4386MNn = null;
        if (!(abstractC4550MUb instanceof NQE) || (lm3 = ((NQE) abstractC4550MUb).A00) == null || 4HX.A04(lm3) != -2037259542) {
            return null;
        }
        JSONObject jSONObject = lm3.A00;
        String strA16 = 4HW.A16(jSONObject, "title");
        String strA0n = 4HX.A0n(jSONObject, "subtitle");
        String strA0n2 = 4HX.A0n(jSONObject, "image_url");
        String strA17 = 4HW.A16(jSONObject, "cta_label");
        String strA18 = 4HW.A16(jSONObject, "cta_url");
        String strA0n3 = 4HX.A0n(jSONObject, "original_prompt");
        switch (((EnumC4196MFo) AbstractC1602L6v.A0y(EnumC4196MFo.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "integration_type", jSONObject)).name()) {
            case "GOOGLE_CALENDAR":
                num = 0Rv.A00;
                break;
            case "GOOGLE_HEALTH_CONNECT":
                num = 0Rv.A0C;
                break;
            case "OUTLOOK_MAIL":
                num = 0Rv.A0Y;
                break;
            case "GMAIL":
                num = 0Rv.A0N;
                break;
            case "OUTLOOK_CALENDAR":
                num = 0Rv.A01;
                break;
            default:
                num = 0Rv.A0j;
                break;
        }
        String strName = ((EnumC4197MFp) AbstractC1602L6v.A0y(EnumC4197MFp.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "integration_status", jSONObject)).name();
        Integer num2 = strName.equals("LINKED") ? 0Rv.A01 : strName.equals("INITIATED") ? 0Rv.A00 : 0Rv.A0C;
        String strA0n4 = 4HX.A0n(jSONObject, "integration_id");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("bottomsheet");
        if (jSONObjectOptJSONObject != null) {
            try {
                L76 l76 = (L76) C1863LIq.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                if (l76 != null) {
                    JSONObject jSONObject2 = l76.A00;
                    String strA19 = 4HW.A16(jSONObject2, "title");
                    JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("apps");
                    if (jSONArrayOptJSONArray != null) {
                        try {
                            Constructor constructor = C1862LIp.class.getConstructor(JSONObject.class);
                            ImmutableList.Builder builderA0q = 7Br.A0q();
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject2 != null) {
                                    try {
                                        builderA0q.add(constructor.newInstance(jSONObjectOptJSONObject2));
                                    } catch (InstantiationException | InvocationTargetException unused) {
                                    }
                                }
                            }
                            immutableListOf = builderA0q.build();
                            if (immutableListOf == null) {
                                immutableListOf = ImmutableList.of();
                            }
                        } catch (IllegalAccessException | NoSuchMethodException unused2) {
                            immutableListOf = ImmutableList.of();
                        }
                    } else {
                        immutableListOf = ImmutableList.of();
                    }
                    ArrayList arrayListA02 = 39B.A02(immutableListOf);
                    Iterator it = immutableListOf.iterator();
                    while (it.hasNext()) {
                        JSONObject jSONObjectA1F = 4HW.A1F(it);
                        String strA110 = 4HW.A16(jSONObjectA1F, "image_url");
                        String strA111 = 4HW.A16(jSONObjectA1F, "label");
                        String strA112 = 4HW.A16(jSONObjectA1F, "cta_label");
                        String strA113 = 4HW.A16(jSONObjectA1F, "integration_fbid");
                        String strA0n5 = 4HX.A0n(jSONObjectA1F, "integration_slug");
                        String strA0n6 = 4HX.A0n(jSONObjectA1F, "follow_up_prompt");
                        C4432MPh c4432MPh = new C4432MPh();
                        c4432MPh.A02 = strA110;
                        c4432MPh.A05 = strA111;
                        c4432MPh.A00 = strA112;
                        c4432MPh.A03 = strA113;
                        c4432MPh.A04 = strA0n5;
                        c4432MPh.A01 = strA0n6;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA02.add(c4432MPh);
                    }
                    c4386MNn = new C4386MNn();
                    c4386MNn.A00 = strA19;
                    c4386MNn.A01 = arrayListA02;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                L76.A02 = e;
            }
        }
        N6D n6d = new N6D();
        n6d.A09 = strA16;
        n6d.A08 = strA0n;
        n6d.A05 = strA0n2;
        n6d.A03 = strA17;
        n6d.A04 = strA18;
        n6d.A07 = strA0n3;
        n6d.A02 = num;
        n6d.A01 = num2;
        n6d.A06 = strA0n4;
        n6d.A00 = c4386MNn;
        n6d.A0A = QJa.A00;
        return C5307Mm5.A03(n6d);
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof N6D) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N6D) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
