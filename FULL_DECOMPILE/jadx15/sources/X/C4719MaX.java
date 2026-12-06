package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatHistory;
import com.facebook.rsys.metaaivoicestate.api.gen.PsiToolData;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: X.MaX, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4719MaX {
    public FbUserSession A00;
    public ChatHistory A01;
    public Integer A02;
    public Integer A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public List A08;
    public List A09;
    public List A0A;
    public Yoq A0B;
    public Fuk A0C;
    public 5Jf A0D;

    public static final void A00(C4719MaX c4719MaX) {
        5Bx r4 = Fv6.A16(c4719MaX.A0D);
        c4719MaX.A0D = 1G9.A04(1EX.A00(), new NI9(c4719MaX, r4, 14), 1EX.A08());
    }

    public final PsiToolData A01(FbUserSession fbUserSession, boolean z) {
        List list;
        csz.A0n(fbUserSession);
        ArrayList arrayListA0z = 001.A0z();
        if (z && (list = this.A0A) != null) {
            arrayListA0z.addAll(C5055Mg9.A00.A00(fbUserSession, list));
        }
        String str = this.A07;
        if (str == null) {
            str = "";
        }
        String str2 = this.A06;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = this.A04;
        if (str3 == null) {
            str3 = "";
        }
        ChatHistory chatHistory = this.A01;
        String str4 = this.A05;
        if (str4 == null) {
            str4 = "";
        }
        return new PsiToolData(str, str2, str3, arrayListA0z, chatHistory, str4);
    }

    public final void A02() {
        5Jf r0 = this.A0D;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        this.A0D = null;
        this.A07 = null;
        this.A06 = null;
        this.A04 = null;
        this.A08 = null;
        this.A09 = null;
        this.A01 = new ChatHistory(001.A0z());
        this.A05 = null;
        this.A02 = null;
        this.A03 = null;
        Dhi.A1E(this.A0B, (Object) null, false);
    }
}
