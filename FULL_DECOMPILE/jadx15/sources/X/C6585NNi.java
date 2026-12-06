package X;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.socialmessenger.creation.audience.model.AudienceType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NNi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6585NNi extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6585NNi(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        super(1);
        this.$t = i;
        this.A06 = obj5;
        this.A02 = obj3;
        this.A01 = obj;
        this.A05 = obj6;
        this.A03 = obj2;
        this.A00 = obj4;
        this.A04 = obj7;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        N1N n1n;
        Object obj2;
        MOD mod;
        switch (this.$t) {
            case TonePalette.NEUTRAL /* 1 */:
                1PO r1 = (1PO) obj;
                csz.A0n(r1);
                MotionEvent motionEventA00 = r1.A00();
                View viewA01 = r1.A01();
                return Boolean.valueOf(C3342LrW.A03((Handler) Fv4.A0k(this.A02), motionEventA00, viewA01, (MYN) Fv4.A0k(this.A01), (MY8) this.A04, ((2Gk) this.A05).A0D, (2np) this.A03, (Runnable) this.A00, true));
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
            default:
                1R2 r2 = (1R2) obj;
                csz.A0q(r2, 0);
                MotionEvent motionEventA01 = r2.A00();
                View viewA02 = r2.A01();
                return Boolean.valueOf(C3342LrW.A03((Handler) Fv4.A0k(this.A02), motionEventA01, viewA02, (MYN) Fv4.A0k(this.A01), (MY8) this.A04, ((2Gk) this.A05).A0D, (2np) this.A03, (Runnable) this.A00, false));
            case 3:
                1PO r3 = (1PO) obj;
                csz.A0n(r3);
                MotionEvent motionEventA02 = r3.A00();
                View viewA03 = r3.A01();
                return Boolean.valueOf(C3342LrW.A03((Handler) Fv4.A0k(this.A02), motionEventA02, viewA03, (MYN) Fv4.A0k(this.A01), (MY8) this.A04, ((2Gk) this.A05).A0D, (2np) this.A03, (Runnable) this.A00, true));
            case 4:
                csz.A0q(obj, 0);
                C3142LoI c3142LoI = (C3142LoI) this.A06;
                2Vu r5 = (2Vu) this.A04;
                C5118MhI c5118MhI = (C5118MhI) this.A05;
                XLx xLx = (XLx) this.A01;
                2Vu r12 = (2Vu) this.A03;
                2Vu r9 = (2Vu) this.A00;
                2Vu r8 = (2Vu) this.A02;
                20X r16 = 1Rt.A02;
                ArrayList arrayListA0z = 001.A0z();
                MOC moc = c3142LoI.A04;
                if (moc != null) {
                    FbUserSession fbUserSession = c3142LoI.A00;
                    ThreadKey threadKey = c3142LoI.A01;
                    Integer num = 0Rv.A01;
                    C1655L8w c1655L8wA01 = C1655L8w.A01(98);
                    csz.A0q(fbUserSession, 0);
                    C2984Llk c2984Llk = new C2984Llk();
                    c2984Llk.A00 = fbUserSession;
                    c2984Llk.A01 = threadKey;
                    c2984Llk.A02 = moc;
                    c2984Llk.A03 = num;
                    c2984Llk.A04 = c1655L8wA01;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c2984Llk);
                }
                MOC moc2 = c3142LoI.A03;
                if (moc2 != null) {
                    FbUserSession fbUserSession2 = c3142LoI.A00;
                    ThreadKey threadKey2 = c3142LoI.A01;
                    Integer num2 = 0Rv.A00;
                    C1655L8w c1655L8wA02 = C1655L8w.A01(98);
                    csz.A0q(fbUserSession2, 0);
                    C2984Llk c2984Llk2 = new C2984Llk();
                    c2984Llk2.A00 = fbUserSession2;
                    c2984Llk2.A01 = threadKey2;
                    c2984Llk2.A02 = moc2;
                    c2984Llk2.A03 = num2;
                    c2984Llk2.A04 = c1655L8wA02;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c2984Llk2);
                }
                if (4HX.A1X(r5) && (mod = c3142LoI.A05) != null) {
                    ThreadKey threadKey3 = c3142LoI.A01;
                    FbUserSession fbUserSession3 = c3142LoI.A00;
                    csz.A0f(fbUserSession3);
                    C2834LjK c2834LjK = new C2834LjK();
                    c2834LjK.A01 = threadKey3;
                    c2834LjK.A02 = mod;
                    c2834LjK.A00 = fbUserSession3;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(c2834LjK);
                }
                String str = c5118MhI.A00;
                if (str == null) {
                    str = "";
                }
                int iChL = c3142LoI.A02.ChL();
                1Rt r6 = 2H1.A02(r16);
                if (!4HX.A1X(r9)) {
                    xLx = null;
                }
                C6571NMt c6571NMtA02 = C6571NMt.A02(c5118MhI, r12, c3142LoI, 20);
                2Qs r4 = 2Qs.A08;
                C3551Luu c3551Luu = new C3551Luu();
                c3551Luu.A05 = str;
                c3551Luu.A00 = iChL;
                c3551Luu.A02 = r6;
                c3551Luu.A04 = xLx;
                c3551Luu.A03 = r4;
                c3551Luu.A01 = 45L;
                c3551Luu.A07 = true;
                c3551Luu.A06 = c6571NMtA02;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0z.add(c3551Luu);
                if (4HX.A1X(r12) && (n1n = c3142LoI.A06) != null) {
                    1Rt r7 = 2QR.A04(2QL.A04(Fv6.A0L(r16, 2J6.A0Z())), C6610NOh.A03(c3142LoI, 139));
                    if (4HX.A1X(r9)) {
                        C6608NOf.A02(r8, 30);
                    }
                    List list = n1n.A02;
                    if (list == null || list.isEmpty()) {
                        String str2 = n1n.A00;
                        boolean z = n1n.A04;
                        fum fumVar = n1n.A03;
                        C2877Lk1 c2877Lk1 = new C2877Lk1();
                        c2877Lk1.A01 = str2;
                        c2877Lk1.A03 = z;
                        c2877Lk1.A00 = r7;
                        c2877Lk1.A02 = fumVar;
                        obj2 = c2877Lk1;
                    } else {
                        List list2 = n1n.A01;
                        FbUserSession fbUserSession4 = c3142LoI.A00;
                        csz.A0g(fbUserSession4);
                        C2902LkQ c2902LkQ = new C2902LkQ();
                        c2902LkQ.A03 = list;
                        c2902LkQ.A00 = r7;
                        c2902LkQ.A02 = list2;
                        c2902LkQ.A01 = fbUserSession4;
                        obj2 = c2902LkQ;
                    }
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0z.add(obj2);
                }
                return new 2IP(r16, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            case 5:
                ((Jqk) 19I.A0F(((K33) this.A06).A00)).A00((Context) this.A01, (0YG) this.A03, (ThreadSummary) this.A05, new HqZ(this.A00, this.A04, 75), 001.A1V(obj));
                return Unit.INSTANCE;
            case 6:
                boolean zA1V = 001.A1V(obj);
                String str3 = ((QmS) this.A01).A06;
                Integer num3 = 0Rv.A01;
                List list3 = (List) this.A02;
                AudienceType audienceType = (AudienceType) this.A03;
                Object obj3 = this.A00;
                Object obj4 = this.A06;
                Object obj5 = this.A05;
                Object obj6 = this.A04;
                return new C3415Lsh(audienceType, num3, str3, list3, new C6524NKy(12, obj3, obj6, zA1V), new C6524NKy(13, obj3, obj5, zA1V), new NOS(1, obj3, obj4, obj5, obj6, zA1V), zA1V);
            case 7:
                Emo emo = (Emo) obj;
                csz.A0n(emo);
                List<Eap> list4 = (List) this.A06;
                Object obj7 = this.A00;
                Object obj8 = this.A03;
                Object obj9 = this.A05;
                Object obj10 = this.A04;
                Object obj11 = this.A02;
                Object obj12 = this.A01;
                for (Eap eap : list4) {
                    emo.A00(0SF.A0b("wallet-", eap.A05), "payment-method", XYn.A01(new Fkn(6, obj10, eap, obj7, obj11, obj8, obj12, obj9), -1165043582));
                }
                return Unit.INSTANCE;
        }
    }
}
