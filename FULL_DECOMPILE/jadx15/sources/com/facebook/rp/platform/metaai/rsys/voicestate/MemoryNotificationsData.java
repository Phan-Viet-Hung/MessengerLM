package com.facebook.rp.platform.metaai.rsys.voicestate;

import X.0SF;
import X.18o;
import X.4HW;
import X.csz;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MemoryNotificationsData extends DataClassSuper {

    @SerializedName("admin_text")
    public final String adminText;

    @SerializedName("cta_text")
    public final String ctaText;

    @SerializedName("cta_url")
    public final String ctaUrl;

    @SerializedName("identifier")
    public final String identifier;

    public MemoryNotificationsData(String str, String str2, String str3, String str4) {
        this.adminText = str;
        this.ctaText = str2;
        this.ctaUrl = str3;
        this.identifier = str4;
    }

    public static /* synthetic */ MemoryNotificationsData copy$default(MemoryNotificationsData memoryNotificationsData, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = memoryNotificationsData.adminText;
        }
        if ((i & 2) != 0) {
            str2 = memoryNotificationsData.ctaText;
        }
        if ((i & 4) != 0) {
            str3 = memoryNotificationsData.ctaUrl;
        }
        if ((i & 8) != 0) {
            str4 = memoryNotificationsData.identifier;
        }
        return new MemoryNotificationsData(str, str2, str3, str4);
    }

    public final String component1() {
        return this.adminText;
    }

    public final String component2() {
        return this.ctaText;
    }

    public final String component3() {
        return this.ctaUrl;
    }

    public final String component4() {
        return this.identifier;
    }

    public final MemoryNotificationsData copy(String str, String str2, String str3, String str4) {
        return new MemoryNotificationsData(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MemoryNotificationsData) {
                MemoryNotificationsData memoryNotificationsData = (MemoryNotificationsData) obj;
                if (!csz.areEqual(this.adminText, memoryNotificationsData.adminText) || !csz.areEqual(this.ctaText, memoryNotificationsData.ctaText) || !csz.areEqual(this.ctaUrl, memoryNotificationsData.ctaUrl) || !csz.areEqual(this.identifier, memoryNotificationsData.identifier)) {
                }
            }
            return false;
        }
        return true;
    }

    public final String getAdminText() {
        return this.adminText;
    }

    public final String getCtaText() {
        return this.ctaText;
    }

    public final String getCtaUrl() {
        return this.ctaUrl;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public int hashCode() {
        return (((((18o.A03(this.adminText) * 31) + 18o.A03(this.ctaText)) * 31) + 18o.A03(this.ctaUrl)) * 31) + 4HW.A07(this.identifier);
    }

    public String toString() {
        return 0SF.A1H("MemoryNotificationsData(adminText=", this.adminText, ", ctaText=", this.ctaText, ", ctaUrl=", this.ctaUrl, ", identifier=", this.identifier, ")");
    }
}
