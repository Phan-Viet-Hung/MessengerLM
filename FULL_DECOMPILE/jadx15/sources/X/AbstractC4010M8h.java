package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.shared.litho.ui.feedback.FeedbackFragmentArgs;

/* JADX INFO: renamed from: X.M8h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4010M8h extends AbstractC3907M3x implements InterfaceC7006Nbb {
    public static final String __redex_internal_original_name = "MessagingResponseConsumptionCardFragment";
    public final 0V3 A00;
    public final 0V3 A01;

    public AbstractC4010M8h() {
        Integer num = 0Rv.A0C;
        this.A00 = C6563NMl.A01(num, this, 21);
        this.A01 = C6563NMl.A01(num, this, 22);
    }

    @Override // X.InterfaceC7006Nbb
    public Integer Bje() {
        LDL.A00(this).getValue();
        throw 001.A0Q("Feedback surface not supported");
    }

    @Override // X.InterfaceC7006Nbb
    public MJ9 Bjl() {
        LDL.A00(this).getValue();
        throw 001.A0Q("Feedback surface not supported");
    }

    @Override // X.InterfaceC7006Nbb
    public LDQ Bjn() {
        return (LDQ) this.A00.getValue();
    }

    @Override // X.InterfaceC7006Nbb
    public C5088Mgn Bjo() {
        return (C5088Mgn) this.A01.getValue();
    }

    @Override // X.InterfaceC7006Nbb
    public String CHb() {
        InterfaceC6682NRc interfaceC6682NRc = ((C5141Mhg) LDL.A00(this).getValue()).A02;
        return interfaceC6682NRc instanceof C6155N4i ? ((C6155N4i) interfaceC6682NRc).A01 : "";
    }

    @Override // X.InterfaceC7006Nbb
    public String CHc() {
        InterfaceC6682NRc interfaceC6682NRc = ((C5141Mhg) LDL.A00(this).getValue()).A02;
        return interfaceC6682NRc instanceof C6155N4i ? ((C6155N4i) interfaceC6682NRc).A02 : "";
    }

    @Override // X.NTX
    public /* synthetic */ void EOM() {
        Bjn().A07(CHb(), CHc());
    }

    @Override // X.InterfaceC7006Nbb, X.NTX
    public void ETw() {
        ((M6z) this).A01.getValue();
    }

    @Override // X.InterfaceC7006Nbb, X.NTX
    public void ETz() {
        ((M6z) this).A01.getValue();
    }

    @Override // X.InterfaceC7006Nbb
    public void EUJ() {
        AbstractC5296Mlq.A03(this, C3902M3s.class);
    }

    @Override // X.InterfaceC7006Nbb
    public void Ee0() {
        ((M6z) this).A01.getValue();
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
        ((M6z) this).A01.getValue();
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        AbstractC5296Mlq.A04(this, C4000M7x.class);
        NIF.A07(this, LifecycleOwnerKt.getLifecycleScope(this), 30);
        LDL.A00(this).getValue();
    }
}
