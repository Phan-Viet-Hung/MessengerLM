package X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v11 X.MGL[], still in use, count: 1, list:
  (r0v11 X.MGL[]) from 0x0099: INVOKE (r0v11 X.MGL[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class MGL {
    IMAGINE("imagine"),
    IMAGINE_IG_PERSONALIZATION("imagine_ig_personalization"),
    MEMU_IG_PERSONALIZATION("memu_ig_personalization"),
    MEMU("memu"),
    MEMU_MANGO("memu_mango"),
    MEMU_MANGO_VEO_T2V("memu_mango_veo_t2v"),
    MEMU_IN_FEED("memu_in_feed"),
    MEMU_STICKERS("memu_stickers"),
    FACE_SWAP("face_swap"),
    WARDROBE("wardrobe"),
    DROP_IN("drop_in");

    public static final /* synthetic */ EnumEntries A00;
    public final String value;

    static {
        A00 = 39G.A00(mglArr);
    }

    public MGL(String str) {
        super(str, i);
        this.value = str;
    }

    public static MGL valueOf(String str) {
        return (MGL) Enum.valueOf(MGL.class, str);
    }

    public static MGL[] values() {
        return (MGL[]) A01.clone();
    }

    public final boolean A00() {
        return this == MEMU || this == MEMU_MANGO || this == MEMU_MANGO_VEO_T2V || this == MEMU_IN_FEED || this == MEMU_IG_PERSONALIZATION || this == MEMU_STICKERS;
    }
}
