package X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.fbpay.w3c.CardDetails;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lse, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3412Lse extends 1NX {
    public ContactEntryModel A00;
    public emx A01;
    public CardDetails A02;
    public Function0 A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public C3412Lse(ContactEntryModel contactEntryModel, emx emxVar, CardDetails cardDetails, Function0 function0, boolean z, boolean z2) {
        7Bs.A1O(emxVar, cardDetails, function0);
        this.A01 = emxVar;
        this.A02 = cardDetails;
        this.A00 = contactEntryModel;
        this.A04 = z;
        this.A03 = function0;
        this.A05 = false;
        this.A06 = false;
        this.A07 = z2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public 1Jx render(2Gk r10) {
        csz.A0q(r10, 0);
        emx emxVar = this.A01;
        String strA01 = MobileConfigUnsafeContext.A01(emxVar.A0F.A00, 36874235581956457L);
        csz.A0p(strA01);
        long j = C3526LuV.A06;
        return new C3526LuV(emxVar, null, new C6553NMb(r10, this, strA01, 0), false, false, false);
    }
}
