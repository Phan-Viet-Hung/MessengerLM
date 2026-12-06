package X;

import com.meta.metaai.shared.model.MetaAILoggingParams;

/* JADX INFO: renamed from: X.MmY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5328MmY {
    public final C4756Mb8 A00;
    public final Integer A01;
    public final Integer A02;
    public final String A03;
    public final String A04;
    public final boolean A05;

    public /* synthetic */ C5328MmY(InterfaceC6707NSb interfaceC6707NSb, String str, String str2, String str3, boolean z) {
        C4756Mb8 c4756Mb8A00 = AbstractC4530MTh.A00(interfaceC6707NSb, new MetaAILoggingParams(EnumC4229MHe.THREAD_DETERMINISTIC, null, null, str3, str2, null, "thread_deterministic", null, null, null, null, null, null, null));
        csz.A0o(str);
        csz.A0g(str2);
        this.A04 = str;
        this.A05 = z;
        this.A03 = str2;
        this.A00 = c4756Mb8A00;
        this.A01 = 0Rv.A0G;
        this.A02 = 0Rv.A0H;
    }

    public static AoM A00(C5328MmY c5328MmY) {
        AoM aoMA05 = AoL.A05(c5328MmY.A01, true);
        aoMA05.A07("101");
        return aoMA05;
    }

    public static AoM A01(C5328MmY c5328MmY) {
        AoM aoMA00 = AoL.A00(c5328MmY.A01);
        aoMA00.A07("101");
        return aoMA00;
    }

    public static final String A02(Integer num) {
        switch (num.intValue()) {
            case 11:
                return "image";
            case 12:
            case 17:
            default:
                return "ask";
            case 13:
                return "summary";
            case 14:
                return "task";
            case 15:
                return "theme";
            case 16:
                return "suggested";
            case 18:
                return "poll";
        }
    }

    public static final void A03(C5328MmY c5328MmY, AoM aoM) {
        aoM.A09("is_e2ee", String.valueOf(c5328MmY.A05));
    }

    public static final void A04(C5328MmY c5328MmY, AoM aoM) {
        aoM.A04(MGM.ThreadId, c5328MmY.A04);
        aoM.A04(MGM.PromptSessionId, c5328MmY.A03);
    }

    public static void A05(C5328MmY c5328MmY, AoM aoM, String str) {
        aoM.A06(str);
        A04(c5328MmY, aoM);
        A03(c5328MmY, aoM);
        aoM.A03();
    }

    public static void A06(C5328MmY c5328MmY, AoM aoM, String str, String str2) {
        aoM.A06(str);
        A04(c5328MmY, aoM);
        A03(c5328MmY, aoM);
        if (str2 != null) {
            aoM.A09("meme_name", str2);
        }
    }
}
