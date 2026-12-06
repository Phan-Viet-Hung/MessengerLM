package X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NDo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6390NDo implements NTJ {
    /* JADX WARN: Code duplicated, block: B:49:0x0132  */
    @Override // X.NTJ
    public C5307Mm5 As4(C5146Mhl c5146Mhl) {
        LM3 lm3;
        ImmutableList<L76> immutableListOf;
        String strA0E;
        csz.A0q(c5146Mhl, 0);
        AbstractC4550MUb abstractC4550MUb = c5146Mhl.A04;
        String strA16 = null;
        if (!(abstractC4550MUb instanceof NQE) || (lm3 = ((NQE) abstractC4550MUb).A00) == null || 4HW.A01(lm3) != 301439345) {
            return null;
        }
        JSONObject jSONObject = lm3.A00;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rows");
        if (jSONArrayOptJSONArray != null) {
            try {
                Constructor constructor = LKJ.class.getConstructor(JSONObject.class);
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
        ArrayList arrayListA0z = 001.A0z();
        for (L76 l76 : immutableListOf) {
            if (4HW.A01(l76) == -512645815) {
                LJS ljs = new LJS(l76.A00);
                MG3 mg3 = MG3.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                if (ljs.A0D("type", mg3) == null || ljs.A0D("type", mg3) == MG3.FB_PROFILE) {
                    ImmutableList immutableListA0A = ljs.A0A("avatars", LJQ.class);
                    ArrayList arrayListA0z2 = 001.A0z();
                    Iterator it = immutableListA0A.iterator();
                    while (it.hasNext()) {
                        LMP lmp = new LMP(4HW.A1F(it));
                        Uri uriA00 = MT6.A00(lmp);
                        if (uriA00 != null && !QJX.A19(18k.A0w(uriA00))) {
                            arrayListA0z2.add(new C4805Mbw(uriA00, 0Rv.A00, 0Rv.A01, lmp.A0E("mime_type"), null));
                        }
                    }
                    String strA0F = ljs.A0F("title");
                    String strA0E2 = ljs.A0E("subtitle");
                    L76 l76A05 = ljs.A05(LJR.class, "deeplink");
                    if (l76A05 == null) {
                        strA0E = null;
                    } else {
                        C1887LJo c1887LJo = new C1887LJo(l76A05.A00);
                        strA0E = c1887LJo.A0E("android_deeplink_url");
                        if (strA0E == null || QJX.A19(strA0E)) {
                            strA0E = c1887LJo.A0F("deeplink_url");
                            if (QJX.A19(strA0E)) {
                                strA0E = null;
                            }
                        }
                    }
                    MP2 mp2 = new MP2();
                    mp2.A03 = arrayListA0z2;
                    mp2.A02 = strA0F;
                    mp2.A01 = strA0E2;
                    mp2.A00 = strA0E;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(mp2);
                }
            }
        }
        if (arrayListA0z.isEmpty()) {
            return null;
        }
        String strA17 = 4HW.A16(jSONObject, "list_id");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("header");
        if (jSONObjectOptJSONObject2 != null) {
            try {
                L76 l77 = (L76) LKI.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject2);
                if (l77 != null) {
                    strA16 = 4HW.A16(l77.A00, "title");
                }
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                L76.A02 = e;
            }
        }
        NEW r4 = new NEW();
        r4.A01 = strA17;
        r4.A00 = strA16;
        r4.A02 = arrayListA0z;
        boolean z = false;
        if (!(arrayListA0z instanceof Collection) || !arrayListA0z.isEmpty()) {
            Iterator it2 = arrayListA0z.iterator();
            while (it2.hasNext()) {
                if (!((MP2) it2.next()).A03.isEmpty()) {
                    z = true;
                    break;
                }
            }
        }
        r4.A03 = z;
        return C5307Mm5.A03(r4);
    }

    @Override // X.NTJ
    public Integer BFt(InterfaceC6732NTa interfaceC6732NTa) {
        csz.A0q(interfaceC6732NTa, 0);
        return interfaceC6732NTa instanceof NEW ? 0 : null;
    }

    @Override // X.NTJ
    public MJN G14(C4797Mbo c4797Mbo) {
        if (C5307Mm5.A01(c4797Mbo) instanceof NEW) {
            return C4797Mbo.A00(c4797Mbo);
        }
        return null;
    }
}
