package com.facebook.presence.status.data.model;

import X.0Rv;
import X.0V3;
import X.39G;
import X.4pr;
import X.L7B;
import kotlin.enums.EnumEntries;
import kotlinx.serialization.Serializable;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v7 com.facebook.presence.status.data.model.StatusElementType[], still in use, count: 1, list:
  (r0v7 com.facebook.presence.status.data.model.StatusElementType[]) from 0x004c: INVOKE (r0v7 com.facebook.presence.status.data.model.StatusElementType[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
@Serializable
public final class StatusElementType {
    ACTIVITY("ACTIVITY"),
    MUSIC("MUSIC"),
    LOCATION("LOCATION"),
    MEDIA("MEDIA"),
    GIF("GIF"),
    EMOJI("EMOJI"),
    AUDIO("AUDIO");

    public static final /* synthetic */ EnumEntries A01;
    public final String type;
    public static final Companion Companion = new Companion();
    public static final 0V3 A00 = L7B.A05(0Rv.A01, 86);

    public final class Companion {
        public final 4pr serializer() {
            return (4pr) StatusElementType.A00.getValue();
        }
    }

    static {
        A01 = 39G.A00(new StatusElementType[]{r2, r3, r4, r5, r6, r7, r8});
    }

    public StatusElementType(String str) {
        super(str, i);
        this.type = str;
    }

    public static StatusElementType valueOf(String str) {
        return (StatusElementType) Enum.valueOf(StatusElementType.class, str);
    }

    public static StatusElementType[] values() {
        return (StatusElementType[]) A02.clone();
    }
}
