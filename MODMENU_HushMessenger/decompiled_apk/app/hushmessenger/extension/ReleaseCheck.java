package app.hushmessenger.extension;

import android.content.SharedPreferences;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.time.DateTimeException;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/home/work_messengerlm/raw/classes15.dex */
final class ReleaseCheck {
    static final String CACHE_KEY = "update_release_cache";
    static final long COOLDOWN_MS = 3600000;
    static final String FAILURES_KEY = "update_retry_count";
    static final int MAX_CACHE_CHARS = 1024;
    static final long MAX_RETRY_MS = 86400000;
    static final String RETRY_ENDPOINT_KEY = "update_retry_endpoint";
    static final String RETRY_KEY = "update_retry_at";
    final long checkedAt;
    final String endpoint;
    final String etag;
    final String page;
    final String tag;

    private ReleaseCheck(String str, String str2, String str3, String str4, long j) throws IOException {
        if (str == null || str.length() > 256 || str.indexOf(10) >= 0 || str.indexOf(13) >= 0 || !validTag(str2) || str3 == null || str3.isEmpty() || !str3.equals(UpdateCheck.releasePage(str3, str2)) || j <= 0) {
            throw new IOException("Invalid cached release");
        }
        this.endpoint = str;
        this.tag = str2;
        this.page = str3;
        this.etag = validEtag(str4) ? str4 : "";
        this.checkedAt = j;
    }

    static boolean validTag(String str) {
        if (str == null || str.length() > 128 || !str.matches("v?(0|[1-9][0-9]*)\\.(0|[1-9][0-9]*)\\.(0|[1-9][0-9]*)(?:-[0-9A-Za-z-]+(?:\\.[0-9A-Za-z-]+)*)?(?:\\+[0-9A-Za-z-]+(?:\\.[0-9A-Za-z-]+)*)?")) {
            return false;
        }
        String[] strArrSplit = str.split("\\+", 2)[0].split("-", 2);
        if (strArrSplit.length == 2) {
            for (String str2 : strArrSplit[1].split("\\.")) {
                if (str2.matches("0[0-9]+")) {
                    return false;
                }
            }
        }
        return true;
    }

    static boolean validEtag(String str) {
        return str != null && str.length() <= 256 && str.matches("(?:W/)?\"[\\x21\\x23-\\x7E]+\"");
    }

    String version() {
        return this.tag.startsWith("v") ? this.tag.substring(1) : this.tag;
    }

    boolean recent(long j) {
        return j >= this.checkedAt && j - this.checkedAt < COOLDOWN_MS;
    }

    String encode() {
        return "1\n" + this.endpoint + "\n" + this.tag + "\n" + this.page + "\n" + this.etag + "\n" + this.checkedAt;
    }

    static ReleaseCheck cached(SharedPreferences sharedPreferences, String str, long j) {
        try {
            String string = sharedPreferences.getString(CACHE_KEY, "");
            if (string != null && string.length() <= MAX_CACHE_CHARS) {
                String[] strArrSplit = string.split("\n", -1);
                if (strArrSplit.length == 6 && "1".equals(strArrSplit[0]) && str.equals(strArrSplit[1])) {
                    if ((!strArrSplit[4].isEmpty() && !validEtag(strArrSplit[4])) || !strArrSplit[5].matches("[1-9][0-9]{0,18}")) {
                        return null;
                    }
                    long j2 = Long.parseLong(strArrSplit[5]);
                    if (j2 > j) {
                        return null;
                    }
                    return new ReleaseCheck(strArrSplit[1], strArrSplit[2], strArrSplit[3], strArrSplit[4], j2);
                }
                return null;
            }
            return null;
        } catch (IOException | ClassCastException | IllegalArgumentException e) {
            return null;
        }
    }

