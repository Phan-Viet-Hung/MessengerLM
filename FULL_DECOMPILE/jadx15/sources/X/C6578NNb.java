package X;

import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NNb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6578NNb extends Vuw implements Function1 {
    public final /* synthetic */ Integer $errorMessageResId;
    public final /* synthetic */ boolean $hasError;
    public final /* synthetic */ boolean $isLoading;
    public final /* synthetic */ boolean $isLocked;
    public final /* synthetic */ String $maskedContactChannel;
    public final /* synthetic */ String $stepUpType;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ dOi this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6578NNb(dOi doi, 2Gk r3, Integer num, String str, String str2, boolean z, boolean z2, boolean z3) {
        super(1);
        this.$this_render = r3;
        this.$stepUpType = str;
        this.$maskedContactChannel = str2;
        this.this$0 = doi;
        this.$hasError = z;
        this.$isLoading = z2;
        this.$isLocked = z3;
        this.$errorMessageResId = num;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x005f  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        boolean z;
        1Rz r5 = (1Rz) obj;
        csz.A0q(r5, 0);
        2Gk r6 = this.$this_render;
        String str = this.$stepUpType;
        String str2 = this.$maskedContactChannel;
        dOi doi = this.this$0;
        boolean z2 = this.$hasError;
        boolean z3 = this.$isLoading;
        boolean z4 = this.$isLocked;
        Integer num = this.$errorMessageResId;
        20X r4 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        String strA0J = 2ZT.A0J(r6, str2, "OTP_EMAIL".equals(str) ? 2132017751 : 2132017752);
        long jA03 = 2J6.A03();
        emx emxVar = doi.A08;
        C4850Mch c4850Mch = emxVar.A0O;
        arrayListA0z.add(8hY.A0j(r6, strA0J, C4850Mch.A00(c4850Mch, 1js.A1h), jA03));
        1Rt r16 = Fv6.A0R(r4, 2J6.A0H());
        ArrayList arrayListA0z2 = 001.A0z();
        long j = GaJ.A05;
        MutableLiveData mutableLiveData = doi.A06;
        if (!z3) {
            z = z4 ? false : true;
        }
        arrayListA0z2.add(new GaJ(mutableLiveData, emxVar, new cud(doi, 52), z2, z));
        arrayListA0z.add(new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
        1Rt r17 = 2H1.A0S(r4, Fv5.A0t());
        ArrayList arrayListA0z3 = 001.A0z();
        if (num != null) {
            long j2 = C3267LqJ.A04;
            int iIntValue = num.intValue();
            C3267LqJ c3267LqJ = new C3267LqJ();
            c3267LqJ.A01 = emxVar;
            c3267LqJ.A00 = iIntValue;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z3.add(c3267LqJ);
        } else {
            arrayListA0z3.add(8hY.A0j(r6, 2ZT.A0I(r6, 2132017747), C4850Mch.A00(c4850Mch, 1js.A2C), 2J6.A0b(13.0f)));
        }
        arrayListA0z.add(new 2IP(r17, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false));
        r5.A00(new 2IP(r4, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
        return Unit.INSTANCE;
    }
}
