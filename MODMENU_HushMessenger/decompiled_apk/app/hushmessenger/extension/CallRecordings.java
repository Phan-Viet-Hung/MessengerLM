package app.hushmessenger.extension;

import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ClipData;
import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.provider.DocumentsContract;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class CallRecordings {
    private static final String CHANNEL = "hush_call_recordings";
    static final String CHAT_PREFIX = "call_recording_chat_";
    static final String FOLDER = "call_recording_folder";
    static final int FOLDER_ACCESS = 3;
    static final String FORMAT = "call_recording_format";
    static final String KEEP = "call_recording_keep";
    private static final int NOTIFICATION = 193;
    static final String NOTIFY = "call_recording_notify";
    static final String PREFIX = "Call ";
    static final String SCOPE = "call_recording_scope";
    static final String TRACKS = "call_recording_tracks";
    static final List<String> KEEP_CHOICES = Arrays.asList("0", "7", "30", "90");
    static final String TAP = "tap";
    static final String ALL = "all";
    static final String CHOSEN = "chosen";
    static final List<String> SCOPES = Arrays.asList(TAP, ALL, CHOSEN);
    static final String WAV = "wav";
    static final String OGG = "ogg";
    static final List<String> FORMATS = Arrays.asList(WAV, OGG);
    static final String MIXED = "mixed";
    static final String SIDES = "sides";
    static final List<String> TRACK_CHOICES = Arrays.asList(MIXED, SIDES);

    private CallRecordings() {
    }

    static int keepDays() {
        if (Settings.preferences == null) {
            return 0;
        }
        try {
            int i = Integer.parseInt(Settings.preferences.getString(KEEP, "0"));
            if (i <= 0 || i > 365) {
                return 0;
            }
            return i;
        } catch (RuntimeException e) {
            return 0;
        }
    }

    static String formatPicked() {
        String string = Settings.preferences == null ? null : Settings.preferences.getString(FORMAT, WAV);
        return FORMATS.contains(string) ? string : WAV;
    }

    static VoiceMessages.Format format() {
        return (OGG.equals(formatPicked()) && CallOpus.available(channels())) ? VoiceMessages.Format.OGG : VoiceMessages.Format.WAV;
    }

    static String tracksPicked() {
        String string = Settings.preferences == null ? null : Settings.preferences.getString(TRACKS, MIXED);
        return TRACK_CHOICES.contains(string) ? string : MIXED;
    }

    static int channels() {
        return SIDES.equals(tracksPicked()) ? 2 : 1;
    }

    static VoiceMessages.Format formatOf(String str) {
        if (str != null) {
            if (str.endsWith("." + VoiceMessages.Format.OGG.extension)) {
                return VoiceMessages.Format.OGG;
            }
        }
        return VoiceMessages.Format.WAV;
    }

    static Uri folder() {
        String string = Settings.preferences == null ? null : Settings.preferences.getString(FOLDER, "");
        if (string == null || string.isEmpty()) {
            return null;
        }
        try {
            return Uri.parse(string);
        } catch (RuntimeException e) {
            return null;
        }
    }

    static String folderName(Uri uri) {
        String treeDocumentId;
        if (uri == null || (treeDocumentId = DocumentsContract.getTreeDocumentId(uri)) == null || treeDocumentId.isEmpty()) {
            return null;
        }
        int iMax = Math.max(treeDocumentId.lastIndexOf(47), treeDocumentId.lastIndexOf(58));
        String strSubstring = iMax < 0 ? treeDocumentId : treeDocumentId.substring(iMax + 1);
        return strSubstring.isEmpty() ? treeDocumentId : strSubstring;
    }

    static boolean folderChosen(Context context, Uri uri) throws PackageManager.NameNotFoundException {
        Uri uriFolder = folder();
        if (uri != null) {
            try {
                context.getContentResolver().takePersistableUriPermission(uri, FOLDER_ACCESS);
            } catch (RuntimeException e) {
                Settings.hookFailedPrivately("call_recording", "Couldn't hold on to the folder picked", e);
                return false;
            }
        }
        if (Settings.preferences != null) {
            Settings.preferences.edit().putString(FOLDER, uri == null ? "" : uri.toString()).apply();
        }
        if (uriFolder != null && !uriFolder.equals(uri)) {
            try {
                context.getContentResolver().releasePersistableUriPermission(uriFolder, FOLDER_ACCESS);
                return true;
            } catch (RuntimeException e2) {
                return true;
            }
        }
        return true;
    }

    static String scope() {
        String string = Settings.preferences == null ? null : Settings.preferences.getString(SCOPE, TAP);
        return SCOPES.contains(string) ? string : TAP;
    }

    static boolean wants(String str) {
        String strScope = scope();
        if (ALL.equals(strScope)) {
            return true;
        }
        if (!CHOSEN.equals(strScope) || Settings.preferences == null) {
            return false;
        }
        String strRingingChat = QuietCalls.ringingChat();
        if (strRingingChat != null) {
            return Settings.preferences.getBoolean(CHAT_PREFIX + strRingingChat, false);
        }
        if (str == null || str.trim().isEmpty()) {
            return false;
        }
        for (String[] strArr : QuietCalls.recent()) {
            if (strArr[1].equalsIgnoreCase(str.trim())) {
                if (Settings.preferences.getBoolean(CHAT_PREFIX + strArr[0], false)) {
                    return true;
                }
            }
        }
        return false;
    }

    static void saved(Context context, Uri uri, String str) {
        NotificationManager notificationManager;
        if (uri != null) {
            try {
                if (Settings.wouldUse("call_recording") && Settings.preferences != null && Settings.preferences.getBoolean(NOTIFY, false)) {
                    if ((Build.VERSION.SDK_INT < 33 || context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0) && (notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class)) != null) {
                        SettingsText settingsText = new SettingsText(context);
                        NotificationChannel notificationChannel = new NotificationChannel(CHANNEL, settingsText.get("call_recording_saved_channel", new Object[0]), 2);
                        notificationChannel.setShowBadge(false);
                        notificationManager.createNotificationChannel(notificationChannel);
                        String str2 = formatOf(str).mime;
                        Notification.Builder contentIntent = new Notification.Builder(context, CHANNEL).setSmallIcon(R.drawable.stat_sys_download_done).setContentTitle(settingsText.get("call_recording_saved_title", new Object[0])).setContentText(str).setAutoCancel(true).setLocalOnly(true).setCategory("status").setContentIntent(opens(context, 1, play(uri, str2)));
                        Intent aChat = toAChat(context, uri, str2);
                        if (aChat != null) {
                            contentIntent.addAction(new Notification.Action.Builder((Icon) null, settingsText.get("call_recording_send", new Object[0]), opens(context, FOLDER_ACCESS, aChat)).build());
                        }
                        contentIntent.addAction(new Notification.Action.Builder((Icon) null, settingsText.get("call_recording_share", new Object[0]), opens(context, 2, Intent.createChooser(send(uri, str2), str).addFlags(268435456))).build());
                        notificationManager.notify(NOTIFICATION, contentIntent.build());
                    }
                }
            } catch (RuntimeException e) {
                Settings.hookFailedPrivately("call_recording", "Couldn't say the recording was saved", e);
            }
        }
    }

    static Intent play(Uri uri, String str) {
        return new Intent("android.intent.action.VIEW").setDataAndType(uri, str).addFlags(268435457);
    }

    static Intent send(Uri uri, String str) {
        Intent intentAddFlags = new Intent("android.intent.action.SEND").setType(str).putExtra("android.intent.extra.STREAM", uri).addFlags(1);
        intentAddFlags.setClipData(ClipData.newRawUri("", uri));
        return intentAddFlags;
    }

    static Intent toAChat(Context context, Uri uri, String str) {
        Intent intentAddFlags = send(uri, str).setPackage(context.getPackageName()).addFlags(268435456);
        try {
            if (context.getPackageManager().resolveActivity(intentAddFlags, 0) == null) {
                return null;
            }
            return intentAddFlags;
        } catch (RuntimeException e) {
            return null;
        }
    }

    private static PendingIntent opens(Context context, int i, Intent intent) {
        return PendingIntent.getActivity(context, i, intent, 201326592);
    }

    static int clean(Context context, long j) {
        int iKeepDays = keepDays();
        if (iKeepDays <= 0) {
            return 0;
        }
        long millis = j - TimeUnit.DAYS.toMillis(iKeepDays);
        return deleteBefore(context, millis) + deleteFromFolderBefore(context, folder(), millis);
    }

    static int deleteFromFolderBefore(Context context, Uri uri, long j) throws PackageManager.NameNotFoundException {
        int i = 0;
        if (uri == null) {
            return 0;
        }
        try {
            ContentResolver contentResolver = context.getContentResolver();
            Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri));
            ArrayList arrayList = new ArrayList();
            Throwable th = null;
            try {
                Cursor cursorQuery = contentResolver.query(uriBuildChildDocumentsUriUsingTree, new String[]{"document_id", "_display_name", "last_modified"}, null, null, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        try {
                            String string = cursorQuery.getString(1);
                            if (string != null && string.startsWith(PREFIX) && !cursorQuery.isNull(2) && cursorQuery.getLong(2) < j) {
                                arrayList.add(DocumentsContract.buildDocumentUriUsingTree(uri, cursorQuery.getString(0)));
                            }
                        } catch (Throwable th2) {
                            if (cursorQuery == null) {
                                throw th2;
                            }
                            cursorQuery.close();
                            throw th2;
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (DocumentsContract.deleteDocument(contentResolver, (Uri) it.next())) {
                            i++;
                        }
                    }
                    return i;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return 0;
            } catch (Throwable th3) {
                if (0 == 0) {
                    throw th3;
                }
                if (null != th3) {
                    th.addSuppressed(th3);
                }
                throw null;
            }
        } catch (IOException | RuntimeException e) {
            Settings.hookFailedPrivately("call_recording", "Couldn't look over the folder picked", e);
        }
    }

    static int deleteBefore(Context context, long j) throws PackageManager.NameNotFoundException {
        String strFolder = CallRecording.SharedAudio.folder();
        String[] strArr = {"_id", "_display_name", "relative_path", "date_added"};
        ArrayList arrayList = new ArrayList();
        int iDelete = 0;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            Throwable th = null;
            try {
                Cursor cursorQuery = contentResolver.query(VoiceMessages.SharedAudio.collection(), strArr, "_display_name LIKE ?", new String[]{"Call %"}, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        try {
                            String string = cursorQuery.getString(1);
                            String string2 = cursorQuery.getString(2);
                            if (string2 != null && string2.endsWith("/")) {
                                string2 = string2.substring(0, string2.length() - 1);
                            }
                            if (string != null && string.startsWith(PREFIX) && strFolder.equals(string2) && !cursorQuery.isNull(FOLDER_ACCESS) && cursorQuery.getLong(FOLDER_ACCESS) * 1000 < j) {
                                arrayList.add(ContentUris.withAppendedId(VoiceMessages.SharedAudio.collection(), cursorQuery.getLong(0)));
                            }
                        } catch (Throwable th2) {
                            if (cursorQuery == null) {
                                throw th2;
                            }
                            cursorQuery.close();
                            throw th2;
                        }
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        try {
                            iDelete += contentResolver.delete((Uri) it.next(), null, null);
                        } catch (RuntimeException e) {
                        }
                    }
                    return iDelete;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return 0;
            } catch (Throwable th3) {
                if (0 == 0) {
                    throw th3;
                }
                if (null != th3) {
                    try {
                        th.addSuppressed(th3);
                        throw null;
                    } catch (RuntimeException e2) {
                        Settings.hookFailedPrivately("call_recording", "Couldn't look over the saved recordings", e2);
                        return 0;
                    }
                }
                throw null;
                Settings.hookFailedPrivately("call_recording", "Couldn't look over the saved recordings", e2);
                return 0;
            }
        } catch (RuntimeException e3) {
            Settings.hookFailedPrivately("call_recording", "Couldn't reach the saved recordings", e3);
            return 0;
        }
    }
}
