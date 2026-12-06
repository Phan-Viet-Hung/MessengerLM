package X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.fbpay.w3c.CardDetails;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Ln3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3065Ln3 extends 1NX {
    public MutableLiveData A00;
    public ContactEntryModel A01;
    public emx A02;
    public CardDetails A03;
    public Function0 A04;
    public Function0 A05;
    public boolean A06;
    public boolean A07;

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    /* JADX WARN: Code duplicated, block: B:22:0x007d  */
    /* JADX WARN: Code duplicated, block: B:24:0x008a  */
    /* JADX WARN: Code duplicated, block: B:27:0x009a  */
    /* JADX WARN: Code duplicated, block: B:30:0x010a  */
    public 1Jx render(2Gk r45) {
        boolean z;
        int i;
        Integer numValueOf;
        int i2;
        int i3;
        csz.A0q(r45, 0);
        r45.A09(103654094, 0);
        try {
            Function0 function0A11 = Fv3.A11(r45, C6557NMf.A02(this, 25));
            r45.A09(103654095, 0);
            Boolean boolA0Y = AbstractC1604L6x.A0Y(this.A00, r45);
            boolean zBooleanValue = boolA0Y != null ? boolA0Y.booleanValue() : false;
            boolean z2 = this.A07;
            1Jx r11 = null;
            if (!z2) {
                z = ehz.A01(this.A02, true);
            }
            emx emxVar = this.A02;
            7Uc r4 = emxVar.A0F;
            String strA01 = MobileConfigUnsafeContext.A01(r4.A00, 36874235581956457L);
            csz.A0p(strA01);
            boolean zA02 = eef.A02(emxVar);
            boolean z3 = this.A06;
            if (z3) {
                i = 2132017243;
            } else {
                i = 2132017241;
                if (strA01.equals(Nc0.A00(17))) {
                    i = 2132017242;
                }
            }
            if (!z3) {
                if (z2) {
                    i2 = 2132017762;
                } else {
                    numValueOf = null;
                }
                C6557NMf c6557NMfA02 = C6557NMf.A02(this, 23);
                C6557NMf c6557NMfA03 = C6557NMf.A02(this, 24);
                if (z) {
                    i3 = 2132017232;
                    if (7Uc.A00(r4, eGv.A0T, true)) {
                        i3 = 2132017233;
                    }
                } else {
                    i3 = 2132017236;
                }
                Integer numValueOf2 = Integer.valueOf(i3);
                if (strA01.equals("disclosure")) {
                    1Rt r29 = 2H1.A0j(1Rt.A02, Fv5.A0m(), Fv5.A0l());
                    ArrayList arrayListA0z = 001.A0z();
                    C2609Lfg c2609Lfg = new C2609Lfg();
                    c2609Lfg.A00 = emxVar;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c2609Lfg);
                    r11 = new 2IP(r29, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                }
                return new C3494Lty(emxVar, null, null, r11, 2Qs.A08, null, null, null, numValueOf, 2132017239, numValueOf2, null, null, null, null, c6557NMfA02, c6557NMfA03, new NNN(this, function0A11, 0, zBooleanValue, z, zA02), 2132017471, i, 2J6.A0H(), AbstractC1603L6w.A07(), false, true, true, false, false, false, false);
            }
            i2 = 2132017470;
            numValueOf = Integer.valueOf(i2);
            C6557NMf c6557NMfA04 = C6557NMf.A02(this, 23);
            C6557NMf c6557NMfA05 = C6557NMf.A02(this, 24);
            if (z) {
                i3 = 2132017232;
                if (7Uc.A00(r4, eGv.A0T, true)) {
                    i3 = 2132017233;
                }
            } else {
                i3 = 2132017236;
            }
            Integer numValueOf3 = Integer.valueOf(i3);
            if (strA01.equals("disclosure")) {
                1Rt r210 = 2H1.A0j(1Rt.A02, Fv5.A0m(), Fv5.A0l());
                ArrayList arrayListA0z2 = 001.A0z();
                C2609Lfg c2609Lfg2 = new C2609Lfg();
                c2609Lfg2.A00 = emxVar;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z2.add(c2609Lfg2);
                r11 = new 2IP(r210, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            }
            return new C3494Lty(emxVar, null, null, r11, 2Qs.A08, null, null, null, numValueOf, 2132017239, numValueOf3, null, null, null, null, c6557NMfA04, c6557NMfA05, new NNN(this, function0A11, 0, zBooleanValue, z, zA02), 2132017471, i, 2J6.A0H(), AbstractC1603L6w.A07(), false, true, true, false, false, false, false);
        } catch (Throwable th) {
            r45.A07();
            throw th;
        }
    }
}