    static ReleaseCheck parse(String str, String str2, String str3, long j) throws IOException {
        Throwable th = null;
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                jsonReader.setLenient(false);
                jsonReader.beginObject();
                String strNextString = null;
                String strNextString2 = null;
                while (jsonReader.hasNext()) {
                    str2 = str2;
                    str3 = str3;
                    j = j;
                    String strNextName = jsonReader.nextName();
                    if ("tag_name".equals(strNextName) || "html_url".equals(strNextName)) {
                        if (jsonReader.peek() != JsonToken.STRING) {
                            throw new IOException("Invalid release field type");
                        }
                        if ("tag_name".equals(strNextName)) {
                            if (strNextString != null) {
                                throw new IOException("Duplicate release tag");
                            }
                            strNextString = jsonReader.nextString();
                        } else {
                            if (strNextString2 != null) {
                                throw new IOException("Duplicate release URL");
                            }
                            strNextString2 = jsonReader.nextString();
                        }
                    } else {
                        jsonReader.skipValue();
                    }
                }
                jsonReader.endObject();
                if (jsonReader.peek() != JsonToken.END_DOCUMENT) {
                    throw new IOException("Trailing release data");
                }
                jsonReader.close();
                if (strNextString2 == null) {
                    throw new IOException("Missing release URL");
                }
                return new ReleaseCheck(str2, strNextString, strNextString2, str3, j);
            } catch (Throwable th2) {
                jsonReader.close();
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

    ReleaseCheck revalidated(String str, long j) throws IOException {
        if (this.etag.isEmpty() || str == null || this.etag.equals(str)) {
            return new ReleaseCheck(this.endpoint, this.tag, this.page, this.etag, j);
        }
        return null;
    }

    static long retryDeadline(SharedPreferences sharedPreferences, String str, long j) {
        try {
            long jMax = str.equals(sharedPreferences.getString(RETRY_ENDPOINT_KEY, "")) ? Math.max(0L, sharedPreferences.getLong(RETRY_KEY, 0L)) : 0L;
            if (jMax > dayAhead(j)) {
                return 0L;
            }
            return jMax;
        } catch (ClassCastException e) {
            return 0L;
        }
    }

    private static long dayAhead(long j) {
        if (j > 9223372036768375807L) {
            return Long.MAX_VALUE;
        }
        return j + MAX_RETRY_MS;
    }

    static int failures(SharedPreferences sharedPreferences) {
        try {
            return Math.max(0, Math.min(6, sharedPreferences.getInt(FAILURES_KEY, 0)));
        } catch (ClassCastException e) {
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003b  */
    static long retryAt(HttpURLConnection httpURLConnection, long j, int i) {
        long jMax;
        String headerField = httpURLConnection.getHeaderField("Retry-After");
        if (headerField != null && headerField.length() <= 64) {
            try {
                long j2 = Long.parseLong(headerField);
                if (j2 >= 0) {
                    jMax = Math.addExact(j, Math.multiplyExact(j2, 1000L));
                } else {
                    jMax = -1;
                }
            } catch (ArithmeticException | IllegalArgumentException e) {
                try {
                    jMax = ZonedDateTime.parse(headerField, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant().toEpochMilli();
                } catch (ArithmeticException e2) {
                    jMax = -1;
                } catch (DateTimeException e3) {
                    jMax = -1;
                }
            }
        } else {
            jMax = -1;
        }
        String headerField2 = httpURLConnection.getHeaderField("X-RateLimit-Reset");
        if ("0".equals(httpURLConnection.getHeaderField("X-RateLimit-Remaining")) && headerField2 != null && headerField2.length() <= 20) {
            try {
                long j3 = Long.parseLong(headerField2);
                if (j3 >= 0) {
                    jMax = Math.max(jMax, Math.multiplyExact(j3, 1000L));
                }
            } catch (ArithmeticException e4) {
            } catch (IllegalArgumentException e5) {
            }
        }
        long jAddExact = Math.addExact(j, 60000 << Math.min(6, i));
        return jMax >= 0 ? Math.min(dayAhead(j), Math.max(jAddExact, jMax)) : jAddExact;
    }
}
