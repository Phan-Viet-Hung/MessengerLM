package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.KWn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C0237KWn implements 2r7 {
    public FbUserSession A00;
    public Jmd A01;
    public Jme A02;
    public ThreadKey A03;
    public InterfaceC0757Kp8 A04;
    public MigColorScheme A05;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final SpannableStringBuilder A00(ImmutableList immutableList) throws 0S4 {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        for (Object obj : immutableList) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            CharSequence charSequence = (CharSequence) obj;
            if (i > 0) {
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append(charSequence);
            i = i2;
        }
        return spannableStringBuilder;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x0194 A[LOOP:0: B:36:0x018e->B:38:0x0194, LOOP_END] */
    public /* bridge */ /* synthetic */ 1Jx FVy(1PS r40, Object obj, Object obj2) {
        4wS r17;
        2Qm r11;
        Ium ium;
        AV6 av6A23;
        CharSequence string;
        String str;
        2Qm r13;
        ArrayList arrayListA0z;
        Iterator itA0p;
        CharSequence string2;
        IsN isN = (IsN) obj;
        boolean zA1Q = 18m.A1Q(r40, isN);
        Ip1 ip1 = isN.A00;
        if (ip1 == null) {
            throw 18k.A0j();
        }
        HeterogeneousMap heterogeneousMap = isN.A01;
        boolean zA1T = 001.A1T(heterogeneousMap.A06(Jya.A01));
        52F r0 = (52F) heterogeneousMap.A06(52F.A01);
        String str2 = r0 != null ? r0.A00 : null;
        20X r23 = 1Rt.A02;
        1Rt r20 = 2Jv.A03(r23);
        ArrayList arrayListA0z2 = 001.A0z();
        FbUserSession fbUserSession = this.A00;
        IoP ioP = isN.A02;
        AOp aOp = new AOp((ParticipantInfo) null, HqA.A0c(ioP.A01), ioP.A00, -1L);
        VuZ vuZ = ip1.A02;
        NoteWithUserInfo noteWithUserInfo = ip1.A01;
        MontageBucketInfo montageBucketInfo = ip1.A00;
        String str3 = ip1.A03;
        Ipu ipu = (Ipu) heterogeneousMap.A06(Ipu.A02);
        if (ipu != null) {
            4wS r2 = ipu.A00;
            r17 = r2;
            if (r2 == null || !r17.A00()) {
                r17 = null;
            }
        } else {
            r17 = null;
        }
        MigColorScheme migColorScheme = this.A05;
        boolean z = isN.A05;
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(isN.A04);
        ThreadKey threadKey = this.A03;
        csz.A0q(fbUserSession, zA1Q ? 1 : 0);
        csz.A0f(migColorScheme);
        if (threadKey == null || !(threadKey.A1Z() || threadKey.A1J())) {
            if (threadKey == null || threadKey.A1P() != zA1Q) {
                r11 = 2Qk.A04(r40, 0);
                Fv8.A1N(migColorScheme, r11, A00(immutableListCopyOf));
                r11.A23();
                r11.A2Z(zA1Q);
            } else {
                r11 = 2Qk.A04(r40, 0);
                r11.A2T(A00(immutableListCopyOf));
                r11.A2F();
                HqC.A1S(migColorScheme, r11);
                r11.A2X(zA1Q);
                r11.A2Z(false);
            }
            2QH r10 = 2QH.A07;
            r11.A2H(ANR.A01(r10));
            Fv5.A1M(r11, r10);
            r11.A2J(5);
            r11.A0B();
            ium = r11.A01;
            csz.A0p(ium);
        } else {
            String strA0j = 18m.A0j(threadKey);
            ium = new Ium();
            ium.A00 = fbUserSession;
            ium.A01 = migColorScheme;
            ium.A02 = immutableListCopyOf;
            ium.A03 = strA0j;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        builder.add(ium);
        if (heterogeneousMap.A06(JyR.A01) != null) {
            Object objA03 = 190.A03(213132);
            Object objA04 = 190.A03(114967);
            csz.A0g(objA03);
            csz.A0h(objA04);
            Context context = r40.A0B;
            HqZ hqZA01 = HqZ.A01(fbUserSession, objA03, 168);
            C6632NPd c6632NPd = new C6632NPd(0, context, fbUserSession, objA03, objA04, migColorScheme);
            GJA gja = new GJA();
            gja.A00 = migColorScheme;
            gja.A01 = hqZA01;
            gja.A02 = c6632NPd;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add(gja);
        }
        if (threadKey != null && threadKey.A1B() == zA1Q && !threadKey.A1n()) {
            5Kk r12 = (5Kk) heterogeneousMap.A06(5Kk.A0D);
            Jy6 jy6A00 = JWQ.A00().A00();
            18v r14 = Fv4.A0E();
            ArrayList arrayListA0z3 = 001.A0z();
            18v r15 = 18v.A00(115129);
            if (((1y8) r14.get()).A0s(fbUserSession, threadKey)) {
                r13 = Fv3.A0h(r40, migColorScheme, 0);
                Context context2 = r40.A0B;
                csz.A0a(r14.get());
                K1P k1p = (K1P) r15.get();
                csz.A0a(k1p);
                String strA0j2 = 18m.A0j(threadKey);
                if (18k.A1Y(1B2.A09(), 36320403823607638L)) {
                    string2 = k1p.A01(context2, fbUserSession, migColorScheme, r12, 0Rv.A0C, strA0j2);
                } else {
                    string2 = threadKey.A1l() == zA1Q ? k1p.A00.getString(2132039494) : k1p.A02(fbUserSession, r12, strA0j2);
                }
            } else {
                if (jy6A00 != null) {
                    K1P k1p2 = (K1P) r15.get();
                    Context context3 = r40.A0B;
                    csz.A0q(context3, 0);
                    18k.A0n(k1p2.A01);
                    if (18k.A1Y(1B2.A09(), 36320403823607638L)) {
                        string = k1p2.A01(context3, fbUserSession, migColorScheme, r12, 0Rv.A0C, 18m.A0j(threadKey));
                    } else {
                        string = threadKey.A1l() == zA1Q ? k1p2.A00.getString(2132039494) : k1p2.A02(fbUserSession, r12, 18m.A0j(threadKey));
                    }
                    Isi isi = new Isi();
                    isi.A01 = string;
                    isi.A00 = migColorScheme;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z3.add(isi);
                    if (r12 != null && (str = r12.A07) != null && str.length() != 0 && !1S7.A07(str)) {
                        r13 = Fv3.A0h(r40, migColorScheme, 0);
                        string2 = str;
                    }
                }
                2JS r27 = 2JS.A04;
                arrayListA0z = 001.A0z();
                itA0p = Fv4.A0p(arrayListA0z3);
                while (itA0p.hasNext()) {
                    Fv7.A1Y(arrayListA0z, itA0p);
                }
                builder.add(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, r27, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
            }
            r13.A2T(string2);
            r13.A2R(20V.A0A);
            r13.A2J(zA1Q ? 1 : 0);
            r13.A24();
            r13.A26();
            r13.A0B();
            arrayListA0z3.add(r13.A01);
            2JS r28 = 2JS.A04;
            arrayListA0z = 001.A0z();
            itA0p = Fv4.A0p(arrayListA0z3);
            while (itA0p.hasNext()) {
                Fv7.A1Y(arrayListA0z, itA0p);
            }
            builder.add(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, r28, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
        }
        Ipt ipt = (Ipt) heterogeneousMap.A06(Ipt.A01);
        if (ipt != null) {
            ImmutableList immutableListA0c = HqA.A0c(ipt.A00);
            csz.A0g(immutableListA0c);
            ArrayList arrayListA0z4 = 001.A0z();
            DPY dpyA0V = 18l.A0V(immutableListA0c);
            while (dpyA0V.hasNext()) {
                Jtc jtc = (Jtc) dpyA0V.next();
                CharSequence charSequence = jtc.A02;
                CharSequence charSequence2 = jtc.A01;
                View.OnClickListener onClickListener = jtc.A00;
                if (charSequence != null && charSequence.length() != 0 && onClickListener != null) {
                    if (jtc.A03) {
                        AV7 av7A05 = AV6.A05(r40);
                        av7A05.A25(fbUserSession);
                        av7A05.A26(migColorScheme);
                        av7A05.A28(charSequence);
                        av7A05.A27(charSequence2);
                        av7A05.A01.A01 = onClickListener;
                        av6A23 = av7A05.A23();
                    } else {
                        Htl htlA04 = Htk.A04(r40);
                        htlA04.A25(migColorScheme);
                        htlA04.A27(charSequence);
                        htlA04.A26(charSequence2);
                        htlA04.A01.A00 = onClickListener;
                        av6A23 = htlA04.A23();
                    }
                    arrayListA0z4.add(av6A23);
                }
            }
            2JS r29 = 2JS.A04;
            1Rt r24 = 2H1.A02(r23);
            ArrayList arrayListA0z5 = 001.A0z();
            Iterator itA0p2 = Fv4.A0p(arrayListA0z4);
            while (itA0p2.hasNext()) {
                Fv7.A1Y(arrayListA0z5, itA0p2);
            }
            builder.add(new 2IP(r24, (1S9) null, (1S9) null, (2JS) null, r29, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
        }
        ImmutableList immutableListA00 = 393.A00(builder);
        InterfaceC0757Kp8 interfaceC0757Kp8 = this.A04;
        Jmd jmd = this.A01;
        Jme jme = this.A02;
        csz.A0f(vuZ);
        Ixb ixb = new Ixb();
        ixb.A00 = fbUserSession;
        ixb.A07 = aOp;
        ixb.A0A = vuZ;
        ixb.A08 = migColorScheme;
        ixb.A0F = z;
        ixb.A0B = immutableListA00;
        ixb.A06 = interfaceC0757Kp8;
        ixb.A0E = zA1T;
        ixb.A04 = threadKey;
        ixb.A0C = str2;
        ixb.A09 = noteWithUserInfo;
        ixb.A05 = montageBucketInfo;
        ixb.A0D = str3;
        ixb.A01 = r17;
        ixb.A02 = jmd;
        ixb.A03 = jme;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0z2.add(ixb);
        return 7Bs.A0L(r20, arrayListA0z2, false);
    }
}
