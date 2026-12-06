package X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class KQV implements InterfaceC0759KpA {
    public final FbUserSession A00;
    public final Iqj A01;
    public final InterfaceC0759KpA A02;
    public final /* synthetic */ JpL A03;

    public KQV(FbUserSession fbUserSession, Iqj iqj, InterfaceC0759KpA interfaceC0759KpA, JpL jpL) {
        this.A03 = jpL;
        this.A01 = iqj;
        this.A00 = fbUserSession;
        this.A02 = interfaceC0759KpA;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0048  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC0759KpA
    public void Edf(Throwable th) {
        2Or r0;
        int i;
        Function1 c0607Kly;
        InterfaceC0759KpA interfaceC0759KpA;
        JHI jhiA00;
        JGz jGz;
        int i2;
        J4A j4a = this.A03;
        Iqj iqj = this.A01;
        FbUserSession fbUserSession = this.A00;
        J4A j4a2 = j4a;
        if (((Bj4) 19I.A0F(j4a2.A05)).A01()) {
            if (iqj.A08 && iqj.A09) {
                K4u k4u = (K4u) 19I.A0F(j4a2.A01);
                String str = iqj.A05;
                ThreadKey threadKey = iqj.A01;
                long j = Long.parseLong(iqj.A07);
                JHM jhmA02 = iqj.A02.A02();
                JG8 jg8 = iqj.A03;
                k4u.A03(jhmA02, jg8 != null ? jg8.A00() : null, iqj.A00, fbUserSession, threadKey, str, j);
            } else {
                boolean z = iqj.A09;
                K4u k4u2 = (K4u) 19I.A0F(j4a2.A01);
                String str2 = iqj.A05;
                ThreadKey threadKey2 = iqj.A01;
                long j2 = Long.parseLong(iqj.A07);
                JHM jhmA03 = iqj.A02.A02();
                JG8 jg9 = iqj.A03;
                if (z) {
                    jhiA00 = jg9 != null ? jg9.A00() : null;
                    jGz = iqj.A00;
                    csz.A0o(str2);
                    r0 = 7Br.A0J(1Nf.A01(fbUserSession).A5Z("messenger_wellbeing_full_block_failed"), 196);
                    i2 = 0;
                } else {
                    jhiA00 = jg9 != null ? jg9.A00() : null;
                    jGz = iqj.A00;
                    csz.A0o(str2);
                    r0 = 7Br.A0J(1Nf.A01(fbUserSession).A5Z("messenger_wellbeing_full_unblock_failed"), 202);
                    i2 = 14;
                }
                c0607Kly = new C0608Klz(jhmA03, jhiA00, jGz, fbUserSession, threadKey2, k4u2, str2, i2, j2);
            }
            interfaceC0759KpA = this.A02;
            if (interfaceC0759KpA != null) {
                interfaceC0759KpA.Edf(th);
            }
        }
        boolean z2 = iqj.A09;
        K63 k63 = (K63) j4a2.A07.getValue();
        ThreadKey threadKey3 = iqj.A01;
        long j3 = Long.parseLong(iqj.A07);
        JHM jhmA04 = iqj.A02.A02();
        String str3 = iqj.A05;
        JGz jGz2 = iqj.A00;
        Long l = iqj.A04;
        0Iz r1 = K63.A01(k63, str3, jGz2);
        if (z2) {
            r0 = 7Br.A0J(r1.A5Z("ls_messenger_integrity_block_facebook_failed"), 154);
            i = 1;
        } else {
            r0 = 7Br.A0J(r1.A5Z("ls_messenger_integrity_unblock_facebook_failed"), 158);
            i = 5;
        }
        c0607Kly = new C0607Kly(jhmA04, jGz2, threadKey3, k63, l, str3, i, j3);
        8kF.A00(r0, c0607Kly);
        interfaceC0759KpA = this.A02;
        if (interfaceC0759KpA != null) {
            interfaceC0759KpA.Edf(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x007e A[Catch: all -> 0x0182, TryCatch #0 {all -> 0x0182, blocks: (B:2:0x0000, B:4:0x0015, B:6:0x001c, B:8:0x0029, B:10:0x0037, B:11:0x0039, B:39:0x017a, B:12:0x003e, B:14:0x004e, B:16:0x0053, B:18:0x0057, B:20:0x0071, B:21:0x0075, B:22:0x007a, B:24:0x007e, B:25:0x0083, B:28:0x00a1, B:29:0x00a5, B:38:0x0175, B:36:0x0151, B:37:0x0155, B:32:0x00cb, B:34:0x00cf, B:35:0x0110), top: B:45:0x0000 }] */
    @Override // X.InterfaceC0759KpA
    public void onSuccess() {
        boolean z;
        String str;
        2Or r0;
        Function1 c0607Kly;
        InterfaceC0759KpA interfaceC0759KpA;
        JHI jhiA00;
        try {
            Iqj iqj = this.A01;
            J4A j4a = this.A03;
            19I.A0H(j4a.A02);
            ThreadKey threadKey = iqj.A01;
            5k2 r5 = 1B2.A09();
            if (threadKey != null && threadKey.A1J() && 18k.A1W(1Dr.A0A, r5, 36317362986692549L)) {
                ((RFe) 19I.A0F(j4a.A02)).A00(iqj.A09 ? 0Rv.A00 : 0Rv.A01, 0Rv.A01, iqj.A07);
            }
            FbUserSession fbUserSession = this.A00;
            if (((Bj4) 19I.A0F(j4a.A05)).A01()) {
                if (iqj.A08 && (z = iqj.A09)) {
                    K4u k4u = (K4u) 19I.A0F(j4a.A01);
                    String str2 = iqj.A05;
                    str = iqj.A07;
                    long j = Long.parseLong(str);
                    JHM jhmA02 = iqj.A02.A02();
                    JG8 jg8 = iqj.A03;
                    k4u.A04(jhmA02, jg8 != null ? jg8.A00() : null, iqj.A00, fbUserSession, threadKey, str2, j);
                } else {
                    z = iqj.A09;
                    K4u k4u2 = (K4u) 19I.A0F(j4a.A01);
                    String str3 = iqj.A05;
                    str = iqj.A07;
                    long j2 = Long.parseLong(str);
                    JHM jhmA03 = iqj.A02.A02();
                    JG8 jg9 = iqj.A03;
                    if (z) {
                        jhiA00 = jg9 != null ? jg9.A00() : null;
                        JGz jGz = iqj.A00;
                        csz.A0o(str3);
                        r0 = 7Br.A0J(1Nf.A01(fbUserSession).A5Z(18j.A00(2690)), 200);
                        c0607Kly = new C0608Klz(jhmA03, jhiA00, jGz, fbUserSession, threadKey, k4u2, str3, 4, j2);
                    } else {
                        jhiA00 = jg9 != null ? jg9.A00() : null;
                        JGz jGz2 = iqj.A00;
                        csz.A0o(str3);
                        r0 = 7Br.A0J(1Nf.A01(fbUserSession).A5Z(18j.A00(2691)), 203);
                        c0607Kly = new C0608Klz(jhmA03, jhiA00, jGz2, fbUserSession, threadKey, k4u2, str3, 15, j2);
                    }
                }
                interfaceC0759KpA = this.A02;
                if (interfaceC0759KpA != null) {
                    interfaceC0759KpA.onSuccess();
                }
                JpL.A00(fbUserSession, z, str);
            }
            z = iqj.A09;
            if (z) {
                K63 k63 = (K63) j4a.A07.getValue();
                str = iqj.A07;
                long j3 = Long.parseLong(str);
                JHM jhmA04 = iqj.A02.A02();
                String str4 = iqj.A05;
                JGz jGz3 = iqj.A00;
                Long l = iqj.A04;
                r0 = 7Br.A0J(K63.A01(k63, str4, jGz3).A5Z(18j.A00(871)), 155);
                c0607Kly = new C0607Kly(jhmA04, jGz3, threadKey, k63, l, str4, 2, j3);
            } else {
                K63 k64 = (K63) j4a.A07.getValue();
                str = iqj.A07;
                long j4 = Long.parseLong(str);
                JHM jhmA05 = iqj.A02.A02();
                String str5 = iqj.A05;
                JGz jGz4 = iqj.A00;
                Long l2 = iqj.A04;
                r0 = 7Br.A0J(K63.A01(k64, str5, jGz4).A5Z(18j.A00(872)), 159);
                c0607Kly = new C0607Kly(jhmA05, jGz4, threadKey, k64, l2, str5, 6, j4);
            }
            8kF.A00(r0, c0607Kly);
            interfaceC0759KpA = this.A02;
            if (interfaceC0759KpA != null) {
                interfaceC0759KpA.onSuccess();
            }
            JpL.A00(fbUserSession, z, str);
        } catch (Throwable th) {
            FbUserSession fbUserSession2 = this.A00;
            Iqj iqj2 = this.A01;
            JpL.A00(fbUserSession2, iqj2.A09, iqj2.A07);
            throw th;
        }
    }
}
