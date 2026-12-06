package com.facebook.rp.platform.metaai.rsys.voicestate;

import X.0SF;
import X.18o;
import X.4HW;
import X.C3880M1n;
import X.MIW;
import X.QJX;
import X.csz;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class MetaAiToastModel extends DataClassSuper {

    @Deprecated
    public static final String SUPPORT_CATEGORY = "support";

    @SerializedName("action_label")
    public final String actionLabel;

    @SerializedName("action_url")
    public final String actionUrl;

    @SerializedName("category")
    public final String category;

    @SerializedName("title")
    public final String title;

    public MetaAiToastModel(String str, String str2, String str3, String str4) {
        this.title = str;
        this.actionLabel = str2;
        this.actionUrl = str3;
        this.category = str4;
    }

    public static /* synthetic */ MetaAiToastModel copy$default(MetaAiToastModel metaAiToastModel, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = metaAiToastModel.title;
        }
        if ((i & 2) != 0) {
            str2 = metaAiToastModel.actionLabel;
        }
        if ((i & 4) != 0) {
            str3 = metaAiToastModel.actionUrl;
        }
        if ((i & 8) != 0) {
            str4 = metaAiToastModel.category;
        }
        return new MetaAiToastModel(str, str2, str3, str4);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.actionLabel;
    }

    public final String component3() {
        return this.actionUrl;
    }

    public final String component4() {
        return this.category;
    }

    public final MetaAiToastModel copy(String str, String str2, String str3, String str4) {
        return new MetaAiToastModel(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MetaAiToastModel) {
                MetaAiToastModel metaAiToastModel = (MetaAiToastModel) obj;
                if (!csz.areEqual(this.title, metaAiToastModel.title) || !csz.areEqual(this.actionLabel, metaAiToastModel.actionLabel) || !csz.areEqual(this.actionUrl, metaAiToastModel.actionUrl) || !csz.areEqual(this.category, metaAiToastModel.category)) {
                }
            }
            return false;
        }
        return true;
    }

    public final MIW getAction() {
        String str;
        String str2;
        String str3 = this.title;
        if (str3 == null || QJX.A19(str3) || (str = this.actionLabel) == null || QJX.A19(str) || (str2 = this.actionUrl) == null || QJX.A19(str2) || !SUPPORT_CATEGORY.equals(this.category)) {
            return null;
        }
        C3880M1n c3880M1n = new C3880M1n();
        c3880M1n.A02 = str3;
        c3880M1n.A00 = str;
        c3880M1n.A01 = str2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3880M1n;
    }

    public final String getActionLabel() {
        return this.actionLabel;
    }

    public final String getActionUrl() {
        return this.actionUrl;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return (((((18o.A03(this.title) * 31) + 18o.A03(this.actionLabel)) * 31) + 18o.A03(this.actionUrl)) * 31) + 4HW.A07(this.category);
    }

    public final String invalidActionReason() {
        String str = this.category;
        if (!SUPPORT_CATEGORY.equals(str)) {
            if (str == null) {
                str = "null";
            }
            return 0SF.A0b("unsupported_category=", str);
        }
        String str2 = this.title;
        if (str2 == null || QJX.A19(str2)) {
            return "missing_title";
        }
        String str3 = this.actionLabel;
        if (str3 == null || QJX.A19(str3)) {
            return "missing_action_label";
        }
        String str4 = this.actionUrl;
        return (str4 == null || QJX.A19(str4)) ? "missing_action_url" : "unknown";
    }

    public String toString() {
        return 0SF.A1H("MetaAiToastModel(title=", this.title, ", actionLabel=", this.actionLabel, ", actionUrl=", this.actionUrl, ", category=", this.category, ")");
    }

    public /* synthetic */ MetaAiToastModel(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4);
    }

    public MetaAiToastModel() {
        this(null, null, null, null);
    }
}
