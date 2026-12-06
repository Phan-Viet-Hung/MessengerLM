package X;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.profilepic.PicSquare;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.1zg, reason: invalid class name */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/dex/classes16.dex */
public final class C1zg {
    public 1om A00;
    public List A01;
    public final FbUserSession A02;
    public final 19I A03;
    public final 19I A04;

    public C1zg(FbUserSession fbUserSession) {
        csz.A0q(fbUserSession, 0);
        this.A02 = fbUserSession;
        this.A03 = 19H.A00(164134);
        this.A04 = 1DJ.A01(fbUserSession, 81967);
    }

    public static final TextPaint A00(1PS r4, 20V r5, MigColorScheme migColorScheme) {
        float fA00;
        19H.A02(164509);
        boolean zBA3 = 1B2.A09().BA3(36317629274665157L);
        if (zBA3) {
            csz.A0n(r4);
            csz.A0o(migColorScheme);
            fA00 = 2R4.A00(r4, r5, migColorScheme);
        } else {
            fA00 = 2R4.A04(r5).textSizeSp;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setTypeface(zBA3 ? r5.A00(r4, migColorScheme) : 2R4.A05(r5).A00(r4.A0B));
        textPaint.setTextSize(TypedValue.applyDimension(2, fA00, r4.A0B.getResources().getDisplayMetrics()));
        return textPaint;
    }

    public static 20D A01(201 r2, String str, String str2) {
        return new 20D(r2, str, str2, false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:248:0x055a A[Catch: Exception -> 0x0a63, all -> 0x0a65, TryCatch #4 {Exception -> 0x0a63, blocks: (B:37:0x00bd, B:39:0x00cf, B:40:0x00d1, B:42:0x00db, B:47:0x00e9, B:48:0x010c, B:456:0x098f, B:45:0x00e3, B:54:0x0124, B:56:0x0139, B:57:0x014d, B:59:0x0159, B:60:0x015b, B:62:0x0165, B:64:0x0169, B:65:0x017a, B:66:0x018d, B:71:0x01ab, B:67:0x019e, B:77:0x01c2, B:79:0x01c8, B:80:0x01ca, B:82:0x01da, B:84:0x01de, B:86:0x01e4, B:107:0x0223, B:111:0x024b, B:89:0x01ec, B:91:0x01f0, B:94:0x01fb, B:96:0x0203, B:92:0x01f5, B:105:0x021d, B:117:0x0263, B:119:0x026a, B:121:0x0282, B:122:0x0293, B:123:0x0295, B:125:0x02aa, B:127:0x02ae, B:129:0x02b4, B:142:0x02df, B:146:0x0305, B:132:0x02bc, B:134:0x02c4, B:136:0x02ca, B:138:0x02d2, B:139:0x02d4, B:140:0x02d9, B:152:0x0323, B:154:0x033e, B:156:0x0342, B:157:0x0350, B:158:0x0365, B:162:0x0380, B:168:0x0397, B:170:0x03bc, B:172:0x03c0, B:174:0x03c6, B:187:0x03ff, B:175:0x03d5, B:177:0x03dd, B:179:0x03e3, B:181:0x03eb, B:182:0x03ed, B:183:0x03f2, B:193:0x041d, B:195:0x0438, B:197:0x043c, B:199:0x0442, B:201:0x0446, B:202:0x0457, B:203:0x046c, B:216:0x04b2, B:204:0x047d, B:206:0x0485, B:208:0x0496, B:210:0x049e, B:211:0x04a0, B:212:0x04a5, B:222:0x04d0, B:224:0x04e5, B:225:0x04f5, B:227:0x0502, B:228:0x0512, B:241:0x0537, B:242:0x0539, B:244:0x054e, B:246:0x0552, B:248:0x055a, B:250:0x055e, B:251:0x056e, B:253:0x057a, B:267:0x05c4, B:254:0x0580, B:268:0x05c9, B:255:0x0591, B:257:0x0597, B:259:0x05a8, B:261:0x05b0, B:262:0x05b2, B:263:0x05b7, B:235:0x0520, B:237:0x052a, B:238:0x052c, B:239:0x0531, B:240:0x0534, B:274:0x05e6, B:276:0x05f7, B:278:0x060d, B:284:0x0623, B:457:0x0990, B:458:0x09a9, B:460:0x09ad, B:461:0x09bf, B:466:0x09e1, B:464:0x09d0, B:287:0x062d, B:289:0x0647, B:453:0x0985, B:455:0x098b, B:299:0x065f, B:307:0x0685, B:309:0x0690, B:311:0x0699, B:313:0x06ad, B:317:0x06cb, B:318:0x06d1, B:319:0x06d5, B:326:0x06f5, B:328:0x0707, B:329:0x0709, B:331:0x0713, B:336:0x0721, B:340:0x073f, B:334:0x071b, B:346:0x0756, B:348:0x077b, B:350:0x077f, B:352:0x0785, B:353:0x0795, B:355:0x079c, B:357:0x07a4, B:359:0x07aa, B:361:0x07b2, B:362:0x07b4, B:363:0x07b9, B:372:0x07d8, B:374:0x07fd, B:376:0x0801, B:378:0x0807, B:379:0x0812, B:381:0x0819, B:383:0x0821, B:385:0x0827, B:387:0x082f, B:388:0x0831, B:389:0x0836, B:398:0x0855, B:400:0x0867, B:402:0x0873, B:404:0x0877, B:406:0x087d, B:419:0x08a8, B:423:0x08c5, B:409:0x0885, B:411:0x088d, B:413:0x0893, B:415:0x089b, B:416:0x089d, B:417:0x08a2, B:431:0x08df, B:433:0x08f5, B:437:0x091c, B:443:0x0933, B:445:0x094e, B:446:0x0950, B:448:0x095a, B:452:0x0980), top: B:509:0x00bd, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:250:0x055e A[Catch: Exception -> 0x0a63, all -> 0x0a65, TryCatch #4 {Exception -> 0x0a63, blocks: (B:37:0x00bd, B:39:0x00cf, B:40:0x00d1, B:42:0x00db, B:47:0x00e9, B:48:0x010c, B:456:0x098f, B:45:0x00e3, B:54:0x0124, B:56:0x0139, B:57:0x014d, B:59:0x0159, B:60:0x015b, B:62:0x0165, B:64:0x0169, B:65:0x017a, B:66:0x018d, B:71:0x01ab, B:67:0x019e, B:77:0x01c2, B:79:0x01c8, B:80:0x01ca, B:82:0x01da, B:84:0x01de, B:86:0x01e4, B:107:0x0223, B:111:0x024b, B:89:0x01ec, B:91:0x01f0, B:94:0x01fb, B:96:0x0203, B:92:0x01f5, B:105:0x021d, B:117:0x0263, B:119:0x026a, B:121:0x0282, B:122:0x0293, B:123:0x0295, B:125:0x02aa, B:127:0x02ae, B:129:0x02b4, B:142:0x02df, B:146:0x0305, B:132:0x02bc, B:134:0x02c4, B:136:0x02ca, B:138:0x02d2, B:139:0x02d4, B:140:0x02d9, B:152:0x0323, B:154:0x033e, B:156:0x0342, B:157:0x0350, B:158:0x0365, B:162:0x0380, B:168:0x0397, B:170:0x03bc, B:172:0x03c0, B:174:0x03c6, B:187:0x03ff, B:175:0x03d5, B:177:0x03dd, B:179:0x03e3, B:181:0x03eb, B:182:0x03ed, B:183:0x03f2, B:193:0x041d, B:195:0x0438, B:197:0x043c, B:199:0x0442, B:201:0x0446, B:202:0x0457, B:203:0x046c, B:216:0x04b2, B:204:0x047d, B:206:0x0485, B:208:0x0496, B:210:0x049e, B:211:0x04a0, B:212:0x04a5, B:222:0x04d0, B:224:0x04e5, B:225:0x04f5, B:227:0x0502, B:228:0x0512, B:241:0x0537, B:242:0x0539, B:244:0x054e, B:246:0x0552, B:248:0x055a, B:250:0x055e, B:251:0x056e, B:253:0x057a, B:267:0x05c4, B:254:0x0580, B:268:0x05c9, B:255:0x0591, B:257:0x0597, B:259:0x05a8, B:261:0x05b0, B:262:0x05b2, B:263:0x05b7, B:235:0x0520, B:237:0x052a, B:238:0x052c, B:239:0x0531, B:240:0x0534, B:274:0x05e6, B:276:0x05f7, B:278:0x060d, B:284:0x0623, B:457:0x0990, B:458:0x09a9, B:460:0x09ad, B:461:0x09bf, B:466:0x09e1, B:464:0x09d0, B:287:0x062d, B:289:0x0647, B:453:0x0985, B:455:0x098b, B:299:0x065f, B:307:0x0685, B:309:0x0690, B:311:0x0699, B:313:0x06ad, B:317:0x06cb, B:318:0x06d1, B:319:0x06d5, B:326:0x06f5, B:328:0x0707, B:329:0x0709, B:331:0x0713, B:336:0x0721, B:340:0x073f, B:334:0x071b, B:346:0x0756, B:348:0x077b, B:350:0x077f, B:352:0x0785, B:353:0x0795, B:355:0x079c, B:357:0x07a4, B:359:0x07aa, B:361:0x07b2, B:362:0x07b4, B:363:0x07b9, B:372:0x07d8, B:374:0x07fd, B:376:0x0801, B:378:0x0807, B:379:0x0812, B:381:0x0819, B:383:0x0821, B:385:0x0827, B:387:0x082f, B:388:0x0831, B:389:0x0836, B:398:0x0855, B:400:0x0867, B:402:0x0873, B:404:0x0877, B:406:0x087d, B:419:0x08a8, B:423:0x08c5, B:409:0x0885, B:411:0x088d, B:413:0x0893, B:415:0x089b, B:416:0x089d, B:417:0x08a2, B:431:0x08df, B:433:0x08f5, B:437:0x091c, B:443:0x0933, B:445:0x094e, B:446:0x0950, B:448:0x095a, B:452:0x0980), top: B:509:0x00bd, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:253:0x057a A[Catch: Exception -> 0x0a63, all -> 0x0a65, TryCatch #4 {Exception -> 0x0a63, blocks: (B:37:0x00bd, B:39:0x00cf, B:40:0x00d1, B:42:0x00db, B:47:0x00e9, B:48:0x010c, B:456:0x098f, B:45:0x00e3, B:54:0x0124, B:56:0x0139, B:57:0x014d, B:59:0x0159, B:60:0x015b, B:62:0x0165, B:64:0x0169, B:65:0x017a, B:66:0x018d, B:71:0x01ab, B:67:0x019e, B:77:0x01c2, B:79:0x01c8, B:80:0x01ca, B:82:0x01da, B:84:0x01de, B:86:0x01e4, B:107:0x0223, B:111:0x024b, B:89:0x01ec, B:91:0x01f0, B:94:0x01fb, B:96:0x0203, B:92:0x01f5, B:105:0x021d, B:117:0x0263, B:119:0x026a, B:121:0x0282, B:122:0x0293, B:123:0x0295, B:125:0x02aa, B:127:0x02ae, B:129:0x02b4, B:142:0x02df, B:146:0x0305, B:132:0x02bc, B:134:0x02c4, B:136:0x02ca, B:138:0x02d2, B:139:0x02d4, B:140:0x02d9, B:152:0x0323, B:154:0x033e, B:156:0x0342, B:157:0x0350, B:158:0x0365, B:162:0x0380, B:168:0x0397, B:170:0x03bc, B:172:0x03c0, B:174:0x03c6, B:187:0x03ff, B:175:0x03d5, B:177:0x03dd, B:179:0x03e3, B:181:0x03eb, B:182:0x03ed, B:183:0x03f2, B:193:0x041d, B:195:0x0438, B:197:0x043c, B:199:0x0442, B:201:0x0446, B:202:0x0457, B:203:0x046c, B:216:0x04b2, B:204:0x047d, B:206:0x0485, B:208:0x0496, B:210:0x049e, B:211:0x04a0, B:212:0x04a5, B:222:0x04d0, B:224:0x04e5, B:225:0x04f5, B:227:0x0502, B:228:0x0512, B:241:0x0537, B:242:0x0539, B:244:0x054e, B:246:0x0552, B:248:0x055a, B:250:0x055e, B:251:0x056e, B:253:0x057a, B:267:0x05c4, B:254:0x0580, B:268:0x05c9, B:255:0x0591, B:257:0x0597, B:259:0x05a8, B:261:0x05b0, B:262:0x05b2, B:263:0x05b7, B:235:0x0520, B:237:0x052a, B:238:0x052c, B:239:0x0531, B:240:0x0534, B:274:0x05e6, B:276:0x05f7, B:278:0x060d, B:284:0x0623, B:457:0x0990, B:458:0x09a9, B:460:0x09ad, B:461:0x09bf, B:466:0x09e1, B:464:0x09d0, B:287:0x062d, B:289:0x0647, B:453:0x0985, B:455:0x098b, B:299:0x065f, B:307:0x0685, B:309:0x0690, B:311:0x0699, B:313:0x06ad, B:317:0x06cb, B:318:0x06d1, B:319:0x06d5, B:326:0x06f5, B:328:0x0707, B:329:0x0709, B:331:0x0713, B:336:0x0721, B:340:0x073f, B:334:0x071b, B:346:0x0756, B:348:0x077b, B:350:0x077f, B:352:0x0785, B:353:0x0795, B:355:0x079c, B:357:0x07a4, B:359:0x07aa, B:361:0x07b2, B:362:0x07b4, B:363:0x07b9, B:372:0x07d8, B:374:0x07fd, B:376:0x0801, B:378:0x0807, B:379:0x0812, B:381:0x0819, B:383:0x0821, B:385:0x0827, B:387:0x082f, B:388:0x0831, B:389:0x0836, B:398:0x0855, B:400:0x0867, B:402:0x0873, B:404:0x0877, B:406:0x087d, B:419:0x08a8, B:423:0x08c5, B:409:0x0885, B:411:0x088d, B:413:0x0893, B:415:0x089b, B:416:0x089d, B:417:0x08a2, B:431:0x08df, B:433:0x08f5, B:437:0x091c, B:443:0x0933, B:445:0x094e, B:446:0x0950, B:448:0x095a, B:452:0x0980), top: B:509:0x00bd, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:254:0x0580 A[Catch: Exception -> 0x0a63, all -> 0x0a65, TryCatch #4 {Exception -> 0x0a63, blocks: (B:37:0x00bd, B:39:0x00cf, B:40:0x00d1, B:42:0x00db, B:47:0x00e9, B:48:0x010c, B:456:0x098f, B:45:0x00e3, B:54:0x0124, B:56:0x0139, B:57:0x014d, B:59:0x0159, B:60:0x015b, B:62:0x0165, B:64:0x0169, B:65:0x017a, B:66:0x018d, B:71:0x01ab, B:67:0x019e, B:77:0x01c2, B:79:0x01c8, B:80:0x01ca, B:82:0x01da, B:84:0x01de, B:86:0x01e4, B:107:0x0223, B:111:0x024b, B:89:0x01ec, B:91:0x01f0, B:94:0x01fb, B:96:0x0203, B:92:0x01f5, B:105:0x021d, B:117:0x0263, B:119:0x026a, B:121:0x0282, B:122:0x0293, B:123:0x0295, B:125:0x02aa, B:127:0x02ae, B:129:0x02b4, B:142:0x02df, B:146:0x0305, B:132:0x02bc, B:134:0x02c4, B:136:0x02ca, B:138:0x02d2, B:139:0x02d4, B:140:0x02d9, B:152:0x0323, B:154:0x033e, B:156:0x0342, B:157:0x0350, B:158:0x0365, B:162:0x0380, B:168:0x0397, B:170:0x03bc, B:172:0x03c0, B:174:0x03c6, B:187:0x03ff, B:175:0x03d5, B:177:0x03dd, B:179:0x03e3, B:181:0x03eb, B:182:0x03ed, B:183:0x03f2, B:193:0x041d, B:195:0x0438, B:197:0x043c, B:199:0x0442, B:201:0x0446, B:202:0x0457, B:203:0x046c, B:216:0x04b2, B:204:0x047d, B:206:0x0485, B:208:0x0496, B:210:0x049e, B:211:0x04a0, B:212:0x04a5, B:222:0x04d0, B:224:0x04e5, B:225:0x04f5, B:227:0x0502, B:228:0x0512, B:241:0x0537, B:242:0x0539, B:244:0x054e, B:246:0x0552, B:248:0x055a, B:250:0x055e, B:251:0x056e, B:253:0x057a, B:267:0x05c4, B:254:0x0580, B:268:0x05c9, B:255:0x0591, B:257:0x0597, B:259:0x05a8, B:261:0x05b0, B:262:0x05b2, B:263:0x05b7, B:235:0x0520, B:237:0x052a, B:238:0x052c, B:239:0x0531, B:240:0x0534, B:274:0x05e6, B:276:0x05f7, B:278:0x060d, B:284:0x0623, B:457:0x0990, B:458:0x09a9, B:460:0x09ad, B:461:0x09bf, B:466:0x09e1, B:464:0x09d0, B:287:0x062d, B:289:0x0647, B:453:0x0985, B:455:0x098b, B:299:0x065f, B:307:0x0685, B:309:0x0690, B:311:0x0699, B:313:0x06ad, B:317:0x06cb, B:318:0x06d1, B:319:0x06d5, B:326:0x06f5, B:328:0x0707, B:329:0x0709, B:331:0x0713, B:336:0x0721, B:340:0x073f, B:334:0x071b, B:346:0x0756, B:348:0x077b, B:350:0x077f, B:352:0x0785, B:353:0x0795, B:355:0x079c, B:357:0x07a4, B:359:0x07aa, B:361:0x07b2, B:362:0x07b4, B:363:0x07b9, B:372:0x07d8, B:374:0x07fd, B:376:0x0801, B:378:0x0807, B:379:0x0812, B:381:0x0819, B:383:0x0821, B:385:0x0827, B:387:0x082f, B:388:0x0831, B:389:0x0836, B:398:0x0855, B:400:0x0867, B:402:0x0873, B:404:0x0877, B:406:0x087d, B:419:0x08a8, B:423:0x08c5, B:409:0x0885, B:411:0x088d, B:413:0x0893, B:415:0x089b, B:416:0x089d, B:417:0x08a2, B:431:0x08df, B:433:0x08f5, B:437:0x091c, B:443:0x0933, B:445:0x094e, B:446:0x0950, B:448:0x095a, B:452:0x0980), top: B:509:0x00bd, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:281:0x061e  */
    /* JADX WARN: Code duplicated, block: B:478:0x0a13 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:479:0x0a15 A[Catch: all -> 0x0a8b, TryCatch #3 {all -> 0x0a8b, blocks: (B:3:0x0008, B:5:0x0025, B:7:0x002b, B:9:0x0042, B:11:0x0047, B:12:0x0052, B:14:0x0058, B:16:0x0060, B:501:0x0a7c, B:17:0x0065, B:19:0x0069, B:21:0x0072, B:24:0x0078, B:26:0x0080, B:28:0x0086, B:31:0x0091, B:475:0x0a08, B:476:0x0a0b, B:479:0x0a15, B:485:0x0a29, B:489:0x0a31, B:488:0x0a2f, B:500:0x0a78, B:497:0x0a6e, B:474:0x0a02, B:499:0x0a74, B:490:0x0a4d, B:502:0x0a7d, B:10:0x0045, B:32:0x00a5, B:34:0x00ae, B:36:0x00b4, B:470:0x09ef, B:472:0x09f7, B:473:0x09fd, B:495:0x0a66, B:496:0x0a6d, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:68:0x01a1, B:72:0x01b1, B:74:0x01b9, B:76:0x01bf, B:108:0x0241, B:112:0x0251, B:114:0x025a, B:116:0x0260, B:143:0x02fb, B:147:0x030b, B:149:0x0314, B:151:0x031a, B:159:0x0376, B:163:0x0386, B:165:0x038e, B:167:0x0394, B:184:0x03f5, B:188:0x0405, B:190:0x040e, B:192:0x0414, B:213:0x04a8, B:217:0x04b8, B:219:0x04c1, B:221:0x04c7, B:264:0x05ba, B:269:0x05cf, B:271:0x05d7, B:273:0x05dd, B:467:0x09e6, B:302:0x0673, B:304:0x067c, B:306:0x0682, B:314:0x06c1, B:321:0x06de, B:323:0x06e6, B:325:0x06ec, B:337:0x0735, B:341:0x0745, B:343:0x074d, B:345:0x0753, B:364:0x07bc, B:367:0x07c6, B:369:0x07cf, B:371:0x07d5, B:390:0x0839, B:393:0x0843, B:395:0x084c, B:397:0x0852, B:420:0x08bb, B:426:0x08ce, B:428:0x08d6, B:430:0x08dc, B:434:0x0912, B:438:0x0921, B:440:0x092a, B:442:0x0930, B:449:0x0977, B:37:0x00bd, B:39:0x00cf, B:40:0x00d1, B:42:0x00db, B:47:0x00e9, B:48:0x010c, B:456:0x098f, B:45:0x00e3, B:493:0x0a64, B:54:0x0124, B:56:0x0139, B:57:0x014d, B:59:0x0159, B:60:0x015b, B:62:0x0165, B:64:0x0169, B:65:0x017a, B:66:0x018d, B:71:0x01ab, B:67:0x019e, B:77:0x01c2, B:79:0x01c8, B:80:0x01ca, B:82:0x01da, B:84:0x01de, B:86:0x01e4, B:107:0x0223, B:111:0x024b, B:89:0x01ec, B:91:0x01f0, B:94:0x01fb, B:96:0x0203, B:92:0x01f5, B:105:0x021d, B:117:0x0263, B:119:0x026a, B:121:0x0282, B:122:0x0293, B:123:0x0295, B:125:0x02aa, B:127:0x02ae, B:129:0x02b4, B:142:0x02df, B:146:0x0305, B:132:0x02bc, B:134:0x02c4, B:136:0x02ca, B:138:0x02d2, B:139:0x02d4, B:140:0x02d9, B:152:0x0323, B:154:0x033e, B:156:0x0342, B:157:0x0350, B:158:0x0365, B:162:0x0380, B:168:0x0397, B:170:0x03bc, B:172:0x03c0, B:174:0x03c6, B:187:0x03ff, B:175:0x03d5, B:177:0x03dd, B:179:0x03e3, B:181:0x03eb, B:182:0x03ed, B:183:0x03f2, B:193:0x041d, B:195:0x0438, B:197:0x043c, B:199:0x0442, B:201:0x0446, B:202:0x0457, B:203:0x046c, B:216:0x04b2, B:204:0x047d, B:206:0x0485, B:208:0x0496, B:210:0x049e, B:211:0x04a0, B:212:0x04a5, B:222:0x04d0, B:224:0x04e5, B:225:0x04f5, B:227:0x0502, B:228:0x0512, B:241:0x0537, B:242:0x0539, B:244:0x054e, B:246:0x0552, B:248:0x055a, B:250:0x055e, B:251:0x056e, B:253:0x057a, B:267:0x05c4, B:254:0x0580, B:268:0x05c9, B:255:0x0591, B:257:0x0597, B:259:0x05a8, B:261:0x05b0, B:262:0x05b2, B:263:0x05b7, B:235:0x0520, B:237:0x052a, B:238:0x052c, B:239:0x0531, B:240:0x0534, B:274:0x05e6, B:276:0x05f7, B:278:0x060d, B:284:0x0623, B:457:0x0990, B:458:0x09a9, B:460:0x09ad, B:461:0x09bf, B:466:0x09e1, B:464:0x09d0, B:287:0x062d, B:289:0x0647, B:453:0x0985, B:455:0x098b, B:299:0x065f, B:307:0x0685, B:309:0x0690, B:311:0x0699, B:313:0x06ad, B:317:0x06cb, B:318:0x06d1, B:319:0x06d5, B:326:0x06f5, B:328:0x0707, B:329:0x0709, B:331:0x0713, B:336:0x0721, B:340:0x073f, B:334:0x071b, B:346:0x0756, B:348:0x077b, B:350:0x077f, B:352:0x0785, B:353:0x0795, B:355:0x079c, B:357:0x07a4, B:359:0x07aa, B:361:0x07b2, B:362:0x07b4, B:363:0x07b9, B:372:0x07d8, B:374:0x07fd, B:376:0x0801, B:378:0x0807, B:379:0x0812, B:381:0x0819, B:383:0x0821, B:385:0x0827, B:387:0x082f, B:388:0x0831, B:389:0x0836, B:398:0x0855, B:400:0x0867, B:402:0x0873, B:404:0x0877, B:406:0x087d, B:419:0x08a8, B:423:0x08c5, B:409:0x0885, B:411:0x088d, B:413:0x0893, B:415:0x089b, B:416:0x089d, B:417:0x08a2, B:431:0x08df, B:433:0x08f5, B:437:0x091c, B:443:0x0933, B:445:0x094e, B:446:0x0950, B:448:0x095a, B:452:0x0980), top: B:512:0x0008, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:481:0x0a1e  */
    /* JADX WARN: Code duplicated, block: B:483:0x0a24  */
    /* JADX WARN: Code duplicated, block: B:484:0x0a27  */
    /* JADX WARN: Code duplicated, block: B:487:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:488:0x0a2f A[Catch: all -> 0x0a8b, TryCatch #3 {all -> 0x0a8b, blocks: (B:3:0x0008, B:5:0x0025, B:7:0x002b, B:9:0x0042, B:11:0x0047, B:12:0x0052, B:14:0x0058, B:16:0x0060, B:501:0x0a7c, B:17:0x0065, B:19:0x0069, B:21:0x0072, B:24:0x0078, B:26:0x0080, B:28:0x0086, B:31:0x0091, B:475:0x0a08, B:476:0x0a0b, B:479:0x0a15, B:485:0x0a29, B:489:0x0a31, B:488:0x0a2f, B:500:0x0a78, B:497:0x0a6e, B:474:0x0a02, B:499:0x0a74, B:490:0x0a4d, B:502:0x0a7d, B:10:0x0045, B:32:0x00a5, B:34:0x00ae, B:36:0x00b4, B:470:0x09ef, B:472:0x09f7, B:473:0x09fd, B:495:0x0a66, B:496:0x0a6d, B:49:0x0112, B:51:0x011b, B:53:0x0121, B:68:0x01a1, B:72:0x01b1, B:74:0x01b9, B:76:0x01bf, B:108:0x0241, B:112:0x0251, B:114:0x025a, B:116:0x0260, B:143:0x02fb, B:147:0x030b, B:149:0x0314, B:151:0x031a, B:159:0x0376, B:163:0x0386, B:165:0x038e, B:167:0x0394, B:184:0x03f5, B:188:0x0405, B:190:0x040e, B:192:0x0414, B:213:0x04a8, B:217:0x04b8, B:219:0x04c1, B:221:0x04c7, B:264:0x05ba, B:269:0x05cf, B:271:0x05d7, B:273:0x05dd, B:467:0x09e6, B:302:0x0673, B:304:0x067c, B:306:0x0682, B:314:0x06c1, B:321:0x06de, B:323:0x06e6, B:325:0x06ec, B:337:0x0735, B:341:0x0745, B:343:0x074d, B:345:0x0753, B:364:0x07bc, B:367:0x07c6, B:369:0x07cf, B:371:0x07d5, B:390:0x0839, B:393:0x0843, B:395:0x084c, B:397:0x0852, B:420:0x08bb, B:426:0x08ce, B:428:0x08d6, B:430:0x08dc, B:434:0x0912, B:438:0x0921, B:440:0x092a, B:442:0x0930, B:449:0x0977, B:37:0x00bd, B:39:0x00cf, B:40:0x00d1, B:42:0x00db, B:47:0x00e9, B:48:0x010c, B:456:0x098f, B:45:0x00e3, B:493:0x0a64, B:54:0x0124, B:56:0x0139, B:57:0x014d, B:59:0x0159, B:60:0x015b, B:62:0x0165, B:64:0x0169, B:65:0x017a, B:66:0x018d, B:71:0x01ab, B:67:0x019e, B:77:0x01c2, B:79:0x01c8, B:80:0x01ca, B:82:0x01da, B:84:0x01de, B:86:0x01e4, B:107:0x0223, B:111:0x024b, B:89:0x01ec, B:91:0x01f0, B:94:0x01fb, B:96:0x0203, B:92:0x01f5, B:105:0x021d, B:117:0x0263, B:119:0x026a, B:121:0x0282, B:122:0x0293, B:123:0x0295, B:125:0x02aa, B:127:0x02ae, B:129:0x02b4, B:142:0x02df, B:146:0x0305, B:132:0x02bc, B:134:0x02c4, B:136:0x02ca, B:138:0x02d2, B:139:0x02d4, B:140:0x02d9, B:152:0x0323, B:154:0x033e, B:156:0x0342, B:157:0x0350, B:158:0x0365, B:162:0x0380, B:168:0x0397, B:170:0x03bc, B:172:0x03c0, B:174:0x03c6, B:187:0x03ff, B:175:0x03d5, B:177:0x03dd, B:179:0x03e3, B:181:0x03eb, B:182:0x03ed, B:183:0x03f2, B:193:0x041d, B:195:0x0438, B:197:0x043c, B:199:0x0442, B:201:0x0446, B:202:0x0457, B:203:0x046c, B:216:0x04b2, B:204:0x047d, B:206:0x0485, B:208:0x0496, B:210:0x049e, B:211:0x04a0, B:212:0x04a5, B:222:0x04d0, B:224:0x04e5, B:225:0x04f5, B:227:0x0502, B:228:0x0512, B:241:0x0537, B:242:0x0539, B:244:0x054e, B:246:0x0552, B:248:0x055a, B:250:0x055e, B:251:0x056e, B:253:0x057a, B:267:0x05c4, B:254:0x0580, B:268:0x05c9, B:255:0x0591, B:257:0x0597, B:259:0x05a8, B:261:0x05b0, B:262:0x05b2, B:263:0x05b7, B:235:0x0520, B:237:0x052a, B:238:0x052c, B:239:0x0531, B:240:0x0534, B:274:0x05e6, B:276:0x05f7, B:278:0x060d, B:284:0x0623, B:457:0x0990, B:458:0x09a9, B:460:0x09ad, B:461:0x09bf, B:466:0x09e1, B:464:0x09d0, B:287:0x062d, B:289:0x0647, B:453:0x0985, B:455:0x098b, B:299:0x065f, B:307:0x0685, B:309:0x0690, B:311:0x0699, B:313:0x06ad, B:317:0x06cb, B:318:0x06d1, B:319:0x06d5, B:326:0x06f5, B:328:0x0707, B:329:0x0709, B:331:0x0713, B:336:0x0721, B:340:0x073f, B:334:0x071b, B:346:0x0756, B:348:0x077b, B:350:0x077f, B:352:0x0785, B:353:0x0795, B:355:0x079c, B:357:0x07a4, B:359:0x07aa, B:361:0x07b2, B:362:0x07b4, B:363:0x07b9, B:372:0x07d8, B:374:0x07fd, B:376:0x0801, B:378:0x0807, B:379:0x0812, B:381:0x0819, B:383:0x0821, B:385:0x0827, B:387:0x082f, B:388:0x0831, B:389:0x0836, B:398:0x0855, B:400:0x0867, B:402:0x0873, B:404:0x0877, B:406:0x087d, B:419:0x08a8, B:423:0x08c5, B:409:0x0885, B:411:0x088d, B:413:0x0893, B:415:0x089b, B:416:0x089d, B:417:0x08a2, B:431:0x08df, B:433:0x08f5, B:437:0x091c, B:443:0x0933, B:445:0x094e, B:446:0x0950, B:448:0x095a, B:452:0x0980), top: B:512:0x0008, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:526:0x05c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:527:0x05c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:535:0x098b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:536:0x0a6e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:537:0x0a78 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:556:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.google.common.collect.ImmutableList A02(com.facebook.auth.usersession.FbUserSession r24, X.C1zg r25, com.google.common.collect.ImmutableList r26, int r27, boolean r28) throws X.0S4 {
        /*
            Method dump skipped, instruction units count: 2707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1zg.A02(com.facebook.auth.usersession.FbUserSession, X.1zg, com.google.common.collect.ImmutableList, int, boolean):com.google.common.collect.ImmutableList");
    }

    public static boolean A03() {
        return 1B2.A06().BA3(72340061153006451L);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:124:0x035c  */
    /* JADX WARN: Code duplicated, block: B:57:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:59:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:61:0x0204  */
    /* JADX WARN: Code duplicated, block: B:63:0x0209  */
    /* JADX WARN: Code duplicated, block: B:66:0x0217  */
    /* JADX WARN: Code duplicated, block: B:70:0x0221  */
    /* JADX WARN: Code duplicated, block: B:73:0x025f  */
    /* JADX WARN: Code duplicated, block: B:76:0x026d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0274  */
    /* JADX WARN: Code duplicated, block: B:81:0x028a  */
    /* JADX WARN: Code duplicated, block: B:82:0x028c  */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x0204, please report this as an issue */
    public final void A04(W2F w2f, 1nJ r33, 1qt r34, 1om r35, MigColorScheme migColorScheme, int i) throws 0S4 {
        int i2;
        boolean zA0q;
        VuZ vuZ;
        boolean z;
        RippleDrawable rippleDrawable;
        Integer num;
        PicSquare picSquareCc8;
        2sy r0;
        1vG r2;
        20G r3;
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        int iA06 = i;
        csz.A0q(r33, 1);
        csz.A0q(migColorScheme, 4);
        this.A00 = r35;
        this.A01 = 18r.A0M(r35.A04());
        csz.A0a(w2f.getContext());
        List list = r34.A00;
        csz.A0q(list, 0);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(list);
        FbUserSession fbUserSession = this.A02;
        ImmutableList immutableListA02 = A02(fbUserSession, this, immutableListCopyOf, iA06, true);
        2HR r1 = (2HR) 18l.A0b(164317);
        boolean zA1V = 001.A1V(18l.A0b(147733));
        2HZ.A00(fbUserSession, r1, immutableListA02, iA06);
        w2f.A0A.A0M = new XKU(w2f, r33, this, r35, immutableListA02, iA06, zA1V);
        if (!immutableListA02.isEmpty() && (i < 0 || iA06 >= immutableListA02.size())) {
            0sS.A0K("FloatingTabBarView", "Selected tab %d is outside the %d tabs", 001.A1Z(Integer.valueOf(iA06), immutableListA02.size()));
            iA06 = 1Zw.A06(3Bc.A0J(immutableListA02), iA06);
        }
        W2A w2a = w2f.A0A;
        boolean zA1a = 18m.A1a(w2a.A0w);
        int iBZv = migColorScheme.BZv();
        1cg r4 = XTK.A00;
        int iFZ9 = migColorScheme.FZ9(1gz.A0I);
        int iCh1 = migColorScheme.Ch1();
        int iAtX = migColorScheme.AtX();
        int iDOL = migColorScheme.DOL();
        int iCqI = migColorScheme.CqI();
        int iDYa = migColorScheme.DYa();
        int iCzP = migColorScheme.CzP();
        int iA01 = 0Bg.A01(migColorScheme.FZ9(2BO.A0B), migColorScheme.BZv());
        int iA00 = XTK.A00(migColorScheme, zA1a);
        3NB r8 = new 3NB();
        r8.A04 = iBZv;
        r8.A06 = iFZ9;
        r8.A03 = iCh1;
        r8.A07 = iAtX;
        r8.A09 = iDOL;
        r8.A01 = iCqI;
        r8.A02 = iDYa;
        r8.A05 = iCzP;
        r8.A00 = iA01;
        r8.A08 = iA00;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean zEquals = r8.equals(w2a.A0L);
        w2a.A0N = migColorScheme;
        if (!zEquals) {
            w2a.A0L = r8;
            GradientDrawable gradientDrawable = w2a.A0i;
            gradientDrawable.setColor(r8.A04);
            gradientDrawable.setStroke(w2a.A0a, r8.A06);
            int i3 = r8.A08;
            w2a.setOutlineAmbientShadowColor(i3);
            w2a.setOutlineSpotShadowColor(i3);
            GradientDrawable gradientDrawable2 = w2a.A0j;
            int i4 = r8.A09;
            gradientDrawable2.setColor(i4);
            w2a.A0g.setColor(r8.A03);
            GradientDrawable gradientDrawable3 = w2a.A0h;
            int i5 = w2a.A0W;
            int i6 = r8.A07;
            gradientDrawable3.setStroke(i5, i6);
            w2a.A0f.setColor(r8.A01);
            w2a.A0E = i6;
            w2a.A0K = i4;
            w2a.A0C = r8.A05;
            w2a.A0p.invalidate();
        }
        int size = immutableListA02.size();
        ArrayList arrayList = w2a.A0t;
        boolean z2 = size != arrayList.size();
        boolean z3 = iA06 != w2a.A0F;
        int size2 = immutableListA02.size();
        while (arrayList.size() > size2) {
            ((XcG) arrayList.remove(18k.A0C(arrayList))).A05();
        }
        while (arrayList.size() < size2) {
            arrayList.add(new XcG(w2a));
        }
        int size3 = immutableListA02.size();
        for (int i7 = 0; i7 < size3; i7++) {
            Object obj = arrayList.get(i7);
            csz.A0a(obj);
            XcG xcG = (XcG) obj;
            20G r5 = (20G) immutableListA02.get(i7);
            if (zEquals && (r3 = xcG.A0D) != null && r3.A01.equals(r5.A01) && r3.A06 == r5.A06 && csz.areEqual(r3.A03, r5.A03)) {
                201 r6 = r3.A00;
                Bitmap bitmap = null;
                Drawable drawable = r6 != null ? r6.A04 : null;
                if ((drawable instanceof BitmapDrawable) && (bitmapDrawable2 = (BitmapDrawable) drawable) != null) {
                    bitmap = bitmapDrawable2.getBitmap();
                }
                201 r7 = r5.A00;
                Bitmap bitmap2 = null;
                Drawable drawable2 = r7 != null ? r7.A04 : null;
                if ((drawable2 instanceof BitmapDrawable) && (bitmapDrawable = (BitmapDrawable) drawable2) != null) {
                    bitmap2 = bitmapDrawable.getBitmap();
                }
                if (bitmap == bitmap2) {
                    xcG.A0D = r5;
                } else {
                    i2 = r8.A00;
                    zA0q = 002.A0q(i7, w2a.A0J);
                    csz.A0q(r5, 0);
                    xcG.A0D = r5;
                    vuZ = r5.A03;
                    if (vuZ != null) {
                        r2 = r5.A01;
                        if ("RED_DOT".equals(r2.A02)) {
                            if (r2.A00 > 0) {
                            }
                        }
                    }
                    xcG.A0H = z;
                    xcG.A0A = null;
                    xcG.A0B = null;
                    xcG.A09 = Integer.MIN_VALUE;
                    if (vuZ != null) {
                        num = xcG.A0G;
                        if (num != null) {
                            xcG.A05();
                            Object objA03 = 190.A03(164953);
                            W2A w2a2 = xcG.A0J;
                            2su r9 = (2su) objA03;
                            r9.A0B(w2a2.getContext(), true, 2t4.A0C, w2a2.A0U, (Drawable) null, false, 0.0f, i2, (2tj) null);
                            r9.A02.setCallback(w2a2.A0r);
                            xcG.A0E = r9;
                            xcG.A0G = Integer.valueOf(i2);
                        } else {
                            xcG.A05();
                            Object objA04 = 190.A03(164953);
                            W2A w2a3 = xcG.A0J;
                            2su r10 = (2su) objA04;
                            r10.A0B(w2a3.getContext(), true, 2t4.A0C, w2a3.A0U, (Drawable) null, false, 0.0f, i2, (2tj) null);
                            r10.A02.setCallback(w2a3.A0r);
                            xcG.A0E = r10;
                            xcG.A0G = Integer.valueOf(i2);
                        }
                        picSquareCc8 = vuZ.Cc8();
                        if (picSquareCc8 != null) {
                            r0 = 2sy.A06(picSquareCc8);
                        } else {
                            r0 = null;
                        }
                        xcG.A0F = r0;
                        if (xcG.A0J.isAttachedToWindow()) {
                            xcG.A04();
                        }
                    } else {
                        xcG.A05();
                        xcG.A07(zA0q);
                    }
                    rippleDrawable = xcG.A0C;
                    if (rippleDrawable != null) {
                        rippleDrawable.setColor(ColorStateList.valueOf(xcG.A0J.A0C));
                    }
                    XcG.A01(xcG);
                    w2a.A0q.invalidateVirtualView(i7);
                    z3 = true;
                }
            } else {
                i2 = r8.A00;
                zA0q = 002.A0q(i7, w2a.A0J);
                csz.A0q(r5, 0);
                xcG.A0D = r5;
                vuZ = r5.A03;
                if (vuZ != null) {
                    r2 = r5.A01;
                    if ("RED_DOT".equals(r2.A02)) {
                        z = r2.A00 > 0;
                    }
                }
                xcG.A0H = z;
                xcG.A0A = null;
                xcG.A0B = null;
                xcG.A09 = Integer.MIN_VALUE;
                if (vuZ != null) {
                    num = xcG.A0G;
                    if (num != null || i2 != num.intValue()) {
                        xcG.A05();
                        Object objA05 = 190.A03(164953);
                        W2A w2a4 = xcG.A0J;
                        2su r11 = (2su) objA05;
                        r11.A0B(w2a4.getContext(), true, 2t4.A0C, w2a4.A0U, (Drawable) null, false, 0.0f, i2, (2tj) null);
                        r11.A02.setCallback(w2a4.A0r);
                        xcG.A0E = r11;
                        xcG.A0G = Integer.valueOf(i2);
                    }
                    picSquareCc8 = vuZ.Cc8();
                    if (picSquareCc8 != null) {
                        r0 = 2sy.A06(picSquareCc8);
                    } else {
                        r0 = null;
                    }
                    xcG.A0F = r0;
                    if (xcG.A0J.isAttachedToWindow()) {
                        xcG.A04();
                    }
                } else {
                    xcG.A05();
                    xcG.A07(zA0q);
                }
                rippleDrawable = xcG.A0C;
                if (rippleDrawable != null) {
                    rippleDrawable.setColor(ColorStateList.valueOf(xcG.A0J.A0C));
                }
                XcG.A01(xcG);
                w2a.A0q.invalidateVirtualView(i7);
                z3 = true;
            }
        }
        if (z2) {
            W2A.A08(w2a);
            WCN wcn = w2a.A0q;
            int i8 = ((63N) wcn).mKeyboardFocusedVirtualViewId;
            if (i8 != Integer.MIN_VALUE) {
                wcn.clearKeyboardFocusForVirtualView(i8);
            }
            w2a.A0l.jumpToCurrentState();
            W2A.A09(w2a);
            w2a.A0p.requestLayout();
            wcn.invalidateRoot();
            W2A.A0H(w2a, iA06);
        }
        int i9 = w2a.A0F;
        if (iA06 != i9) {
            w2a.A0F = iA06;
            WCN wcn2 = w2a.A0q;
            wcn2.invalidateVirtualView(i9);
            wcn2.invalidateVirtualView(iA06);
            if (i9 < 0 || i9 >= arrayList.size() || iA06 < 0 || iA06 >= arrayList.size()) {
                W2A.A0H(w2a, iA06);
            } else {
                wcn2.sendEventForVirtualView(iA06, 4);
                if (!w2a.isLaidOut() || 7YC.A00(18l.A08(w2a)) || w2a.A0u.getValue() == U7u.A04) {
                    W2A.A0H(w2a, iA06);
                } else {
                    float f = iA06;
                    if (f != w2a.A04) {
                        w2a.A00 = w2a.A02;
                        w2a.A04 = f;
                        Xb4 xb4 = (Xb4) w2a.A0x.getValue();
                        xb4.A08 = true;
                        xb4.A03.cancel();
                        if (xb4.A05 == null) {
                            View view = xb4.A04;
                            xb4.A05 = 0R3.A00(view, new YCF(xb4));
                            view.invalidate();
                        }
                    } else {
                        W2A.A0H(w2a, iA06);
                    }
                }
            }
        }
        w2a.A0m.setVisibility((iA06 < 0 || iA06 >= arrayList.size()) ? 4 : 0);
        if (z3) {
            0V3 r12 = w2a.A0x;
            if (!r12.isInitialized() || !((Xb4) r12.getValue()).A08) {
                W2A.A0G(w2a);
                w2a.A0r.invalidate();
            }
        }
        if (w2f.A00 != 0.0f) {
            W2F.A03(w2f);
        }
    }
}
