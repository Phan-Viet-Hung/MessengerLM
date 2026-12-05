package app.hushmessenger.extension;

import android.content.pm.PackageManager;
import android.text.InputFilter;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
public final class NoteLimit {
    private static final String KEY = "longer_notes";
    static final int LIMIT = 500;
    private static Field limit;

    private NoteLimit() {
    }

    public static int raise(InputFilter inputFilter, int i) throws PackageManager.NameNotFoundException {
        try {
            if (!Settings.longerNotes()) {
                Field field = limit;
                if (field != null && field.getDeclaringClass() == inputFilter.getClass() && field.getInt(inputFilter) == LIMIT) {
                    field.setInt(inputFilter, i);
                }
                return i;
            }
            Field fieldLimitOf = limitOf(inputFilter.getClass());
            if (fieldLimitOf == null) {
                throw new IllegalStateException("No single limit field in " + inputFilter.getClass().getName());
            }
            int iMax = Math.max(i, LIMIT);
            int i2 = fieldLimitOf.getInt(inputFilter);
            if (i2 != iMax) {
                if (i2 != i) {
                    throw new IllegalStateException("Unexpected note limit " + i2);
                }
                fieldLimitOf.setInt(inputFilter, iMax);
            }
            return iMax;
        } catch (LinkageError | ReflectiveOperationException | RuntimeException e) {
            Settings.hookFailed(KEY, "Can't change the note limit", e);
            return i;
        }
    }

    private static Field limitOf(Class<?> cls) {
        Field field = limit;
        if (field != null && field.getDeclaringClass() == cls) {
            return field;
        }
        Field field2 = null;
        for (Field field3 : cls.getDeclaredFields()) {
            if (!Modifier.isStatic(field3.getModifiers()) && field3.getType() == Integer.TYPE) {
                if (field2 != null) {
                    return null;
                }
                field2 = field3;
            }
        }
        if (field2 != null) {
            field2.setAccessible(true);
            limit = field2;
        }
        return field2;
    }
}
