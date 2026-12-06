package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.fbpay.w3c.CardDetails;
import com.google.common.collect.ImmutableList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNN extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;
    public final boolean A03;
    public final boolean A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNN(Object obj, Object obj2, int i, boolean z, boolean z2, boolean z3) {
        super(1);
        this.$t = i;
        this.A01 = obj;
        this.A03 = z;
        this.A00 = obj2;
        this.A04 = z2;
        this.A02 = z3;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0060  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        switch (this.$t) {
            case 0:
                1Rz r11 = (1Rz) obj;
                csz.A0n(r11);
                C3065Ln3 c3065Ln3 = (C3065Ln3) this.A01;
                emx emxVar = c3065Ln3.A02;
                CardDetails cardDetails = c3065Ln3.A03;
                ContactEntryModel contactEntryModel = c3065Ln3.A01;
                boolean z = this.A03;
                Function0 function0 = (Function0) this.A00;
                boolean z2 = this.A04;
                boolean z3 = c3065Ln3.A07;
                7Bs.A1O(emxVar, cardDetails, function0);
                C3412Lse c3412Lse = new C3412Lse();
                c3412Lse.A01 = emxVar;
                c3412Lse.A02 = cardDetails;
                c3412Lse.A00 = contactEntryModel;
                c3412Lse.A04 = z;
                c3412Lse.A03 = function0;
                c3412Lse.A05 = true;
                c3412Lse.A06 = z2;
                c3412Lse.A07 = z3;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r11.A00(c3412Lse);
                if (!z2) {
                    String strA00 = AbstractC4450MQa.A00(c3065Ln3.A02, 4HW.A14(r11));
                    if (strA00 == null) {
                        i = 7Uc.A00(c3065Ln3.A02.A0F, eGv.A0T, true) ? 2132017245 : 2132017244;
                    }
                    AbstractC1602L6v.A1G(c3065Ln3.A02, r11, strA00, i);
                }
                if (this.A02) {
                    AbstractC1602L6v.A1G(c3065Ln3.A02, r11, null, 2132017219);
                }
                AbstractC1601L6u.A1O(c3065Ln3.A02, r11);
                break;
            case TonePalette.NEUTRAL /* 1 */:
                ImmutableList immutableList = (ImmutableList) obj;
                csz.A0n(immutableList);
                001.A07().post(new He4((5nA) this.A00, (59B) this.A01, immutableList, this.A02, this.A03));
                break;
            default:
                return null;
        }
        return Unit.INSTANCE;
    }
}
