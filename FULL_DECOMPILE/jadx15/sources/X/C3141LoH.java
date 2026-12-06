package X;

import androidx.lifecycle.MutableLiveData;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LoH, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3141LoH extends 1NX {
    public MutableLiveData A00;
    public MutableLiveData A01;
    public emx A02;
    public Integer A03;
    public List A04;
    public Function0 A05;
    public Function0 A06;
    public Function1 A07;
    public Function1 A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    public 1Jx render(2Gk r42) {
        Integer num;
        C6557NMf c6557NMfA02;
        boolean z;
        csz.A0q(r42, 0);
        r42.A09(421530711, 0);
        try {
            Boolean boolA0Y = AbstractC1604L6x.A0Y(this.A00, r42);
            boolean zBooleanValue = boolA0Y != null ? boolA0Y.booleanValue() : false;
            List<ContactEntryModel> list = this.A04;
            ArrayList arrayListA02 = 39B.A02(list);
            for (ContactEntryModel contactEntryModel : list) {
                ContactEntryModel contactEntryModelA00 = 7WK.A00(contactEntryModel, this.A02, this.A03);
                if (contactEntryModelA00 != null) {
                    contactEntryModel = contactEntryModelA00;
                }
                arrayListA02.add(contactEntryModel);
            }
            r42.A09(421530712, 0);
            int iA01 = 18n.A01(AbstractC1604L6x.A0d(this.A01, r42));
            r42.A09(421530713, 0);
            Function1 function1A02 = C6610NOh.A02(r42, this, 11);
            r42.A09(421530714, 0);
            2Vu r3 = Fv5.A0H(r42, C6566NMo.A07(6));
            r42.A09(421530715, 0);
            Function1 function1A03 = C6610NOh.A02(r42, r3, 10);
            emx emxVar = this.A02;
            7Uc r8 = emxVar.A0F;
            boolean zA00 = 7Uc.A00(r8, eGv.A0e, true);
            boolean z2 = this.A0A;
            boolean zA01 = z2 ? false : 7Uc.A00(r8, eGv.A0d, true);
            Integer num2 = 2132017306;
            int i = 2132017243;
            if (!z2) {
                num2 = null;
                i = 2132017220;
            }
            if (zA00) {
                num = null;
                c6557NMfA02 = null;
            } else {
                num = 2132017239;
                c6557NMfA02 = C6557NMf.A02(this, 7);
            }
            if (zBooleanValue) {
                z = this.A0B;
            }
            Integer num3 = this.A0B ? 2132017305 : null;
            boolean z3 = this.A09;
            return new C3494Lty(emxVar, null, null, null, 2Qs.A08, null, null, null, num2, num, null, num3, null, null, null, C6557NMf.A02(this, 8), c6557NMfA02, new NOW(this, r3, arrayListA02, function1A02, function1A03, iA01), 2132017307, i, 2J6.A0H(), AbstractC1603L6w.A07(), false, true, true, z, z3, z3, zA01);
        } catch (Throwable th) {
            r42.A07();
            throw th;
        }
    }
}
