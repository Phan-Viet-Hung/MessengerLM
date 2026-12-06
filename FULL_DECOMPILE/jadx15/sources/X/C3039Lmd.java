package X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* JADX INFO: renamed from: X.Lmd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3039Lmd extends 1NX {
    public int A00;
    public TextUtils.TruncateAt A01;
    public FbUserSession A02;
    public 5Dq A03;
    public 20V A04;
    public MigColorScheme A05;
    public CharSequence A06;

    public 1Jx render(2Gk r4) {
        csz.A0n(r4);
        L92 l92 = new L92(r4.A0D, new L91());
        l92.A24(this.A02);
        l92.A27(this.A05);
        CharSequence charSequence = this.A06;
        L91 l91 = l92.A01;
        l91.A06 = charSequence;
        l92.A26(this.A04);
        l92.A25(this.A03);
        l91.A01 = this.A01;
        l91.A00 = this.A00;
        return l92.A22();
    }
}
