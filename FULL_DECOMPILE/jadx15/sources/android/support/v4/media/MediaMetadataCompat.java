package android.support.v4.media;

import X.05e;
import X.4HW;
import X.AbstractC1600L6t;
import X.C5407Mnr;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
@Deprecated
public final class MediaMetadataCompat implements Parcelable {
    public static final 05e A01;
    public static final Parcelable.Creator CREATOR;
    public Bundle A00;

    static {
        05e r4 = new 05e(0);
        A01 = r4;
        r4.put("android.media.metadata.TITLE", 1);
        r4.put("android.media.metadata.ARTIST", 1);
        r4.put("android.media.metadata.DURATION", 0);
        r4.put("android.media.metadata.ALBUM", 1);
        r4.put("android.media.metadata.AUTHOR", 1);
        r4.put("android.media.metadata.WRITER", 1);
        r4.put("android.media.metadata.COMPOSER", 1);
        r4.put("android.media.metadata.COMPILATION", 1);
        r4.put("android.media.metadata.DATE", 1);
        r4.put("android.media.metadata.YEAR", 0);
        r4.put("android.media.metadata.GENRE", 1);
        r4.put("android.media.metadata.TRACK_NUMBER", 0);
        r4.put("android.media.metadata.NUM_TRACKS", 0);
        r4.put("android.media.metadata.DISC_NUMBER", 0);
        r4.put("android.media.metadata.ALBUM_ARTIST", 1);
        Integer numA0v = AbstractC1600L6t.A0v();
        r4.put("android.media.metadata.ART", numA0v);
        r4.put("android.media.metadata.ART_URI", 1);
        r4.put("android.media.metadata.ALBUM_ART", numA0v);
        r4.put("android.media.metadata.ALBUM_ART_URI", 1);
        Integer numA0l = 4HW.A0l();
        r4.put("android.media.metadata.USER_RATING", numA0l);
        r4.put("android.media.metadata.RATING", numA0l);
        r4.put("android.media.metadata.DISPLAY_TITLE", 1);
        r4.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        r4.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        r4.put("android.media.metadata.DISPLAY_ICON", numA0v);
        r4.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        r4.put("android.media.metadata.MEDIA_ID", 1);
        r4.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        r4.put("android.media.metadata.MEDIA_URI", 1);
        r4.put("android.media.metadata.ADVERTISEMENT", 0);
        r4.put("android.media.metadata.DOWNLOAD_STATUS", 0);
        CREATOR = new C5407Mnr(0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.A00);
    }
}
