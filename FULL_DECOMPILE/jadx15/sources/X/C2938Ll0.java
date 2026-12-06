package X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fds.FDSButton;

/* JADX INFO: renamed from: X.Ll0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C2938Ll0 extends 1NX {
    public int A00;
    public View.OnClickListener A01;
    public FbUserSession A02;
    public Integer A03;
    public Integer A04;

    public 1Jx render(2Gk r12) {
        csz.A0q(r12, 0);
        Integer num = this.A04;
        Integer num2 = this.A03;
        if (num2 == null) {
            num2 = 0Rv.A01;
        }
        return new FDSButton(null, (C1836LHj) AbstractC1610L7d.A05(C1836LHj.A00, Fv7.A0w(r12.A0D.A04().getDimensionPixelSize(2132410368))), num, num2, 0Rv.A00, 2ZT.A0I(r12, this.A00), new Fvs(this, 0), false, true, false);
    }
}
