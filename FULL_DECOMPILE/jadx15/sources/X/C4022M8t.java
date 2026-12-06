package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M8t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C4022M8t extends MmD implements InterfaceC6712NSg {
    public int A00;
    public MEJ A01;
    public C4357MMh A02;
    public MZE A03;
    public NR6 A04;
    public 7HQ A05;
    public C5178MiL A06;
    public C5213Mjp A07;
    public C5310MmB A08;
    public MXC A09;
    public C1746LCy A0A;
    public C1745LCx A0B;
    public ImagineCreateParams A0C;
    public ImagineEditParams A0D;
    public C5236MkG A0E;
    public MZd A0F;
    public C5341Mml A0G;
    public LDZ A0H;
    public InterfaceC6751NTv A0I;
    public InterfaceC7005Nba A0J;
    public Integer A0K;
    public WeakReference A0L;
    public Function1 A0M;
    public Function1 A0N;
    public Function1 A0O;
    public 5Jf A0P;
    public 5Jf A0Q;
    public Scg A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;

    public static final ViewModel A00(MmD mmD, Function0 function0, 5wd r4) {
        return new ViewModelProvider(mmD.A0I().A01(), (ViewModelProvider.Factory) function0.invoke()).get(1XW.A00(r4));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    public static final C3158LoY A01(C4022M8t c4022M8t) throws 0S4 {
        boolean z;
        InterfaceC6707NSb interfaceC6707NSb = ((MmD) c4022M8t).A01;
        ImagineCreateParams imagineCreateParams = c4022M8t.A0C;
        boolean z2 = imagineCreateParams.A0U;
        boolean z3 = imagineCreateParams.A0Z;
        Integer num = imagineCreateParams.A06 == ImagineFeature.STICKER_CREATION ? 0Rv.A01 : 0Rv.A00;
        boolean z4 = imagineCreateParams.A0Y;
        int i = imagineCreateParams.A00;
        ImageAspectRatio imageAspectRatio = imagineCreateParams.A04;
        String str = imagineCreateParams.A0N;
        C1746LCy c1746LCy = c4022M8t.A0A;
        if (c1746LCy == null) {
            AbstractC1600L6t.A1B();
            throw 0S4.createAndThrow();
        }
        C5213Mjp c5213Mjp = c4022M8t.A07;
        boolean zA04 = C5340Mmk.A04();
        if (imagineCreateParams.A0a) {
            z = imagineCreateParams.A0V;
        }
        C6556NMe c6556NMeA02 = C6556NMe.A02(c4022M8t, 48);
        csz.A0l(c5213Mjp);
        C3158LoY c3158LoY = new C3158LoY();
        c3158LoY.A01 = interfaceC6707NSb;
        c3158LoY.A08 = z2;
        c3158LoY.A07 = c6556NMeA02;
        c3158LoY.A0B = z3;
        c3158LoY.A04 = imageAspectRatio;
        c3158LoY.A06 = str;
        c3158LoY.A03 = c1746LCy;
        c3158LoY.A02 = c5213Mjp;
        c3158LoY.A05 = num;
        c3158LoY.A0A = z4;
        c3158LoY.A00 = i;
        c3158LoY.A09 = zA04;
        c3158LoY.A0C = z;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3158LoY;
    }

    public static final void A02(EnumC4097MBr enumC4097MBr, C4022M8t c4022M8t, String str) {
        View view;
        if (!MmD.A0D(c4022M8t) || (view = C4718MaV.A00(c4022M8t.A0I()).A00.getView()) == null) {
            return;
        }
        new MZE().A00(null, view, new NOZ(str, enumC4097MBr, 19));
    }

    public static final void A03(C4022M8t c4022M8t) {
        Lifecycle lifecycle = c4022M8t.A0G().getLifecycle();
        if (lifecycle != null) {
            c4022M8t.A0I = InterfaceC6747NTq.A00.A01(((MmD) c4022M8t).A00, lifecycle, ((MmD) c4022M8t).A01, c4022M8t.A0C.A07.name(), null, null, c4022M8t.A0H());
        }
        C3916M4g c3916M4g = C3916M4g.A00;
        InterfaceC6751NTv interfaceC6751NTv = c4022M8t.A0I;
        c4022M8t.A0A = A00(c4022M8t, C6556NMe.A02(c4022M8t, 51), 18k.A1D(C1746LCy.class));
        c4022M8t.A0B = A00(c4022M8t, C6570NMs.A00(interfaceC6751NTv, c4022M8t, 20), 18k.A1D(C1745LCx.class));
        C1746LCy c1746LCy = c4022M8t.A0A;
        if (c1746LCy == null) {
            AbstractC1600L6t.A1B();
            throw 0S4.createAndThrow();
        }
        InterfaceC6751NTv interfaceC6751NTv2 = c4022M8t.A0I;
        csz.A0n(interfaceC6751NTv2);
        c1746LCy.A0K = interfaceC6751NTv2;
        C1745LCx c1745LCx = c4022M8t.A0B;
        if (c1745LCx == null) {
            csz.A0x("editViewModel");
            throw 0S4.createAndThrow();
        }
        csz.A0n(interfaceC6751NTv);
        c1745LCx.A08 = interfaceC6751NTv;
        if (!c4022M8t.A0C.A0e) {
            LDZ ldz = (LDZ) A00(c4022M8t, C6556NMe.A02(c4022M8t, 52), 18k.A1D(LDZ.class));
            c4022M8t.A0H = ldz;
            if (ldz == null) {
                csz.A0x("nuxViewModel");
                throw 0S4.createAndThrow();
            }
            ldz.A0H();
        }
        c4022M8t.A0Q(new NIA(c4022M8t, null, 51));
        c4022M8t.A0Q(new NIA(c4022M8t, null, 52));
        c4022M8t.A0Q(new NIA(c4022M8t, null, 53));
        c4022M8t.A0Q(new NIA(c4022M8t, null, 54));
        c4022M8t.A0Q(new NIA(c4022M8t, null, 55));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final void A04(C4022M8t c4022M8t) throws 0S4, 0Up {
        C5310MmB c5310MmB = c4022M8t.A08;
        C5310MmB.A00(c5310MmB).markerStart(325715839);
        C5310MmB.A00(c5310MmB).markerPoint(325715839, "query_begin");
        C5310MmB.A01(c5310MmB, "entry_point", c5310MmB.A02);
        C5310MmB.A01(c5310MmB, "surface_session_id", c5310MmB.A04);
        C5310MmB.A01(c5310MmB, "bottom_sheet_session_id", c5310MmB.A01);
        C1746LCy c1746LCy = c4022M8t.A0A;
        if (c1746LCy == null) {
            AbstractC1600L6t.A1B();
            throw 0S4.createAndThrow();
        }
        A05(c4022M8t, c1746LCy.A0B);
        if (c4022M8t.A0E == null) {
            C5236MkG c5236MkGA00 = C5236MkG.A00(c4022M8t, 18);
            c4022M8t.A0E = c5236MkGA00;
            c5236MkGA00.A02(((MmD) c4022M8t).A00);
        }
        T1k t1k = MmD.A0D(c4022M8t) ? T1k.A03 : null;
        MEJ mej = c4022M8t.A01;
        int i = c4022M8t.A00;
        Integer num = c4022M8t.A0K;
        boolean z = c4022M8t.A0S;
        C5168Mi7 c5168Mi7 = new C5168Mi7(t1k, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new Szl((Float) null, false, false), mej, null, null, num, C6556NMe.A02(c4022M8t, 54), i, true, false, false, false, z, true, false);
        if (MmD.A0D(c4022M8t)) {
            c4022M8t.A0P(NIA.A01(c5168Mi7, c4022M8t, null, 56));
        } else {
            MmD.A0B(null, c4022M8t, c5168Mi7, "ImagineCreationFlow", AbstractC1600L6t.A13(c4022M8t, 62));
        }
        MXC mxc = c4022M8t.A09;
        C3952M5r c3952M5r = C3952M5r.A00;
        if (c3952M5r.equals(C3953M5s.A00)) {
            return;
        }
        mxc.A00.addLast(c3952M5r);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00ee  */
    public static final void A05(C4022M8t c4022M8t, AbstractC4346MLr abstractC4346MLr) {
        C4838McU c4838McU;
        C5161Mi0 c5161Mi0;
        C5341Mml c5341MmlA00;
        boolean z;
        Object objA0U = c4022M8t.A09.A00.A0U();
        if (objA0U == null || (objA0U instanceof C3952M5r)) {
            C3916M4g c3916M4g = C3916M4g.A00;
            C1746LCy c1746LCy = c4022M8t.A0A;
            if (c1746LCy == null) {
                csz.A0x("viewModel");
                throw 0S4.createAndThrow();
            }
            if (!c1746LCy.A0m || c1746LCy.A08.A00 == MBY.NOT_CREATED || !(abstractC4346MLr instanceof C3939M5e) || (((C3939M5e) abstractC4346MLr).A00 instanceof N4T)) {
                c4838McU = null;
            } else {
                c4838McU = new C4838McU(7HS.A1x, MGY.A2b, MGY.A2U, null, MGT.A0G, MGX.A1J, null, MGV.A0Y, null, 0Rv.A00, ((MmD) c4022M8t).A00.getString(2132029399), L7H.A02(c4022M8t, 90), true);
            }
            C1746LCy c1746LCy2 = c4022M8t.A0A;
            if (c1746LCy2 == null) {
                csz.A0x("viewModel");
                throw 0S4.createAndThrow();
            }
            boolean z2 = (c1746LCy2.A0B instanceof C3941M5g) && (c1746LCy2.A0D.A0O || !(c1746LCy2.A0P.A0U() instanceof C3941M5g));
            AbstractC4346MLr abstractC4346MLr2 = c1746LCy2.A0B;
            boolean z3 = abstractC4346MLr2 instanceof C3940M5f;
            boolean z4 = abstractC4346MLr2 instanceof C3942M5h;
            boolean zA1W = 001.A1W(c1746LCy2.A0E, ImagineFeature.STICKER_CREATION);
            if (z2 || z3 || z4 || zA1W) {
                c5161Mi0 = new C5161Mi0(7HS.A0v, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, C1612L7f.A03(c4022M8t, 155), 2132029433);
            } else {
                c5161Mi0 = null;
            }
            boolean zContains = Arrays.asList(ImagineSource.A0H, ImagineSource.A07).contains(c4022M8t.A0C.A07);
            C5341Mml c5341Mml = c4022M8t.A0G;
            if (zContains) {
                c5341MmlA00 = C5341Mml.A00(null, null, null, null, c5341Mml, c5161Mi0, null, null, ((MmD) c4022M8t).A00.getString(2132029394), null, c4838McU != null ? Collections.singletonList(c4838McU) : QJa.A00, null, 1073741354, 2J6.A08(), false, false, true, false, false, false, false);
            } else {
                c5341MmlA00 = C5341Mml.A00(null, null, null, null, c5341Mml, c5161Mi0, null, null, null, null, c4838McU != null ? Collections.singletonList(c4838McU) : QJa.A00, null, 1073741375, 0L, false, false, true, false, false, false, false);
            }
            boolean z5 = (abstractC4346MLr instanceof C3939M5e) || ((abstractC4346MLr instanceof C3940M5f) && abstractC4346MLr.A01() == null);
            C5291Mlk c5291Mlk = C5291Mlk.A00;
            List list = c5341MmlA00.A0F;
            if (c4022M8t.A0T) {
                z = z5;
            }
            c4022M8t.A0N(C5341Mml.A00(null, null, null, null, c5341MmlA00, null, null, null, null, null, c5291Mlk.A03(((MmD) c4022M8t).A00, list, AbstractC1600L6t.A14(c4022M8t, 92), z), null, 1073741695, 0L, false, false, false, false, false, false, false));
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x023d  */
    /* JADX WARN: Code duplicated, block: B:82:0x028e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0296  */
    /* JADX WARN: Code duplicated, block: B:85:0x029a  */
    /* JADX WARN: Code duplicated, block: B:86:0x029e  */
    /* JADX WARN: Code duplicated, block: B:88:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:91:0x02af  */
    /* JADX WARN: Code duplicated, block: B:95:0x02c4  */
    public static final void A06(C4022M8t c4022M8t, AbstractC4272MIv abstractC4272MIv) {
        0kx r4;
        MediaEditParams mediaEditParams;
        Integer num;
        int iIntValue;
        boolean zBooleanValue;
        boolean z;
        Object value;
        02y r33;
        if (abstractC4272MIv instanceof C3952M5r) {
            A04(c4022M8t);
        } else {
            if (abstractC4272MIv instanceof C3951M5q) {
                C5213Mjp.A01(c4022M8t.A07, null);
            } else if (abstractC4272MIv instanceof C3946M5l) {
                C5213Mjp c5213Mjp = c4022M8t.A07;
                c5213Mjp.A01.flowEndSuccess(c5213Mjp.A00);
                c5213Mjp.A00 = 0L;
                if (c4022M8t.A0C.A0b) {
                    C3916M4g c3916M4g = C3916M4g.A00;
                }
                Function1 function1 = c4022M8t.A0O;
                C4367MMt c4367MMt = ((C3946M5l) abstractC4272MIv).A00;
                if (c4367MMt == null) {
                    throw 001.A0P();
                }
                AbstractC1601L6u.A1X(function1, c4367MMt);
            } else if (abstractC4272MIv instanceof C3948M5n) {
                5Jf r2 = c4022M8t.A0P;
                boolean zDta = r2 != null ? r2.Dta() : false;
                VNK vnk = new VNK(1.0f, false);
                MmD.A0A(null, c4022M8t, new C5168Mi7(T1k.A04, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, vnk, c4022M8t.A01, null, null, c4022M8t.A0K, null, c4022M8t.A00, true, false, false, false, c4022M8t.A0S, true, false), "ImagineMoreBottomSheet", new L7L(c4022M8t, abstractC4272MIv, 11, zDta));
            } else if (abstractC4272MIv instanceof C3950M5p) {
                VNK vnk2 = new VNK(1.0f, false);
                T1k t1k = T1k.A04;
                MEJ mej = c4022M8t.A01;
                int i = c4022M8t.A00;
                MmD.A0A(null, c4022M8t, new C5168Mi7(t1k, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, vnk2, mej, null, null, c4022M8t.A0K, C6556NMe.A02(c4022M8t, 55), i, true, false, false, false, c4022M8t.A0S, true, false), "ImagineBadOptionsFeedbackBottomSheetFlow", C6615NOm.A04(abstractC4272MIv, c4022M8t, 55));
            } else {
                if (!(abstractC4272MIv instanceof C3947M5m)) {
                    if (abstractC4272MIv instanceof C3955M5u) {
                        C3955M5u c3955M5u = (C3955M5u) abstractC4272MIv;
                        if (c4022M8t.A0E == null) {
                            C5236MkG c5236MkGA00 = C5236MkG.A00(c4022M8t, 18);
                            c4022M8t.A0E = c5236MkGA00;
                            c5236MkGA00.A02(((MmD) c4022M8t).A00);
                        }
                        MediaEditParams mediaEditParams2 = c3955M5u.A00;
                        C1745LCx c1745LCx = c4022M8t.A0B;
                        if (c1745LCx == null) {
                            csz.A0x("editViewModel");
                        } else {
                            c1745LCx.A06 = mediaEditParams2;
                            NRF nrf = c1745LCx.A01;
                            if (nrf != null) {
                                C6086N1k c6086N1k = (C6086N1k) nrf;
                                C6086N1k.A00(c6086N1k, "edit_modal_impression");
                                if (AbstractC5295Mlp.A00(c6086N1k.A02.A04) == EnumC4245MHu.A14) {
                                    C6086N1k.A00(c6086N1k, "unknown_imagine_source");
                                }
                            }
                            if (c1745LCx.A01 == null) {
                                c1745LCx.A01 = AbstractC5255Mkh.A02(C1745LCx.A01(c1745LCx), c1745LCx.A00, c1745LCx.A05);
                            }
                            if (mediaEditParams2 != null) {
                                Yoq yoq = c1745LCx.A0F;
                                do {
                                    value = yoq.getValue();
                                } while (!C3944M5j.A00((C3944M5j) value, value, yoq, C1745LCx.A00(c1745LCx)));
                                ImagineEditRepository imagineEditRepository = c1745LCx.A03;
                                if (((C5104Mh4) imagineEditRepository.A0B.getValue()).A01.isEmpty()) {
                                    String str = mediaEditParams2.A07;
                                    String str2 = mediaEditParams2.A06;
                                    String str3 = mediaEditParams2.A08;
                                    if (str3 == null) {
                                        str3 = "";
                                    }
                                    String str4 = mediaEditParams2.A0B;
                                    String str5 = mediaEditParams2.A0A;
                                    MCF mcf = MCF.IMAGE;
                                    MediaEditParams mediaEditParams3 = c1745LCx.A06;
                                    if (mediaEditParams3 != null) {
                                        Integer num2 = mediaEditParams3.A05;
                                        Integer num3 = mediaEditParams3.A04;
                                        if (num2 != null && num3 != null) {
                                            r33 = 02y.A00(num2, num3);
                                        } else if (c1745LCx.A05.A01 == ImageAspectRatio.SQUARE) {
                                            r33 = ImagineNetworkService.A0E;
                                        } else {
                                            r33 = ImagineNetworkService.A0D;
                                        }
                                    } else if (c1745LCx.A05.A01 == ImageAspectRatio.SQUARE) {
                                        r33 = ImagineNetworkService.A0E;
                                    } else {
                                        r33 = ImagineNetworkService.A0D;
                                    }
                                    imagineEditRepository.A0C(new C5139Mhe(null, new ImagineGeneratedMedia(mcf, MGL.IMAGINE, null, mediaEditParams2.A00, null, null, str, str2, str3, null, str4, str5, null, null, null, null, null, mediaEditParams2.A09, null, 001.A0z(), r33, false, false), null, null, false, false), null);
                                }
                                Boolean bool = mediaEditParams2.A01;
                                if (bool != null) {
                                    zBooleanValue = bool.booleanValue();
                                } else {
                                    ImagineEditParams imagineEditParams = c4022M8t.A0D;
                                    mediaEditParams = imagineEditParams.A05;
                                    if (mediaEditParams != null) {
                                        num = mediaEditParams.A02;
                                    } else {
                                        num = 0Rv.A0C;
                                    }
                                    iIntValue = num.intValue();
                                    zBooleanValue = imagineEditParams.A0E;
                                    if (iIntValue == 0) {
                                        if (!zBooleanValue && 18k.A1Y(AbstractC1600L6t.A0W(((MmD) c4022M8t).A01), 36318887700084792L)) {
                                            z = true;
                                            if (C5340Mmk.A05(((MmD) c4022M8t).A01)) {
                                            }
                                        }
                                        MEJ mej2 = c4022M8t.A01;
                                        T1k t1k2 = T1k.A03;
                                        int i2 = c4022M8t.A00;
                                        Integer num4 = c4022M8t.A0K;
                                        boolean z2 = c4022M8t.A0S;
                                        MmD.A0A(null, c4022M8t, new C5168Mi7(t1k2, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new Szl((Float) null, false, false), mej2, null, null, num4, C6570NMs.A00(mediaEditParams2, c4022M8t, 21), i2, true, false, false, false, z2, true, false), "ImagineEditFlow", new L7L(9, c4022M8t, c3955M5u, z));
                                    }
                                }
                                if (zBooleanValue) {
                                    z = true;
                                    if (C5340Mmk.A05(((MmD) c4022M8t).A01)) {
                                    }
                                }
                                MEJ mej3 = c4022M8t.A01;
                                T1k t1k3 = T1k.A03;
                                int i3 = c4022M8t.A00;
                                Integer num5 = c4022M8t.A0K;
                                boolean z3 = c4022M8t.A0S;
                                MmD.A0A(null, c4022M8t, new C5168Mi7(t1k3, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new Szl((Float) null, false, false), mej3, null, null, num5, C6570NMs.A00(mediaEditParams2, c4022M8t, 21), i3, true, false, false, false, z3, true, false), "ImagineEditFlow", new L7L(9, c4022M8t, c3955M5u, z));
                            } else {
                                ImagineEditParams imagineEditParams2 = c4022M8t.A0D;
                                mediaEditParams = imagineEditParams2.A05;
                                if (mediaEditParams != null) {
                                    num = mediaEditParams.A02;
                                } else {
                                    num = 0Rv.A0C;
                                }
                                iIntValue = num.intValue();
                                zBooleanValue = imagineEditParams2.A0E;
                                if (iIntValue == 0) {
                                    if (zBooleanValue) {
                                        z = true;
                                        if (C5340Mmk.A05(((MmD) c4022M8t).A01)) {
                                        }
                                    }
                                    MEJ mej4 = c4022M8t.A01;
                                    T1k t1k4 = T1k.A03;
                                    int i4 = c4022M8t.A00;
                                    Integer num6 = c4022M8t.A0K;
                                    boolean z4 = c4022M8t.A0S;
                                    MmD.A0A(null, c4022M8t, new C5168Mi7(t1k4, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new Szl((Float) null, false, false), mej4, null, null, num6, C6570NMs.A00(mediaEditParams2, c4022M8t, 21), i4, true, false, false, false, z4, true, false), "ImagineEditFlow", new L7L(9, c4022M8t, c3955M5u, z));
                                } else if (!zBooleanValue) {
                                }
                            }
                            z = false;
                            MEJ mej5 = c4022M8t.A01;
                            T1k t1k5 = T1k.A03;
                            int i5 = c4022M8t.A00;
                            Integer num7 = c4022M8t.A0K;
                            boolean z5 = c4022M8t.A0S;
                            MmD.A0A(null, c4022M8t, new C5168Mi7(t1k5, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, new Szl((Float) null, false, false), mej5, null, null, num7, C6570NMs.A00(mediaEditParams2, c4022M8t, 21), i5, true, false, false, false, z5, true, false), "ImagineEditFlow", new L7L(9, c4022M8t, c3955M5u, z));
                        }
                    } else if (abstractC4272MIv instanceof C3949M5o) {
                        C3949M5o c3949M5o = (C3949M5o) abstractC4272MIv;
                        String str6 = c3949M5o.A02;
                        int i6 = c3949M5o.A00;
                        int i7 = c3949M5o.A01;
                        C3916M4g c3916M4g2 = C3916M4g.A00;
                        ImagineCreateParams imagineCreateParams = c4022M8t.A0C;
                        ImagineSource imagineSource = imagineCreateParams.A07;
                        String str7 = imagineCreateParams.A0M;
                        StringBuilder sbA0u = 001.A0u("");
                        sbA0u.append("://imagine_video?videoUri=");
                        sbA0u.append(str6);
                        sbA0u.append("&entrypoint=");
                        sbA0u.append(imagineSource);
                        String strA0W = 18n.A0W("&surfaceSessionId=", str7, sbA0u);
                        Intent intent = new Intent();
                        Context context = ((MmD) c4022M8t).A00;
                        intent.setComponent(new ComponentName(context.getPackageName(), ""));
                        intent.setData(09E.A04(strA0W));
                        intent.putExtra("mediaUrl", str6);
                        intent.putExtra("mediaHeight", i6);
                        intent.putExtra("mediaWidth", i7);
                        intent.putExtra("entrypoint", String.valueOf(imagineSource));
                        intent.putExtra("surfaceSessionId", str7);
                        Bundle bundleA06 = 001.A06();
                        Jcb.A00(bundleA06, ((MmD) c4022M8t).A01);
                        intent.putExtra("", bundleA06);
                        09n r7 = 09n.A00();
                        synchronized (r7) {
                            r4 = r7.A01;
                            if (r4 == null) {
                                0R7 r6 = r7.A09;
                                if (r6 == null) {
                                    WeakReference weakReference = 0R7.A00;
                                    r6 = new 0R7(0iV.A0A, 0iV.A09, 0R7.A00(), 0Rv.A00);
                                    r7.A09 = r6;
                                }
                                r4 = new 0Rm(r6, (String) null, ((0iV) r7).A05, ((0iV) r7).A06);
                                r7.A01 = r4;
                            }
                        }
                        r4.A0A(context, intent);
                    } else if (abstractC4272MIv instanceof C3954M5t) {
                        C3916M4g c3916M4g3 = C3916M4g.A00;
                        if (c4022M8t.A0C.A0e) {
                            C1746LCy c1746LCy = c4022M8t.A0A;
                            if (c1746LCy == null) {
                                AbstractC1600L6t.A1B();
                            } else {
                                c1746LCy.A0E();
                            }
                        } else {
                            5Jf r3 = c4022M8t.A0Q;
                            if (r3 != null) {
                                r3.AUe((CancellationException) null);
                            }
                            c4022M8t.A0Q = 1G9.A05(new NIA(c4022M8t, null, 50), c4022M8t.A0H());
                        }
                    } else if (abstractC4272MIv instanceof C3945M5k) {
                        ImagineSuggestion imagineSuggestion = ((C3945M5k) abstractC4272MIv).A00;
                        Szl szl = new Szl((Float) null, false, false);
                        T1k t1k6 = T1k.A04;
                        MEJ mej6 = c4022M8t.A01;
                        int i8 = c4022M8t.A00;
                        MmD.A0A(null, c4022M8t, new C5168Mi7(t1k6, null, null, null, CdsBottomSheetDimmingBehaviour.Default.A00, szl, mej6, null, null, c4022M8t.A0K, C6556NMe.A02(c4022M8t, 53), i8, true, false, false, false, c4022M8t.A0S, true, false), "ImagineCameraRoll", C6615NOm.A04(imagineSuggestion, c4022M8t, 54));
                        c4022M8t.A0N(C5341Mml.A00(null, null, null, null, c4022M8t.A0G, new C5161Mi0(7HS.A0v, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, C1612L7f.A03(c4022M8t, 158), 2132029433), null, null, ((MmD) c4022M8t).A00.getString(2132029187), null, null, null, 1073741482, 2J6.A07(), false, false, true, false, false, false, false));
                    }
                    throw 0S4.createAndThrow();
                }
                A08(c4022M8t, ((C3947M5m) abstractC4272MIv).A00, false, false);
            }
            c4022M8t.A0L();
        }
        C1746LCy c1746LCy2 = c4022M8t.A0A;
        if (c1746LCy2 == null) {
            AbstractC1600L6t.A1B();
            throw 0S4.createAndThrow();
        }
        csz.A0n(abstractC4272MIv);
        if (csz.areEqual(c1746LCy2.A0C, abstractC4272MIv)) {
            Yoq yoq2 = c1746LCy2.A0Y;
            while (!yoq2.AYl(yoq2.getValue(), C3953M5s.A00)) {
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    /* JADX WARN: Code duplicated, block: B:31:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a6  */
    public static final void A07(C4022M8t c4022M8t, AbstractC4272MIv abstractC4272MIv, boolean z) throws 0S4 {
        int i;
        C1746LCy c1746LCy;
        if (abstractC4272MIv instanceof C3948M5n) {
            i = 2132029376;
        } else {
            if (!(abstractC4272MIv instanceof C3950M5p)) {
                if (abstractC4272MIv instanceof C3955M5u) {
                    5Jf r0 = c4022M8t.A0P;
                    if (r0 != null) {
                        r0.AUe((CancellationException) null);
                    }
                    c4022M8t.A0P = 1G9.A05(NIA.A01(abstractC4272MIv, c4022M8t, null, 57), c4022M8t.A0H());
                    return;
                }
                if (z && c4022M8t.A0C.A0U) {
                    5Jf r1 = c4022M8t.A0P;
                    if (r1 != null) {
                        r1.AUe((CancellationException) null);
                    }
                    c4022M8t.A0P = null;
                    C1745LCx c1745LCx = c4022M8t.A0B;
                    if (c1745LCx == null) {
                        csz.A0x("editViewModel");
                    } else {
                        Dhg.A1K(c1745LCx.A0F, (Object) null, new C3944M5j(N2F.A00, C3937M5c.A00, null, null, null, null, 1.0f, false, false, true, true));
                        Dhg.A1K(c1745LCx.A03.A08, (Object) null, new C5104Mh4(001.A0z(), -1));
                        c1746LCy = c4022M8t.A0A;
                        if (c1746LCy == null) {
                            A05(c4022M8t, c1746LCy.A0B);
                            return;
                        }
                        AbstractC1600L6t.A1B();
                    }
                } else {
                    c1746LCy = c4022M8t.A0A;
                    if (c1746LCy == null) {
                        A05(c4022M8t, c1746LCy.A0B);
                        return;
                    }
                    AbstractC1600L6t.A1B();
                }
                throw 0S4.createAndThrow();
            }
            i = 2132029375;
        }
        C5341Mml c5341Mml = c4022M8t.A0G;
        String string = ((MmD) c4022M8t).A00.getString(i);
        7HS r4 = 7HS.A0v;
        C6615NOm c6615NOmA04 = C6615NOm.A04(abstractC4272MIv, c4022M8t, 52);
        c4022M8t.A0N(C5341Mml.A00(null, null, null, null, c5341Mml, new C5161Mi0(r4, MGY.A2b, null, null, null, MGV.A02, null, 0Rv.A00, c6615NOmA04, 2132029433), null, null, string, null, null, null, 1073741486, 0L, false, false, true, false, false, false, false));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0057  */
    /* JADX WARN: Code duplicated, block: B:15:0x005b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0060  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /* JADX WARN: Code duplicated, block: B:24:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x009e  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:43:0x0105  */
    /* JADX WARN: Code duplicated, block: B:44:0x0108  */
    /* JADX WARN: Code duplicated, block: B:45:0x010c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0150  */
    public static final void A08(C4022M8t c4022M8t, AbstractC4273MIw abstractC4273MIw, boolean z, boolean z2) {
        Integer num;
        QJa qJaA02;
        String str;
        Context context;
        C6209N6n c6209N6nA00;
        InterfaceC6707NSb interfaceC6707NSb;
        int iOrdinal;
        EnumC4242MHr enumC4242MHr;
        String str2;
        02y r9;
        boolean z3;
        C6615NOm c6615NOmA04;
        ImagineMEmuParams imagineMEmuParams;
        boolean z4;
        if (MmD.A0D(c4022M8t)) {
            ImagineCreateParams imagineCreateParams = c4022M8t.A0C;
            MetaAILoggingParams metaAILoggingParams = imagineCreateParams.A0B;
            String str3 = metaAILoggingParams.A04;
            String str4 = metaAILoggingParams.A0C;
            if (z2) {
                num = 0Rv.A0N;
            } else {
                num = z ? 0Rv.A0C : 0Rv.A00;
            }
            C5178MiL c5178MiL = c4022M8t.A06;
            c5178MiL.A04.add(18l.A0f());
            InterfaceC6738NTg interfaceC6738NTg = c5178MiL.A02;
            ImagineCreateParams imagineCreateParams2 = c5178MiL.A01;
            interfaceC6738NTg.EDB(EnumC4237MHm.MEMU_ONBOARDING, AbstractC5295Mlp.A00(imagineCreateParams2.A07), imagineCreateParams2.A0L);
            boolean z5 = abstractC4273MIw instanceof C3960M5z;
            if (!z5) {
                if (abstractC4273MIw instanceof C3956M5v) {
                    str = ((C3956M5v) abstractC4273MIw).A01.A09;
                } else if (abstractC4273MIw instanceof C3957M5w) {
                    List list = ((C3957M5w) abstractC4273MIw).A02.A02;
                    qJaA02 = 39B.A02(list);
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        qJaA02.add(((ImagineSuggestion) it.next()).A09);
                    }
                } else {
                    qJaA02 = QJa.A00;
                }
                context = ((MmD) c4022M8t).A00;
                c6209N6nA00 = C4718MaV.A00(c4022M8t.A0I());
                interfaceC6707NSb = ((MmD) c4022M8t).A01;
                ImagineSource imagineSource = imagineCreateParams.A07;
                iOrdinal = imagineSource.ordinal();
                if (iOrdinal != 10) {
                    enumC4242MHr = EnumC4242MHr.A01;
                } else if (iOrdinal != 11) {
                    enumC4242MHr = EnumC4242MHr.A04;
                } else {
                    enumC4242MHr = EnumC4242MHr.A02;
                }
                str2 = str4;
                if (str4 == null) {
                    str2 = "";
                }
                String str5 = metaAILoggingParams.A06;
                if (str3 != null) {
                    r9 = 02y.A00("app_session_id", str3);
                } else {
                    r9 = null;
                }
                java.util.Map mapA0E = 4NS.A0E(18r.A0L(new 02y[]{r9, str4 != null ? 02y.A00("surface_session_id", str4) : null}));
                boolean z6 = imagineCreateParams.A0S;
                if (abstractC4273MIw == null && !(abstractC4273MIw instanceof C3956M5v) && !(abstractC4273MIw instanceof C3957M5w)) {
                    if (z5) {
                        z4 = ((C3960M5z) abstractC4273MIw).A02;
                    } else if (abstractC4273MIw instanceof C3959M5y) {
                        z4 = ((C3959M5y) abstractC4273MIw).A00;
                    }
                    z3 = z4;
                }
                EnumC4245MHu enumC4245MHuA00 = AbstractC5295Mlp.A00(imagineSource);
                String str6 = imagineCreateParams.A0L;
                MB2 mb2 = MB2.MODE_DEFAULT;
                Integer num2 = 0Rv.A00;
                AbstractC1602L6v.A1N(str2, 2, qJaA02);
                c6615NOmA04 = C6615NOm.A04(abstractC4273MIw, c4022M8t, 56);
                imagineMEmuParams = new ImagineMEmuParams(enumC4242MHr, enumC4245MHuA00, mb2, imagineSource, num, num2, null, str2, str5, null, null, str6, qJaA02, mapA0E, z6, z2, false, z3, true, true, true, false, false, false, false, true);
                C3916M4g c3916M4g = C3916M4g.A00;
                if (18k.A1Y(1B2.A09(), 36318793213032385L)) {
                    InterfaceC7004NbZ interfaceC7004NbZ = c6209N6nA00.A00;
                    csz.A0q(interfaceC7004NbZ, 1);
                    interfaceC7004NbZ.FOa(imagineMEmuParams, C6558NMg.A02(c6615NOmA04, 56));
                } else {
                    MmD mmDA00 = MTP.A00(context, interfaceC6707NSb, imagineMEmuParams, new 399(41), c6615NOmA04);
                    C4718MaV c4718MaVA0I = mmDA00.A0I();
                    c4718MaVA0I.A04 = "ImagineCreationFlow";
                    c4718MaVA0I.A03 = c6209N6nA00;
                    c4718MaVA0I.A05.invoke();
                    mmDA00.A0J();
                }
            }
            str = ((C3960M5z) abstractC4273MIw).A01;
            qJaA02 = Collections.singletonList(str);
            context = ((MmD) c4022M8t).A00;
            c6209N6nA00 = C4718MaV.A00(c4022M8t.A0I());
            interfaceC6707NSb = ((MmD) c4022M8t).A01;
            ImagineSource imagineSource2 = imagineCreateParams.A07;
            iOrdinal = imagineSource2.ordinal();
            if (iOrdinal != 10) {
                enumC4242MHr = EnumC4242MHr.A01;
            } else if (iOrdinal != 11) {
                enumC4242MHr = EnumC4242MHr.A04;
            } else {
                enumC4242MHr = EnumC4242MHr.A02;
            }
            str2 = str4;
            if (str4 == null) {
                str2 = "";
            }
            String str7 = metaAILoggingParams.A06;
            if (str3 != null) {
                r9 = 02y.A00("app_session_id", str3);
            } else {
                r9 = null;
            }
            java.util.Map mapA0E2 = 4NS.A0E(18r.A0L(new 02y[]{r9, str4 != null ? 02y.A00("surface_session_id", str4) : null}));
            boolean z7 = imagineCreateParams.A0S;
            if (abstractC4273MIw == null) {
            }
            EnumC4245MHu enumC4245MHuA01 = AbstractC5295Mlp.A00(imagineSource2);
            String str8 = imagineCreateParams.A0L;
            MB2 mb3 = MB2.MODE_DEFAULT;
            Integer num3 = 0Rv.A00;
            AbstractC1602L6v.A1N(str2, 2, qJaA02);
            c6615NOmA04 = C6615NOm.A04(abstractC4273MIw, c4022M8t, 56);
            imagineMEmuParams = new ImagineMEmuParams(enumC4242MHr, enumC4245MHuA01, mb3, imagineSource2, num, num3, null, str2, str7, null, null, str8, qJaA02, mapA0E2, z7, z2, false, z3, true, true, true, false, false, false, false, true);
            C3916M4g c3916M4g2 = C3916M4g.A00;
            if (18k.A1Y(1B2.A09(), 36318793213032385L)) {
                InterfaceC7004NbZ interfaceC7004NbZ2 = c6209N6nA00.A00;
                csz.A0q(interfaceC7004NbZ2, 1);
                interfaceC7004NbZ2.FOa(imagineMEmuParams, C6558NMg.A02(c6615NOmA04, 56));
            } else {
                MmD mmDA01 = MTP.A00(context, interfaceC6707NSb, imagineMEmuParams, new 399(41), c6615NOmA04);
                C4718MaV c4718MaVA0I2 = mmDA01.A0I();
                c4718MaVA0I2.A04 = "ImagineCreationFlow";
                c4718MaVA0I2.A03 = c6209N6nA00;
                c4718MaVA0I2.A05.invoke();
                mmDA01.A0J();
            }
        }
    }

    public static final boolean A09(C4022M8t c4022M8t) {
        Object objA0U = c4022M8t.A09.A00.A0U();
        String strA02 = c4022M8t.A0I().A02();
        return (objA0U == null || (objA0U instanceof C3954M5t) || "ImagineLoadingScreen".equals(strA02) || "MetaAINuxScreen".equals(strA02)) ? false : true;
    }

    @Override // X.InterfaceC6712NSg
    public void E8U() {
        A0J();
    }
}
