package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v18 X.MGK[], still in use, count: 1, list:
  (r0v18 X.MGK[]) from 0x00db: INVOKE (r0v18 X.MGK[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MGK {
    UNSET_OR_UNRECOGNIZED_ENUM_VALUE("UNSET_OR_UNRECOGNIZED_ENUM_VALUE"),
    /* JADX INFO: Fake field, exist only in values array */
    AI_GENERATED("AI_GENERATED"),
    /* JADX INFO: Fake field, exist only in values array */
    CATALOG_PRODUCT("CATALOG_PRODUCT"),
    /* JADX INFO: Fake field, exist only in values array */
    FACEBOOK_POST("FACEBOOK_POST"),
    /* JADX INFO: Fake field, exist only in values array */
    HEALTH_PROVIDER("HEALTH_PROVIDER"),
    /* JADX INFO: Fake field, exist only in values array */
    IMAGE_GEN("IMAGE_GEN"),
    /* JADX INFO: Fake field, exist only in values array */
    INSTAGRAM_POST("INSTAGRAM_POST"),
    /* JADX INFO: Fake field, exist only in values array */
    THIRD_PARTY("THIRD_PARTY"),
    /* JADX INFO: Fake field, exist only in values array */
    THREADS_COMMUNITY("THREADS_COMMUNITY"),
    /* JADX INFO: Fake field, exist only in values array */
    THREADS_POST("THREADS_POST"),
    /* JADX INFO: Fake field, exist only in values array */
    THREADS_TREND("THREADS_TREND"),
    /* JADX INFO: Fake field, exist only in values array */
    VM_GENERATED("VM_GENERATED"),
    WEARABLES_ACS_ACTIVITY("WEARABLES_ACS_ACTIVITY"),
    WEARABLES_ACS_JOURNAL("WEARABLES_ACS_JOURNAL"),
    WEARABLES_ACS_RECOMMENDATION("WEARABLES_ACS_RECOMMENDATION"),
    WEARABLES_ACS_SPACE("WEARABLES_ACS_SPACE"),
    /* JADX INFO: Fake field, exist only in values array */
    WEARABLES_AUDIO_NOTES("WEARABLES_AUDIO_NOTES"),
    /* JADX INFO: Fake field, exist only in values array */
    WEB_REFERENCE_IMAGE("WEB_REFERENCE_IMAGE");

    public static final /* synthetic */ EnumEntries A00;
    public final String serverValue;

    static {
        A00 = 39G.A00(mgkArr);
    }

    public MGK(String str) {
        super(str, i);
        this.serverValue = str;
    }

    public static MGK valueOf(String str) {
        return (MGK) Enum.valueOf(MGK.class, str);
    }

    public static MGK[] values() {
        return (MGK[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.serverValue;
    }
}
