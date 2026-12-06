package X;

import android.os.Bundle;
import android.view.View;
import com.meta.metaai.shared.litho.ui.feedback.FeedbackFragmentArgs;

/* JADX INFO: renamed from: X.M8i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4011M8i extends AbstractC3907M3x implements InterfaceC7006Nbb {
    public static final String __redex_internal_original_name = "AiLookupFragment";
    public final 0V3 A01;
    public final Integer A02;
    public final 0V3 A03;
    public final 0V3 A04;
    public final String A00 = __redex_internal_original_name;
    public final 0V3 A05 = 0Uz.A01(L7G.A03(this, 158));

    public C4011M8i() {
        L7G l7gA03 = L7G.A03(this, 162);
        L7G l7gA04 = L7G.A03(this, 159);
        Integer num = 0Rv.A0C;
        0V3 r2 = L7G.A02(num, l7gA04, 160);
        this.A01 = HqM.A00(r2, L7G.A03(r2, 161), l7gA03, 18k.A1D(LD2.class), 158);
        this.A03 = L7G.A02(num, this, 156);
        this.A04 = L7G.A02(num, this, 157);
        this.A02 = num;
    }

    @Override // X.InterfaceC7006Nbb
    public Integer Bje() {
        return this.A02;
    }

    @Override // X.InterfaceC7006Nbb
    public /* bridge */ /* synthetic */ MJ9 Bjl() {
        A0D();
        throw 001.A0U("getParams");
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
        this.A01.getValue();
        throw 001.A0U("getHeaderUiState");
    }

    @Override // X.InterfaceC7006Nbb
    public String CHc() {
        this.A01.getValue();
        throw 001.A0U("getHeaderUiState");
    }

    @Override // X.NTX
    public /* synthetic */ void EOM() {
        Bjn().A07(CHb(), CHc());
    }

    @Override // X.InterfaceC7006Nbb, X.NTX
    public void ETw() {
        this.A01.getValue();
        throw 001.A0U("onConsumptionCardEvent");
    }

    @Override // X.InterfaceC7006Nbb, X.NTX
    public void ETz() {
        this.A01.getValue();
        throw 001.A0U("onConsumptionCardEvent");
    }

    @Override // X.InterfaceC7006Nbb
    public void EUJ() {
        AbstractC5296Mlq.A03(this, C3902M3s.class);
        requireContext();
        this.A01.getValue();
        throw 001.A0U("getHeaderUiState");
    }

    @Override // X.InterfaceC7006Nbb
    public void Ee0() {
        this.A01.getValue();
        throw 001.A0U("onConsumptionCardEvent");
    }

    @Override // X.NTX
    public /* synthetic */ void ElR() {
        Bjo().A02("https://www.facebook.com/privacy/genai");
    }

    @Override // X.InterfaceC7006Nbb
    public void ErM(FeedbackFragmentArgs feedbackFragmentArgs) {
        NR8 nr8A0E = A0E();
        if (nr8A0E != null) {
            AbstractC5296Mlq.A02(AbstractC1735LCe.A0A(feedbackFragmentArgs, nr8A0E, A0F()), this, C3902M3s.class, true);
        }
        A0N(Bjn().A03());
    }

    @Override // X.NTX
    public void Erd(MCP mcp) {
        csz.A0n(mcp);
        AbstractC4957MeR.A01(this, mcp);
        this.A01.getValue();
        throw 001.A0U("onConsumptionCardEvent");
    }

    public void onDestroyView() {
        05s.A02(-1591378874);
        this.A01.getValue();
        throw 001.A0U("onViewDestroyed");
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        this.A01.getValue();
        throw 001.A0U("getAiLookupLoggerConfig");
    }
}
