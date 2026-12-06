package X;

import android.content.Context;
import android.content.Intent;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.encryptedbackups.networkverification.qrcode.scanqrcode.activity.NetworkVerificationEnterOtcActivity;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class Km7 extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Km7(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(2);
        this.$t = i;
        this.A02 = obj4;
        this.A03 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        ImmutableList immutableListOf;
        IzW izW;
        1zx r4;
        2Vu r0;
        1Rt r2;
        boolean z;
        switch (this.$t) {
            case 0:
                String str = (String) obj;
                csz.A0q(str, 0);
                4HW.A1R(this.A02);
                Jh9 jh9 = (Jh9) this.A03;
                Object obj3 = this.A01;
                Context context = (Context) this.A00;
                csz.A0q(obj3, 0);
                csz.A0f(context);
                if (!jh9.A00) {
                    jh9.A00 = true;
                    String queryParameter = 09E.A04(str).getQueryParameter("code");
                    jh9.A00 = false;
                    if (queryParameter != null) {
                        jh9.A00 = true;
                        08t r3 = 4HX.A0T();
                        Intent intentA0K = 18k.A0K(context, NetworkVerificationEnterOtcActivity.class);
                        intentA0K.putExtra(000.A00(773), queryParameter);
                        r3.A06().A0A(context, intentA0K);
                    }
                }
                break;
            case TonePalette.NEUTRAL /* 1 */:
                1xS r5 = (1xS) obj2;
                boolean zA1S = 18m.A1S(obj, r5);
                Object obj4 = r5.A01;
                csz.A0a(obj4);
                3PJ r11 = (3PJ) obj4;
                OIO oio = r11.A00;
                boolean zA1Y = ANR.A1Y(oio.A0H);
                IxT ixT = (IxT) this.A03;
                FbUserSession fbUserSession = ixT.A01;
                int i = r5.A00;
                MigColorScheme migColorScheme = ixT.A07;
                InterfaceC0649KnO interfaceC0649KnO = ixT.A06;
                Function3 function3 = (Function3) this.A00;
                fum fumVar = (fum) this.A02;
                fum fumVar2 = (fum) this.A01;
                csz.A0n(fbUserSession);
                csz.A0g(migColorScheme);
                ANS.A1H(interfaceC0649KnO, function3, fumVar);
                csz.A0m(fumVar2);
                IzH izH = new IzH();
                izH.A01 = fbUserSession;
                izH.A03 = r11;
                izH.A00 = i;
                izH.A05 = migColorScheme;
                izH.A0A = zA1Y;
                izH.A04 = interfaceC0649KnO;
                izH.A08 = function3;
                izH.A07 = fumVar;
                izH.A06 = fumVar2;
                izH.A09 = zA1S;
                izH.A02 = oio;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return izH;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                2tQ r13 = (2tQ) obj;
                long j = ((2Zc) obj2).A00;
                csz.A0q(r13, 0);
                if (2Zc.A07(j) && 2Zc.A06(j)) {
                    izW = (IzW) this.A03;
                    r4 = (1zx) this.A01;
                    r0 = (2Vu) this.A00;
                    20X r6 = 1Rt.A02;
                    2IP r9 = IzW.A07(r4, r13, r0, r6, izW);
                    int iA01 = 2Zc.A01(j);
                    5y9 r7 = r13.A0B(r9, 2Zd.A04(iA01, iA01, 0, Integer.MAX_VALUE));
                    int height = (r7 != null ? r7.getHeight() : 0) - 2Zc.A00(j);
                    if (height <= r13.Fzs(2J6.A0O())) {
                        return r9;
                    }
                    if (izW.A04) {
                        Function1 function1 = (Function1) this.A02;
                        float fA00 = height / Fv8.A00(r13);
                        float fA03 = 1Zw.A03(fA00, 0.0f, 40.0f);
                        float f = fA00 - fA03;
                        float fA04 = 1Zw.A03(f, 0.0f, 12.0f);
                        float fA05 = 1Zw.A03(f - fA04, 0.0f, 68.0f);
                        1Rt r8 = 2H1.A00(2H1.A0S(r6, Fv8.A0p()));
                        Float fA0d = 7Bs.A0d();
                        1Rt r32 = 2QR.A07(20Y.A0c(2QL.A0Q(r8, (1S9) null, fA0d, (Float) null, (Float) null), true), function1, 0.0f, 0.0f);
                        ArrayList arrayListA0z = 001.A0z();
                        boolean zA0p = 002.A0p((fA00 > 120.0f ? 1 : (fA00 == 120.0f ? 0 : -1)));
                        long jA07 = ANS.A07();
                        arrayListA0z.add(AbstractC5327MmX.A00(r13, 2QL.A0Q(r6, 1S9.A06(jA07), fA0d, (Float) null, (Float) null), null, null, new NNM(r4, izW, fA05, fA03, fA04, 0), null, null, null, 1, jA07, jA07, zA0p, false, false, true, true, false));
                        1Rt r14 = 2QL.A0Q(2H1.A0U(r6, Fv8.A0n()), (1S9) null, (Float) null, Float.valueOf(0.0f), (Float) null);
                        ArrayList arrayListA0z2 = 001.A0z();
                        MigColorScheme migColorScheme2 = izW.A03;
                        GroupInviteLinkData groupInviteLinkData = izW.A02;
                        String str2 = groupInviteLinkData.A0E;
                        csz.A0a(str2);
                        arrayListA0z2.add(IzW.A0A(r13, r0, 2H1.A0L(r6, 1S9.A07(2QH.A07)), izW.A01, migColorScheme2, str2, groupInviteLinkData.A0N, groupInviteLinkData.A0M, groupInviteLinkData.A0I));
                        arrayListA0z2.add(IzW.A09(r13, izW, migColorScheme2));
                        arrayListA0z.add(new 2IP(r14, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z2, false));
                        return new 2IP(r32, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
                    }
                    r2 = 2QR.A04(r6, (Function1) this.A02);
                } else {
                    izW = (IzW) this.A03;
                    r4 = (1zx) this.A01;
                    r0 = (2Vu) this.A00;
                    r2 = 1Rt.A02;
                }
                return IzW.A07(r4, r13, r0, r2, izW);
            case 3:
                Nhc nhc = (Nhc) this.A03;
                19I.A0G(nhc.A2S).execute(new Pus((MontageCard) this.A00, nhc, this.A02, (String) obj, (String) obj2, (Function1) this.A01));
                break;
            case 4:
                1PS r15 = (1PS) obj;
                boolean zA1V = 001.A1V(obj2);
                csz.A0q(r15, 0);
                MigColorScheme migColorScheme3 = (MigColorScheme) this.A00;
                1zx r1 = (1zx) this.A01;
                InterfaceC0805Kpv interfaceC0805Kpv = (InterfaceC0805Kpv) this.A02;
                int iA02 = HqC.A02(migColorScheme3, r1, 1);
                1Rt r10 = HqB.A0N(Fv3.A0S(interfaceC0805Kpv, 3), "open_chat_creation_entry_point");
                String[] stringArray = r15.A04().getStringArray(2130903102);
                csz.A0a(stringArray);
                List listA0M = 18r.A0M(stringArray);
                String str3 = (String) listA0M.get(0);
                String str4 = (String) listA0M.get(1);
                String strA0y = 18k.A0y(listA0M, iA02);
                String str5 = (String) listA0M.get(3);
                String strA0M = r15.A0M(2132033631);
                99r r12 = 99r.A03((String) null, r1.A02(1iX.A0l), migColorScheme3.BZv(), migColorScheme3.ChD(), iA02);
                if (zA1V) {
                    csz.A0p(strA0y);
                    immutableListOf = ImmutableList.of(97H.A00(20V.A0A, migColorScheme3, (CharSequence) null, Integer.valueOf(migColorScheme3.Ch2()), strA0y, iA02));
                } else {
                    immutableListOf = ImmutableList.of();
                }
                98x r16 = Fv3.A0g();
                r16.A00 = 1567981301L;
                csz.A0p(str3);
                r16.A04(str3);
                r16.A03(str4);
                r16.A04 = r12;
                r16.A0A = immutableListOf;
                if (!zA1V) {
                    str5 = strA0M;
                }
                return HqE.A0N(r10, interfaceC0805Kpv, r16, migColorScheme3, str5);
            default:
                boolean zA1V2 = 001.A1V(obj);
                fum fumVar3 = null;
                Object obj5 = null;
                JRw jRw = null;
                Function0 function0 = null;
                boolean z2 = false;
                7LK r17 = (7LK) this.A02;
                long j2 = ((JRw) this.A01).A00;
                List listA1O = QJa.A00;
                synchronized (r17) {
                    JRw jRw2 = r17.A01;
                    z = false;
                    if (jRw2 != null && jRw2.A00 == j2) {
                        r17.A05.remove(Long.valueOf(j2));
                        r17.A00++;
                        if (zA1V2) {
                            1WW r18 = 7LK.A00(r17);
                            1WX r19 = r17.A03;
                            r18.A0D(r19, jRw2.A01, jRw2.A05);
                            5jn r20 = 1WW.A02(7LK.A00(r17)).edit();
                            r20.FU8(r19.A05);
                            Fv7.A1S(r20, r19.A04);
                        }
                        jRw = r17.A02;
                        r17.A02 = null;
                        r17.A01 = jRw;
                        function0 = zA1V2 ? jRw2.A03 : jRw2.A02;
                        if (jRw != null) {
                            jRw.A02 = function0;
                        } else {
                            List list = r17.A04;
                            listA1O = QJb.A1O(list);
                            list.clear();
                        }
                        fum fumVar4 = jRw2.A04;
                        if (jRw != null) {
                            function0 = null;
                        }
                        csz.A0q(fumVar4, 0);
                        fumVar3 = fumVar4;
                        z2 = zA1V2;
                        obj5 = obj2;
                        z = true;
                    }
                    break;
                }
                Iterator it = listA1O.iterator();
                while (it.hasNext()) {
                    4HW.A1R(it.next());
                }
                if (z) {
                    if (function0 != null) {
                        function0.invoke();
                    }
                    fumVar3.invoke(Boolean.valueOf(z2), obj5);
                    if (jRw != null) {
                        K4y.A00((FbUserSession) this.A00, (K4y) this.A03, jRw, r17);
                    }
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
