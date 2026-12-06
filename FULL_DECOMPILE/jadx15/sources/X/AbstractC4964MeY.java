package X;

import app.hushmessenger.extension.TonePalette;

/* JADX INFO: renamed from: X.MeY, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public abstract class AbstractC4964MeY {
    public static Integer A00(String str) {
        if (str.equals("FB_COMMENTS_CREATION")) {
            return 0Rv.A00;
        }
        if (str.equals("FB_POST_CREATION")) {
            return 0Rv.A01;
        }
        if (str.equals("FB_POST_CREATION_CAPTIONS")) {
            return 0Rv.A0C;
        }
        if (str.equals("FB_STORIES_CREATION")) {
            return 0Rv.A0N;
        }
        if (str.equals("FB_STORIES_REPLY")) {
            return 0Rv.A0Y;
        }
        if (str.equals("FB_STORIES_TEXT_TOOL")) {
            return 0Rv.A0j;
        }
        if (str.equals("FB_MARKETPLACE_COMPOSER")) {
            return 0Rv.A0u;
        }
        if (str.equals("FB_MARKETPLACE_JOBS_SEEKER_PROFILE_SUMMARY")) {
            return 0Rv.A15;
        }
        if (str.equals("IG_STORIES_CREATION")) {
            return 0Rv.A1G;
        }
        if (str.equals("IG_STORIES_IMAGE_CAPTION")) {
            return 0Rv.A1P;
        }
        if (str.equals("IG_PROFILE_BIO")) {
            return 0Rv.A02;
        }
        if (str.equals("IG_COMMENTS")) {
            return 0Rv.A03;
        }
        if (str.equals("IG_COLD_START_COMMENTS")) {
            return 0Rv.A04;
        }
        if (str.equals("IG_COLD_START_COMMENTS_FEED")) {
            return 0Rv.A05;
        }
        if (str.equals("IG_COLD_START_COMMENTS_STORIES")) {
            return 0Rv.A06;
        }
        if (str.equals("IG_AI_CHARACTERS_CAPTION")) {
            return 0Rv.A07;
        }
        if (str.equals("IG_REELS_CREATION")) {
            return 0Rv.A08;
        }
        if (str.equals("IG_FEED_CREATION")) {
            return 0Rv.A09;
        }
        if (str.equals("FB_VIDEO_CREATION")) {
            return 0Rv.A0A;
        }
        if (str.equals("BLOKS")) {
            return 0Rv.A0B;
        }
        if (str.equals("IG_STORIES_REPLY")) {
            return 0Rv.A0D;
        }
        if (str.equals("IG_DIRECT")) {
            return 0Rv.A0E;
        }
        if (str.equals("MBS_POST_CREATION")) {
            return 0Rv.A0F;
        }
        if (str.equals("MSGR_THREAD")) {
            return 0Rv.A0G;
        }
        if (str.equals("IG_POST_CAPTION")) {
            return 0Rv.A0H;
        }
        if (str.equals("FB_MARKETPLACE_JOBS_EMPLOYER_PROFILE_SUMMARY")) {
            return 0Rv.A0I;
        }
        throw 001.A0O(str);
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case TonePalette.NEUTRAL /* 1 */:
                return "FB_POST_CREATION";
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                return "FB_POST_CREATION_CAPTIONS";
            case 3:
                return "FB_STORIES_CREATION";
            case 4:
                return "FB_STORIES_REPLY";
            case 5:
                return "FB_STORIES_TEXT_TOOL";
            case 6:
                return "FB_MARKETPLACE_COMPOSER";
            case 7:
                return "FB_MARKETPLACE_JOBS_SEEKER_PROFILE_SUMMARY";
            case 8:
                return "IG_STORIES_CREATION";
            case 9:
                return "IG_STORIES_IMAGE_CAPTION";
            case 10:
                return "IG_PROFILE_BIO";
            case 11:
                return "IG_COMMENTS";
            case 12:
                return "IG_COLD_START_COMMENTS";
            case 13:
                return "IG_COLD_START_COMMENTS_FEED";
            case 14:
                return "IG_COLD_START_COMMENTS_STORIES";
            case 15:
                return "IG_AI_CHARACTERS_CAPTION";
            case 16:
                return "IG_REELS_CREATION";
            case 17:
                return "IG_FEED_CREATION";
            case 18:
                return "FB_VIDEO_CREATION";
            case 19:
                return "BLOKS";
            case 20:
                return "IG_STORIES_REPLY";
            case 21:
                return "IG_DIRECT";
            case 22:
                return "MBS_POST_CREATION";
            case 23:
                return "MSGR_THREAD";
            case 24:
                return "IG_POST_CAPTION";
            case 25:
                return "FB_MARKETPLACE_JOBS_EMPLOYER_PROFILE_SUMMARY";
            default:
                return "FB_COMMENTS_CREATION";
        }
    }
}
