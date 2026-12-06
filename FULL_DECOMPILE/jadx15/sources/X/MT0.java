package X;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MT0 {
    public static final String A00(List list) {
        CharSequence charSequenceA00;
        ArrayList arrayListA0z = 001.A0z();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            L76 l76 = (L76) it.next();
            if (4HW.A01(l76) != -1467746608) {
                if (4HW.A01(l76) == -1046266113) {
                    ImmutableList immutableListA01 = L76.A01(C1879LJg.class, "code_blocks", l76.A00);
                    if (immutableListA01 == null) {
                        immutableListA01 = ImmutableList.of();
                    }
                    charSequenceA00 = QJb.A15("", "", "", immutableListA01, L82.A01(116));
                } else if (4HW.A01(l76) == -1373544662) {
                    charSequenceA00 = 4HW.A16(l76.A00, "latex_expression");
                }
                if (charSequenceA00 != null) {
                }
            } else {
                JSONObject jSONObject = l76.A00;
                String strA16 = 4HW.A16(jSONObject, "text");
                ImmutableList immutableListA02 = L76.A01(LKS.class, "inline_entities", jSONObject);
                if (immutableListA02 != null) {
                    ArrayList arrayListA02 = 39B.A02(immutableListA02);
                    Iterator it2 = immutableListA02.iterator();
                    while (it2.hasNext()) {
                        arrayListA02.add(new LMN(4HW.A1F(it2)));
                    }
                }
                charSequenceA00 = C5285MlC.A00(QJX.A0x(strA16, new char[]{' '}));
            }
            arrayListA0z.add(charSequenceA00);
        }
        if (arrayListA0z.isEmpty()) {
            return null;
        }
        return 39B.A01("\n", arrayListA0z);
    }
}
