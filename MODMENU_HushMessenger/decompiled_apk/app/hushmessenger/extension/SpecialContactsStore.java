package app.hushmessenger.extension;

import android.util.AtomicFile;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.IntPredicate;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class SpecialContactsStore {
    static final int MAX_EVENTS = 500;
    static final int MAX_PEOPLE = 50;
    static final String NAME = "name";
    static final String OFFLINE = "offline";
    static final String ONLINE = "online";
    static final long SEEN_AGAIN_MILLIS = 60000;
    static final String TRACKED = "tracked";
    static final String TYPING = "typing";
    static final long TYPING_BURST_MILLIS = 30000;
    final String account;
    private final File folder;
    private boolean loaded;
    private final LinkedHashMap<String, Record> records = new LinkedHashMap<>();
    private volatile Set<String> ids = Collections.emptySet();
    private volatile Set<String> names = Collections.emptySet();

    enum Result {
        ADDED,
        ALREADY,
        FULL,
        FAILED;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Result[] valuesCustom() {
            Result[] resultArrValuesCustom = values();
            int length = resultArrValuesCustom.length;
            Result[] resultArr = new Result[length];
            System.arraycopy(resultArrValuesCustom, 0, resultArr, 0, length);
            return resultArr;
        }
    }

    static final class Event {
        final long at;
        final String detail;
        final String kind;

        Event(long j, String str, String str2) {
            this.at = j;
            this.kind = str;
            this.detail = str2;
        }
    }

    static final class Person {
        final String id;
        final Event latest;
        final String name;
        final long since;

        Person(String str, String str2, long j, Event event) {
            this.id = str;
            this.name = str2;
            this.since = j;
            this.latest = event;
        }
    }

    private static final class Record {
        final ArrayList<Event> events = new ArrayList<>();
        final String id;
        long lastActive;
        String name;
        String presence;
        final long since;
        long typedAt;

        Record(String str, String str2, long j) {
            this.id = str;
            this.name = str2;
            this.since = j;
        }
    }

    SpecialContactsStore(File file) {
        this.folder = file;
        this.account = file.getName();
    }

    static /* synthetic */ boolean lambda$0(int i) {
        return i >= 48 && i <= 57;
    }

    static boolean validId(String str) {
        return str != null && str.length() <= 20 && !str.isEmpty() && str.chars().allMatch(new IntPredicate() { // from class: app.hushmessenger.extension.SpecialContactsStore$$ExternalSyntheticLambda0
            @Override // java.util.function.IntPredicate
            public final boolean test(int i) {
                return SpecialContactsStore.lambda$0(i);
            }
        });
    }

    Set<String> ids() {
        return this.ids;
    }

    Set<String> names() {
        return this.names;
    }

    synchronized void load() {
        if (this.loaded) {
            return;
        }
        this.loaded = true;
        File[] fileArrListFiles = this.folder.listFiles();
        TreeSet<String> treeSet = new TreeSet();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                String name = file.getName();
                int iIndexOf = name.indexOf(46);
                String strSubstring = iIndexOf < 0 ? "" : name.substring(iIndexOf);
                if (iIndexOf > 0 && validId(name.substring(0, iIndexOf)) && (strSubstring.equals(".json") || strSubstring.equals(".json.bak") || strSubstring.equals(".json.new"))) {
                    treeSet.add(name.substring(0, iIndexOf));
                }
            }
        }
        for (String str : treeSet) {
            if (this.records.size() >= MAX_PEOPLE) {
                break;
            }
            Record record = read(str);
            if (record == null) {
                Record record2 = new Record(str, "", System.currentTimeMillis());
                this.records.put(str, record2);
                save(record2);
            } else {
                this.records.put(str, record);
            }
        }
        publish();
    }

    synchronized Result track(String str, String str2, long j) {
        load();
        if (!validId(str)) {
            return Result.FAILED;
        }
        if (this.records.containsKey(str)) {
            return Result.ALREADY;
        }
        if (this.records.size() >= MAX_PEOPLE) {
            return Result.FULL;
        }
        Record record = new Record(str, clean(str2), j);
        append(record, j, TRACKED, "");
        this.records.put(str, record);
        if (!save(record)) {
            this.records.remove(str);
            new AtomicFile(file(str)).delete();
            return Result.FAILED;
        }
        publish();
        return Result.ADDED;
    }

    synchronized boolean untrack(String str) {
        load();
        if (!this.records.containsKey(str)) {
            return false;
        }
        new AtomicFile(file(str)).delete();
        if (file(str).exists()) {
            return false;
        }
        this.records.remove(str);
        publish();
        return true;
    }

    synchronized boolean clearHistory(String str) {
        load();
        Record record = this.records.get(str);
        if (record == null) {
            return false;
        }
        record.events.clear();
        record.presence = null;
        return save(record);
    }

    synchronized int count() {
        load();
        return this.records.size();
    }

    synchronized List<Person> people() {
        ArrayList arrayList;
        load();
        arrayList = new ArrayList();
        for (Record record : this.records.values()) {
            arrayList.add(new Person(record.id, record.name, record.since, record.events.isEmpty() ? null : record.events.get(record.events.size() - 1)));
        }
        arrayList.sort(new Comparator() { // from class: app.hushmessenger.extension.SpecialContactsStore$$ExternalSyntheticLambda1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(SpecialContactsStore.at((SpecialContactsStore.Person) obj2), SpecialContactsStore.at((SpecialContactsStore.Person) obj));
            }
        });
        return arrayList;
    }

    synchronized List<Event> history(String str) {
        load();
        Record record = this.records.get(str);
        if (record == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(record.events);
        Collections.reverse(arrayList);
        return arrayList;
    }

    synchronized boolean presence(String str, boolean z, long j, long j2) {
        load();
        Record record = this.records.get(str);
        if (record == null) {
            return false;
        }
        if (j <= 0) {
            j = 0;
        } else if (j <= 100000000000L) {
            j *= 1000;
        }
        long j3 = record.lastActive;
        if (j > j3) {
            record.lastActive = j;
        }
        if (z) {
            if (ONLINE.equals(record.presence)) {
                return false;
            }
            append(record, j2, ONLINE, "");
            return save(record);
        }
        if (j <= 0) {
            return false;
        }
        if (!ONLINE.equals(record.presence) && record.presence != null && j <= j3 + SEEN_AGAIN_MILLIS) {
            return false;
        }
        append(record, j2, OFFLINE, Long.toString(j));
        return save(record);
    }

    synchronized boolean typing(String str, long j) {
        load();
        Record record = this.records.get(str);
        if (record == null) {
            return false;
        }
        if (record.typedAt > 0 && j >= record.typedAt && j - record.typedAt < TYPING_BURST_MILLIS) {
            return false;
        }
        record.typedAt = j;
        append(record, j, TYPING, "");
        return save(record);
    }

    synchronized boolean named(String str, String str2, long j) {
        load();
        Record record = this.records.get(str);
        String strClean = clean(str2);
        if (record != null && !strClean.isEmpty() && !strClean.equals(record.name)) {
            if (!record.name.isEmpty()) {
                append(record, j, NAME, record.name + "\n" + strClean);
            }
            record.name = strClean;
            publish();
            return save(record);
        }
        return false;
    }

    private static long at(Person person) {
        return person.latest == null ? person.since : person.latest.at;
    }

    private static void append(Record record, long j, String str, String str2) {
        record.events.add(new Event(j, str, str2));
        if (record.events.size() > MAX_EVENTS) {
            record.events.remove(0);
        }
        if (ONLINE.equals(str) || OFFLINE.equals(str)) {
            record.presence = str;
        }
    }

    private void publish() {
        this.ids = Collections.unmodifiableSet(new HashSet(this.records.keySet()));
        HashSet hashSet = new HashSet();
        for (Record record : this.records.values()) {
            if (!record.name.isEmpty()) {
                hashSet.add(record.name.toLowerCase(Locale.ROOT));
            }
        }
        this.names = Collections.unmodifiableSet(hashSet);
    }

    private File file(String str) {
        return new File(this.folder, str + ".json");
    }

    private static String clean(String str) {
        return str == null ? "" : str.replace('\t', ' ').replace('\n', ' ').replace('\r', ' ').trim();
    }

    private Record read(String str) {
        try {
            JSONObject jSONObject = new JSONObject(new String(new AtomicFile(file(str)).readFully(), StandardCharsets.UTF_8));
            if (jSONObject.optInt("v") == 1 && str.equals(jSONObject.optString("id"))) {
                Record record = new Record(str, clean(jSONObject.optString(NAME)), jSONObject.optLong("since"));
                record.lastActive = jSONObject.optLong("last");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("events");
                for (int i = 0; jSONArrayOptJSONArray != null && i < jSONArrayOptJSONArray.length(); i++) {
                    JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONArray(i);
                    if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() == 3) {
                        String strOptString = jSONArrayOptJSONArray2.optString(1);
                        if (strOptString.equals(TRACKED) || strOptString.equals(ONLINE) || strOptString.equals(OFFLINE) || strOptString.equals(TYPING) || strOptString.equals(NAME)) {
                            append(record, jSONArrayOptJSONArray2.optLong(0), strOptString, jSONArrayOptJSONArray2.optString(2));
                        }
                    }
                }
                return record;
            }
            return null;
        } catch (IOException | RuntimeException | JSONException e) {
            Log.w("MessengerLM", "Special contacts: a history file couldn't be read: " + e.getClass().getSimpleName());
            return null;
        }
    }

    private boolean save(Record record) {
        AtomicFile atomicFile = new AtomicFile(file(record.id));
        try {
            if (!this.folder.mkdirs() && !this.folder.isDirectory()) {
                throw new IOException("No folder for special contacts");
            }
            JSONArray jSONArray = new JSONArray();
            for (Event event : record.events) {
                jSONArray.put(new JSONArray().put(event.at).put(event.kind).put(event.detail));
            }
            JSONObject jSONObjectPut = new JSONObject().put("v", 1).put("id", record.id).put(NAME, record.name).put("since", record.since).put("last", record.lastActive).put("events", jSONArray);
            FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
            fileOutputStreamStartWrite.write(jSONObjectPut.toString().getBytes(StandardCharsets.UTF_8));
            atomicFile.finishWrite(fileOutputStreamStartWrite);
            return true;
        } catch (IOException | RuntimeException | JSONException e) {
            if (0 != 0) {
                atomicFile.failWrite(null);
            }
            Log.w("MessengerLM", "Special contacts: a history file couldn't be saved: " + e.getClass().getSimpleName());
            return false;
        }
    }
}
