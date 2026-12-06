package X;

import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NNS extends Vuw implements Function1 {
    public final /* synthetic */ Integer $errorMessageResId;
    public final /* synthetic */ boolean $hasError;
    public final /* synthetic */ boolean $isLoading;
    public final /* synthetic */ boolean $isLocked;
    public final /* synthetic */ String $maskedValidationChannel;
    public final /* synthetic */ 2Gk $this_render;
    public final /* synthetic */ C3113Lnp this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NNS(C3113Lnp c3113Lnp, 2Gk r3, Integer num, String str, boolean z, boolean z2, boolean z3) {
        super(1);
        this.$this_render = r3;
        this.$maskedValidationChannel = str;
        this.this$0 = c3113Lnp;
        this.$hasError = z;
        this.$isLoading = z2;
        this.$isLocked = z3;
        this.$errorMessageResId = num;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b6  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Object obj2;
        Object next;
        String strA0I;
        int i;
        boolean z;
        1Rz r9 = (1Rz) obj;
        csz.A0q(r9, 0);
        1S9 r16 = Fv6.A0x(this.$this_render);
        String str = this.$maskedValidationChannel;
        2Gk r12 = this.$this_render;
        C3113Lnp c3113Lnp = this.this$0;
        boolean z2 = this.$hasError;
        boolean z3 = this.$isLoading;
        boolean z4 = this.$isLocked;
        Integer num = this.$errorMessageResId;
        20X r15 = 1Rt.A02;
        ArrayList arrayListA0z = 001.A0z();
        csz.A0q(str, 0);
        List listA0D = 39F.A0D(str, ",", 0);
        ArrayList arrayListA02 = 39B.A02(listA0D);
        Iterator it = listA0D.iterator();
        while (it.hasNext()) {
            arrayListA02.add(39F.A0B(it));
        }
        ArrayList arrayListA0z2 = 001.A0z();
        Iterator it2 = arrayListA02.iterator();
        while (it2.hasNext()) {
            7Bu.A1A(arrayListA0z2, it2);
        }
        Iterator it3 = arrayListA0z2.iterator();
        do {
            obj2 = null;
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (!QJX.A1K((String) next, "@", false));
        for (Object obj3 : arrayListA0z2) {
            if (!QJX.A1K((String) obj3, "@", false)) {
                obj2 = obj3;
                break;
            }
        }
        if (next == null) {
            next = obj2;
            if (obj2 != null) {
                i = 2132017645;
                strA0I = 2ZT.A0J(r12, next, i);
            } else {
                strA0I = 2ZT.A0I(r12, 2132017644);
            }
        } else if (obj2 != null) {
            strA0I = Fv5.A0y(r12, next, obj2, 2132017643);
        } else {
            i = 2132017642;
            strA0I = 2ZT.A0J(r12, next, i);
        }
        long jA0C = 2ZT.A0C(r12, 2132410391);
        emx emxVar = c3113Lnp.A07;
        arrayListA0z.add(8hY.A0j(r12, strA0I, C4850Mch.A00(emxVar.A0O, 1js.A1h), jA0C));
        long j = GaJ.A05;
        MutableLiveData mutableLiveData = c3113Lnp.A06;
        if (!z3) {
            z = z4 ? false : true;
        }
        arrayListA0z.add(new GaJ(mutableLiveData, emxVar, C6557NMf.A02(c3113Lnp, 32), z2, z));
        if (num != null) {
            long j2 = C3267LqJ.A04;
            int iIntValue = num.intValue();
            C3267LqJ c3267LqJ = new C3267LqJ();
            c3267LqJ.A01 = emxVar;
            c3267LqJ.A00 = iIntValue;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0z.add(c3267LqJ);
        }
        r9.A00(new 2IP(r15, r16, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
        return Unit.INSTANCE;
    }
}
