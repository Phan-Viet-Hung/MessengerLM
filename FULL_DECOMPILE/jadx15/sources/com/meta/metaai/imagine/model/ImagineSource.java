package com.meta.metaai.imagine.model;

import X.18l;
import X.39G;
import X.C5409Mnt;
import X.csz;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineSource implements Parcelable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ ImagineSource[] A01;
    public static final ImagineSource A02;
    public static final ImagineSource A03;
    public static final ImagineSource A04;
    public static final ImagineSource A05;
    public static final ImagineSource A06;
    public static final ImagineSource A07;
    public static final ImagineSource A08;
    public static final ImagineSource A09;
    public static final ImagineSource A0A;
    public static final ImagineSource A0B;
    public static final ImagineSource A0C;
    public static final ImagineSource A0D;
    public static final ImagineSource A0E;
    public static final ImagineSource A0F;
    public static final ImagineSource A0G;
    public static final ImagineSource A0H;
    public static final ImagineSource A0I;
    public static final ImagineSource A0J;
    public static final ImagineSource A0K;
    public static final ImagineSource A0L;
    public static final ImagineSource A0M;
    public static final ImagineSource A0N;
    public static final ImagineSource A0O;
    public static final ImagineSource A0P;
    public static final ImagineSource A0Q;
    public static final ImagineSource A0R;
    public static final ImagineSource A0S;
    public static final ImagineSource A0T;
    public static final ImagineSource A0U;
    public static final ImagineSource A0V;
    public static final ImagineSource A0W;
    public static final ImagineSource A0X;
    public static final ImagineSource A0Y;
    public static final ImagineSource A0Z;
    public static final ImagineSource A0a;
    public static final ImagineSource A0b;
    public static final ImagineSource A0c;
    public static final ImagineSource A0d;
    public static final ImagineSource A0e;
    public static final ImagineSource A0f;
    public static final Parcelable.Creator CREATOR;
    public final String value;

    static {
        ImagineSource imagineSourceA00 = A00("FB_STORY", "FbStory", 0);
        A05 = imagineSourceA00;
        ImagineSource imagineSourceA01 = A00("FB_BIRTHDAY_CENTER", "FbBirthdayCenter", 1);
        ImagineSource imagineSourceA02 = A00("BIZ_APP_FEED_SPROUT", "BizAppFeedSprout", 2);
        ImagineSource imagineSourceA03 = A00("IG_STORY", "IgStory", 3);
        ImagineSource imagineSourceA04 = A00("IG_PROFILE", "IgProfile", 4);
        ImagineSource imagineSourceA05 = A00("IG_CALLING", "IgCalling", 5);
        ImagineSource imagineSourceA06 = A00("IG_COMPOSER_OVERFLOW", "IgComposerOverflow", 6);
        ImagineSource imagineSourceA07 = A00("IG_GROUP_CHAT_IMAGE", "IgGroupChatImage", 7);
        ImagineSource imagineSourceA08 = A00("IG_STICKER_TRAY", "IgStickerTray", 8);
        ImagineSource imagineSourceA09 = A00("IG_IMAGINE_CREATE_MUSTACHE", "IgImagineCreateMustache", 9);
        ImagineSource imagineSourceA010 = A00("IG_MEMU_IN_FEED_IMAGINE_YOURSELF_MUSTACHE", "IgMemuInFeedImagineYourselfMustache", 10);
        ImagineSource imagineSourceA011 = A00("IG_MEMU_IN_FEED_STORY_MIMICRY", "IgMemuInFeedStoryMimicry", 11);
        ImagineSource imagineSourceA012 = A00("IG_EDIT_WITH_AI_MUSTACHE", "IgEditWithAiMustache", 12);
        A0E = imagineSourceA012;
        ImagineSource imagineSourceA013 = A00("IG_EDIT_WITH_AI_LONG_PRESS_FOR_IMAGINE_IMAGE", "IgEditWithAiLongPressForImagineImage", 13);
        A0A = imagineSourceA013;
        ImagineSource imagineSourceA014 = A00("IG_EDIT_WITH_AI_LONG_PRESS_FOR_USER_IMAGE", "IgEditWithAiLongPressForUserImage", 14);
        A0B = imagineSourceA014;
        ImagineSource imagineSourceA015 = A00("IG_EDIT_WITH_AI_MEDIA_VIEWER_FOR_IMAGINE_IMAGE", "IgEditWithAiMediaViewerForImagineImage", 15);
        A0C = imagineSourceA015;
        ImagineSource imagineSourceA016 = A00("IG_EDIT_WITH_AI_MEDIA_VIEWER_FOR_USER_IMAGE", "IgEditWithAiMediaViewerForUserImage", 16);
        A0D = imagineSourceA016;
        ImagineSource imagineSourceA017 = A00("IG_RESTYLE_PLUS_IN_THREAD_PILL_FOR_USER_IMAGE", "IgRestylePlusInThreadPillForUserImage", 17);
        A0F = imagineSourceA017;
        ImagineSource imagineSourceA018 = A00("IG_IMAGINE_THIS_LONG_PRESS", "IgImagineThisLongPress", 18);
        ImagineSource imagineSourceA019 = A00("IG_DIRECT_CELEBRATION_INTENT", "IgDirectCelebrationIntent", 19);
        ImagineSource imagineSourceA020 = A00("IG_META_AI_INTENT_DETECTION_MUSTACHE", "IgMetaAIIntentDetectionMustache", 20);
        ImagineSource imagineSourceA021 = A00("IG_COMPOSER_GALLERY", "IgComposerGallery", 21);
        ImagineSource imagineSourceA022 = A00("IG_AI_STUDIO_SCENE_CREATION", "IgAiStudioSceneCreation", 22);
        ImagineSource imagineSourceA023 = A00("IG_FACESWAP", "IgFaceswap", 23);
        ImagineSource imagineSourceA024 = A00("MSGR_STORY", "MsgrStory", 24);
        A0e = imagineSourceA024;
        ImagineSource imagineSourceA025 = A00("FB_FEED_SPROUT", "FbFeedSprout", 25);
        ImagineSource imagineSourceA026 = A00("FB_FEED_REWRITE_TRAY", "FbFeedRewriteTray", 26);
        ImagineSource imagineSourceA027 = A00("FB_FEED_SATP_BACKGROUND_PICKER", "FbFeedSatpBackgroundPicker", 27);
        ImagineSource imagineSourceA028 = A00("MSGR_INTERNAL_SETTINGS", "MsgrInternalSettings", 28);
        A0W = imagineSourceA028;
        ImagineSource imagineSourceA029 = A00("MSGR_CALLING", "MsgrCalling", 29);
        A0I = imagineSourceA029;
        ImagineSource imagineSourceA030 = A00("MSGR_COMPOSER_BUTTON", "MsgrComposerButton", 30);
        A0L = imagineSourceA030;
        ImagineSource imagineSourceA031 = A00("MSGR_COMPOSER_GALLERY", "MsgrComposerGallery", 31);
        A0M = imagineSourceA031;
        ImagineSource imagineSourceA032 = A00("MSGR_COMPOSER_OVERFLOW", "MsgrComposerOverflow", 32);
        A0P = imagineSourceA032;
        ImagineSource imagineSourceA033 = A00("MSGR_COMPOSER_LONG_PRESS_FOR_BOT_IMAGE", "MsgrComposerLongPressForBotImage", 33);
        A0N = imagineSourceA033;
        ImagineSource imagineSourceA034 = A00("MSGR_COMPOSER_LONG_PRESS_FOR_USER_IMAGE", "MsgrComposerLongPressForUserImage", 34);
        A0O = imagineSourceA034;
        ImagineSource imagineSourceA035 = A00("MSGR_GROUP_CHAT_IMAGE", "MsgrGroupChatImage", 35);
        A0S = imagineSourceA035;
        ImagineSource imagineSourceA036 = A00("MSGR_MUSTACHE_NUX", "MsgrMustacheNux", 36);
        A0a = imagineSourceA036;
        ImagineSource imagineSourceA037 = A00("FB_MUSTACHE_NUX", "FbMustacheNux", 37);
        ImagineSource imagineSourceA038 = A00("MSGR_MEDIA_VIEWER_FOR_BOT_IMAGE", "MsgrMediaViewerForBotImage", 38);
        A0Y = imagineSourceA038;
        ImagineSource imagineSourceA039 = A00("MSGR_MEDIA_VIEWER_FOR_USER_IMAGE", "MsgrMediaViewerForUserImage", 39);
        A0Z = imagineSourceA039;
        ImagineSource imagineSourceA040 = A00("MSGR_AI_CARD", "MsgrAiCard", 40);
        A0G = imagineSourceA040;
        ImagineSource imagineSourceA041 = A00("FB_COMMENTS", "FbComments", 41);
        ImagineSource imagineSourceA042 = A00("FB_FAN_CHALLENGE", "FbFanChallenge", 42);
        ImagineSource imagineSourceA043 = A00("FOA_NATIVE_PLAYGROUND", "FOANativePlayground", 43);
        A06 = imagineSourceA043;
        ImagineSource imagineSourceA044 = A00("FB_FEED_CTA_PROFILE", "FbFeedCTAProfile", 44);
        ImagineSource imagineSourceA045 = A00("FB_FEED_CTA_COMPOSER", "FbFeedCTAProfile", 45);
        ImagineSource imagineSourceA046 = A00("BLOKS", "Bloks", 46);
        A02 = imagineSourceA046;
        ImagineSource imagineSourceA047 = A00("FB_PROFILE_COVER_PHOTO", "FbProfileCoverPhoto", 47);
        ImagineSource imagineSourceA048 = A00("FB_PROFILE_PHOTO", "FbProfilePhoto", 48);
        ImagineSource imagineSourceA049 = A00("FB_FEED_MIMICRY_CHIP", "FbFeedMimicryChip", 49);
        ImagineSource imagineSourceA050 = A00("FB_MEDIA_GALLERY", "FbMediaGallery", 50);
        A03 = imagineSourceA050;
        ImagineSource imagineSourceA051 = A00("FB_STORIES_VIEWER_ATTRIBUTION", "FbStoriesViewerAttribution", 51);
        A04 = imagineSourceA051;
        ImagineSource imagineSourceA052 = A00("FB_STORIES_MIDCARD", "FbStoriesMidcard", 52);
        ImagineSource imagineSourceA053 = A00("FB_STORIES_BACKDROP", "FbStoriesBackdrop", 53);
        ImagineSource imagineSourceA054 = A00("MSGR_IMAGINE_LONG_PRESS", "MsgrImagineLongPress", 54);
        A0T = imagineSourceA054;
        ImagineSource imagineSourceA055 = A00("MSGR_IMAGINE_MUSTACHE_NUX", "MsgrImagineMustacheNux", 55);
        A0U = imagineSourceA055;
        ImagineSource imagineSourceA056 = A00("FB_STORIES_TRY_IMAGINE_STICKER", "FbStoriesTryImagineSticker", 56);
        ImagineSource imagineSourceA057 = A00("MSGR_STANDALONE_COMMUNITY_PHOTO", "MsgrStandaloneCommunityImage", 57);
        A0d = imagineSourceA057;
        ImagineSource imagineSourceA058 = A00("FB_AD", "FbAd", 58);
        ImagineSource imagineSourceA059 = A00("FB_AD_STORY", "FbAdStory", 59);
        ImagineSource imagineSourceA060 = A00("SLV_GALLERY", "SlvGallery", 60);
        ImagineSource imagineSourceA061 = A00("MSGR_AI_STUDIO_AVATAR_IMAGE", "MsgrAiStudioAvatarImage", 61);
        A0H = imagineSourceA061;
        ImagineSource imagineSourceA062 = A00("MSGR_MEDIA_EDITOR", "MsgrMediaEditor", 62);
        A0X = imagineSourceA062;
        ImagineSource imagineSourceA063 = A00("FB_AI_CHARACTER_CONTENT", "FBAiCharacterContent", 63);
        ImagineSource imagineSourceA064 = A00("FB_AI_CHARACTERS_STYLES_SELECTION", "FBAiCharactersStylesSelection", 64);
        ImagineSource imagineSourceA065 = A00("IG_CANVAS_INSPIRATION_COMPOSER", "IgCanvasInspirationComposer", 65);
        A09 = imagineSourceA065;
        ImagineSource imagineSourceA066 = A00("MSGR_CANVAS_INSPIRATION_COMPOSER", "MsgrCanvasInspirationComposer", 66);
        A0K = imagineSourceA066;
        ImagineSource imagineSourceA067 = A00("IG_CANVAS_CREATE_LONG_PRESS", "IgCanvasCreateLongPress", 67);
        A08 = imagineSourceA067;
        ImagineSource imagineSourceA068 = A00("MSGR_CANVAS_CREATE_LONG_PRESS", "MsgrCanvasCreateLongPress", 68);
        A0J = imagineSourceA068;
        ImagineSource imagineSourceA069 = A00("WHATSAPP", "Whatsapp", 69);
        A0f = imagineSourceA069;
        ImagineSource imagineSourceA070 = A00("MSGR_PHOTO_MESSAGE_SIDE_ENTRY_FOR_BOT_IMAGE", "MsgrPhotoMessageSideEntryForBotImage", 70);
        A0b = imagineSourceA070;
        ImagineSource imagineSourceA071 = A00("MSGR_PHOTO_MESSAGE_SIDE_ENTRY_FOR_USER_IMAGE", "MsgrPhotoMessageSideEntryForUserImage", 71);
        A0c = imagineSourceA071;
        ImagineSource imagineSourceA072 = A00("MSGR_DETERMINISTIC_ENTRYPOINT", "MsgrDeterministicEntrypoint", 72);
        A0Q = imagineSourceA072;
        ImagineSource imagineSourceA073 = A00("IG_AI_CHARACTER_PROFILE_PICTURE_EDIT", "IgAiCharacterProfilePictureEdit", 73);
        ImagineSource imagineSourceA074 = A00("MSGR_EDIT_MUSTACHE_NUX", "MsgrEditMustacheNux", 74);
        A0R = imagineSourceA074;
        ImagineSource imagineSourceA075 = A00("MSGR_IMAGINE_UPSELL_ADMIN_TEXT", "MsgrImagineUpsellAdminText", 75);
        A0V = imagineSourceA075;
        ImagineSource imagineSourceA076 = A00("SLV_CHARACTERS", "SlvCharacters", 76);
        ImagineSource imagineSourceA077 = A00("SLV_WEARABLES_LIGHTBOX", "SlvWearablesLightbox", 77);
        ImagineSource imagineSourceA078 = A00("SLV_COMPOSER_ATTACHMENT", "SlvComposerAttachment", 78);
        ImagineSource imagineSourceA079 = A00("SLV_COMPOSER_CAMERA_ATTACHMENT", "SlvComposerCameraAttachment", 79);
        ImagineSource imagineSourceA080 = A00("SLV_WEARABLES_COMPOSE_LIGHTBOX", "SlvWearablesComposeLightbox", 80);
        ImagineSource imagineSourceA081 = A00("SLV_IN_THREAD_LIGHTBOX", "SlvInThreadLightbox", 81);
        ImagineSource imagineSourceA082 = A00("SLV_IN_RESPONSE_TOOLBAR", "SlvInResponseToolbar", 82);
        ImagineSource imagineSourceA083 = A00("SLV_DEEPLINK", "SlvDeeplink", 83);
        ImagineSource imagineSourceA084 = A00("SLV_REMIX", "SlvRemix", 84);
        ImagineSource imagineSourceA085 = A00("IG_AI_STUDIO_AVATAR_IMAGE", "IgAiStudioAvatarImage", 85);
        A07 = imagineSourceA085;
        ImagineSource imagineSourceA086 = A00("SLV_CONVERSATION_STARTER", "SlvConversationStarter", 86);
        ImagineSource imagineSourceA087 = A00("SLV_CONVERSATION_STARTER_IN_PROMPT_RESPONSE", "SilverstoneConversationStarterInPromptResponse", 87);
        ImagineSource imagineSourceA088 = A00("SLV_NOTIFICATION", "SlvNotification", 88);
        ImagineSource imagineSourceA089 = A00("IG_CONNECT_2025_DEEPLINK", "IgConnect2025Deeplink", 89);
        ImagineSource imagineSourceA090 = A00("VIBES_LIGHTBOX", "VibesLightbox", 90);
        ImagineSource imagineSourceA091 = A00("VIBES_V2V_RESTYLE_MIDCARD", "VibesV2VRestyleMidcard", 91);
        ImagineSource imagineSourceA092 = A00("VIBES_CONVERSATION_STARTER", "VibesConversationStarter", 92);
        ImagineSource imagineSourceA093 = A00("VIBES_REMIX", "VibesRemix", 93);
        ImagineSource imagineSourceA094 = A00("VIBES_OS_SHARE_SHEET", "VibesOsShareSheet", 94);
        ImagineSource imagineSourceA095 = A00("FB_REMIX_NOTIFICATION", "FbRemixNotification", 95);
        ImagineSource imagineSourceA096 = A00("FB_STORIES_AI_TEXT_RESTYLE", "FbStoriesAiTextRestyle", 96);
        ImagineSource imagineSourceA097 = A00("UNKNOWN", "Unknown", 97);
        ImagineSource[] imagineSourceArr = new ImagineSource[98];
        System.arraycopy(new ImagineSource[]{imagineSourceA00, imagineSourceA01, imagineSourceA02, imagineSourceA03, imagineSourceA04, imagineSourceA05, imagineSourceA06, imagineSourceA07, imagineSourceA08, imagineSourceA09, imagineSourceA010, imagineSourceA011, imagineSourceA012, imagineSourceA013, imagineSourceA014, imagineSourceA015, imagineSourceA016, imagineSourceA017, imagineSourceA018, imagineSourceA019, imagineSourceA020, imagineSourceA021, imagineSourceA022, imagineSourceA023, imagineSourceA024, imagineSourceA025, imagineSourceA026}, 0, imagineSourceArr, 0, 27);
        System.arraycopy(new ImagineSource[]{imagineSourceA027, imagineSourceA028, imagineSourceA029, imagineSourceA030, imagineSourceA031, imagineSourceA032, imagineSourceA033, imagineSourceA034, imagineSourceA035, imagineSourceA036, imagineSourceA037, imagineSourceA038, imagineSourceA039, imagineSourceA040, imagineSourceA041, imagineSourceA042, imagineSourceA043, imagineSourceA044, imagineSourceA045, imagineSourceA046, imagineSourceA047, imagineSourceA048, imagineSourceA049, imagineSourceA050, imagineSourceA051, imagineSourceA052, imagineSourceA053}, 0, imagineSourceArr, 27, 27);
        System.arraycopy(new ImagineSource[]{imagineSourceA054, imagineSourceA055, imagineSourceA056, imagineSourceA057, imagineSourceA058, imagineSourceA059, imagineSourceA060, imagineSourceA061, imagineSourceA062, imagineSourceA063, imagineSourceA064, imagineSourceA065, imagineSourceA066, imagineSourceA067, imagineSourceA068, imagineSourceA069, imagineSourceA070, imagineSourceA071, imagineSourceA072, imagineSourceA073, imagineSourceA074, imagineSourceA075, imagineSourceA076, imagineSourceA077, imagineSourceA078, imagineSourceA079, imagineSourceA080}, 0, imagineSourceArr, 54, 27);
        System.arraycopy(new ImagineSource[]{imagineSourceA081, imagineSourceA082, imagineSourceA083, imagineSourceA084, imagineSourceA085, imagineSourceA086, imagineSourceA087, imagineSourceA088, imagineSourceA089, imagineSourceA090, imagineSourceA091, imagineSourceA092, imagineSourceA093, imagineSourceA094, imagineSourceA095, imagineSourceA096, imagineSourceA097}, 0, imagineSourceArr, 81, 17);
        A01 = imagineSourceArr;
        A00 = 39G.A00(imagineSourceArr);
        CREATOR = C5409Mnt.A02(91);
    }

    public ImagineSource(String str, int i, String str2) {
        super(str, i);
        this.value = str2;
    }

    public static ImagineSource A00(String str, String str2, int i) {
        return new ImagineSource(str, i, str2);
    }

    public static ImagineSource valueOf(String str) {
        return (ImagineSource) Enum.valueOf(ImagineSource.class, str);
    }

    public static ImagineSource[] values() {
        return (ImagineSource[]) A01.clone();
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
