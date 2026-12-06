package X;

import app.hushmessenger.extension.TonePalette;
import com.facebook.messaging.aiagent.plugins.core.threadsettings.videoavatar.HatchVideoAvatarThreadSettingsSecondaryDataImplementation;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KRj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0107KRj implements MailboxCallback {
    public final int $t;
    public final int A00;
    public final Object A01;

    public C0107KRj(Object obj, int i, int i2) {
        this.$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0185  */
    /* JADX WARN: Code duplicated, block: B:108:0x019b A[LOOP:1: B:104:0x017f->B:108:0x019b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x027d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0151 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x0309 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:69:0x0102 A[PHI: r12
      0x0102: PHI (r12v4 boolean) = (r12v0 boolean), (r12v5 boolean) binds: [B:68:0x0100, B:66:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x0104 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x0110  */
    /* JADX WARN: Code duplicated, block: B:79:0x0116 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:85:0x0128  */
    /* JADX WARN: Code duplicated, block: B:94:0x013e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0141  */
    /* JADX WARN: Code duplicated, block: B:98:0x0157  */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        J6O j6o;
        HatchVideoAvatarThreadSettingsSecondaryDataImplementation hatchVideoAvatarThreadSettingsSecondaryDataImplementation;
        int i;
        J6O j6o2;
        boolean z;
        int i2;
        J6O j6o3;
        boolean z2;
        boolean zA1V;
        Object objA0F;
        Ioi ioi;
        boolean z3;
        QJa qJaA0T;
        Iterator it;
        int iA03;
        long j;
        long j2;
        String strA0n;
        Long l;
        Integer num;
        boolean z4;
        boolean z5;
        7Yi r2;
        int i3;
        try {
            switch (this.$t) {
                case 0:
                    j6o = (J6O) obj;
                    hatchVideoAvatarThreadSettingsSecondaryDataImplementation = (HatchVideoAvatarThreadSettingsSecondaryDataImplementation) this.A01;
                    csz.A0p(j6o);
                    i = this.A00;
                    synchronized (hatchVideoAvatarThreadSettingsSecondaryDataImplementation.A07) {
                        if (hatchVideoAvatarThreadSettingsSecondaryDataImplementation.A08 && i == hatchVideoAvatarThreadSettingsSecondaryDataImplementation.A00) {
                            j6o3 = hatchVideoAvatarThreadSettingsSecondaryDataImplementation.A02;
                            hatchVideoAvatarThreadSettingsSecondaryDataImplementation.A02 = j6o;
                            z2 = true;
                        } else {
                            j6o3 = null;
                            z2 = false;
                        }
                    }
                    if (j6o3 != null) {
                        j6o3.G1t();
                    }
                    if (z2) {
                        i2 = 3;
                        j6o.addResultCallback(new KUK(i, i2, j6o, hatchVideoAvatarThreadSettingsSecondaryDataImplementation));
                        return;
                    }
                    j6o.G1t();
                    return;
                case TonePalette.NEUTRAL /* 1 */:
                    j6o = (J6O) obj;
                    hatchVideoAvatarThreadSettingsSecondaryDataImplementation = (gPv) this.A01;
                    csz.A0p(j6o);
                    i = this.A00;
                    synchronized (((gPv) hatchVideoAvatarThreadSettingsSecondaryDataImplementation).A06) {
                        if (((gPv) hatchVideoAvatarThreadSettingsSecondaryDataImplementation).A02 || i != ((gPv) hatchVideoAvatarThreadSettingsSecondaryDataImplementation).A00) {
                            j6o2 = null;
                            z = false;
                        } else {
                            j6o2 = ((gPv) hatchVideoAvatarThreadSettingsSecondaryDataImplementation).A01;
                            ((gPv) hatchVideoAvatarThreadSettingsSecondaryDataImplementation).A01 = j6o;
                            z = true;
                        }
                    }
                    if (j6o2 != null) {
                        j6o2.G1t();
                    }
                    if (z) {
                        i2 = 4;
                        j6o.addResultCallback(new KUK(i, i2, j6o, hatchVideoAvatarThreadSettingsSecondaryDataImplementation));
                        return;
                    }
                    j6o.G1t();
                    return;
                case TonePalette.NEUTRAL_VARIANT /* 2 */:
                case 3:
                default:
                    zA1V = 001.A1V(obj);
                    objA0F = this.A01;
                    r2 = (7Yi) objA0F;
                    i3 = this.A00;
                    if (zA1V) {
                        r2.A04(i3);
                        return;
                    } else {
                        r2.A05(i3, (Throwable) null);
                        return;
                    }
                case 4:
                    zA1V = 001.A1V(obj);
                    objA0F = 19I.A0F(((JSj) this.A01).A06);
                    r2 = (7Yi) objA0F;
                    i3 = this.A00;
                    if (zA1V) {
                        r2.A04(i3);
                        return;
                    } else {
                        r2.A05(i3, (Throwable) null);
                        return;
                    }
                case 5:
                    boolean zA1V2 = 001.A1V(obj);
                    J0p j0p = (J0p) this.A01;
                    int i4 = this.A00;
                    if (!zA1V2) {
                        J0p.A04(j0p, "Failed to load the next Open shared-media page", i4);
                        return;
                    }
                    synchronized (j0p) {
                        if (!J0p.A07(j0p, i4) || j0p.A0C) {
                            z5 = false;
                        } else {
                            z5 = true;
                            j0p.A0C = true;
                        }
                    }
                    if (z5) {
                        J0p.A01(j0p, i4, false);
                        return;
                    }
                    return;
                case 6:
                    if (001.A1V(obj)) {
                        Jsd jsd = (Jsd) this.A01;
                        jsd.A00 = this.A00;
                        jsd.A07 = true;
                        return;
                    }
                    return;
                case 7:
                    UG1 ug1 = (UG1) obj;
                    K5x k5x = (K5x) this.A01;
                    if (K5x.A06(k5x, this.A00)) {
                        csz.A0p(ug1);
                        TvZ tvZ = ug1.A01;
                        if (tvZ == null) {
                            ((0KK) k5x.A0J.A01.DRE()).Fuu("msgr_shared_albums_catalog_read_failed", "Shared albums query returned no rows");
                            Object value = k5x.A0F.getValue();
                            if (value == null) {
                                throw 001.A0P();
                            }
                            Iqc iqc = (Iqc) value;
                            Integer num2 = 0Rv.A0Y;
                            List list = iqc.A02;
                            Ioi ioi2 = iqc.A00;
                            csz.A0n(list);
                            K5x.A00(new Iqc(ioi2, num2, list), k5x);
                            return;
                        }
                        int i5 = k5x.A00;
                        boolean z6 = k5x.A09;
                        k5x.A09 = true;
                        TvW tvW = ug1.A00;
                        if (tvW == null || 18k.A04(tvW) <= 0) {
                            ioi = null;
                        } else {
                            boolean z7 = ((6BW) tvW).resultSet.getBoolean(0, 0);
                            boolean z8 = ((6BW) tvW).resultSet.getBoolean(0, 1);
                            String strA0n2 = ANS.A0n(tvW, 0);
                            if (strA0n2 == null) {
                                throw 001.A0P();
                            }
                            ioi = new Ioi();
                            ioi.A02 = z7;
                            ioi.A01 = z8;
                            ioi.A00 = strA0n2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        if (k5x.A0A && ioi != null) {
                            if (!k5x.A0B && !ioi.A02) {
                                String str = ioi.A00;
                                Ioi ioi3 = k5x.A03;
                                if (csz.areEqual(str, ioi3 != null ? ioi3.A00 : null)) {
                                    boolean z9 = ioi.A01;
                                    Ioi ioi4 = k5x.A03;
                                    z4 = z9 != (ioi4 != null ? ioi4.A01 : true);
                                }
                            }
                            k5x.A0B = z4;
                            if (z4 && !ioi.A02) {
                                k5x.A0A = false;
                            }
                        }
                        if (z6) {
                            z3 = false;
                            if (z6) {
                                if (ioi != null) {
                                }
                                k5x.A08 = true;
                            }
                            if (tvZ == null) {
                                qJaA0T = QJa.A00;
                            } else {
                                1L5 r0 = 1Zw.A0H(0, 18k.A04(tvZ));
                                ArrayList arrayListA0z = 001.A0z();
                                while (r14.hasNext()) {
                                    long j3 = ((6BW) tvZ).resultSet.getLong(001.A00(obj), 1);
                                    l = k5x.A05;
                                    if (l == null) {
                                    }
                                }
                                qJaA0T = Dhq.A0T(arrayListA0z);
                                it = arrayListA0z.iterator();
                                while (it.hasNext()) {
                                    iA03 = 18m.A03(it);
                                    j = ((6BW) tvZ).resultSet.getLong(iA03, 1);
                                    j2 = ((6BW) tvZ).resultSet.getLong(iA03, 0);
                                    strA0n = ANS.A0n(tvZ, iA03);
                                    if (strA0n != null) {
                                        throw 001.A0P();
                                    }
                                    long j4 = ((6BW) tvZ).resultSet.getLong(iA03, 5);
                                    long j5 = ((6BW) tvZ).resultSet.getLong(iA03, 7);
                                    int integer = ((6BW) tvZ).resultSet.getInteger(iA03, 8);
                                    long j6 = ((6BW) tvZ).resultSet.getLong(iA03, 3);
                                    int integer2 = ((6BW) tvZ).resultSet.getInteger(iA03, 4);
                                    String string = ((6BW) tvZ).resultSet.getString(iA03, 9);
                                    String string2 = ((6BW) tvZ).resultSet.getString(iA03, 10);
                                    Long nullableLong = ((6BW) tvZ).resultSet.getNullableLong(iA03, 11);
                                    Integer nullableInteger = ((6BW) tvZ).resultSet.getNullableInteger(iA03, 12);
                                    Integer nullableInteger2 = ((6BW) tvZ).resultSet.getNullableInteger(iA03, 13);
                                    Ip8 ip8 = new Ip8();
                                    ip8.A04 = string;
                                    ip8.A03 = string2;
                                    ip8.A02 = nullableLong;
                                    ip8.A01 = nullableInteger;
                                    ip8.A00 = nullableInteger2;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    String string3 = ((6BW) tvZ).resultSet.getString(iA03, 14);
                                    String string4 = ((6BW) tvZ).resultSet.getString(iA03, 15);
                                    Long nullableLong2 = ((6BW) tvZ).resultSet.getNullableLong(iA03, 16);
                                    Integer nullableInteger3 = ((6BW) tvZ).resultSet.getNullableInteger(iA03, 17);
                                    Integer nullableInteger4 = ((6BW) tvZ).resultSet.getNullableInteger(iA03, 18);
                                    Ip8 ip9 = new Ip8();
                                    ip9.A04 = string3;
                                    ip9.A03 = string4;
                                    ip9.A02 = nullableLong2;
                                    ip9.A01 = nullableInteger3;
                                    ip9.A00 = nullableInteger4;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    IpR ipR = new IpR();
                                    ipR.A06 = j;
                                    ipR.A02 = j2;
                                    ipR.A09 = strA0n;
                                    ipR.A03 = j4;
                                    ipR.A04 = j5;
                                    ipR.A01 = integer;
                                    ipR.A05 = j6;
                                    ipR.A00 = integer2;
                                    ipR.A07 = ip8;
                                    ipR.A08 = ip9;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    qJaA0T.add(ipR);
                                }
                            }
                            if (k5x.A0A) {
                                num = 0Rv.A0C;
                            } else {
                                num = 0Rv.A0C;
                            }
                            K5x.A00(new Iqc(ioi, num, qJaA0T), k5x);
                            if (z6) {
                                return;
                            } else {
                                return;
                            }
                        }
                        z3 = true;
                        if (!k5x.A0C) {
                            z3 = false;
                            boolean z10 = z6 ? false : ioi != null || (z3 && ioi.A01);
                            if (tvZ == null) {
                                qJaA0T = QJa.A00;
                            } else {
                                1L5 r1 = 1Zw.A0H(0, 18k.A04(tvZ));
                                ArrayList arrayListA0z2 = 001.A0z();
                                for (Object obj2 : r1) {
                                    long j7 = ((6BW) tvZ).resultSet.getLong(001.A00(obj2), 1);
                                    l = k5x.A05;
                                    if (l == null && j7 == l.longValue()) {
                                        arrayListA0z2.add(obj2);
                                    }
                                }
                                qJaA0T = Dhq.A0T(arrayListA0z2);
                                it = arrayListA0z2.iterator();
                                while (it.hasNext()) {
                                    iA03 = 18m.A03(it);
                                    j = ((6BW) tvZ).resultSet.getLong(iA03, 1);
                                    j2 = ((6BW) tvZ).resultSet.getLong(iA03, 0);
                                    strA0n = ANS.A0n(tvZ, iA03);
                                    if (strA0n != null) {
                                        throw 001.A0P();
                                    }
                                    long j8 = ((6BW) tvZ).resultSet.getLong(iA03, 5);
                                    long j9 = ((6BW) tvZ).resultSet.getLong(iA03, 7);
                                    int integer3 = ((6BW) tvZ).resultSet.getInteger(iA03, 8);
                                    long j10 = ((6BW) tvZ).resultSet.getLong(iA03, 3);
                                    int integer4 = ((6BW) tvZ).resultSet.getInteger(iA03, 4);
                                    String string5 = ((6BW) tvZ).resultSet.getString(iA03, 9);
                                    String string6 = ((6BW) tvZ).resultSet.getString(iA03, 10);
                                    Long nullableLong3 = ((6BW) tvZ).resultSet.getNullableLong(iA03, 11);
                                    Integer nullableInteger5 = ((6BW) tvZ).resultSet.getNullableInteger(iA03, 12);
                                    Integer nullableInteger6 = ((6BW) tvZ).resultSet.getNullableInteger(iA03, 13);
                                    Ip8 ip10 = new Ip8();
                                    ip10.A04 = string5;
                                    ip10.A03 = string6;
                                    ip10.A02 = nullableLong3;
                                    ip10.A01 = nullableInteger5;
                                    ip10.A00 = nullableInteger6;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    String string7 = ((6BW) tvZ).resultSet.getString(iA03, 14);
                                    String string8 = ((6BW) tvZ).resultSet.getString(iA03, 15);
                                    Long nullableLong4 = ((6BW) tvZ).resultSet.getNullableLong(iA03, 16);
                                    Integer nullableInteger7 = ((6BW) tvZ).resultSet.getNullableInteger(iA03, 17);
                                    Integer nullableInteger8 = ((6BW) tvZ).resultSet.getNullableInteger(iA03, 18);
                                    Ip8 ip11 = new Ip8();
                                    ip11.A04 = string7;
                                    ip11.A03 = string8;
                                    ip11.A02 = nullableLong4;
                                    ip11.A01 = nullableInteger7;
                                    ip11.A00 = nullableInteger8;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    IpR ipR2 = new IpR();
                                    ipR2.A06 = j;
                                    ipR2.A02 = j2;
                                    ipR2.A09 = strA0n;
                                    ipR2.A03 = j8;
                                    ipR2.A04 = j9;
                                    ipR2.A01 = integer3;
                                    ipR2.A05 = j10;
                                    ipR2.A00 = integer4;
                                    ipR2.A07 = ip10;
                                    ipR2.A08 = ip11;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    qJaA0T.add(ipR2);
                                }
                            }
                            if (k5x.A0A || z10) {
                                num = 0Rv.A0C;
                            } else {
                                num = k5x.A07 ? 0Rv.A0N : 0Rv.A00;
                            }
                            K5x.A00(new Iqc(ioi, num, qJaA0T), k5x);
                            if (z6 || !K5x.A06(k5x, i5)) {
                                return;
                            }
                            k5x.A0C = false;
                            if (z10) {
                                K5x.A05(k5x, ioi == null, z3);
                                return;
                            }
                            return;
                        }
                        if (ioi != null) {
                        }
                        k5x.A08 = true;
                        if (tvZ == null) {
                            qJaA0T = QJa.A00;
                        } else {
                            1L5 r3 = 1Zw.A0H(0, 18k.A04(tvZ));
                            ArrayList arrayListA0z3 = 001.A0z();
                            while (r14.hasNext()) {
                                long j11 = ((6BW) tvZ).resultSet.getLong(001.A00(obj2), 1);
                                l = k5x.A05;
                                if (l == null) {
                                }
                            }
                            qJaA0T = Dhq.A0T(arrayListA0z3);
                            it = arrayListA0z3.iterator();
                            while (it.hasNext()) {
                                iA03 = 18m.A03(it);
                                j = ((6BW) tvZ).resultSet.getLong(iA03, 1);
                                j2 = ((6BW) tvZ).resultSet.getLong(iA03, 0);
                                strA0n = ANS.A0n(tvZ, iA03);
                                if (strA0n != null) {
                                    throw 001.A0P();
                                }
                                long j12 = ((6BW) tvZ).resultSet.getLong(iA03, 5);
                                long j13 = ((6BW) tvZ).resultSet.getLong(iA03, 7);
                                int integer5 = ((6BW) tvZ).resultSet.getInteger(iA03, 8);
                                long j14 = ((6BW) tvZ).resultSet.getLong(iA03, 3);
                                int integer6 = ((6BW) tvZ).resultSet.getInteger(iA03, 4);
                                String string9 = ((6BW) tvZ).resultSet.getString(iA03, 9);
                                String string10 = ((6BW) tvZ).resultSet.getString(iA03, 10);
                                Long nullableLong5 = ((6BW) tvZ).resultSet.getNullableLong(iA03, 11);
                                Integer nullableInteger9 = ((6BW) tvZ).resultSet.getNullableInteger(iA03, 12);
                                Integer nullableInteger10 = ((6BW) tvZ).resultSet.getNullableInteger(iA03, 13);
                                Ip8 ip12 = new Ip8();
                                ip12.A04 = string9;
                                ip12.A03 = string10;
                                ip12.A02 = nullableLong5;
                                ip12.A01 = nullableInteger9;
                                ip12.A00 = nullableInteger10;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                String string11 = ((6BW) tvZ).resultSet.getString(iA03, 14);
                                String string12 = ((6BW) tvZ).resultSet.getString(iA03, 15);
                                Long nullableLong6 = ((6BW) tvZ).resultSet.getNullableLong(iA03, 16);
                                Integer nullableInteger11 = ((6BW) tvZ).resultSet.getNullableInteger(iA03, 17);
                                Integer nullableInteger12 = ((6BW) tvZ).resultSet.getNullableInteger(iA03, 18);
                                Ip8 ip13 = new Ip8();
                                ip13.A04 = string11;
                                ip13.A03 = string12;
                                ip13.A02 = nullableLong6;
                                ip13.A01 = nullableInteger11;
                                ip13.A00 = nullableInteger12;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                IpR ipR3 = new IpR();
                                ipR3.A06 = j;
                                ipR3.A02 = j2;
                                ipR3.A09 = strA0n;
                                ipR3.A03 = j12;
                                ipR3.A04 = j13;
                                ipR3.A01 = integer5;
                                ipR3.A05 = j14;
                                ipR3.A00 = integer6;
                                ipR3.A07 = ip12;
                                ipR3.A08 = ip13;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                qJaA0T.add(ipR3);
                            }
                        }
                        if (k5x.A0A) {
                            num = 0Rv.A0C;
                        } else {
                            num = 0Rv.A0C;
                        }
                        K5x.A00(new Iqc(ioi, num, qJaA0T), k5x);
                        if (z6) {
                            return;
                        } else {
                            return;
                        }
                        if (!z6) {
                            k5x.A08 = true;
                        }
                        if (tvZ == null) {
                            qJaA0T = QJa.A00;
                        } else {
                            1L5 r4 = 1Zw.A0H(0, 18k.A04(tvZ));
                            ArrayList arrayListA0z4 = 001.A0z();
                            while (r14.hasNext()) {
                                long j15 = ((6BW) tvZ).resultSet.getLong(001.A00(obj2), 1);
                                l = k5x.A05;
                                if (l == null) {
                                }
                            }
                            qJaA0T = Dhq.A0T(arrayListA0z4);
                            it = arrayListA0z4.iterator();
                            while (it.hasNext()) {
                                iA03 = 18m.A03(it);
                                j = ((6BW) tvZ).resultSet.getLong(iA03, 1);
                                j2 = ((6BW) tvZ).resultSet.getLong(iA03, 0);
                                strA0n = ANS.A0n(tvZ, iA03);
                                if (strA0n != null) {
                                    throw 001.A0P();
                                }
                                long j16 = ((6BW) tvZ).resultSet.getLong(iA03, 5);
                                long j17 = ((6BW) tvZ).resultSet.getLong(iA03, 7);
                                int integer7 = ((6BW) tvZ).resultSet.getInteger(iA03, 8);
                                long j18 = ((6BW) tvZ).resultSet.getLong(iA03, 3);
                                int integer8 = ((6BW) tvZ).resultSet.getInteger(iA03, 4);
                                String string13 = ((6BW) tvZ).resultSet.getString(iA03, 9);
                                String string14 = ((6BW) tvZ).resultSet.getString(iA03, 10);
                                Long nullableLong7 = ((6BW) tvZ).resultSet.getNullableLong(iA03, 11);
                                Integer nullableInteger13 = ((6BW) tvZ).resultSet.getNullableInteger(iA03, 12);
                                Integer nullableInteger14 = ((6BW) tvZ).resultSet.getNullableInteger(iA03, 13);
                                Ip8 ip14 = new Ip8();
                                ip14.A04 = string13;
                                ip14.A03 = string14;
                                ip14.A02 = nullableLong7;
                                ip14.A01 = nullableInteger13;
                                ip14.A00 = nullableInteger14;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                String string15 = ((6BW) tvZ).resultSet.getString(iA03, 14);
                                String string16 = ((6BW) tvZ).resultSet.getString(iA03, 15);
                                Long nullableLong8 = ((6BW) tvZ).resultSet.getNullableLong(iA03, 16);
                                Integer nullableInteger15 = ((6BW) tvZ).resultSet.getNullableInteger(iA03, 17);
                                Integer nullableInteger16 = ((6BW) tvZ).resultSet.getNullableInteger(iA03, 18);
                                Ip8 ip15 = new Ip8();
                                ip15.A04 = string15;
                                ip15.A03 = string16;
                                ip15.A02 = nullableLong8;
                                ip15.A01 = nullableInteger15;
                                ip15.A00 = nullableInteger16;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                IpR ipR4 = new IpR();
                                ipR4.A06 = j;
                                ipR4.A02 = j2;
                                ipR4.A09 = strA0n;
                                ipR4.A03 = j16;
                                ipR4.A04 = j17;
                                ipR4.A01 = integer7;
                                ipR4.A05 = j18;
                                ipR4.A00 = integer8;
                                ipR4.A07 = ip14;
                                ipR4.A08 = ip15;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                qJaA0T.add(ipR4);
                            }
                        }
                        if (k5x.A0A) {
                            num = 0Rv.A0C;
                        } else {
                            num = 0Rv.A0C;
                        }
                        K5x.A00(new Iqc(ioi, num, qJaA0T), k5x);
                        if (z6) {
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                case 8:
                    MailboxNullable mailboxNullable = (MailboxNullable) obj;
                    csz.A0n(mailboxNullable);
                    18l.A1V(18n.A01((Number) mailboxNullable.value) >= this.A00, (Function1) this.A01);
                    return;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
