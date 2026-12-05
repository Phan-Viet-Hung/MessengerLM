package app.hushmessenger.extension;

import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.Parcelable;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class GalleryPicker {
    static final String CHAT_KEY = "gallery_to_chat";
    static final String IN_CHAT = "app.hushmessenger.gallery_in_chat";
    static final String ITEMS_MARK = "app.hushmessenger.gallery_items";
    static final String ITEMS_SENT = "app.hushmessenger.gallery_items_sent";
    static final String ITEM_TYPES = "app.hushmessenger.gallery_item_types";
    static final String KEY = "external_gallery";
    static final String ONE_ITEM = "app.hushmessenger.gallery_one_item";
    static final String PHOTOS_PROVIDER = "com.google.android.apps.photos.contentprovider";
    static final String RESULT_PREPARED = "app.hushmessenger.gallery_prepared";
    private static final String SECURE_FOLDER = "secure_shared";
    static final String SHARE_HANDLER = "com.facebook.messenger.intents.ShareIntentHandler";
    static final String SHARE_TARGETS = "android.intent.extra.shortcut.ID";
    static final String TEMP_FOLDER_NOTE = "gallery_temp_folder";
    private static final String[] MEDIA = {"image/*", "video/*"};
    private static final String[] PLACE_NAMES = {"cache", "files", "external cache", "external files"};
    static volatile Outcome lastOutcome = Outcome.NOT_USED;

    enum Outcome {
        NOT_USED,
        PICKER_MISSING,
        COMPONENT_MISSING,
        LAUNCH_FAILED,
        RESULT_INVALID,
        RESULT_REVOKED,
        RESULT_TIMEOUT,
        RESULT_BUSY,
        CANCELED,
        SELECTED;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Outcome[] valuesCustom() {
            Outcome[] outcomeArrValuesCustom = values();
            int length = outcomeArrValuesCustom.length;
            Outcome[] outcomeArr = new Outcome[length];
            System.arraycopy(outcomeArrValuesCustom, 0, outcomeArr, 0, length);
            return outcomeArr;
        }
    }

    private GalleryPicker() {
    }

    static File spareTempFile(Context context, String str, String str2, File file, IOException iOException) {
        if (context == null || !Settings.enabled(KEY)) {
            return null;
        }
        Settings.preferences.edit().putString(TEMP_FOLDER_NOTE, refusalNote(context, file, iOException)).commit();
        File[] fileArrPlaces = places(context);
        int length = fileArrPlaces.length;
        for (int i = 0; i < length; i++) {
            File file2 = fileArrPlaces[i];
            if (file2 != null) {
                File file3 = new File(file2, SECURE_FOLDER);
                file3.mkdirs();
                try {
                    return File.createTempFile(str, str2, file3);
                } catch (IOException e) {
                }
            }
        }
        return null;
    }

    private static File[] places(Context context) {
        return new File[]{context.getCacheDir(), context.getFilesDir(), context.getExternalCacheDir(), context.getExternalFilesDir(null)};
    }

    private static String refusalNote(Context context, File file, IOException iOException) {
        String message = iOException.getMessage();
        if (message == null || message.length() > 60 || message.indexOf(47) >= 0) {
            message = "unknown";
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.ROOT).format(new Date()) + " " + placeName(context, file) + " (" + message + ")";
    }

    private static String placeName(Context context, File file) {
        String canonicalPath;
        if (file == null) {
            canonicalPath = "";
        } else {
            try {
                canonicalPath = file.getCanonicalPath();
            } catch (IOException e) {
                return "an unreadable folder";
            }
        }
        File[] fileArrPlaces = places(context);
        for (int i = 0; i < fileArrPlaces.length; i++) {
            if (fileArrPlaces[i] != null) {
                if ((canonicalPath + File.separator).startsWith(fileArrPlaces[i].getCanonicalPath() + File.separator)) {
                    return PLACE_NAMES[i];
                }
            }
        }
        return "none of the app's folders";
    }

    static String reportLine() {
        SharedPreferences sharedPreferences = Settings.preferences;
        String string = sharedPreferences != null ? sharedPreferences.getString(TEMP_FOLDER_NOTE, null) : null;
        String strName = lastOutcome.name();
        return string == null ? strName : strName + ", copy refused on " + string;
    }

    static Intent pickIntent(Context context) {
        PackageManager packageManager;
        Intent intentPutExtra;
        ResolveInfo resolveInfoResolveActivity;
        if (context == null || (resolveInfoResolveActivity = (packageManager = context.getPackageManager()).resolveActivity((intentPutExtra = new Intent("android.intent.action.PICK").setType("image/*").putExtra("android.intent.extra.MIME_TYPES", MEDIA).putExtra("android.intent.extra.ALLOW_MULTIPLE", true)), 65536)) == null || resolveInfoResolveActivity.activityInfo == null) {
            return null;
        }
        String str = resolveInfoResolveActivity.activityInfo.packageName;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (ResolveInfo resolveInfo : packageManager.queryIntentActivities(intentPutExtra, 65536)) {
            if (resolveInfo.activityInfo != null) {
                linkedHashSet.add(resolveInfo.activityInfo.packageName);
            }
        }
        if (linkedHashSet.contains(str)) {
            Intent intent = anyType().setPackage(str);
            return intent.resolveActivity(packageManager) != null ? intent : intentPutExtra;
        }
        if (linkedHashSet.isEmpty()) {
            return intentPutExtra;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            Intent intent2 = anyType().setPackage((String) it.next());
            ComponentName componentNameResolveActivity = intent2.resolveActivity(packageManager);
            if (componentNameResolveActivity == null) {
                return intentPutExtra;
            }
            arrayList.add(intent2.setComponent(componentNameResolveActivity));
        }
        return arrayList.size() == 1 ? (Intent) arrayList.get(0) : Intent.createChooser((Intent) arrayList.remove(0), null).putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[0]));
    }

    private static Intent anyType() {
        return new Intent("android.intent.action.PICK").setType("*/*").putExtra("android.intent.extra.MIME_TYPES", MEDIA).putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
    }

    static Intent screenIntent(Context context) {
        if (pickIntent(context) == null) {
            lastOutcome = Outcome.PICKER_MISSING;
            return null;
        }
        String packageName = context.getPackageName();
        Intent className = new Intent().setClassName(packageName, GalleryActivity.class.getName());
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(className, 0);
        if (resolveInfoResolveActivity == null || resolveInfoResolveActivity.activityInfo == null || !packageName.equals(resolveInfoResolveActivity.activityInfo.packageName)) {
            lastOutcome = Outcome.COMPONENT_MISSING;
            return null;
        }
        return className;
    }

    static boolean isPick(Context context, Intent intent) {
        ComponentName component = intent == null ? null : intent.getComponent();
        return context != null && component != null && context.getPackageName().equals(component.getPackageName()) && GalleryActivity.class.getName().equals(component.getClassName());
    }

    static Intent handBack(Context context, Intent intent) {
        Intent intent2;
        Intent dataAndType;
        if (intent == null) {
            return null;
        }
        ArrayList<Uri> arrayList = new ArrayList();
        if (intent.getData() != null) {
            arrayList.add(onPhone(context, intent.getData()));
        }
        ClipData clipData = intent.getClipData();
        for (int i = 0; clipData != null && i < clipData.getItemCount(); i++) {
            Uri uri = clipData.getItemAt(i).getUri();
            if (uri != null) {
                uri = onPhone(context, uri);
            }
            if (uri != null && !arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        for (Uri uri2 : arrayList) {
            if (!"content".equals(uri2.getScheme()) && !"file".equals(uri2.getScheme())) {
                return null;
            }
        }
        Uri uri3 = (Uri) arrayList.get(0);
        String type = uri3.equals(intent.getData()) ? intent.getType() : null;
        if (type == null || "*/*".equals(type) || "application/octet-stream".equals(type)) {
            type = typeOf(context, uri3);
        }
        if (type != null && !mediaType(type)) {
            return null;
        }
        if (type == null) {
            intent2 = new Intent();
            dataAndType = intent2.setData(uri3);
        } else {
            intent2 = new Intent();
            dataAndType = intent2.setDataAndType(uri3, type);
        }
        if (arrayList.size() > 1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            String[] strArr = new String[arrayList.size()];
            strArr[0] = type;
            if (type == null) {
                type = "*/*";
            }
            linkedHashSet.add(type);
            for (int i2 = 1; i2 < arrayList.size(); i2++) {
                String strTypeOf = typeOf(context, (Uri) arrayList.get(i2));
                if (strTypeOf != null && !mediaType(strTypeOf)) {
                    return null;
                }
                strArr[i2] = strTypeOf;
                if (strTypeOf == null) {
                    strTypeOf = "*/*";
                }
                linkedHashSet.add(strTypeOf);
            }
            ClipData clipData2 = new ClipData("picked", (String[]) linkedHashSet.toArray(new String[0]), new ClipData.Item(uri3));
            Iterator it = arrayList.subList(1, arrayList.size()).iterator();
            while (it.hasNext()) {
                clipData2.addItem(new ClipData.Item((Uri) it.next()));
            }
            dataAndType.setClipData(clipData2);
            dataAndType.putExtra(ITEMS_MARK, true).putExtra(ITEM_TYPES, strArr);
        }
        return dataAndType.putExtra(RESULT_PREPARED, true).addFlags(1);
    }

    static Intent[] chatItems(Intent intent) {
        ClipData clipData = intent.getClipData();
        if (clipData == null || clipData.getItemCount() < 2 || !intent.getBooleanExtra(ITEMS_MARK, false)) {
            return new Intent[]{chatItem(intent.getData(), intent.getType())};
        }
        String[] stringArrayExtra = intent.getStringArrayExtra(ITEM_TYPES);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < clipData.getItemCount()) {
            Uri uri = clipData.getItemAt(i).getUri();
            if (uri != null) {
                arrayList.add(chatItem(uri, (stringArrayExtra == null || i >= stringArrayExtra.length) ? null : stringArrayExtra[i]));
            }
            i++;
        }
        return (Intent[]) arrayList.toArray(new Intent[0]);
    }

    static Intent chatItem(Uri uri, String str) {
        return (str == null ? new Intent().setData(uri) : new Intent().setDataAndType(uri, str)).putExtra(RESULT_PREPARED, true).putExtra(ONE_ITEM, true).addFlags(1);
    }

    static Uri onPhone(Context context, Uri uri) {
        String strTypeOf;
        if (!"content".equals(uri.getScheme()) || !PHOTOS_PROVIDER.equals(uri.getAuthority())) {
            return uri;
        }
        for (String str : uri.getPathSegments()) {
            if (str.startsWith("content://media/")) {
                Uri uri2 = Uri.parse(str);
                Throwable th = null;
                try {
                    AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri2, "r");
                    if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                        strTypeOf = null;
                    } else {
                        try {
                            strTypeOf = typeOf(context, uri2);
                        } finally {
                            if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                                assetFileDescriptorOpenAssetFileDescriptor.close();
                            }
                        }
                    }
                    if (strTypeOf == null || !mediaType(strTypeOf)) {
                        uri2 = uri;
                    }
                    return uri2;
                } catch (Throwable th2) {
                    if (0 == 0) {
                        throw th2;
                    }
                    if (null != th2) {
                        try {
                            th.addSuppressed(th2);
                        } catch (IOException | RuntimeException e) {
                            return uri;
                        }
                    }
                    throw null;
                }
            }
        }
        return uri;
    }

    private static String typeOf(Context context, Uri uri) {
        if ("content".equals(uri.getScheme())) {
            return context.getContentResolver().getType(uri);
        }
        return null;
    }

    private static boolean mediaType(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        return lowerCase.startsWith("image/") || lowerCase.startsWith("video/");
    }

    static void requireReadable(Context context, Intent intent) throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent.getData());
        ClipData clipData = intent.getClipData();
        for (int i = 0; clipData != null && i < clipData.getItemCount(); i++) {
            Uri uri = clipData.getItemAt(i).getUri();
            if (!arrayList.contains(uri)) {
                arrayList.add(uri);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Throwable th = null;
            try {
                AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor((Uri) it.next(), "r");
                if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                    try {
                        throw new IOException("gallery selection unavailable");
                    } catch (Throwable th2) {
                        if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                            throw th2;
                        }
                        assetFileDescriptorOpenAssetFileDescriptor.close();
                        throw th2;
                    }
                }
                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                    assetFileDescriptorOpenAssetFileDescriptor.close();
                }
            } catch (Throwable th3) {
                if (0 == 0) {
                    throw th3;
                }
                if (null != th3) {
                    th.addSuppressed(th3);
                }
                throw null;
            }
        }
    }

    static Intent sendIntent(Context context, Object obj, ClipData clipData) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (int i = 0; i < clipData.getItemCount(); i++) {
            arrayList.add(clipData.getItemAt(i).getUri());
        }
        String str = null;
        for (int i2 = 0; i2 < clipData.getDescription().getMimeTypeCount(); i2++) {
            String mimeType = clipData.getDescription().getMimeType(i2);
            int iIndexOf = mimeType.indexOf(47);
            String str2 = iIndexOf > 0 ? mimeType.substring(0, iIndexOf) + "/*" : "*/*";
            str = (str == null || str.equals(str2)) ? str2 : "*/*";
        }
        Intent className = new Intent("android.intent.action.SEND_MULTIPLE").setClassName(context.getPackageName(), SHARE_HANDLER);
        if (str == null) {
            str = "*/*";
        }
        Intent intentAddFlags = className.setType(str).putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList).addFlags(268435457);
        intentAddFlags.setClipData(clipData);
        if (obj instanceof Parcelable) {
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            arrayList2.add((Parcelable) obj);
            intentAddFlags.putParcelableArrayListExtra(SHARE_TARGETS, arrayList2);
        }
        return intentAddFlags;
    }
}
