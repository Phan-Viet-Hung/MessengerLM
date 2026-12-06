package com.meta.metaai.imagine.model;

import X.18l;
import X.39G;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v3 com.meta.metaai.imagine.model.ImageAspectRatio[], still in use, count: 1, list:
  (r0v3 com.meta.metaai.imagine.model.ImageAspectRatio[]) from 0x0029: INVOKE (r0v3 com.meta.metaai.imagine.model.ImageAspectRatio[]) STATIC call: X.39G.A00(java.lang.Enum[]):X.39G A[WRAPPED]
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
public final class ImageAspectRatio implements Parcelable {
    PORTRAIT(0.5625f),
    SQUARE(1.0f),
    /* JADX INFO: Fake field, exist only in values array */
    LANDSCAPE(1.7777778f);

    public static final /* synthetic */ EnumEntries A00;
    public static final Parcelable.Creator CREATOR = C5409Mnt.A02(88);
    public final float value;

    static {
        A00 = 39G.A00(new ImageAspectRatio[]{r5, r4, new ImageAspectRatio(1.7777778f)});
    }

    public ImageAspectRatio(float f) {
        super(str, i);
        this.value = f;
    }

    public static ImageAspectRatio valueOf(String str) {
        return (ImageAspectRatio) Enum.valueOf(ImageAspectRatio.class, str);
    }

    public static ImageAspectRatio[] values() {
        return (ImageAspectRatio[]) A01.clone();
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
