package X;

import android.animation.TimeAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannedString;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent;
import com.facebook.presence.status.data.model.StatusElementModel$StatusAudioElementModel;
import com.meta.metaai.shared.litho.ui.coreux.text.MetaAIRichTextComponentV2;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NKy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6524NKy extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6524NKy(int i, Object obj, Object obj2, boolean z) {
        super(0);
        this.$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = z;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:166:0x036e  */
    /* JADX WARN: Code duplicated, block: B:202:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:213:0x0422 A[PHI: r1
      0x0422: PHI (r1v18 kotlin.jvm.functions.Function1) = (r1v17 kotlin.jvm.functions.Function1), (r1v20 kotlin.jvm.functions.Function1) binds: [B:209:0x0414, B:206:0x0403] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x0111  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v20, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object] */
    public /* bridge */ /* synthetic */ Object invoke() throws JSONException, 0S4, 0Up {
        C5711MuJ c5711MuJ;
        int length;
        Rr9 rr9;
        Function1 function1;
        String str;
        Function0 function0;
        5yS r2;
        long j;
        boolean z;
        5yS r3;
        long j2;
        Object obj;
        Object objA0z;
        List list;
        1nX r4;
        Object obj2;
        CharSequence charSequence;
        MPK mpk;
        MPK[] mpkArr;
        boolean z2;
        switch (this.$t) {
            case 0:
                001.A07().post(new RunnableC6323NAy((C3186Lp0) this.A01, (2Gk) this.A00, this.A02));
                return C6566NMo.A00(4);
            case TonePalette.NEUTRAL /* 1 */:
                if (this.A02) {
                    C3341LrV c3341LrV = (C3341LrV) this.A01;
                    TimeAnimator timeAnimator = c3341LrV.A00;
                    timeAnimator.setTimeListener(new C5350Mmu(c3341LrV, (1PX) this.A00));
                    0Hq.A00(timeAnimator);
                }
                return Fv3.A0K(C6557NMf.A02(this.A01, 58));
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                2Vu r1 = (2Vu) this.A00;
                if (false == 4HX.A1X(r1) || !this.A02) {
                    return null;
                }
                r1.A01();
                return null;
            case 3:
                if (Fv7.A1a((2np) this.A00)) {
                    return null;
                }
                NOI.A00((2Vu) this.A01, 0, this.A02);
                return null;
            case 4:
                if (!this.A02 || (c5711MuJ = (C5711MuJ) this.A00) == null) {
                    return null;
                }
                C3627Lw9 c3627Lw9 = (C3627Lw9) this.A01;
                boolean z3 = (c3627Lw9.A05 || c3627Lw9.A06 || c3627Lw9.A03.A11) ? false : true;
                1PX r5 = c3627Lw9.A01;
                csz.A0o(r5);
                if (z3) {
                    Float[] fArr = c5711MuJ.A03;
                    csz.A0n(fArr);
                    length = fArr.length - 1;
                } else {
                    length = 0;
                }
                c5711MuJ.A00 = length;
                r5.A01.add(c5711MuJ);
                c5711MuJ.FF7(r5);
                return C6569NMr.A00(r5, c5711MuJ, 157);
            case 5:
                return this.A02 ? new 1PX(((Function1) this.A01).invoke(((1PX) this.A00).A00)) : new C2599LfW(new NCV((Function1) this.A01), (1PX) this.A00);
            case 6:
                2np r6 = (2np) this.A01;
                if (Fv7.A1a(r6) && !this.A02 && (rr9 = (Rr9) this.A00) != null) {
                    rr9.A09(false);
                }
                AbstractC1601L6u.A1Q(r6, this.A02);
                return Fv3.A0K(L75.A04(95));
            case 7:
                function1 = ((C3628LwA) this.A01).A0E;
                if (this.A02) {
                    str = null;
                } else {
                    str = ((C2444LcB) this.A00).A0E;
                }
                function1.invoke(str);
                return Unit.INSTANCE;
            case 8:
                function1 = ((C3628LwA) this.A01).A0I;
                if (this.A02) {
                    str = null;
                } else {
                    str = ((C2453LcK) this.A00).A03;
                }
                function1.invoke(str);
                return Unit.INSTANCE;
            case 9:
                C3563Lv6 c3563Lv6 = (C3563Lv6) this.A01;
                Function0 function2 = c3563Lv6.A05;
                if (function2 == null || 18m.A1b(function2)) {
                    C4356MMg c4356MMg = c3563Lv6.A01;
                    if (c4356MMg != null) {
                        Dhi.A1G(false, c4356MMg.A03);
                    }
                    if (!this.A02 && (function0 = c3563Lv6.A06) != null) {
                        function0.invoke();
                    }
                    C5292Mlm c5292Mlm = (C5292Mlm) this.A00;
                    c5292Mlm.A0X = false;
                    if (c5292Mlm.A0V) {
                        c5292Mlm.A06();
                    } else {
                        c5292Mlm.A0S = false;
                        c5292Mlm.A06 = 7tW.A0j;
                        EnumC4095MBp enumC4095MBp = (EnumC4095MBp) c5292Mlm.A0J.getValue();
                        MS1 ms1 = MS1.$redex_init_class;
                        int iOrdinal = enumC4095MBp.ordinal();
                        if (iOrdinal == 0 || iOrdinal == 3) {
                            C5292Mlm.A01(c5292Mlm);
                        } else if (iOrdinal == 1) {
                            c5292Mlm.A06();
                        } else {
                            if (iOrdinal != 2) {
                                throw 18k.A1A();
                            }
                            c5292Mlm.A04();
                            Dhh.A1I(c5292Mlm.A0J, EnumC4095MBp.PAUSED);
                            StatusElementModel$StatusAudioElementModel statusElementModel$StatusAudioElementModel = c5292Mlm.A05;
                            if (statusElementModel$StatusAudioElementModel != null) {
                                C5292Mlm.A03(c5292Mlm, statusElementModel$StatusAudioElementModel);
                            }
                            NotesMusicGrootComponent.Companion.A00(c5292Mlm.A07, c5292Mlm.A09);
                        }
                    }
                } else {
                    Function0 function3 = c3563Lv6.A07;
                    if (function3 != null) {
                        function3.invoke();
                    }
                }
                return Unit.INSTANCE;
            case 10:
                if (this.A02) {
                    19I.A0H((19I) this.A00);
                    FbUserSession fbUserSession = ((C3607Lvo) this.A01).A02;
                    0ry r0 = (0ry) AbstractC1600L6t.A0y();
                    boolean zA1Q = 18m.A1Q(fbUserSession, r0);
                    int iOrdinal2 = r0.ordinal();
                    if (iOrdinal2 == zA1Q) {
                        r2 = 1B2.A06();
                        j = 72342728338911415L;
                    } else if (iOrdinal2 == 0) {
                        r2 = 1B2.A06();
                        j = 72342522187886089L;
                    } else {
                        z = false;
                    }
                    z = true;
                    if (!18k.A1Y(r2, j)) {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 11:
                if (this.A02) {
                    z = false;
                } else {
                    19I.A0H((19I) this.A00);
                    FbUserSession fbUserSession2 = ((C3607Lvo) this.A01).A02;
                    0ry r7 = (0ry) AbstractC1600L6t.A0y();
                    boolean zA1Q2 = 18m.A1Q(fbUserSession2, r7);
                    int iOrdinal3 = r7.ordinal();
                    if (iOrdinal3 == zA1Q2) {
                        r3 = 1B2.A06();
                        j2 = 72342728337862829L;
                    } else if (iOrdinal3 == 0) {
                        r3 = 1B2.A06();
                        j2 = 72342522186640894L;
                    } else {
                        z = false;
                    }
                    z = true;
                    if (!18k.A1Y(r3, j2)) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case 12:
                if (this.A02) {
                    ((QSE) this.A00).A0C((Function1) this.A01);
                }
                return Unit.INSTANCE;
            case 13:
                if (this.A02) {
                    ((QSE) this.A00).A0D((Function1) this.A01);
                }
                return Unit.INSTANCE;
            case 14:
                if (!this.A02) {
                    return null;
                }
                Function0 function4 = (Function0) this.A00;
                Function0 function5 = (Function0) this.A01;
                csz.A0n(function4);
                csz.A0o(function5);
                C5525MrI c5525MrI = new C5525MrI();
                c5525MrI.A00 = function4;
                c5525MrI.A01 = function5;
                obj = c5525MrI;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 15:
                return new T4r((Drawable) this.A00, ((C3004Lm4) this.A01).A00, this.A02);
            case 16:
                Object obj3 = this.A00;
                C1612L7f c1612L7fA03 = C1612L7f.A03(obj3, 8);
                NPO npo = new NPO(1, this.A01, obj3, this.A02);
                LA6 la6 = new LA6();
                la6.A00 = c1612L7fA03;
                la6.A01 = npo;
                obj = la6;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return obj;
            case 17:
                1PX r8 = ((GZl) this.A01).A08;
                objA0z = this.A00;
                if (r8 != null) {
                    return new T4r((Drawable) objA0z, 001.A00(r8.A00), this.A02);
                }
                return objA0z;
            case 18:
                M8S m8s = new M8S();
                boolean z4 = this.A02;
                InterfaceC6672NQs interfaceC6672NQs = (InterfaceC6672NQs) this.A00;
                N5W n5w = (N5W) this.A01;
                if (z4) {
                    interfaceC6672NQs = null;
                }
                m8s.A00 = interfaceC6672NQs;
                m8s.A01 = n5w;
                return m8s;
            case 19:
                if (this.A02) {
                    C3590LvX.A05((InterfaceC6994NbN) this.A00);
                    Fv3.A1X(this.A01);
                }
                return Unit.INSTANCE;
            case 20:
                return Fv3.A0K(new C6524NKy(19, this.A00, this.A01, this.A02));
            case 21:
                if (!this.A02 || !(this.A00 instanceof C6150N3y)) {
                    return null;
                }
                AbstractC4951MeL.A00(C6135N3j.A00, ((Lg8) this.A01).A00);
                return null;
            case 22:
                if (!this.A02 || (list = (List) this.A00) == null) {
                    return null;
                }
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (!(it.next() instanceof N3T)) {
                            return null;
                        }
                    }
                }
                AbstractC4951MeL.A00(C6133N3h.A00, ((Lg8) this.A01).A00);
                return null;
            case 23:
                C3595Lvc c3595Lvc = (C3595Lvc) this.A01;
                List list2 = (List) this.A00;
                boolean z5 = this.A02;
                boolean z6 = c3595Lvc.A07;
                if (list2 == null) {
                    return null;
                }
                int i = 0;
                if (z6) {
                    r4 = 39B.A05();
                    int size = list2.size();
                    while (i < size) {
                        M7C m7c = (M7C) list2.get(i);
                        csz.A0n(m7c);
                        M73 m73 = new M73();
                        m73.A00 = m7c;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        r4.add(m73);
                        if (i < 18k.A0C(list2)) {
                            r4.add(M74.A00);
                        }
                        i++;
                    }
                } else {
                    int size2 = z5 ? list2.size() : 3;
                    r4 = 39B.A05();
                    while (i < size2) {
                        if (i < list2.size()) {
                            M7C m7c2 = (M7C) list2.get(i);
                            csz.A0n(m7c2);
                            M73 m74 = new M73();
                            m74.A00 = m7c2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            obj2 = m74;
                        } else {
                            obj2 = M75.A00;
                        }
                        r4.add(obj2);
                        if (i < size2 - 1) {
                            r4.add(M74.A00);
                        }
                        i++;
                    }
                }
                return 39B.A07(r4);
            case 24:
                1Pm.A00();
                return Fv3.A0K(C6563NMl.A03(this.A00, 168));
            case 25:
                if (this.A02) {
                    2Vu r9 = (2Vu) this.A00;
                    NOI.A00(r9, 16, !4HX.A1X(r9));
                }
                return Unit.INSTANCE;
            case 26:
                C3543Lum c3543Lum = (C3543Lum) this.A01;
                C4023M8u.A05.A00((Context) this.A00, new C4790Mbh(c3543Lum.A00, new C4791Mbi(c3543Lum.A02, c3543Lum.A03, C6567NMp.A08(134), c3543Lum.A04), null, this.A02));
                return Unit.INSTANCE;
            case 27:
                C3614Lvv c3614Lvv = (C3614Lvv) this.A01;
                Integer num = c3614Lvv.A05;
                if (num != null) {
                    SpannedString spannedString = (SpannedString) this.A00;
                    int length2 = spannedString.length();
                    int iIntValue = num.intValue();
                    if (length2 > iIntValue) {
                        csz.A0n(spannedString);
                        charSequence = AbstractC4552MUd.A00(spannedString, iIntValue, true).A00;
                    } else {
                        charSequence = (SpannedString) this.A00;
                    }
                } else {
                    charSequence = (SpannedString) this.A00;
                }
                return new SpannedString(AbstractC5273Mkz.A02(charSequence, c3614Lvv.A02.A0j, this.A02));
            case 28:
                return SpannedString.valueOf(AbstractC5273Mkz.A02((SpannedString) this.A00, ((MetaAIRichTextComponentV2) this.A01).A02.A0j, this.A02));
            case 29:
                return AbstractC5273Mkz.A02(((C3290Lqg) this.A00).A00, ((C2820Lj6) this.A01).A02, this.A02);
            default:
                if (!this.A02) {
                    return QJa.A00;
                }
                C5159Mhy c5159Mhy = (C5159Mhy) this.A00;
                String str2 = c5159Mhy.A07;
                MPK mpk2 = null;
                if (str2 != null) {
                    String strA0W = 0SF.A0W("caption_user_", c5159Mhy.A01);
                    Integer num2 = 0Rv.A00;
                    QJa qJa = QJa.A00;
                    mpk = new MPK();
                    mpk.A01 = strA0W;
                    mpk.A00 = num2;
                    mpk.A02 = str2;
                    mpk.A03 = qJa;
                    mpk.A04 = qJa;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    mpk = null;
                }
                String str3 = c5159Mhy.A03;
                if (str3 != null) {
                    String strA0W2 = 0SF.A0W("caption_bot_", c5159Mhy.A00);
                    Integer num3 = 0Rv.A01;
                    List list3 = c5159Mhy.A08;
                    QJa qJa2 = QJa.A00;
                    mpk2 = new MPK();
                    mpk2.A01 = strA0W2;
                    mpk2.A00 = num3;
                    mpk2.A02 = str3;
                    mpk2.A03 = list3;
                    mpk2.A04 = qJa2;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                Integer num4 = c5159Mhy.A02;
                int iIntValue2 = num4 == null ? -1 : num4.intValue();
                if (iIntValue2 == -1) {
                    mpkArr = new MPK[]{mpk, mpk2};
                } else if (iIntValue2 != 0) {
                    if (iIntValue2 != 1) {
                        throw 18k.A1A();
                    }
                    mpkArr = new MPK[]{mpk, mpk2};
                } else {
                    mpkArr = new MPK[]{mpk2, mpk};
                }
                List listA0L = 18r.A0L(mpkArr);
                C3573LvG c3573LvG = (C3573LvG) this.A01;
                objA0z = 001.A0z();
                for (Object obj4 : listA0L) {
                    int iIntValue3 = ((MPK) obj4).A00.intValue();
                    if (iIntValue3 == 0) {
                        z2 = c3573LvG.A05.A0I;
                    } else {
                        if (iIntValue3 != 1) {
                            throw 18k.A1A();
                        }
                        z2 = c3573LvG.A05.A05;
                    }
                    if (z2) {
                        objA0z.add(obj4);
                    }
                }
                return objA0z;
        }
    }
}
