package X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.fbpay.w3c.CardDetails;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lo6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3130Lo6 extends 1NX {
    public MutableLiveData A00;
    public ContactEntryModel A01;
    public ContactEntryModel A02;
    public emx A03;
    public CardDetails A04;
    public Integer A05;
    public Function0 A06;
    public Function0 A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;

    /* JADX WARN: Code duplicated, block: B:17:0x00a9  */
    public 1Jx render(2Gk r40) {
        int i;
        Integer numValueOf;
        int i2;
        csz.A0q(r40, 0);
        r40.A09(-1512765446, 0);
        try {
            Function0 function0A11 = Fv3.A11(r40, C6557NMf.A02(this, 16));
            r40.A09(-1512765445, 0);
            Boolean boolA0Y = AbstractC1604L6x.A0Y(this.A00, r40);
            boolean zBooleanValue = boolA0Y != null ? boolA0Y.booleanValue() : false;
            emx emxVar = this.A03;
            String strA01 = MobileConfigUnsafeContext.A01(emxVar.A0F.A00, 36874235581956457L);
            csz.A0p(strA01);
            boolean z = this.A09;
            if (z) {
                i = 2132017243;
            } else {
                i = 2132017241;
                if (strA01.equals(Nc0.A00(17))) {
                    i = 2132017242;
                }
            }
            if (!z) {
                if (this.A0A) {
                    i2 = 2132017762;
                } else {
                    numValueOf = null;
                }
                C6557NMf c6557NMfA02 = C6557NMf.A02(this, 13);
                C6557NMf c6557NMfA03 = C6557NMf.A02(this, 14);
                1Rt r29 = 2H1.A0j(1Rt.A02, Fv5.A0m(), Fv5.A0l());
                ArrayList arrayListA0z = 001.A0z();
                C2609Lfg c2609Lfg = new C2609Lfg();
                c2609Lfg.A00 = emxVar;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c2609Lfg);
                return new C3494Lty(emxVar, null, null, strA01.equals("disclosure") ? new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false) : null, 2Qs.A08, null, null, null, numValueOf, 2132017239, 2132017236, null, null, null, null, c6557NMfA02, c6557NMfA03, new L7L(0, this, function0A11, zBooleanValue), 2132017303, i, 2J6.A0H(), AbstractC1603L6w.A07(), false, true, true, false, false, false, false);
            }
            i2 = 2132017354;
            numValueOf = Integer.valueOf(i2);
            C6557NMf c6557NMfA04 = C6557NMf.A02(this, 13);
            C6557NMf c6557NMfA05 = C6557NMf.A02(this, 14);
            1Rt r210 = 2H1.A0j(1Rt.A02, Fv5.A0m(), Fv5.A0l());
            ArrayList arrayListA0z2 = 001.A0z();
            C2609Lfg c2609Lfg2 = new C2609Lfg();
            c2609Lfg2.A00 = emxVar;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z2.add(c2609Lfg2);
            return new C3494Lty(emxVar, null, null, strA01.equals("disclosure") ? new 2IP(r210, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false) : null, 2Qs.A08, null, null, null, numValueOf, 2132017239, 2132017236, null, null, null, null, c6557NMfA04, c6557NMfA05, new L7L(0, this, function0A11, zBooleanValue), 2132017303, i, 2J6.A0H(), AbstractC1603L6w.A07(), false, true, true, false, false, false, false);
        } catch (Throwable th) {
            r40.A07();
            throw th;
        }
    }
}
