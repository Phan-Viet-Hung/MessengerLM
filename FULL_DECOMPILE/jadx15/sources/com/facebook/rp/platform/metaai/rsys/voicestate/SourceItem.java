package com.facebook.rp.platform.metaai.rsys.voicestate;

import X.002;
import X.0SF;
import X.18k;
import X.18m;
import X.18o;
import X.4HV;
import X.csz;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class SourceItem extends DataClassSuper {

    @SerializedName("favicon_url")
    public final String faviconUrl;

    @SerializedName("subtitle")
    public final String subtitle;

    @SerializedName("title")
    public final String title;

    @SerializedName("url")
    public final String url;

    public SourceItem(String str, String str2, String str3, String str4) {
        18m.A1A(str, str2, str3);
        this.url = str;
        this.title = str2;
        this.subtitle = str3;
        this.faviconUrl = str4;
    }

    public static /* synthetic */ SourceItem copy$default(SourceItem sourceItem, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = sourceItem.url;
        }
        if ((i & 2) != 0) {
            str2 = sourceItem.title;
        }
        if ((i & 4) != 0) {
            str3 = sourceItem.subtitle;
        }
        if ((i & 8) != 0) {
            str4 = sourceItem.faviconUrl;
        }
        18m.A1A(str, str2, str3);
        return new SourceItem(str, str2, str3, str4);
    }

    public final String component1() {
        return this.url;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.subtitle;
    }

    public final String component4() {
        return this.faviconUrl;
    }

    public final SourceItem copy(String str, String str2, String str3, String str4) {
        18m.A1A(str, str2, str3);
        return new SourceItem(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof SourceItem) {
                SourceItem sourceItem = (SourceItem) obj;
                if (!csz.areEqual(this.url, sourceItem.url) || !csz.areEqual(this.title, sourceItem.title) || !csz.areEqual(this.subtitle, sourceItem.subtitle) || !csz.areEqual(this.faviconUrl, sourceItem.faviconUrl)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getFaviconUrl() {
        return this.faviconUrl;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return 002.A06(this.subtitle, 002.A06(this.title, 18k.A0A(this.url))) + 18o.A03(this.faviconUrl);
    }

    public String toString() {
        return 0SF.A1H("SourceItem(url=", this.url, ", title=", this.title, ", subtitle=", this.subtitle, 4HV.A00(859), this.faviconUrl, ")");
    }
}
