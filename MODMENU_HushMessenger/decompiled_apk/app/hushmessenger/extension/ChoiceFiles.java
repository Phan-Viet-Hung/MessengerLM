package app.hushmessenger.extension;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.BooleanSupplier;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class ChoiceFiles {
    static final String AUTO_REPLY = "auto-reply/";
    private static final long ENTRY_TIME = 315532800000L;
    static final String FONT = "font";
    static final String FONT_NAME = "font-name.txt";
    static final String HEADER = "header.png";
    static final int MAX_ENTRIES = 128;
    static final int MAX_FONT_NAME_BYTES = 1024;
    static final int MAX_PICTURE = 4194304;
    static final int MAX_REPLY_PICTURE = 8388608;
    static final int MAX_SPECIAL = 65536;
    static final long MAX_TOTAL = 67108864;
    static final String SPECIAL = "special/";
    static final String TAB = "tab-";
    static final String TEXT = "choices.txt";

    /* JADX INFO: Access modifiers changed from: private */
    interface Sink {
        void put(String str, byte[] bArr) throws IOException;
    }

    private ChoiceFiles() {
    }

    static final class Backup {
        final Map<String, byte[]> files;
        final String text;
        final int unknown;

        Backup(String str, Map<String, byte[]> map, int i) {
            this.text = str;
            this.files = map;
            this.unknown = i;
        }
    }

    static final class Result {
        int changed;
        int damaged;
        int total;
        int unavailable;

        Result() {
        }
    }

    static boolean isZip(byte[] bArr, int i) {
        return i >= 4 && bArr[0] == 80 && bArr[1] == 75 && bArr[2] == 3 && bArr[3] == 4;
    }

    static boolean any(Context context, SharedPreferences sharedPreferences, Set<String> set) {
        if (set.contains("home_header") && HomeHeader.file(context).isFile()) {
            return true;
        }
        if (set.contains("tab_icons")) {
            for (String str : TabIcons.SHOWN) {
                if (TabIcons.file(context, str).isFile()) {
                    return true;
                }
            }
        }
        if (set.contains("custom_font") && !sharedPreferences.getString("custom_font_name", "").isEmpty() && FontFile.file(context).isFile()) {
            return true;
        }
        if (set.contains("auto_reply")) {
            Iterator<String> it = pictures(sharedPreferences).iterator();
            while (it.hasNext()) {
                if (AutoReplyPicture.fileFor(context, it.next()).isFile()) {
                    return true;
                }
            }
        }
        if (set.contains("special_contacts")) {
            Iterator<String> it2 = SpecialContacts.accounts(context).iterator();
            while (it2.hasNext()) {
                String[] list = new File(SpecialContacts.folder(context), it2.next()).list();
                if (list != null && list.length > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    static byte[] zip(Context context, String str, SharedPreferences sharedPreferences, Set<String> set) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        final long[] jArr = new long[1];
        Throwable th = null;
        try {
            final ZipOutputStream zipOutputStream = new ZipOutputStream(byteArrayOutputStream);
            try {
                Sink sink = new Sink() { // from class: app.hushmessenger.extension.ChoiceFiles$$ExternalSyntheticLambda4
                    @Override // app.hushmessenger.extension.ChoiceFiles.Sink
                    public final void put(String str2, byte[] bArr) throws IOException {
                        ChoiceFiles.lambda$0(jArr, zipOutputStream, str2, bArr);
                    }
                };
                sink.put(TEXT, str.getBytes(StandardCharsets.UTF_8));
                collect(context, sharedPreferences, set, sink);
                return byteArrayOutputStream.toByteArray();
            } finally {
                zipOutputStream.close();
            }
        } catch (Throwable th2) {
            if (0 == 0) {
                throw th2;
            }
            if (null != th2) {
                th.addSuppressed(th2);
            }
            throw null;
        }
    }

    static /* synthetic */ void lambda$0(long[] jArr, ZipOutputStream zipOutputStream, String str, byte[] bArr) throws IOException {
        jArr[0] = jArr[0] + ((long) bArr.length);
        if (jArr[0] > MAX_TOTAL) {
            throw new ChoiceCodec.TooLarge();
        }
        ZipEntry zipEntry = new ZipEntry(str);
        zipEntry.setTime(ENTRY_TIME);
        zipOutputStream.putNextEntry(zipEntry);
        zipOutputStream.write(bArr);
        zipOutputStream.closeEntry();
    }

    private static void collect(Context context, SharedPreferences sharedPreferences, Set<String> set, Sink sink) throws IOException {
        if (set.contains("home_header")) {
            add(sink, HEADER, HomeHeader.file(context), 4194304L);
        }
        if (set.contains("tab_icons")) {
            for (String str : TabIcons.SHOWN) {
                add(sink, TAB + str + ".png", TabIcons.file(context, str), 4194304L);
            }
        }
        if (set.contains("custom_font")) {
            synchronized (FontFile.LOCK) {
                String string = sharedPreferences.getString("custom_font_name", "");
                if (!string.isEmpty() && add(sink, FONT, FontFile.file(context), 20971520L)) {
                    sink.put(FONT_NAME, string.getBytes(StandardCharsets.UTF_8));
                }
            }
        }
        if (set.contains("auto_reply")) {
            for (String str2 : pictures(sharedPreferences)) {
                add(sink, AUTO_REPLY + str2, AutoReplyPicture.fileFor(context, str2), 8388608L);
            }
        }
        if (set.contains("special_contacts")) {
            for (String str3 : SpecialContacts.accounts(context)) {
                List<SpecialContactsStore.Person> listPeople = SpecialContacts.store(context, str3).people();
                listPeople.sort(new Comparator() { // from class: app.hushmessenger.extension.ChoiceFiles$$ExternalSyntheticLambda3
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return ((SpecialContactsStore.Person) obj).id.compareTo(((SpecialContactsStore.Person) obj2).id);
                    }
                });
                StringBuilder sb = new StringBuilder();
                for (SpecialContactsStore.Person person : listPeople) {
                    sb.append(person.id).append('\t').append(person.name).append('\n');
                }
                if (sb.length() > 0) {
                    sink.put(SPECIAL + str3 + ".txt", sb.toString().getBytes(StandardCharsets.UTF_8));
                }
            }
        }
    }

    private static boolean add(Sink sink, String str, File file, long j) throws IOException {
        try {
            if (file.isFile() && file.length() > 0 && file.length() <= j) {
                sink.put(str, Files.readAllBytes(file.toPath()));
                return true;
            }
            return false;
        } catch (IOException | RuntimeException e) {
            Log.w("MessengerLM", "A choice's file stayed out of the backup: " + e.getClass().getSimpleName());
            return false;
        }
    }

    static Set<String> pictures(SharedPreferences sharedPreferences) {
        TreeSet treeSet = new TreeSet();
        for (AutoReply.Rule rule : AutoReply.rules(sharedPreferences)) {
            if (rule.picture != null) {
                treeSet.add(rule.picture);
            }
        }
        return treeSet;
    }

    static long limit(String str) {
        if (TEXT.equals(str)) {
            return 131072L;
        }
        if (HEADER.equals(str)) {
            return 4194304L;
        }
        if (FONT.equals(str)) {
            return 20971520L;
        }
        if (FONT_NAME.equals(str)) {
            return 1024L;
        }
        if (tab(str) != null) {
            return 4194304L;
        }
        if (str.startsWith(AUTO_REPLY) && AutoReplyPicture.validName(str.substring(AUTO_REPLY.length()))) {
            return 8388608L;
        }
        return account(str) != null ? 65536L : -1L;
    }

    private static String tab(String str) {
        if (!str.startsWith(TAB) || !str.endsWith(".png")) {
            return null;
        }
        String strSubstring = str.substring(TAB.length(), str.length() - ".png".length());
        if (Arrays.asList(TabIcons.SHOWN).contains(strSubstring)) {
            return strSubstring;
        }
        return null;
    }

    private static String account(String str) {
        if (!str.startsWith(SPECIAL) || !str.endsWith(".txt")) {
            return null;
        }
        String strSubstring = str.substring(SPECIAL.length(), str.length() - ".txt".length());
        if (SpecialContactsStore.validId(strSubstring)) {
            return strSubstring;
        }
        return null;
    }

    static Backup unzip(InputStream inputStream) throws IOException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            ZipInputStream zipInputStream = new ZipInputStream(inputStream);
            String str = null;
            int i = 0;
            long length = 0;
            int i2 = 0;
            while (true) {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry != null) {
                    i++;
                    if (i > MAX_ENTRIES) {
                        throw new ChoiceCodec.TooLarge();
                    }
                    String name = nextEntry.getName();
                    long jLimit = nextEntry.isDirectory() ? -1L : limit(name);
                    if (jLimit < 0) {
                        i2++;
                    } else {
                        if (linkedHashMap.containsKey(name) || (TEXT.equals(name) && str != null)) {
                            throw new IllegalArgumentException("Repeated entry");
                        }
                        byte[] upTo = readUpTo(zipInputStream, Math.min(jLimit, MAX_TOTAL - length));
                        length += (long) upTo.length;
                        if (TEXT.equals(name)) {
                            str = ChoiceCodec.read(new ByteArrayInputStream(upTo));
                        } else {
                            linkedHashMap.put(name, upTo);
                        }
                    }
                } else {
                    if (str == null) {
                        throw new IllegalArgumentException("No choices in the zip");
                    }
                    return new Backup(str, linkedHashMap, i2);
                }
            }
        } catch (EOFException | ZipException e) {
            throw new IllegalArgumentException("Damaged zip", e);
        }
    }

    private static byte[] readUpTo(InputStream inputStream, long j) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[MAX_SPECIAL];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            if (((long) byteArrayOutputStream.size()) + ((long) i) > j) {
                throw new ChoiceCodec.TooLarge();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    static Result restore(Context context, SharedPreferences sharedPreferences, Map<String, byte[]> map, Set<String> set) {
        String str;
        Boolean boolReplyPicture;
        Result result = new Result();
        Set<String> setPictures = pictures(sharedPreferences);
        for (Map.Entry<String, byte[]> entry : map.entrySet()) {
            String key = entry.getKey();
            byte[] value = entry.getValue();
            if (!FONT_NAME.equals(key)) {
                if (HEADER.equals(key)) {
                    str = "home_header";
                } else if (FONT.equals(key)) {
                    str = "custom_font";
                } else if (key.startsWith(TAB)) {
                    str = "tab_icons";
                } else {
                    str = key.startsWith(AUTO_REPLY) ? "auto_reply" : "special_contacts";
                }
                if (!set.contains(str)) {
                    result.unavailable++;
                } else if (!key.startsWith(AUTO_REPLY) || setPictures.contains(key.substring(AUTO_REPLY.length()))) {
                    try {
                        if (HEADER.equals(key)) {
                            boolReplyPicture = picture(value, HomeHeader.file(context), MAX_FONT_NAME_BYTES, 256, new ChoiceFiles$$ExternalSyntheticLambda1());
                        } else if (key.startsWith(TAB)) {
                            boolReplyPicture = picture(value, TabIcons.file(context, tab(key)), MAX_ENTRIES, MAX_ENTRIES, new ChoiceFiles$$ExternalSyntheticLambda2());
                        } else if (FONT.equals(key)) {
                            boolReplyPicture = font(context, sharedPreferences, value, map.get(FONT_NAME));
                        } else {
                            boolReplyPicture = key.startsWith(AUTO_REPLY) ? replyPicture(context, key.substring(AUTO_REPLY.length()), value) : special(context, account(key), value);
                        }
                    } catch (OutOfMemoryError | RuntimeException e) {
                        Log.w("MessengerLM", "A choice's file wasn't restored: " + e.getClass().getSimpleName());
                        boolReplyPicture = null;
                    }
                    if (boolReplyPicture == null) {
                        result.damaged++;
                    } else {
                        result.total++;
                        if (boolReplyPicture.booleanValue()) {
                            result.changed++;
                        }
                    }
                }
            }
        }
        return result;
    }

    private static Boolean picture(byte[] bArr, File file, int i, int i2, Runnable runnable) throws Throwable {
        if (Arrays.equals(bArr, HomeHeaderPicture.keep(file))) {
            return false;
        }
        try {
            HomeHeaderPicture.copy(new ByteArrayInputStream(bArr), file, new BooleanSupplier() { // from class: app.hushmessenger.extension.ChoiceFiles$$ExternalSyntheticLambda0
                @Override // java.util.function.BooleanSupplier
                public final boolean getAsBoolean() {
                    return ChoiceFiles.lambda$4();
                }
            }, i, i2, runnable);
            return true;
        } catch (HomeHeaderPicture.Refused e) {
            Log.w("MessengerLM", "A restored picture was turned down: " + String.valueOf(e.reason));
            return null;
        }
    }

    static /* synthetic */ boolean lambda$4() {
        return true;
    }

    private static Boolean font(Context context, final SharedPreferences sharedPreferences, byte[] bArr, byte[] bArr2) {
        final String strCleanFontName = FontFileRow.cleanFontName(bArr2 == null ? null : new String(bArr2, StandardCharsets.UTF_8));
        File file = FontFile.file(context);
        synchronized (FontFile.LOCK) {
            try {
                try {
                    if (strCleanFontName.equals(sharedPreferences.getString("custom_font_name", "")) && file.length() == bArr.length && Arrays.equals(bArr, Files.readAllBytes(file.toPath()))) {
                        return false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } catch (IOException e) {
            } catch (RuntimeException e2) {
            }
            try {
                FontFile.copy(new ByteArrayInputStream(bArr), file, OwnFont.fileCheck, new FontFile.Choice() { // from class: app.hushmessenger.extension.ChoiceFiles.1
                    private Object before;
                    private boolean wrote;

                    @Override // app.hushmessenger.extension.FontFile.Choice
                    public boolean save() {
                        this.before = sharedPreferences.getAll().get("custom_font_name");
                        this.wrote = true;
                        return sharedPreferences.edit().putString("custom_font_name", strCleanFontName).commit();
                    }

                    @Override // app.hushmessenger.extension.FontFile.Choice
                    public void undo() {
                        if (this.wrote) {
                            OwnFont.restore(sharedPreferences, "custom_font_name", this.before);
                        }
                    }
                });
                return true;
            } catch (FontFile.Refused e3) {
                Log.w("MessengerLM", "A restored font was turned down: " + String.valueOf(e3.reason));
                return null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00d9  */
    private static Boolean replyPicture(Context context, String str, byte[] bArr) throws Throwable {
        File fileCreateTempFile;
        File fileFileFor = AutoReplyPicture.fileFor(context, str);
        try {
            if (fileFileFor.length() == bArr.length && Arrays.equals(bArr, Files.readAllBytes(fileFileFor.toPath()))) {
                return false;
            }
        } catch (IOException e) {
        } catch (RuntimeException e2) {
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        File file = null;
        if (options.outWidth <= 0 || options.outHeight <= 0 || Math.max(options.outWidth, options.outHeight) > 2048 || !"image/jpeg".equals(options.outMimeType)) {
            return null;
        }
        File parentFile = fileFileFor.getParentFile();
        try {
            try {
                if (!parentFile.mkdirs() && !parentFile.isDirectory()) {
                    throw new IOException("No folder for the picture");
                }
                fileCreateTempFile = File.createTempFile("PIC_", ".part", parentFile);
                try {
                    Files.write(fileCreateTempFile.toPath(), bArr, new OpenOption[0]);
                    Files.move(fileCreateTempFile.toPath(), fileFileFor.toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
                    if (fileCreateTempFile != null && fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
                        Log.w("MessengerLM", "auto_reply: a half-restored picture stayed behind");
                    }
                    return true;
                } catch (IOException e3) {
                    e = e3;
                    Log.w("MessengerLM", "A restored auto reply picture wasn't saved: " + e.getClass().getSimpleName());
                    if (fileCreateTempFile != null) {
                        Log.w("MessengerLM", "auto_reply: a half-restored picture stayed behind");
                    }
                    return null;
                } catch (RuntimeException e4) {
                    e = e4;
                    Log.w("MessengerLM", "A restored auto reply picture wasn't saved: " + e.getClass().getSimpleName());
                    if (fileCreateTempFile != null) {
                        Log.w("MessengerLM", "auto_reply: a half-restored picture stayed behind");
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                file = parentFile;
                if (file != null && file.exists() && !file.delete()) {
                    Log.w("MessengerLM", "auto_reply: a half-restored picture stayed behind");
                }
                throw th;
            }
        } catch (IOException e5) {
            e = e5;
            fileCreateTempFile = null;
            Log.w("MessengerLM", "A restored auto reply picture wasn't saved: " + e.getClass().getSimpleName());
            if (fileCreateTempFile != null && fileCreateTempFile.exists() && !fileCreateTempFile.delete()) {
                Log.w("MessengerLM", "auto_reply: a half-restored picture stayed behind");
            }
            return null;
        } catch (RuntimeException e6) {
            e = e6;
            fileCreateTempFile = null;
            Log.w("MessengerLM", "A restored auto reply picture wasn't saved: " + e.getClass().getSimpleName());
            if (fileCreateTempFile != null) {
                Log.w("MessengerLM", "auto_reply: a half-restored picture stayed behind");
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            if (file != null) {
                Log.w("MessengerLM", "auto_reply: a half-restored picture stayed behind");
            }
            throw th;
        }
    }

    private static Boolean special(Context context, String str, byte[] bArr) {
        ArrayList<String[]> arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (String str2 : new String(bArr, StandardCharsets.UTF_8).split("\n")) {
            int iIndexOf = str2.indexOf(9);
            String strSubstring = iIndexOf < 0 ? str2 : str2.substring(0, iIndexOf);
            if (SpecialContactsStore.validId(strSubstring) && hashSet.add(strSubstring)) {
                arrayList.add(new String[]{strSubstring, iIndexOf < 0 ? "" : str2.substring(iIndexOf + 1)});
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        SpecialContactsStore specialContactsStoreStore = SpecialContacts.store(context, str);
        long asLong = SpecialContacts.clock.getAsLong();
        boolean z = false;
        for (String[] strArr : arrayList) {
            boolean z2 = true;
            if (specialContactsStoreStore.track(strArr[0], strArr[1], asLong) != SpecialContactsStore.Result.ADDED) {
                z2 = false;
            }
            z |= z2;
        }
        if (z) {
            SpecialContacts.restored(specialContactsStoreStore);
        }
        return Boolean.valueOf(z);
    }
}
