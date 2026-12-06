package X;

import android.util.Pair;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.messaging.business.plugins.suggestedreply.model.SuggestedReplyOpenTopSheetParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: X.Kcc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC0381Kcc implements Runnable {
    public static final String __redex_internal_original_name = "SAYTStateTracker$afterTextChanged$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ K3G A01;
    public final /* synthetic */ ACu A02;
    public final /* synthetic */ HoB A03;
    public final /* synthetic */ String A04;

    public RunnableC0381Kcc(FbUserSession fbUserSession, K3G k3g, ACu aCu, HoB hoB, String str) {
        this.A01 = k3g;
        this.A00 = fbUserSession;
        this.A04 = str;
        this.A02 = aCu;
        this.A03 = hoB;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K3G k3g = this.A01;
        FbUserSession fbUserSession = this.A00;
        String str = this.A04;
        ArrayList arrayListA0z = 001.A0z();
        ArrayList arrayListA10 = Fv5.A10(k3g.A05, arrayListA0z);
        Iterator it = arrayListA0z.iterator();
        while (it.hasNext()) {
            DPY dpyA0V = 18l.A0V((ImmutableCollection) it.next());
            while (dpyA0V.hasNext()) {
                ReplyEntry replyEntry = (ReplyEntry) dpyA0V.next();
                csz.A0p(replyEntry);
                3Bm r9 = (3Bm) 19I.A0F(k3g.A07);
                float length = str.length();
                float fMax = 0.0f;
                if (length < 5.0f) {
                    String str2 = replyEntry.A0A;
                    if (str2 != null && replyEntry.A01 == JEC.A04) {
                        r9.B0k();
                        if (str2.toLowerCase(r9.B0k()).length() < 5 && str2.toLowerCase(r9.B0k()).equals(str) && 18k.A1Y(19I.A0A(k3g.A08), 36313905538342240L)) {
                            fMax = 1.0f;
                        }
                    }
                } else {
                    String str3 = replyEntry.A0A;
                    if (str3 != null && QJX.A1F(str3.toLowerCase(r9.B0k()), str)) {
                        fMax = Math.max(0.0f, length / str3.length());
                    }
                    String str4 = replyEntry.A05;
                    if (str4 != null && QJX.A1F(str4.toLowerCase(r9.B0k()), str)) {
                        fMax = Math.max(fMax, length / str4.length());
                    }
                    String str5 = replyEntry.A06;
                    if (QJX.A1F(str5.toLowerCase(r9.B0k()), str)) {
                        fMax = Math.max(fMax, length / str5.length());
                    }
                }
                if (fMax != 0.0f && (replyEntry.A01 != JEC.A03 || (HqC.A0U(((Jpd) 19I.A0F(k3g.A08)).A00).A03(fbUserSession, 38) && 18k.A1Y(1B2.A09(), 36313905538080092L)))) {
                    arrayListA10.add(new Pair(Float.valueOf(fMax), replyEntry));
                }
            }
        }
        SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams = null;
        if (!arrayListA10.isEmpty()) {
            06h.A01(k3g.A03, "threadkey must be not null");
            if (HqC.A0U(((Jpd) 19I.A0F(k3g.A08)).A00).A03(fbUserSession, 49) && 18k.A1Y(1B2.A09(), 36313905538145629L) && ((K1o) 19I.A0F(k3g.A09)).A02()) {
                ImmutableList.of();
                ct4.A28(arrayListA10, Kd5.A00);
                ImmutableList.Builder builder = ImmutableList.builder();
                Iterator it2 = arrayListA10.iterator();
                while (it2.hasNext()) {
                    builder.add(((Pair) it2.next()).second);
                }
                ImmutableList immutableListA00 = 393.A00(builder);
                ThreadKey threadKey = k3g.A03;
                csz.A0p(threadKey);
                suggestedReplyOpenTopSheetParams = new SuggestedReplyOpenTopSheetParams(immutableListA00, str, 0L, threadKey.A05, true);
            }
        }
        19I.A0G(k3g.A0B).execute(new KcC(k3g, suggestedReplyOpenTopSheetParams, this.A02, this.A03));
    }
}
