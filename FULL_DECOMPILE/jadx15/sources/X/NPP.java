package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quicksnap.consumption.archive.cardviewer.MsgrQuicksnapArchiveCardLazyListFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.NoteTypeEnum;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NPP extends Vuw implements fum {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NPP(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        super(2);
        this.$t = i;
        this.A03 = obj3;
        this.A01 = obj4;
        this.A02 = obj;
        this.A00 = obj2;
    }

    public static void A00(Object obj, NPP npp) {
        ThreadKey threadKey = (ThreadKey) obj;
        csz.A0o(threadKey);
        0Jy r1 = (0Jy) npp.A02;
        ((4ax) r1.get()).A0R((NoteTypeEnum) null, (Long) null);
        ((4ax) r1.get()).A0E();
        ((L9j) npp.A00).A1j();
        2lT.A0C((2lT) npp.A03, threadKey, (7Gy) npp.A01, (String) null);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0323  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        Object obj3;
        Function1 function1;
        Function0 function0A02;
        switch (this.$t) {
            case 0:
                C2488Lcw c2488Lcw = (C2488Lcw) obj2;
                csz.A0n(obj);
                csz.A0o(c2488Lcw);
                2D0 r3 = (2D0) this.A01;
                int i = r3.element;
                r3.element = i + 1;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                C3451LtH c3451LtH = (C3451LtH) this.A03;
                MigColorScheme migColorScheme = c3451LtH.A07;
                long j = c2488Lcw.A00;
                Uri uri = c2488Lcw.A01;
                String str = c2488Lcw.A0A;
                if (str == null) {
                    str = "";
                }
                String str2 = c2488Lcw.A04;
                String str3 = c2488Lcw.A07;
                boolean z = c2488Lcw.A0D;
                Integer num = c2488Lcw.A03;
                if (num == null || num.intValue() < 100) {
                    num = null;
                }
                String str4 = c2488Lcw.A09;
                MH9 mh9 = MH9.SUGGESTED;
                7HZ r6 = c3451LtH.A00;
                String str5 = c2488Lcw.A0C;
                MQP mqp = c3451LtH.A04;
                5ve r14 = c2488Lcw.A02;
                String str6 = ((C2368Lar) this.A02).A00.A04;
                csz.A0n(fbUserSession);
                csz.A0o(migColorScheme);
                csz.A0q(mqp, 15);
                csz.A0q(str6, 17);
                C3603Lvk c3603Lvk = new C3603Lvk();
                c3603Lvk.A07 = fbUserSession;
                c3603Lvk.A0A = migColorScheme;
                c3603Lvk.A00 = i;
                c3603Lvk.A02 = j;
                c3603Lvk.A03 = uri;
                c3603Lvk.A0H = str;
                c3603Lvk.A0C = str2;
                c3603Lvk.A0D = str3;
                c3603Lvk.A0I = z;
                c3603Lvk.A0B = num;
                c3603Lvk.A0E = str4;
                c3603Lvk.A01 = 2;
                c3603Lvk.A06 = mh9;
                c3603Lvk.A05 = r6;
                c3603Lvk.A0G = str5;
                c3603Lvk.A09 = mqp;
                c3603Lvk.A04 = r14;
                c3603Lvk.A0F = str6;
                c3603Lvk.A08 = 18v.A00(98841);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3603Lvk;
            case TonePalette.NEUTRAL /* 1 */:
                C2488Lcw c2488Lcw2 = (C2488Lcw) obj2;
                boolean zA1U = 18m.A1U(obj, c2488Lcw2);
                2D0 r4 = (2D0) this.A01;
                int i2 = r4.element;
                r4.element = i2 + 1;
                FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                C3451LtH c3451LtH2 = (C3451LtH) this.A03;
                MigColorScheme migColorScheme2 = c3451LtH2.A07;
                long j2 = c2488Lcw2.A00;
                Uri uri2 = c2488Lcw2.A01;
                String str7 = c2488Lcw2.A07;
                String str8 = c2488Lcw2.A04;
                String str9 = c2488Lcw2.A05;
                boolean z2 = c2488Lcw2.A0D;
                Integer num2 = c2488Lcw2.A03;
                if (num2 == null || num2.intValue() < 100) {
                    num2 = null;
                }
                return new C3618Lvz(uri2, c2488Lcw2.A02, c3451LtH2.A00, MH9.JTBD, fbUserSession2, c3451LtH2.A04, migColorScheme2, num2, str7, str8, str9, c2488Lcw2.A09, c2488Lcw2.A0C, c2488Lcw2.A0B, ((C2368Lar) this.A02).A00.A04, i2, 2, j2, z2, zA1U, zA1U);
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C2488Lcw c2488Lcw3 = (C2488Lcw) obj2;
                csz.A0n(obj);
                csz.A0o(c2488Lcw3);
                2D0 r5 = (2D0) this.A01;
                int i3 = r5.element;
                r5.element = i3 + 1;
                FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                C3451LtH c3451LtH3 = (C3451LtH) this.A03;
                MigColorScheme migColorScheme3 = c3451LtH3.A07;
                long j3 = c2488Lcw3.A00;
                Uri uri3 = c2488Lcw3.A01;
                String str10 = c2488Lcw3.A0A;
                if (str10 == null) {
                    str10 = "";
                }
                String str11 = c2488Lcw3.A04;
                String str12 = c2488Lcw3.A07;
                String str13 = c2488Lcw3.A09;
                MH9 mh10 = MH9.JTBD;
                7HZ r7 = c3451LtH3.A00;
                String str14 = c2488Lcw3.A0C;
                MQP mqp2 = c3451LtH3.A04;
                String str15 = c2488Lcw3.A08;
                String str16 = ((C2368Lar) this.A02).A00.A04;
                csz.A0n(fbUserSession3);
                csz.A0o(migColorScheme3);
                AbstractC1602L6v.A1O(mqp2, 13, str16);
                C3578LvL c3578LvL = new C3578LvL();
                c3578LvL.A06 = fbUserSession3;
                c3578LvL.A08 = migColorScheme3;
                c3578LvL.A00 = i3;
                c3578LvL.A02 = j3;
                c3578LvL.A03 = uri3;
                c3578LvL.A0F = str10;
                c3578LvL.A09 = str11;
                c3578LvL.A0B = str12;
                c3578LvL.A0C = str13;
                c3578LvL.A01 = 2;
                c3578LvL.A05 = mh10;
                c3578LvL.A04 = r7;
                c3578LvL.A0E = str14;
                c3578LvL.A07 = mqp2;
                c3578LvL.A0A = str15;
                c3578LvL.A0D = str16;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c3578LvL;
            case 3:
                LBS lbs = (LBS) obj2;
                boolean zA1Q = 18m.A1Q(obj, lbs);
                C3685Lx5 c3685Lx5 = (C3685Lx5) this.A03;
                int iA03 = AbstractC1601L6u.A03(((2Gk) this.A02).A0D, zA1Q ? 1 : 0, c3685Lx5.A01);
                int i4 = c3685Lx5.A00;
                4Zh r9 = c3685Lx5.A02;
                int[] iArr = r9.A05;
                Integer num3 = c3685Lx5.A03;
                csz.A0q(iArr, 2);
                lbs.A01 = iA03;
                lbs.A08 = iArr;
                lbs.A06 = num3;
                Drawable drawable = lbs.getContext().getDrawable(i4);
                Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
                lbs.A05 = drawableMutate;
                if (drawableMutate != null) {
                    drawableMutate.setBounds(0, 0, iA03, iA03);
                }
                Drawable drawable2 = lbs.A05;
                if (drawable2 != null) {
                    drawable2.setColorFilter(null);
                }
                lbs.A02 = null;
                lbs.A07 = false;
                lbs.invalidate();
                if (c3685Lx5.A05) {
                    float f = iA03 * 3.0f;
                    int i5 = r9.A02;
                    1xf r8 = new 1xf();
                    ValueAnimator valueAnimatorA09 = AbstractC1601L6u.A09(new float[2], 0.0f, f, zA1Q ? 1 : 0);
                    Object obj4 = this.A01;
                    valueAnimatorA09.setDuration(r9.A04);
                    AbstractC1601L6u.A1C(valueAnimatorA09);
                    valueAnimatorA09.setRepeatCount(i5);
                    valueAnimatorA09.setRepeatMode(r9.A03);
                    L7F.A01(valueAnimatorA09, lbs, 7);
                    if (i5 != -1) {
                        valueAnimatorA09.addListener(new T4G(2, obj4, r8, lbs));
                    }
                    2np r2 = (2np) this.A00;
                    r2.A03(valueAnimatorA09);
                    0Hq.A00(valueAnimatorA09);
                    function0A02 = C6571NMt.A02(valueAnimatorA09, r2, lbs, 25);
                } else {
                    lbs.A01();
                    function0A02 = C1629L7w.A03(lbs, 28);
                }
                return AbstractC1600L6t.A0a(function0A02);
            case 4:
                ThreadKey threadKey = (ThreadKey) obj2;
                csz.A0o(threadKey);
                0MK r10 = ((19I) this.A02).A00;
                ((4ax) r10.get()).A0R((NoteTypeEnum) null, (Long) null);
                ((4ax) r10.get()).A0E();
                ((L9j) this.A00).A1j();
                2lT.A0F((2lT) this.A03, threadKey, (2UQ) this.A01, (String) null);
                break;
            case 5:
                A00(obj2, this);
                break;
            case 6:
                A00(obj2, this);
                break;
            case 7:
                T6B t6b = (T6B) obj;
                Function0 function0 = (Function0) obj2;
                boolean zA1Q2 = 18m.A1Q(t6b, function0);
                190.A03(165629);
                R9m r9m = new R9m();
                r9m.A01 = t6b;
                r9m.A00 = 19H.A00(98844);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                t6b.A03(false);
                t6b.setClickable(false);
                t6b.setFocusable(false);
                t6b.A00();
                MsgrQuicksnapArchive msgrQuicksnapArchive = (MsgrQuicksnapArchive) this.A01;
                int[] iArr2 = (int[]) this.A00;
                float fFzs = iArr2[2] + (((2Gk) this.A02).Fzs(Qqh.A0a) / 2);
                Qqh qqh = (Qqh) this.A03;
                MsgrQuicksnapArchiveCardLazyListFragment msgrQuicksnapArchiveCardLazyListFragment = qqh.A07;
                MsgrQuicksnapArchiveCardLazyListFragment msgrQuicksnapArchiveCardLazyListFragment2 = qqh.A06;
                csz.A0q(msgrQuicksnapArchive, 2);
                float f2 = iArr2[0];
                float f3 = iArr2[zA1Q2 ? 1 : 0];
                if (msgrQuicksnapArchiveCardLazyListFragment2 == null) {
                    RJg.A00(r9m, msgrQuicksnapArchive, f2, f3, fFzs);
                } else if (msgrQuicksnapArchiveCardLazyListFragment2.A1o(msgrQuicksnapArchive, new C6552NMa(t6b, f2, 6), new NL8(r9m, msgrQuicksnapArchive, function0, f2, f3, fFzs), f3 - f2, fFzs) != zA1Q2) {
                    RJg.A00(r9m, msgrQuicksnapArchive, f2, f3, fFzs);
                }
                if (msgrQuicksnapArchiveCardLazyListFragment != null) {
                    AtomicReference atomicReference = msgrQuicksnapArchiveCardLazyListFragment.A0A;
                    if (atomicReference == null) {
                        atomicReference = new AtomicReference(R3t.A04);
                        msgrQuicksnapArchiveCardLazyListFragment.A0A = atomicReference;
                    }
                    if (atomicReference.get() == R3t.A04) {
                        msgrQuicksnapArchiveCardLazyListFragment.A0d.execute(new SKC(msgrQuicksnapArchiveCardLazyListFragment.A0P, msgrQuicksnapArchive, atomicReference));
                    }
                }
                break;
            case 8:
                String strA0u = ANR.A0u(obj);
                csz.A0o(obj2);
                ((java.util.Map) Fv4.A0k(this.A00)).put(strA0u, obj2);
                if (strA0u.equals(((C2405LbS) this.A03).A01) && (function1 = (Function1) this.A01) != null) {
                    function1.invoke(obj2);
                }
                ((2Vu) this.A02).A04(new NOZ(strA0u, obj2, 10));
                break;
            case 9:
                M4P m4p = (M4P) obj2;
                boolean zA1S = 18m.A1S(obj, m4p);
                C3155LoV c3155LoV = (C3155LoV) this.A03;
                return new C3463LtT((Drawable) this.A02, (1Rt) this.A00, (1Rt) ((java.util.Map) this.A01).get(m4p.A05), c3155LoV.A03, c3155LoV.A04, m4p, c3155LoV.A06, c3155LoV.A08, c3155LoV.A09, c3155LoV.A01, c3155LoV.A0B, zA1S);
            case 10:
                MYH myh = (MYH) obj2;
                boolean zA1Q3 = 18m.A1Q(obj, myh);
                int i6 = 0;
                if (myh instanceof M4Q) {
                    C3175Lop c3175Lop = (C3175Lop) this.A03;
                    Iterator it = c3175Lop.A0E.iterator();
                    while (it.hasNext() && !((MYH) it.next()).A00.equals(myh.A00)) {
                    }
                    Function1 function2 = c3175Lop.A0A;
                    C4731Maj c4731Maj = c3175Lop.A05;
                    MGY mgy = MGY.A2p;
                    20X r1 = 1Rt.A02;
                    csz.A0q(function2, zA1Q3 ? 1 : 0);
                    csz.A0j(c4731Maj);
                    C3019LmJ c3019LmJ = new C3019LmJ();
                    c3019LmJ.A03 = (M4Q) myh;
                    c3019LmJ.A05 = function2;
                    c3019LmJ.A00 = 2132018719;
                    c3019LmJ.A04 = mgy;
                    c3019LmJ.A01 = r1;
                    c3019LmJ.A02 = c4731Maj;
                    obj3 = c3019LmJ;
                } else if (myh instanceof M4L) {
                    C3175Lop c3175Lop2 = (C3175Lop) this.A03;
                    Iterator it2 = c3175Lop2.A0E.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            i6 = -1;
                        } else if (!((M4Q) it2.next()).A03.equals(((M4L) myh).A01)) {
                            i6++;
                        }
                    }
                    Function1 function3 = c3175Lop2.A07;
                    Function1 function4 = c3175Lop2.A08;
                    C4731Maj c4731Maj2 = c3175Lop2.A05;
                    csz.A0q(function3, zA1Q3 ? 1 : 0);
                    csz.A0f(function4);
                    csz.A0h(c4731Maj2);
                    C3054Lms c3054Lms = new C3054Lms();
                    c3054Lms.A03 = (M4L) myh;
                    c3054Lms.A04 = function3;
                    c3054Lms.A05 = function4;
                    c3054Lms.A00 = i6;
                    c3054Lms.A02 = c4731Maj2;
                    c3054Lms.A06 = zA1Q3;
                    c3054Lms.A01 = 10;
                    obj3 = c3054Lms;
                } else {
                    if (myh instanceof M4P) {
                        C3175Lop c3175Lop3 = (C3175Lop) this.A03;
                        Iterator it3 = c3175Lop3.A0E.iterator();
                        while (it3.hasNext()) {
                            if (((M4Q) it3.next()).A03.equals(((M4P) myh).A08)) {
                                return new C3463LtT((Drawable) this.A02, (1Rt) this.A00, (1Rt) ((java.util.Map) this.A01).get(myh.A00), null, c3175Lop3.A05, (M4P) myh, null, c3175Lop3.A07, null, i6, false, zA1Q3);
                            }
                            i6++;
                        }
                        i6 = -1;
                        return new C3463LtT((Drawable) this.A02, (1Rt) this.A00, (1Rt) ((java.util.Map) this.A01).get(myh.A00), null, c3175Lop3.A05, (M4P) myh, null, c3175Lop3.A07, null, i6, false, zA1Q3);
                    }
                    if (!(myh instanceof M4N)) {
                        return Fv8.A0a(2H1.A09(Fv3.A0T(), 2J6.A09()), false);
                    }
                    C3175Lop c3175Lop4 = (C3175Lop) this.A03;
                    Iterator it4 = c3175Lop4.A0E.iterator();
                    while (it4.hasNext() && !((M4Q) it4.next()).A03.equals(((M4N) myh).A05)) {
                    }
                    M4N m4n = (M4N) myh;
                    Drawable drawable3 = (Drawable) this.A02;
                    1Rt r11 = (1Rt) this.A00;
                    1Rt r12 = (1Rt) ((java.util.Map) this.A01).get(myh.A00);
                    Function1 function5 = c3175Lop4.A09;
                    csz.A0q(drawable3, zA1Q3 ? 1 : 0);
                    csz.A0f(r11);
                    csz.A0h(function5);
                    C2959LlL c2959LlL = new C2959LlL();
                    c2959LlL.A03 = m4n;
                    c2959LlL.A00 = drawable3;
                    c2959LlL.A01 = r11;
                    c2959LlL.A02 = r12;
                    c2959LlL.A04 = function5;
                    obj3 = c2959LlL;
                }
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj3;
            case 11:
                Context context = (Context) obj;
                C4843Mca c4843Mca = (C4843Mca) obj2;
                csz.A0n(context);
                csz.A0o(c4843Mca);
                FragmentActivity fragmentActivityA00 = 1QE.A00(context);
                String str17 = null;
                FragmentActivity fragmentActivity = fragmentActivityA00 instanceof FragmentActivity ? fragmentActivityA00 : null;
                InterfaceC6707NSb interfaceC6707NSb = (InterfaceC6707NSb) this.A01;
                C4713MaP c4713MaP = (C4713MaP) this.A02;
                C5309Mm7 c5309Mm7 = (C5309Mm7) this.A03;
                C6403NEb c6403NEb = (C6403NEb) this.A00;
                if (c6403NEb != null && (str17 = c6403NEb.A0K) == null) {
                    str17 = c6403NEb.A0M;
                }
                AbstractC4995Mf4.A00(context, fragmentActivity, interfaceC6707NSb, c4713MaP, c4843Mca, str17, c5309Mm7);
                break;
            case 12:
                String str18 = (String) obj;
                MQ9 mq9 = (MQ9) obj2;
                csz.A0q(mq9, 1);
                Function0 function6 = (Function0) this.A02;
                if (function6.invoke() != null) {
                    18l.A0M(this.A01).BA3(72341384003002901L);
                }
                5MI r13 = mq9.A02;
                5MI r15 = 5MI.A03;
                InterfaceC6738NTg interfaceC6738NTg = (InterfaceC6738NTg) this.A03;
                if (r13 != r15) {
                    7HZ r16 = (7HZ) this.A00;
                    String str19 = (String) function6.invoke();
                    String str20 = mq9.A07;
                    long j4 = mq9.A00;
                    long j5 = mq9.A01;
                    N50 n50 = (N50) interfaceC6738NTg;
                    csz.A0f(str20);
                    int i7 = str19 != null ? 82 : 98;
                    C1776LEo c1776LEo = new C1776LEo();
                    c1776LEo.A07("local_call_id", str19);
                    C1775LEn c1775LEn = new C1775LEn();
                    c1775LEn.A07("id", str20);
                    c1775LEn.A07("category", str18);
                    c1775LEn.A06(18j.A00(291), Long.valueOf(j4));
                    c1775LEn.A06("relative_position", Long.valueOf(j5));
                    c1776LEo.A02(c1775LEn, "conversation_starter");
                    N50.A00(r16, null, c1776LEo, n50, "conversation_starter", null, 1, i7, Integer.MIN_VALUE);
                } else {
                    boolean zA1T = 001.A1T(function6.invoke());
                    0K2 r17 = ((N50) interfaceC6738NTg).A00.A5Z("messenger_contextual_awareness_impression");
                    if (r17.isSampled()) {
                        4HW.A1L(r17, "action_type", 1);
                        4HW.A1L(r17, "view_name", zA1T ? 82 : 98);
                        AbstractC1601L6u.A1M(7HZ.A0D, r17);
                    }
                }
                break;
            default:
                return null;
        }
        return Unit.INSTANCE;
    }
}
