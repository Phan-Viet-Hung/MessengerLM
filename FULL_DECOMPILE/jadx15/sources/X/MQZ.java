package X;

import android.content.Context;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import java.util.ArrayList;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class MQZ {
    public static final 02y A00(ContactValuesModel contactValuesModel, emx emxVar) {
        Object objA00;
        Object objA0o;
        boolean zA1S = 18m.A1S(emxVar, contactValuesModel);
        iHr[] ihrArrValues = iHr.values();
        ArrayList arrayListA0z = 001.A0z();
        for (iHr ihr : ihrArrValues) {
            String strA01 = ihr.A01(contactValuesModel);
            if (strA01 != null) {
                18l.A1P(ihr, strA01, arrayListA0z);
            }
        }
        java.util.Map mapA0E = 4NS.A0E(arrayListA0z);
        int size = mapA0E.size();
        if (size != 0) {
            if (size != zA1S) {
                objA00 = QJb.A0o(mapA0E.values());
                objA0o = 4HW.A12(QJb.A14("\n", "", "", QJb.A1R(mapA0E.values(), zA1S ? 1 : 0)));
            } else {
                iHr ihr2 = (iHr) QJb.A0o(mapA0E.keySet());
                Context context = emxVar.A00;
                if (context != null) {
                    objA00 = ihr2.A00(context);
                    objA0o = QJb.A0o(mapA0E.values());
                }
            }
            return 02y.A00(objA00, objA0o);
        }
        return new 02y("", "");
    }
}
