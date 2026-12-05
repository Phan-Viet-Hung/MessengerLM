package app.hushmessenger.extension;

import java.text.Normalizer;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class SettingsSearch {
    private SettingsSearch() {
    }

    static String normalized(CharSequence charSequence) {
        return charSequence == null ? "" : Normalizer.normalize(charSequence, Normalizer.Form.NFD).replaceAll("\\p{M}+", "").toLowerCase(Locale.ROOT);
    }

    static List<String> terms(CharSequence charSequence) {
        String strTrim = normalized(charSequence).trim();
        return strTrim.isEmpty() ? Collections.emptyList() : Collections.unmodifiableList(Arrays.asList(strTrim.split("\\s+")));
    }

    static boolean matches(List<String> list, CharSequence... charSequenceArr) {
        boolean z;
        if (list.isEmpty()) {
            return true;
        }
        int length = charSequenceArr == null ? 0 : charSequenceArr.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = normalized(charSequenceArr[i]);
        }
        for (String str : list) {
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = false;
                    break;
                }
                if (!strArr[i2].contains(str)) {
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }
}
