package com.facebook.rp.platform.metaai.rsys.voicestate;

import X.0SF;
import X.18o;
import X.4HW;
import X.csz;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ReelsData extends DataClassSuper {

    @SerializedName("author")
    public final String author;

    @SerializedName("avatar_url")
    public final String profilePictureUrl;

    @SerializedName("reels_url")
    public final String reelsUrl;

    @SerializedName("thumbnail_url")
    public final String thumbnailUrl;

    public ReelsData(String str, String str2, String str3, String str4) {
        this.reelsUrl = str;
        this.thumbnailUrl = str2;
        this.author = str3;
        this.profilePictureUrl = str4;
    }

    public static /* synthetic */ ReelsData copy$default(ReelsData reelsData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = reelsData.reelsUrl;
        }
        if ((i & 2) != 0) {
            str2 = reelsData.thumbnailUrl;
        }
        if ((i & 4) != 0) {
            str3 = reelsData.author;
        }
        if ((i & 8) != 0) {
            str4 = reelsData.profilePictureUrl;
        }
        return new ReelsData(str, str2, str3, str4);
    }

    public final String component1() {
        return this.reelsUrl;
    }

    public final String component2() {
        return this.thumbnailUrl;
    }

    public final String component3() {
        return this.author;
    }

    public final String component4() {
        return this.profilePictureUrl;
    }

    public final ReelsData copy(String str, String str2, String str3, String str4) {
        return new ReelsData(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ReelsData) {
                ReelsData reelsData = (ReelsData) obj;
                if (!csz.areEqual(this.reelsUrl, reelsData.reelsUrl) || !csz.areEqual(this.thumbnailUrl, reelsData.thumbnailUrl) || !csz.areEqual(this.author, reelsData.author) || !csz.areEqual(this.profilePictureUrl, reelsData.profilePictureUrl)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getAuthor() {
        return this.author;
    }

    public final String getProfilePictureUrl() {
        return this.profilePictureUrl;
    }

    public final String getReelsUrl() {
        return this.reelsUrl;
    }

    public final String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public int hashCode() {
        return (((((18o.A03(this.reelsUrl) * 31) + 18o.A03(this.thumbnailUrl)) * 31) + 18o.A03(this.author)) * 31) + 4HW.A07(this.profilePictureUrl);
    }

    public String toString() {
        return 0SF.A1H("ReelsData(reelsUrl=", this.reelsUrl, ", thumbnailUrl=", this.thumbnailUrl, ", author=", this.author, ", profilePictureUrl=", this.profilePictureUrl, ")");
    }
}
