package X;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.view.WindowManager;
import app.hushmessenger.extension.TonePalette;
import com.facebook.litho.ComponentTree;
import com.facebook.xapp.messaging.composer.expandable.event.ToggleInlineSearchBarEvent;
import com.meta.metaai.imagine.service.model.CreatorAttribution;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.L8k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1643L8k extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1643L8k(int i, Object obj, Object obj2, Object obj3, boolean z) {
        super(0);
        this.$t = i;
        this.A01 = obj3;
        this.A02 = obj2;
        this.A00 = obj;
        this.A03 = z;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0310  */
    public final Object invoke() {
        ANb aNb;
        1k7 r0;
        boolean z;
        int iA03;
        boolean z2;
        Object obj;
        ArrayList arrayListA02;
        switch (this.$t) {
            case 0:
                ANn aNn = (ANn) this.A02;
                Paint paint = aNn.A0I;
                if (ANn.A0A()) {
                    r0 = (1k7) this.A01;
                    aNb = (ANb) this.A00;
                    ANn.A09(r0, aNb.A02, aNn);
                    z = this.A03;
                    iA03 = ANn.A04(aNb, aNn, z);
                } else {
                    aNb = (ANb) this.A00;
                    r0 = (1k7) this.A01;
                    z = this.A03;
                    iA03 = ANn.A03(r0, aNb, z);
                }
                paint.setColor(iA03);
                boolean zA0B = ANn.A0A() ? aNn.A08 : ANn.A0B(r0, aNb.A02);
                int iRound = Math.round(ANn.A02(aNb, zA0B, z, aNn.A0A) * 255.0f);
                int iRound2 = Math.round(255.0f * ANn.A01(aNb, zA0B, z, aNn.A0A));
                aNn.setAlpha(iRound);
                ValueAnimator valueAnimator = aNn.A05;
                if (valueAnimator != null) {
                    valueAnimator.setIntValues(iRound, iRound2);
                }
                aNn.A06 = aNb;
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                if (this.A03) {
                    return new L95(1, this.A00, this.A01, this.A02);
                }
                return null;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                if (this.A03) {
                    return null;
                }
                Fv3.A1X(this.A02);
                C6608NOf.A02((2Vu) this.A01, 44);
                Fv3.A1X(this.A00);
                return null;
            case 3:
                Set setA1Z = QJb.A1Z((Iterable) this.A02);
                2Vu r1 = (2Vu) this.A01;
                if (!csz.areEqual(setA1Z, r1.getValue())) {
                    C6614NOl.A04(r1, setA1Z, 58);
                }
                if (!this.A03) {
                    return null;
                }
                C6608NOf.A02((2Vu) this.A00, 63);
                return null;
            case 4:
                C4664MYm c4664MYm = (C4664MYm) this.A00;
                if (this.A03) {
                    C3538Luh c3538Luh = (C3538Luh) this.A02;
                    Fuk fuk = C3538Luh.A07;
                    if (!c3538Luh.A01.A07) {
                        z2 = this.A01 != MC0.COMPLETE;
                    }
                }
                c4664MYm.A05 = z2;
                C4664MYm.A00(c4664MYm);
                return C1629L7w.A00(c4664MYm, 84);
            case 5:
                AhS.A00((View) this.A00, (WindowManager) ANS.A0j(this.A01), (AhS) this.A02, this.A03);
                return Unit.INSTANCE;
            case 6:
                if (!this.A03) {
                    Qqs.A09((Qkq) this.A01, (Qqs) this.A02, C1617L7k.A04(this.A00, 60));
                }
                return Unit.INSTANCE;
            case 7:
                1PS r3 = (1PS) this.A01;
                return ComponentTree.A04(C1640L8h.A04((Drawable) this.A00, (5Pd) this.A02, r3, this.A03), r3).A00();
            case 8:
                boolean z3 = this.A03;
                2Gk r2 = (2Gk) this.A01;
                List listA02 = z3 ? AbstractC5299Mlt.A02(r2, (List) this.A00, ((C3628LwA) this.A02).A08) : Collections.singletonList(02y.A00(2ZT.A0I(r2, 2132040544), this.A00));
                arrayListA02 = 39B.A02(listA02);
                Iterator it = listA02.iterator();
                while (it.hasNext()) {
                    02y r4 = 18k.A1B(it);
                    18l.A1P(r4.first, AbstractC5299Mlt.A01((List) r4.second), arrayListA02);
                }
                return arrayListA02;
            case 9:
                if (this.A03) {
                    return null;
                }
                2np r5 = (2np) this.A00;
                if (((CharSequence) Fv3.A0u(r5)).length() > 0) {
                    r5.A03("");
                    ((6QX) this.A02).A0E.invoke(((2Gk) this.A01).A0D, "");
                }
                5Hh r6 = ((6QX) this.A02).A0A;
                ToggleInlineSearchBarEvent toggleInlineSearchBarEvent = new ToggleInlineSearchBarEvent();
                toggleInlineSearchBarEvent.A00 = false;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                r6.Amc(toggleInlineSearchBarEvent);
                return null;
            case 10:
                RunnableC6317NAs runnableC6317NAs = new RunnableC6317NAs((2Vu) this.A01, (Set) this.A00);
                if (this.A03) {
                    ((Handler) this.A02).postDelayed(runnableC6317NAs, 350L);
                }
                return Fv3.A0K(new C1664L9f((Handler) this.A02, (Runnable) runnableC6317NAs, 140));
            case 11:
                if (!this.A03 || (obj = this.A01) == null || this.A00 == null) {
                    return null;
                }
                return C1664L9f.A00(obj, this.A02, 156);
            case 12:
                C3175Lop c3175Lop = (C3175Lop) this.A02;
                int size = c3175Lop.A0D.size();
                int i = c3175Lop.A01;
                if (i >= 0 && i < size && this.A03) {
                    2np r7 = (2np) this.A00;
                    if (Fv7.A1a(r7)) {
                        ((62i) this.A01).A02(c3175Lop.A01, c3175Lop.A02);
                        r7.A02();
                    }
                }
                return C6567NMp.A00(105);
            case 13:
                C3175Lop c3175Lop2 = (C3175Lop) this.A02;
                M4Q m4q = (M4Q) QJb.A13(c3175Lop2.A0E, c3175Lop2.A03);
                Iterator it2 = c3175Lop2.A0D.iterator();
                int i2 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i2 = -1;
                    } else if (!((MYH) it2.next()).A00.equals(m4q != null ? m4q.A03 : null)) {
                        i2++;
                    }
                }
                if (this.A03 && i2 > -1) {
                    2Vu r8 = (2Vu) this.A00;
                    if (Fv7.A04(r8) != c3175Lop2.A03) {
                        C1612L7f.A04(r8, c3175Lop2, 101);
                        ((62i) this.A01).A04(0Rv.A0C, i2, 0);
                    }
                }
                return C6567NMp.A00(106);
            case 14:
                C3055Lmt c3055Lmt = (C3055Lmt) this.A02;
                2Gk r9 = (2Gk) this.A01;
                NRY nry = (NRY) this.A00;
                boolean z4 = this.A03;
                1nX r10 = 39B.A05();
                int i3 = 0;
                if (nry instanceof N4S) {
                    if (z4) {
                        MB3 mb3 = c3055Lmt.A04;
                        csz.A0q(mb3, 1);
                        M5X m5x = new M5X(0, true);
                        m5x.A00 = mb3;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r10.add(m5x);
                    }
                    if (c3055Lmt.A06) {
                        r10.add(new M5W(1, true));
                    }
                    N4S n4s = (N4S) nry;
                    List list = n4s.A00.A00;
                    if (!list.isEmpty()) {
                        M5Y m5y = new M5Y(2, true);
                        m5y.A00 = list;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r10.add(m5y);
                    }
                    List<ImagineSuggestion> list2 = n4s.A01;
                    ArrayList arrayListA03 = 39B.A02(list2);
                    for (ImagineSuggestion imagineSuggestion : list2) {
                        int size2 = r10.size();
                        String str = imagineSuggestion.A05;
                        CreatorAttribution creatorAttribution = imagineSuggestion.A02;
                        MC4 mc4 = imagineSuggestion.A03;
                        boolean zA1W = 001.A1W(mc4, MC4.MEMU);
                        String strA0I = 2ZT.A0I(r9, 2132029392);
                        csz.A0n(str);
                        C3092LnU c3092LnU = new C3092LnU();
                        c3092LnU.A02 = str;
                        c3092LnU.A00 = creatorAttribution;
                        c3092LnU.A06 = zA1W;
                        c3092LnU.A05 = true;
                        c3092LnU.A07 = false;
                        c3092LnU.A03 = strA0I;
                        c3092LnU.A04 = null;
                        c3092LnU.A01 = mc4;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA03.add(Boolean.valueOf(r10.add(new C3936M5b(c3092LnU, imagineSuggestion, size2))));
                    }
                } else if (nry instanceof N4U) {
                    do {
                        r10.add(new C3936M5b(null, null, r10.size()));
                        i3++;
                    } while (i3 < 6);
                }
                return 39B.A07(r10);
            case 15:
                if (this.A03) {
                    C6613NOk.A05((2Vu) this.A00, this.A02, 149);
                }
                2Vu r11 = (2Vu) this.A01;
                C3176Loq c3176Loq = (C3176Loq) this.A02;
                C6613NOk.A05(r11, c3176Loq, 150);
                Function0 function0 = c3176Loq.A0C;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 16:
                if (!AbstractC1602L6v.A1Z(this.A00) || !this.A03) {
                    return null;
                }
                2np r12 = (2np) this.A01;
                if (Fv7.A1a(r12)) {
                    return null;
                }
                C3516LuL c3516LuL = (C3516LuL) this.A02;
                long j = C3516LuL.A04;
                c3516LuL.A01.A06();
                r12.A01();
                return null;
            case 17:
                ((2Vu) this.A00).A02((Object) null);
                long j2 = C3391LsJ.A0I;
                return Fv3.A0K(new C6563NMl(159));
            default:
                arrayListA02 = null;
                if (!this.A03 && this.A00 == 7HS.A1B) {
                    C3391LsJ c3391LsJ = (C3391LsJ) this.A02;
                    long j3 = C3391LsJ.A0I;
                    Iterator itA0i = Fv9.A0i(InterfaceC7019Nbo.class, c3391LsJ.A04);
                    while (itA0i.hasNext() && !Fv9.A1X(InterfaceC7019Nbo.class, itA0i)) {
                    }
                }
                return arrayListA02;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1643L8k(2Vu r2, C3391LsJ c3391LsJ, boolean z) {
        super(0);
        this.$t = 17;
        this.A00 = r2;
        this.A02 = c3391LsJ;
        this.A03 = z;
        this.A01 = null;
    }
}
