package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.text.TextUtils;
import android.widget.ImageView;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumViewState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.xapp.messaging.msys.threadsummary.metadata.requesttojoin.PendingJoinRequestsCountMetadata;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Km4 extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Km4(Object obj, Object obj2, int i) {
        super(2);
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:21:0x010e  */
    /* JADX WARN: Code duplicated, block: B:24:0x011d  */
    /* JADX WARN: Code duplicated, block: B:27:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:31:0x01f6 A[LOOP:1: B:29:0x01f0->B:31:0x01f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x01fa  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws 0Up {
        99j r4;
        ImmutableList immutableListOf;
        JEY jey;
        1PS r10;
        2IP r11;
        ArrayList arrayListA0z;
        Iterator it;
        switch (this.$t) {
            case 0:
                2Gk r1 = (2Gk) obj;
                long j = ((2Zc) obj2).A00;
                csz.A0q(r1, 0);
                int iA00 = 2Zc.A00(j);
                boolean z = Fv5.A03(r1, 2132410501) > iA00;
                20X r5 = 1Rt.A02;
                19I r3 = (19I) this.A00;
                int i = Ixy.A05;
                0MK r6 = HqA.A09(r3);
                2QH r0 = 2QH.A06;
                long jA05 = Fv6.A05(r0);
                r6.get();
                1Rt r52 = 4HX.A0L(2H1.A0l(r5, 1S9.A07(r0), 1S9.A06(jA05)), iA00);
                Ixy ixy = (Ixy) this.A01;
                ArrayList arrayListA0z2 = 001.A0z();
                1nX r8 = 39B.A05();
                int i2 = 0;
                do {
                    List list = ixy.A03;
                    if (i2 < list.size()) {
                        Object obj3 = list.get(i2);
                        r8.add(8eo.A00(r1, C0606Klx.A00(2H1.A0N(Fv5.A0U(2H1.A02(r5), 80), Fv7.A0w(i2 == 0 ? 0 : Ixy.A05)), obj3, ixy, 1), (1S9) null, C0606Klx.A01(obj3, ixy, 2), 2ZT.A00(r1, 2132344936), 2ZT.A00(r1, 2132344936), 2ZT.A00(r1, 2132345420), 50331648, 2J6.A0G(), 2J6.A07(), false, false, false, false, false));
                        i2++;
                    }
                    1nX r19 = 39B.A07(r8);
                    Float fA0d = 7Bs.A0d();
                    1Rt r42 = 2QL.A0Q(r5, (1S9) null, fA0d, (Float) null, (Float) null);
                    ArrayList arrayListA0z3 = 001.A0z();
                    r10 = r1.A0D;
                    Resources resourcesA04 = r10.A04();
                    1Rt r32 = 2H1.A0N(r5, Fv7.A0x(resourcesA04.getConfiguration().orientation == 2 ? 0 : 40));
                    ArrayList arrayListA0z4 = 001.A0z();
                    if (z) {
                        r11 = new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                    } else {
                        Drawable drawableA00 = RLO.A00(r10.A0B, ixy.A02);
                        long jA07 = ANS.A07();
                        r11 = new 2Km(drawableA00, ImageView.ScaleType.FIT_CENTER, Fv5.A0R(2H1.A0a(r5, 1S9.A06(jA07), 1S9.A06(jA07)), 62.0f), true);
                    }
                    arrayListA0z4.add(r11);
                    arrayListA0z3.add(new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z4, false));
                    int i3 = Ixy.A04;
                    1Rt r22 = 2H1.A0N(r5, Fv7.A0x(i3));
                    ArrayList arrayListA0z5 = 001.A0z();
                    2Qm r7 = Fv4.A0c(r10, false);
                    r7.A2S(ixy.A02);
                    r7.A2K(2132027271);
                    r7.A29();
                    r7.A27();
                    r7.A0i(0.0f);
                    r7.A0j(0.0f);
                    r7.A23();
                    Fv7.A1Q(r7, arrayListA0z5);
                    2Qm r9 = Fv4.A0c(r10, false);
                    r9.A2S(ixy.A02);
                    r9.A2K(2132027260);
                    r9.A2D();
                    r9.A26();
                    r9.A0i(0.0f);
                    r9.A0j(0.0f);
                    r9.A23();
                    Fv7.A1Q(r9, arrayListA0z5);
                    arrayListA0z3.add(new 2IP(r22, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z5, false));
                    1Rt r33 = ANS.A0P(r5, 2J6.A0K()).A01(new 38n(2IF.A0F, resourcesA04.getConfiguration().orientation == 2 ? 20 : 0));
                    ArrayList arrayListA0z6 = 001.A0z();
                    arrayListA0z = 001.A0z();
                    it = r19.iterator();
                    while (it.hasNext()) {
                        Fv7.A1Y(arrayListA0z, it);
                    }
                    arrayListA0z6.add(new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                    arrayListA0z3.add(new 2IP(r33, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z6, false));
                    ArrayList arrayListA10 = Fv5.A10(new 2IP(2QL.A0Q(r5, (1S9) null, fA0d, (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), arrayListA0z3);
                    arrayListA10.add(new GYP(ixy.A00, Km1.A00(2H1.A0a(20Y.A0S(r5, AbstractC1599L6s.A00(123)), Fv7.A0w(Ixy.A07), Fv7.A0w(i3)), ixy, 7), 7gN.A00(), 2ZT.A0I(r1, 2132027259), (CharSequence) null, 0Rv.A0j, 0, true));
                    arrayListA0z3.add(new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA10, false));
                    arrayListA0z2.add(new 1Ro(new 2IP(r42, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z3, false), (1Rt) null, (9B0) null, (fum) null, (Function3) null, 65534, false, false, false, false, false));
                    return new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
                } while (i2 < 3);
                1nX r110 = 39B.A07(r8);
                Float fA0d2 = 7Bs.A0d();
                1Rt r43 = 2QL.A0Q(r5, (1S9) null, fA0d2, (Float) null, (Float) null);
                ArrayList arrayListA0z7 = 001.A0z();
                r10 = r1.A0D;
                Resources resourcesA05 = r10.A04();
                1Rt r34 = 2H1.A0N(r5, Fv7.A0x(resourcesA05.getConfiguration().orientation == 2 ? 0 : 40));
                ArrayList arrayListA0z8 = 001.A0z();
                if (z) {
                    r11 = new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false);
                } else {
                    Drawable drawableA01 = RLO.A00(r10.A0B, ixy.A02);
                    long jA08 = ANS.A07();
                    r11 = new 2Km(drawableA01, ImageView.ScaleType.FIT_CENTER, Fv5.A0R(2H1.A0a(r5, 1S9.A06(jA08), 1S9.A06(jA08)), 62.0f), true);
                }
                arrayListA0z8.add(r11);
                arrayListA0z7.add(new 2IP(r34, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z8, false));
                int i4 = Ixy.A04;
                1Rt r23 = 2H1.A0N(r5, Fv7.A0x(i4));
                ArrayList arrayListA0z9 = 001.A0z();
                2Qm r12 = Fv4.A0c(r10, false);
                r12.A2S(ixy.A02);
                r12.A2K(2132027271);
                r12.A29();
                r12.A27();
                r12.A0i(0.0f);
                r12.A0j(0.0f);
                r12.A23();
                Fv7.A1Q(r12, arrayListA0z9);
                2Qm r13 = Fv4.A0c(r10, false);
                r13.A2S(ixy.A02);
                r13.A2K(2132027260);
                r13.A2D();
                r13.A26();
                r13.A0i(0.0f);
                r13.A0j(0.0f);
                r13.A23();
                Fv7.A1Q(r13, arrayListA0z9);
                arrayListA0z7.add(new 2IP(r23, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z9, false));
                1Rt r35 = ANS.A0P(r5, 2J6.A0K()).A01(new 38n(2IF.A0F, resourcesA05.getConfiguration().orientation == 2 ? 20 : 0));
                ArrayList arrayListA0z10 = 001.A0z();
                arrayListA0z = 001.A0z();
                it = r110.iterator();
                while (it.hasNext()) {
                    Fv7.A1Y(arrayListA0z, it);
                }
                arrayListA0z10.add(new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false));
                arrayListA0z7.add(new 2IP(r35, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z10, false));
                ArrayList arrayListA11 = Fv5.A10(new 2IP(2QL.A0Q(r5, (1S9) null, fA0d2, (Float) null, (Float) null), (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, 001.A0z(), false), arrayListA0z7);
                arrayListA11.add(new GYP(ixy.A00, Km1.A00(2H1.A0a(20Y.A0S(r5, AbstractC1599L6s.A00(123)), Fv7.A0w(Ixy.A07), Fv7.A0w(i4)), ixy, 7), 7gN.A00(), 2ZT.A0I(r1, 2132027259), (CharSequence) null, 0Rv.A0j, 0, true));
                arrayListA0z7.add(new 2IP(r5, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA11, false));
                arrayListA0z2.add(new 1Ro(new 2IP(r43, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z7, false), (1Rt) null, (9B0) null, (fum) null, (Function3) null, 65534, false, false, false, false, false));
                return new 2IP(r52, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false);
            case TonePalette.NEUTRAL /* 1 */:
                J03 j03 = (JHX) obj2;
                boolean zA1S = 18m.A1S(obj, j03);
                if (!(j03 instanceof J03)) {
                    if (!(j03 instanceof J02)) {
                        throw 18k.A1A();
                    }
                    Iuw iuw = (Iuw) this.A01;
                    J02 j02 = (J02) j03;
                    if (j02.A00.intValue() != 0) {
                        throw 18k.A1A();
                    }
                    2JR r44 = 2JR.A08;
                    1Rt r36 = 2H1.A0m(1Rt.A02, 1S9.A06(Fv6.A03()), 1S9.A06(Fv6.A04()));
                    ArrayList arrayListA0z11 = 001.A0z();
                    arrayListA0z11.add(new 2QO(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, 1VA.A03, (5nA) null, (1Rt) null, (2Qs) null, 2QN.A04, 2QF.A0D, (5Dq) null, 20V.A03, iuw.A00, (4Yd) null, (4Yc) null, j02.A01, (CharSequence) null, (CharSequence) null, 1.0f, 0.0f, Float.MAX_VALUE, Integer.MAX_VALUE, 0, -1, zA1S, false, zA1S, false, false, false, false));
                    return new 2JV(r36, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, r44, (5tT) null, (String) null, arrayListA0z11, false);
                }
                J03 j04 = j03;
                String str = j04.A00;
                String str2 = j04.A01;
                String str3 = j04.A02;
                5RA r2 = (5RA) 195.A02(32869);
                1BG r14 = HqA.A0b();
                r14.A03(str);
                r14.A0i = new PicSquare(new PicSquareUrlWithSize(r2.A00(), str3), (PicSquareUrlWithSize) null, (PicSquareUrlWithSize) null);
                if (str2 == null) {
                    str2 = "";
                }
                r14.A0v = str2;
                User user = new User(r14);
                MigColorScheme migColorScheme = ((Iuw) this.A01).A00;
                boolean z2 = j04.A03;
                fum fumVar = (fum) this.A00;
                csz.A0q(migColorScheme, zA1S ? 1 : 0);
                csz.A0h(fumVar);
                Iux iux = new Iux();
                iux.A02 = user;
                iux.A01 = migColorScheme;
                iux.A04 = z2;
                iux.A00 = j04;
                iux.A03 = fumVar;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return iux;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                long jA04 = 001.A04(obj);
                JF4 jf4 = (JF4) obj2;
                csz.A0o(jf4);
                Iterator it2 = ((List) this.A00).iterator();
                while (it2.hasNext()) {
                    ThreadKey threadKeyA0T = 18k.A0T(it2);
                    cwy cwyVar = (cwy) this.A01;
                    int i5 = cwy.A2R;
                    cwyVar.A1H.A05(threadKeyA0T, jA04);
                    cwyVar.A1H.A02(threadKeyA0T);
                    switch (jf4.ordinal()) {
                        case 0:
                            continue;
                        case TonePalette.NEUTRAL /* 1 */:
                            jey = JEY.A03;
                            break;
                        case TonePalette.NEUTRAL_VARIANT /* 2 */:
                            jey = JEY.A05;
                            break;
                        case 3:
                            jey = JEY.A02;
                            break;
                        case 4:
                            jey = JEY.A08;
                            break;
                        case 5:
                            jey = JEY.A0B;
                            break;
                        default:
                            throw 18k.A1A();
                    }
                    NotificationSetting notificationSetting = NotificationSetting.A06;
                    KOY koy = new KOY();
                    koy.A03 = null;
                    koy.A00 = notificationSetting;
                    koy.A01 = jey;
                    koy.A02 = "";
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ((JpO) 19I.A0F(cwyVar.A0y)).A00(cwyVar.A0W, threadKeyA0T, koy, JEZ.A03, JEJ.A03, 18l.A0f(), false);
                }
                break;
            case 3:
                ThreadSummary threadSummary = (ThreadSummary) obj2;
                csz.A0n(obj);
                csz.A0o(threadSummary);
                20X r15 = 1Rt.A02;
                98x r16 = Fv3.A0g();
                Iv9 iv9 = (Iv9) this.A01;
                r16.A02(iv9.A02);
                r16.A00 = HqA.A01(threadSummary);
                2Gk r17 = (2Gk) this.A00;
                Uri uri = threadSummary.A0R;
                if (uri != null) {
                    String strA0M = r17.A0D.A0M(2132020639);
                    2sZ r18 = 2sZ.A02;
                    MigColorScheme migColorScheme2 = iv9.A02;
                    csz.A0q(migColorScheme2, 0);
                    r4 = AQt.A00(uri, 2sV.A08, r18, migColorScheme2, strA0M, 0);
                } else {
                    r4 = null;
                }
                r16.A04 = r4;
                String str4 = threadSummary.A1n;
                if (str4 == null) {
                    throw 001.A0P();
                }
                r16.A04(str4);
                PendingJoinRequestsCountMetadata pendingJoinRequestsCountMetadata = (PendingJoinRequestsCountMetadata) threadSummary.A0B().A06(PendingJoinRequestsCountMetadata.A01);
                if (pendingJoinRequestsCountMetadata != null) {
                    long j2 = pendingJoinRequestsCountMetadata.A00;
                    ImmutableList.Builder builder = ImmutableList.builder();
                    String strValueOf = String.valueOf(j2);
                    MigColorScheme migColorScheme3 = iv9.A02;
                    builder.add(new 96r(2QF.A0D, 20V.A03, migColorScheme3, strValueOf, 2132410412));
                    builder.add(K4T.A00(1i4.A1u, 1zw.A05, 2HT.A0K, migColorScheme3, r17.A0D.A0M(2132020640), 0));
                    immutableListOf = 393.A00(builder);
                } else {
                    immutableListOf = ImmutableList.of();
                }
                r16.A0A = immutableListOf;
                return HqA.A0O(r15.A00(C0606Klx.A00(r15, threadSummary, iv9, 38)), r16.A00());
            case 4:
                8em r20 = (8em) obj;
                IoX ioX = (IoX) obj2;
                csz.A0n(r20);
                csz.A0o(ioX);
                IuL iuL = (IuL) this.A01;
                Object obj4 = this.A00;
                20X r21 = 1Rt.A02;
                String strA0I = ioX.A01;
                if (strA0I == null || QJX.A19(strA0I)) {
                    strA0I = null;
                }
                HBu hBuA0U = HqA.A0U();
                hBuA0U.A01 = strA0I != null ? 93a.A00(strA0I) : null;
                String str5 = ioX.A02;
                int i6 = (int) (32.0f * Fv5.A0A(r20.BMg()).density);
                if (str5 == null) {
                    str5 = "";
                }
                hBuA0U.A03 = new 99n(new PicSquare(new PicSquareUrlWithSize(i6, str5), (PicSquareUrlWithSize) null, (PicSquareUrlWithSize) null), (String) null, 2);
                if (strA0I == null) {
                    strA0I = 2ZT.A0I(r20, 2132023944);
                }
                hBuA0U.A08 = strA0I;
                hBuA0U.A03(iuL.A03);
                hBuA0U.A04 = KQ6.A00(obj4, ioX, 18);
                return HqA.A0O(r21, hBuA0U.A01());
            case 5:
                InterfaceC1048Ktr interfaceC1048Ktr = (InterfaceC1048Ktr) obj2;
                csz.A0o(interfaceC1048Ktr);
                GQc gQc = (GQc) this.A01;
                FbUserSession fbUserSession = gQc.A00;
                InterfaceC1047Ktq interfaceC1047KtqB0N = interfaceC1048Ktr.B0N();
                L4W l4wAFj = interfaceC1047KtqB0N != null ? interfaceC1047KtqB0N.AFj() : null;
                ImmutableList immutableList = (ImmutableList) this.A00;
                csz.A0n(immutableList);
                int iIndexOf = immutableList.indexOf(interfaceC1048Ktr);
                String str6 = gQc.A03;
                boolean z3 = gQc.A06;
                boolean z4 = gQc.A05;
                IyG iyGA0E = HqF.A0E(fbUserSession, l4wAFj, str6, iIndexOf, z3);
                iyGA0E.A04 = z4;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return iyGA0E;
            case 6:
                InterfaceC1048Ktr interfaceC1048Ktr2 = (InterfaceC1048Ktr) obj2;
                csz.A0o(interfaceC1048Ktr2);
                GQc gQc2 = (GQc) this.A01;
                FbUserSession fbUserSession2 = gQc2.A00;
                InterfaceC1047Ktq interfaceC1047KtqB0N2 = interfaceC1048Ktr2.B0N();
                L4W l4wAFj2 = interfaceC1047KtqB0N2 != null ? interfaceC1047KtqB0N2.AFj() : null;
                ImmutableList immutableList2 = ((RrW) this.A00).list;
                csz.A0n(immutableList2);
                int iIndexOf2 = immutableList2.indexOf(interfaceC1048Ktr2);
                String str7 = gQc2.A03;
                boolean z5 = gQc2.A06;
                boolean z6 = gQc2.A05;
                IyG iyGA0E2 = HqF.A0E(fbUserSession2, l4wAFj2, str7, iIndexOf2, z5);
                iyGA0E2.A04 = z6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return iyGA0E2;
            case 7:
                long jA06 = 001.A04(obj);
                String str8 = (String) obj2;
                csz.A0o(str8);
                5jn r24 = 19I.A0B(((Jtz) ANS.A0j(this.A00)).A01);
                r24.FOv(2Kp.A0H, jA06);
                r24.commit();
                1rW r25 = (1rW) this.A01;
                1rW.A0H(r25, str8, false);
                1rW.A0F(r25);
                break;
            case 8:
                Dhg.A1L(this.A00, Integer.valueOf(001.A00(obj)), (Function3) this.A01, 001.A00(obj2));
                break;
            case 9:
                IpG ipG = (IpG) obj;
                int iA0C = Dhh.A0C(obj2, ipG);
                if (((Set) Fv3.A0w(this.A00)).add(ipG.A03)) {
                    Dhg.A1N(ipG, ((IwU) this.A01).A05, iA0C);
                }
                break;
            default:
                SharedAlbumViewState sharedAlbumViewState = (SharedAlbumViewState) obj2;
                csz.A0o(sharedAlbumViewState);
                Iug iug = (Iug) this.A01;
                FbUserSession fbUserSession3 = iug.A00;
                int iIndexOf3 = iug.A02.A01.indexOf(sharedAlbumViewState);
                MigColorScheme migColorScheme4 = iug.A03;
                fum fumVar2 = (fum) this.A00;
                7Bs.A1N(fbUserSession3, migColorScheme4, fumVar2);
                GOK gok = new GOK();
                gok.A01 = fbUserSession3;
                gok.A02 = sharedAlbumViewState;
                gok.A00 = iIndexOf3;
                gok.A03 = migColorScheme4;
                gok.A04 = fumVar2;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return gok;
        }
        return Unit.INSTANCE;
    }
}
