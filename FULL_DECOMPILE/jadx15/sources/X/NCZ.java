package X;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.facebook.dsp.core.ColorData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.linklauncher.FoaLinkLauncher;
import com.meta.metaai.imagine.cameraroll.model.CanvasCameraRollParams;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.feedback.model.FeedbackBadResultParams;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.voicecard.core.impl.fragment.VoiceCardFragment;
import java.util.BitSet;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class NCZ implements 5Vb, Sen {
    public final int $t;
    public final Object A00;

    public NCZ(Object obj, int i) {
        this.$t = i;
        this.A00 = obj;
    }

    public static C5168Mi7 A00(C5168Mi7 c5168Mi7, Function0 function0) {
        Vkp vkp = c5168Mi7.A06;
        MEJ mej = c5168Mi7.A07;
        int i = c5168Mi7.A01;
        Integer num = c5168Mi7.A0A;
        CdsBottomSheetDimmingBehaviour cdsBottomSheetDimmingBehaviour = c5168Mi7.A05;
        T1k t1k = c5168Mi7.A00;
        boolean z = c5168Mi7.A0C;
        boolean z2 = c5168Mi7.A0D;
        boolean z3 = c5168Mi7.A0F;
        boolean z4 = c5168Mi7.A0H;
        ColorData colorData = c5168Mi7.A04;
        ColorData colorData2 = c5168Mi7.A03;
        boolean z5 = c5168Mi7.A0E;
        T1k t1k2 = c5168Mi7.A02;
        boolean z6 = c5168Mi7.A0G;
        return new C5168Mi7(t1k, t1k2, colorData, colorData2, cdsBottomSheetDimmingBehaviour, vkp, mej, c5168Mi7.A08, c5168Mi7.A09, num, function0, i, z, z2, z3, z4, z5, z6, c5168Mi7.A0I);
    }

    public static void A01(MmD mmD) {
        C6209N6n c6209N6n = mmD.A0I().A03;
        if (c6209N6n != null) {
            c6209N6n.A03(new C6563NMl(c6209N6n, 144));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:263:0x08e8 A[PHI: r1
      0x08e8: PHI (r1v58 X.MmD) = (r1v145 X.MmD), (r1v146 X.MmD) binds: [B:262:0x08d1, B:271:0x0916] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:272:0x0918  */
    /* JADX WARN: Code duplicated, block: B:28:0x008d  */
    /* JADX WARN: Code duplicated, block: B:305:0x099a  */
    /* JADX WARN: Code duplicated, block: B:307:0x099e  */
    /* JADX WARN: Code duplicated, block: B:310:0x09a5  */
    /* JADX WARN: Code duplicated, block: B:318:0x09c6  */
    /* JADX WARN: Code duplicated, block: B:320:0x09cb  */
    /* JADX WARN: Code duplicated, block: B:322:0x09d0  */
    /* JADX WARN: Code duplicated, block: B:323:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:325:0x09f7  */
    /* JADX WARN: Code duplicated, block: B:329:0x0a05  */
    /* JADX WARN: Code duplicated, block: B:331:0x0a1f  */
    /* JADX WARN: Code duplicated, block: B:333:0x0a23  */
    /* JADX WARN: Code duplicated, block: B:336:0x0a3c  */
    /* JADX WARN: Code duplicated, block: B:339:0x0a43  */
    /* JADX WARN: Code duplicated, block: B:342:0x0a4a  */
    /* JADX WARN: Code duplicated, block: B:352:0x0a72  */
    /* JADX WARN: Code duplicated, block: B:354:0x0a77  */
    /* JADX WARN: Code duplicated, block: B:355:0x0a98  */
    /* JADX WARN: Code duplicated, block: B:357:0x0a9c  */
    /* JADX WARN: Code duplicated, block: B:358:0x0aa5  */
    /* JADX WARN: Code duplicated, block: B:360:0x0aad  */
    /* JADX WARN: Code duplicated, block: B:362:0x0ab1  */
    /* JADX WARN: Code duplicated, block: B:365:0x0abc  */
    /* JADX WARN: Code duplicated, block: B:368:0x0ac3  */
    /* JADX WARN: Code duplicated, block: B:371:0x0aca  */
    /* JADX WARN: Code duplicated, block: B:491:0x0e97  */
    /* JADX WARN: Code duplicated, block: B:69:0x0271  */
    /* JADX WARN: Code duplicated, block: B:71:0x0277  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21, types: [X.MGX] */
    /* JADX WARN: Type inference failed for: r12v19, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r9v19, types: [X.MGW] */
    public /* bridge */ /* synthetic */ Object emit(Object obj, 5Bx r43) throws 0S4, 0Up {
        C5140Mhf c5140MhfA02;
        C5140Mhf c5140MhfA03;
        C6024MzY c6024MzY;
        5Jf r0;
        5Jf r1;
        5Jf r2;
        boolean z;
        5Jf r3;
        C5316MmJ c5316MmJ;
        5Jf r4;
        5Jf r5;
        5Jf r6;
        ImagineMEmuParams imagineMEmuParams;
        C4357MMh c4357MMh;
        C5168Mi7 c5168Mi7A00;
        C6613NOk fvx;
        String str;
        Context context;
        String string;
        CharSequence charSequenceExpandTemplate;
        MmD mmD;
        MmD mmD2;
        Class cls;
        boolean z2;
        M6U m6u;
        C5316MmJ c5316MmJ2;
        Bundle bundle;
        boolean z3;
        int iA0T;
        View view;
        C6024MzY c6024MzYA0J;
        boolean z4;
        QJa qJaSingletonList;
        7HS r7;
        Function1 function1A03;
        MGY mgy;
        int i;
        switch (this.$t) {
            case 0:
                C4836McS c4836McS = (C4836McS) obj;
                M8A m8a = (M8A) this.A00;
                String string2 = m8a.requireContext().getString(18m.A1a(m8a.A01) ? 2132029374 : 2132029386);
                C4778MbV c4778MbV = c4836McS.A00;
                C5341Mml c5341MmlA0p = AbstractC1600L6t.A0p(m8a.A00);
                boolean z5 = c4836McS.A09;
                if (z5) {
                    qJaSingletonList = QJa.A00;
                } else {
                    Integer num = 0Rv.A01;
                    String str2 = c4836McS.A04;
                    if (str2 == null) {
                        str2 = string2;
                    }
                    if (c4778MbV == null || c4778MbV.A02) {
                        z4 = false;
                    } else {
                        List list = c4778MbV.A01;
                        if ((list instanceof Collection) && list.isEmpty()) {
                            z4 = false;
                        } else {
                            Iterator it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    z4 = false;
                                } else if (((C5243MkT) it.next()).A03 == num) {
                                    z4 = true;
                                }
                            }
                        }
                    }
                    qJaSingletonList = Collections.singletonList(new C4838McU(null, z4 ? MGY.A2b : MGY.A1M, z4 ? MGY.A2U : MGY.A1M, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, str2, num, str2, L7H.A02(m8a, 89), z4));
                }
                MGY mgy2 = MGY.A1a;
                if (z5) {
                    r7 = 7HS.A0v;
                    function1A03 = C6615NOm.A04(c4836McS, m8a, 49);
                    mgy = null;
                    i = 2132029181;
                } else {
                    r7 = 7HS.A11;
                    function1A03 = C1612L7f.A03(m8a, 144);
                    mgy = null;
                    i = 2132029188;
                }
                m8a.A0A(C5341Mml.A00(null, null, null, null, c5341MmlA0p, new C5161Mi0(r7, mgy2, mgy, mgy, mgy, MGV.A02, mgy, 0Rv.A00, function1A03, i), null, null, null, null, qJaSingletonList, null, 1073741631, 0L, false, false, false, false, false, false, false));
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL /* 1 */:
                AbstractC4267MIq abstractC4267MIq = (AbstractC4267MIq) obj;
                M8A m8a2 = (M8A) this.A00;
                if (abstractC4267MIq instanceof M53) {
                    String str3 = ((M53) abstractC4267MIq).A00;
                    C3967M6l c3967M6lA01 = C3967M6l.A01(m8a2);
                    N55 n55 = new N55(str3, m8a2, 0);
                    NRZ nrz = ((M8N) c3967M6lA01).A00;
                    if (nrz != null) {
                        Context contextRequireContext = c3967M6lA01.requireContext();
                        EnumC4242MHr enumC4242MHr = EnumC4242MHr.A04;
                        0V3 r8 = c3967M6lA01.A0B;
                        String str4 = AbstractC1600L6t.A0h(r8).A0N;
                        String str5 = AbstractC1600L6t.A0h(r8).A0B;
                        Integer num2 = 0Rv.A00;
                        AbstractC5294Mlo.A03(contextRequireContext, null, ((N4V) nrz).A00, new ImagineMEmuParams(enumC4242MHr, null, MB2.MODE_DEFAULT, null, num2, num2, null, str4, str5, null, null, null, QJa.A00, null, false, false, false, false, false, true, true, false, false, false, false, true), n55);
                    }
                } else if (abstractC4267MIq instanceof M52) {
                    C3967M6l c3967M6lA02 = C3967M6l.A01(m8a2);
                    C4840McX c4840McX = ((M52) abstractC4267MIq).A00;
                    NIY niyA13 = AbstractC1600L6t.A13(m8a2, 44);
                    csz.A0q(c4840McX, 0);
                    boolean z6 = c4840McX.A0F;
                    MGL mgl = c4840McX.A03;
                    MGL mgl2 = MGL.MEMU;
                    Integer num3 = z6 ? mgl == mgl2 ? 0Rv.A0N : 0Rv.A0C : mgl == mgl2 ? 0Rv.A01 : 0Rv.A00;
                    String str6 = c4840McX.A0C;
                    String str7 = c4840McX.A04;
                    String str8 = c4840McX.A06;
                    02y r9 = c4840McX.A0E;
                    EditCanvasMediaParams editCanvasMediaParams = new EditCanvasMediaParams(null, null, num3, (Integer) r9.first, (Integer) r9.second, str6, str7, str8, c4840McX.A0A, c4840McX.A09, null, null, QJa.A00);
                    0V3 r10 = c3967M6lA02.A0B;
                    ImagineSource imagineSource = AbstractC1600L6t.A0h(r10).A06;
                    String str9 = AbstractC1600L6t.A0h(r10).A0N;
                    4So r14 = AbstractC1600L6t.A0h(r10).A02;
                    String str10 = AbstractC1600L6t.A0h(r10).A0O;
                    boolean z7 = AbstractC1600L6t.A0h(r10).A0c;
                    boolean z8 = AbstractC1600L6t.A0h(r10).A0U;
                    boolean z9 = AbstractC1600L6t.A0h(r10).A0e;
                    boolean z10 = AbstractC1600L6t.A0h(r10).A0d;
                    boolean z11 = AbstractC1600L6t.A0h(r10).A0b;
                    String strA0f = 18l.A0f();
                    ImagineEditCanvasParams imagineEditCanvasParams = new ImagineEditCanvasParams(r14, MEJ.Default, editCanvasMediaParams, imagineSource, new MetaAILoggingParams(EnumC4229MHe.MISC, r14, null, strA0f, str9, null, null, null, null, null, null, null, null, null), null, strA0f, str9, null, str10, null, null, null, null, null, null, null, z10, z9, true, z8, z7, true, false, z11, false, false);
                    N52 n52 = new N52(niyA13, 7);
                    C1612L7f c1612L7fA03 = C1612L7f.A03(n52, 146);
                    NRZ nrz2 = ((M8N) c3967M6lA02).A00;
                    if (nrz2 != null) {
                        Context contextRequireContext2 = c3967M6lA02.requireContext();
                        N4V n4v = (N4V) nrz2;
                        if (imagineEditCanvasParams.A0N) {
                            c6024MzYA0J = c3967M6lA02.A0J();
                            if (c6024MzYA0J != null) {
                                AbstractC1648L8p.A02(T1k.A03, VNL.A00, L7G.A00(c6024MzYA0J, imagineEditCanvasParams, C6571NMt.A02(c1612L7fA03, imagineEditCanvasParams, c3967M6lA02, 96)), c6024MzYA0J);
                            }
                        } else {
                            AbstractC5294Mlo.A01(contextRequireContext2, null, null, null, n4v.A00, imagineEditCanvasParams, n4v, n52, L82.A01(126));
                        }
                    } else {
                        c6024MzYA0J = c3967M6lA02.A0J();
                        if (c6024MzYA0J != null) {
                            AbstractC1648L8p.A02(T1k.A03, VNL.A00, L7G.A00(c6024MzYA0J, imagineEditCanvasParams, C6571NMt.A02(c1612L7fA03, imagineEditCanvasParams, c3967M6lA02, 96)), c6024MzYA0J);
                        }
                    }
                } else if (!(abstractC4267MIq instanceof M54)) {
                    throw 18k.A1A();
                }
                CanvasCreationViewModel canvasCreationViewModel = (CanvasCreationViewModel) m8a2.A02.getValue();
                csz.A0n(abstractC4267MIq);
                Yoq yoq = canvasCreationViewModel.A0J;
                if (csz.areEqual(yoq.getValue(), abstractC4267MIq)) {
                    while (!yoq.AYl(yoq.getValue(), M54.A00)) {
                    }
                }
                return Unit.INSTANCE;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C4022M8t.A06((C4022M8t) this.A00, (AbstractC4272MIv) obj);
                return Unit.INSTANCE;
            case 3:
                C4022M8t.A05((C4022M8t) this.A00, (AbstractC4346MLr) obj);
                return Unit.INSTANCE;
            case 4:
                C4022M8t c4022M8t = (C4022M8t) this.A00;
                if (obj instanceof C5097Mgx) {
                    C4022M8t.A02(EnumC4097MBr.PositiveFeedback, c4022M8t, ((MmD) c4022M8t).A00.getString(2132029705));
                } else if (obj instanceof C5096Mgw) {
                    L82.A04(c4022M8t, 139);
                    C4022M8t.A02(EnumC4097MBr.NegativeFeedback, c4022M8t, ((MmD) c4022M8t).A00.getString(2132029620));
                    if (c4022M8t.A09.A00.A0U() instanceof C3948M5n) {
                        L82.A04(c4022M8t, 139);
                    }
                }
                C1746LCy c1746LCy = c4022M8t.A0A;
                if (c1746LCy == null) {
                    AbstractC1600L6t.A1B();
                    throw 0S4.createAndThrow();
                }
                c1746LCy.A0W.Fpa(C5095Mgv.A00);
                return Unit.INSTANCE;
            case 5:
            case 6:
                C5105Mh5 c5105Mh5 = (C5105Mh5) obj;
                C4022M8t c4022M8t2 = (C4022M8t) this.A00;
                if (MmD.A0D(c4022M8t2) && c5105Mh5 != null && (view = C4718MaV.A00(c4022M8t2.A0I()).A00.B1j().mView) != null) {
                    c4022M8t2.A03.A00(null, view, new NON(c4022M8t2, c5105Mh5, c5105Mh5.A01 != null ? ((MmD) c4022M8t2).A00.getString(2132029389) : null, 16));
                }
                return Unit.INSTANCE;
            case 7:
                M8J.A03((M8J) this.A00, (C5317MmK) obj);
                return Unit.INSTANCE;
            case 8:
                AbstractC4274MIx abstractC4274MIx = (AbstractC4274MIx) obj;
                M8J m8j = (M8J) this.A00;
                if (abstractC4274MIx instanceof M60) {
                    String str11 = ((M60) abstractC4274MIx).A00;
                    C3968M6m c3968M6mA01 = C3968M6m.A01(m8j);
                    N55 n56 = new N55(str11, m8j, 2);
                    NRZ nrz3 = ((M8N) c3968M6mA01).A00;
                    if (nrz3 != null) {
                        Context contextRequireContext3 = c3968M6mA01.requireContext();
                        EnumC4242MHr enumC4242MHr2 = EnumC4242MHr.A04;
                        0V3 r11 = c3968M6mA01.A0E;
                        String str12 = AbstractC1600L6t.A0j(r11).A0F;
                        String str13 = AbstractC1600L6t.A0j(r11).A06;
                        Integer num4 = 0Rv.A00;
                        AbstractC5294Mlo.A03(contextRequireContext3, null, ((N4V) nrz3).A00, new ImagineMEmuParams(enumC4242MHr2, null, MB2.MODE_DEFAULT, null, num4, num4, null, str12, str13, null, null, null, QJa.A00, null, false, false, false, false, false, true, true, false, false, false, false, true), n56);
                    }
                } else if (!(abstractC4274MIx instanceof M62)) {
                    if (!(abstractC4274MIx instanceof M61)) {
                        throw 18k.A1A();
                    }
                    C3968M6m c3968M6mA02 = C3968M6m.A01(m8j);
                    ImagineGeneratedMedia imagineGeneratedMedia = ((M61) abstractC4274MIx).A00;
                    csz.A0n(imagineGeneratedMedia);
                    if (((Fragment) c3968M6mA02).mView != null) {
                        try {
                            ImagineEditCanvasRepository imagineEditCanvasRepository = (ImagineEditCanvasRepository) c3968M6mA02.A0G.getValue();
                            String str14 = imagineGeneratedMedia.A08;
                            Bitmap bitmapA00 = imagineEditCanvasRepository.A02.A00(str14);
                            if (bitmapA00 != null) {
                                AbstractC5322MmR.A06(imagineEditCanvasRepository.A00, bitmapA00, str14);
                            }
                            break;
                        } catch (Throwable unused) {
                        }
                        c3968M6mA02.A0F();
                        02y r12 = imagineGeneratedMedia.A0K;
                        Dhg.A1I(r12.first);
                        Dhg.A1I(r12.second);
                        0V3 r13 = c3968M6mA02.A0E;
                        r13.getValue();
                        r13.getValue();
                        r13.getValue();
                        r13.getValue();
                        r13.getValue();
                        r13.getValue();
                        r13.getValue();
                    }
                }
                C1744LCw c1744LCwA0q = AbstractC1601L6u.A0q(m8j);
                csz.A0n(abstractC4274MIx);
                Yoq yoq2 = c1744LCwA0q.A0M;
                if (csz.areEqual(yoq2.getValue(), abstractC4274MIx)) {
                    while (!yoq2.AYl(yoq2.getValue(), M62.A00)) {
                    }
                }
                return Unit.INSTANCE;
            case 9:
                boolean zA1V = 001.A1V(obj);
                M8J m8j2 = (M8J) this.A00;
                m8j2.A00 = zA1V;
                M8J.A03(m8j2, (C5317MmK) AbstractC1601L6u.A0q(m8j2).A0Q.getValue());
                return Unit.INSTANCE;
            case 10:
                C4005M8c c4005M8c = (C4005M8c) this.A00;
                if (!(obj instanceof C6141N3p)) {
                    if (obj instanceof C6143N3r) {
                        if (AbstractC1603L6w.A0f(c4005M8c.A0A).A04 == 0Rv.A01 && (iA0T = c4005M8c.getChildFragmentManager().A0T()) != 0 && csz.areEqual(c4005M8c.getChildFragmentManager().A0d(iA0T - 1).A0A, 1X1.A01(M6A.class))) {
                            c4005M8c.getChildFragmentManager().A0v();
                        } else {
                            cls = M68.class;
                            bundle = null;
                            z3 = true;
                        }
                    } else if (obj instanceof C6144N3s) {
                        if (AbstractC1603L6w.A0f(c4005M8c.A0A).A04 == 0Rv.A01) {
                            Fragment fragmentA0X = c4005M8c.getChildFragmentManager().A0X(2131430311);
                            08j r15 = new 08j(18l.A0E(c4005M8c));
                            if (fragmentA0X != null) {
                                r15.A0J(fragmentA0X);
                            }
                            r15.A0N(08j.A00((Bundle) null, r15, M6A.class), 2131430311);
                            r15.A0G = true;
                            r15.A0X(1X1.A01(M6A.class));
                            r15.A06();
                        } else {
                            AbstractC5296Mlq.A02(null, c4005M8c, M6A.class, false);
                        }
                        Mm8.A02(EnumC4244MHt.A0G, AbstractC1600L6t.A0k(c4005M8c.A07));
                    } else {
                        if (obj instanceof C6151N3z) {
                            cls = M65.class;
                        } else if (obj instanceof C6150N3y) {
                            cls = M67.class;
                        } else {
                            if (obj instanceof C6147N3v) {
                                0V3 r16 = c4005M8c.A0B;
                                AbstractC1742LCp abstractC1742LCpA0l = AbstractC1600L6t.A0l(r16);
                                Yod yod = abstractC1742LCpA0l instanceof M6U ? ((M6U) abstractC1742LCpA0l).A0F : ((M6T) abstractC1742LCpA0l).A0D;
                                AbstractC1742LCp abstractC1742LCpA0l2 = AbstractC1600L6t.A0l(r16);
                                EnumC4147MDq enumC4147MDq = null;
                                if ((abstractC1742LCpA0l2 instanceof M6U) && (m6u = (M6U) abstractC1742LCpA0l2) != null && (c5316MmJ2 = m6u.A06) != null) {
                                    enumC4147MDq = c5316MmJ2.A02;
                                }
                                Function1 function1 = c4005M8c.A00;
                                if (function1 != null) {
                                    if (yod == null) {
                                        yod = huj.A01;
                                    }
                                    AbstractC1601L6u.A1X(function1, new C5107Mh7(enumC4147MDq, yod));
                                }
                                z2 = true;
                            } else if (obj instanceof C6145N3t) {
                                Function1 function2 = c4005M8c.A00;
                                z2 = true;
                                if (function2 != null) {
                                    AbstractC1601L6u.A1X(function2, AbstractC4532MTj.A00(null));
                                }
                            } else if ((obj instanceof C6148N3w) && (c4005M8c.A0B.getValue() instanceof M6U)) {
                                cls = M69.class;
                            }
                            c4005M8c.A01 = z2;
                            C4005M8c.A01(c4005M8c);
                        }
                        bundle = null;
                        z3 = true;
                    }
                    return Unit.INSTANCE;
                }
                cls = M66.class;
                bundle = null;
                z3 = false;
                AbstractC5296Mlq.A02(bundle, c4005M8c, cls, z3);
                return Unit.INSTANCE;
            case 11:
                C4005M8c c4005M8c2 = (C4005M8c) this.A00;
                if (obj instanceof C5099Mgz) {
                    C4005M8c.A01(c4005M8c2);
                } else if (obj instanceof C5101Mh1) {
                    c4005M8c2.getChildFragmentManager().A0v();
                }
                AbstractC1600L6t.A0l(c4005M8c2.A0B).A0A();
                return Unit.INSTANCE;
            case 12:
            case 15:
            default:
                ((MmD) this.A00).A0N((C5341Mml) obj);
                return Unit.INSTANCE;
            case 13:
                NRR nrr = (NRR) obj;
                C4019M8q c4019M8q = (C4019M8q) this.A00;
                if (nrr instanceof C6143N3r) {
                    MmD.A0A(null, c4019M8q, new C5168Mi7(null, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new Szl((Float) null, false, false), MEJ.Default, null, null, 0Rv.A0N, C6558NMg.A02(c4019M8q, 58), 48, true, false, false, false, false, true, false), "MEmuLiveCapture", C6613NOk.A04(c4019M8q, 101));
                } else if (nrr instanceof C6144N3s) {
                    C4688MZu c4688MZu = new C4688MZu();
                    c4688MZu.A03 = false;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    MmD.A0A(null, c4019M8q, new C5168Mi7(null, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new Szl((Float) null, false, false), c4019M8q.A00, null, null, 0Rv.A0N, C6570NMs.A00(c4688MZu, c4019M8q, 78), 48, false, false, false, false, false, true, false), "ExtendedCaptureScreen", C6615NOm.A04(c4688MZu, c4019M8q, 71));
                    Mm8.A02(EnumC4244MHt.A0G, AbstractC1600L6t.A0k(c4019M8q.A06));
                } else if (nrr instanceof C6141N3p) {
                    MmD.A0A(null, c4019M8q, new C5168Mi7(null, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new Szl((Float) null, false, false), MEJ.Default, null, null, 0Rv.A0N, C6558NMg.A02(c4019M8q, 57), 48, true, false, false, false, false, true, false), "MEmuConsentScreen", C6613NOk.A04(c4019M8q, 98));
                } else if (nrr instanceof C6151N3z) {
                    NRT nrt = ((C6151N3z) nrr).A00;
                    if ((nrt instanceof N4B) || (nrt instanceof N4C)) {
                        c4019M8q.A08.invoke();
                    }
                    MmD.A0A(null, c4019M8q, new C5168Mi7(null, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new Szl((Float) null, false, false), MEJ.Default, null, null, 0Rv.A0N, C6558NMg.A02(c4019M8q, 59), 48, true, false, false, false, false, true, false), "UploadingImagesScreen", C6613NOk.A04(c4019M8q, 102));
                } else if (nrr instanceof C6150N3y) {
                    MmD.A0A(null, c4019M8q, new C5168Mi7(null, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new Szl((Float) null, false, false), MEJ.Default, null, null, 0Rv.A0N, C6558NMg.A02(c4019M8q, 60), 48, true, false, false, false, false, true, false), "PreviewImagesScreen", C6613NOk.A04(c4019M8q, 103));
                } else if (nrr instanceof C6147N3v) {
                    Yod yodA02 = ((M6T) c4019M8q.A07.getValue()).A0D;
                    Function1 function3 = c4019M8q.A09;
                    if (yodA02 == null) {
                        yodA02 = EyS.A02(QJa.A00);
                    }
                    AbstractC1601L6u.A1X(function3, new C5107Mh7(null, yodA02));
                    c4019M8q.A0F = true;
                    c4019M8q.A0L();
                } else if (nrr instanceof C6145N3t) {
                    AbstractC1601L6u.A1X(c4019M8q.A09, AbstractC4532MTj.A00(null));
                    c4019M8q.A0F = true;
                    imagineMEmuParams = c4019M8q.A04;
                    mmD2 = c4019M8q;
                    mmD = mmD2;
                    if (imagineMEmuParams.A0F) {
                        A01(mmD2);
                    } else {
                        mmD.A0L();
                    }
                }
                return Unit.INSTANCE;
            case 14:
                C4019M8q c4019M8q2 = (C4019M8q) this.A00;
                if (obj instanceof C5099Mgz) {
                    if (c4019M8q2.A04.A0F) {
                        A01(c4019M8q2);
                    } else {
                        c4019M8q2.A0L();
                    }
                } else if (obj instanceof C5101Mh1) {
                    c4019M8q2.A0O(null);
                }
                AbstractC1600L6t.A0l(c4019M8q2.A07).A0A();
                return Unit.INSTANCE;
            case 16:
                C4021M8s c4021M8s = (C4021M8s) this.A00;
                if (!(obj instanceof C6143N3r)) {
                    if (obj instanceof C6144N3s) {
                        Fragment fragmentA0F = c4021M8s.A0F();
                        if (fragmentA0F != null && (context = fragmentA0F.getContext()) != null) {
                            InterfaceC6707NSb interfaceC6707NSb = ((MmD) c4021M8s).A01;
                            C6558NMg c6558NMgA02 = C6558NMg.A02(c4021M8s, 62);
                            C6613NOk c6613NOkA04 = C6613NOk.A04(c4021M8s, 107);
                            ImagineMEmuParams imagineMEmuParams2 = c4021M8s.A08;
                            Integer num5 = imagineMEmuParams2.A04;
                            boolean z12 = imagineMEmuParams2.A0K;
                            C6613NOk c6613NOkA05 = C6613NOk.A04(c4021M8s, 108);
                            if (num5 == 0Rv.A01) {
                                string = context.getString(2132026283);
                                charSequenceExpandTemplate = TextUtils.expandTemplate(context.getString(2132026282), context.getString(2132028355));
                            } else {
                                string = context.getString(2132028345);
                                String string3 = context.getString(2132028355);
                                SpannableStringBuilder spannableStringBuilderA0A = Fv3.A0A(string3);
                                C6570NMs c6570NMsA00 = C6570NMs.A00(context, interfaceC6707NSb, 77);
                                C3869M1b c3869M1b = new C3869M1b(string3, "Link");
                                c3869M1b.A00 = c6570NMsA00;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                spannableStringBuilderA0A.setSpan(c3869M1b, 0, spannableStringBuilderA0A.length(), 17);
                                charSequenceExpandTemplate = TextUtils.expandTemplate(context.getString(2132028354), spannableStringBuilderA0A);
                                csz.A0a(charSequenceExpandTemplate);
                            }
                            Dialog dialogA00 = InterfaceC6746NTp.A00.A00(context, new C4746May(new Ezl(2, context, c6613NOkA05, c6613NOkA04, fragmentA0F), context.getString(2132028344)), new C4746May(new DialogInterfaceOnClickListenerC5390Mna(c6613NOkA05, 19), context.getString(2132028343)), string, charSequenceExpandTemplate);
                            dialogA00.setOnShowListener(new DialogInterfaceOnShowListenerC5394Mne(c6558NMgA02, 6));
                            dialogA00.setOnCancelListener(new DialogInterfaceOnCancelListenerC5364MnA(z12, c6613NOkA05));
                            dialogA00.setCancelable(true);
                            dialogA00.setCanceledOnTouchOutside(true);
                            dialogA00.show();
                            Mm8.A02(EnumC4244MHt.A0G, AbstractC1600L6t.A0k(c4021M8s.A0B));
                        }
                    } else if (obj instanceof C6141N3p) {
                        c4357MMh = null;
                        c5168Mi7A00 = A00(c4021M8s.A09, C6558NMg.A02(c4021M8s, 61));
                        fvx = C6613NOk.A04(c4021M8s, 106);
                        str = "MEmuConsentScreen";
                    } else if (obj instanceof C6142N3q) {
                        c4357MMh = null;
                        c5168Mi7A00 = A00(c4021M8s.A09, C6558NMg.A02(c4021M8s, 64));
                        fvx = C6613NOk.A04(c4021M8s, 111);
                        str = "SwapMeConsentScreen";
                    } else if (obj instanceof C6148N3w) {
                        c4357MMh = null;
                        c5168Mi7A00 = A00(c4021M8s.A09, C6558NMg.A02(c4021M8s, 65));
                        fvx = C6613NOk.A04(c4021M8s, 112);
                        str = "SwapMePermissionsScreen";
                    } else if (obj instanceof C6149N3x) {
                        c4357MMh = null;
                        c5168Mi7A00 = A00(c4021M8s.A09, C6558NMg.A02(c4021M8s, 67));
                        fvx = C6613NOk.A04(c4021M8s, 113);
                        str = "VoiceCloningScreen";
                    } else if (obj instanceof C6151N3z) {
                        c4357MMh = null;
                        c5168Mi7A00 = A00(c4021M8s.A09, C6558NMg.A02(c4021M8s, 66));
                        fvx = new Fvx(80);
                        str = "UploadingImagesScreen";
                    } else if (obj instanceof C6147N3v) {
                        0V3 r17 = c4021M8s.A0C;
                        huj hujVar = ((M6U) r17.getValue()).A0F;
                        if (hujVar == null) {
                            hujVar = huj.A01;
                        }
                        AbstractC1601L6u.A1X(c4021M8s.A0D, new C5107Mh7(((M6U) r17.getValue()).A06.A02, hujVar));
                        c4021M8s.A04 = true;
                        mmD = c4021M8s;
                        mmD.A0L();
                    } else if (obj instanceof C6145N3t) {
                        AbstractC1601L6u.A1X(c4021M8s.A0D, AbstractC4532MTj.A00(null));
                        c4021M8s.A04 = true;
                        imagineMEmuParams = c4021M8s.A08;
                        mmD2 = c4021M8s;
                        mmD = mmD2;
                        if (imagineMEmuParams.A0F) {
                            A01(mmD2);
                        } else {
                            mmD.A0L();
                        }
                    }
                    return Unit.INSTANCE;
                }
                c4357MMh = null;
                c5168Mi7A00 = A00(c4021M8s.A09, C6558NMg.A02(c4021M8s, 63));
                fvx = C6613NOk.A04(c4021M8s, 109);
                str = "MEmuLiveCapture";
                MmD.A0A(c4357MMh, c4021M8s, c5168Mi7A00, str, fvx);
                return Unit.INSTANCE;
            case 17:
                C4021M8s c4021M8s2 = (C4021M8s) this.A00;
                if (obj instanceof C5099Mgz) {
                    if (c4021M8s2.A08.A0F) {
                        A01(c4021M8s2);
                    } else {
                        c4021M8s2.A0L();
                    }
                } else if (obj instanceof C5101Mh1) {
                    c4021M8s2.A0O(null);
                } else if (obj instanceof C5102Mh2) {
                    MmD.A0C(c4021M8s2, "VoiceCloningScreen");
                    C4696Ma3 c4696Ma3 = ((M6U) c4021M8s2.A0C.getValue()).A09;
                    if (c4696Ma3 == null) {
                        csz.A0x("bottomSheetConfigProvider");
                        throw 0S4.createAndThrow();
                    }
                    c4696Ma3.A00(C6149N3x.A00, true);
                }
                AbstractC1600L6t.A0l(c4021M8s2.A0C).A0A();
                return Unit.INSTANCE;
            case 18:
                M6T m6t = (M6T) this.A00;
                boolean z13 = obj instanceof C6151N3z;
                if (z13 || (obj instanceof C6150N3y) || ((obj instanceof C6144N3s) && !m6t.A0N)) {
                    Mm8 mm8 = ((AbstractC1742LCp) m6t).A00;
                    Mm8.A02(EnumC4244MHt.A0P, mm8);
                    if (z13) {
                        Mm8.A02(EnumC4244MHt.A0I, mm8);
                        z = false;
                    } else {
                        z = true;
                        if (obj instanceof C6150N3y) {
                            if (obj instanceof C6144N3s) {
                                C5316MmJ c5316MmJ3 = m6t.A05;
                                C4753Mb5 c4753Mb5 = c5316MmJ3.A00;
                                QJa qJa = QJa.A00;
                                C5120MhK c5120MhK = c4753Mb5.A00;
                                csz.A0o(qJa);
                                C4753Mb5 c4753Mb6 = new C4753Mb5();
                                c4753Mb6.A00 = c5120MhK;
                                c4753Mb6.A01 = qJa;
                                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                m6t.A05 = C5316MmJ.A00(c4753Mb6, c5316MmJ3, c5316MmJ3.A01, qJa);
                            } else {
                                if (obj instanceof C6143N3r) {
                                    Mm8.A02(EnumC4244MHt.A0H, ((AbstractC1742LCp) m6t).A00);
                                }
                                m6t.A05 = new C5316MmJ(null, null, null, null, null, null, 31);
                                r4 = m6t.A0I;
                                if (r4 != null) {
                                    r4.AUe((CancellationException) null);
                                }
                                r5 = m6t.A0G;
                                if (r5 != null) {
                                    r5.AUe((CancellationException) null);
                                }
                                r6 = m6t.A0F;
                                if (r6 != null) {
                                    r6.AUe((CancellationException) null);
                                }
                            }
                        }
                    }
                    if (z && (m6t.A05.A04.isEmpty() || m6t.A05.A05)) {
                        5Jf r18 = m6t.A0I;
                        if (r18 == null || !r18.Dta()) {
                        }
                    } else {
                        r3 = m6t.A0I;
                        if (r3 != null) {
                            r3.AUe((CancellationException) null);
                        }
                    }
                    if (m6t.A0N && m6t.A05.A00.A00 == null) {
                        NIE.A06(m6t, null, 1vc.A00, AbstractC1600L6t.A15(m6t), 90);
                    } else {
                        c5316MmJ = m6t.A05;
                        if (c5316MmJ.A06 || !(c5316MmJ.A04.isEmpty() || m6t.A05.A05)) {
                            m6t.A0I = 1G9.A04(1GE.A00, new NIC(m6t, null, 61), ViewModelKt.getViewModelScope(m6t));
                        } else {
                            M6T.A01(m6t, true, true);
                        }
                    }
                } else {
                    z = true;
                    if (obj instanceof C6150N3y) {
                        if (z) {
                            r3 = m6t.A0I;
                            if (r3 != null) {
                                r3.AUe((CancellationException) null);
                            }
                            if (m6t.A0N) {
                                c5316MmJ = m6t.A05;
                                if (c5316MmJ.A06) {
                                    m6t.A0I = 1G9.A04(1GE.A00, new NIC(m6t, null, 61), ViewModelKt.getViewModelScope(m6t));
                                } else {
                                    m6t.A0I = 1G9.A04(1GE.A00, new NIC(m6t, null, 61), ViewModelKt.getViewModelScope(m6t));
                                }
                            } else {
                                c5316MmJ = m6t.A05;
                                if (c5316MmJ.A06) {
                                    m6t.A0I = 1G9.A04(1GE.A00, new NIC(m6t, null, 61), ViewModelKt.getViewModelScope(m6t));
                                } else {
                                    m6t.A0I = 1G9.A04(1GE.A00, new NIC(m6t, null, 61), ViewModelKt.getViewModelScope(m6t));
                                }
                            }
                        } else {
                            r3 = m6t.A0I;
                            if (r3 != null) {
                                r3.AUe((CancellationException) null);
                            }
                            if (m6t.A0N) {
                                c5316MmJ = m6t.A05;
                                if (c5316MmJ.A06) {
                                    m6t.A0I = 1G9.A04(1GE.A00, new NIC(m6t, null, 61), ViewModelKt.getViewModelScope(m6t));
                                } else {
                                    m6t.A0I = 1G9.A04(1GE.A00, new NIC(m6t, null, 61), ViewModelKt.getViewModelScope(m6t));
                                }
                            } else {
                                c5316MmJ = m6t.A05;
                                if (c5316MmJ.A06) {
                                    m6t.A0I = 1G9.A04(1GE.A00, new NIC(m6t, null, 61), ViewModelKt.getViewModelScope(m6t));
                                } else {
                                    m6t.A0I = 1G9.A04(1GE.A00, new NIC(m6t, null, 61), ViewModelKt.getViewModelScope(m6t));
                                }
                            }
                        }
                    } else if (obj instanceof C6144N3s) {
                        C5316MmJ c5316MmJ4 = m6t.A05;
                        C4753Mb5 c4753Mb7 = c5316MmJ4.A00;
                        QJa qJa2 = QJa.A00;
                        C5120MhK c5120MhK2 = c4753Mb7.A00;
                        csz.A0o(qJa2);
                        C4753Mb5 c4753Mb8 = new C4753Mb5();
                        c4753Mb8.A00 = c5120MhK2;
                        c4753Mb8.A01 = qJa2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        m6t.A05 = C5316MmJ.A00(c4753Mb8, c5316MmJ4, c5316MmJ4.A01, qJa2);
                    } else {
                        if (obj instanceof C6143N3r) {
                            Mm8.A02(EnumC4244MHt.A0H, ((AbstractC1742LCp) m6t).A00);
                        }
                        m6t.A05 = new C5316MmJ(null, null, null, null, null, null, 31);
                        r4 = m6t.A0I;
                        if (r4 != null) {
                            r4.AUe((CancellationException) null);
                        }
                        r5 = m6t.A0G;
                        if (r5 != null) {
                            r5.AUe((CancellationException) null);
                        }
                        r6 = m6t.A0F;
                        if (r6 != null) {
                            r6.AUe((CancellationException) null);
                        }
                    }
                }
                return Unit.INSTANCE;
            case 19:
                M6U m6u2 = (M6U) this.A00;
                boolean z14 = obj instanceof C6151N3z;
                if (z14 || ((obj instanceof C6144N3s) && !m6u2.A0Z)) {
                    Mm8 mm9 = ((AbstractC1742LCp) m6u2).A00;
                    Mm8.A02(EnumC4244MHt.A0P, mm9);
                    if (z14) {
                        Mm8.A02(EnumC4244MHt.A0I, mm9);
                        M6U.A05(m6u2);
                    } else if (obj instanceof C6144N3s) {
                        C5316MmJ c5316MmJ5 = m6u2.A06;
                        C4753Mb5 c4753Mb9 = c5316MmJ5.A00;
                        QJa qJa3 = QJa.A00;
                        C5120MhK c5120MhK3 = c4753Mb9.A00;
                        csz.A0o(qJa3);
                        C4753Mb5 c4753Mb10 = new C4753Mb5();
                        c4753Mb10.A00 = c5120MhK3;
                        c4753Mb10.A01 = qJa3;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        m6u2.A06 = C5316MmJ.A00(c4753Mb10, c5316MmJ5, c5316MmJ5.A01, qJa3);
                    } else if (obj instanceof C6148N3w) {
                        csz.A0n(m6u2.A03);
                        C3916M4g c3916M4g = C3916M4g.A00;
                    } else if (!csz.areEqual(obj, C6149N3x.A00)) {
                        if (obj instanceof C6143N3r) {
                            Mm8.A02(EnumC4244MHt.A0H, ((AbstractC1742LCp) m6u2).A00);
                        }
                        r0 = m6u2.A0J;
                        if (r0 != null) {
                            r0.AUe((CancellationException) null);
                        }
                        r1 = m6u2.A0I;
                        if (r1 != null) {
                            r1.AUe((CancellationException) null);
                        }
                        r2 = m6u2.A0G;
                        if (r2 != null) {
                            r2.AUe((CancellationException) null);
                        }
                    }
                } else if (obj instanceof C6144N3s) {
                    C5316MmJ c5316MmJ6 = m6u2.A06;
                    C4753Mb5 c4753Mb11 = c5316MmJ6.A00;
                    QJa qJa4 = QJa.A00;
                    C5120MhK c5120MhK4 = c4753Mb11.A00;
                    csz.A0o(qJa4);
                    C4753Mb5 c4753Mb12 = new C4753Mb5();
                    c4753Mb12.A00 = c5120MhK4;
                    c4753Mb12.A01 = qJa4;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    m6u2.A06 = C5316MmJ.A00(c4753Mb12, c5316MmJ6, c5316MmJ6.A01, qJa4);
                } else if (obj instanceof C6148N3w) {
                    csz.A0n(m6u2.A03);
                    C3916M4g c3916M4g2 = C3916M4g.A00;
                } else if (!csz.areEqual(obj, C6149N3x.A00)) {
                    if (obj instanceof C6143N3r) {
                        Mm8.A02(EnumC4244MHt.A0H, ((AbstractC1742LCp) m6u2).A00);
                    }
                    r0 = m6u2.A0J;
                    if (r0 != null) {
                        r0.AUe((CancellationException) null);
                    }
                    r1 = m6u2.A0I;
                    if (r1 != null) {
                        r1.AUe((CancellationException) null);
                    }
                    r2 = m6u2.A0G;
                    if (r2 != null) {
                        r2.AUe((CancellationException) null);
                    }
                }
                return Unit.INSTANCE;
            case 20:
                NRV nrv = (NRV) obj;
                C3906M3w c3906M3w = (C3906M3w) this.A00;
                if (nrv instanceof N4H) {
                    N4H n4h = (N4H) nrv;
                    CanvasCameraRollParams canvasCameraRollParams = new CanvasCameraRollParams(MBT.ImageOnly, n4h.A02, n4h.A00, n4h.A03);
                    Context contextRequireContext4 = c3906M3w.requireContext();
                    InterfaceC6707NSb interfaceC6707NSbA0F = c3906M3w.A0F();
                    Context contextRequireContext5 = c3906M3w.requireContext();
                    AbstractC4944MeE.A00(contextRequireContext4, canvasCameraRollParams, AbstractC5336Mmg.A02(null, CdsBottomSheetDimmingBehaviour.Default.A00, T1o.A0b, AbstractC5336Mmg.A00(contextRequireContext5), AbstractC5336Mmg.A01(contextRequireContext5), T1o.A0d, T1o.A0e, new Szl((Float) null, false, false), new C6021MzV(c3906M3w, n4h), MEJ.Default, null, null, false), interfaceC6707NSbA0F, C6571NMt.A02(canvasCameraRollParams, n4h, c3906M3w, 118));
                } else {
                    if (nrv instanceof N4G) {
                        AbstractC1601L6u.A1X(((N0H) c3906M3w.A0D()).A01, ((N4G) nrv).A00);
                    } else if (!csz.areEqual(nrv, N4I.A00)) {
                        throw 18k.A1A();
                    }
                    NR8 nr8A0E = c3906M3w.A0E();
                    if ((nr8A0E instanceof C6024MzY) && (c6024MzY = (C6024MzY) nr8A0E) != null) {
                        c6024MzY.AXj(null);
                    }
                }
                return Unit.INSTANCE;
            case 21:
                M8M.A06((M8M) this.A00, (C5344Mmo) obj);
                return Unit.INSTANCE;
            case 22:
                AbstractC4276MIz abstractC4276MIz = (AbstractC4276MIz) obj;
                M8M m8m = (M8M) this.A00;
                if (abstractC4276MIz instanceof C3970M6o) {
                    Context context2 = m8m.getContext();
                    if (context2 != null) {
                        1Y8.A0R(context2, (NR6) null, C3969M6n.A01(m8m).A0F(), new ImagineMEmuParams(EnumC4242MHr.A07, null, MB2.MODE_DEFAULT, null, 0Rv.A0C, 0Rv.A00, null, 18l.A0f(), null, null, null, null, QJa.A00, null, false, false, false, false, false, true, true, false, false, false, false, true), C6612NOj.A03(m8m, 1));
                    }
                } else if (abstractC4276MIz instanceof C3973M6r) {
                    Context context3 = m8m.getContext();
                    if (context3 != null) {
                        1Y8.A0S(context3, C3969M6n.A01(m8m).A0F(), C6558NMg.A02(m8m, 138), C6558NMg.A02(m8m, 139));
                    }
                } else if (abstractC4276MIz instanceof C3974M6s) {
                    Context context4 = m8m.getContext();
                    if (context4 != null) {
                        C5344Mmo c5344MmoA00 = C1743LCt.A00(m8m.A04);
                        int iOrdinal = c5344MmoA00.A06.ordinal();
                        String str15 = iOrdinal != 2 ? iOrdinal != 3 ? null : "FACE_SWAP" : "ADD_ME";
                        String str16 = c5344MmoA00.A0D;
                        C6613NOk c6613NOkA06 = C6613NOk.A04(m8m, 169);
                        SsJ ssJA01 = Utr.A00.A01(context4, (5KX) null, true);
                        LinkedHashMap linkedHashMapA13 = 18k.A13();
                        BitSet bitSetA0y = Fv3.A0y(0);
                        if (str15 != null) {
                            linkedHashMapA13.put("request_surface", str15);
                        }
                        if (str16 != null) {
                            linkedHashMapA13.put("source_media_id", str16);
                        }
                        linkedHashMapA13.put("on_user_selected", new T06(new YK5(new C6635NPg(c6613NOkA06, 6), 136)));
                        if (bitSetA0y.nextClearBit(0) < 0) {
                            throw 4HW.A0h();
                        }
                        LinkedHashMap linkedHashMapA14 = 18k.A13();
                        Iterator itA15 = 001.A15(linkedHashMapA13);
                        while (itA15.hasNext()) {
                            java.util.Map.Entry entryA1A = 001.A1A(itA15);
                            4HX.A1U(entryA1A.getKey(), linkedHashMapA14, entryA1A, AbstractC5528MrL.A00);
                        }
                        4HX.A12(context4, new V2k(true, (Integer) null, "com.bloks.www.fb.genai.memu.likeness.invitable.profiles", (String) null, (String) null, 4NS.A0I(linkedHashMapA13), linkedHashMapA14, 719983200, 0L, true), new T2p((T2u) null, (MigColorScheme) null, (Boolean) null, (Boolean) null, (Integer) null, false, false, false), ssJA01, 1);
                    }
                } else if (abstractC4276MIz instanceof C3972M6q) {
                    0V3 r19 = m8m.A04;
                    if (((C1743LCt) r19.getValue()).A00 != null) {
                        C3916M4g c3916M4g3 = C3916M4g.A00;
                    }
                    MGL mgl3 = null;
                    ImagineSource imagineSource2 = AbstractC1603L6w.A0g(C3969M6n.A01(m8m).A0H).A02;
                    int iOrdinal2 = C1743LCt.A00(r19).A06.ordinal();
                    if (iOrdinal2 == 2) {
                        mgl3 = MGL.DROP_IN;
                    } else if (iOrdinal2 == 4) {
                        mgl3 = MGL.WARDROBE;
                    }
                    if (imagineSource2.name().startsWith("MSGR_") || imagineSource2 == ImagineSource.A05 || imagineSource2 == ImagineSource.A04) {
                        C3969M6n c3969M6nA01 = C3969M6n.A01(m8m);
                        C3972M6q c3972M6q = (C3972M6q) abstractC4276MIz;
                        ImagineGeneratedMedia imagineGeneratedMedia2 = c3972M6q.A00;
                        List list2 = c3972M6q.A04;
                        csz.A0o(list2);
                        if (imagineGeneratedMedia2 != null || ((c5140MhfA02 = ((ImagineEditCanvasRepository) c3969M6nA01.A0D.getValue()).A02()) != null && (imagineGeneratedMedia2 = c5140MhfA02.A02) != null)) {
                            String str17 = imagineGeneratedMedia2.A08;
                            String strA02 = C3969M6n.A02(c3969M6nA01, str17);
                            String str18 = imagineGeneratedMedia2.A0G;
                            0V3 r20 = c3969M6nA01.A0H;
                            boolean z15 = !str18.equals(AbstractC1603L6w.A0g(r20).A01.A07);
                            if (strA02 == null) {
                                strA02 = str18;
                            }
                            02y r21 = imagineGeneratedMedia2.A0K;
                            int iA0E = AbstractC1602L6v.A0E(r21);
                            int iA0D = AbstractC1602L6v.A0D(r21);
                            String str19 = AbstractC1603L6w.A0g(r20).A05;
                            MCF mcf = imagineGeneratedMedia2.A00;
                            String str20 = imagineGeneratedMedia2.A09;
                            String str21 = imagineGeneratedMedia2.A0C;
                            String str22 = imagineGeneratedMedia2.A0D;
                            String str23 = imagineGeneratedMedia2.A0H;
                            if (mgl3 == null) {
                                mgl3 = imagineGeneratedMedia2.A01;
                            }
                            csz.A0i(str19);
                            MQC mqc = new MQC();
                            mqc.A05 = str17;
                            mqc.A07 = strA02;
                            mqc.A06 = str18;
                            mqc.A01 = iA0E;
                            mqc.A00 = iA0D;
                            mqc.A04 = str19;
                            mqc.A02 = mcf;
                            mqc.A08 = str20;
                            mqc.A09 = str21;
                            mqc.A0A = str22;
                            mqc.A0B = str23;
                            mqc.A0C = z15;
                            mqc.A03 = mgl3;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            Function1 function4 = c3969M6nA01.A04;
                            if (function4 == null) {
                                csz.A0x("onResult");
                                throw 0S4.createAndThrow();
                            }
                            4NT r22 = 4NS.A0N();
                            MPP mpp = new MPP();
                            mpp.A00 = mqc;
                            mpp.A04 = r22;
                            mpp.A01 = str20;
                            mpp.A02 = null;
                            mpp.A03 = list2;
                            $StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC1601L6u.A1X(function4, mpp);
                        }
                        C3969M6n.A01(m8m).A0Q();
                    } else {
                        C3969M6n c3969M6nA02 = C3969M6n.A01(m8m);
                        C3972M6q c3972M6q2 = (C3972M6q) abstractC4276MIz;
                        ImagineGeneratedMedia imagineGeneratedMedia3 = c3972M6q2.A00;
                        List list3 = c3972M6q2.A04;
                        String str24 = c3972M6q2.A01;
                        csz.A0g(list3);
                        csz.A0j(str24);
                        if (((Fragment) c3969M6nA02).mView != null && (imagineGeneratedMedia3 != null || ((c5140MhfA03 = ((ImagineEditCanvasRepository) c3969M6nA02.A0D.getValue()).A02()) != null && (imagineGeneratedMedia3 = c5140MhfA03.A02) != null))) {
                            C3969M6n.A02(c3969M6nA02, imagineGeneratedMedia3.A08);
                            c3969M6nA02.A0F();
                            02y r23 = imagineGeneratedMedia3.A0K;
                            Dhg.A1I(r23.first);
                            Dhg.A1I(r23.second);
                            0V3 r24 = c3969M6nA02.A0H;
                            r24.getValue();
                            r24.getValue();
                            r24.getValue();
                            r24.getValue();
                            r24.getValue();
                            r24.getValue();
                        }
                    }
                } else if (abstractC4276MIz instanceof C3975M6t) {
                    M8M.A05(m8m);
                } else if (abstractC4276MIz instanceof M6v) {
                    C3969M6n c3969M6nA03 = C3969M6n.A01(m8m);
                    C3969M6n.A04(c3969M6nA03, C6612NOj.A03(c3969M6nA03, 6));
                } else if (abstractC4276MIz instanceof C3971M6p) {
                    C3969M6n c3969M6nA04 = C3969M6n.A01(m8m);
                    C3971M6p c3971M6p = (C3971M6p) abstractC4276MIz;
                    ImagineGeneratedMedia imagineGeneratedMedia4 = c3971M6p.A01;
                    float f = c3971M6p.A00;
                    csz.A0n(imagineGeneratedMedia4);
                    MTE.A00(c3969M6nA04.requireContext(), c3969M6nA04.A0F(), new FeedbackBadResultParams(AbstractC1603L6w.A0g(c3969M6nA04.A0H).A02, imagineGeneratedMedia4, f, 001.A1W(c3969M6nA04.A0K(), MEJ.ForceDarkMode)), C6558NMg.A02(c3969M6nA04, 155));
                } else if (!(abstractC4276MIz instanceof C3976M6u)) {
                    throw 18k.A1A();
                }
                C1743LCt c1743LCtA0s = AbstractC1601L6u.A0s(m8m);
                csz.A0n(abstractC4276MIz);
                Yoq yoq3 = c1743LCtA0s.A0K;
                if (csz.areEqual(yoq3.getValue(), abstractC4276MIz)) {
                    while (!yoq3.AYl(yoq3.getValue(), C3976M6u.A00)) {
                    }
                }
                return Unit.INSTANCE;
            case 23:
                boolean zA1V2 = 001.A1V(obj);
                M8M m8m2 = (M8M) this.A00;
                boolean z16 = m8m2.A01;
                m8m2.A01 = zA1V2;
                if (!z16 || zA1V2) {
                    M8M.A06(m8m2, C1743LCt.A00(m8m2.A04));
                } else {
                    0V3 r25 = m8m2.A04;
                    if (C1743LCt.A00(r25).A06 == MC5.REMIX && C1743LCt.A00(r25).A07 == MC6.EDIT) {
                        M8M.A04(m8m2);
                    } else {
                        M8M.A06(m8m2, C1743LCt.A00(m8m2.A04));
                    }
                }
                return Unit.INSTANCE;
            case 24:
                ((AbstractC1734LCd) this.A00).A0A((C5341Mml) obj);
                return Unit.INSTANCE;
            case 25:
                NRB nrb = (NRB) obj;
                VoiceCardFragment voiceCardFragment = (VoiceCardFragment) this.A00;
                if (nrb instanceof N1H) {
                    1G9.A07(new NI9(nrb, voiceCardFragment, null, 32), LifecycleOwnerKt.getLifecycleScope(voiceCardFragment));
                } else if (nrb instanceof N1E) {
                    6wj r26 = FoaLinkLauncher.A00;
                    Context contextRequireContext6 = voiceCardFragment.requireContext();
                    InterfaceC6707NSb interfaceC6707NSbA0F2 = voiceCardFragment.A0F();
                    String str25 = ((N1E) nrb).A00;
                    Integer num6 = 0Rv.A01;
                    r26.A00(contextRequireContext6, interfaceC6707NSbA0F2, num6, num6, str25);
                } else if (!(nrb instanceof N1G) && !(nrb instanceof N1F)) {
                    if (csz.areEqual(nrb, N1I.A00)) {
                        if (voiceCardFragment.getActivity() != null) {
                            voiceCardFragment.A0B.getValue();
                        }
                        Set.A00(voiceCardFragment.requireContext());
                    } else if (!csz.areEqual(nrb, N1J.A00)) {
                        throw 18k.A1A();
                    }
                }
                return Unit.INSTANCE;
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Sen) && (obj instanceof 5Vb)) {
            return 5Vb.A00(obj, getFunctionDelegate());
        }
        return false;
    }

    public final 0V4 getFunctionDelegate() {
        Class cls;
        String str;
        int i;
        int i2;
        String strA00;
        int i3 = this.$t;
        Object obj = this.A00;
        switch (i3) {
            case 0:
                cls = M8A.class;
                str = "handleUiUpdate(Lcom/meta/metaai/imagine/canvas/model/CanvasCreationUiState;)V";
                i = 4;
                i2 = 2;
                strA00 = "handleUiUpdate";
                break;
            case TonePalette.NEUTRAL /* 1 */:
                cls = M8A.class;
                str = "handleNavigationUpdate(Lcom/meta/metaai/imagine/canvas/model/CanvasNavigationDestination;)V";
                i = 4;
                i2 = 2;
                strA00 = "handleNavigationUpdate";
                break;
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                cls = C4022M8t.class;
                str = "handleNavigation(Lcom/meta/metaai/imagine/creation/impl/viewmodel/ImagineTopLevelNavigationState;)V";
                i = 4;
                i2 = 2;
                strA00 = "handleNavigation";
                break;
            case 3:
                cls = C4022M8t.class;
                str = "handleCreationHeader(Lcom/meta/metaai/imagine/creation/impl/viewmodel/ImagineScreenNavigationState;)V";
                i = 4;
                i2 = 2;
                strA00 = "handleCreationHeader";
                break;
            case 4:
                cls = C4022M8t.class;
                str = "handleFeedbackUiEffect(Lcom/meta/metaai/imagine/creation/impl/viewmodel/FeedbackUiEffect;)V";
                i = 4;
                i2 = 2;
                strA00 = "handleFeedbackUiEffect";
                break;
            case 5:
            case 6:
            default:
                cls = C4022M8t.class;
                str = "showUserMessage(Lcom/meta/metaai/imagine/creation/impl/viewmodel/ErrorMessage;)V";
                i = 4;
                i2 = 2;
                strA00 = "showUserMessage";
                break;
            case 7:
                cls = M8J.class;
                str = "handleUiUpdate(Lcom/meta/metaai/imagine/edit/viewmodel/EditCanvasLandingPageUiState;)V";
                i = 4;
                i2 = 2;
                strA00 = "handleUiUpdate";
                break;
            case 8:
                cls = M8J.class;
                str = "handleNavigationUpdate(Lcom/meta/metaai/imagine/edit/viewmodel/EditCanvasNavigationDestination;)V";
                i = 4;
                i2 = 2;
                strA00 = "handleNavigationUpdate";
                break;
            case 9:
                cls = M8J.class;
                str = "handleKeyboardVisibilityUpdate(Z)V";
                i = 4;
                i2 = 2;
                strA00 = "handleKeyboardVisibilityUpdate";
                break;
            case 10:
                cls = C4005M8c.class;
                str = "handleUiUpdate(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuOnboardingUiState;)V";
                i = 4;
                i2 = 2;
                strA00 = "handleUiUpdate";
                break;
            case 11:
                cls = C4005M8c.class;
                str = "handleBottomSheetAction(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuBottomSheetAction;)V";
                i = 4;
                i2 = 2;
                strA00 = "handleBottomSheetAction";
                break;
            case 12:
                cls = C4019M8q.class;
                str = "updateBottomSheetConfig(Lcom/meta/metaai/shared/litho/ui/bottomsheet/MetaAiBottomSheetConfig;)V";
                i = 4;
                i2 = 2;
                strA00 = "updateBottomSheetConfig";
                break;
            case 13:
                cls = C4019M8q.class;
                str = "handleUiUpdate(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuOnboardingUiState;)V";
                i = 4;
                i2 = 2;
                strA00 = "handleUiUpdate";
                break;
            case 14:
                cls = C4019M8q.class;
                str = "handleBottomSheetAction(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuBottomSheetAction;)V";
                i = 4;
                i2 = 2;
                strA00 = "handleBottomSheetAction";
                break;
            case 15:
                cls = C4021M8s.class;
                str = "updateBottomSheetConfig(Lcom/meta/metaai/shared/litho/ui/bottomsheet/MetaAiBottomSheetConfig;)V";
                i = 4;
                i2 = 2;
                strA00 = "updateBottomSheetConfig";
                break;
            case 16:
                cls = C4021M8s.class;
                str = "handleUiUpdate(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuOnboardingUiState;)V";
                i = 4;
                i2 = 2;
                strA00 = "handleUiUpdate";
                break;
            case 17:
                cls = C4021M8s.class;
                str = "handleBottomSheetAction(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuBottomSheetAction;)V";
                i = 4;
                i2 = 2;
                strA00 = "handleBottomSheetAction";
                break;
            case 18:
                cls = M6T.class;
                str = "onScreenChanged(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuOnboardingUiState;)V";
                i = 4;
                i2 = 2;
                strA00 = "onScreenChanged";
                break;
            case 19:
                cls = M6U.class;
                str = "onScreenChanged(Lcom/meta/metaai/imagine/memu/impl/viewmodel/MEmuOnboardingUiState;)V";
                i = 4;
                i2 = 2;
                strA00 = "onScreenChanged";
                break;
            case 20:
                cls = C3906M3w.class;
                str = "handleEffect(Lcom/meta/metaai/imagine/presets/viewmodel/ImaginePresetsIntentsViewModel$UiEffect;)V";
                i = 4;
                i2 = 2;
                strA00 = Nc0.A00(185);
                break;
            case 21:
                cls = M8M.class;
                str = "handleUiUpdate(Lcom/meta/metaai/imagine/unifiedintent/UnifiedIntentUiState;)V";
                i = 4;
                i2 = 2;
                strA00 = "handleUiUpdate";
                break;
            case 22:
                cls = M8M.class;
                str = "handleNavigationUpdate(Lcom/meta/metaai/imagine/unifiedintent/UnifiedIntentNavigationDestination;)V";
                i = 4;
                i2 = 2;
                strA00 = "handleNavigationUpdate";
                break;
            case 23:
                cls = M8M.class;
                str = "handleKeyboardVisibilityUpdate(Z)V";
                i = 4;
                i2 = 2;
                strA00 = "handleKeyboardVisibilityUpdate";
                break;
            case 24:
                cls = M8K.class;
                str = "updateHeaderConfig(Lcom/meta/metaai/shared/litho/ui/bottomsheet/MetaAiBottomSheetConfig;)V";
                i = 4;
                i2 = 2;
                strA00 = "updateHeaderConfig";
                break;
            case 25:
                cls = VoiceCardFragment.class;
                str = "handleUiEffect(Lcom/meta/metaai/components/voice/uieffect/MetaAIVoiceUIEffect;)V";
                i = 4;
                i2 = 2;
                strA00 = "handleUiEffect";
                break;
        }
        return new Vvj(i2, obj, cls, strA00, str, i);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
