package X;

import android.content.Context;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.presence.note.presentation.NoteEasterEggManager;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.NMc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C6554NMc extends Vuw implements Function0 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6554NMc(InterfaceC7004NbZ interfaceC7004NbZ, AbstractC1735LCe abstractC1735LCe, Function0 function0, 02y[] r5) {
        super(0);
        this.$t = 16;
        this.A04 = abstractC1735LCe;
        this.A01 = interfaceC7004NbZ;
        this.A03 = r5;
        this.A02 = null;
        this.A00 = function0;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:149:0x03be  */
    /* JADX WARN: Code duplicated, block: B:158:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:160:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:175:0x0410  */
    /* JADX WARN: Code duplicated, block: B:178:0x043b  */
    /* JADX WARN: Code duplicated, block: B:186:0x0448  */
    /* JADX WARN: Code duplicated, block: B:187:0x0451  */
    /* JADX WARN: Code duplicated, block: B:188:0x0455  */
    /* JADX WARN: Code duplicated, block: B:244:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:316:0x043e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Object invoke() throws 0S4, 0Up {
        int i;
        bkg bkgVar;
        boolean z;
        L9Q l9q;
        2bQ r20;
        1Vl r9;
        int iOrdinal;
        Object obj;
        Object obj2;
        Integer num;
        QqK qqK;
        int i2;
        boolean z2;
        QJa qJaA0z;
        C4415MOq c4415MOq;
        Object value;
        String str;
        String str2;
        switch (this.$t) {
            case 0:
                AbstractC1830LGw abstractC1830LGw = (AbstractC1830LGw) this.A04;
                1PS r2 = ((LH3) abstractC1830LGw).A02;
                csz.A0n(r2);
                C1829LGv c1829LGv = new C1829LGv(r2);
                EnumC4090MBk enumC4090MBk = ((C4439MPo) this.A01).A02;
                if (enumC4090MBk == null) {
                    enumC4090MBk = EnumC4090MBk.LEVEL_3;
                }
                Resources resourcesA0A = AbstractC5347Mmr.A0A(abstractC1830LGw, enumC4090MBk, c1829LGv, r2);
                MZs mZs = new MZs();
                3DF r1 = (3DF) this.A02;
                mZs.A01 = r1 != null ? r1.A22() : null;
                mZs.A03 = 2JR.A08;
                c1829LGv.A02 = mZs;
                C5174MiE c5174MiEA0J = AbstractC5347Mmr.A0J(abstractC1830LGw, c1829LGv);
                if (c5174MiEA0J != null) {
                    AbstractC5347Mmr.A0N(resourcesA0A, abstractC1830LGw, c5174MiEA0J);
                } else {
                    c5174MiEA0J = C5174MiE.A00();
                    AbstractC5347Mmr.A0N(resourcesA0A, abstractC1830LGw, c5174MiEA0J);
                }
                c1829LGv.A0Z(c5174MiEA0J);
                MZs mZs2 = new MZs();
                3DF r3 = (3DF) this.A00;
                MZs mZsA0H = AbstractC5347Mmr.A0H(resourcesA0A, abstractC1830LGw, mZs2, c1829LGv, r3 != null ? r3.A22() : null);
                3DF r0 = (3DF) this.A03;
                mZsA0H.A00 = r0 != null ? r0.A22() : null;
                c1829LGv.A03 = mZsA0H;
                C5174MiE c5174MiEA00 = AbstractC1830LGw.A00(abstractC1830LGw, 0Rv.A0C, abstractC1830LGw.A0F);
                if (c5174MiEA00 != null) {
                    c1829LGv.A0F.A04(c5174MiEA00.A01());
                }
                return c1829LGv;
            case TonePalette.NEUTRAL /* 1 */:
                return Boolean.valueOf(8fL.A01().Aoh((Rect) null, (ContextChain) this.A01, (ViZ) null, ((LBE) this.A04).A03, (8fR) this.A03, (InterfaceC6733NTb) this.A02, this.A00));
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                2Vu r10 = (2Vu) this.A01;
                Object value2 = r10.getValue();
                C3142LoI c3142LoI = (C3142LoI) this.A04;
                if (!csz.areEqual(value2, c3142LoI.A07)) {
                    C6608NOf.A02((2Vu) this.A02, 31);
                    C6608NOf.A02((2Vu) this.A00, 32);
                    MLQ mlq = (MLQ) this.A03;
                    String str3 = c3142LoI.A07;
                    csz.A0q(str3, 1);
                    C4415MOq c4415MOq2 = mlq.A00;
                    if (!"".equals(c4415MOq2 != null ? c4415MOq2.A02 : null)) {
                        mlq.A00 = null;
                    }
                    String strA0H = 3C9.A0H(str3, " <pause>", "");
                    if (strA0H == null) {
                        strA0H = "";
                    }
                    if (strA0H == null) {
                        qJaA0z = QJa.A00;
                    } else {
                        qJaA0z = 001.A0z();
                        int i3 = 0;
                        while (true) {
                            int length = strA0H.length();
                            if (i3 < length) {
                                if (1Ss.A00(strA0H.charAt(i3))) {
                                    MNI mni = new MNI();
                                    mni.A00 = i3;
                                    mni.A01 = 300L;
                                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    qJaA0z.add(mni);
                                }
                                i3++;
                            } else {
                                MNI mni2 = new MNI();
                                mni2.A00 = length;
                                mni2.A01 = 300L;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                qJaA0z.add(mni2);
                            }
                        }
                    }
                    C4415MOq c4415MOq3 = mlq.A00;
                    if (c4415MOq3 != null) {
                        String str4 = c4415MOq3.A02;
                        int i4 = c4415MOq3.A00;
                        csz.A0n(str4);
                        c4415MOq = new C4415MOq();
                        c4415MOq.A02 = str4;
                        c4415MOq.A01 = str3;
                        c4415MOq.A00 = i4;
                        c4415MOq.A03 = qJaA0z;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        c4415MOq = new C4415MOq();
                        c4415MOq.A02 = "";
                        c4415MOq.A01 = str3;
                        c4415MOq.A00 = 0;
                        c4415MOq.A03 = qJaA0z;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                    mlq.A00 = c4415MOq;
                    if (c4415MOq.A00 >= 0) {
                        5Jf r4 = mlq.A02;
                        if (r4 == null || !r4.Dta()) {
                            mlq.A02 = 1G9.A05(new SU2(mlq, (5Bx) null), mlq.A01);
                        }
                    } else {
                        5Jf r5 = mlq.A02;
                        if (r5 != null) {
                            r5.AUe((CancellationException) null);
                        }
                        mlq.A02 = null;
                        Yoq yoq = mlq.A03;
                        do {
                            value = yoq.getValue();
                            C4415MOq c4415MOq4 = mlq.A00;
                            if (c4415MOq4 != null) {
                                str = c4415MOq4.A02;
                                str2 = c4415MOq4.A01;
                            } else {
                                str = null;
                                str2 = null;
                            }
                        } while (!yoq.AYl(value, new C5118MhI(str, str2, false)));
                        mlq.A00 = null;
                    }
                    r10.A04(C6610NOh.A03(c3142LoI, 140));
                }
                return C6566NMo.A00(109);
            case 3:
                Object obj3 = this.A00;
                if (obj3 instanceof FragmentActivity) {
                    Object obj4 = this.A01;
                    FbUserSession fbUserSession = (FbUserSession) this.A02;
                    ThreadKey threadKey = (ThreadKey) this.A03;
                    C5217Mjv.A00(fbUserSession, threadKey, new C6606NOd(0, obj3, obj4, this.A04, fbUserSession, threadKey));
                }
                return Unit.INSTANCE;
            case 4:
                1xf r6 = (1xf) this.A00;
                if (!r6.element) {
                    r6.element = true;
                    C5234MkE.A01 = false;
                    ViewGroup viewGroup = (ViewGroup) this.A01;
                    csz.A0p(viewGroup);
                    C5234MkE.A00(viewGroup);
                    ((ViewGroup) this.A02).removeView((View) this.A04);
                    ((Bitmap) this.A03).recycle();
                }
                return Unit.INSTANCE;
            case 5:
                Object obj5 = this.A02;
                1xf r7 = (1xf) this.A01;
                synchronized (obj5) {
                    if (!r7.element) {
                        z2 = true;
                        r7.element = true;
                    } else {
                        z2 = false;
                    }
                    break;
                }
                if (z2) {
                    4HW.A1R(this.A03);
                    ((Function1) this.A04).invoke(MBH.CANCELLED);
                    ((Future) this.A00).cancel(true);
                }
                return Unit.INSTANCE;
            case 6:
            case 9:
            default:
                ((Context) this.A00).getContentResolver().unregisterContentObserver((ContentObserver) this.A04);
                ((FbSharedPreferences) this.A03).G2B((5iC) this.A01, ((51b) this.A02).A00);
                return Unit.INSTANCE;
            case 7:
                ((Function1) this.A00).invoke(new cFC(0, this.A02, this.A01, this.A04, this.A03));
                return Unit.INSTANCE;
            case 8:
                C2760Li8 c2760Li8 = (C2760Li8) this.A04;
                2Vu r8 = (2Vu) this.A01;
                2np r11 = (2np) this.A02;
                C4633MXh.A00(r11, r8, 0Rv.A00, 18n.A01(c2760Li8.A01));
                62i r12 = (62i) this.A00;
                r12.A07(new C6606NOd(9, r12, r8, c2760Li8, r11, this.A03));
                return C1629L7w.A00(r12, 143);
            case 10:
                2Vu r13 = (2Vu) this.A00;
                if (4HX.A1X(r13) || (i2 = (qqK = (QqK) this.A04).A00) < 0 || i2 >= qqK.A0F.size()) {
                    REL rel = (REL) this.A03;
                    if (rel != null && (num = rel.A01) != null) {
                        62i r14 = (62i) this.A01;
                        Function1 function1 = (Function1) this.A02;
                        r14.A02(num.intValue(), 0);
                        if (function1 != null) {
                            function1.invoke(rel.A03.invoke());
                        }
                    }
                } else {
                    ((62i) this.A01).A02(qqK.A00, 0);
                    C6608NOf.A02(r13, 124);
                }
                return Unit.INSTANCE;
            case 11:
                if (Fv7.A1a((2np) this.A00)) {
                    return null;
                }
                if (Fv7.A1a((2np) this.A01) && !((C3532Lub) this.A04).A06) {
                    return null;
                }
                C3532Lub c3532Lub = (C3532Lub) this.A04;
                62i r15 = (62i) this.A02;
                int iA0C = AbstractC1602L6v.A0C((2np) this.A03);
                int iA03 = C3532Lub.A03(null, c3532Lub);
                if (iA03 == iA0C) {
                    return null;
                }
                C3532Lub.A04(r15, iA03);
                return null;
            case 12:
                return new C5733Muf((C4690MZx) this.A00, (2np) this.A02, (2np) this.A01, (C3532Lub) this.A04, (List) this.A03);
            case 13:
                Function0 function0 = (Function0) this.A02;
                if (function0 == null) {
                    return null;
                }
                Object obj6 = this.A03;
                Object obj7 = this.A01;
                Object obj8 = this.A00;
                Object obj9 = this.A04;
                csz.A0n(obj6);
                MLV mlv = new MLV();
                mlv.A02 = obj6;
                mlv.A01 = obj7;
                mlv.A00 = obj8;
                mlv.A03 = obj9;
                mlv.A04 = function0;
                obj2 = mlv;
                i = 0;
                obj = obj2;
                $StoreFenceHelper.DUMMY_VOLATILE = i;
                return obj;
            case 14:
                C3619Lw0 c3619Lw0 = (C3619Lw0) this.A04;
                2Vu r16 = (2Vu) this.A03;
                InterfaceC6744NTn interfaceC6744NTn = c3619Lw0.A0G;
                2Vu r17 = (2Vu) this.A02;
                C2408LbV c2408LbV = (C2408LbV) this.A00;
                NoteEasterEggManager noteEasterEggManager = (NoteEasterEggManager) ANS.A0j(this.A01);
                4aA r18 = c3619Lw0.A0C;
                8eU r19 = c3619Lw0.A06;
                MusicData musicData = c3619Lw0.A0F;
                Long lValueOf = musicData != null ? Long.valueOf(musicData.A01) : null;
                2lG r110 = c3619Lw0.A05;
                boolean zA1T = 001.A1T(c3619Lw0.A0B);
                boolean z3 = c3619Lw0.A0D.A0A;
                boolean z4 = c3619Lw0.A0N;
                if (lValueOf != null) {
                    r20 = 2bQ.A0V;
                } else if (zA1T) {
                    r20 = 2bQ.A0I;
                } else {
                    if (!z3) {
                        if (z4) {
                            r20 = 2bQ.A0k;
                        }
                        r9 = (1Vl) r16.getValue();
                        if (r9.isEmpty()) {
                            interfaceC6744NTn.ETD();
                        } else {
                            if (r9.A0U() == EnumC4094MBo.AddMusicCustomization && (r9.contains(EnumC4094MBo.AddTextEasterEgg) || !4HX.A1X(r17))) {
                                r9.removeLast();
                            }
                            EnumC4094MBo enumC4094MBo = (EnumC4094MBo) r9.removeLast();
                            L8W.A04(r16, r9, 167);
                            iOrdinal = enumC4094MBo.ordinal();
                            if (iOrdinal != 0) {
                                4ax.A0B(4aA.A00(r18), 29);
                                interfaceC6744NTn.ETD();
                            } else if (iOrdinal == 3) {
                                r17.A01();
                                interfaceC6744NTn.Eqz(null);
                                4aA.A01(MHC.ALBUM_ART_COLOR, (MHY) null, 2lG.A1c, r110, (JH0) null, r19, 2bL.A0N, 2bM.A0s, 2bQ.A0Y, r18, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (String) null);
                            } else {
                                if (iOrdinal == 1 && iOrdinal != 2) {
                                    throw 18k.A1A();
                                }
                                r17.A01();
                                interfaceC6744NTn.Eb5(null);
                                4aA.A01(MHC.EASTER_EGG, (MHY) null, 2lG.A1c, r110, (JH0) null, r19, 2bL.A0N, 2bM.A0s, 2bQ.A0Y, r18, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, String.valueOf(c2408LbV != null ? Long.valueOf(c2408LbV.A00) : null));
                                if (c2408LbV != null) {
                                    synchronized (noteEasterEggManager.A01) {
                                        noteEasterEggManager.A05.add(c2408LbV);
                                    }
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    r20 = 2bQ.A0T;
                }
                4aA.A04(2lG.A1c, r110, r19, 2bM.A0s, r20, r18, (Long) null, lValueOf);
                r9 = (1Vl) r16.getValue();
                if (r9.isEmpty()) {
                    interfaceC6744NTn.ETD();
                } else {
                    if (r9.A0U() == EnumC4094MBo.AddMusicCustomization) {
                        r9.removeLast();
                    }
                    EnumC4094MBo enumC4094MBo2 = (EnumC4094MBo) r9.removeLast();
                    L8W.A04(r16, r9, 167);
                    iOrdinal = enumC4094MBo2.ordinal();
                    if (iOrdinal != 0) {
                        4ax.A0B(4aA.A00(r18), 29);
                        interfaceC6744NTn.ETD();
                    } else if (iOrdinal == 3) {
                        if (iOrdinal == 1) {
                        }
                        r17.A01();
                        interfaceC6744NTn.Eb5(null);
                        4aA.A01(MHC.EASTER_EGG, (MHY) null, 2lG.A1c, r110, (JH0) null, r19, 2bL.A0N, 2bM.A0s, 2bQ.A0Y, r18, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, String.valueOf(c2408LbV != null ? Long.valueOf(c2408LbV.A00) : null));
                        if (c2408LbV != null) {
                            synchronized (noteEasterEggManager.A01) {
                                noteEasterEggManager.A05.add(c2408LbV);
                            }
                        }
                    } else {
                        r17.A01();
                        interfaceC6744NTn.Eqz(null);
                        4aA.A01(MHC.ALBUM_ART_COLOR, (MHY) null, 2lG.A1c, r110, (JH0) null, r19, 2bL.A0N, 2bM.A0s, 2bQ.A0Y, r18, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (Long) null, (String) null);
                    }
                }
                return Unit.INSTANCE;
            case 15:
                if (((1xf) this.A01).element) {
                    TextView textView = (TextView) this.A04;
                    L9R l9r = ((L9P) this.A00).A03;
                    if (l9r == null) {
                        throw 001.A0P();
                    }
                    textView.setKeyListener(l9r.A0H);
                }
                Object obj10 = ((1G5) this.A03).element;
                if (obj10 != null && (l9q = (L9Q) this.A02) != null) {
                    l9q.A00.remove(obj10);
                }
                return Unit.INSTANCE;
            case 16:
                Context contextRequireContext = ((Fragment) this.A04).requireContext();
                Object obj11 = this.A01;
                02y[] r21 = (02y[]) this.A03;
                Object[] objArrCopyOf = Arrays.copyOf(r21, r21.length);
                1Jx r22 = (1Jx) this.A02;
                Function0 function2 = (Function0) this.A00;
                csz.A0o(obj11);
                csz.A0q(objArrCopyOf, 2);
                02y r23 = 02y.A00(new 2CW(obj11.getClass()), obj11);
                ArrayList arrayListA10 = 001.A10(2);
                2pX.A00(objArrCopyOf, arrayListA10);
                02y[] r24 = (02y[]) arrayListA10.toArray(new 02y[AbstractC1600L6t.A0A(r23, arrayListA10)]);
                3Hi.A01(contextRequireContext);
                1Jx r25 = (1Jx) function2.invoke();
                C2696Lh6 c2696Lh6 = new C2696Lh6();
                c2696Lh6.A01 = r22;
                c2696Lh6.A00 = r25;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC1601L6u.A0Y(c2696Lh6, r24);
            case 17:
                2Vu r26 = (2Vu) this.A02;
                r26.A00();
                C2956LlI c2956LlI = (C2956LlI) this.A04;
                boolean z5 = c2956LlI.A03;
                C5283MlA c5283MlA = (C5283MlA) this.A01;
                if (z5) {
                    C5283MlA.A02("aymh_create_new_account");
                } else {
                    C5283MlA.A01(c5283MlA, "sign_up_button_clicked");
                }
                2Gk r27 = (2Gk) this.A03;
                C5090Mgp c5090Mgp = (C5090Mgp) this.A00;
                L7G l7gA03 = L7G.A03(r26, 142);
                c5090Mgp.A03(Fv3.A05(r27), c2956LlI.A01, c2956LlI.A02, l7gA03, L7M.A00(c5090Mgp, c2956LlI, r27, l7gA03, 36));
                return Unit.INSTANCE;
            case 18:
                C3156LoW c3156LoW = (C3156LoW) this.A04;
                int i5 = c3156LoW.A01;
                List list = (List) this.A03;
                int size = i5 < list.size() ? ((M4J) list.get(c3156LoW.A01)).A01.size() : 0;
                2Vu r28 = (2Vu) this.A01;
                if (Fv7.A04(r28) != c3156LoW.A01 || Fv7.A04((2Vu) this.A02) != size) {
                    ((2Vu) this.A00).A04(C6615NOm.A04(list, c3156LoW, 36));
                    C1612L7f.A04(r28, c3156LoW, 76);
                    L88.A00((2Vu) this.A02, size, 19);
                }
                return C6567NMp.A00(81);
            case 19:
                20X r29 = 1Rt.A02;
                1Rt r30 = Fv5.A0Q(r29, 100.0f);
                C3463LtT c3463LtT = (C3463LtT) this.A04;
                2Vu r31 = (2Vu) this.A01;
                2Gk r32 = (2Gk) this.A02;
                Object obj12 = this.A03;
                Object obj13 = this.A00;
                ArrayList arrayListA0z = 001.A0z();
                M4P m4p = c3463LtT.A04;
                String str5 = m4p.A07;
                arrayListA0z.add(new C3688Lx8(2QR.A05(Fv5.A0Q(r29, 100.0f), L82.A01(99), 0.0f), new C5158Mhx(str5, str5, m4p.A0A, null, 4HX.A1X(r31), false, false, false, true, false), C6567NMp.A08(92), C1664L9f.A03(obj13, obj12, 157), C6567NMp.A08(93), C6567NMp.A08(94), 4));
                arrayListA0z.add(AbstractC5199Mjb.A00(c3463LtT.A01, r32, m4p, c3463LtT.A08));
                return new 2JV(r30, (1S9) null, (1S9) null, (1S9) null, (2JS) null, (2JS) null, (2JR) null, (5tT) null, (String) null, arrayListA0z, false);
            case 20:
                ImagineCanvasParams imagineCanvasParams = (ImagineCanvasParams) this.A00;
                Function1 function3 = (Function1) this.A04;
                Function1 function4 = (Function1) this.A03;
                Function0 function5 = (Function0) this.A02;
                NRZ nrz = (NRZ) this.A01;
                C6567NMp c6567NMpA08 = C6567NMp.A08(145);
                18n.A19(imagineCanvasParams, function3);
                csz.A0f(function4);
                csz.A0g(function5);
                C3967M6l c3967M6l = new C3967M6l();
                HqE.A0x(c3967M6l, "fragment_props", imagineCanvasParams);
                c3967M6l.A04 = function3;
                c3967M6l.A03 = function4;
                c3967M6l.A02 = function5;
                c3967M6l.A01 = c6567NMpA08;
                ((M8N) c3967M6l).A00 = nrz;
                AbstractC5301Mlw.A01 = c3967M6l;
                return c3967M6l;
            case 21:
                Object obj14 = this.A00;
                NRZ nrz2 = (NRZ) this.A01;
                Function1 function6 = (Function1) this.A04;
                Function1 function7 = (Function1) this.A03;
                Function0 function8 = (Function0) this.A02;
                7Bs.A17(0, obj14, function6, function7);
                csz.A0h(function8);
                C4009M8g c4009M8g = new C4009M8g();
                HqE.A0x(c4009M8g, "fragment_props", obj14);
                c4009M8g.A04 = function6;
                c4009M8g.A03 = function7;
                c4009M8g.A02 = function8;
                c4009M8g.A01 = nrz2;
                return c4009M8g;
            case 22:
                C4836McS c4836McS = (C4836McS) this.A03;
                List list2 = c4836McS.A06;
                2Vu r111 = (2Vu) this.A01;
                C4447MPw c4447MPw = (C4447MPw) this.A00;
                2Gk r33 = (2Gk) this.A02;
                Object obj15 = this.A04;
                ArrayList arrayListA02 = 39B.A02(list2);
                int iA0B = 0;
                for (Object obj16 : list2) {
                    int i6 = iA0B + 1;
                    if (iA0B < 0) {
                        3Bc.A0L();
                        throw 0S4.createAndThrow();
                    }
                    C4447MPw c4447MPw2 = (C4447MPw) obj16;
                    boolean zA0q = 002.A0q(iA0B, c4836McS.A06.size() - 1);
                    String str6 = c4447MPw2.A06;
                    if (r111.getValue() == c4447MPw2.A02) {
                        z = c4447MPw2.A04.equals(c4447MPw != null ? c4447MPw.A04 : null);
                    }
                    long jA07 = AbstractC5346Mmq.A07(r33, MGT.A0i);
                    NMO nmo = new NMO(iA0B, 12, obj15, r111, c4447MPw2);
                    NOK nok = new NOK(obj15, iA0B, 12);
                    MGX mgx = null;
                    MGW mgw = MGW.A26;
                    MGX mgx2 = iA0B == 0 ? MGX.A2B : null;
                    if (zA0q) {
                        mgx = MGX.A2D;
                    }
                    MGX mgx3 = MGX.A2E;
                    MGX mgx4 = MGX.A2C;
                    MGX mgx5 = MGX.A2F;
                    MGX mgx6 = MGX.A2G;
                    20X r34 = 1Rt.A02;
                    C3166Log c3166Log = new C3166Log();
                    c3166Log.A0A = str6;
                    c3166Log.A00 = jA07;
                    c3166Log.A0D = z;
                    c3166Log.A0B = nmo;
                    c3166Log.A0C = nok;
                    c3166Log.A02 = null;
                    c3166Log.A03 = mgw;
                    c3166Log.A04 = mgx2;
                    c3166Log.A06 = mgx;
                    c3166Log.A07 = mgx3;
                    c3166Log.A05 = mgx4;
                    c3166Log.A08 = mgx5;
                    c3166Log.A09 = mgx6;
                    c3166Log.A01 = r34;
                    iA0B = AbstractC1600L6t.A0B(c3166Log, arrayListA02, i6);
                }
                return arrayListA02;
            case 23:
                ImagineEditCanvasParams imagineEditCanvasParams = (ImagineEditCanvasParams) this.A00;
                Function1 function9 = (Function1) this.A04;
                Function1 function10 = (Function1) this.A03;
                C6556NMe c6556NMeA02 = C6556NMe.A02(this.A02, 145);
                NRZ nrz3 = (NRZ) this.A01;
                18n.A19(imagineEditCanvasParams, function9);
                csz.A0f(function10);
                C3968M6m c3968M6m = new C3968M6m();
                HqE.A0x(c3968M6m, "fragment_props", imagineEditCanvasParams);
                c3968M6m.A06 = function9;
                c3968M6m.A05 = function10;
                c3968M6m.A04 = c6556NMeA02;
                ((M8N) c3968M6m).A00 = nrz3;
                MVY.A00 = c3968M6m;
                return c3968M6m;
            case 24:
                1PS r35 = ((2Gk) this.A03).A0D;
                Context context = r35.A0B;
                TextureView textureView = new TextureView(context);
                18l.A11(textureView, -1);
                AbstractC1600L6t.A1X(this.A02, textureView);
                bsr bsrVar = (InterfaceC6994NbN) this.A01;
                if (bsrVar != null) {
                    Context contextA03 = r35.A03();
                    InterfaceC6707NSb interfaceC6707NSb = ((C3590LvX) this.A04).A01;
                    csz.A0o(interfaceC6707NSb);
                    csz.A0f(bsrVar);
                    bcO bco = bsrVar.A00;
                    csz.A0f(bco);
                    bkgVar = new bkg();
                    bkgVar.A00 = contextA03;
                    bkgVar.A04 = interfaceC6707NSb;
                    bkgVar.A02 = bco;
                    List list3 = CrP.A05;
                    CuS cuS = new CuS();
                    cuS.A02 = "memu_onboarding";
                    bkgVar.A03 = cuS.A00();
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    bkgVar = null;
                }
                BMU bmu = new BMU("memu_onboarding");
                bmu.A00(BNd.A03, textureView);
                DCb dCbA00 = bDh.A00.A00(context, new BMV(bmu), bkgVar);
                AbstractC1600L6t.A1X(this.A00, dCbA00);
                C5807Mvr c5807Mvr = new C5807Mvr(bkgVar, (C3590LvX) this.A04);
                return Fv3.A0K(C6570NMs.A00(c5807Mvr, AbstractC1603L6w.A0U(dCbA00, c5807Mvr), 94));
            case 25:
                return new 2IM(Fv7.A0W(1Rt.A02), (2JS) null, (2JR) null, L8U.A00(this.A00, this.A01, this.A04, this.A02, 48));
            case 26:
                return Fv3.A0K(C6564NMm.A05(AbstractC1602L6v.A1Z(this.A01) ? 59 : 58));
            case 27:
                C6563NMl c6563NMlA03 = ((MOT) this.A02).A02 ? C6563NMl.A03(this.A04, 29) : null;
                Fragment fragment = (Fragment) this.A04;
                AbstractC5259Mkl.A00((1PS) this.A00, (C5110MhA) this.A01, fragment.requireContext().getString(2132035049), fragment.requireContext().getString(2132024510), fragment.requireContext().getString(2132019591), C6570NMs.A00(this.A03, fragment, 139), C6563NMl.A03(fragment, 30), null, null, null, c6563NMlA03, C1655L8w.A01(30), 1.0f, 0, 0, 8388659);
                return Unit.INSTANCE;
            case 28:
                C4289MJm c4289MJm = null;
                ArrayList arrayListA0z2 = 001.A0z();
                C5341Mml c5341Mml = (C5341Mml) this.A01;
                csz.A0n(c5341Mml.A0E.toString());
                CharSequence charSequence = c5341Mml.A0D;
                if (charSequence != null) {
                    charSequence.toString();
                }
                List<C4838McU> list4 = c5341Mml.A0F;
                NTI nti = (NTI) this.A04;
                1PS r36 = (1PS) this.A03;
                C5110MhA c5110MhA = (C5110MhA) this.A00;
                for (C4838McU c4838McU : list4) {
                    7HS r37 = c4838McU.A00;
                    if (r37 != null) {
                        nti.BuO(r37);
                        C6571NMt c6571NMt = new C6571NMt(r36, c4838McU, c5110MhA, 140);
                        C4289MJm c4289MJm2 = new C4289MJm();
                        c4289MJm2.A00 = c6571NMt;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z2.add(c4289MJm2);
                    }
                }
                C5161Mi0 c5161Mi0 = c5341Mml.A07;
                if (c5161Mi0 != null) {
                    Object obj17 = this.A02;
                    nti.BuO(c5161Mi0.A01);
                    C6570NMs c6570NMsA00 = C6570NMs.A00(obj17, c5161Mi0, 167);
                    c4289MJm = new C4289MJm();
                    c4289MJm.A00 = c6570NMsA00;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                MKU mku = new MKU();
                mku.A01 = arrayListA0z2;
                mku.A00 = c4289MJm;
                i = 0;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                C4728Mag c4728Mag = new C4728Mag();
                c4728Mag.A00 = mku;
                obj = c4728Mag;
                $StoreFenceHelper.DUMMY_VOLATILE = i;
                return obj;
            case 29:
                C5341Mml c5341Mml2 = (C5341Mml) this.A01;
                CharSequence charSequence2 = c5341Mml2.A0E;
                CharSequence charSequence3 = c5341Mml2.A0D;
                C5161Mi0 c5161Mi1 = c5341Mml2.A07;
                Integer num2 = null;
                if (c5161Mi1 != null) {
                    int iOrdinal2 = c5161Mi1.A01.ordinal();
                    num2 = (iOrdinal2 == 84 || iOrdinal2 == 83) ? 0Rv.A0N : iOrdinal2 != 76 ? 0Rv.A0Y : 0Rv.A01;
                }
                List<C4838McU> list5 = c5341Mml2.A0F;
                NTI nti2 = (NTI) this.A04;
                1PS r38 = (1PS) this.A03;
                C5110MhA c5110MhA2 = (C5110MhA) this.A00;
                ArrayList arrayListA0z3 = 001.A0z();
                for (C4838McU c4838McU2 : list5) {
                    7HS r39 = c4838McU2.A00;
                    if (r39 != null) {
                        String str7 = c4838McU2.A0A;
                        int iBuO = nti2.BuO(r39);
                        C6571NMt c6571NMt2 = new C6571NMt(r38, c4838McU2, c5110MhA2, 141);
                        C4774MbR c4774MbR = new C4774MbR();
                        c4774MbR.A01 = str7;
                        c4774MbR.A00 = iBuO;
                        c4774MbR.A02 = c6571NMt2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0z3.add(c4774MbR);
                    }
                }
                HAu hAu = new HAu(charSequence2, charSequence3, num2, arrayListA0z3, C6570NMs.A00(c5341Mml2, this.A02, 168), c5341Mml2.A08.equals(M9I.A00));
                C4729Mah c4729Mah = new C4729Mah();
                c4729Mah.A00 = hAu;
                obj2 = c4729Mah;
                i = 0;
                obj = obj2;
                $StoreFenceHelper.DUMMY_VOLATILE = i;
                return obj;
            case 30:
                ((2np) this.A02).A02();
                Handler handler = (Handler) this.A03;
                handler.removeCallbacks((Runnable) this.A01);
                Runnable runnable = (Runnable) this.A04;
                Runnable runnable2 = (Runnable) this.A00;
                handler.removeCallbacks(runnable);
                handler.removeCallbacks(runnable2);
                return Unit.INSTANCE;
            case 31:
                2np r40 = (2np) this.A02;
                r40.A01();
                return Fv3.A0K(new C6554NMc(30, this.A00, this.A01, this.A04, r40, this.A03));
            case 32:
                C3161Lob c3161Lob = (C3161Lob) this.A04;
                MGN mgn = c3161Lob.A09;
                C4855Mcm c4855Mcm = (C4855Mcm) this.A00;
                String strA0W = 18n.A0W("_", c4855Mcm.A02, 18m.A0m(mgn));
                String string = c3161Lob.A09.toString();
                MPH mph = (MPH) this.A01;
                if (mph != null) {
                    c4855Mcm = null;
                }
                C4818McA c4818McA = c3161Lob.A05;
                C6609NOg c6609NOgA01 = C6609NOg.A01(this.A03, 83);
                NMD nmdA00 = NMD.A00(this.A02, 56);
                csz.A0n(string);
                C4438MPn c4438MPn = new C4438MPn();
                c4438MPn.A00 = string;
                c4438MPn.A03 = c4855Mcm;
                c4438MPn.A04 = c4818McA;
                c4438MPn.A05 = mph;
                c4438MPn.A02 = c6609NOgA01;
                c4438MPn.A01 = nmdA00;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC4585MVk.A00.put(strA0W, c4438MPn);
                MJU.A00 = C4999Mf8.A00;
                return Fv3.A0K(new C6508NKh(strA0W, 9));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6554NMc(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        super(0);
        this.$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = obj4;
        this.A03 = obj5;
        this.A04 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6554NMc(ImagineCanvasParams imagineCanvasParams, NRZ nrz, Function0 function0, Function1 function1, Function1 function2, int i) {
        super(0);
        this.$t = i;
        this.A00 = imagineCanvasParams;
        if (20 - i != 0) {
            this.A01 = nrz;
            this.A04 = function1;
            this.A03 = function2;
            this.A02 = function0;
        } else {
            this.A04 = function1;
            this.A03 = function2;
            this.A02 = function0;
            this.A01 = nrz;
        }
    }
}
