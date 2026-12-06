package X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LHG extends AbstractC3495Ltz {
    public FbUserSession A00;
    public CallerContext A01;
    public MQS A02;
    public 5nA A03;
    public 5nA A04;
    public 5nA A05;
    public Integer A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;

    /* JADX WARN: Code duplicated, block: B:16:0x0113  */
    /* JADX WARN: Code duplicated, block: B:28:0x0149  */
    @Override // X.AbstractC3495Ltz
    public 1Jx render(2Gk r16, MM5 mm5) {
        int i;
        String strA0I;
        C4641MXp c4641MXp;
        int i2;
        csz.A0q(r16, 0);
        MMb mMb = null;
        HashSet hashSetA13 = 001.A13();
        HashSet hashSetA14 = 001.A13();
        Integer num = 0Rv.A0C;
        C4769MbM c4769MbM = new C4769MbM(num, 4HX.A0o("searchState", hashSetA14, hashSetA14));
        HashSet hashSetA0o = 4HX.A0o("searchScopeConfig", hashSetA13, hashSetA13);
        HashSet hashSetA15 = 001.A13();
        1PS r6 = r16.A0D;
        Context context = r6.A0B;
        csz.A0q(context, 0);
        String string = context.getString(2132021009);
        MQN mqn = new MQN();
        mqn.A03 = QJb.A1Z(hashSetA15);
        mqn.A00 = "";
        mqn.A01 = "";
        mqn.A02 = string;
        Integer numA00 = mqn.A00();
        Integer num2 = 0Rv.A00;
        0Fp.A03(numA00 == num2);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        HashSet hashSetA16 = 001.A13();
        ViewOnClickListenerC5443Mpy viewOnClickListenerC5443Mpy = new ViewOnClickListenerC5443Mpy(this, 7);
        Integer num3 = (this.A0B || this.A0A) ? 0Rv.A01 : num2;
        HashSet hashSetA0o2 = 4HX.A0o("backButtonStyle", hashSetA16, hashSetA16);
        MQM mqm = new MQM();
        mqm.A01 = num3;
        mqm.A00 = viewOnClickListenerC5443Mpy;
        mqm.A02 = Collections.unmodifiableSet(hashSetA0o2);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        iMv imv = new iMv();
        imv.A00 = 2025811601106004L;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (AbstractC4863Mcu.A01(this.A07)) {
            if (this.A08 && this.A09) {
                Integer num4 = this.A06;
                if (num4 == null) {
                    throw 001.A0P();
                }
                if (num4 != num2) {
                    i = num4 == num ? 2132023766 : 2132023762;
                }
                strA0I = 2ZT.A0I(r16, i);
                c4641MXp = new C4641MXp();
                c4641MXp.A01 = strA0I;
                i2 = 6;
            }
            C3765LyO c3765LyO = new C3765LyO();
            Lf8 lf8 = new Lf8(c3765LyO, r6, 0);
            lf8.A03 = new String[]{"fbUserSession", "isTertiaryView", "navBarConfig", "surfaceName"};
            BitSet bitSetA0y = Fv3.A0y(4);
            lf8.A02 = bitSetA0y;
            lf8.A01 = c3765LyO;
            lf8.A00 = r6;
            bitSetA0y.clear();
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            c3765LyO.A00 = this.A00;
            bitSetA0y.set(0);
            c3765LyO.A03 = true;
            bitSetA0y.set(1);
            MQR mqr = new MQR();
            mqr.A00 = mqm;
            mqr.A01 = imv;
            mqr.A02 = c4769MbM;
            mqr.A03 = mMb;
            mqr.A04 = mqn;
            mqr.A05 = Collections.unmodifiableSet(hashSetA0o);
            0Fp.A03(mqr.A04 != null);
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            C3765LyO c3765LyO2 = lf8.A01;
            c3765LyO2.A01 = mqr;
            BitSet bitSet = lf8.A02;
            bitSet.set(2);
            c3765LyO2.A02 = "FDSMultiSelectPatternNavBarComponent";
            bitSet.set(3);
            3DF.A05(bitSet, lf8.A03, 4);
            lf8.A0B();
            return lf8.A01;
        }
        strA0I = 2ZT.A0I(r16, 2132023763);
        c4641MXp = new C4641MXp();
        c4641MXp.A01 = strA0I;
        i2 = 5;
        ViewOnClickListenerC5443Mpy viewOnClickListenerC5443Mpy2 = new ViewOnClickListenerC5443Mpy(this, i2);
        c4641MXp.A00 = viewOnClickListenerC5443Mpy2;
        mMb = new MMb();
        mMb.A01 = c4641MXp.A01;
        mMb.A03 = true;
        mMb.A00 = viewOnClickListenerC5443Mpy2;
        mMb.A02 = strA0I;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C3765LyO c3765LyO3 = new C3765LyO();
        Lf8 lf9 = new Lf8(c3765LyO3, r6, 0);
        lf9.A03 = new String[]{"fbUserSession", "isTertiaryView", "navBarConfig", "surfaceName"};
        BitSet bitSetA0y2 = Fv3.A0y(4);
        lf9.A02 = bitSetA0y2;
        lf9.A01 = c3765LyO3;
        lf9.A00 = r6;
        bitSetA0y2.clear();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c3765LyO3.A00 = this.A00;
        bitSetA0y2.set(0);
        c3765LyO3.A03 = true;
        bitSetA0y2.set(1);
        MQR mqr2 = new MQR();
        mqr2.A00 = mqm;
        mqr2.A01 = imv;
        mqr2.A02 = c4769MbM;
        mqr2.A03 = mMb;
        mqr2.A04 = mqn;
        mqr2.A05 = Collections.unmodifiableSet(hashSetA0o);
        0Fp.A03(mqr2.A04 != null);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        C3765LyO c3765LyO4 = lf9.A01;
        c3765LyO4.A01 = mqr2;
        BitSet bitSet2 = lf9.A02;
        bitSet2.set(2);
        c3765LyO4.A02 = "FDSMultiSelectPatternNavBarComponent";
        bitSet2.set(3);
        3DF.A05(bitSet2, lf9.A03, 4);
        lf9.A0B();
        return lf9.A01;
    }
}
