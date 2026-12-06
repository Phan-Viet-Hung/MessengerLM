package X;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5304Mm0 {
    public C5126MhQ A00;
    public C6236N7p A01;
    public boolean A02;
    public boolean A03;
    public final Handler A04;
    public final C5137Mhc A05;
    public final MX8 A06;
    public final Runnable A07;
    public final java.util.Map A08;

    public /* synthetic */ C5304Mm0(Handler handler, C5137Mhc c5137Mhc, MX8 mx8, DefaultConstructorMarker defaultConstructorMarker, int i) {
        C5137Mhc c5137Mhc2 = new C5137Mhc(null, 0.0f, 0, 63, 0L, 0L, false, false);
        MX8 mx9 = new MX8();
        mx9.A00 = c5137Mhc2;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Handler handlerA07 = 001.A07();
        this.A05 = c5137Mhc2;
        this.A06 = mx9;
        this.A04 = handlerA07;
        this.A08 = 18k.A13();
        QJZ qjz = QJZ.A00;
        C5126MhQ c5126MhQ = new C5126MhQ();
        c5126MhQ.A00 = null;
        c5126MhQ.A01 = null;
        c5126MhQ.A02 = qjz;
        c5126MhQ.A03 = true;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c5126MhQ;
        this.A07 = new N9L(this);
    }

    private final void A00() {
        C4657MYf c4657MYf;
        C6236N7p c6236N7p = this.A01;
        if (c6236N7p != null && (c4657MYf = (C4657MYf) this.A08.get(c6236N7p)) != null) {
            c4657MYf.A01.A01();
        }
        this.A01 = null;
        C5126MhQ c5126MhQ = this.A00;
        this.A00 = C5126MhQ.A00(null, c5126MhQ.A01, c5126MhQ.A02, c5126MhQ.A03);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009c A[Catch: Exception -> 0x0147, TryCatch #0 {Exception -> 0x0147, blocks: (B:4:0x0004, B:6:0x0008, B:7:0x001b, B:8:0x0025, B:10:0x002b, B:12:0x0041, B:13:0x0045, B:15:0x005c, B:16:0x0064, B:18:0x006a, B:20:0x007c, B:22:0x0082, B:23:0x0086, B:24:0x0092, B:26:0x0098, B:53:0x0104, B:55:0x010a, B:57:0x0116, B:59:0x011e, B:61:0x0129, B:63:0x0131, B:65:0x0137, B:66:0x0143, B:27:0x009c, B:29:0x00a0, B:30:0x00a5, B:31:0x00ad, B:33:0x00b3, B:35:0x00c5, B:37:0x00cb, B:38:0x00cf, B:40:0x00d9, B:42:0x00dd, B:44:0x00e3, B:46:0x00e7, B:47:0x00eb, B:48:0x00ef, B:50:0x00f5), top: B:72:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a0 A[Catch: Exception -> 0x0147, TryCatch #0 {Exception -> 0x0147, blocks: (B:4:0x0004, B:6:0x0008, B:7:0x001b, B:8:0x0025, B:10:0x002b, B:12:0x0041, B:13:0x0045, B:15:0x005c, B:16:0x0064, B:18:0x006a, B:20:0x007c, B:22:0x0082, B:23:0x0086, B:24:0x0092, B:26:0x0098, B:53:0x0104, B:55:0x010a, B:57:0x0116, B:59:0x011e, B:61:0x0129, B:63:0x0131, B:65:0x0137, B:66:0x0143, B:27:0x009c, B:29:0x00a0, B:30:0x00a5, B:31:0x00ad, B:33:0x00b3, B:35:0x00c5, B:37:0x00cb, B:38:0x00cf, B:40:0x00d9, B:42:0x00dd, B:44:0x00e3, B:46:0x00e7, B:47:0x00eb, B:48:0x00ef, B:50:0x00f5), top: B:72:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5 A[Catch: Exception -> 0x0147, TryCatch #0 {Exception -> 0x0147, blocks: (B:4:0x0004, B:6:0x0008, B:7:0x001b, B:8:0x0025, B:10:0x002b, B:12:0x0041, B:13:0x0045, B:15:0x005c, B:16:0x0064, B:18:0x006a, B:20:0x007c, B:22:0x0082, B:23:0x0086, B:24:0x0092, B:26:0x0098, B:53:0x0104, B:55:0x010a, B:57:0x0116, B:59:0x011e, B:61:0x0129, B:63:0x0131, B:65:0x0137, B:66:0x0143, B:27:0x009c, B:29:0x00a0, B:30:0x00a5, B:31:0x00ad, B:33:0x00b3, B:35:0x00c5, B:37:0x00cb, B:38:0x00cf, B:40:0x00d9, B:42:0x00dd, B:44:0x00e3, B:46:0x00e7, B:47:0x00eb, B:48:0x00ef, B:50:0x00f5), top: B:72:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b3 A[Catch: Exception -> 0x0147, TryCatch #0 {Exception -> 0x0147, blocks: (B:4:0x0004, B:6:0x0008, B:7:0x001b, B:8:0x0025, B:10:0x002b, B:12:0x0041, B:13:0x0045, B:15:0x005c, B:16:0x0064, B:18:0x006a, B:20:0x007c, B:22:0x0082, B:23:0x0086, B:24:0x0092, B:26:0x0098, B:53:0x0104, B:55:0x010a, B:57:0x0116, B:59:0x011e, B:61:0x0129, B:63:0x0131, B:65:0x0137, B:66:0x0143, B:27:0x009c, B:29:0x00a0, B:30:0x00a5, B:31:0x00ad, B:33:0x00b3, B:35:0x00c5, B:37:0x00cb, B:38:0x00cf, B:40:0x00d9, B:42:0x00dd, B:44:0x00e3, B:46:0x00e7, B:47:0x00eb, B:48:0x00ef, B:50:0x00f5), top: B:72:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9 A[Catch: Exception -> 0x0147, TryCatch #0 {Exception -> 0x0147, blocks: (B:4:0x0004, B:6:0x0008, B:7:0x001b, B:8:0x0025, B:10:0x002b, B:12:0x0041, B:13:0x0045, B:15:0x005c, B:16:0x0064, B:18:0x006a, B:20:0x007c, B:22:0x0082, B:23:0x0086, B:24:0x0092, B:26:0x0098, B:53:0x0104, B:55:0x010a, B:57:0x0116, B:59:0x011e, B:61:0x0129, B:63:0x0131, B:65:0x0137, B:66:0x0143, B:27:0x009c, B:29:0x00a0, B:30:0x00a5, B:31:0x00ad, B:33:0x00b3, B:35:0x00c5, B:37:0x00cb, B:38:0x00cf, B:40:0x00d9, B:42:0x00dd, B:44:0x00e3, B:46:0x00e7, B:47:0x00eb, B:48:0x00ef, B:50:0x00f5), top: B:72:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00e7 A[Catch: Exception -> 0x0147, TryCatch #0 {Exception -> 0x0147, blocks: (B:4:0x0004, B:6:0x0008, B:7:0x001b, B:8:0x0025, B:10:0x002b, B:12:0x0041, B:13:0x0045, B:15:0x005c, B:16:0x0064, B:18:0x006a, B:20:0x007c, B:22:0x0082, B:23:0x0086, B:24:0x0092, B:26:0x0098, B:53:0x0104, B:55:0x010a, B:57:0x0116, B:59:0x011e, B:61:0x0129, B:63:0x0131, B:65:0x0137, B:66:0x0143, B:27:0x009c, B:29:0x00a0, B:30:0x00a5, B:31:0x00ad, B:33:0x00b3, B:35:0x00c5, B:37:0x00cb, B:38:0x00cf, B:40:0x00d9, B:42:0x00dd, B:44:0x00e3, B:46:0x00e7, B:47:0x00eb, B:48:0x00ef, B:50:0x00f5), top: B:72:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00eb A[Catch: Exception -> 0x0147, TryCatch #0 {Exception -> 0x0147, blocks: (B:4:0x0004, B:6:0x0008, B:7:0x001b, B:8:0x0025, B:10:0x002b, B:12:0x0041, B:13:0x0045, B:15:0x005c, B:16:0x0064, B:18:0x006a, B:20:0x007c, B:22:0x0082, B:23:0x0086, B:24:0x0092, B:26:0x0098, B:53:0x0104, B:55:0x010a, B:57:0x0116, B:59:0x011e, B:61:0x0129, B:63:0x0131, B:65:0x0137, B:66:0x0143, B:27:0x009c, B:29:0x00a0, B:30:0x00a5, B:31:0x00ad, B:33:0x00b3, B:35:0x00c5, B:37:0x00cb, B:38:0x00cf, B:40:0x00d9, B:42:0x00dd, B:44:0x00e3, B:46:0x00e7, B:47:0x00eb, B:48:0x00ef, B:50:0x00f5), top: B:72:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00f5 A[Catch: Exception -> 0x0147, TryCatch #0 {Exception -> 0x0147, blocks: (B:4:0x0004, B:6:0x0008, B:7:0x001b, B:8:0x0025, B:10:0x002b, B:12:0x0041, B:13:0x0045, B:15:0x005c, B:16:0x0064, B:18:0x006a, B:20:0x007c, B:22:0x0082, B:23:0x0086, B:24:0x0092, B:26:0x0098, B:53:0x0104, B:55:0x010a, B:57:0x0116, B:59:0x011e, B:61:0x0129, B:63:0x0131, B:65:0x0137, B:66:0x0143, B:27:0x009c, B:29:0x00a0, B:30:0x00a5, B:31:0x00ad, B:33:0x00b3, B:35:0x00c5, B:37:0x00cb, B:38:0x00cf, B:40:0x00d9, B:42:0x00dd, B:44:0x00e3, B:46:0x00e7, B:47:0x00eb, B:48:0x00ef, B:50:0x00f5), top: B:72:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:? A[LOOP:4: B:48:0x00ef->B:96:?, LOOP_END, SYNTHETIC] */
    public static final void A01(C5304Mm0 c5304Mm0) {
        Iterator itA17;
        Set setKeySet;
        Iterator it;
        String str;
        C6236N7p c6236N7p;
        String str2;
        if (c5304Mm0.A02) {
            try {
                if (c5304Mm0.A03) {
                    C5126MhQ c5126MhQ = c5304Mm0.A00;
                    c5304Mm0.A00 = C5126MhQ.A00(c5126MhQ.A00, c5126MhQ.A01, QJZ.A00, c5126MhQ.A03);
                    c5304Mm0.A03 = false;
                }
                java.util.Map map = c5304Mm0.A08;
                ArrayList arrayListA0z = 001.A0z();
                Iterator itA18 = 001.A17(map);
                while (itA18.hasNext()) {
                    java.util.Map.Entry entryA1A = 001.A1A(itA18);
                    Object key = entryA1A.getKey();
                    C4657MYf c4657MYf = (C4657MYf) entryA1A.getValue();
                    if (4HX.A1X(c4657MYf.A00)) {
                        18l.A1P(key, c4657MYf, arrayListA0z);
                    }
                }
                java.util.Map mapA0E = 4NS.A0E(arrayListA0z);
                MX8 mx8 = c5304Mm0.A06;
                C5126MhQ c5126MhQ2 = c5304Mm0.A00;
                csz.A0n(mapA0E);
                C5137Mhc c5137Mhc = mx8.A00;
                Set set = c5126MhQ2.A02;
                if (set.size() < c5137Mhc.A01) {
                    LinkedHashMap linkedHashMapA13 = 18k.A13();
                    Iterator itA19 = 001.A17(mapA0E);
                    while (itA19.hasNext()) {
                        java.util.Map.Entry entryA1A2 = 001.A1A(itA19);
                        String str3 = ((C4657MYf) entryA1A2.getValue()).A03.A04.A0A;
                        if (str3 != null && str3.length() != 0) {
                            002.A0j(linkedHashMapA13, entryA1A2);
                        }
                    }
                    Set setKeySet2 = linkedHashMapA13.keySet();
                    ArrayList arrayListA0z2 = 001.A0z();
                    Iterator it2 = setKeySet2.iterator();
                    while (it2.hasNext()) {
                        7Bt.A1W(arrayListA0z2, it2, set);
                    }
                    if (arrayListA0z2.isEmpty() || (c6236N7p = (C6236N7p) QJb.A0y(QJb.A1N(arrayListA0z2))) == null) {
                        if (c5304Mm0.A01 != null) {
                            c5304Mm0.A00();
                        } else {
                            LinkedHashMap linkedHashMapA14 = 18k.A13();
                            itA17 = 001.A17(mapA0E);
                            while (itA17.hasNext()) {
                                java.util.Map.Entry entryA1A3 = 001.A1A(itA17);
                                str = ((C4657MYf) entryA1A3.getValue()).A03.A04.A0A;
                                if (str == null && str.length() != 0) {
                                    002.A0j(linkedHashMapA14, entryA1A3);
                                }
                            }
                            setKeySet = linkedHashMapA14.keySet();
                            if (!setKeySet.isEmpty()) {
                                if ((setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                                    it = setKeySet.iterator();
                                    while (it.hasNext()) {
                                        if (!c5304Mm0.A00.A02.contains(it.next())) {
                                        }
                                    }
                                    if (!c5304Mm0.A03) {
                                        c5304Mm0.A03 = true;
                                    }
                                } else if (!c5304Mm0.A03) {
                                    c5304Mm0.A03 = true;
                                }
                            }
                        }
                    } else if (!c6236N7p.equals(c5304Mm0.A01)) {
                        c5304Mm0.A00();
                        C4657MYf c4657MYf2 = (C4657MYf) map.get(c6236N7p);
                        if (c4657MYf2 != null && (str2 = c4657MYf2.A03.A04.A0A) != null && str2.length() != 0) {
                            c5304Mm0.A04.postDelayed(new NBM(c5304Mm0, c6236N7p, c4657MYf2), 100L);
                        }
                    }
                } else if (c5304Mm0.A01 != null) {
                    c5304Mm0.A00();
                } else {
                    LinkedHashMap linkedHashMapA15 = 18k.A13();
                    itA17 = 001.A17(mapA0E);
                    while (itA17.hasNext()) {
                        java.util.Map.Entry entryA1A4 = 001.A1A(itA17);
                        str = ((C4657MYf) entryA1A4.getValue()).A03.A04.A0A;
                        if (str == null) {
                        }
                    }
                    setKeySet = linkedHashMapA15.keySet();
                    if (!setKeySet.isEmpty()) {
                        if (setKeySet instanceof Collection) {
                            it = setKeySet.iterator();
                            while (it.hasNext()) {
                                if (!c5304Mm0.A00.A02.contains(it.next())) {
                                }
                            }
                            if (!c5304Mm0.A03) {
                                c5304Mm0.A03 = true;
                            }
                        } else {
                            it = setKeySet.iterator();
                            while (it.hasNext()) {
                                if (!c5304Mm0.A00.A02.contains(it.next())) {
                                }
                            }
                            if (!c5304Mm0.A03) {
                                c5304Mm0.A03 = true;
                            }
                        }
                    }
                }
                A02(c5304Mm0);
            } catch (Exception e) {
                0sS.A0H("AiHomeAutoplayCoordinator", "Error during autoplay measurement and update", e);
                A02(c5304Mm0);
            }
        }
    }

    public static final void A02(C5304Mm0 c5304Mm0) {
        if (c5304Mm0.A02) {
            c5304Mm0.A04.postDelayed(c5304Mm0.A07, 200L);
        }
    }

    public final void A03(C6236N7p c6236N7p) {
        csz.A0q(c6236N7p, 0);
        java.util.Map map = this.A08;
        map.remove(c6236N7p);
        if (csz.areEqual(this.A01, c6236N7p)) {
            this.A01 = null;
            C5126MhQ c5126MhQ = this.A00;
            this.A00 = C5126MhQ.A00(null, c5126MhQ.A01, c5126MhQ.A02, c5126MhQ.A03);
        }
        C5126MhQ c5126MhQ2 = this.A00;
        this.A00 = C5126MhQ.A00(c5126MhQ2.A00, c5126MhQ2.A01, 1F8.A03(c6236N7p, c5126MhQ2.A02), c5126MhQ2.A03);
        if (map.isEmpty()) {
            this.A02 = false;
            this.A04.removeCallbacks(this.A07);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5304Mm0() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 7);
    }
}
