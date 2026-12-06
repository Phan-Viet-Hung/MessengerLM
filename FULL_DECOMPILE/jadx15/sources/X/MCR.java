package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v27 X.MCR[], still in use, count: 1, list:
  (r0v27 X.MCR[]) from 0x0164: INVOKE (r0v27 X.MCR[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MCR {
    RingBold,
    RingRegular,
    /* JADX INFO: Fake field, exist only in values array */
    RingProfileBold,
    RingPreloadBold,
    /* JADX INFO: Fake field, exist only in values array */
    RingBlackMonochromeIcon,
    /* JADX INFO: Fake field, exist only in values array */
    RingWhiteMonochromeIcon,
    /* JADX INFO: Fake field, exist only in values array */
    MemuNux,
    MemuConsent,
    MemuConsentV3,
    MemuLikenessConsent,
    MemuCardMid,
    MemuCardLeft,
    MemuCardRight,
    /* JADX INFO: Fake field, exist only in values array */
    FaceswapCardCenter,
    /* JADX INFO: Fake field, exist only in values array */
    FaceswapCardLeft,
    /* JADX INFO: Fake field, exist only in values array */
    FaceswapCardRight,
    MemuSmileyCenter,
    MemuSmileyLeft,
    MemuSmileyRight,
    Orbit7MonochromeIcon,
    VoiceNuxVideoArtworkDark,
    VoiceNuxVideoArtworkLight,
    /* JADX INFO: Fake field, exist only in values array */
    VoiceInFeedWaveform,
    /* JADX INFO: Fake field, exist only in values array */
    VibesMetaAi,
    /* JADX INFO: Fake field, exist only in values array */
    VibesLogoRegular,
    Orbit,
    /* JADX INFO: Fake field, exist only in values array */
    StrawHatMonoChromeOutline;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(mcrArr);
    }

    public MCR() {
        super(str, i);
    }

    public static MCR valueOf(String str) {
        return (MCR) Enum.valueOf(MCR.class, str);
    }

    public static MCR[] values() {
        return (MCR[]) A01.clone();
    }
}
