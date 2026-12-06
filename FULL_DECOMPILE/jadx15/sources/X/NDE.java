package X;

import android.content.Context;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NDE implements InterfaceC6720NSo {
    @Override // X.InterfaceC6720NSo
    public 1NX AsA(Context context, InterfaceC6707NSb interfaceC6707NSb, C4837McT c4837McT, C5309Mm7 c5309Mm7, InterfaceC6721NSp interfaceC6721NSp) {
        csz.A0o(interfaceC6707NSb);
        csz.A0f(interfaceC6721NSp);
        if (!(interfaceC6721NSp instanceof iex)) {
            return null;
        }
        N66 n66 = ((iex) interfaceC6721NSp).A00;
        1D6 r5 = new 1D6();
        r5.put("feature_type", "rich_response_card");
        r5.put("source", "chat");
        String str = n66.A03;
        if (str != null && !QJX.A19(str)) {
            r5.put("upsell_title", str);
        }
        String str2 = n66.A01;
        if (str2 != null && !QJX.A19(str2)) {
            r5.put("upsell_body", str2);
        }
        String str3 = n66.A00;
        if (str3 != null) {
            r5.put("quota_type", str3);
        }
        String str4 = n66.A02;
        if (str4 != null) {
            r5.put("meter_usage_type", str4);
        }
        MOU mou = (MOU) QJb.A0y(n66.A04);
        if (mou != null) {
            r5.put("cta_label", mou.A02);
            String str5 = mou.A00;
            if (!QJX.A19(str5)) {
                r5.put("cta_action", str5);
            }
            String str6 = mou.A01;
            if (str6 != null && !QJX.A19(str6)) {
                r5.put("cta_url", str6);
            }
        }
        1D6 r1 = r5.A06();
        1D6 r4 = r1.isEmpty() ? null : r1;
        C6562NMk c6562NMkA04 = C6562NMk.A04(r4, 28);
        C6562NMk c6562NMkA05 = C6562NMk.A04(r4, 29);
        C2901LkP c2901LkP = new C2901LkP();
        c2901LkP.A01 = n66;
        c2901LkP.A00 = interfaceC6707NSb;
        c2901LkP.A03 = c6562NMkA04;
        c2901LkP.A02 = c6562NMkA05;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2901LkP;
    }
}
