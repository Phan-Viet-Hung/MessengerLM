package app.hushmessenger.extension;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class LocalSearchStore {
    private static final String CURRENT_ACCOUNT = "threads_db2-uid";
    private static final String DATABASE = "msys_database_";
    static final int MAX_HITS = 200;
    static final int PAGE = 1000;

    static final class Hit {
        final String messageId;
        final String sender;
        final String text;
        final long time;

        Hit(String str, String str2, String str3, long j) {
            this.messageId = str;
            this.text = str2;
            this.sender = str3;
            this.time = j;
        }
    }

    static final class Result {
        boolean full;
        final List<Hit> hits = new ArrayList();
        long oldest;
        int searched;
        boolean stopped;

        Result() {
        }
    }

    private LocalSearchStore() {
    }

    static File database(File file) {
        String strAccount = account(file);
        if (strAccount != null) {
            File file2 = new File(file, DATABASE + strAccount);
            if (file2.isFile()) {
                return file2;
            }
        }
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: app.hushmessenger.extension.LocalSearchStore$$ExternalSyntheticLambda0
            @Override // java.io.FilenameFilter
            public final boolean accept(File file3, String str) {
                return LocalSearchStore.lambda$0(file3, str);
            }
        });
        if (fileArrListFiles == null || fileArrListFiles.length != 1) {
            return null;
        }
        return fileArrListFiles[0];
    }

    static /* synthetic */ boolean lambda$0(File file, String str) {
        return str.startsWith(DATABASE) && !str.contains("-");
    }

    static String currentUser(File file) {
        File fileDatabase = database(file);
        if (fileDatabase == null) {
            return null;
        }
        return fileDatabase.getName().substring(DATABASE.length());
    }

    private static String account(File file) {
        try {
            String strTrim = new String(Files.readAllBytes(new File(file, CURRENT_ACCOUNT).toPath()), StandardCharsets.UTF_8).trim();
            if (strTrim.matches("\\d+")) {
                return strTrim;
            }
            return null;
        } catch (IOException | RuntimeException e) {
            return null;
        }
    }

    static long chatNumber(String str) {
        if (str == null) {
            return -1L;
        }
        String[] strArrSplit = str.split(":");
        if (strArrSplit.length < 2) {
            return -1L;
        }
        try {
            return Long.parseLong(strArrSplit[1]);
        } catch (NumberFormatException e) {
            return -1L;
        }
    }

    static String fold(String str) {
        return Normalizer.normalize(str, Normalizer.Form.NFD).replaceAll("\\p{M}+", "").toLowerCase(Locale.ROOT);
    }

    static boolean matches(String str, String[] strArr) {
        if (strArr.length == 0) {
            return false;
        }
        for (String str2 : strArr) {
            if (!str.contains(str2)) {
                return false;
            }
        }
        return true;
    }

    static String[] words(String str) {
        String strTrim = str == null ? "" : fold(str).trim();
        return strTrim.isEmpty() ? new String[0] : strTrim.split("\\s+");
    }

    static Result search(SQLiteDatabase sQLiteDatabase, long j, String str, AtomicBoolean atomicBoolean) {
        long j2;
        Result result = new Result();
        String[] strArrWords = words(str);
        if (strArrWords.length == 0) {
            return result;
        }
        HashMap map = new HashMap();
        long j3 = Long.MAX_VALUE;
        String str2 = "";
        while (!atomicBoolean.get()) {
            Throwable th = null;
            try {
                Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT message_id, text, timestamp_ms, sender_id FROM messages WHERE thread_key = ? AND text IS NOT NULL AND is_unsent = 0 AND is_admin_message = 0 AND (timestamp_ms < ? OR (timestamp_ms = ? AND message_id < ?)) ORDER BY timestamp_ms DESC, message_id DESC LIMIT 1000", new String[]{Long.toString(j), Long.toString(j3), Long.toString(j3), str2});
                int i = 0;
                int i2 = 0;
                while (cursorRawQuery.moveToNext()) {
                    try {
                        int i3 = i2 + 1;
                        String string = cursorRawQuery.getString(i);
                        String string2 = cursorRawQuery.getString(1);
                        long j4 = cursorRawQuery.getLong(2);
                        result.searched++;
                        result.oldest = j4;
                        if (matches(fold(string2), strArrWords)) {
                            j2 = j4;
                            result.hits.add(new Hit(string, string2, name(sQLiteDatabase, cursorRawQuery.getLong(3), map), j2));
                            if (result.hits.size() >= MAX_HITS) {
                                result.full = true;
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                }
                                return result;
                            }
                        } else {
                            j2 = j4;
                        }
                        str2 = string;
                        j3 = j2;
                        i2 = i3;
                        i = 0;
                    } catch (Throwable th2) {
                        if (cursorRawQuery == null) {
                            throw th2;
                        }
                        cursorRawQuery.close();
                        throw th2;
                    }
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                if (i2 < PAGE) {
                    return result;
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
        result.stopped = true;
        return result;
    }

    private static String name(SQLiteDatabase sQLiteDatabase, long j, Map<Long, String> map) throws Throwable {
        Throwable th;
        if (map.containsKey(Long.valueOf(j))) {
            return map.get(Long.valueOf(j));
        }
        String str = null;
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT name FROM contacts WHERE id = ? LIMIT 1", new String[]{Long.toString(j)});
            try {
                String string = cursorRawQuery.moveToFirst() ? cursorRawQuery.getString(0) : null;
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                str = string;
                map.put(Long.valueOf(j), str);
                return str;
            } catch (Throwable th2) {
                th = th2;
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Throwable th3) {
                        th = th3;
                        if (th == null) {
                            throw th;
                        }
                        if (th != th) {
                            try {
                                th.addSuppressed(th);
                            } catch (SQLiteException e) {
                            }
                        }
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            th = null;
        }
    }
}
