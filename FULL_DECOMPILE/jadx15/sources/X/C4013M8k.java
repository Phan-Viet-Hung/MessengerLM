package X;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwnerKt;

/* JADX INFO: renamed from: X.M8k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4013M8k extends AbstractC3907M3x implements NTX {
    public static final String __redex_internal_original_name = "PersonalizationTransparencyFragment";
    public LDQ A00;
    public String A01;
    public final 0V3 A02;
    public final 0V3 A03;
    public final 0V3 A04;

    public C4013M8k() {
        Integer num = 0Rv.A0C;
        this.A03 = C6563NMl.A01(num, this, 32);
        this.A02 = C6563NMl.A01(num, this, 31);
        this.A04 = C6563NMl.A01(num, this, 33);
    }

    public final LDQ A0Q() {
        LDQ ldq = this.A00;
        if (ldq != null) {
            return ldq;
        }
        csz.A0x("feedbackViewModel");
        throw 0S4.createAndThrow();
    }

    @Override // X.NTX
    public void EOM() {
        LDQ ldqA0Q = A0Q();
        0V3 r2 = this.A02;
        ldqA0Q.A07(((C4667MYp) r2.getValue()).A05, ((C4667MYp) r2.getValue()).A06);
    }

    @Override // X.NTX
    public void ETw() {
    }

    @Override // X.NTX
    public void ETz() {
    }

    @Override // X.NTX
    public void ElR() {
        ((C5088Mgn) this.A03.getValue()).A02("https://www.facebook.com/privacy/genai");
    }

    @Override // X.NTX
    public void Erd(MCP mcp) {
        csz.A0n(mcp);
        LDQ ldqA0Q = A0Q();
        0V3 r1 = this.A02;
        ldqA0Q.A05(mcp, ((C4667MYp) r1.getValue()).A05, ((C4667MYp) r1.getValue()).A06, this.A01);
    }

    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        AbstractC5296Mlq.A02(null, this, C4001M7y.class, true);
        LDQ ldqA01 = ((C5088Mgn) this.A03.getValue()).A01(this, (C4667MYp) this.A02.getValue(), true);
        csz.A0n(ldqA01);
        this.A00 = ldqA01;
        NIF.A07(this, LifecycleOwnerKt.getLifecycleScope(this), 32);
    }
}
