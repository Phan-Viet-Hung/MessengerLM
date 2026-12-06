package com.facebook.rp.platform.metaai.rsys.voicestate;

import X.001;
import X.002;
import X.0SF;
import X.18l;
import X.18n;
import X.18o;
import X.19A;
import X.4de;
import X.Dhg;
import X.MAJ;
import X.MIW;
import X.csz;
import com.facebook.kotlin.compilerplugins.dataclassgenerate.superclass.DataClassSuper;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class VisualCanvas extends DataClassSuper {
    public static final String LINK_ACTION_TYPENAME = "GenAILinkActionPrimitive";
    public static final String NOTIFICATION_ACTION_TYPENAME = "GENAIStreamedPayloadNotificationAction";
    public static final String TAG = "VisualCanvas";
    public static final 19A TIMEOUT_SECONDS_REGEX = Dhg.A0x("(\\d+)\\s+seconds");

    @SerializedName("avatar_animation")
    public final MAJ avatarAnimation;

    @SerializedName("background_animation")
    public final String backgroundAnimation;

    @SerializedName("background_img_url")
    public final String backgroundImageUrl;

    @SerializedName("background_video_url")
    public final String backgroundVideoUrl;

    @SerializedName("current_chapter_index")
    public final Integer currentChapterIndex;

    @SerializedName("current_facts")
    public final Map currentFacts;

    @SerializedName("reset_all")
    public final Boolean resetAll;
    public final transient MIW toastAction;

    @SerializedName("toast")
    public final MetaAiToastModel toastModel;

    @SerializedName("total_chapters")
    public final Integer totalChapters;

    @SerializedName("trigger")
    public final Trigger trigger;

    @SerializedName("uuid")
    public final String uuid;

    public /* synthetic */ VisualCanvas(Trigger trigger, String str, String str2, String str3, String str4, MAJ maj, Integer num, Integer num2, Map map, Boolean bool, MetaAiToastModel metaAiToastModel, MIW miw, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : trigger, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : str4, (i & 32) != 0 ? null : maj, (i & 64) != 0 ? null : num, (i & 128) != 0 ? null : num2, (i & 256) != 0 ? null : map, (i & 512) != 0 ? null : bool, (i & 1024) != 0 ? null : metaAiToastModel, (i & 2048) != 0 ? null : miw);
    }

    public static final VisualCanvas A00(VisualCanvas visualCanvas) {
        MetaAiToastModel metaAiToastModel = visualCanvas.toastModel;
        if (metaAiToastModel != null) {
            MIW action = metaAiToastModel.getAction();
            if (visualCanvas.toastAction == null) {
                if (action != null) {
                    return copy$default(visualCanvas, null, null, null, null, null, null, null, null, null, null, null, action, 2047, null);
                }
                4de.A00.A02(TAG, 0SF.A0b("Ignoring legacy toast model: ", metaAiToastModel.invalidActionReason()));
            }
        }
        return visualCanvas;
    }

    public static /* synthetic */ VisualCanvas copy$default(VisualCanvas visualCanvas, Trigger trigger, String str, String str2, String str3, String str4, MAJ maj, Integer num, Integer num2, Map map, Boolean bool, MetaAiToastModel metaAiToastModel, MIW miw, int i, Object obj) {
        Trigger trigger2 = trigger;
        String str5 = str;
        String str6 = str2;
        String str7 = str3;
        String str8 = str4;
        MAJ maj2 = maj;
        Integer num3 = num;
        Integer num4 = num2;
        Map map2 = map;
        Boolean bool2 = bool;
        MetaAiToastModel metaAiToastModel2 = metaAiToastModel;
        MIW miw2 = miw;
        if ((i & 1) != 0) {
            trigger2 = visualCanvas.trigger;
        }
        if ((i & 2) != 0) {
            str5 = visualCanvas.uuid;
        }
        if ((i & 4) != 0) {
            str6 = visualCanvas.backgroundImageUrl;
        }
        if ((i & 8) != 0) {
            str7 = visualCanvas.backgroundVideoUrl;
        }
        if ((i & 16) != 0) {
            str8 = visualCanvas.backgroundAnimation;
        }
        if ((i & 32) != 0) {
            maj2 = visualCanvas.avatarAnimation;
        }
        if ((i & 64) != 0) {
            num3 = visualCanvas.currentChapterIndex;
        }
        if ((i & 128) != 0) {
            num4 = visualCanvas.totalChapters;
        }
        if ((i & 256) != 0) {
            map2 = visualCanvas.currentFacts;
        }
        if ((i & 512) != 0) {
            bool2 = visualCanvas.resetAll;
        }
        if ((i & 1024) != 0) {
            metaAiToastModel2 = visualCanvas.toastModel;
        }
        if ((i & 2048) != 0) {
            miw2 = visualCanvas.toastAction;
        }
        return new VisualCanvas(trigger2, str5, str6, str7, str8, maj2, num3, num4, map2, bool2, metaAiToastModel2, miw2);
    }

    public final Trigger component1() {
        return this.trigger;
    }

    public final Boolean component10() {
        return this.resetAll;
    }

    public final MetaAiToastModel component11() {
        return this.toastModel;
    }

    public final MIW component12() {
        return this.toastAction;
    }

    public final String component2() {
        return this.uuid;
    }

    public final String component3() {
        return this.backgroundImageUrl;
    }

    public final String component4() {
        return this.backgroundVideoUrl;
    }

    public final String component5() {
        return this.backgroundAnimation;
    }

    public final MAJ component6() {
        return this.avatarAnimation;
    }

    public final Integer component7() {
        return this.currentChapterIndex;
    }

    public final Integer component8() {
        return this.totalChapters;
    }

    public final Map component9() {
        return this.currentFacts;
    }

    public final VisualCanvas copy(Trigger trigger, String str, String str2, String str3, String str4, MAJ maj, Integer num, Integer num2, Map map, Boolean bool, MetaAiToastModel metaAiToastModel, MIW miw) {
        return new VisualCanvas(trigger, str, str2, str3, str4, maj, num, num2, map, bool, metaAiToastModel, miw);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VisualCanvas) {
                VisualCanvas visualCanvas = (VisualCanvas) obj;
                if (!csz.areEqual(this.trigger, visualCanvas.trigger) || !csz.areEqual(this.uuid, visualCanvas.uuid) || !csz.areEqual(this.backgroundImageUrl, visualCanvas.backgroundImageUrl) || !csz.areEqual(this.backgroundVideoUrl, visualCanvas.backgroundVideoUrl) || !csz.areEqual(this.backgroundAnimation, visualCanvas.backgroundAnimation) || this.avatarAnimation != visualCanvas.avatarAnimation || !csz.areEqual(this.currentChapterIndex, visualCanvas.currentChapterIndex) || !csz.areEqual(this.totalChapters, visualCanvas.totalChapters) || !csz.areEqual(this.currentFacts, visualCanvas.currentFacts) || !csz.areEqual(this.resetAll, visualCanvas.resetAll) || !csz.areEqual(this.toastModel, visualCanvas.toastModel) || !csz.areEqual(this.toastAction, visualCanvas.toastAction)) {
                }
            }
            return false;
        }
        return true;
    }

    public final MAJ getAvatarAnimation() {
        return this.avatarAnimation;
    }

    public final String getBackgroundAnimation() {
        return this.backgroundAnimation;
    }

    public final String getBackgroundImageUrl() {
        return this.backgroundImageUrl;
    }

    public final String getBackgroundVideoUrl() {
        return this.backgroundVideoUrl;
    }

    public final Integer getCurrentChapterIndex() {
        return this.currentChapterIndex;
    }

    public final Map getCurrentFacts() {
        return this.currentFacts;
    }

    public final Boolean getResetAll() {
        return this.resetAll;
    }

    public final MIW getToastAction() {
        return this.toastAction;
    }

    public final MetaAiToastModel getToastModel() {
        return this.toastModel;
    }

    public final Integer getTotalChapters() {
        return this.totalChapters;
    }

    public final Trigger getTrigger() {
        return this.trigger;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return (((((((((((((((((((((002.A04(this.trigger) * 31) + 18o.A03(this.uuid)) * 31) + 18o.A03(this.backgroundImageUrl)) * 31) + 18o.A03(this.backgroundVideoUrl)) * 31) + 18o.A03(this.backgroundAnimation)) * 31) + 002.A04(this.avatarAnimation)) * 31) + 002.A04(this.currentChapterIndex)) * 31) + 002.A04(this.totalChapters)) * 31) + 002.A04(this.currentFacts)) * 31) + 002.A04(this.resetAll)) * 31) + 002.A04(this.toastModel)) * 31) + 18l.A04(this.toastAction);
    }

    public String toString() {
        Trigger trigger = this.trigger;
        String str = this.uuid;
        String str2 = this.backgroundImageUrl;
        String str3 = this.backgroundVideoUrl;
        String str4 = this.backgroundAnimation;
        MAJ maj = this.avatarAnimation;
        Integer num = this.currentChapterIndex;
        Integer num2 = this.totalChapters;
        Map map = this.currentFacts;
        Boolean bool = this.resetAll;
        MetaAiToastModel metaAiToastModel = this.toastModel;
        MIW miw = this.toastAction;
        StringBuilder sbA0t = 001.A0t(trigger, "VisualCanvas(trigger=");
        sbA0t.append(", uuid=");
        sbA0t.append(str);
        sbA0t.append(", backgroundImageUrl=");
        sbA0t.append(str2);
        sbA0t.append(", backgroundVideoUrl=");
        sbA0t.append(str3);
        sbA0t.append(", backgroundAnimation=");
        sbA0t.append(str4);
        sbA0t.append(", avatarAnimation=");
        sbA0t.append(maj);
        sbA0t.append(", currentChapterIndex=");
        sbA0t.append(num);
        sbA0t.append(", totalChapters=");
        sbA0t.append(num2);
        sbA0t.append(", currentFacts=");
        sbA0t.append(map);
        sbA0t.append(", resetAll=");
        sbA0t.append(bool);
        sbA0t.append(", toastModel=");
        sbA0t.append(metaAiToastModel);
        return 18n.A0U(miw, ", toastAction=", sbA0t);
    }

    public VisualCanvas(Trigger trigger, String str, String str2, String str3, String str4, MAJ maj, Integer num, Integer num2, Map map, Boolean bool, MetaAiToastModel metaAiToastModel, MIW miw) {
        this.trigger = trigger;
        this.uuid = str;
        this.backgroundImageUrl = str2;
        this.backgroundVideoUrl = str3;
        this.backgroundAnimation = str4;
        this.avatarAnimation = maj;
        this.currentChapterIndex = num;
        this.totalChapters = num2;
        this.currentFacts = map;
        this.resetAll = bool;
        this.toastModel = metaAiToastModel;
        this.toastAction = miw;
    }

    public VisualCanvas() {
        this(null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
