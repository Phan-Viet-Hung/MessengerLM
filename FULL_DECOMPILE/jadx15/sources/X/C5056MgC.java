package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MgC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5056MgC {
    public static final C5056MgC A00 = new C5056MgC();

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:14:0x004b  */
    public final GFN A00(CGI cgi) throws 0S4 {
        ImmutableList immutableListOf;
        ImmutableList immutableListA0A = cgi.A0A("rows", CGH.class);
        ArrayList arrayListA02 = 39B.A02(immutableListA0A);
        int i = 0;
        for (Object obj : immutableListA0A) {
            int i2 = i + 1;
            if (i >= 0) {
                JSONObject jSONObject = ((L76) obj).A00;
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cells");
                if (jSONArrayOptJSONArray != null) {
                    ImmutableList.Builder builderA0q = 7Br.A0q();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i3 = 0; i3 < length; i3++) {
                        builderA0q.add(jSONArrayOptJSONArray.optString(i3));
                    }
                    immutableListOf = builderA0q.build();
                    if (immutableListOf == null) {
                        immutableListOf = ImmutableList.of();
                    }
                } else {
                    immutableListOf = ImmutableList.of();
                }
                ArrayList arrayListA03 = 39B.A02(immutableListOf);
                int i4 = 0;
                for (Object obj2 : immutableListOf) {
                    int i5 = i4 + 1;
                    if (i4 >= 0) {
                        String str = (String) obj2;
                        csz.A0p(str);
                        arrayListA03.add(new C6234N7m(str, null, i, i4, jSONObject.optBoolean("is_header", 18m.A1G(jSONObject.optInt("is_header")))));
                        i4 = i5;
                    }
                }
                arrayListA02.add(arrayListA03);
                i = i2;
            }
            3Bc.A0L();
            throw 0S4.createAndThrow();
        }
        if (arrayListA02.size() < 2) {
            return null;
        }
        boolean z = arrayListA02 instanceof Collection;
        if (!z || !arrayListA02.isEmpty()) {
            Iterator it = arrayListA02.iterator();
            while (it.hasNext()) {
                if (((List) it.next()).isEmpty()) {
                    return null;
                }
            }
        }
        int iA08 = 7Br.A08(arrayListA02.get(0));
        if (!z || !arrayListA02.isEmpty()) {
            Iterator it2 = arrayListA02.iterator();
            while (it2.hasNext()) {
                if (7Br.A08(it2.next()) != iA08) {
                    return null;
                }
            }
        }
        N5G n5g = new N5G(Dhq.A0U(arrayListA02), arrayListA02.size(), 7Br.A08(arrayListA02.get(0)));
        GFN gfn = new GFN();
        gfn.A00 = n5g;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gfn;
    }
}
