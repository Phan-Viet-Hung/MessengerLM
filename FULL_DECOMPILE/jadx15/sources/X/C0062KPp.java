package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.plugins.faq.mesettings.BusinessInboxFAQSetting;

/* JADX INFO: renamed from: X.KPp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0062KPp implements InterfaceC0805Kpv {
    public final /* synthetic */ JuO A00;
    public final /* synthetic */ BusinessInboxFAQSetting A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;

    public C0062KPp(JuO juO, BusinessInboxFAQSetting businessInboxFAQSetting, String str, boolean z, boolean z2) {
        this.A00 = juO;
        this.A03 = z;
        this.A04 = z2;
        this.A01 = businessInboxFAQSetting;
        this.A02 = str;
    }

    @Override // X.InterfaceC0805Kpv
    public final void onClick(View view) {
        JuO juO = this.A00;
        boolean z = this.A03;
        boolean z2 = this.A04;
        FbUserSession fbUserSession = juO.A00;
        0K2 r3 = 1Nf.A00(fbUserSession).A5Z(18j.A00(2532));
        if (r3.isSampled()) {
            18k.A1M(r3, "business_inbox_faq");
            HxT hxT = new HxT();
            hxT.A03("is_faq_turned_on", Boolean.valueOf(z));
            HqC.A1G(hxT, z2);
            18o.A0I(r3, hxT, fbUserSession);
        }
        BusinessInboxFAQSetting businessInboxFAQSetting = this.A01;
        String str = this.A02;
        String strA0x = HqA.A0x(businessInboxFAQSetting.A05);
        19I.A0H(businessInboxFAQSetting.A02);
        csz.A0q(businessInboxFAQSetting.A01, 0);
        if (18n.A1R(18l.A0I(), false)) {
            if (!18k.A1W(1Dr.A07, 1B2.A09(), 36315563395393063L) || str == null || strA0x == null) {
                return;
            }
            1Dh r1 = 2Fl.A00(strA0x, str);
            csz.A0a(r1);
            Fv7.A1S(19I.A0B(businessInboxFAQSetting.A03), r1);
            businessInboxFAQSetting.A04.G4Y();
        }
    }
}
