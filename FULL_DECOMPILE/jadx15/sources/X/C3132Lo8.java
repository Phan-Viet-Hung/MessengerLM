package X;

import androidx.lifecycle.MutableLiveData;
import com.fbpay.w3c.CardDetails;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.Lo8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3132Lo8 extends 1NX {
    public MutableLiveData A00;
    public MutableLiveData A01;
    public MutableLiveData A02;
    public MutableLiveData A03;
    public MutableLiveData A04;
    public emx A05;
    public List A06;
    public Function0 A07;
    public Function0 A08;
    public Function1 A09;
    public Function1 A0A;

    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    public 1Jx render(2Gk r60) {
        boolean z;
        csz.A0q(r60, 0);
        r60.A09(-586480783, 0);
        try {
            int iA01 = 18n.A01(AbstractC1604L6x.A0d(this.A04, r60));
            r60.A09(-586480782, 0);
            Boolean bool = true;
            boolean zEquals = bool.equals(AbstractC1604L6x.A0Y(this.A02, r60));
            r60.A09(-586480781, 0);
            boolean zEquals2 = bool.equals(AbstractC1604L6x.A0Y(this.A03, r60));
            r60.A09(-586480780, 0);
            String strA0f = AbstractC1604L6x.A0f(this.A00, r60);
            if (strA0f == null) {
                strA0f = "";
            }
            r60.A09(-586480779, 0);
            boolean zEquals3 = bool.equals(AbstractC1604L6x.A0Y(this.A01, r60));
            r60.A09(-586480778, 0);
            2Vu r10 = Fv5.A0H(r60, C6566NMo.A07(40));
            r60.A09(-586480777, 0);
            1Pz r9 = C6566NMo.A01(r60, new Object[0], 39);
            r60.A09(-586480776, 0);
            Function1 function1A02 = C6610NOh.A02(r60, r10, 34);
            r60.A09(-586480775, 0);
            Function1 function1A03 = C6610NOh.A02(r60, this, 35);
            r60.A09(-586480774, 0);
            Function1 function1A04 = C6610NOh.A02(r60, this, 33);
            List list = this.A06;
            CardDetails cardDetails = (CardDetails) QJb.A13(list, iA01);
            if (cardDetails != null) {
                z = emu.A0D(cardDetails, strA0f);
            }
            r60.A09(-1001035010, 0);
            2Vw.A00(r60, C6571NMt.A02(r60, r9, this, 1), new Object[]{r9});
            r60.A07();
            emx emxVar = this.A05;
            int iA00 = C4850Mch.A00(emxVar.A0O, 1js.A1h);
            long jA0b = 2J6.A0b(19.0f);
            boolean z2 = (list.isEmpty() || zEquals || (zEquals2 && !z)) ? false : true;
            return new C3494Lty(emxVar, null, null, new C3504Lu8(emxVar), 2Qs.A08, 1S9.A06(jA0b), null, null, 2132017655, 2132017239, 2132017624, null, null, Integer.valueOf(iA00), null, C6557NMf.A02(this, 27), C6557NMf.A02(this, 28), new NO4(this, r60, r9, r10, cardDetails, function1A03, function1A02, function1A04, strA0f, iA01, 0, zEquals2, zEquals3, z), 2132017625, 2132017220, zEquals2 ? d81.A0F : d81.A0E, AbstractC1603L6w.A07(), false, z2, true, zEquals, false, false, false);
        } catch (Throwable th) {
            r60.A07();
            throw th;
        }
    }
}
