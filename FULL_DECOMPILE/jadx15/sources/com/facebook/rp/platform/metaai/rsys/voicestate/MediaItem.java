package com.facebook.rp.platform.metaai.rsys.voicestate;

import X.18k;
import X.18o;
import X.AbstractC1600L6t;
import X.csz;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MediaItem extends DataClassSuper {

    @SerializedName("url")
    public final String url;

    @SerializedName("url_fallback")
    public final String urlFallback;

    public MediaItem(String str, String str2) {
        csz.A0n(str);
        this.url = str;
        this.urlFallback = str2;
    }

    public static /* synthetic */ MediaItem copy$default(MediaItem mediaItem, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mediaItem.url;
        }
        if ((i & 2) != 0) {
            str2 = mediaItem.urlFallback;
        }
        csz.A0n(str);
        return new MediaItem(str, str2);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.urlFallback;
    }

    public final MediaItem copy(String str, String str2) {
        csz.A0n(str);
        return new MediaItem(str, str2);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MediaItem) {
                MediaItem mediaItem = (MediaItem) obj;
                if (!csz.areEqual(this.url, mediaItem.url) || !csz.areEqual(this.urlFallback, mediaItem.urlFallback)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrlFallback() {
        return this.urlFallback;
    }

    public int hashCode() {
        return 18k.A0A(this.url) + 18o.A03(this.urlFallback);
    }

    public String toString() {
        return AbstractC1600L6t.A12("MediaItem(url=", this.url, ", urlFallback=", this.urlFallback);
    }
}
