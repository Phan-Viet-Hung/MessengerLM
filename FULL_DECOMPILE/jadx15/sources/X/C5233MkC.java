package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdk;
import com.facebook.rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatHistory;
import com.facebook.rsys.metaaivoicestate.api.gen.ChatMessage;
import com.facebook.rsys.metaaivoicestate.api.gen.PsiToolData;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: X.MkC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5233MkC {
    public int A00;
    public FbUserSession A01;
    public 5Rh A02;
    public 19I A03;
    public 19I A04;
    public 5o8 A05;
    public C4719MaX A06;
    public MZX A07;
    public MetaAiRsysSdk A08;
    public InterfaceC6713NSh A09;
    public String A0A;
    public String A0B;
    public WeakReference A0C;
    public 0V3 A0D;
    public 0V3 A0E;
    public boolean A0F;
    public boolean A0G;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:12:0x0030  */
    public static final void A00(C5233MkC c5233MkC) {
        L7U l7u;
        if (c5233MkC.A0G) {
            A02(c5233MkC, false);
            C4324MKv c4324MKv = (C4324MKv) c5233MkC.A0D.getValue();
            C2438Lbz c2438Lbz = (C2438Lbz) ((MMj) 19I.A0F(c5233MkC.A03)).A08.getValue();
            String str = c2438Lbz != null ? c2438Lbz.A02 : null;
            if (str == null) {
                str = "";
            }
            switch (str) {
                case "Meta_AI_PF1":
                    l7u = MWC.A02;
                    1G9.A07(new C6445NHa(l7u, c4324MKv, str, null, 4), 1EX.A08());
                    break;
                case "Meta_AI_PF2":
                    l7u = MWC.A06;
                    1G9.A07(new C6445NHa(l7u, c4324MKv, str, null, 4), 1EX.A08());
                    break;
                case "Meta_AI_PF3":
                    l7u = MWC.A07;
                    1G9.A07(new C6445NHa(l7u, c4324MKv, str, null, 4), 1EX.A08());
                    break;
                case "Meta_AI_PF4":
                    l7u = MWC.A08;
                    1G9.A07(new C6445NHa(l7u, c4324MKv, str, null, 4), 1EX.A08());
                    break;
                case "Meta_AI_PF5":
                    l7u = MWC.A05;
                    1G9.A07(new C6445NHa(l7u, c4324MKv, str, null, 4), 1EX.A08());
                    break;
                case "Meta_AI_S03":
                    l7u = MWC.A04;
                    1G9.A07(new C6445NHa(l7u, c4324MKv, str, null, 4), 1EX.A08());
                    break;
                case "Meta_AI_S08":
                    l7u = MWC.A01;
                    1G9.A07(new C6445NHa(l7u, c4324MKv, str, null, 4), 1EX.A08());
                    break;
                case "Meta_AI_S09":
                    l7u = MWC.A03;
                    1G9.A07(new C6445NHa(l7u, c4324MKv, str, null, 4), 1EX.A08());
                    break;
                case "Meta_AI_S10":
                    l7u = MWC.A09;
                    1G9.A07(new C6445NHa(l7u, c4324MKv, str, null, 4), 1EX.A08());
                    break;
                case "Meta_AI_S11":
                    l7u = MWC.A00;
                    1G9.A07(new C6445NHa(l7u, c4324MKv, str, null, 4), 1EX.A08());
                    break;
                default:
                    c4324MKv.A02.A00();
                    break;
            }
            MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = c5233MkC.A08.A0B;
            if (metaAiRsysSdkRealTimeSession != null) {
                String str2 = c5233MkC.A06.A04;
                if (str2 == null) {
                    str2 = "";
                }
                NIA.A02(new PsiToolData("", "", str2, 001.A0z(), new ChatHistory(3Bc.A0B(new ChatMessage[]{new ChatMessage(2, 0ZN.A00().getString(2132029718))})), ""), metaAiRsysSdkRealTimeSession, metaAiRsysSdkRealTimeSession.A0b, 5);
            }
        }
    }

    public static final void A01(C5233MkC c5233MkC, String str) {
        19I.A0D(c5233MkC.A04).markerEnd(544418043, c5233MkC.A00, (short) 3);
        C4719MaX c4719MaX = c5233MkC.A06;
        c4719MaX.A01 = new ChatHistory(3Bc.A0B(new ChatMessage[]{new ChatMessage(1, str)}));
        c4719MaX.A05 = "";
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = c5233MkC.A08.A0B;
        if (metaAiRsysSdkRealTimeSession != null) {
            NIA.A02(c4719MaX.A01(c5233MkC.A01, false), metaAiRsysSdkRealTimeSession, metaAiRsysSdkRealTimeSession.A0b, 5);
        }
        A02(c5233MkC, true);
    }

    public static final void A02(C5233MkC c5233MkC, boolean z) {
        ExecutorService executorService;
        Runnable n95;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = c5233MkC.A08.A0B;
        if (metaAiRsysSdkRealTimeSession != null) {
            C5302Mlx c5302Mlx = metaAiRsysSdkRealTimeSession.A08;
            if (z) {
                if (c5302Mlx != null) {
                    executorService = c5302Mlx.A04;
                    n95 = new N94(c5302Mlx);
                    executorService.execute(n95);
                }
            } else if (c5302Mlx != null) {
                executorService = c5302Mlx.A04;
                n95 = new N95(c5302Mlx);
                executorService.execute(n95);
            }
        }
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = c5233MkC.A08.A0B;
        if (metaAiRsysSdkRealTimeSession2 != null) {
            metaAiRsysSdkRealTimeSession2.Ff6(z);
        }
    }

    public final void A03() {
        L8I.A0S(this, 1EX.A00(), 1EX.A08(), 96);
    }
}
