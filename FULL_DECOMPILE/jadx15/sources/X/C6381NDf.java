package X;

import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;

/* JADX INFO: renamed from: X.NDf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6381NDf implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        csz.A0q(c5146Mhl, 0);
        AbstractC4550MUb abstractC4550MUb = c5146Mhl.A04;
        String strA0E = null;
        if ((abstractC4550MUb instanceof NQE) && (lm3 = ((NQE) abstractC4550MUb).A00) != null && 4HX.A04(lm3) == 408350291) {
            JSONObject jSONObject = lm3.A00;
            String strA16 = 4HW.A16(jSONObject, "title");
            String strA17 = 4HW.A16(jSONObject, "url");
            if (strA16.length() != 0 && strA17.length() != 0) {
                String strA0n = 4HX.A0n(jSONObject, Fv2.A00(47));
                Integer numA0n = 4HW.A0n("file_length", jSONObject);
                Integer numA0n2 = 4HW.A0n("page_count", jSONObject);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("preview_image");
                if (jSONObjectOptJSONObject != null) {
                    try {
                        L76 l76 = (L76) C1892LJt.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                        if (l76 != null) {
                            strA0E = LMP.A02(l76).A0E("url");
                        }
                    } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                        L76.A02 = e;
                    }
                }
                return C5307Mm5.A02(new N6I(null, null, numA0n, numA0n2, strA16, strA17, strA0n, strA0E, null, null, null, null, null, null, null, false, false));
            }
        }
        return null;
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0n(interfaceC6732NTa);
        return !(interfaceC6732NTa instanceof N6I) ? null : 200;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N6I) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
