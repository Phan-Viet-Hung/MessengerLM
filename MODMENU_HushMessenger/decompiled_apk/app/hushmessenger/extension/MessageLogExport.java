package app.hushmessenger.extension;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class MessageLogExport {
    static final int CSV = 2;
    static final String FOLDER = "Download/Messenger/";
    static final int TEXT = 1;
    private static final String BYTE_ORDER_MARK = String.valueOf((char) 65279);
    static volatile Shelf shelf = new SharedDownloads();

    interface Shelf {
        void add(Context context, String str, String str2, byte[] bArr) throws IOException;
    }

    private MessageLogExport() {
    }

    static final class Labels {
        final String attachment;
        final String noText;
        final String unknownChat;
        final String unsent;

        Labels(SettingsText settingsText) {
            this(settingsText.get("message_log_unknown_thread", new Object[0]), settingsText.get("message_log_unsent", new Object[0]), settingsText.get("message_log_no_text", new Object[0]), settingsText.get("message_log_attachment", new Object[0]));
        }

        Labels(String str, String str2, String str3) {
            this(str, str2, str3, str3);
        }

        Labels(String str, String str2, String str3, String str4) {
            this.unknownChat = str;
            this.unsent = str2;
            this.noText = str3;
            this.attachment = str4;
        }

        String body(MessageLog.Entry entry) {
            if (entry.text.isEmpty()) {
                return entry.attachment ? this.attachment : this.noText;
            }
            return entry.text;
        }
    }

    static String mime(int i) {
        return i == 2 ? "text/csv" : "text/plain";
    }

    static String fileName(int i, long j) {
        return "Messenger log " + new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date(j)) + (i == 2 ? ".csv" : ".txt");
    }

    static String monthlyName(long j) {
        return "Messenger log " + new SimpleDateFormat("yyyy-MM", Locale.US).format(new Date(j)) + ".txt";
    }

    private static String stamp(long j) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(new Date(j));
    }

    static String text(List<MessageLog.Entry> list, Labels labels) {
        return text(list, Collections.emptyMap(), labels);
    }

    static String text(List<MessageLog.Entry> list, Map<String, String> map, Labels labels) {
        ArrayList<MessageLog.Entry> arrayList = new ArrayList(list);
        Collections.reverse(arrayList);
        StringBuilder sb = new StringBuilder();
        for (MessageLogSearch.Chat chat : MessageLogSearch.chats(list, map)) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append("== ").append(chat.name.isEmpty() ? labels.unknownChat : chat.name).append(" ==\n\n");
            for (MessageLog.Entry entry : arrayList) {
                if (entry.thread.equals(chat.thread)) {
                    sb.append(stamp(entry.time));
                    if (!entry.sender.isEmpty()) {
                        sb.append("  ").append(entry.sender);
                    }
                    if (entry.unsent) {
                        sb.append("  (").append(labels.unsent).append(')');
                    }
                    sb.append('\n').append(labels.body(entry)).append("\n\n");
                }
            }
        }
        return sb.toString();
    }

    static String csv(List<MessageLog.Entry> list, Labels labels) {
        return csv(list, Collections.emptyMap(), labels);
    }

    static String csv(List<MessageLog.Entry> list, Map<String, String> map, Labels labels) {
        HashMap map2 = new HashMap();
        for (MessageLogSearch.Chat chat : MessageLogSearch.chats(list, map)) {
            map2.put(chat.thread, chat.name.isEmpty() ? labels.unknownChat : chat.name);
        }
        StringBuilder sbAppend = new StringBuilder(BYTE_ORDER_MARK).append("Date,Chat,Sender,Message,Unsent\r\n");
        for (int size = list.size() - 1; size >= 0; size--) {
            MessageLog.Entry entry = list.get(size);
            sbAppend.append(stamp(entry.time)).append(',').append(cell((String) map2.get(entry.thread))).append(',').append(cell(entry.sender)).append(',').append(cell((entry.text.isEmpty() && entry.attachment) ? labels.attachment : entry.text)).append(',').append(entry.unsent ? "yes" : "").append("\r\n");
        }
        return sbAppend.toString();
    }

    static String cell(String str) {
        boolean z = false;
        if (!str.isEmpty() && "=+-@\t\r".indexOf(str.charAt(0)) >= 0) {
            z = true;
        }
        return "\"" + (z ? "'" : "") + str.replace("\"", "\"\"") + "\"";
    }

    static int save(Context context, Uri uri, int i, String str, String str2, boolean z, int i2, Labels labels) throws IOException {
        MessageLog.LoadResult loadResult = MessageLog.loadResult();
        if (loadResult.failed) {
            throw new IOException("the log can't be read");
        }
        List<MessageLog.Entry> listFind = new MessageLogSearch.Index(loadResult.entries, loadResult.names).find(str, str2, z, i2);
        String strCsv = i == 2 ? csv(listFind, loadResult.names, labels) : text(listFind, loadResult.names, labels);
        Throwable th = null;
        try {
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uri, "wt");
            try {
                if (outputStreamOpenOutputStream == null) {
                    throw new IOException("no stream for the picked file");
                }
                outputStreamOpenOutputStream.write(strCsv.getBytes(StandardCharsets.UTF_8));
                if (outputStreamOpenOutputStream != null) {
                    outputStreamOpenOutputStream.close();
                }
                return listFind.size();
            } catch (Throwable th2) {
                if (outputStreamOpenOutputStream == null) {
                    throw th2;
                }
                outputStreamOpenOutputStream.close();
                throw th2;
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

    static void saveExpiring(Context context, List<MessageLog.Entry> list, Map<String, String> map, long j) throws IOException {
        ArrayList arrayList = new ArrayList(list);
        Collections.reverse(arrayList);
        shelf.add(context, monthlyName(j), mime(1), (text(arrayList, map, new Labels(new SettingsText(context))) + "\n").getBytes(StandardCharsets.UTF_8));
    }

    static final class SharedDownloads implements Shelf {
        SharedDownloads() {
        }

        @Override // app.hushmessenger.extension.MessageLogExport.Shelf
        public void add(Context context, String str, String str2, byte[] bArr) throws Throwable {
            Throwable th;
            Throwable th2;
            ContentResolver contentResolver = context.getContentResolver();
            Uri contentUri = MediaStore.Downloads.getContentUri("external_primary");
            Throwable th3 = null;
            try {
                Cursor cursorQuery = contentResolver.query(contentUri, new String[]{"_id"}, "_display_name = ? AND relative_path = ?", new String[]{str, MessageLogExport.FOLDER}, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            try {
                                OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(ContentUris.withAppendedId(contentUri, cursorQuery.getLong(0)), "wa");
                                try {
                                    if (outputStreamOpenOutputStream == null) {
                                        throw new IOException("no stream for the month's file");
                                    }
                                    outputStreamOpenOutputStream.write(bArr);
                                    if (outputStreamOpenOutputStream != null) {
                                        outputStreamOpenOutputStream.close();
                                    }
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th4) {
                                    if (outputStreamOpenOutputStream == null) {
                                        throw th4;
                                    }
                                    outputStreamOpenOutputStream.close();
                                    throw th4;
                                }
                            } catch (Throwable th5) {
                                if (0 == 0) {
                                    throw th5;
                                }
                                if (null != th5) {
                                    th3.addSuppressed(th5);
                                    throw null;
                                }
                                throw null;
                            }
                        }
                    } catch (Throwable th6) {
                        if (cursorQuery == null) {
                            throw th6;
                        }
                        cursorQuery.close();
                        throw th6;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", str);
                contentValues.put("mime_type", str2);
                contentValues.put("relative_path", MessageLogExport.FOLDER);
                contentValues.put("is_pending", (Integer) 1);
                Uri uriInsert = contentResolver.insert(contentUri, contentValues);
                try {
                    if (uriInsert == null) {
                        throw new IOException("MediaStore made no item");
                    }
                    try {
                        OutputStream outputStreamOpenOutputStream2 = contentResolver.openOutputStream(uriInsert);
                        try {
                            if (outputStreamOpenOutputStream2 == null) {
                                throw new IOException("no stream for the new file");
                            }
                            outputStreamOpenOutputStream2.write(bArr);
                            if (outputStreamOpenOutputStream2 != null) {
                                outputStreamOpenOutputStream2.close();
                            }
                            contentValues.clear();
                            contentValues.put("is_pending", (Integer) 0);
                            contentResolver.update(uriInsert, contentValues, null, null);
                            return;
                        } catch (Throwable th7) {
                            if (outputStreamOpenOutputStream2 == null) {
                                throw th7;
                            }
                            try {
                                outputStreamOpenOutputStream2.close();
                                throw th7;
                            } catch (Throwable th8) {
                                th2 = th7;
                                th = th8;
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        th2 = null;
                    }
                    if (th2 == null) {
                        throw th;
                    }
                    if (th2 != th) {
                        th2.addSuppressed(th);
                    }
                    throw th2;
                } catch (Throwable th10) {
                    contentResolver.delete(uriInsert, null, null);
                    throw th10;
                }
            } catch (Throwable th11) {
                if (0 == 0) {
                    throw th11;
                }
                if (null != th11) {
                    th3.addSuppressed(th11);
                }
            }
        }
    }
}
