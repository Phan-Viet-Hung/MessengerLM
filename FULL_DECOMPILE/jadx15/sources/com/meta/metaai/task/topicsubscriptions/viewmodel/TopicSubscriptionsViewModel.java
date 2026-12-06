package com.meta.metaai.task.topicsubscriptions.viewmodel;

import X.001;
import X.0Up;
import X.18k;
import X.1F8;
import X.39B;
import X.3Bd;
import X.3Bf;
import X.4HW;
import X.4NS;
import X.5Jf;
import X.AbstractC1604L6x;
import X.C4821McD;
import X.C5132MhW;
import X.C5247MkX;
import X.C6607NOe;
import X.Dhg;
import X.Dhh;
import X.Fuk;
import X.MDR;
import X.MPC;
import X.N7Y;
import X.NCK;
import X.QJZ;
import X.QJa;
import X.QJb;
import X.Yoq;
import X.csz;
import androidx.lifecycle.ViewModel;
import com.meta.metaai.task.topicsubscriptions.service.TopicSubscriptionsNetworkService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class TopicSubscriptionsViewModel extends ViewModel {
    public Map A00;
    public Set A01;
    public final TopicSubscriptionsNetworkService A02;
    public final String A03;
    public final Yoq A04;
    public final Yoq A05;
    public final Fuk A06;
    public final Fuk A07;

    public TopicSubscriptionsViewModel(TopicSubscriptionsNetworkService topicSubscriptionsNetworkService, String str) {
        csz.A0o(str);
        this.A02 = topicSubscriptionsNetworkService;
        this.A03 = str;
        QJa qJa = QJa.A00;
        QJZ qjz = QJZ.A00;
        MDR mdr = MDR.DAILY;
        C5132MhW c5132MhW = new C5132MhW(mdr, null, null, qjz);
        C5247MkX c5247MkX = new C5247MkX();
        c5247MkX.A05 = qJa;
        c5247MkX.A07 = qjz;
        c5247MkX.A00 = mdr;
        c5247MkX.A08 = qjz;
        c5247MkX.A03 = null;
        c5247MkX.A04 = "";
        c5247MkX.A0A = false;
        c5247MkX.A0C = false;
        c5247MkX.A0B = false;
        c5247MkX.A0D = false;
        c5247MkX.A0G = false;
        c5247MkX.A0H = false;
        c5247MkX.A06 = qJa;
        c5247MkX.A02 = null;
        c5247MkX.A01 = c5132MhW;
        c5247MkX.A0F = false;
        c5247MkX.A0E = false;
        c5247MkX.A09 = false;
        c5247MkX.A0I = false;
        3Bf r0 = Dhh.A0y(c5247MkX);
        this.A05 = r0;
        this.A07 = Dhg.A10((5Jf) null, r0);
        3Bf r1 = 3Bd.A00(N7Y.A00);
        this.A04 = r1;
        this.A06 = Dhg.A10((5Jf) null, r1);
        this.A00 = 4NS.A0N();
        this.A01 = qjz;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    public static final String A00(C5132MhW c5132MhW) throws 0Up {
        String strA0k;
        String str;
        StringBuilder sbA0v;
        csz.A0q(c5132MhW, 0);
        Long l = c5132MhW.A01;
        if (l == null && (l = c5132MhW.A02) == null) {
            strA0k = "9:00 AM";
        } else {
            strA0k = AbstractC1604L6x.A0k("h:mm a", Locale.US, l.longValue());
            if (strA0k == null) {
                strA0k = "9:00 AM";
            }
        }
        int iOrdinal = c5132MhW.A00.ordinal();
        if (iOrdinal == 0) {
            return "Hourly";
        }
        if (iOrdinal == 1) {
            str = "Daily at ";
        } else {
            if (iOrdinal == 2) {
                String strA15 = QJb.A15(", ", "", "", NCK.A00(c5132MhW.A03, 25), C6607NOe.A02(55));
                if (strA15.length() > 0) {
                    sbA0v = 001.A0w("Weekly on ", strA15);
                    sbA0v.append(" at ");
                } else {
                    str = "Weekly at ";
                }
                return 001.A0j(strA0k, sbA0v);
            }
            if (iOrdinal != 3) {
                if (iOrdinal == 4) {
                    return "One-time";
                }
                throw 18k.A1A();
            }
            str = "Monthly at ";
        }
        sbA0v = 001.A0v(str);
        return 001.A0j(strA0k, sbA0v);
    }

    public static final LinkedHashSet A01(C5247MkX c5247MkX, TopicSubscriptionsViewModel topicSubscriptionsViewModel) {
        List list = c5247MkX.A06;
        ArrayList arrayListA02 = 39B.A02(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA02.add(4HW.A15(((MPC) it.next()).A03));
        }
        Set setA1Z = QJb.A1Z(arrayListA02);
        List list2 = c5247MkX.A05;
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : list2) {
            if (setA1Z.contains(4HW.A15(((C4821McD) obj).A05))) {
                arrayListA0z.add(obj);
            }
        }
        ArrayList arrayListA03 = 39B.A02(arrayListA0z);
        Iterator it2 = arrayListA0z.iterator();
        while (it2.hasNext()) {
            arrayListA03.add(((C4821McD) it2.next()).A02);
        }
        return 1F8.A00(1F8.A02(topicSubscriptionsViewModel.A01, c5247MkX.A07), QJb.A1Z(arrayListA03));
    }
}
