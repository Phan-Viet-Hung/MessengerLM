package app.hushmessenger.extension;

import android.content.Context;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class LinkPlayer {
    static final String FACEBOOK = "Facebook";
    static final String INSTAGRAM = "Instagram";
    static final String KEY = "link_player";
    static final String TIKTOK = "TikTok";
    static final String YOUTUBE = "YouTube";
    static final String YOUTUBE_FALLBACK_HOST = "https://www.youtube.com";
    static final String YOUTUBE_HOST = "https://www.youtube-nocookie.com";
    private static final Pattern YOUTUBE_ID = Pattern.compile("[A-Za-z0-9_-]{11}");
    private static final Pattern TIKTOK_ID = Pattern.compile("[0-9]{6,25}");
    private static final Pattern INSTAGRAM_CODE = Pattern.compile("[A-Za-z0-9_-]{5,30}");
    private static final Pattern FACEBOOK_ID = Pattern.compile("[0-9]{6,25}");
    private static final Pattern FACEBOOK_SHARE = Pattern.compile("[A-Za-z0-9_-]{5,40}");

    private LinkPlayer() {
    }

    static final class Embed {
        final String fallbackPage;
        final String host;
        final boolean ownControls;
        final String page;
        final String platform;

        Embed(String str, String str2, String str3, String str4, boolean z) {
            this.platform = str;
            this.page = str2;
            this.host = str3;
            this.fallbackPage = str4;
            this.ownControls = z;
        }
    }

    static String host(Uri uri) {
        String host = uri == null ? null : uri.getHost();
        if (host == null) {
            return "";
        }
        String lowerCase = host.toLowerCase(Locale.ROOT);
        String[] strArr = {"www.", "m.", "web.", "mobile."};
        for (int i = 0; i < 4; i++) {
            String str = strArr[i];
            if (lowerCase.startsWith(str)) {
                return lowerCase.substring(str.length());
            }
        }
        return lowerCase;
    }

    private static List<String> segments(Uri uri) {
        String path = uri == null ? null : uri.getPath();
        if (path == null || path.isEmpty()) {
            return Collections.emptyList();
        }
        String[] strArrSplit = path.split("/");
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str : strArrSplit) {
            if (!str.isEmpty()) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    private static String query(Uri uri, String str) {
        try {
            return uri.getQueryParameter(str);
        } catch (RuntimeException e) {
            return null;
        }
    }

    private static boolean matches(Pattern pattern, String str) {
        return str != null && pattern.matcher(str).matches();
    }

    static Embed embedFor(Uri uri) {
        String scheme;
        if (uri == null || (scheme = uri.getScheme()) == null || (!scheme.equalsIgnoreCase("http") && !scheme.equalsIgnoreCase("https"))) {
            return null;
        }
        String strHost = host(uri);
        List<String> listSegments = segments(uri);
        if (strHost.equals("youtube.com") || strHost.equals("music.youtube.com")) {
            return youtube(listSegments, query(uri, "v"));
        }
        if (strHost.equals("youtu.be")) {
            return youtube(Collections.emptyList(), listSegments.isEmpty() ? null : listSegments.get(0));
        }
        if (strHost.equals("tiktok.com")) {
            return tiktok(listSegments);
        }
        if (strHost.equals("instagram.com") || strHost.equals("instagr.am")) {
            return instagram(listSegments);
        }
        if (!strHost.equals("facebook.com") && !strHost.equals("fb.com")) {
            return null;
        }
        return facebook(uri, listSegments);
    }

    private static Embed youtube(List<String> list, String str) {
        if (str == null && list.size() >= 2 && Arrays.asList("shorts", "live", "embed", "v").contains(list.get(0))) {
            str = list.get(1);
        }
        if (!matches(YOUTUBE_ID, str)) {
            return null;
        }
        String str2 = "/embed/" + str + "?enablejsapi=1&playsinline=1&controls=0&rel=0&modestbranding=1&fs=0&disablekb=1";
        return new Embed(YOUTUBE, YOUTUBE_HOST + str2, YOUTUBE_HOST, YOUTUBE_FALLBACK_HOST + str2, true);
    }

    private static Embed tiktok(List<String> list) {
        String strReplace;
        if (list.size() >= 3 && list.get(0).startsWith("@") && list.get(1).equals("video")) {
            strReplace = list.get(2);
        } else {
            strReplace = (list.size() < 2 || !list.get(0).equals("v")) ? null : list.get(1).replace(".html", "");
        }
        if (matches(TIKTOK_ID, strReplace)) {
            return new Embed(TIKTOK, "https://www.tiktok.com/embed/v2/" + strReplace, "https://www.tiktok.com", null, false);
        }
        return null;
    }

    private static Embed instagram(List<String> list) {
        if (list.size() >= 2) {
            if (!Arrays.asList("p", "reel", "reels", "tv").contains(list.get(0)) || !matches(INSTAGRAM_CODE, list.get(1))) {
                return null;
            }
            return new Embed(INSTAGRAM, "https://www.instagram.com/" + (list.get(0).equals("reels") ? "reel" : list.get(0)) + "/" + list.get(1) + "/embed/", "https://www.instagram.com", null, false);
        }
        return null;
    }

    private static Embed facebook(Uri uri, List<String> list) {
        boolean zMatches = false;
        if (!list.isEmpty() && list.get(0).equals("watch")) {
            zMatches = matches(FACEBOOK_ID, query(uri, "v"));
        } else if (list.size() >= 2 && list.get(0).equals("reel")) {
            zMatches = matches(FACEBOOK_ID, list.get(1));
        } else if (list.size() >= 2 && list.get(0).equals("videos")) {
            zMatches = matches(FACEBOOK_ID, list.get(1));
        } else if (list.size() >= 3 && list.get(1).equals("videos")) {
            zMatches = matches(FACEBOOK_ID, list.get(2));
        } else if (list.size() >= 3 && list.get(0).equals("share") && Arrays.asList("v", "r").contains(list.get(1))) {
            zMatches = matches(FACEBOOK_SHARE, list.get(2));
        }
        if (!zMatches) {
            return null;
        }
        return new Embed(FACEBOOK, "https://www.facebook.com/plugins/video.php?href=" + Uri.encode(uri.toString()) + "&show_text=false&autoplay=true", "https://www.facebook.com", null, false);
    }

    static boolean play(Context context, Uri uri) {
        Embed embedEmbedFor = embedFor(uri);
        if (embedEmbedFor == null) {
            return false;
        }
        return LinkPlayerSheet.show(context, uri, embedEmbedFor);
    }
}
