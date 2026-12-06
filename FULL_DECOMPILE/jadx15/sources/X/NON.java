package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import app.hushmessenger.extension.TonePalette;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolRequest;
import com.meta.foa.linklauncher.FoaLinkLauncher;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository$generateImagesForRequest$1;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NON extends Vuw implements Function1 {
    public final int $t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NON(Object obj, Object obj2, String str, int i) {
        super(1);
        this.$t = i;
        this.A01 = obj;
        this.A02 = str;
        this.A00 = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x020f  */
    /* JADX WARN: Code duplicated, block: B:72:0x027e  */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        0dB r14;
        EnumC4230MHf enumC4230MHf;
        boolean z;
        Object value;
        C4836McS c4836McS;
        boolean z2;
        boolean z3;
        Object value2;
        M53 m53;
        C4708MaK c4708MaK;
        1PS r2;
        1Pz r1;
        String strA07;
        switch (this.$t) {
            case 0:
                Uic uic = (Uic) obj;
                csz.A0n(uic);
                String strA00 = uic.A00();
                int length = strA00.length();
                if (length != 2 || this.A02.length() != 1) {
                    if (length == 2 && this.A02.length() == 3) {
                        r2 = ((2Gk) this.A00).A0D;
                        r1 = ((C3131Lo7) this.A01).A06;
                        strA07 = 2aC.A07(strA00, 1);
                    } else {
                        ((C3131Lo7) this.A01).A01.setValue(strA00);
                    }
                    return Unit.INSTANCE;
                }
                r2 = ((2Gk) this.A00).A0D;
                r1 = ((C3131Lo7) this.A01).A06;
                strA07 = 0SF.A0b(strA00, "/");
                APp.A0B(r2, r1, strA07);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                EnumC4136MDf enumC4136MDf = (EnumC4136MDf) obj;
                csz.A0n(enumC4136MDf);
                JW7.A00((FbUserSession) this.A01, (1PS) this.A00, this.A02, enumC4136MDf.kind);
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                r14 = (0dB) obj;
                r14.A0B((EnumC4218MGt) this.A01, "current_surface");
                enumC4230MHf = EnumC4230MHf.CLEAR_ALL_CONFIRM;
                break;
            case 3:
                r14 = (0dB) obj;
                r14.A0B((EnumC4218MGt) this.A01, "current_surface");
                enumC4230MHf = EnumC4230MHf.DISMISS_CFL_WITHOUT_SAVING_ON_BACK_BUTTON_ALERT;
                break;
            case 4:
                r14 = (0dB) obj;
                r14.A0B((EnumC4218MGt) this.A01, "current_surface");
                enumC4230MHf = EnumC4230MHf.LEARN_MORE_CLICK;
                break;
            case 5:
                r14 = (0dB) obj;
                r14.A0B((EnumC4218MGt) this.A01, "current_surface");
                enumC4230MHf = EnumC4230MHf.SEARCH_BAR_TEXT_CHANGE;
                break;
            case 6:
                MQP mqp = (MQP) this.A01;
                C2488Lcw c2488Lcw = (C2488Lcw) this.A00;
                mqp.A01(c2488Lcw.A00, c2488Lcw.A0C, this.A02);
                return Unit.INSTANCE;
            case 7:
                C0S c0s = (C0S) obj;
                csz.A0n(c0s);
                C6648NPt c6648NPt = new 19T() { // from class: X.NPt
                    public Object get(Object obj2) {
                        return Integer.valueOf(((CallModel) obj2).inCallState);
                    }
                };
                C6627NOy c6627NOy = new C6627NOy(this.A01, this.A00, this.A02, 1);
                02k.A05("SubscriptionInitializerV3.selectProperty", 2142021901);
                try {
                    AbstractC1603L6w.A1O(c0s, AbstractC1603L6w.A0l(c0s.A02, CallModel.class), c6648NPt, new DCy(c6627NOy, 0));
                    int i = 1377518369;
                    return Unit.INSTANCE;
                } finally {
                    02k.A00(-1887990838);
                }
            case 8:
                String str = (String) obj;
                boolean z4 = false;
                csz.A0q(str, 0);
                C4339MLk c4339MLk = (C4339MLk) this.A00;
                FragmentActivity fragmentActivity = (FragmentActivity) c4339MLk.A08.get();
                if (fragmentActivity != null) {
                    FbUserSession fbUserSession = c4339MLk.A02;
                    ThreadKey threadKey = c4339MLk.A03;
                    String str2 = null;
                    MUO.A00(fragmentActivity, fragmentActivity, new N5A(c4339MLk, (M7F) this.A01, 3), new M9G(fbUserSession, null, new C5175MiF(4Sn.A00(threadKey), MCN.THREAD_DETERMINISTIC, new C5164Mi3(0.0f, 1535, false, true), str2, str2, str2, str, this.A02, 512127, z4, threadKey.A1L(), threadKey.A1I())));
                }
                return Unit.INSTANCE;
            case 9:
                C4356MMg c4356MMg = ((C3576LvJ) this.A01).A02;
                if (c4356MMg != null) {
                    String str3 = this.A02;
                    csz.A0n(str3);
                    if (Dhi.A1Y(c4356MMg.A03) && !Dhi.A1Y(c4356MMg.A04) && csz.areEqual(c4356MMg.A02.getValue(), str3)) {
                        ((MMI) this.A00).A00();
                    }
                }
                return Unit.INSTANCE;
            case 10:
                List list = (List) obj;
                csz.A0q(list, 0);
                String str4 = ((PsiToolRequest) this.A00).requestId;
                C5233MkC c5233MkC = (C5233MkC) this.A01;
                if (csz.areEqual(str4, c5233MkC.A06.A06)) {
                    C4719MaX c4719MaX = c5233MkC.A06;
                    c4719MaX.A08 = list;
                    C4719MaX.A00(c4719MaX);
                }
                boolean zA03 = c5233MkC.A05.A03(B5K.A0E);
                WeakReference weakReference = c5233MkC.A0C;
                if (weakReference != null && (c4708MaK = (C4708MaK) weakReference.get()) != null) {
                    c4708MaK.A01(this.A02, C5055Mg9.A00.A00(c5233MkC.A01, list), zA03);
                }
                c5233MkC.A0F = false;
                c5233MkC.A0A = null;
                C5233MkC.A00(c5233MkC);
                19I.A0D(c5233MkC.A04).markerPoint(544418043, c5233MkC.A00, "query_relevant_messages_end");
                return Unit.INSTANCE;
            case 11:
                C5289Mld c5289Mld = (C5289Mld) obj;
                csz.A0n(c5289Mld);
                C5289Mld c5289Mld2 = (C5289Mld) this.A00;
                return C5289Mld.A00(c5289Mld2.A01, c5289Mld2, c5289Mld, this.A02 != null ? C5335Mmf.A06(L82.A01(85), c5289Mld.A06, c5289Mld2.A06) : c5289Mld2.A06);
            case 12:
                C5289Mld c5289Mld3 = (C5289Mld) obj;
                csz.A0n(c5289Mld3);
                C5289Mld c5289Mld4 = (C5289Mld) this.A00;
                MEK mek = c5289Mld4.A01;
                i9f i9fVarA06 = this.A02 != null ? C5335Mmf.A06(L82.A01(88), c5289Mld3.A05, c5289Mld4.A05) : c5289Mld4.A05;
                C5138Mhd c5138Mhd = c5289Mld4.A02;
                String str5 = c5289Mld3.A04;
                gcE gce = c5289Mld3.A00;
                String str6 = c5289Mld3.A03;
                Yod yod = c5289Mld3.A06;
                csz.A0h(yod);
                csz.A0i(i9fVarA06);
                return new C5289Mld(gce, mek, c5138Mhd, str5, str6, yod, i9fVarA06);
            case 13:
                C5289Mld c5289Mld5 = (C5289Mld) obj;
                csz.A0n(c5289Mld5);
                C5289Mld c5289Mld6 = (C5289Mld) this.A00;
                MEK mek2 = c5289Mld6.A01;
                i9f i9fVarA07 = this.A02 != null ? C5335Mmf.A06(L82.A01(91), c5289Mld5.A05, c5289Mld6.A05) : c5289Mld6.A05;
                C5138Mhd c5138Mhd2 = c5289Mld6.A02;
                String str7 = c5289Mld5.A04;
                gcE gce2 = c5289Mld5.A00;
                String str8 = c5289Mld5.A03;
                Yod yod2 = c5289Mld5.A06;
                csz.A0h(yod2);
                csz.A0i(i9fVarA07);
                return new C5289Mld(gce2, mek2, c5138Mhd2, str7, str8, yod2, i9fVarA07);
            case 14:
                int iA00 = 001.A00(obj);
                CanvasCreationViewModel canvasCreationViewModel = (CanvasCreationViewModel) this.A01;
                String str9 = this.A02;
                Object obj2 = this.A00;
                if (!((canvasCreationViewModel.A0P && CanvasCreationViewModel.A05(canvasCreationViewModel, str9)) || canvasCreationViewModel.A05.A0T) || obj2 == EnumC4081MBb.CREATED) {
                    if (((C4836McS) canvasCreationViewModel.A0M.getValue()).A06.isEmpty()) {
                        CanvasCreationViewModel.A03(canvasCreationViewModel, str9);
                    }
                    Yoq yoq = canvasCreationViewModel.A0K;
                    C4778MbV c4778MbV = ((C4836McS) yoq.getValue()).A00;
                    boolean z5 = canvasCreationViewModel.A0N;
                    if (canvasCreationViewModel.A05.A0S) {
                        z = C5340Mmk.A05(canvasCreationViewModel.A01) ? false : true;
                    }
                    canvasCreationViewModel.A0H.AUe((CancellationException) null);
                    ImagineCanvasDataRepository imagineCanvasDataRepository = canvasCreationViewModel.A04;
                    csz.A0q(str9, 0);
                    Yoq yoq2 = imagineCanvasDataRepository.A07;
                    while (!yoq2.AYl(yoq2.getValue(), new C4778MbV(str9, QJa.A00, false))) {
                    }
                    MNU mnu = new MNU();
                    mnu.A01 = str9;
                    mnu.A00 = -1;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    canvasCreationViewModel.A0H = 1wa.A03(imagineCanvasDataRepository.A05, AbstractC1601L6u.A0h(new NIL(imagineCanvasDataRepository, null, 14), AbstractC1601L6u.A0g(new NIA(imagineCanvasDataRepository, null, 34), 2Cx.A01(new ImagineCanvasDataRepository$generateImagesForRequest$1(null, mnu, imagineCanvasDataRepository, null, iA00, z5, z)))));
                    do {
                        value = yoq.getValue();
                        c4836McS = (C4836McS) value;
                        z2 = c4836McS.A08;
                        if (!z2) {
                            z3 = str9.length() == 0;
                        }
                    } while (!yoq.AYl(value, C4836McS.A00(null, c4778MbV, c4836McS.A02, str9, c4836McS.A04, c4836McS.A05, c4836McS.A06, z2, z3, false, false, false)));
                } else {
                    Yoq yoq3 = canvasCreationViewModel.A0J;
                    do {
                        value2 = yoq3.getValue();
                        csz.A0n(str9);
                        m53 = new M53();
                        m53.A00 = str9;
                    } while (!AbstractC1600L6t.A1a(value2, m53, yoq3));
                }
                return Unit.INSTANCE;
            case 15:
                int iA01 = 001.A00(obj);
                String str10 = this.A02;
                ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) this.A00;
                csz.A0n(str10);
                Bundle bundleA06 = 001.A06();
                bundleA06.putString("prompt", str10);
                0Da.A02(bundleA06, imagineGeneratedMedia, "passthrough_image");
                bundleA06.putInt("number_of_images", iA01);
                AbstractC5296Mlq.A02(bundleA06, (AbstractC3907M3x) this.A01, M85.class, true);
                return Unit.INSTANCE;
            case 16:
                C5314MmH c5314MmH = (C5314MmH) obj;
                csz.A0n(c5314MmH);
                C5105Mh5 c5105Mh5 = (C5105Mh5) this.A00;
                String strA11 = c5105Mh5.A00;
                if (strA11 == null) {
                    strA11 = AbstractC1601L6u.A11(((MmD) this.A01).A00);
                }
                C5314MmH.A00(c5314MmH, strA11);
                c5314MmH.A02 = this.A02;
                c5314MmH.A06 = c5105Mh5.A01;
                return Unit.INSTANCE;
            case 17:
                6wj r4 = FoaLinkLauncher.A00;
                Context contextA06 = Fv3.A06(this.A00);
                C3608Lvp c3608Lvp = (C3608Lvp) this.A01;
                long j = C3608Lvp.A05;
                r4.A00(contextA06, c3608Lvp.A01, 0Rv.A0Y, 0Rv.A01, this.A02);
                return Unit.INSTANCE;
            default:
                ((fum) this.A01).invoke(this.A02, this.A00);
                return Unit.INSTANCE;
        }
        r14.A0B(enumC4230MHf, "event");
        r14.A0F("creation_session_id", this.A02);
        r14.A0B((3X9) this.A00, "ref");
        return r14;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NON(C5335Mmf c5335Mmf, C5289Mld c5289Mld, int i) {
        super(1);
        this.$t = i;
        this.A00 = c5289Mld;
        this.A02 = null;
        this.A01 = c5335Mmf;
    }
}
