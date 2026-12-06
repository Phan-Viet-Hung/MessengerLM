package X;

import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatHistory;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatMessage;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: renamed from: X.NAm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class RunnableC6311NAm implements Runnable {
    public static final String __redex_internal_original_name = "PsiConfirmationSpeechRecognizer$processResults$3";
    public final /* synthetic */ C5043Mfu A00;
    public final /* synthetic */ List A01;

    public RunnableC6311NAm(C5043Mfu c5043Mfu, List list) {
        this.A00 = c5043Mfu;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4708MaK c4708MaK;
        MZX mzx = this.A00.A04;
        if (mzx != null) {
            String strA0p = 001.A0p((java.util.Map.Entry) this.A01.get(0));
            csz.A0q(strA0p, 0);
            C5233MkC c5233MkC = mzx.A00;
            WeakReference weakReference = c5233MkC.A0C;
            if (weakReference != null && (c4708MaK = (C4708MaK) weakReference.get()) != null) {
                c4708MaK.A00(strA0p);
            }
            19I.A0D(c5233MkC.A04).markerEnd(544418043, c5233MkC.A00, (short) 4);
            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = c5233MkC.A08.A0B;
            if (metaAiRsysSdkRealTimeSession != null) {
                1G9.A07(new C6445NHa(new ChatHistory(3Bc.A0B(new ChatMessage[]{new ChatMessage(1, strA0p)})), metaAiRsysSdkRealTimeSession, strA0p, null, 5), metaAiRsysSdkRealTimeSession.A0b);
            }
            C5233MkC.A02(c5233MkC, true);
        }
    }
}
