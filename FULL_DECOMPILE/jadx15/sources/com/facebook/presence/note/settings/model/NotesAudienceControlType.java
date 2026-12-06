package com.facebook.presence.note.settings.model;

import X.18l;
import X.39G;
import X.YpL;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 com.facebook.presence.note.settings.model.NotesAudienceControlType[], still in use, count: 1, list:
  (r0v6 com.facebook.presence.note.settings.model.NotesAudienceControlType[]) from 0x0043: INVOKE (r0v6 com.facebook.presence.note.settings.model.NotesAudienceControlType[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class NotesAudienceControlType implements Parcelable {
    FRIENDS(1),
    CONTACTS(2),
    CUSTOM(3),
    INTERNAL(4),
    PUBLIC(5),
    CLOSE_FRIENDS(6);

    public static final /* synthetic */ EnumEntries A00;
    public static final Parcelable.Creator CREATOR = new YpL(65);
    public final int value;

    static {
        A00 = 39G.A00(new NotesAudienceControlType[]{r3, r4, r5, r6, r7, r8});
    }

    public NotesAudienceControlType(int i) {
        super(str, i);
        this.value = i;
    }

    public static NotesAudienceControlType valueOf(String str) {
        return (NotesAudienceControlType) Enum.valueOf(NotesAudienceControlType.class, str);
    }

    public static NotesAudienceControlType[] values() {
        return (NotesAudienceControlType[]) A01.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        csz.A0n(parcel);
        18l.A10(parcel, this);
    }
}
