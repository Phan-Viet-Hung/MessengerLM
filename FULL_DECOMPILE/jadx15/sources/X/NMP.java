package X;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.net.Uri;
import app.hushmessenger.extension.TonePalette;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NMP extends Vuw implements Function0 {
    public final int $t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMP(PLY ply, String str, Iterator it, 1xf r5) {
        super(0);
        this.$t = 4;
        this.A02 = r5;
        this.A03 = ply;
        this.A04 = str;
        this.A00 = 5000;
        this.A01 = it;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x003b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x00c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:125:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x007f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:13:0x0041 A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:11:0x003b, B:13:0x0041, B:14:0x0059, B:16:0x005f, B:22:0x0084, B:24:0x008d, B:40:0x00d1, B:41:0x00d5, B:25:0x009b, B:27:0x00a7, B:29:0x00ac, B:31:0x00b0, B:32:0x00b5, B:34:0x00c1, B:36:0x00c6, B:38:0x00ca, B:45:0x00de, B:46:0x00e7, B:48:0x00f2, B:52:0x0100, B:56:0x010e, B:62:0x011d, B:63:0x0120, B:61:0x0119, B:57:0x0112, B:53:0x0104, B:49:0x00f6), top: B:108:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:16:0x005f A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:11:0x003b, B:13:0x0041, B:14:0x0059, B:16:0x005f, B:22:0x0084, B:24:0x008d, B:40:0x00d1, B:41:0x00d5, B:25:0x009b, B:27:0x00a7, B:29:0x00ac, B:31:0x00b0, B:32:0x00b5, B:34:0x00c1, B:36:0x00c6, B:38:0x00ca, B:45:0x00de, B:46:0x00e7, B:48:0x00f2, B:52:0x0100, B:56:0x010e, B:62:0x011d, B:63:0x0120, B:61:0x0119, B:57:0x0112, B:53:0x0104, B:49:0x00f6), top: B:108:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d1 A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:11:0x003b, B:13:0x0041, B:14:0x0059, B:16:0x005f, B:22:0x0084, B:24:0x008d, B:40:0x00d1, B:41:0x00d5, B:25:0x009b, B:27:0x00a7, B:29:0x00ac, B:31:0x00b0, B:32:0x00b5, B:34:0x00c1, B:36:0x00c6, B:38:0x00ca, B:45:0x00de, B:46:0x00e7, B:48:0x00f2, B:52:0x0100, B:56:0x010e, B:62:0x011d, B:63:0x0120, B:61:0x0119, B:57:0x0112, B:53:0x0104, B:49:0x00f6), top: B:108:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00db  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f2 A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:11:0x003b, B:13:0x0041, B:14:0x0059, B:16:0x005f, B:22:0x0084, B:24:0x008d, B:40:0x00d1, B:41:0x00d5, B:25:0x009b, B:27:0x00a7, B:29:0x00ac, B:31:0x00b0, B:32:0x00b5, B:34:0x00c1, B:36:0x00c6, B:38:0x00ca, B:45:0x00de, B:46:0x00e7, B:48:0x00f2, B:52:0x0100, B:56:0x010e, B:62:0x011d, B:63:0x0120, B:61:0x0119, B:57:0x0112, B:53:0x0104, B:49:0x00f6), top: B:108:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f6 A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:11:0x003b, B:13:0x0041, B:14:0x0059, B:16:0x005f, B:22:0x0084, B:24:0x008d, B:40:0x00d1, B:41:0x00d5, B:25:0x009b, B:27:0x00a7, B:29:0x00ac, B:31:0x00b0, B:32:0x00b5, B:34:0x00c1, B:36:0x00c6, B:38:0x00ca, B:45:0x00de, B:46:0x00e7, B:48:0x00f2, B:52:0x0100, B:56:0x010e, B:62:0x011d, B:63:0x0120, B:61:0x0119, B:57:0x0112, B:53:0x0104, B:49:0x00f6), top: B:108:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0100 A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:11:0x003b, B:13:0x0041, B:14:0x0059, B:16:0x005f, B:22:0x0084, B:24:0x008d, B:40:0x00d1, B:41:0x00d5, B:25:0x009b, B:27:0x00a7, B:29:0x00ac, B:31:0x00b0, B:32:0x00b5, B:34:0x00c1, B:36:0x00c6, B:38:0x00ca, B:45:0x00de, B:46:0x00e7, B:48:0x00f2, B:52:0x0100, B:56:0x010e, B:62:0x011d, B:63:0x0120, B:61:0x0119, B:57:0x0112, B:53:0x0104, B:49:0x00f6), top: B:108:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0104 A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:11:0x003b, B:13:0x0041, B:14:0x0059, B:16:0x005f, B:22:0x0084, B:24:0x008d, B:40:0x00d1, B:41:0x00d5, B:25:0x009b, B:27:0x00a7, B:29:0x00ac, B:31:0x00b0, B:32:0x00b5, B:34:0x00c1, B:36:0x00c6, B:38:0x00ca, B:45:0x00de, B:46:0x00e7, B:48:0x00f2, B:52:0x0100, B:56:0x010e, B:62:0x011d, B:63:0x0120, B:61:0x0119, B:57:0x0112, B:53:0x0104, B:49:0x00f6), top: B:108:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x010e A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:11:0x003b, B:13:0x0041, B:14:0x0059, B:16:0x005f, B:22:0x0084, B:24:0x008d, B:40:0x00d1, B:41:0x00d5, B:25:0x009b, B:27:0x00a7, B:29:0x00ac, B:31:0x00b0, B:32:0x00b5, B:34:0x00c1, B:36:0x00c6, B:38:0x00ca, B:45:0x00de, B:46:0x00e7, B:48:0x00f2, B:52:0x0100, B:56:0x010e, B:62:0x011d, B:63:0x0120, B:61:0x0119, B:57:0x0112, B:53:0x0104, B:49:0x00f6), top: B:108:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:57:0x0112 A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:11:0x003b, B:13:0x0041, B:14:0x0059, B:16:0x005f, B:22:0x0084, B:24:0x008d, B:40:0x00d1, B:41:0x00d5, B:25:0x009b, B:27:0x00a7, B:29:0x00ac, B:31:0x00b0, B:32:0x00b5, B:34:0x00c1, B:36:0x00c6, B:38:0x00ca, B:45:0x00de, B:46:0x00e7, B:48:0x00f2, B:52:0x0100, B:56:0x010e, B:62:0x011d, B:63:0x0120, B:61:0x0119, B:57:0x0112, B:53:0x0104, B:49:0x00f6), top: B:108:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0118  */
    /* JADX WARN: Code duplicated, block: B:61:0x0119 A[Catch: all -> 0x0131, TryCatch #0 {all -> 0x0131, blocks: (B:11:0x003b, B:13:0x0041, B:14:0x0059, B:16:0x005f, B:22:0x0084, B:24:0x008d, B:40:0x00d1, B:41:0x00d5, B:25:0x009b, B:27:0x00a7, B:29:0x00ac, B:31:0x00b0, B:32:0x00b5, B:34:0x00c1, B:36:0x00c6, B:38:0x00ca, B:45:0x00de, B:46:0x00e7, B:48:0x00f2, B:52:0x0100, B:56:0x010e, B:62:0x011d, B:63:0x0120, B:61:0x0119, B:57:0x0112, B:53:0x0104, B:49:0x00f6), top: B:108:0x003b }] */
    /* JADX WARN: Code duplicated, block: B:70:0x013a  */
    public /* bridge */ /* synthetic */ Object invoke() {
        Long lA0A;
        SQLiteStatement sQLiteStatementCompileStatement;
        int i;
        Iterator it;
        String str;
        Iterator itA17;
        LinkedHashMap linkedHashMapA13;
        Long lA0r;
        Long lA0r2;
        String string;
        String string2;
        String str2;
        Object value;
        String strA01;
        int iHashCode;
        Number number;
        Number number2;
        switch (this.$t) {
            case 0:
                return ExN.A01((ExN) this.A03, (EFp) this.A02, this.A04, (Set) this.A01, this.A00);
            case TonePalette.NEUTRAL /* 1 */:
                String str3 = this.A04;
                if (str3 == null) {
                    return null;
                }
                int i2 = this.A00;
                2Gk r0 = (2Gk) this.A02;
                Qqh qqh = (Qqh) this.A03;
                Object obj = this.A01;
                1PS r2 = r0.A0D;
                long j = Qqh.A0a;
                MigColorScheme migColorScheme = qqh.A0C;
                C1617L7k c1617L7kA04 = C1617L7k.A04(obj, 11);
                csz.A0g(migColorScheme);
                8f2 r3 = 8f0.A05(r2);
                Uri uriA04 = null;
                try {
                    uriA04 = 09E.A04(str3);
                    break;
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                r3.A27(8f3.A01(uriA04));
                2Qr r1 = new 2Qr(2Qp.A0i);
                Fv8.A1I(r1, i2);
                ANS.A1A(r3, r1);
                C6608NOf c6608NOfA01 = C6608NOf.A01(141);
                Rzq rzq = new Rzq();
                rzq.A01 = c1617L7kA04;
                rzq.A02 = c6608NOfA01;
                rzq.A00 = 4HW.A1B(false);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r3.A25(rzq);
                r3.A28(CallerContext.A0A(QJC.A00(126)));
                r3.A1D(new C1630L7x(migColorScheme.ChO()));
                r3.A0g(100.0f);
                r3.A0T(100.0f);
                r3.A0L();
                return Fv5.A0C(r3);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                int i3 = this.A00;
                C5292Mlm c5292Mlm = (C5292Mlm) this.A02;
                if (i3 <= c5292Mlm.A02) {
                    return null;
                }
                c5292Mlm.A02 = i3;
                C5326MmW c5326MmW = ((C3563Lv6) this.A03).A03;
                if (c5326MmW != null && c5326MmW.A02 && c5326MmW.A0F.add("voice_playback_failed")) {
                    c5326MmW.A0C("voice_playback_failed");
                }
                190.A03(213720);
                RfF.A00((Context) this.A01, this.A04);
                return null;
            case 3:
                String str4 = this.A04;
                if (str4 == null || (lA0A = 39F.A0A(str4)) == null) {
                    return null;
                }
                long jLongValue = lA0A.longValue();
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A01;
                5mv r5 = (2jA) 4HW.A0u(interfaceC6707NSb, 1, 147507);
                1xf r11 = new 1xf();
                if (this.A00 == 0) {
                    2Vu r4 = (2Vu) this.A03;
                    MontageBucketPreview montageBucketPreview = (MontageBucketPreview) r5.A03(jLongValue).orNull();
                    if (!r11.element && montageBucketPreview != null) {
                        C2381Lb4 c2381Lb4 = new C2381Lb4();
                        c2381Lb4.A00 = jLongValue;
                        c2381Lb4.A01 = montageBucketPreview;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r4.A04(C6611NOi.A03(c2381Lb4, 123));
                    }
                } else {
                    r5 = (5mv) 4HW.A0u(interfaceC6707NSb, 1, 147505);
                }
                ListenableFuture listenableFutureEA3 = r5.EA3(ImmutableList.of(lA0A));
                Object obj2 = this.A02;
                1JE.A0F(new 6wb(4, jLongValue, obj2, this.A03, r11), listenableFutureEA3);
                return Fv3.A0K(C6571NMt.A02(obj2, r11, listenableFutureEA3, 66));
            default:
                int i4 = 0;
                boolean z = false;
                if (((1xf) this.A02).element) {
                    PLY ply = (PLY) this.A03;
                    String str5 = this.A04;
                    if (!ply.A0B(str5)) {
                        ply.A08(str5);
                        sQLiteStatementCompileStatement = ((SQLiteDatabase) ((PLY) this.A03).A03.getValue()).compileStatement("INSERT INTO metadata (store_id, key, eviction_priority, eviction_time, metadata, unmapped_params) VALUES (?, ?, ?, ?, ?, ?)");
                        i = this.A00;
                        it = (Iterator) this.A01;
                        str = this.A04;
                        while (i4 < i) {
                            try {
                                if (it.hasNext()) {
                                    java.util.Map.Entry entryA1A = 001.A1A(it);
                                    String strA0p = 001.A0p(entryA1A);
                                    i4++;
                                    itA17 = 001.A17((java.util.Map) entryA1A.getValue());
                                    linkedHashMapA13 = null;
                                    lA0r = null;
                                    lA0r2 = null;
                                    string = null;
                                    while (itA17.hasNext()) {
                                        java.util.Map.Entry entryA1A2 = 001.A1A(itA17);
                                        str2 = (String) entryA1A2.getKey();
                                        value = entryA1A2.getValue();
                                        strA01 = PLY.A01(str2);
                                        iHashCode = strA01.hashCode();
                                        if (iHashCode != -2115635516) {
                                            if (iHashCode != -1424007187) {
                                                if (iHashCode == -450004177 || !strA01.equals("metadata")) {
                                                    if (linkedHashMapA13 == null) {
                                                        linkedHashMapA13 = 18k.A13();
                                                    }
                                                    linkedHashMapA13.put(str2, value);
                                                } else {
                                                    string = new JSONObject(39C.A03(str2, value)).toString();
                                                }
                                            } else if (strA01.equals(Nc0.A00(441))) {
                                                lA0r2 = null;
                                                if (!(value instanceof Number) && (number = (Number) value) != null) {
                                                    lA0r2 = 4HW.A0r(number);
                                                }
                                            } else {
                                                if (linkedHashMapA13 == null) {
                                                    linkedHashMapA13 = 18k.A13();
                                                }
                                                linkedHashMapA13.put(str2, value);
                                            }
                                        } else if (strA01.equals(18j.A00(179))) {
                                            lA0r = null;
                                            if (!(value instanceof Number) && (number2 = (Number) value) != null) {
                                                lA0r = 4HW.A0r(number2);
                                            }
                                        } else {
                                            if (linkedHashMapA13 == null) {
                                                linkedHashMapA13 = 18k.A13();
                                            }
                                            linkedHashMapA13.put(str2, value);
                                        }
                                    }
                                    if (linkedHashMapA13 != null) {
                                        string2 = new JSONObject(linkedHashMapA13).toString();
                                    } else {
                                        string2 = null;
                                    }
                                    sQLiteStatementCompileStatement.bindString(1, str);
                                    sQLiteStatementCompileStatement.bindString(2, strA0p);
                                    if (lA0r == null) {
                                        sQLiteStatementCompileStatement.bindNull(3);
                                    } else {
                                        sQLiteStatementCompileStatement.bindLong(3, lA0r.longValue());
                                    }
                                    if (lA0r2 == null) {
                                        sQLiteStatementCompileStatement.bindNull(4);
                                    } else {
                                        sQLiteStatementCompileStatement.bindLong(4, lA0r2.longValue());
                                    }
                                    if (string == null) {
                                        sQLiteStatementCompileStatement.bindNull(5);
                                    } else {
                                        sQLiteStatementCompileStatement.bindString(5, string);
                                    }
                                    if (string2 == null) {
                                        sQLiteStatementCompileStatement.bindNull(6);
                                    } else {
                                        sQLiteStatementCompileStatement.bindString(6, string2);
                                    }
                                    03V.A00(-1608691630);
                                    sQLiteStatementCompileStatement.executeInsert();
                                    03V.A00(1471882404);
                                } else {
                                    if (sQLiteStatementCompileStatement != null) {
                                        sQLiteStatementCompileStatement.close();
                                    }
                                    z = true;
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    ct0.A00(sQLiteStatementCompileStatement, th);
                                    throw th2;
                                }
                            }
                        }
                        if (sQLiteStatementCompileStatement != null) {
                            sQLiteStatementCompileStatement.close();
                        }
                        z = true;
                    }
                } else {
                    sQLiteStatementCompileStatement = ((SQLiteDatabase) ((PLY) this.A03).A03.getValue()).compileStatement("INSERT INTO metadata (store_id, key, eviction_priority, eviction_time, metadata, unmapped_params) VALUES (?, ?, ?, ?, ?, ?)");
                    i = this.A00;
                    it = (Iterator) this.A01;
                    str = this.A04;
                    while (i4 < i) {
                        if (it.hasNext()) {
                            java.util.Map.Entry entryA1A3 = 001.A1A(it);
                            String strA0p2 = 001.A0p(entryA1A3);
                            i4++;
                            itA17 = 001.A17((java.util.Map) entryA1A3.getValue());
                            linkedHashMapA13 = null;
                            lA0r = null;
                            lA0r2 = null;
                            string = null;
                            while (itA17.hasNext()) {
                                java.util.Map.Entry entryA1A4 = 001.A1A(itA17);
                                str2 = (String) entryA1A4.getKey();
                                value = entryA1A4.getValue();
                                strA01 = PLY.A01(str2);
                                iHashCode = strA01.hashCode();
                                if (iHashCode != -2115635516) {
                                    if (iHashCode != -1424007187) {
                                        if (iHashCode == -450004177) {
                                        }
                                        if (linkedHashMapA13 == null) {
                                            linkedHashMapA13 = 18k.A13();
                                        }
                                        linkedHashMapA13.put(str2, value);
                                    } else if (strA01.equals(Nc0.A00(441))) {
                                        lA0r2 = null;
                                        if (!(value instanceof Number)) {
                                        }
                                    } else {
                                        if (linkedHashMapA13 == null) {
                                            linkedHashMapA13 = 18k.A13();
                                        }
                                        linkedHashMapA13.put(str2, value);
                                    }
                                } else if (strA01.equals(18j.A00(179))) {
                                    lA0r = null;
                                    if (!(value instanceof Number)) {
                                    }
                                } else {
                                    if (linkedHashMapA13 == null) {
                                        linkedHashMapA13 = 18k.A13();
                                    }
                                    linkedHashMapA13.put(str2, value);
                                }
                            }
                            if (linkedHashMapA13 != null) {
                                string2 = new JSONObject(linkedHashMapA13).toString();
                            } else {
                                string2 = null;
                            }
                            sQLiteStatementCompileStatement.bindString(1, str);
                            sQLiteStatementCompileStatement.bindString(2, strA0p2);
                            if (lA0r == null) {
                                sQLiteStatementCompileStatement.bindNull(3);
                            } else {
                                sQLiteStatementCompileStatement.bindLong(3, lA0r.longValue());
                            }
                            if (lA0r2 == null) {
                                sQLiteStatementCompileStatement.bindNull(4);
                            } else {
                                sQLiteStatementCompileStatement.bindLong(4, lA0r2.longValue());
                            }
                            if (string == null) {
                                sQLiteStatementCompileStatement.bindNull(5);
                            } else {
                                sQLiteStatementCompileStatement.bindString(5, string);
                            }
                            if (string2 == null) {
                                sQLiteStatementCompileStatement.bindNull(6);
                            } else {
                                sQLiteStatementCompileStatement.bindString(6, string2);
                            }
                            03V.A00(-1608691630);
                            sQLiteStatementCompileStatement.executeInsert();
                            03V.A00(1471882404);
                        } else {
                            if (sQLiteStatementCompileStatement != null) {
                                sQLiteStatementCompileStatement.close();
                            }
                            z = true;
                        }
                    }
                    if (sQLiteStatementCompileStatement != null) {
                        sQLiteStatementCompileStatement.close();
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NMP(Object obj, Object obj2, Object obj3, String str, int i, int i2) {
        super(0);
        this.$t = i2;
        this.A00 = i;
        this.A02 = obj3;
        this.A03 = obj2;
        this.A01 = obj;
        this.A04 = str;
    }
}
