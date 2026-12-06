package X;

import android.content.Context;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Lkd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2915Lkd extends 1NX {
    public ContactEntryModel A00;
    public emx A01;
    public Function0 A02;
    public boolean A03;
    public boolean A04;

    /* JADX WARN: Code duplicated, block: B:6:0x0018 A[PHI: r1
      0x0018: PHI (r1v8 java.lang.String) = (r1v5 java.lang.String), (r1v0 java.lang.String) binds: [B:34:0x0114, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    public 1Jx render(2Gk r26) {
        String str;
        csz.A0q(r26, 0);
        ContactEntryModel contactEntryModel = this.A00;
        ContactValuesModel contactValuesModel = contactEntryModel.A00;
        String strA01 = contactValuesModel.A02;
        if (strA01 == null || QJX.A19(strA01)) {
            String str2 = contactValuesModel.A01;
            if (str2 == null || QJX.A19(str2)) {
                str2 = null;
            }
            String str3 = contactValuesModel.A00;
            if (str3 == null || QJX.A19(str3)) {
                str3 = null;
            }
            strA01 = 39B.A01(" ", Dhk.A0x(str2, str3));
            str = QJX.A19(strA01) ? null : strA01;
        }
        20X r13 = 1Rt.A02;
        1Rz r1 = Fv3.A0a();
        String strA0I = 2ZT.A0I(r26, 2132017462);
        emx emxVar = this.A01;
        C4850Mch c4850Mch = emxVar.A0O;
        int iA00 = C4850Mch.A00(c4850Mch, 1js.A1h);
        long jA03 = 2J6.A03();
        1PS r3 = r26.A0D;
        r1.A00(8hY.A0F(AbstractC1602L6v.A0N(r3.A0B, 4MF.A01(r3), MEL.HEADLINE4), r26, strA0I, iA00, jA03));
        if (this.A04) {
            if (str != null) {
                r1.A00(8hY.A0F(c4850Mch.A04(r3), r26, str, C4850Mch.A00(c4850Mch, 1js.A2C), 2J6.A0b(13.0f)));
            }
            String string = "";
            if (7WK.A0A(contactEntryModel)) {
                ContactValuesModel contactValuesModel2 = contactEntryModel.A00;
                String str4 = contactValuesModel2.A07;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = contactValuesModel2.A08;
                if (str5 == null) {
                    str5 = "";
                }
                String strA12 = 4HW.A12(AbstractC1600L6t.A11(str4, str5));
                Context context = emxVar.A00;
                if (context != null) {
                    string = context.getString(2132017467, strA12, contactValuesModel2.A04, contactValuesModel2.A03, contactValuesModel2.A0D);
                }
            }
            r1.A00(8hY.A0D(c4850Mch.A04(r3), r26, string, C4850Mch.A00(c4850Mch, 1js.A2C), 2J6.A0b(13.0f)));
        }
        2IP r12 = new 2IP(r13, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, r1.A00, false);
        String strA0I2 = 2ZT.A0I(r26, 2132017525);
        boolean z = this.A03;
        Function0 function0 = this.A02;
        C6557NMf c6557NMfA02 = C6557NMf.A02(r12, 43);
        csz.A0f(function0);
        C2916Lke c2916Lke = new C2916Lke();
        c2916Lke.A00 = emxVar;
        c2916Lke.A04 = z;
        c2916Lke.A03 = function0;
        c2916Lke.A01 = strA0I2;
        c2916Lke.A02 = c6557NMfA02;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c2916Lke;
    }
}
