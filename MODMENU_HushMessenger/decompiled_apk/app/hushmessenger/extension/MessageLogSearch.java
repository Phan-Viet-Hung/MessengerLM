package app.hushmessenger.extension;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class MessageLogSearch {
    static final int ALL = 0;
    static final int DIRECT = 1;
    private static final char D_WITH_STROKE = 273;
    static final int GROUPS = 2;
    private static final Pattern MARKS = Pattern.compile("\\p{M}+");

    private MessageLogSearch() {
    }

    static String fold(String str) {
        return MARKS.matcher(Normalizer.normalize(str, Normalizer.Form.NFD)).replaceAll("").toLowerCase(Locale.ROOT).replace(D_WITH_STROKE, 'd');
    }

    static boolean direct(MessageLog.Entry entry) {
        return !entry.thread.isEmpty() && ChatNotifications.oneToOne(entry.thread);
    }

    static boolean ofKind(MessageLog.Entry entry, int i) {
        if (i == 0) {
            return true;
        }
        if (entry.thread.isEmpty()) {
            return false;
        }
        return direct(entry) == (i == 1);
    }

    static final class Chat {
        int count;
        final long latest;
        final String name;
        final MessageLog.Entry newest;
        final String thread;

        Chat(String str, String str2, MessageLog.Entry entry) {
            this.thread = str;
            this.name = str2;
            this.latest = entry.time;
            this.newest = entry;
        }
    }

    static List<Chat> chats(List<MessageLog.Entry> list) {
        return chats(list, Collections.emptyMap());
    }

    static List<Chat> chats(List<MessageLog.Entry> list, Map<String, String> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (MessageLog.Entry entry : list) {
            Chat chat = (Chat) linkedHashMap.get(entry.thread);
            if (chat == null) {
                String strName = map.get(entry.thread);
                String str = entry.thread;
                if (strName == null) {
                    strName = name(list, entry.thread);
                }
                Chat chat2 = new Chat(str, strName, entry);
                linkedHashMap.put(entry.thread, chat2);
                chat = chat2;
            }
            chat.count++;
        }
        return new ArrayList(linkedHashMap.values());
    }

    private static String name(List<MessageLog.Entry> list, String str) {
        String str2 = "";
        for (MessageLog.Entry entry : list) {
            if (entry.thread.equals(str)) {
                if (!entry.chat.isEmpty()) {
                    return entry.chat;
                }
                if (str2.isEmpty()) {
                    str2 = entry.sender;
                }
            }
        }
        return str2;
    }

    static final class Index {
        private final List<MessageLog.Entry> entries;
        private final String[] folded;
        private final Map<String, String> foldedNames;
        private final Map<String, String> groupNames;
        final boolean hasUnsent;
        private final Map<String, String> known;
        private final Map<String, String> names;

        Index(List<MessageLog.Entry> list) {
            this(list, Collections.emptyMap());
        }

        Index(List<MessageLog.Entry> list, Map<String, String> map) {
            this.foldedNames = new HashMap();
            this.known = new HashMap();
            this.groupNames = new HashMap();
            this.entries = list;
            this.names = new HashMap(map);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.foldedNames.put(entry.getKey(), MessageLogSearch.fold(entry.getValue()));
            }
            this.folded = new String[list.size()];
            boolean z = false;
            for (int i = 0; i < this.folded.length; i++) {
                MessageLog.Entry entry2 = list.get(i);
                this.folded[i] = MessageLogSearch.fold(entry2.text + "\n" + entry2.sender + "\n" + entry2.chat);
                z |= entry2.unsent;
                if (!entry2.chat.isEmpty()) {
                    this.groupNames.putIfAbsent(entry2.thread, entry2.chat);
                    this.known.put(entry2.thread, this.groupNames.get(entry2.thread));
                } else if (!entry2.sender.isEmpty() && !this.groupNames.containsKey(entry2.thread)) {
                    this.known.putIfAbsent(entry2.thread, entry2.sender);
                }
            }
            this.hasUnsent = z;
        }

        String picked(String str) {
            String str2 = this.names.get(str);
            return str2 == null ? "" : str2;
        }

        String chatName(String str) {
            String strPicked = picked(str);
            if (!strPicked.isEmpty()) {
                return strPicked;
            }
            String str2 = this.known.get(str);
            return str2 == null ? "" : str2;
        }

        String groupName(String str) {
            String strPicked = picked(str);
            if (!strPicked.isEmpty()) {
                return strPicked;
            }
            String str2 = this.groupNames.get(str);
            return str2 == null ? "" : str2;
        }

        Map<String, String> names() {
            return Collections.unmodifiableMap(this.names);
        }

        void rename(String str, String str2) {
            if (str2 == null || str2.isEmpty()) {
                this.names.remove(str);
                this.foldedNames.remove(str);
            } else {
                this.names.put(str, str2);
                this.foldedNames.put(str, MessageLogSearch.fold(str2));
            }
        }

        List<MessageLog.Entry> find(String str, String str2, boolean z) {
            return find(str, str2, z, 0);
        }

        List<MessageLog.Entry> find(String str, String str2, boolean z, int i) {
            String[] strArrSplit = MessageLogSearch.fold(str).trim().split("\\s+");
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.folded.length; i2++) {
                MessageLog.Entry entry = this.entries.get(i2);
                if ((str2 == null || str2.equals(entry.thread)) && ((!z || entry.unsent) && (str2 != null || MessageLogSearch.ofKind(entry, i)))) {
                    String str3 = this.foldedNames.get(entry.thread);
                    boolean z2 = true;
                    for (String str4 : strArrSplit) {
                        z2 &= this.folded[i2].contains(str4) || (str3 != null && str3.contains(str4));
                    }
                    if (z2) {
                        arrayList.add(entry);
                    }
                }
            }
            return arrayList;
        }
    }
}
