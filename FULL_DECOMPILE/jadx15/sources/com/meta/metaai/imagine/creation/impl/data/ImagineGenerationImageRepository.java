package com.meta.metaai.imagine.creation.impl.data;

import X.001;
import X.04M;
import X.0Rv;
import X.0S4;
import X.0Up;
import X.18k;
import X.18l;
import X.18m;
import X.1DJ;
import X.1HI;
import X.1L5;
import X.1Zw;
import X.1wa;
import X.2Cx;
import X.39B;
import X.3Bc;
import X.3Bd;
import X.3Bf;
import X.562;
import X.5Bx;
import X.5Jf;
import X.5dB;
import X.5zU;
import X.8Jm;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC4275MIy;
import X.AbstractC4956MeQ;
import X.C3961M6f;
import X.C3962M6g;
import X.C3963M6h;
import X.C4330MLb;
import X.C4357MMh;
import X.C4792Mbj;
import X.C4828McK;
import X.C5127MhR;
import X.C5310MmB;
import X.C6352NCb;
import X.C6436NGe;
import X.C6437NGf;
import X.C6446NHt;
import X.ComponentCallbacks2C5363Mn9;
import X.Dhg;
import X.Dhh;
import X.FbF;
import X.Fuk;
import X.InterfaceC6707NSb;
import X.InterfaceC6831NXa;
import X.M4F;
import X.M5J;
import X.MBY;
import X.MC4;
import X.MCP;
import X.MGL;
import X.MNV;
import X.MU1;
import X.N4U;
import X.NHp;
import X.NHq;
import X.NIA;
import X.NIC;
import X.NXZ;
import X.QJX;
import X.QJa;
import X.QJb;
import X.Yoq;
import X.adW;
import X.afs;
import X.csz;
import X.fum;
import X.fvE;
import android.app.Application;
import android.util.LruCache;
import com.meta.metaai.imagine.creation.model.EntrypointContextParams;
import com.meta.metaai.imagine.memu.impl.FoaImagineMemuProfileChecker;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class ImagineGenerationImageRepository {
    public MBY A00;
    public final Application A01;
    public final adW A02;
    public final C5310MmB A03;
    public final M5J A04;
    public final ComponentCallbacks2C5363Mn9 A05;
    public final C4330MLb A06;
    public final ImageAspectRatio A07;
    public final ImagineNetworkService A08;
    public final 5zU A09;
    public final Yoq A0A;
    public final Yoq A0B;
    public final Yoq A0C;
    public final Fuk A0D;
    public final Fuk A0E;
    public final Fuk A0F;
    public final boolean A0G;
    public final boolean A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final InterfaceC6707NSb A0K;
    public final EntrypointContextParams A0L;
    public final MetaAIFeedbackNetworkService A0M;
    public final String A0N;
    public final boolean A0O;
    public final boolean A0P;

    public ImagineGenerationImageRepository(Application application, adW adw, InterfaceC6707NSb interfaceC6707NSb, C5310MmB c5310MmB, EntrypointContextParams entrypointContextParams, ImageAspectRatio imageAspectRatio, ImagineNetworkService imagineNetworkService, MetaAIFeedbackNetworkService metaAIFeedbackNetworkService, String str, 5zU r34, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        Object next;
        Object value;
        String str2;
        ImagineGeneratedMedia imagineGeneratedMedia;
        ImagineGeneratedMedia imagineGeneratedMedia2;
        csz.A0f(application);
        csz.A0g(imagineNetworkService);
        csz.A0i(c5310MmB);
        this.A09 = r34;
        this.A0K = interfaceC6707NSb;
        this.A01 = application;
        this.A08 = imagineNetworkService;
        this.A07 = imageAspectRatio;
        this.A03 = c5310MmB;
        this.A0M = metaAIFeedbackNetworkService;
        this.A0G = z;
        this.A0H = z2;
        this.A0N = str;
        this.A0J = z3;
        this.A0O = z4;
        this.A0P = z5;
        this.A0I = z6;
        this.A02 = adw;
        this.A0L = entrypointContextParams;
        this.A06 = (C4330MLb) 1DJ.A06(interfaceC6707NSb, 131281);
        M5J m5j = new M5J();
        this.A04 = m5j;
        ComponentCallbacks2C5363Mn9 componentCallbacks2C5363Mn9 = new ComponentCallbacks2C5363Mn9();
        componentCallbacks2C5363Mn9.A00 = new LruCache(10);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = componentCallbacks2C5363Mn9;
        3Bf r0 = 3Bd.A00((Object) null);
        this.A0A = r0;
        this.A0D = Dhg.A10((5Jf) null, r0);
        QJa qJa = QJa.A00;
        SpotlightItem spotlightItem = new SpotlightItem();
        spotlightItem.A01 = null;
        spotlightItem.A00 = null;
        spotlightItem.A04 = false;
        spotlightItem.A02 = qJa;
        spotlightItem.A03 = qJa;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        MNV mnv = new MNV();
        mnv.A00 = spotlightItem;
        mnv.A01 = qJa;
        3Bf r1 = Dhh.A0y(mnv);
        this.A0C = r1;
        this.A0F = Dhg.A10((5Jf) null, r1);
        3Bf r2 = 3Bd.A00(N4U.A00);
        this.A0B = r2;
        this.A0E = Dhg.A10((5Jf) null, r2);
        this.A00 = MBY.UNKNOWN;
        application.registerComponentCallbacks(m5j);
        C4330MLb c4330MLb = this.A06;
        C4792Mbj c4792Mbj = c4330MLb.A02;
        if (c4792Mbj == null) {
            MNV mnv2 = c4330MLb.A03;
            if (mnv2 == null || !this.A0H) {
                return;
            }
            List list = mnv2.A01;
            ArrayList arrayListA0z = 001.A0z();
            for (Object obj : list) {
                if (((C5127MhR) obj).A02 != 0Rv.A01) {
                    arrayListA0z.add(obj);
                }
            }
            while (!AbstractC1601L6u.A1b(mnv2, this.A0C)) {
            }
            ArrayList arrayListA0z2 = 001.A0z();
            Iterator it = arrayListA0z.iterator();
            while (it.hasNext()) {
                C5127MhR c5127MhRA0g = AbstractC1600L6t.A0g(it);
                Iterator it2 = mnv2.A00.A02.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!csz.areEqual(((ImagineSuggestion) next).A09, c5127MhRA0g.A03));
                ImagineSuggestion imagineSuggestion = (ImagineSuggestion) next;
                if (imagineSuggestion != null) {
                    arrayListA0z2.add(new C4828McK(imagineSuggestion.A03 == MC4.MEMU ? MGL.MEMU : MGL.IMAGINE, imagineSuggestion.A04, imagineSuggestion.A09, imagineSuggestion.A05, -1, true, true, false, false));
                }
            }
            1wa.A03(this.A09, new fvE(2Cx.A01(new FbF(arrayListA0z2, this, (5Bx) null, 10, false)), this, 73));
            return;
        }
        if (this.A0H) {
            List list2 = c4792Mbj.A02;
            ArrayList arrayListA0z3 = 001.A0z();
            for (Object obj2 : list2) {
                C5127MhR c5127MhR = (C5127MhR) obj2;
                csz.A0q(c5127MhR, 0);
                boolean z7 = false;
                if (c5127MhR.A02 == 0Rv.A01 && ((imagineGeneratedMedia2 = c5127MhR.A01) == null || !18m.A1V(imagineGeneratedMedia2.A05, false))) {
                    z7 = true;
                }
                if (18l.A1Z(z7)) {
                    arrayListA0z3.add(obj2);
                }
            }
            Yoq yoq = this.A0A;
            do {
                value = yoq.getValue();
                str2 = c4792Mbj.A01;
            } while (!yoq.AYl(value, new C4792Mbj(str2, arrayListA0z3, c4792Mbj.A00, c4792Mbj.A03)));
            C5127MhR c5127MhR2 = (C5127MhR) QJb.A0y(arrayListA0z3);
            ImagineGeneratedMedia imagineGeneratedMedia3 = c5127MhR2 != null ? c5127MhR2.A01 : null;
            ArrayList arrayListA0z4 = 001.A0z();
            for (Object obj3 : list2) {
                C5127MhR c5127MhR3 = (C5127MhR) obj3;
                csz.A0q(c5127MhR3, 0);
                boolean z8 = false;
                if (c5127MhR3.A02 == 0Rv.A01 && ((imagineGeneratedMedia = c5127MhR3.A01) == null || !18m.A1V(imagineGeneratedMedia.A05, false))) {
                    z8 = true;
                }
                if (!18l.A1Z(z8)) {
                    arrayListA0z4.add(obj3);
                }
            }
            if (arrayListA0z4.isEmpty()) {
                return;
            }
            A08(null, imagineGeneratedMedia3 != null ? imagineGeneratedMedia3.A04 : null, str2, imagineGeneratedMedia3 != null ? imagineGeneratedMedia3.A07 : null, arrayListA0z4.size(), false, false, this.A0I, false, false, false, true);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final C4792Mbj A00(C4792Mbj c4792Mbj, C4828McK c4828McK, AbstractC4275MIy abstractC4275MIy, boolean z) throws 0Up {
        int iIntValue;
        Integer numValueOf = Integer.valueOf(c4828McK.A00);
        if (!z) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            Iterator it = c4792Mbj.A02.iterator();
            iIntValue = 0;
            while (true) {
                if (!it.hasNext()) {
                    iIntValue = -1;
                    break;
                }
                if (AbstractC1600L6t.A0g(it).A02 == 0Rv.A00) {
                    break;
                }
                iIntValue++;
            }
        } else {
            iIntValue = numValueOf.intValue();
        }
        C5127MhR c5127MhRA02 = A02(abstractC4275MIy, c4828McK.A02, c4828McK.A04);
        ArrayList arrayListA1F = QJb.A1F(c4792Mbj.A02);
        if (iIntValue != -1) {
            arrayListA1F.set(iIntValue, c5127MhRA02);
        } else {
            arrayListA1F.add(c5127MhRA02);
        }
        return new C4792Mbj(c4792Mbj.A01, arrayListA1F, c4792Mbj.A00, c4792Mbj.A03);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final C4792Mbj A01(C4792Mbj c4792Mbj, SuggestionsPromptMetadata suggestionsPromptMetadata, String str, List list, int i) throws 0S4 {
        List list2 = c4792Mbj.A02;
        int i2 = 0;
        int iMax = Math.max(0, AbstractC1600L6t.A0C(list2, i));
        int iMin = Math.min(list2.size(), list.size() + iMax);
        ArrayList arrayListA11 = 001.A11(list2);
        5dB it = 3Bc.A0J(arrayListA11.subList(iMax, iMin)).iterator();
        while (it.hasNext()) {
            it.A00();
            int i3 = i2 + 1;
            if (i2 < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            arrayListA11.set(iMax + i2, A02((AbstractC4275MIy) list.get(i2), suggestionsPromptMetadata, str));
            i2 = i3;
        }
        if (!(arrayListA11 instanceof Collection) || !arrayListA11.isEmpty()) {
            Iterator it2 = arrayListA11.iterator();
            while (it2.hasNext()) {
                Integer num = AbstractC1600L6t.A0g(it2).A02;
                Integer num2 = 0Rv.A0C;
                if (num == num2) {
                    int size = arrayListA11.size();
                    for (int size2 = (arrayListA11.size() - i) + list.size(); size2 < size; size2++) {
                        arrayListA11.set(size2, new C5127MhR(null, null, num2, str));
                    }
                    break;
                }
            }
        }
        int i4 = c4792Mbj.A00;
        boolean z = c4792Mbj.A03;
        csz.A0n(str);
        return new C4792Mbj(str, arrayListA11, i4, z);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final C5127MhR A02(AbstractC4275MIy abstractC4275MIy, SuggestionsPromptMetadata suggestionsPromptMetadata, String str) throws 0Up {
        ImagineError imagineError;
        Integer num;
        ImagineGeneratedMedia imagineGeneratedMediaA00;
        if (abstractC4275MIy instanceof C3962M6g) {
            num = 0Rv.A01;
            imagineError = null;
            imagineGeneratedMediaA00 = ImagineGeneratedMedia.A00(null, ((C3962M6g) abstractC4275MIy).A00, suggestionsPromptMetadata, null, null, null, null, 8384511);
        } else {
            if (!(abstractC4275MIy instanceof C3961M6f)) {
                if (csz.areEqual(abstractC4275MIy, C3963M6h.A00)) {
                    return new C5127MhR(null, null, 0Rv.A00, str);
                }
                throw 18k.A1A();
            }
            imagineError = ((C3961M6f) abstractC4275MIy).A00;
            num = imagineError instanceof ImagineError.Cancelled ? 0Rv.A00 : 0Rv.A0C;
            imagineGeneratedMediaA00 = null;
        }
        return new C5127MhR(imagineError, imagineGeneratedMediaA00, num, str);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    public static final MNV A03(C4828McK c4828McK, MNV mnv, AbstractC4275MIy abstractC4275MIy, boolean z) throws 0Up {
        int iIntValue;
        Integer numValueOf = Integer.valueOf(c4828McK.A00);
        if (!z) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            Iterator it = mnv.A01.iterator();
            iIntValue = 0;
            while (true) {
                if (!it.hasNext()) {
                    iIntValue = -1;
                    break;
                }
                if (AbstractC1600L6t.A0g(it).A02 == 0Rv.A00) {
                    break;
                }
                iIntValue++;
            }
        } else {
            iIntValue = numValueOf.intValue();
        }
        C5127MhR c5127MhRA02 = A02(abstractC4275MIy, c4828McK.A02, c4828McK.A04);
        ArrayList arrayListA1F = QJb.A1F(mnv.A01);
        if (iIntValue != -1) {
            arrayListA1F.set(iIntValue, c5127MhRA02);
        } else {
            arrayListA1F.add(c5127MhRA02);
        }
        SpotlightItem spotlightItem = mnv.A00;
        MNV mnv2 = new MNV();
        mnv2.A00 = spotlightItem;
        mnv2.A01 = arrayListA1F;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mnv2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final 5Jf A04(ImagineGenerationImageRepository imagineGenerationImageRepository, SpotlightItem spotlightItem, Integer num, List list, boolean z) throws 0S4 {
        Object value;
        int size;
        boolean zIsEmpty;
        MNV mnv;
        SuggestionsPromptMetadata suggestionsPromptMetadata;
        String str;
        ArrayList arrayListA1D = QJb.A1D(spotlightItem.A03, spotlightItem.A02);
        Yoq yoq = imagineGenerationImageRepository.A0C;
        do {
            value = yoq.getValue();
            size = list.size();
            zIsEmpty = ((MNV) value).A01.isEmpty();
            ArrayList arrayListA02 = 39B.A02(arrayListA1D);
            Iterator it = arrayListA1D.iterator();
            while (it.hasNext()) {
                arrayListA02.add(new C5127MhR(null, null, 0Rv.A00, ((ImagineSuggestion) it.next()).A09));
            }
            ArrayList arrayListA1D2 = QJb.A1D(arrayListA02, list);
            mnv = new MNV();
            mnv.A00 = spotlightItem;
            mnv.A01 = arrayListA1D2;
        } while (!AbstractC1600L6t.A1a(value, mnv, yoq));
        ArrayList arrayListA03 = 39B.A02(arrayListA1D);
        int i = 0;
        for (Object obj : arrayListA1D) {
            int i2 = i + 1;
            if (i < 0) {
                3Bc.A0L();
                throw 0S4.createAndThrow();
            }
            ImagineSuggestion imagineSuggestion = (ImagineSuggestion) obj;
            MGL mgl = imagineSuggestion.A03 == MC4.MEMU ? MGL.MEMU : MGL.IMAGINE;
            arrayListA03.add(new C4828McK(mgl, imagineSuggestion.A04, imagineSuggestion.A09, imagineSuggestion.A05, i + size, true, num == 0Rv.A01 && mgl == MGL.MEMU && ((suggestionsPromptMetadata = imagineSuggestion.A04) == null || (str = suggestionsPromptMetadata.A01) == null || QJX.A19(str)), false, zIsEmpty));
            i = i2;
        }
        return 1wa.A03(imagineGenerationImageRepository.A09, new ImagineGenerationImageRepository$generateImagesForTopic$.inlined.map.1(imagineGenerationImageRepository, 2Cx.A01(z ? new NIC(arrayListA03, imagineGenerationImageRepository, (5Bx) null, 53) : new FbF(arrayListA03, imagineGenerationImageRepository, (5Bx) null, 10, false)), z));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    public final Enum A05(InterfaceC6707NSb interfaceC6707NSb, 5Bx r7) {
        C6436NGe c6436NGeA00;
        MBY mby;
        if (r7 instanceof C6436NGe) {
            c6436NGeA00 = (C6436NGe) r7;
            if (c6436NGeA00.$t == 11) {
                int i = c6436NGeA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6436NGeA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6436NGeA00 = C6436NGe.A00(this, r7, 11);
                }
            } else {
                c6436NGeA00 = C6436NGe.A00(this, r7, 11);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(this, r7, 11);
        }
        Object objA00 = c6436NGeA00.A02;
        1HI r2 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            C6436NGe.A02(c6436NGeA00);
            objA00 = new FoaImagineMemuProfileChecker().A00(interfaceC6707NSb, c6436NGeA00);
            if (objA00 == r2) {
                return r2;
            }
        } else {
            if (i2 != 1) {
                throw 18k.A0i();
            }
            04M.A01(objA00);
        }
        8Jm r3 = (afs) objA00;
        if (r3 instanceof 8Jm) {
            mby = 001.A1V(r3.A00) ? MBY.CREATED : MBY.NOT_CREATED;
        } else {
            mby = MBY.UNKNOWN;
        }
        this.A00 = mby;
        return mby;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:36:0x0078  */
    public final Object A06(MCP mcp, String str, String str2, 5Bx r15) throws 0Up {
        C6437NGf c6437NGfA00;
        if (r15 instanceof C6437NGf) {
            c6437NGfA00 = (C6437NGf) r15;
            if (c6437NGfA00.$t == 16) {
                int i = c6437NGfA00.A00;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c6437NGfA00.A00 = i - Integer.MIN_VALUE;
                } else {
                    c6437NGfA00 = C6437NGf.A00(this, r15, 16);
                }
            } else {
                c6437NGfA00 = C6437NGf.A00(this, r15, 16);
            }
        } else {
            c6437NGfA00 = C6437NGf.A00(this, r15, 16);
        }
        Object objA00 = c6437NGfA00.A04;
        1HI r2 = 1HI.A02;
        int i2 = c6437NGfA00.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            if (str != null && str2 != null) {
                MetaAIFeedbackNetworkService metaAIFeedbackNetworkService = this.A0M;
                String strA00 = AbstractC4956MeQ.A00(mcp);
                C6437NGf.A02(c6437NGfA00, 1);
                objA00 = metaAIFeedbackNetworkService.A00(str, str2, strA00, "IMAGINE", "FOA_INTENTS", null, c6437NGfA00);
                if (objA00 == r2) {
                    return r2;
                }
            }
            return 001.A0L();
        }
        if (i2 != 1) {
            throw 18k.A0i();
        }
        04M.A01(objA00);
        8Jm r3 = (afs) objA00;
        if (r3 instanceof 8Jm) {
            NXZ nxzDfM = ((InterfaceC6831NXa) r3.A00).DfM();
            r3 = AbstractC1600L6t.A0e(Boolean.valueOf(nxzDfM != null && nxzDfM.DAs()));
        } else if (!(r3 instanceof M4F)) {
            throw 18k.A1A();
        }
        if (r3 instanceof 8Jm) {
            return r3.A00;
        }
        if (!(r3 instanceof M4F)) {
            throw 18k.A1A();
        }
        return 001.A0L();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000a  */
    public final 5Jf A07(C4357MMh c4357MMh, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        int i;
        C6352NCb c6352NCb;
        int i2;
        if (z4) {
            i = z ? 16 : 8;
        }
        Yoq yoq = this.A0B;
        while (!yoq.AYl(yoq.getValue(), N4U.A00)) {
        }
        ImagineNetworkService imagineNetworkService = this.A08;
        if (c4357MMh == null) {
            c6352NCb = new C6352NCb(imagineNetworkService, MU1.A00(imagineNetworkService.A04.A00, ImagineNetworkService.A01(this.A0L, this.A07, imagineNetworkService.A03, imagineNetworkService.A05, imagineNetworkService.A06, i, imagineNetworkService.A00, z, z4, this.A0P, z2, z3, z5)), 5);
            i2 = 45;
        } else {
            c6352NCb = new C6352NCb(imagineNetworkService, c4357MMh.A00(), 4);
            i2 = 46;
        }
        return 1wa.A03(this.A09, AbstractC1601L6u.A0g(new NIA(this, null, i2), c6352NCb));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    public final 5Jf A08(C5127MhR c5127MhR, SuggestionsPromptMetadata suggestionsPromptMetadata, String str, String str2, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        Object value;
        List listA1D;
        int size;
        boolean zEquals;
        boolean z8;
        ArrayList arrayListA10;
        562 r5;
        fum nHq;
        MGL mgl;
        csz.A0q(str, 0);
        Yoq yoq = this.A0A;
        do {
            value = yoq.getValue();
            C4792Mbj c4792Mbj = (C4792Mbj) value;
            listA1D = z7 ? QJb.A1D(3Bc.A0E(c5127MhR), c4792Mbj != null ? c4792Mbj.A02 : QJa.A00) : 3Bc.A0E(c5127MhR);
            size = listA1D.size();
            zEquals = str.equals(c4792Mbj != null ? c4792Mbj.A01 : null);
            if (c4792Mbj != null) {
                z8 = c4792Mbj.A02.isEmpty();
            }
            arrayListA10 = 001.A10(i);
            for (int i2 = 0; i2 < i; i2++) {
                arrayListA10.add(new C5127MhR(null, null, 0Rv.A00, str));
            }
        } while (!yoq.AYl(value, new C4792Mbj(str, QJb.A1D(arrayListA10, listA1D), i, false)));
        1L5 r6 = 1Zw.A0H(0, i);
        ArrayList arrayListA02 = 39B.A02(r6);
        Iterator it = r6.iterator();
        while (it.hasNext()) {
            int iA06 = 18k.A06(it);
            if (this.A0P && this.A0O) {
                mgl = MGL.MEMU_STICKERS;
            } else if (str2 != null && str.equalsIgnoreCase(this.A0N) && this.A0O) {
                mgl = MGL.MEMU_IN_FEED;
            } else if (this.A0O) {
                mgl = MGL.MEMU;
            } else {
                mgl = (z3 && iA06 == 0) ? MGL.IMAGINE_IG_PERSONALIZATION : MGL.IMAGINE;
            }
            arrayListA02.add(new C4828McK(mgl, suggestionsPromptMetadata, str, str2, iA06 + size, z, z2, zEquals, z8));
        }
        if (z6) {
            r5 = 2Cx.A01(new C6446NHt(this, (C4828McK) QJb.A0x(arrayListA02), (5Bx) null, i, 1));
            nHq = new NHp(this, (5Bx) null, i, 3);
        } else if (z4) {
            r5 = 2Cx.A01(new NIC(arrayListA02, this, (5Bx) null, 53));
            nHq = new NHq(this, (5Bx) null, 4, z4);
        } else if (z5) {
            r5 = 2Cx.A01(new C6446NHt(this, (C4828McK) QJb.A0x(arrayListA02), (5Bx) null, i, 0));
            nHq = new NHp(this, (5Bx) null, i, 4);
        } else {
            r5 = 2Cx.A01(new FbF(arrayListA02, this, (5Bx) null, 10, false));
            nHq = new NHq(this, (5Bx) null, 5, z4);
        }
        return 1wa.A03(this.A09, AbstractC1601L6u.A0g(nHq, r5));
    }

    public final void A09() {
        Yoq yoq = this.A0A;
        while (!yoq.AYl(yoq.getValue(), (Object) null)) {
        }
    }

    public final void A0A() {
        C4330MLb c4330MLb = this.A06;
        c4330MLb.A05 = false;
        c4330MLb.A01 = null;
        c4330MLb.A02 = null;
        c4330MLb.A03 = null;
        c4330MLb.A04 = null;
    }
}
