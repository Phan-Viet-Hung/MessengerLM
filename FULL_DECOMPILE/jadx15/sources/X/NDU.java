package X;

import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDU implements NTJ {
    /* JADX WARN: Code duplicated, block: B:18:0x0083  */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        String strA0E;
        csz.A0q(c5146Mhl, 0);
        AbstractC4550MUb abstractC4550MUb = c5146Mhl.A04;
        if (!(abstractC4550MUb instanceof NQE) || (lm3 = ((NQE) abstractC4550MUb).A00) == null || 4HX.A04(lm3) != 506973403) {
            return null;
        }
        ImmutableList immutableListA0A = new LJG(lm3.A00).A0A("rows", LJF.class);
        ArrayList arrayListA02 = 39B.A02(immutableListA0A);
        Iterator it = immutableListA0A.iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectA1F = 4HW.A1F(it);
            String strA16 = 4HW.A16(jSONObjectA1F, "title");
            String strA0n = 4HX.A0n(jSONObjectA1F, "subtitle");
            String strA17 = 4HW.A16(jSONObjectA1F, "action");
            JSONObject jSONObjectOptJSONObject = jSONObjectA1F.optJSONObject("icon");
            if (jSONObjectOptJSONObject != null) {
                try {
                    L76 l76 = (L76) LJH.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                    if (l76 != null) {
                        strA0E = LMP.A02(l76).A0E("url");
                    } else {
                        strA0E = null;
                    }
                } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                    L76.A02 = e;
                }
            } else {
                strA0E = null;
            }
            Integer num = ((MFE) AbstractC1602L6v.A0y(MFE.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, "row_type", jSONObjectA1F)).ordinal() == 2 ? 0Rv.A01 : 0Rv.A00;
            MPT mpt = new MPT();
            mpt.A04 = strA16;
            mpt.A03 = strA0n;
            mpt.A01 = strA17;
            mpt.A02 = strA0E;
            mpt.A00 = num;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA02.add(mpt);
        }
        if (arrayListA02.isEmpty()) {
            return null;
        }
        N5R n5r = new N5R();
        n5r.A01 = arrayListA02;
        n5r.A00 = QJa.A00;
        return C5307Mm5.A03(n5r);
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return !(interfaceC6732NTa instanceof N5R) ? null : 0;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof N5R) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
