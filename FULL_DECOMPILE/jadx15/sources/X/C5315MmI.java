package X;

import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.MmI, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5315MmI {
    public static final C5307Mm5 A00(CFi cFi, String str, List list, C4740Mas c4740Mas, long j, boolean z) {
        C5086Mgk c5086Mgk = C5086Mgk.A00;
        CGd cGdA06 = cFi.A06(CGd.class, "view_model");
        NQD nqd = new NQD();
        nqd.A00 = cGdA06;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5086Mgk.A01(new C5146Mhl(str, cFi.A0E("header"), list, nqd, c4740Mas, j, z));
    }

    public static final void A01(Boolean bool, Exception exc, String str, String str2, String str3, String str4, java.util.Map map, Set set, MGN mgn) {
        String message;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C4671MYt c4671MYt = (C4671MYt) it.next();
            02y r9 = 02y.A00("response_id", str);
            02y r10 = 02y.A00("chunk_id", str2);
            String str5 = mgn.surface.stringValue;
            Locale locale = Locale.ROOT;
            02y r11 = 02y.A00("surface", str5.toLowerCase(locale));
            02y r12 = AbstractC1603L6w.A0t(locale, mgn);
            02y r13 = 02y.A00("thread_type", str4);
            02y r14 = 02y.A00("is_forwarded", bool != null ? String.valueOf(bool.booleanValue()) : null);
            02y r15 = 02y.A00("is_optimistic", (Object) null);
            if (str3 != null) {
                message = str3;
            } else if (exc == null || (message = exc.getMessage()) == null) {
                message = "unknown";
            }
            LinkedHashMap linkedHashMapA0B = 4NS.A0B(AbstractC4554MUf.A00(r9, r10, r11, r12, r13, r14, r15, 02y.A00("error_message", message), 02y.A00("error_type", exc != null ? 001.A0d(exc) : "UnifiedResponseRepository")), map);
            String str6 = (String) linkedHashMapA0B.get("error_message");
            if (str6 != null) {
                c4671MYt.A02.markerAnnotate(665795641, "error_message", str6);
            }
            String str7 = (String) linkedHashMapA0B.get("error_type");
            if (str7 != null) {
                c4671MYt.A02.markerAnnotate(665795641, "error_type", str7);
            }
            C4671MYt.A00("failed_to_parse", c4671MYt, 665795641, (short) 3);
        }
    }

    public static final void A02(Boolean bool, String str, String str2, String str3, Set set, MGN mgn) {
        csz.A0q(set, 0);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C4671MYt c4671MYt = (C4671MYt) it.next();
            02y r15 = 02y.A00("response_id", str);
            02y r16 = 02y.A00("chunk_id", str2);
            String str4 = mgn.surface.stringValue;
            Locale locale = Locale.ROOT;
            java.util.Map mapA00 = AbstractC4554MUf.A00(r15, r16, 02y.A00("surface", str4.toLowerCase(locale)), AbstractC1603L6w.A0t(locale, mgn), 02y.A00("thread_type", str3), 02y.A00("is_forwarded", bool != null ? String.valueOf(bool.booleanValue()) : null), 02y.A00("is_optimistic", (Object) null));
            String strA0h = 001.A0h("response_id", mapA00);
            if (strA0h != null) {
                c4671MYt.A06 = strA0h;
                35e.A00(c4671MYt.A02, new 35d(strA0h, true), TimeUnit.NANOSECONDS, 665795641, 0, -1L, true);
                c4671MYt.A05 = strA0h;
                c4671MYt.A02.markerAnnotate(665795641, "response_id", strA0h);
                String strA0h2 = 001.A0h("chunk_id", mapA00);
                if (strA0h2 != null) {
                    c4671MYt.A03 = strA0h2;
                    c4671MYt.A02.markerAnnotate(665795641, "chunk_id", strA0h2);
                }
                AbstractC1603L6w.A1T("surface", mapA00, c4671MYt, 665795641);
                AbstractC1603L6w.A1T("product", mapA00, c4671MYt, 665795641);
                String strA0h3 = 001.A0h("thread_type", mapA00);
                if (strA0h3 != null) {
                    c4671MYt.A07 = strA0h3;
                    c4671MYt.A02.markerAnnotate(665795641, "thread_type", strA0h3);
                }
                AbstractC1603L6w.A1T("is_forwarded", mapA00, c4671MYt, 665795641);
                String strA0h4 = 001.A0h("is_optimistic", mapA00);
                if (strA0h4 != null) {
                    c4671MYt.A04 = strA0h4;
                    c4671MYt.A02.markerAnnotate(665795641, "is_optimistic", strA0h4);
                }
            }
        }
    }

    public static final void A03(Integer num, Set set) {
        String str;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C4671MYt c4671MYt = (C4671MYt) it.next();
            switch (num.intValue()) {
                case 0:
                    str = "parse_nested_responses";
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    str = "parse_embedded_screens";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "parse_sections";
                    break;
                default:
                    str = "parse_footer_sections";
                    break;
            }
            String strA0h = 001.A0h("subspan_name", AbstractC4554MUf.A00(02y.A01("subspan_name", str)));
            if (strA0h != null) {
                c4671MYt.A02.markerPoint(665795641, 0SF.A0b(strA0h, "_end"));
            }
        }
    }

    public static final void A04(Integer num, Set set) {
        String str;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            C4671MYt c4671MYt = (C4671MYt) it.next();
            switch (num.intValue()) {
                case 0:
                    str = "parse_nested_responses";
                    break;
                case TonePalette.NEUTRAL /* 1 */:
                    str = "parse_embedded_screens";
                    break;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                    str = "parse_sections";
                    break;
                default:
                    str = "parse_footer_sections";
                    break;
            }
            String strA0h = 001.A0h("subspan_name", AbstractC4554MUf.A00(02y.A01("subspan_name", str)));
            if (strA0h != null) {
                c4671MYt.A02.markerPoint(665795641, 0SF.A0b(strA0h, 000.A00(119)));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02ff A[Catch: all -> 0x06cb, TryCatch #8 {all -> 0x06cb, blocks: (B:40:0x013f, B:41:0x0159, B:43:0x015f, B:45:0x0165, B:47:0x016d, B:48:0x0192, B:50:0x0198, B:52:0x01a7, B:53:0x01bf, B:55:0x01c5, B:56:0x01e3, B:58:0x01e9, B:60:0x020c, B:62:0x0227, B:63:0x022b, B:65:0x023a, B:66:0x023c, B:67:0x0244, B:69:0x024a, B:71:0x0259, B:74:0x026a, B:76:0x0273, B:78:0x0279, B:85:0x0287, B:87:0x02a4, B:88:0x02af, B:90:0x02ba, B:92:0x02d1, B:94:0x02d7, B:96:0x02e5, B:100:0x02f1, B:101:0x02f9, B:103:0x02ff, B:105:0x030e, B:107:0x031b, B:108:0x031f, B:110:0x032a, B:112:0x0341, B:114:0x0347, B:116:0x0355, B:120:0x0361, B:121:0x0369, B:123:0x036f, B:125:0x037e, B:126:0x0389, B:127:0x0391, B:129:0x0397, B:132:0x03b1, B:134:0x03b7, B:136:0x03bd, B:138:0x03cf, B:140:0x03d5, B:142:0x03e4, B:143:0x03f7, B:145:0x040b, B:147:0x041c, B:117:0x035a, B:97:0x02ea, B:148:0x0427, B:150:0x042d, B:151:0x0435, B:153:0x043b, B:155:0x0448, B:156:0x044c, B:157:0x0452, B:159:0x046a, B:160:0x046c, B:162:0x0470, B:201:0x04fe, B:203:0x050d, B:165:0x0478, B:166:0x047c, B:168:0x0482, B:170:0x0491, B:173:0x049e, B:176:0x04a5, B:178:0x04ae, B:181:0x04bb, B:184:0x04c2, B:186:0x04cb, B:189:0x04d8, B:192:0x04df, B:194:0x04e8, B:197:0x04f5, B:204:0x0514, B:205:0x051d, B:206:0x052d, B:208:0x0533, B:210:0x0542, B:212:0x0556, B:214:0x055f, B:215:0x0577, B:217:0x057d, B:218:0x0587, B:220:0x0592, B:226:0x05af, B:227:0x05b1, B:222:0x059c, B:224:0x05a2), top: B:286:0x013f, outer: #7, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0341 A[Catch: IllegalAccessException | NoSuchMethodException -> 0x035a, all -> 0x06cb, TryCatch #1 {IllegalAccessException | NoSuchMethodException -> 0x035a, blocks: (B:110:0x032a, B:112:0x0341, B:114:0x0347, B:114:0x0347, B:116:0x0355, B:116:0x0355), top: B:273:0x032a, outer: #8 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x0360  */
    /* JADX WARN: Code duplicated, block: B:123:0x036f A[Catch: all -> 0x06cb, TryCatch #8 {all -> 0x06cb, blocks: (B:40:0x013f, B:41:0x0159, B:43:0x015f, B:45:0x0165, B:47:0x016d, B:48:0x0192, B:50:0x0198, B:52:0x01a7, B:53:0x01bf, B:55:0x01c5, B:56:0x01e3, B:58:0x01e9, B:60:0x020c, B:62:0x0227, B:63:0x022b, B:65:0x023a, B:66:0x023c, B:67:0x0244, B:69:0x024a, B:71:0x0259, B:74:0x026a, B:76:0x0273, B:78:0x0279, B:85:0x0287, B:87:0x02a4, B:88:0x02af, B:90:0x02ba, B:92:0x02d1, B:94:0x02d7, B:96:0x02e5, B:100:0x02f1, B:101:0x02f9, B:103:0x02ff, B:105:0x030e, B:107:0x031b, B:108:0x031f, B:110:0x032a, B:112:0x0341, B:114:0x0347, B:116:0x0355, B:120:0x0361, B:121:0x0369, B:123:0x036f, B:125:0x037e, B:126:0x0389, B:127:0x0391, B:129:0x0397, B:132:0x03b1, B:134:0x03b7, B:136:0x03bd, B:138:0x03cf, B:140:0x03d5, B:142:0x03e4, B:143:0x03f7, B:145:0x040b, B:147:0x041c, B:117:0x035a, B:97:0x02ea, B:148:0x0427, B:150:0x042d, B:151:0x0435, B:153:0x043b, B:155:0x0448, B:156:0x044c, B:157:0x0452, B:159:0x046a, B:160:0x046c, B:162:0x0470, B:201:0x04fe, B:203:0x050d, B:165:0x0478, B:166:0x047c, B:168:0x0482, B:170:0x0491, B:173:0x049e, B:176:0x04a5, B:178:0x04ae, B:181:0x04bb, B:184:0x04c2, B:186:0x04cb, B:189:0x04d8, B:192:0x04df, B:194:0x04e8, B:197:0x04f5, B:204:0x0514, B:205:0x051d, B:206:0x052d, B:208:0x0533, B:210:0x0542, B:212:0x0556, B:214:0x055f, B:215:0x0577, B:217:0x057d, B:218:0x0587, B:220:0x0592, B:226:0x05af, B:227:0x05b1, B:222:0x059c, B:224:0x05a2), top: B:286:0x013f, outer: #7, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0397 A[Catch: all -> 0x06cb, TryCatch #8 {all -> 0x06cb, blocks: (B:40:0x013f, B:41:0x0159, B:43:0x015f, B:45:0x0165, B:47:0x016d, B:48:0x0192, B:50:0x0198, B:52:0x01a7, B:53:0x01bf, B:55:0x01c5, B:56:0x01e3, B:58:0x01e9, B:60:0x020c, B:62:0x0227, B:63:0x022b, B:65:0x023a, B:66:0x023c, B:67:0x0244, B:69:0x024a, B:71:0x0259, B:74:0x026a, B:76:0x0273, B:78:0x0279, B:85:0x0287, B:87:0x02a4, B:88:0x02af, B:90:0x02ba, B:92:0x02d1, B:94:0x02d7, B:96:0x02e5, B:100:0x02f1, B:101:0x02f9, B:103:0x02ff, B:105:0x030e, B:107:0x031b, B:108:0x031f, B:110:0x032a, B:112:0x0341, B:114:0x0347, B:116:0x0355, B:120:0x0361, B:121:0x0369, B:123:0x036f, B:125:0x037e, B:126:0x0389, B:127:0x0391, B:129:0x0397, B:132:0x03b1, B:134:0x03b7, B:136:0x03bd, B:138:0x03cf, B:140:0x03d5, B:142:0x03e4, B:143:0x03f7, B:145:0x040b, B:147:0x041c, B:117:0x035a, B:97:0x02ea, B:148:0x0427, B:150:0x042d, B:151:0x0435, B:153:0x043b, B:155:0x0448, B:156:0x044c, B:157:0x0452, B:159:0x046a, B:160:0x046c, B:162:0x0470, B:201:0x04fe, B:203:0x050d, B:165:0x0478, B:166:0x047c, B:168:0x0482, B:170:0x0491, B:173:0x049e, B:176:0x04a5, B:178:0x04ae, B:181:0x04bb, B:184:0x04c2, B:186:0x04cb, B:189:0x04d8, B:192:0x04df, B:194:0x04e8, B:197:0x04f5, B:204:0x0514, B:205:0x051d, B:206:0x052d, B:208:0x0533, B:210:0x0542, B:212:0x0556, B:214:0x055f, B:215:0x0577, B:217:0x057d, B:218:0x0587, B:220:0x0592, B:226:0x05af, B:227:0x05b1, B:222:0x059c, B:224:0x05a2), top: B:286:0x013f, outer: #7, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x04a5 A[Catch: all -> 0x06cb, TryCatch #8 {all -> 0x06cb, blocks: (B:40:0x013f, B:41:0x0159, B:43:0x015f, B:45:0x0165, B:47:0x016d, B:48:0x0192, B:50:0x0198, B:52:0x01a7, B:53:0x01bf, B:55:0x01c5, B:56:0x01e3, B:58:0x01e9, B:60:0x020c, B:62:0x0227, B:63:0x022b, B:65:0x023a, B:66:0x023c, B:67:0x0244, B:69:0x024a, B:71:0x0259, B:74:0x026a, B:76:0x0273, B:78:0x0279, B:85:0x0287, B:87:0x02a4, B:88:0x02af, B:90:0x02ba, B:92:0x02d1, B:94:0x02d7, B:96:0x02e5, B:100:0x02f1, B:101:0x02f9, B:103:0x02ff, B:105:0x030e, B:107:0x031b, B:108:0x031f, B:110:0x032a, B:112:0x0341, B:114:0x0347, B:116:0x0355, B:120:0x0361, B:121:0x0369, B:123:0x036f, B:125:0x037e, B:126:0x0389, B:127:0x0391, B:129:0x0397, B:132:0x03b1, B:134:0x03b7, B:136:0x03bd, B:138:0x03cf, B:140:0x03d5, B:142:0x03e4, B:143:0x03f7, B:145:0x040b, B:147:0x041c, B:117:0x035a, B:97:0x02ea, B:148:0x0427, B:150:0x042d, B:151:0x0435, B:153:0x043b, B:155:0x0448, B:156:0x044c, B:157:0x0452, B:159:0x046a, B:160:0x046c, B:162:0x0470, B:201:0x04fe, B:203:0x050d, B:165:0x0478, B:166:0x047c, B:168:0x0482, B:170:0x0491, B:173:0x049e, B:176:0x04a5, B:178:0x04ae, B:181:0x04bb, B:184:0x04c2, B:186:0x04cb, B:189:0x04d8, B:192:0x04df, B:194:0x04e8, B:197:0x04f5, B:204:0x0514, B:205:0x051d, B:206:0x052d, B:208:0x0533, B:210:0x0542, B:212:0x0556, B:214:0x055f, B:215:0x0577, B:217:0x057d, B:218:0x0587, B:220:0x0592, B:226:0x05af, B:227:0x05b1, B:222:0x059c, B:224:0x05a2), top: B:286:0x013f, outer: #7, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x04ae A[Catch: all -> 0x06cb, TryCatch #8 {all -> 0x06cb, blocks: (B:40:0x013f, B:41:0x0159, B:43:0x015f, B:45:0x0165, B:47:0x016d, B:48:0x0192, B:50:0x0198, B:52:0x01a7, B:53:0x01bf, B:55:0x01c5, B:56:0x01e3, B:58:0x01e9, B:60:0x020c, B:62:0x0227, B:63:0x022b, B:65:0x023a, B:66:0x023c, B:67:0x0244, B:69:0x024a, B:71:0x0259, B:74:0x026a, B:76:0x0273, B:78:0x0279, B:85:0x0287, B:87:0x02a4, B:88:0x02af, B:90:0x02ba, B:92:0x02d1, B:94:0x02d7, B:96:0x02e5, B:100:0x02f1, B:101:0x02f9, B:103:0x02ff, B:105:0x030e, B:107:0x031b, B:108:0x031f, B:110:0x032a, B:112:0x0341, B:114:0x0347, B:116:0x0355, B:120:0x0361, B:121:0x0369, B:123:0x036f, B:125:0x037e, B:126:0x0389, B:127:0x0391, B:129:0x0397, B:132:0x03b1, B:134:0x03b7, B:136:0x03bd, B:138:0x03cf, B:140:0x03d5, B:142:0x03e4, B:143:0x03f7, B:145:0x040b, B:147:0x041c, B:117:0x035a, B:97:0x02ea, B:148:0x0427, B:150:0x042d, B:151:0x0435, B:153:0x043b, B:155:0x0448, B:156:0x044c, B:157:0x0452, B:159:0x046a, B:160:0x046c, B:162:0x0470, B:201:0x04fe, B:203:0x050d, B:165:0x0478, B:166:0x047c, B:168:0x0482, B:170:0x0491, B:173:0x049e, B:176:0x04a5, B:178:0x04ae, B:181:0x04bb, B:184:0x04c2, B:186:0x04cb, B:189:0x04d8, B:192:0x04df, B:194:0x04e8, B:197:0x04f5, B:204:0x0514, B:205:0x051d, B:206:0x052d, B:208:0x0533, B:210:0x0542, B:212:0x0556, B:214:0x055f, B:215:0x0577, B:217:0x057d, B:218:0x0587, B:220:0x0592, B:226:0x05af, B:227:0x05b1, B:222:0x059c, B:224:0x05a2), top: B:286:0x013f, outer: #7, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:184:0x04c2 A[Catch: all -> 0x06cb, TryCatch #8 {all -> 0x06cb, blocks: (B:40:0x013f, B:41:0x0159, B:43:0x015f, B:45:0x0165, B:47:0x016d, B:48:0x0192, B:50:0x0198, B:52:0x01a7, B:53:0x01bf, B:55:0x01c5, B:56:0x01e3, B:58:0x01e9, B:60:0x020c, B:62:0x0227, B:63:0x022b, B:65:0x023a, B:66:0x023c, B:67:0x0244, B:69:0x024a, B:71:0x0259, B:74:0x026a, B:76:0x0273, B:78:0x0279, B:85:0x0287, B:87:0x02a4, B:88:0x02af, B:90:0x02ba, B:92:0x02d1, B:94:0x02d7, B:96:0x02e5, B:100:0x02f1, B:101:0x02f9, B:103:0x02ff, B:105:0x030e, B:107:0x031b, B:108:0x031f, B:110:0x032a, B:112:0x0341, B:114:0x0347, B:116:0x0355, B:120:0x0361, B:121:0x0369, B:123:0x036f, B:125:0x037e, B:126:0x0389, B:127:0x0391, B:129:0x0397, B:132:0x03b1, B:134:0x03b7, B:136:0x03bd, B:138:0x03cf, B:140:0x03d5, B:142:0x03e4, B:143:0x03f7, B:145:0x040b, B:147:0x041c, B:117:0x035a, B:97:0x02ea, B:148:0x0427, B:150:0x042d, B:151:0x0435, B:153:0x043b, B:155:0x0448, B:156:0x044c, B:157:0x0452, B:159:0x046a, B:160:0x046c, B:162:0x0470, B:201:0x04fe, B:203:0x050d, B:165:0x0478, B:166:0x047c, B:168:0x0482, B:170:0x0491, B:173:0x049e, B:176:0x04a5, B:178:0x04ae, B:181:0x04bb, B:184:0x04c2, B:186:0x04cb, B:189:0x04d8, B:192:0x04df, B:194:0x04e8, B:197:0x04f5, B:204:0x0514, B:205:0x051d, B:206:0x052d, B:208:0x0533, B:210:0x0542, B:212:0x0556, B:214:0x055f, B:215:0x0577, B:217:0x057d, B:218:0x0587, B:220:0x0592, B:226:0x05af, B:227:0x05b1, B:222:0x059c, B:224:0x05a2), top: B:286:0x013f, outer: #7, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x04cb A[Catch: all -> 0x06cb, TryCatch #8 {all -> 0x06cb, blocks: (B:40:0x013f, B:41:0x0159, B:43:0x015f, B:45:0x0165, B:47:0x016d, B:48:0x0192, B:50:0x0198, B:52:0x01a7, B:53:0x01bf, B:55:0x01c5, B:56:0x01e3, B:58:0x01e9, B:60:0x020c, B:62:0x0227, B:63:0x022b, B:65:0x023a, B:66:0x023c, B:67:0x0244, B:69:0x024a, B:71:0x0259, B:74:0x026a, B:76:0x0273, B:78:0x0279, B:85:0x0287, B:87:0x02a4, B:88:0x02af, B:90:0x02ba, B:92:0x02d1, B:94:0x02d7, B:96:0x02e5, B:100:0x02f1, B:101:0x02f9, B:103:0x02ff, B:105:0x030e, B:107:0x031b, B:108:0x031f, B:110:0x032a, B:112:0x0341, B:114:0x0347, B:116:0x0355, B:120:0x0361, B:121:0x0369, B:123:0x036f, B:125:0x037e, B:126:0x0389, B:127:0x0391, B:129:0x0397, B:132:0x03b1, B:134:0x03b7, B:136:0x03bd, B:138:0x03cf, B:140:0x03d5, B:142:0x03e4, B:143:0x03f7, B:145:0x040b, B:147:0x041c, B:117:0x035a, B:97:0x02ea, B:148:0x0427, B:150:0x042d, B:151:0x0435, B:153:0x043b, B:155:0x0448, B:156:0x044c, B:157:0x0452, B:159:0x046a, B:160:0x046c, B:162:0x0470, B:201:0x04fe, B:203:0x050d, B:165:0x0478, B:166:0x047c, B:168:0x0482, B:170:0x0491, B:173:0x049e, B:176:0x04a5, B:178:0x04ae, B:181:0x04bb, B:184:0x04c2, B:186:0x04cb, B:189:0x04d8, B:192:0x04df, B:194:0x04e8, B:197:0x04f5, B:204:0x0514, B:205:0x051d, B:206:0x052d, B:208:0x0533, B:210:0x0542, B:212:0x0556, B:214:0x055f, B:215:0x0577, B:217:0x057d, B:218:0x0587, B:220:0x0592, B:226:0x05af, B:227:0x05b1, B:222:0x059c, B:224:0x05a2), top: B:286:0x013f, outer: #7, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:192:0x04df A[Catch: all -> 0x06cb, TryCatch #8 {all -> 0x06cb, blocks: (B:40:0x013f, B:41:0x0159, B:43:0x015f, B:45:0x0165, B:47:0x016d, B:48:0x0192, B:50:0x0198, B:52:0x01a7, B:53:0x01bf, B:55:0x01c5, B:56:0x01e3, B:58:0x01e9, B:60:0x020c, B:62:0x0227, B:63:0x022b, B:65:0x023a, B:66:0x023c, B:67:0x0244, B:69:0x024a, B:71:0x0259, B:74:0x026a, B:76:0x0273, B:78:0x0279, B:85:0x0287, B:87:0x02a4, B:88:0x02af, B:90:0x02ba, B:92:0x02d1, B:94:0x02d7, B:96:0x02e5, B:100:0x02f1, B:101:0x02f9, B:103:0x02ff, B:105:0x030e, B:107:0x031b, B:108:0x031f, B:110:0x032a, B:112:0x0341, B:114:0x0347, B:116:0x0355, B:120:0x0361, B:121:0x0369, B:123:0x036f, B:125:0x037e, B:126:0x0389, B:127:0x0391, B:129:0x0397, B:132:0x03b1, B:134:0x03b7, B:136:0x03bd, B:138:0x03cf, B:140:0x03d5, B:142:0x03e4, B:143:0x03f7, B:145:0x040b, B:147:0x041c, B:117:0x035a, B:97:0x02ea, B:148:0x0427, B:150:0x042d, B:151:0x0435, B:153:0x043b, B:155:0x0448, B:156:0x044c, B:157:0x0452, B:159:0x046a, B:160:0x046c, B:162:0x0470, B:201:0x04fe, B:203:0x050d, B:165:0x0478, B:166:0x047c, B:168:0x0482, B:170:0x0491, B:173:0x049e, B:176:0x04a5, B:178:0x04ae, B:181:0x04bb, B:184:0x04c2, B:186:0x04cb, B:189:0x04d8, B:192:0x04df, B:194:0x04e8, B:197:0x04f5, B:204:0x0514, B:205:0x051d, B:206:0x052d, B:208:0x0533, B:210:0x0542, B:212:0x0556, B:214:0x055f, B:215:0x0577, B:217:0x057d, B:218:0x0587, B:220:0x0592, B:226:0x05af, B:227:0x05b1, B:222:0x059c, B:224:0x05a2), top: B:286:0x013f, outer: #7, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:234:0x05de A[Catch: all -> 0x06c7, TryCatch #6 {all -> 0x06c7, blocks: (B:231:0x05c2, B:232:0x05d8, B:234:0x05de, B:236:0x05fb), top: B:283:0x05c2, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:240:0x0612 A[Catch: all -> 0x06c5, TryCatch #5 {all -> 0x06c5, blocks: (B:238:0x0602, B:240:0x0612, B:241:0x061a, B:243:0x0620, B:245:0x063d), top: B:281:0x0602, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x0620 A[Catch: all -> 0x06c5, TryCatch #5 {all -> 0x06c5, blocks: (B:238:0x0602, B:240:0x0612, B:241:0x061a, B:243:0x0620, B:245:0x063d), top: B:281:0x0602, outer: #7 }] */
    /* JADX WARN: Code duplicated, block: B:246:0x0641  */
    /* JADX WARN: Code duplicated, block: B:250:0x0664 A[Catch: Exception -> 0x06d9, LOOP:19: B:248:0x065e->B:250:0x0664, LOOP_END, TryCatch #7 {Exception -> 0x06d9, blocks: (B:39:0x013c, B:230:0x05bd, B:237:0x05ff, B:247:0x0643, B:248:0x065e, B:250:0x0664, B:260:0x06d3, B:261:0x06d5, B:262:0x06d8, B:255:0x06c8, B:257:0x06cc, B:259:0x06d0, B:238:0x0602, B:240:0x0612, B:241:0x061a, B:243:0x0620, B:245:0x063d, B:231:0x05c2, B:232:0x05d8, B:234:0x05de, B:236:0x05fb, B:40:0x013f, B:41:0x0159, B:43:0x015f, B:45:0x0165, B:47:0x016d, B:48:0x0192, B:50:0x0198, B:52:0x01a7, B:53:0x01bf, B:55:0x01c5, B:56:0x01e3, B:58:0x01e9, B:60:0x020c, B:62:0x0227, B:63:0x022b, B:65:0x023a, B:66:0x023c, B:67:0x0244, B:69:0x024a, B:71:0x0259, B:74:0x026a, B:76:0x0273, B:78:0x0279, B:85:0x0287, B:87:0x02a4, B:88:0x02af, B:90:0x02ba, B:92:0x02d1, B:94:0x02d7, B:96:0x02e5, B:100:0x02f1, B:101:0x02f9, B:103:0x02ff, B:105:0x030e, B:107:0x031b, B:108:0x031f, B:110:0x032a, B:112:0x0341, B:114:0x0347, B:116:0x0355, B:120:0x0361, B:121:0x0369, B:123:0x036f, B:125:0x037e, B:126:0x0389, B:127:0x0391, B:129:0x0397, B:132:0x03b1, B:134:0x03b7, B:136:0x03bd, B:138:0x03cf, B:140:0x03d5, B:142:0x03e4, B:143:0x03f7, B:145:0x040b, B:147:0x041c, B:117:0x035a, B:97:0x02ea, B:148:0x0427, B:150:0x042d, B:151:0x0435, B:153:0x043b, B:155:0x0448, B:156:0x044c, B:157:0x0452, B:159:0x046a, B:160:0x046c, B:162:0x0470, B:201:0x04fe, B:203:0x050d, B:165:0x0478, B:166:0x047c, B:168:0x0482, B:170:0x0491, B:173:0x049e, B:176:0x04a5, B:178:0x04ae, B:181:0x04bb, B:184:0x04c2, B:186:0x04cb, B:189:0x04d8, B:192:0x04df, B:194:0x04e8, B:197:0x04f5, B:204:0x0514, B:205:0x051d, B:206:0x052d, B:208:0x0533, B:210:0x0542, B:212:0x0556, B:214:0x055f, B:215:0x0577, B:217:0x057d, B:218:0x0587, B:220:0x0592, B:226:0x05af, B:227:0x05b1, B:222:0x059c, B:224:0x05a2, B:9:0x0054, B:11:0x0067, B:12:0x006f, B:14:0x0075, B:15:0x0093, B:17:0x0099, B:19:0x00b8, B:20:0x00bc, B:22:0x00cc, B:23:0x00d4, B:25:0x00da, B:27:0x00f9, B:29:0x00ff, B:32:0x0107, B:35:0x010f, B:36:0x0134), top: B:285:0x0054, inners: #5, #6, #8, #9 }] */
    /* JADX WARN: Code duplicated, block: B:271:0x0347 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x032a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x05bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x037e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x0369 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x03af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x0391 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x0352 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x04e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:372:0x04c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x04de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:0x04fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x047c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:377:0x047c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:388:0x05fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x013a  */
    /* JADX WARN: Code duplicated, block: B:390:0x05d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:0x063d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:0x061a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x015f A[Catch: all -> 0x06cb, TryCatch #8 {all -> 0x06cb, blocks: (B:40:0x013f, B:41:0x0159, B:43:0x015f, B:45:0x0165, B:47:0x016d, B:48:0x0192, B:50:0x0198, B:52:0x01a7, B:53:0x01bf, B:55:0x01c5, B:56:0x01e3, B:58:0x01e9, B:60:0x020c, B:62:0x0227, B:63:0x022b, B:65:0x023a, B:66:0x023c, B:67:0x0244, B:69:0x024a, B:71:0x0259, B:74:0x026a, B:76:0x0273, B:78:0x0279, B:85:0x0287, B:87:0x02a4, B:88:0x02af, B:90:0x02ba, B:92:0x02d1, B:94:0x02d7, B:96:0x02e5, B:100:0x02f1, B:101:0x02f9, B:103:0x02ff, B:105:0x030e, B:107:0x031b, B:108:0x031f, B:110:0x032a, B:112:0x0341, B:114:0x0347, B:116:0x0355, B:120:0x0361, B:121:0x0369, B:123:0x036f, B:125:0x037e, B:126:0x0389, B:127:0x0391, B:129:0x0397, B:132:0x03b1, B:134:0x03b7, B:136:0x03bd, B:138:0x03cf, B:140:0x03d5, B:142:0x03e4, B:143:0x03f7, B:145:0x040b, B:147:0x041c, B:117:0x035a, B:97:0x02ea, B:148:0x0427, B:150:0x042d, B:151:0x0435, B:153:0x043b, B:155:0x0448, B:156:0x044c, B:157:0x0452, B:159:0x046a, B:160:0x046c, B:162:0x0470, B:201:0x04fe, B:203:0x050d, B:165:0x0478, B:166:0x047c, B:168:0x0482, B:170:0x0491, B:173:0x049e, B:176:0x04a5, B:178:0x04ae, B:181:0x04bb, B:184:0x04c2, B:186:0x04cb, B:189:0x04d8, B:192:0x04df, B:194:0x04e8, B:197:0x04f5, B:204:0x0514, B:205:0x051d, B:206:0x052d, B:208:0x0533, B:210:0x0542, B:212:0x0556, B:214:0x055f, B:215:0x0577, B:217:0x057d, B:218:0x0587, B:220:0x0592, B:226:0x05af, B:227:0x05b1, B:222:0x059c, B:224:0x05a2), top: B:286:0x013f, outer: #7, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x02f0  */
    /* JADX WARN: Instruction removed from duplicated block: B:178:0x04ae, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:186:0x04cb, please report this as an issue */
    public final C4855Mcm A05(InterfaceC6707NSb interfaceC6707NSb, Object obj, C4818McA c4818McA) throws Exception {
        Integer num;
        ArrayList arrayListA0z;
        ImmutableList immutableListA09;
        Iterator itA14;
        C4740Mas c4740Mas;
        ArrayList arrayListA0z2;
        Iterator it;
        ImmutableList immutableListA010;
        ArrayList arrayListA0z3;
        1D6 r2;
        Iterator it2;
        C5307Mm5 c5307Mm5A00;
        C5307Mm5 c5307Mm5A01;
        CFf cFf;
        Object obj2;
        C1888LJp c1888LJp;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        boolean z;
        String strOptString;
        List<C1944LLt> listOf;
        JSONArray jSONArrayOptJSONArray;
        List<C1945LLu> listOf2;
        Constructor constructor;
        ImmutableList.Builder builderA0q;
        int length;
        int i;
        JSONObject jSONObjectOptJSONObject;
        ArrayList<C1946LLv> arrayListA0z4;
        String strA0F;
        Uri uriA04;
        String host;
        N6F n6fA00;
        ArrayList arrayListA0z5;
        Set<C4671MYt> setA08 = interfaceC6707NSb != null ? 1DJ.A08(interfaceC6707NSb, 405) : QJZ.A00;
        if (!(obj instanceof LM5)) {
            MGN mgn = c4818McA.A02;
            String str = c4818McA.A01;
            Boolean boolValueOf = Boolean.valueOf(c4818McA.A03);
            Set set = setA08;
            A02(boolValueOf, "", null, str, set, mgn);
            A01(boolValueOf, null, "", null, "unsupported graphql model", str, 4NS.A0N(), set, mgn);
            return null;
        }
        boolean z2 = c4818McA.A04;
        L76 l76 = (L76) obj;
        long j = c4818McA.A00;
        MGN mgn2 = c4818McA.A02;
        String str2 = c4818McA.A01;
        boolean z3 = c4818McA.A03;
        String strA0F2 = l76.A0F("response_id");
        String strA0E = l76.A0E("chunk_id");
        Boolean boolValueOf2 = Boolean.valueOf(z3);
        A02(boolValueOf2, strA0F2, strA0E, str2, setA08, mgn2);
        try {
            try {
                Integer num2 = 0Rv.A00;
                A04(num2, setA08);
                ImmutableList immutableListA011 = l76.A09(ANQ.A00(923), CFg.class);
                if (immutableListA011 == null) {
                    arrayListA0z = null;
                    A03(num2, setA08);
                    Integer num3 = 0Rv.A01;
                    A04(num3, setA08);
                    immutableListA09 = l76.A09(ANQ.A00(777), CFf.class);
                    itA14 = AbstractC1601L6u.A14(413);
                    while (true) {
                        if (itA14.hasNext()) {
                            c4740Mas = null;
                            break;
                        }
                        itA14.next();
                        InterfaceC6704NRy interfaceC6704NRy = null;
                        if (immutableListA09 == null) {
                        }
                    }
                    A03(num3, setA08);
                    Integer num4 = 0Rv.A0C;
                    A04(num4, setA08);
                    ImmutableList immutableListA0A = l76.A0A("sections", CFh.class);
                    arrayListA0z2 = 001.A0z();
                    it = immutableListA0A.iterator();
                    while (it.hasNext()) {
                        c5307Mm5A01 = A00(new CFi(((CFh) it.next()).A00), strA0F2, arrayListA0z, c4740Mas, j, z2);
                        if (c5307Mm5A01 != null) {
                            arrayListA0z2.add(c5307Mm5A01);
                        }
                    }
                    A03(num4, setA08);
                    Integer num5 = 0Rv.A0N;
                    A04(num5, setA08);
                    immutableListA010 = l76.A09("footer_sections", LM4.class);
                    if (immutableListA010 != null) {
                        arrayListA0z3 = 001.A0z();
                        it2 = immutableListA010.iterator();
                        while (it2.hasNext()) {
                            c5307Mm5A00 = A00(new CFi(((LM4) it2.next()).A00), strA0F2, arrayListA0z, c4740Mas, j, z2);
                            if (c5307Mm5A00 != null) {
                                arrayListA0z3.add(c5307Mm5A00);
                            }
                        }
                    } else {
                        arrayListA0z3 = null;
                    }
                    A03(num5, setA08);
                    C4855Mcm c4855Mcm = new C4855Mcm(null, strA0F2, strA0E, arrayListA0z2, arrayListA0z3, arrayListA0z, c4740Mas);
                    r2 = AbstractC4553MUe.A00(c4855Mcm);
                    for (C4671MYt c4671MYt : setA08) {
                        02y r8 = 02y.A00("response_id", strA0F2);
                        02y r9 = 02y.A00("chunk_id", strA0E);
                        String str3 = mgn2.surface.stringValue;
                        Locale locale = Locale.ROOT;
                        4NS.A0B(AbstractC4554MUf.A00(r8, r9, 02y.A00("surface", str3.toLowerCase(locale)), AbstractC1603L6w.A0t(locale, mgn2), 02y.A00("thread_type", str2), ANS.A10("is_forwarded", z3), 02y.A00("is_optimistic", (Object) null)), r2);
                        C4671MYt.A00("parsed_response", c4671MYt, 665795641, (short) 2);
                    }
                    return c4855Mcm;
                }
                arrayListA0z = 001.A0z();
                Iterator it3 = immutableListA011.iterator();
                while (it3.hasNext()) {
                    JSONObject jSONObject4 = ((CFg) it3.next()).A00;
                    ImmutableList immutableListA0A2 = new C1903LKe(jSONObject4).A0A("sections", C1902LKd.class);
                    ArrayList arrayListA0z6 = 001.A0z();
                    Iterator it4 = immutableListA0A2.iterator();
                    while (it4.hasNext()) {
                        C5307Mm5 c5307Mm5A02 = A00(new CFi(((C1902LKd) it4.next()).A00), strA0F2, null, null, 0L, z2);
                        if (c5307Mm5A02 != null) {
                            arrayListA0z6.add(c5307Mm5A02);
                        }
                    }
                    ImmutableList immutableListA012 = new C1903LKe(jSONObject4).A09("footer_sections", C1901LKc.class);
                    if (immutableListA012 != null) {
                        arrayListA0z5 = 001.A0z();
                        Iterator it5 = immutableListA012.iterator();
                        while (it5.hasNext()) {
                            C5307Mm5 c5307Mm5A03 = A00(new CFi(((C1901LKc) it5.next()).A00), strA0F2, null, null, 0L, z2);
                            if (c5307Mm5A03 != null) {
                                arrayListA0z5.add(c5307Mm5A03);
                            }
                        }
                    } else {
                        arrayListA0z5 = null;
                    }
                    if (!arrayListA0z6.isEmpty() || (arrayListA0z5 != null && !arrayListA0z5.isEmpty())) {
                        arrayListA0z.add(new C4855Mcm(null, new C1903LKe(jSONObject4).A0F("response_id"), null, arrayListA0z6, arrayListA0z5, null, null));
                    }
                }
                if (arrayListA0z.isEmpty()) {
                    arrayListA0z = null;
                }
                A03(num2, setA08);
                try {
                    Integer num6 = 0Rv.A01;
                    A04(num6, setA08);
                    immutableListA09 = l76.A09(ANQ.A00(777), CFf.class);
                    itA14 = AbstractC1601L6u.A14(413);
                    while (true) {
                        if (itA14.hasNext()) {
                            c4740Mas = null;
                            break;
                        }
                        itA14.next();
                        InterfaceC6704NRy interfaceC6704NRy2 = null;
                        if (immutableListA09 == null && (cFf = (CFf) QJb.A0y(immutableListA09)) != null) {
                            C1858LIl c1858LIl = new C1858LIl(cFf.A00);
                            String strA0E2 = c1858LIl.A0E("title");
                            ImmutableList<C1857LIk> immutableListA0A3 = c1858LIl.A0A("content", C1857LIk.class);
                            ArrayList arrayListA0z7 = 001.A0z();
                            for (C1857LIk c1857LIk : immutableListA0A3) {
                                if (4HW.A01(c1857LIk) == -1927287049) {
                                    ImmutableList immutableListA0A4 = new C1856LIj(c1857LIk.A00).A0A("tabs", C1855LIi.class);
                                    ArrayList arrayListA02 = 39B.A02(immutableListA0A4);
                                    Iterator it6 = immutableListA0A4.iterator();
                                    while (it6.hasNext()) {
                                        C1861LIo c1861LIo = new C1861LIo(((C1855LIi) it6.next()).A00);
                                        ImmutableList<C1859LIm> immutableListA0A5 = c1861LIo.A0A("sections", C1859LIm.class);
                                        ArrayList arrayListA0z8 = 001.A0z();
                                        for (C1859LIm c1859LIm : immutableListA0A5) {
                                            C5086Mgk c5086Mgk = C5086Mgk.A00;
                                            CGd cGdA06 = new CFi(c1859LIm.A00).A06(CGd.class, "view_model");
                                            NQD nqd = new NQD();
                                            nqd.A00 = cGdA06;
                                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            C5307Mm5 c5307Mm5A04 = c5086Mgk.A01(new C5146Mhl(strA0F2, null, arrayListA0z, nqd, null, 0L, false));
                                            if (c5307Mm5A04 != null) {
                                                arrayListA0z8.add(c5307Mm5A04);
                                            }
                                        }
                                        QJa<C1860LIn> qJaA09 = c1861LIo.A09("step_entries", C1860LIn.class);
                                        if (qJaA09 == null) {
                                            qJaA09 = QJa.A00;
                                        }
                                        ArrayList arrayListA0z9 = 001.A0z();
                                        for (C1860LIn c1860LIn : qJaA09) {
                                            if (4HW.A01(c1860LIn) == 1055254077) {
                                                JSONObject jSONObject5 = c1860LIn.A00;
                                                String strA16 = 4HW.A16(jSONObject5, "header");
                                                if (QJX.A19(strA16)) {
                                                    strA16 = null;
                                                }
                                                if (jSONObject5.isNull("body") || (strOptString = jSONObject5.optString("body")) == null || QJX.A19(strOptString)) {
                                                    strOptString = null;
                                                }
                                                if (strA16 == null) {
                                                    if (strOptString != null) {
                                                        strA16 = strOptString;
                                                        strOptString = null;
                                                    }
                                                }
                                                List list = QJa.A00;
                                                N6B n6b = new N6B(C5238MkJ.A00(strA16, list), null, null, null, null, null, null, false);
                                                N6B n6b2 = strOptString != null ? new N6B(C5238MkJ.A00(strOptString, list), null, null, null, null, null, null, false) : null;
                                                JSONArray jSONArrayOptJSONArray2 = jSONObject5.optJSONArray("artifacts");
                                                if (jSONArrayOptJSONArray2 != null) {
                                                    try {
                                                        Constructor constructor2 = C1944LLt.class.getConstructor(JSONObject.class);
                                                        ImmutableList.Builder builderA0q2 = 7Br.A0q();
                                                        int length2 = jSONArrayOptJSONArray2.length();
                                                        for (int i2 = 0; i2 < length2; i2++) {
                                                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                                                            if (jSONObjectOptJSONObject2 != null) {
                                                                try {
                                                                    builderA0q2.add(constructor2.newInstance(jSONObjectOptJSONObject2));
                                                                } catch (InstantiationException | InvocationTargetException unused) {
                                                                }
                                                            }
                                                        }
                                                        listOf = builderA0q2.build();
                                                    } catch (IllegalAccessException | NoSuchMethodException unused2) {
                                                        listOf = ImmutableList.of();
                                                    }
                                                    if (listOf == null) {
                                                        listOf = list;
                                                    }
                                                    ArrayList arrayListA0z10 = 001.A0z();
                                                    for (C1944LLt c1944LLt : listOf) {
                                                        if (4HW.A01(c1944LLt) != 1506934596 && (n6fA00 = MT1.A00(new LK9(c1944LLt.A00))) != null) {
                                                            arrayListA0z10.add(n6fA00);
                                                        }
                                                    }
                                                    jSONArrayOptJSONArray = jSONObject5.optJSONArray("sources");
                                                    if (jSONArrayOptJSONArray != null) {
                                                        try {
                                                            constructor = C1945LLu.class.getConstructor(JSONObject.class);
                                                            builderA0q = 7Br.A0q();
                                                            length = jSONArrayOptJSONArray.length();
                                                            for (i = 0; i < length; i++) {
                                                                jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                                                if (jSONObjectOptJSONObject != null) {
                                                                    try {
                                                                        builderA0q.add(constructor.newInstance(jSONObjectOptJSONObject));
                                                                    } catch (InstantiationException | InvocationTargetException unused3) {
                                                                    }
                                                                }
                                                            }
                                                            listOf2 = builderA0q.build();
                                                        } catch (IllegalAccessException | NoSuchMethodException unused4) {
                                                            listOf2 = ImmutableList.of();
                                                        }
                                                        if (listOf2 == null) {
                                                            listOf2 = list;
                                                        }
                                                    } else {
                                                        listOf2 = list;
                                                    }
                                                    arrayListA0z4 = 001.A0z();
                                                    for (C1945LLu c1945LLu : listOf2) {
                                                        if (4HW.A01(c1945LLu) == 1989479237) {
                                                            arrayListA0z4.add(new C1946LLv(c1945LLu.A00));
                                                        }
                                                    }
                                                    ArrayList arrayListA0z11 = 001.A0z();
                                                    for (C1946LLv c1946LLv : arrayListA0z4) {
                                                        csz.A0q(c1946LLv, 0);
                                                        strA0F = c1946LLv.A0F("url");
                                                        if (!QJX.A19(strA0F)) {
                                                            uriA04 = null;
                                                            try {
                                                                uriA04 = 09E.A04(strA0F);
                                                            } catch (SecurityException | UnsupportedOperationException unused5) {
                                                            }
                                                            if (uriA04 == null && (host = uriA04.getHost()) != null) {
                                                                Locale locale2 = Locale.US;
                                                                csz.A0b(locale2);
                                                                String strA0e = QJX.A0e("www.", host.toLowerCase(locale2));
                                                                if (strA0e != null && !QJX.A19(strA0e)) {
                                                                    String strA0E3 = c1946LLv.A0E("title");
                                                                    String strA0E4 = c1946LLv.A0E("favicon_url");
                                                                    arrayListA0z11.add(new C4831McN(uriA04, 0Rv.A0N, null, strA0e, strA0E3, null, null, strA0E4 != null ? new C5152Mhr(strA0E4, null, null, null, null, 0.0f, 0.0f, 0L) : null, null, null));
                                                                }
                                                            }
                                                        }
                                                    }
                                                    N5Z n5z = new N5Z();
                                                    n5z.A00 = n6b;
                                                    n5z.A01 = n6b2;
                                                    n5z.A02 = arrayListA0z10;
                                                    n5z.A03 = arrayListA0z11;
                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    arrayListA0z9.add(C5307Mm5.A02(n5z));
                                                } else {
                                                    listOf = list;
                                                    ArrayList arrayListA0z12 = 001.A0z();
                                                    while (r13.hasNext()) {
                                                        if (4HW.A01(c1944LLt) != 1506934596) {
                                                        }
                                                    }
                                                    jSONArrayOptJSONArray = jSONObject5.optJSONArray("sources");
                                                    if (jSONArrayOptJSONArray != null) {
                                                        constructor = C1945LLu.class.getConstructor(JSONObject.class);
                                                        builderA0q = 7Br.A0q();
                                                        length = jSONArrayOptJSONArray.length();
                                                        while (i < length) {
                                                            jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                                            if (jSONObjectOptJSONObject != null) {
                                                                builderA0q.add(constructor.newInstance(jSONObjectOptJSONObject));
                                                            }
                                                        }
                                                        listOf2 = builderA0q.build();
                                                        if (listOf2 == null) {
                                                            listOf2 = list;
                                                        }
                                                    } else {
                                                        listOf2 = list;
                                                    }
                                                    arrayListA0z4 = 001.A0z();
                                                    while (r12.hasNext()) {
                                                        if (4HW.A01(c1945LLu) == 1989479237) {
                                                            arrayListA0z4.add(new C1946LLv(c1945LLu.A00));
                                                        }
                                                    }
                                                    ArrayList arrayListA0z13 = 001.A0z();
                                                    while (r12.hasNext()) {
                                                        csz.A0q(c1946LLv, 0);
                                                        strA0F = c1946LLv.A0F("url");
                                                        if (!QJX.A19(strA0F)) {
                                                            uriA04 = null;
                                                            uriA04 = 09E.A04(strA0F);
                                                            if (uriA04 == null) {
                                                            }
                                                        }
                                                    }
                                                    N5Z n5z2 = new N5Z();
                                                    n5z2.A00 = n6b;
                                                    n5z2.A01 = n6b2;
                                                    n5z2.A02 = arrayListA0z12;
                                                    n5z2.A03 = arrayListA0z13;
                                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    arrayListA0z9.add(C5307Mm5.A02(n5z2));
                                                }
                                            }
                                        }
                                        if (!arrayListA0z9.isEmpty()) {
                                            ArrayList arrayListA0z14 = 001.A0z();
                                            for (Object obj3 : arrayListA0z8) {
                                                if (((C5307Mm5) obj3).A00 instanceof N6C) {
                                                    arrayListA0z14.add(obj3);
                                                }
                                            }
                                            arrayListA0z8 = QJb.A1D(arrayListA0z14, arrayListA0z9);
                                        }
                                        String strA0E5 = c1861LIo.A0E("id");
                                        String strA0F3 = c1861LIo.A0F("tab_header");
                                        QJa qJaA010 = c1861LIo.A09("step_entries", C1860LIn.class);
                                        if (qJaA010 == null) {
                                            qJaA010 = QJa.A00;
                                        }
                                        if (!(qJaA010 instanceof Collection) || !qJaA010.isEmpty()) {
                                            Iterator it7 = qJaA010.iterator();
                                            while (true) {
                                                if (it7.hasNext()) {
                                                    C1860LIn c1860LIn2 = (C1860LIn) it7.next();
                                                    if (4HW.A01(c1860LIn2) == 1055254077) {
                                                        JSONObject jSONObject6 = c1860LIn2.A00;
                                                        if (!jSONObject6.optBoolean("is_inline_cancellable", jSONObject6.optInt("is_inline_cancellable") == 1)) {
                                                            if (4HW.A01(c1860LIn2) == 1996820997) {
                                                                jSONObject3 = c1860LIn2.A00;
                                                                if (jSONObject3.optBoolean("is_inline_cancellable", jSONObject3.optInt("is_inline_cancellable") == 1)) {
                                                                    if (4HW.A01(c1860LIn2) == 1189460681) {
                                                                        jSONObject2 = c1860LIn2.A00;
                                                                        if (jSONObject2.optBoolean("is_inline_cancellable", jSONObject2.optInt("is_inline_cancellable") == 1)) {
                                                                            if (4HW.A01(c1860LIn2) == 1383079975) {
                                                                                jSONObject = c1860LIn2.A00;
                                                                                if (jSONObject.optBoolean("is_inline_cancellable", jSONObject.optInt("is_inline_cancellable") == 1)) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else if (4HW.A01(c1860LIn2) == 1383079975) {
                                                                        jSONObject = c1860LIn2.A00;
                                                                        if (jSONObject.optBoolean("is_inline_cancellable", jSONObject.optInt("is_inline_cancellable") == 1)) {
                                                                        }
                                                                    }
                                                                }
                                                            } else if (4HW.A01(c1860LIn2) == 1189460681) {
                                                                jSONObject2 = c1860LIn2.A00;
                                                                if (jSONObject2.optBoolean("is_inline_cancellable", jSONObject2.optInt("is_inline_cancellable") == 1)) {
                                                                    if (4HW.A01(c1860LIn2) == 1383079975) {
                                                                        jSONObject = c1860LIn2.A00;
                                                                        if (jSONObject.optBoolean("is_inline_cancellable", jSONObject.optInt("is_inline_cancellable") == 1)) {
                                                                        }
                                                                    }
                                                                }
                                                            } else if (4HW.A01(c1860LIn2) == 1383079975) {
                                                                jSONObject = c1860LIn2.A00;
                                                                if (jSONObject.optBoolean("is_inline_cancellable", jSONObject.optInt("is_inline_cancellable") == 1)) {
                                                                }
                                                            }
                                                        }
                                                    } else if (4HW.A01(c1860LIn2) == 1996820997) {
                                                        jSONObject3 = c1860LIn2.A00;
                                                        if (jSONObject3.optBoolean("is_inline_cancellable", jSONObject3.optInt("is_inline_cancellable") == 1)) {
                                                            if (4HW.A01(c1860LIn2) == 1189460681) {
                                                                jSONObject2 = c1860LIn2.A00;
                                                                if (jSONObject2.optBoolean("is_inline_cancellable", jSONObject2.optInt("is_inline_cancellable") == 1)) {
                                                                    if (4HW.A01(c1860LIn2) == 1383079975) {
                                                                        jSONObject = c1860LIn2.A00;
                                                                        if (jSONObject.optBoolean("is_inline_cancellable", jSONObject.optInt("is_inline_cancellable") == 1)) {
                                                                        }
                                                                    }
                                                                }
                                                            } else if (4HW.A01(c1860LIn2) == 1383079975) {
                                                                jSONObject = c1860LIn2.A00;
                                                                if (jSONObject.optBoolean("is_inline_cancellable", jSONObject.optInt("is_inline_cancellable") == 1)) {
                                                                }
                                                            }
                                                        }
                                                    } else if (4HW.A01(c1860LIn2) == 1189460681) {
                                                        jSONObject2 = c1860LIn2.A00;
                                                        if (jSONObject2.optBoolean("is_inline_cancellable", jSONObject2.optInt("is_inline_cancellable") == 1)) {
                                                            if (4HW.A01(c1860LIn2) == 1383079975) {
                                                                jSONObject = c1860LIn2.A00;
                                                                if (jSONObject.optBoolean("is_inline_cancellable", jSONObject.optInt("is_inline_cancellable") == 1)) {
                                                                }
                                                            }
                                                        }
                                                    } else if (4HW.A01(c1860LIn2) == 1383079975) {
                                                        jSONObject = c1860LIn2.A00;
                                                        if (jSONObject.optBoolean("is_inline_cancellable", jSONObject.optInt("is_inline_cancellable") == 1)) {
                                                        }
                                                    }
                                                    z = true;
                                                }
                                                MPG mpg = new MPG();
                                                mpg.A00 = strA0E5;
                                                mpg.A01 = strA0F3;
                                                mpg.A02 = arrayListA0z8;
                                                mpg.A03 = z;
                                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                arrayListA02.add(mpg);
                                            }
                                        }
                                        z = false;
                                        MPG mpg2 = new MPG();
                                        mpg2.A00 = strA0E5;
                                        mpg2.A01 = strA0F3;
                                        mpg2.A02 = arrayListA0z8;
                                        mpg2.A03 = z;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA02.add(mpg2);
                                    }
                                    arrayListA0z7.add(arrayListA02);
                                }
                            }
                            ArrayList arrayListA0U = Dhq.A0U(arrayListA0z7);
                            Iterator it8 = c1858LIl.A0A("content", C1857LIk.class).iterator();
                            while (true) {
                                if (!it8.hasNext()) {
                                    if (!arrayListA0U.isEmpty()) {
                                        NEU neu = new NEU();
                                        neu.A00 = strA0E2;
                                        neu.A01 = arrayListA0U;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        obj2 = neu;
                                    }
                                    A01(boolValueOf2, e, strA0F2, strA0E, null, str2, 4NS.A0N(), setA08, mgn2);
                                    throw e;
                                }
                                C1857LIk c1857LIk2 = (C1857LIk) it8.next();
                                if (4HW.A01(c1857LIk2) == 1835849274 && (c1888LJp = (C1888LJp) new C1889LJq(c1857LIk2.A00).A05(C1888LJp.class, "viewModel")) != null && 4HW.A01(c1888LJp) == -1971056235) {
                                    ImmutableList immutableListA0A6 = new C1885LJm(c1888LJp.A00).A0A("sources", C1884LJl.class);
                                    ArrayList arrayListA03 = 39B.A02(immutableListA0A6);
                                    Iterator it9 = immutableListA0A6.iterator();
                                    while (it9.hasNext()) {
                                        LMQ.A02((C1884LJl) it9.next(), arrayListA03);
                                    }
                                    MN2 mn2 = new MN2();
                                    mn2.A00 = arrayListA03;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    NET net = new NET();
                                    net.A00 = mn2;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    obj2 = net;
                                }
                                interfaceC6704NRy2 = (InterfaceC6704NRy) obj2;
                                break;
                            }
                            c4740Mas = new C4740Mas();
                            c4740Mas.A00 = interfaceC6704NRy2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            break;
                        }
                    }
                    A03(num6, setA08);
                    try {
                        Integer num7 = 0Rv.A0C;
                        A04(num7, setA08);
                        ImmutableList immutableListA0A7 = l76.A0A("sections", CFh.class);
                        arrayListA0z2 = 001.A0z();
                        it = immutableListA0A7.iterator();
                        while (it.hasNext()) {
                            c5307Mm5A01 = A00(new CFi(((CFh) it.next()).A00), strA0F2, arrayListA0z, c4740Mas, j, z2);
                            if (c5307Mm5A01 != null) {
                                arrayListA0z2.add(c5307Mm5A01);
                            }
                        }
                        A03(num7, setA08);
                        try {
                            Integer num8 = 0Rv.A0N;
                            A04(num8, setA08);
                            immutableListA010 = l76.A09("footer_sections", LM4.class);
                            if (immutableListA010 != null) {
                                arrayListA0z3 = 001.A0z();
                                it2 = immutableListA010.iterator();
                                while (it2.hasNext()) {
                                    c5307Mm5A00 = A00(new CFi(((LM4) it2.next()).A00), strA0F2, arrayListA0z, c4740Mas, j, z2);
                                    if (c5307Mm5A00 != null) {
                                        arrayListA0z3.add(c5307Mm5A00);
                                    }
                                }
                            } else {
                                arrayListA0z3 = null;
                            }
                            A03(num8, setA08);
                            C4855Mcm c4855Mcm2 = new C4855Mcm(null, strA0F2, strA0E, arrayListA0z2, arrayListA0z3, arrayListA0z, c4740Mas);
                            r2 = AbstractC4553MUe.A00(c4855Mcm2);
                            while (r6.hasNext()) {
                                02y r10 = 02y.A00("response_id", strA0F2);
                                02y r11 = 02y.A00("chunk_id", strA0E);
                                String str4 = mgn2.surface.stringValue;
                                Locale locale3 = Locale.ROOT;
                                4NS.A0B(AbstractC4554MUf.A00(r10, r11, 02y.A00("surface", str4.toLowerCase(locale3)), AbstractC1603L6w.A0t(locale3, mgn2), 02y.A00("thread_type", str2), ANS.A10("is_forwarded", z3), 02y.A00("is_optimistic", (Object) null)), r2);
                                C4671MYt.A00("parsed_response", c4671MYt, 665795641, (short) 2);
                            }
                            return c4855Mcm2;
                        } catch (Throwable th) {
                            th = th;
                            num = 0Rv.A0N;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        num = 0Rv.A0C;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    num = 0Rv.A01;
                }
            } catch (Throwable th4) {
                th = th4;
                num = 0Rv.A00;
            }
        } catch (Exception e) {
            A01(boolValueOf2, e, strA0F2, strA0E, null, str2, 4NS.A0N(), setA08, mgn2);
            throw e;
        }
        A03(num, setA08);
        throw th;
    }
}
