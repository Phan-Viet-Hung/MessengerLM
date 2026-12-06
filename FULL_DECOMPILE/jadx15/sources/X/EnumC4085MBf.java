package X;

import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v4 X.MBf[], still in use, count: 1, list:
  (r0v4 X.MBf[]) from 0x002e: INVOKE (r0v4 X.MBf[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
/* JADX INFO: renamed from: X.MBf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated(message = "Use MetaAiIconName instead")
public final class EnumC4085MBf {
    MEMU_SHUTTER_BUTTON_ENABLED,
    /* JADX INFO: Fake field, exist only in values array */
    MEMU_SHUTTER_BUTTON_DISABLED,
    VOICE_NUX_VIDEO_ARTWORK_DARK,
    VOICE_NUX_VIDEO_ARTWORK_LIGHT;

    public static final /* synthetic */ EnumEntries A00;

    static {
        A00 = 39G.A00(enumC4085MBfArr);
    }

    public EnumC4085MBf() {
        super(str, i);
    }

    public static EnumC4085MBf valueOf(String str) {
        return (EnumC4085MBf) Enum.valueOf(EnumC4085MBf.class, str);
    }

    public static EnumC4085MBf[] values() {
        return (EnumC4085MBf[]) A01.clone();
    }
}
