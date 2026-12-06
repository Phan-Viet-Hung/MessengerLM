package com.facebook.presence.status.voice;

import X.001;
import X.04M;
import X.18k;
import X.18n;
import X.1HI;
import X.1yl;
import X.4PK;
import X.5Bx;
import X.5Jf;
import X.5xu;
import X.5zU;
import X.AbstractC1602L6v;
import X.C5082Mgf;
import X.Dhg;
import X.EnumC4074MAu;
import X.Fuk;
import X.M1V;
import X.M1W;
import X.M1X;
import X.NGZ;
import X.QJb;
import X.Scg;
import X.Yoq;
import X.cOZ;
import X.csz;
import java.io.File;
import java.util.AbstractCollection;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class StatusAudioRecordingController {
    public long A00;
    public C5082Mgf A01;
    public Function0 A02;
    public Function1 A03;
    public 5zU A04;
    public 5Jf A05;
    public 4PK A06;
    public Scg A07;
    public Yoq A08;
    public Fuk A09;
    public 5xu A0A;

    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:22:0x005c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x007d A[Catch: all -> 0x00ce, TryCatch #0 {all -> 0x00ce, blocks: (B:27:0x0073, B:29:0x007d, B:30:0x0080, B:32:0x00aa, B:34:0x00b3, B:39:0x00c3), top: B:45:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0080 A[Catch: all -> 0x00ce, TRY_LEAVE, TryCatch #0 {all -> 0x00ce, blocks: (B:27:0x0073, B:29:0x007d, B:30:0x0080, B:32:0x00aa, B:34:0x00b3, B:39:0x00c3), top: B:45:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0070 -> B:45:0x0073). Please report as a decompilation issue!!! */
    public static final Object A00(StatusAudioRecordingController statusAudioRecordingController, 5Bx r14) {
        boolean z;
        NGZ ngz;
        AbstractCollection abstractCollectionA10;
        5xu r10;
        if (r14 instanceof NGZ) {
            z = ((NGZ) r14).$t == 8;
        }
        if (z) {
            ngz = (NGZ) r14;
            int i = ngz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                ngz.A00 = i - Integer.MIN_VALUE;
            } else {
                ngz = new NGZ(statusAudioRecordingController, r14, 8);
            }
        } else {
            ngz = new NGZ(statusAudioRecordingController, r14, 8);
        }
        Object obj = ngz.A03;
        1HI r9 = 1HI.A02;
        int i2 = ngz.A00;
        try {
            if (i2 == 0) {
                04M.A01(obj);
                abstractCollectionA10 = 001.A10(60);
                ngz.A01 = abstractCollectionA10;
                ngz.A02 = null;
                ngz.A00 = 1;
                if (1yl.A01(ngz, 500L) == r9) {
                    return r9;
                }
                r10 = statusAudioRecordingController.A0A;
                ngz.A01 = abstractCollectionA10;
                ngz.A02 = r10;
                ngz.A00 = 2;
                if (r10.EAo(ngz) == r9) {
                    return r9;
                }
            } else if (i2 == 1) {
                abstractCollectionA10 = (AbstractCollection) ngz.A01;
                04M.A01(obj);
                r10 = statusAudioRecordingController.A0A;
                ngz.A01 = abstractCollectionA10;
                ngz.A02 = r10;
                ngz.A00 = 2;
                if (r10.EAo(ngz) == r9) {
                    return r9;
                }
            } else {
                if (i2 != 2) {
                    throw 18k.A0i();
                }
                r10 = (5xu) ngz.A02;
                abstractCollectionA10 = (AbstractCollection) ngz.A01;
                04M.A01(obj);
            }
            Yoq yoq = statusAudioRecordingController.A08;
            if (!(yoq.getValue() instanceof M1V)) {
                Unit unit = Unit.INSTANCE;
                r10.G1m((Object) null);
                return unit;
            }
            abstractCollectionA10.add(new Float(statusAudioRecordingController.A01.A01()));
            long jA06 = 18n.A06(statusAudioRecordingController.A02) - statusAudioRecordingController.A00;
            List listA1O = QJb.A1O(abstractCollectionA10);
            csz.A0n(listA1O);
            M1V m1v = new M1V();
            m1v.A01 = listA1O;
            m1v.A00 = jA06;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            Dhg.A1K(yoq, (Object) null, m1v);
            if (jA06 < 30000 || abstractCollectionA10.size() >= 60) {
                statusAudioRecordingController.A05 = null;
                A02(statusAudioRecordingController);
                Unit unit2 = Unit.INSTANCE;
                r10.G1m((Object) null);
                return unit2;
            }
            r10.G1m((Object) null);
            ngz.A01 = abstractCollectionA10;
            ngz.A02 = null;
            ngz.A00 = 1;
            if (1yl.A01(ngz, 500L) == r9) {
                return r9;
            }
            r10 = statusAudioRecordingController.A0A;
            ngz.A01 = abstractCollectionA10;
            ngz.A02 = r10;
            ngz.A00 = 2;
            if (r10.EAo(ngz) == r9) {
                return r9;
            }
            Yoq yoq2 = statusAudioRecordingController.A08;
            if (!(yoq2.getValue() instanceof M1V)) {
                Unit unit3 = Unit.INSTANCE;
                r10.G1m((Object) null);
                return unit3;
            }
            abstractCollectionA10.add(new Float(statusAudioRecordingController.A01.A01()));
            long jA07 = 18n.A06(statusAudioRecordingController.A02) - statusAudioRecordingController.A00;
            List listA1O2 = QJb.A1O(abstractCollectionA10);
            csz.A0n(listA1O2);
            M1V m1v2 = new M1V();
            m1v2.A01 = listA1O2;
            m1v2.A00 = jA07;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            Dhg.A1K(yoq2, (Object) null, m1v2);
            if (jA07 < 30000) {
            }
            statusAudioRecordingController.A05 = null;
            A02(statusAudioRecordingController);
            Unit unit4 = Unit.INSTANCE;
            r10.G1m((Object) null);
            return unit4;
        } catch (Throwable th) {
            r10.G1m((Object) null);
            throw th;
        }
    }

    public static final void A01(StatusAudioRecordingController statusAudioRecordingController) {
        M1W m1w;
        File file;
        statusAudioRecordingController.A05 = AbstractC1602L6v.A18(statusAudioRecordingController.A05);
        C5082Mgf c5082Mgf = statusAudioRecordingController.A01;
        C5082Mgf.A00(c5082Mgf, c5082Mgf.A02);
        Yoq yoq = statusAudioRecordingController.A08;
        Object value = yoq.getValue();
        if ((value instanceof M1W) && (m1w = (M1W) value) != null && (file = m1w.A01) != null) {
            file.delete();
        }
        yoq.Fpa(M1X.A00);
    }

    public static final void A02(StatusAudioRecordingController statusAudioRecordingController) {
        M1V m1v;
        boolean z;
        File file;
        Yoq yoq = statusAudioRecordingController.A08;
        Object value = yoq.getValue();
        if (!(value instanceof M1V) || (m1v = (M1V) value) == null) {
            return;
        }
        5Jf r0 = statusAudioRecordingController.A05;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        statusAudioRecordingController.A05 = null;
        long jA06 = 18n.A06(statusAudioRecordingController.A02) - statusAudioRecordingController.A00;
        if (jA06 > 30000) {
            jA06 = 30000;
        }
        List listA1E = m1v.A01;
        if (((long) listA1E.size()) * 500 < jA06 && listA1E.size() < 60) {
            listA1E = QJb.A1E(Float.valueOf(statusAudioRecordingController.A01.A01()), listA1E);
        }
        C5082Mgf c5082Mgf = statusAudioRecordingController.A01;
        cOZ coz = c5082Mgf.A01;
        File file2 = null;
        if (coz != null) {
            File file3 = c5082Mgf.A02;
            try {
                coz.stop();
                z = true;
                file = null;
            } catch (RuntimeException unused) {
                z = false;
                file = file3;
            }
            C5082Mgf.A00(c5082Mgf, file);
            if (z) {
                file2 = file3;
            }
        }
        if (file2 != null) {
            if (jA06 >= 1000) {
                M1W m1w = new M1W();
                m1w.A01 = file2;
                m1w.A02 = listA1E;
                m1w.A00 = jA06;
                AbstractC1602L6v.A1Q(yoq, null, m1w);
                return;
            }
            file2.delete();
        }
        yoq.Fpa(M1X.A00);
        statusAudioRecordingController.A06.G1D(jA06 < 1000 ? EnumC4074MAu.TOO_SHORT : EnumC4074MAu.MIC_UNAVAILABLE);
    }
}
