package X;

import com.google.common.base.Function;
import java.util.HashMap;

/* JADX INFO: renamed from: X.KXf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0255KXf implements Function {
    public static final C0255KXf A00 = new C0255KXf();

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        Object objCue;
        InterfaceC1062Ku5 interfaceC1062Ku5C8Y;
        InterfaceC1061Ku4 interfaceC1061Ku4C8X;
        InterfaceC1056Ktz interfaceC1056KtzCM5;
        String id;
        InterfaceC1057Ku0 interfaceC1057Ku0CM6;
        String id2;
        63B r10 = (63B) obj;
        if (r10 == null || (objCue = r10.Cue()) == null) {
            return 4NS.A0N();
        }
        InterfaceC1580L5v interfaceC1580L5v = null;
        InterfaceC1485L2e interfaceC1485L2e = (InterfaceC1485L2e) objCue;
        HashMap mapA12 = 001.A12();
        if (interfaceC1485L2e.CUr() != null) {
            InterfaceC1484L2d interfaceC1484L2dCUr = interfaceC1485L2e.CUr();
            csz.A0p(interfaceC1484L2dCUr);
            mapA12.put("can_other_user_be_invited_to_messenger_kids_in_thread", String.valueOf(interfaceC1484L2dCUr.BDP()));
        }
        InterfaceC1063Ku6 interfaceC1063Ku6DHa = interfaceC1485L2e.DHa();
        if (interfaceC1063Ku6DHa == null || (interfaceC1062Ku5C8Y = interfaceC1063Ku6DHa.C8Y()) == null) {
            return mapA12;
        }
        interfaceC1062Ku5C8Y.AMm();
        InterfaceC1484L2d interfaceC1484L2dCUr2 = interfaceC1485L2e.CUr();
        if (interfaceC1484L2dCUr2 == null || (interfaceC1061Ku4C8X = interfaceC1484L2dCUr2.C8X()) == null || interfaceC1061Ku4C8X.BZF() == null) {
            return mapA12;
        }
        InterfaceC1063Ku6 interfaceC1063Ku6DHa2 = interfaceC1485L2e.DHa();
        csz.A0p(interfaceC1063Ku6DHa2);
        InterfaceC1062Ku5 interfaceC1062Ku5C8Y2 = interfaceC1063Ku6DHa2.C8Y();
        csz.A0p(interfaceC1062Ku5C8Y2);
        DPY dpyA0V = 18l.A0V(interfaceC1062Ku5C8Y2.AMm().BZF());
        int i = 0;
        InterfaceC1580L5v interfaceC1580L5v2 = null;
        while (true) {
            if (!dpyA0V.hasNext()) {
                interfaceC1580L5v = interfaceC1580L5v2;
                break;
            }
            Object next = dpyA0V.next();
            csz.A0p(next);
            InterfaceC1580L5v interfaceC1580L5vCOB = ((InterfaceC1058Ku1) next).COB();
            if (interfaceC1580L5vCOB != null && interfaceC1580L5vCOB.DtZ()) {
                i++;
                if (i > 1) {
                    break;
                }
                interfaceC1580L5v2 = interfaceC1580L5vCOB;
            }
        }
        InterfaceC1063Ku6 interfaceC1063Ku6DHa3 = interfaceC1485L2e.DHa();
        csz.A0p(interfaceC1063Ku6DHa3);
        InterfaceC1062Ku5 interfaceC1062Ku5C8Y3 = interfaceC1063Ku6DHa3.C8Y();
        csz.A0p(interfaceC1062Ku5C8Y3);
        if (interfaceC1062Ku5C8Y3.AMm().BZF().isEmpty()) {
            return mapA12;
        }
        InterfaceC1484L2d interfaceC1484L2dCUr3 = interfaceC1485L2e.CUr();
        csz.A0p(interfaceC1484L2dCUr3);
        InterfaceC1061Ku4 interfaceC1061Ku4C8X2 = interfaceC1484L2dCUr3.C8X();
        csz.A0p(interfaceC1061Ku4C8X2);
        if (interfaceC1061Ku4C8X2.BZF().size() != 1 || interfaceC1580L5v == null) {
            return mapA12;
        }
        InterfaceC1484L2d interfaceC1484L2dCUr4 = interfaceC1485L2e.CUr();
        csz.A0p(interfaceC1484L2dCUr4);
        InterfaceC1061Ku4 interfaceC1061Ku4C8X3 = interfaceC1484L2dCUr4.C8X();
        csz.A0p(interfaceC1061Ku4C8X3);
        DPY dpyA0V2 = 18l.A0V(interfaceC1061Ku4C8X3.BZF());
        while (dpyA0V2.hasNext()) {
            Object next2 = dpyA0V2.next();
            csz.A0p(next2);
            InterfaceC1483L2c interfaceC1483L2cCOC = ((InterfaceC1060Ku3) next2).COC();
            if (interfaceC1483L2cCOC == null) {
                return mapA12;
            }
            String id3 = interfaceC1483L2cCOC.getId();
            csz.A0p(id3);
            mapA12.put("other_user_only_kid_id", id3);
            String strD1x = interfaceC1483L2cCOC.D1x();
            csz.A0p(strD1x);
            mapA12.put("other_user_only_kid_short_name", strD1x);
        }
        Object obj2 = mapA12.get("other_user_only_kid_id");
        if (obj2 != null && (interfaceC1057Ku0CM6 = interfaceC1580L5v.CM6()) != null && interfaceC1057Ku0CM6.AOI().BZF() != null) {
            InterfaceC1057Ku0 interfaceC1057Ku0CM7 = interfaceC1580L5v.CM6();
            csz.A0p(interfaceC1057Ku0CM7);
            DPY dpyA0V3 = 18l.A0V(interfaceC1057Ku0CM7.AOI().BZF());
            while (dpyA0V3.hasNext()) {
                Object next3 = dpyA0V3.next();
                csz.A0p(next3);
                InterfaceC1064Ku7 interfaceC1064Ku7COD = ((InterfaceC1065Ku8) next3).COD();
                if (interfaceC1064Ku7COD != null && (id2 = interfaceC1064Ku7COD.getId()) != null && id2.equals(obj2)) {
                    return mapA12;
                }
            }
        }
        Object obj3 = mapA12.get("other_user_only_kid_id");
        if (obj3 != null && (interfaceC1056KtzCM5 = interfaceC1580L5v.CM5()) != null) {
            interfaceC1056KtzCM5.AOJ();
            InterfaceC1056Ktz interfaceC1056KtzCM6 = interfaceC1580L5v.CM5();
            csz.A0p(interfaceC1056KtzCM6);
            DPY dpyA0V4 = 18l.A0V(interfaceC1056KtzCM6.AOJ().BZF());
            while (dpyA0V4.hasNext()) {
                Object next4 = dpyA0V4.next();
                csz.A0p(next4);
                InterfaceC1067KuA interfaceC1067KuACOE = ((InterfaceC1068KuB) next4).COE();
                if (interfaceC1067KuACOE != null && (id = interfaceC1067KuACOE.getId()) != null && id.equals(obj3)) {
                    return mapA12;
                }
            }
        }
        String id4 = interfaceC1580L5v.getId();
        csz.A0p(id4);
        mapA12.put("viewer_only_activated_kid_id", id4);
        String strD1x2 = interfaceC1580L5v.D1x();
        csz.A0p(strD1x2);
        mapA12.put("viewer_only_activated_kid_short_name", strD1x2);
        String strValueOf = String.valueOf(mapA12.size() == 4);
        mapA12.put("can_viewer_only_activated_kid_account_connect_to_other_user_only_kid_account", strValueOf);
        mapA12.put("allow_incrementing_count_per_context_id", strValueOf);
        return mapA12;
    }
}
