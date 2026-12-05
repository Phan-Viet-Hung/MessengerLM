package app.hushmessenger.extension;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class CameraProvider extends ContentProvider {
    static final String AUTHORITY_SUFFIX = ".hush.camera";
    static final String DIRECTORY = "hush-camera";
    private static final Pattern NAME = Pattern.compile("IMG_\\d{1,19}\\.jpg|VID_\\d{1,19}\\.mp4");
    static final String VIDEO = "VID_";

    static String typeOf(String str) {
        return str.startsWith(VIDEO) ? "video/mp4" : "image/jpeg";
    }

    static File directory(Context context) {
        return new File(context.getCacheDir(), DIRECTORY);
    }

    static Uri uriFor(Context context, File file) {
        return new Uri.Builder().scheme("content").authority(context.getPackageName() + AUTHORITY_SUFFIX).appendPath(file.getName()).build();
    }

    static File fileFor(Context context, Uri uri) {
        if (uri != null && "content".equals(uri.getScheme())) {
            if ((context.getPackageName() + AUTHORITY_SUFFIX).equals(uri.getAuthority())) {
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments.size() != 1 || !NAME.matcher(pathSegments.get(0)).matches()) {
                    return null;
                }
                return new File(directory(context), pathSegments.get(0));
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public ParcelFileDescriptor openFile(Uri uri, String str) throws FileNotFoundException {
        File fileFileFor = fileFor(getContext(), uri);
        if (fileFileFor == null) {
            throw new FileNotFoundException("Not a MessengerLM camera photo");
        }
        if (!fileFileFor.isFile()) {
            throw new FileNotFoundException("The photo is gone");
        }
        return ParcelFileDescriptor.open(fileFileFor, ParcelFileDescriptor.parseMode(str));
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        File fileFileFor = fileFor(getContext(), uri);
        if (fileFileFor != null) {
            return typeOf(fileFileFor.getName());
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        File fileFileFor = fileFor(getContext(), uri);
        if (fileFileFor == null || !fileFileFor.isFile()) {
            return null;
        }
        if (strArr == null) {
            strArr = new String[]{"_display_name", "_size"};
        }
        MatrixCursor matrixCursor = new MatrixCursor(strArr, 1);
        Object[] objArr = new Object[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            if ("_display_name".equals(strArr[i])) {
                objArr[i] = fileFileFor.getName();
            } else if ("_size".equals(strArr[i])) {
                objArr[i] = Long.valueOf(fileFileFor.length());
            }
        }
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw new UnsupportedOperationException();
    }
}
