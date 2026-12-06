package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import dalvik.annotation.optimization.NeverInline;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LFW extends 38y {
    public static final String __redex_internal_original_name = "AiVoiceStatusBarFragment";
    public LithoView A00;
    public final 19I A01;
    public final 19I A02;
    public final 19I A03;
    public final 19I A04;
    public final 19I A05;
    public final 19I A06;
    public final 5ly A07;
    public final InterfaceC6738NTg A08;
    public final 0V3 A09;
    public final 0V3 A0A;
    public final 19I A0B;

    public LFW() {
        Integer num = 0Rv.A0C;
        this.A0A = C1629L7w.A02(num, this, 14);
        0V3 r1 = C1629L7w.A02(num, this, 13);
        this.A09 = r1;
        this.A04 = Fv4.A0J();
        this.A03 = AbstractC1604L6x.A0D(r1, 81967);
        this.A0B = AbstractC1604L6x.A0D(this.A09, 81947);
        this.A02 = 19H.A00(81950);
        this.A01 = Fv4.A0G();
        this.A05 = 19H.A00(4);
        this.A07 = (5ly) 195.A02(98579);
        this.A06 = AbstractC1604L6x.A0D(this.A09, 131298);
        this.A08 = AbstractC4531MTi.A00((InterfaceC6707NSb) this.A09.getValue(), null);
    }

    public static final 7HZ A01(LFW lfw) {
        C2493Ld1 c2493Ld1;
        7HZ r0;
        1ww r1 = AbstractC1602L6v.A0q(lfw);
        return (r1 == null || (c2493Ld1 = ((MetaAiRsysSdkRealTimeSession) r1).A0A) == null || (r0 = c2493Ld1.A02) == null) ? 7HZ.A11 : r0;
    }

    @NeverInline
    public static final 1wE A02(LFW lfw) {
        return (1wE) 19I.A0F(lfw.A0B);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x007c  */
    public static final void A03(LFW lfw) {
        String str;
        0MK r3 = lfw.A02.A00;
        r3.get();
        0V3 r2 = lfw.A09;
        String str2 = 18k.A1Y(18k.A0Z(r2.getValue()), 36318707312441164L) ? (String) ((3Da) A02(lfw)).A0C.getValue() : "";
        String str3 = (String) ((3Da) A02(lfw)).A0H.getValue();
        if (str3 == null) {
            str3 = ((1x5) r3.get()).A05(Fv3.A0E(r2)) ? "00:00" : "0:00";
        }
        1ww r0 = AbstractC1602L6v.A0q(lfw);
        if (r0 != null) {
            0V3 r1 = ((MetaAiRsysSdkRealTimeSession) r0).A0V;
            1xd r4 = (1xd) ((MLW) r1.getValue()).A05.getValue();
            if (r4 == null || (str = r4.A01) == null) {
                1xd r5 = (1xd) ((MLW) r1.getValue()).A04.getValue();
                if (r5 != null) {
                    str = r5.A01;
                    if (str == null) {
                        str = "";
                    }
                } else {
                    str = "";
                }
            } else if (str == null) {
                str = "";
            }
        } else {
            str = "";
        }
        if (!A02(lfw).A0A()) {
            r3.get();
            r2.getValue();
        }
        LithoView lithoView = lfw.A00;
        if (lithoView != null) {
            FbUserSession fbUserSessionA0E = Fv3.A0E(r2);
            MigColorScheme migColorSchemeA0W = ANS.A0W(lfw.A04);
            boolean zA00 = ((1bz) 19I.A0F(lfw.A03)).A00();
            boolean zA04 = A04(lfw);
            NIU niuA14 = AbstractC1600L6t.A14(lfw, 13);
            NIU niuA15 = AbstractC1600L6t.A14(lfw, 14);
            NIU niuA16 = AbstractC1600L6t.A14(lfw, 15);
            NIU niuA17 = AbstractC1600L6t.A14(lfw, 16);
            C6565NMn c6565NMn = new C6565NMn(lfw);
            4HX.A1Q(fbUserSessionA0E, migColorSchemeA0W, str2);
            C3143LoJ c3143LoJ = new C3143LoJ();
            c3143LoJ.A00 = fbUserSessionA0E;
            c3143LoJ.A01 = migColorSchemeA0W;
            c3143LoJ.A0A = zA00;
            c3143LoJ.A0B = zA04;
            c3143LoJ.A04 = str3;
            c3143LoJ.A03 = str2;
            c3143LoJ.A02 = str;
            c3143LoJ.A05 = niuA14;
            c3143LoJ.A06 = niuA15;
            c3143LoJ.A08 = niuA16;
            c3143LoJ.A09 = niuA17;
            c3143LoJ.A07 = c6565NMn;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A12(c3143LoJ);
        }
    }

    public static final boolean A04(LFW lfw) {
        Fuk fuk;
        1ww r0 = AbstractC1602L6v.A0q(lfw);
        return (r0 == null || (fuk = ((C4342MLn) ((MetaAiRsysSdkRealTimeSession) r0).A0U.getValue()).A08) == null || !18n.A1X(fuk)) ? false : true;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = 05s.A02(1205742762);
        LithoView lithoViewA0K = Fv8.A0K(this);
        18l.A11(lithoViewA0K, -1);
        this.A00 = lithoViewA0K;
        05s.A08(-87963674, iA02);
        return lithoViewA0K;
    }

    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        L8I.A0T(this, LifecycleOwnerKt.getLifecycleScope(this), 17);
    }
}
