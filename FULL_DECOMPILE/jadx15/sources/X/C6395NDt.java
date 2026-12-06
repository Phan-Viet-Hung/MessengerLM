package X;

import com.google.common.collect.ImmutableList;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NDt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6395NDt implements NTJ {
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        ImmutableList immutableListOf;
        csz.A0q(c5146Mhl, 0);
        AbstractC4550MUb abstractC4550MUb = c5146Mhl.A04;
        if (!(abstractC4550MUb instanceof NQE) || (lm3 = ((NQE) abstractC4550MUb).A00) == null || 4HX.A04(lm3) != 295117147) {
            return null;
        }
        C1905LKg c1905LKg = new C1905LKg(lm3.A00);
        ImmutableList immutableListA0A = c1905LKg.A0A("signals", C1904LKf.class);
        ArrayList arrayListA02 = 39B.A02(immutableListA0A);
        Iterator it = immutableListA0A.iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectA1F = 4HW.A1F(it);
            String strA00 = 7Bq.A00(574);
            String strA16 = 4HW.A16(jSONObjectA1F, strA00);
            JSONArray jSONArrayOptJSONArray = jSONObjectA1F.optJSONArray("signals");
            if (jSONArrayOptJSONArray != null) {
                try {
                    Constructor constructor = C1906LKh.class.getConstructor(JSONObject.class);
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
                    if (immutableListOf == null) {
                        immutableListOf = ImmutableList.of();
                    }
                } catch (IllegalAccessException | NoSuchMethodException unused2) {
                    immutableListOf = ImmutableList.of();
                }
            } else {
                immutableListOf = ImmutableList.of();
            }
            ArrayList arrayListA03 = 39B.A02(immutableListOf);
            Iterator it2 = immutableListOf.iterator();
            while (it2.hasNext()) {
                JSONObject jSONObjectA1F2 = 4HW.A1F(it2);
                String strA17 = 4HW.A16(jSONObjectA1F2, "value");
                String strA0n = 4HX.A0n(jSONObjectA1F2, "id");
                C4390MNr c4390MNr = new C4390MNr();
                c4390MNr.A01 = strA17;
                c4390MNr.A00 = strA0n;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA03.add(c4390MNr);
            }
            boolean zEqualsIgnoreCase = 4HW.A16(jSONObjectA1F, strA00).equalsIgnoreCase("memory");
            MOT mot = new MOT();
            mot.A00 = strA16;
            mot.A01 = arrayListA03;
            mot.A02 = zEqualsIgnoreCase;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA02.add(mot);
        }
        String strA0E = c1905LKg.A0E("annotation");
        if (strA0E == null) {
            strA0E = "";
        }
        String str = c5146Mhl.A02;
        C6170N5a c6170N5a = new C6170N5a();
        c6170N5a.A00 = strA0E;
        c6170N5a.A03 = arrayListA02;
        c6170N5a.A01 = str;
        c6170N5a.A02 = QJa.A00;
        return C5307Mm5.A03(c6170N5a);
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof C6170N5a) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof C6170N5a) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
