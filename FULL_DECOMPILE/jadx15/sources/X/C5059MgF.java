package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MgF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5059MgF {
    public static final C5059MgF A00 = new C5059MgF();

    public final ArrayList A00(String str, List list) {
        Object next;
        Object obj;
        ArrayList arrayListA0z = 001.A0z();
        while (true) {
            ArrayList arrayListA0z2 = 001.A0z();
            Iterator it = list.iterator();
            while (true) {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                C4776MbT c4776MbT = (C4776MbT) it.next();
                int iA0V = QJX.A0V(str, c4776MbT.A01, 0, false);
                if (iA0V >= 0) {
                    MNN mnn = new MNN();
                    mnn.A00 = iA0V;
                    mnn.A01 = c4776MbT;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z2.add(mnn);
                }
            }
            Iterator it2 = arrayListA0z2.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    int i = ((MNN) next).A00;
                    do {
                        Object next2 = it2.next();
                        int i2 = ((MNN) next2).A00;
                        if (i > i2) {
                            next = next2;
                            i = i2;
                        }
                    } while (it2.hasNext());
                }
            }
            MNN mnn2 = (MNN) next;
            if (mnn2 == null) {
                break;
            }
            String strSubstring = str.substring(0, mnn2.A00);
            if (strSubstring.length() > 0) {
                N5L n5l = new N5L();
                n5l.A00 = strSubstring;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(n5l);
            }
            C4776MbT c4776MbT2 = mnn2.A01;
            String str2 = c4776MbT2.A00;
            if (str2 != null && str2.length() != 0) {
                String str3 = c4776MbT2.A02;
                if (str3 == null || str3.length() == 0) {
                    N5L n5l2 = new N5L();
                    n5l2.A00 = str2;
                    obj = n5l2;
                } else {
                    String strA0f = QJX.A0f("_link", QJX.A0f("}", QJX.A0e("%{", c4776MbT2.A01)));
                    N5M n5m = new N5M();
                    n5m.A00 = str2;
                    n5m.A02 = str3;
                    n5m.A01 = strA0f;
                    obj = n5m;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(obj);
            }
            str = str.substring(mnn2.A00 + mnn2.A01.A01.length());
        }
        if (str.length() > 0) {
            N5L n5l3 = new N5L();
            n5l3.A00 = str;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(n5l3);
        }
        return arrayListA0z;
    }
}
