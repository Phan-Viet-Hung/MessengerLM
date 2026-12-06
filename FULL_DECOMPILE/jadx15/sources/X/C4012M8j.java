package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.shared.litho.ui.feedback.FeedbackFragmentArgs;
import java.util.Arrays;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M8j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4012M8j extends AbstractC3907M3x implements InterfaceC7006Nbb {
    public static final String __redex_internal_original_name = "AiMediaFragment";
    public final String A00 = __redex_internal_original_name;
    public final 0V3 A01;
    public final Integer A02;
    public final 0V3 A03;
    public final 0V3 A04;

    public C4012M8j() {
        L7G l7gA03 = L7G.A03(this, 168);
        L7G l7gA04 = L7G.A03(this, 165);
        Integer num = 0Rv.A0C;
        0V3 r3 = L7G.A02(num, l7gA04, 166);
        this.A01 = HqM.A00(r3, L7G.A03(r3, 167), l7gA03, 18k.A1D(LDD.class), 159);
        this.A03 = L7G.A02(num, this, 163);
        this.A04 = L7G.A02(num, this, 164);
        this.A02 = 0Rv.A0u;
    }

    public static final C5341Mml A01(C4012M8j c4012M8j) {
        MGY mgy;
        MGY mgy2;
        C4775MbS c4775MbS = (C4775MbS) ((LDD) c4012M8j.A01.getValue()).A0A.getValue();
        C5341Mml c5341MmlA0p = AbstractC1600L6t.A0p(((AbstractC3907M3x) c4012M8j).A02);
        boolean z = c4775MbS.A02;
        Integer num = 0Rv.A00;
        7HS r7 = 7HS.A17;
        String string = c4012M8j.requireContext().getString(2132029338);
        L7H l7hA02 = L7H.A02(c4012M8j, 74);
        MGY mgy3 = z ? MGY.A2b : MGY.A1M;
        MGV mgv = MGV.A0Y;
        MGY mgy4 = z ? MGY.A2U : MGY.A1M;
        MGT mgt = MGT.A0G;
        MGX mgx = MGX.A1J;
        C4838McU c4838McU = new C4838McU(r7, mgy3, mgy4, null, mgt, mgx, null, mgv, null, num, string, l7hA02, z);
        Context contextRequireContext = c4012M8j.requireContext();
        7HS r17 = 7HS.A1x;
        String string2 = contextRequireContext.getString(2132029333);
        NPS nps = new NPS(c4012M8j, 2);
        if (z) {
            mgy = MGY.A2b;
            mgy2 = MGY.A2U;
        } else {
            mgy = MGY.A1M;
            mgy2 = mgy;
        }
        return C5341Mml.A00(null, null, null, null, c5341MmlA0p, null, null, null, null, null, Arrays.asList(c4838McU, new C4838McU(r17, mgy, mgy2, null, mgt, mgx, null, mgv, null, num, string2, nps, z)), null, 1073741439, 0L, false, false, true, false, false, false, false);
    }

    @Override // X.InterfaceC7006Nbb
    public Integer Bje() {
        return this.A02;
    }

    @Override // X.InterfaceC7006Nbb
    public /* bridge */ /* synthetic */ MJ9 Bjl() {
        Integer num = A0D().A00.A01.A01;
        csz.A0n(num);
        C3985M7i c3985M7i = new C3985M7i();
        c3985M7i.A00 = num;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3985M7i;
    }

    @Override // X.InterfaceC7006Nbb
    public LDQ Bjn() {
        return (LDQ) this.A03.getValue();
    }

    @Override // X.InterfaceC7006Nbb
    public C5088Mgn Bjo() {
        return (C5088Mgn) this.A04.getValue();
    }

    @Override // X.InterfaceC7006Nbb
    public String CHb() {
        return ((C4775MbS) ((LDD) this.A01.getValue()).A0A.getValue()).A00;
    }

    @Override // X.InterfaceC7006Nbb
    public String CHc() {
        return ((C4775MbS) ((LDD) this.A01.getValue()).A0A.getValue()).A01;
    }

    @Override // X.NTX
    public /* synthetic */ void EOM() {
        Bjn().A07(CHb(), CHc());
    }

    @Override // X.InterfaceC7006Nbb, X.NTX
    public /* synthetic */ void ETw() {
    }

    @Override // X.InterfaceC7006Nbb, X.NTX
    public /* synthetic */ void ETz() {
    }

    @Override // X.InterfaceC7006Nbb
    public void EUJ() {
        AbstractC5296Mlq.A03(this, C3902M3s.class);
        A0N(A01(this));
    }

    @Override // X.InterfaceC7006Nbb
    public /* synthetic */ void Ee0() {
    }

    @Override // X.NTX
    public /* synthetic */ void ElR() {
        Bjo().A02("https://www.facebook.com/privacy/genai");
    }

    @Override // X.InterfaceC7006Nbb
    public void ErM(FeedbackFragmentArgs feedbackFragmentArgs) {
        NR8 nr8A0E = A0E();
        if (nr8A0E != null) {
            AbstractC5296Mlq.A01(AbstractC1735LCe.A0A(feedbackFragmentArgs, nr8A0E, A0D().A00.A00), this);
        }
        A0N(Bjn().A03());
    }

    @Override // X.NTX
    public /* synthetic */ void Erd(MCP mcp) {
        AbstractC4957MeR.A01(this, mcp);
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        AbstractC5296Mlq.A04(this, iHh.class);
        InterfaceC6707NSb interfaceC6707NSbA0F = A0F();
        C6024MzY c6024MzYA0J = A0J();
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        Lifecycle lifecycleA0L = AbstractC1600L6t.A0L(this);
        new N6T();
        List listA06 = AbstractC1605L6y.A06();
        csz.A0i(listA06);
        NID nid = new NID(c6024MzYA0J, lifecycleA0L, this, interfaceC6707NSbA0F, listA06, null, 12);
        1Eu r2 = 1Eu.A00;
        NIE.A06(this, null, r2, Fv9.A0H(this, r2, nid, lifecycleScope), 8);
        NIE.A06(this, null, r2, LifecycleOwnerKt.getLifecycleScope(this), 10);
    }
}
