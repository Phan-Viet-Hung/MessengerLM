package X;

import java.util.List;

/* JADX INFO: renamed from: X.LGm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC1820LGm extends LH3 {
    public LGO A00;
    public MWS A01;
    public C5237MkH A02;
    public 3DF A03;
    public 3DF A04;
    public 1PS A05;
    public 5nA A06;
    public 5nA A07;
    public 5nA A08;
    public Boolean A09;
    public CharSequence A0A;
    public CharSequence A0B;
    public CharSequence A0C;
    public String A0D;
    public List A0E;
    public boolean A0F;
    public boolean A0G;

    @Override // X.LH3
    public final 3DF A0C(C4439MPo c4439MPo) {
        return A0W();
    }

    @Override // X.LH3
    public /* bridge */ /* synthetic */ void A0P(CharSequence charSequence) {
        this.A0A = charSequence;
    }

    public /* bridge */ /* synthetic */ AbstractC1820LGm A0V(1Jx r2) {
        if (r2 != null) {
            this.A04 = Fv4.A0Y(r2, this.A05);
        }
        return this;
    }

    public abstract 3DF A0W();

    public void A0X(LGO lgo) {
        this.A00 = lgo;
        this.A03 = this.A04;
    }

    public final void A0Y(3DF r3) {
        csz.A0n(r3);
        if (this.A0E.isEmpty()) {
            return;
        }
        r3.A00.A0R().A0C(ANR.A0T(C6610NOh.A03(this, 112)));
    }
}
