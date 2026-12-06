package X;

import android.app.Application;
import android.graphics.Bitmap;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import app.hushmessenger.extension.TonePalette;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.model.PopoverParams;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import com.meta.metaai.shared.feedback.data.MetaAIFeedbackNetworkService;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LCy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1746LCy extends AndroidViewModel {
    public int A00;
    public Application A01;
    public C4357MMh A02;
    public InterfaceC6707NSb A03;
    public MBX A04;
    public C5178MiL A05;
    public C5213Mjp A06;
    public C5310MmB A07;
    public ImagineGenerationImageRepository A08;
    public C4717MaU A09;
    public C4693Ma0 A0A;
    public AbstractC4346MLr A0B;
    public AbstractC4272MIv A0C;
    public ImagineCreateParams A0D;
    public ImagineFeature A0E;
    public PopoverParams A0F;
    public ImagineNetworkService A0G;
    public MB3 A0H;
    public MetaAIFeedbackNetworkService A0I;
    public MetaAINuxRepository A0J;
    public InterfaceC6751NTv A0K;
    public String A0L;
    public String A0M;
    public List A0N;
    public 0V3 A0O;
    public 1Vl A0P;
    public Function0 A0Q;
    public 5Jf A0R;
    public 5Jf A0S;
    public 5Jf A0T;
    public Scg A0U;
    public Scg A0V;
    public Yoq A0W;
    public Yoq A0X;
    public Yoq A0Y;
    public Yoq A0Z;
    public Yoq A0a;
    public Yoq A0b;
    public Fuk A0c;
    public Fuk A0d;
    public Fuk A0e;
    public Fuk A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public boolean A0q;
    public String[] A0r;

    /* JADX WARN: Code duplicated, block: B:22:0x0079  */
    /* JADX WARN: Code duplicated, block: B:24:0x007f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0082  */
    public static final C5127MhR A00(C1746LCy c1746LCy, ImagineSuggestion imagineSuggestion) {
        02y r27;
        String str;
        Integer num = 0Rv.A01;
        String str2 = imagineSuggestion.A08;
        PromptSummaryData promptSummaryData = null;
        if (str2 == null) {
            return null;
        }
        String str3 = imagineSuggestion.A09;
        String str4 = imagineSuggestion.A0C;
        String str5 = imagineSuggestion.A0B;
        MCF mcf = MCF.IMAGE;
        ImagineCreateParams imagineCreateParams = c1746LCy.A0D;
        MediaEditParams mediaEditParams = imagineCreateParams.A08;
        if (mediaEditParams != null) {
            Integer num2 = mediaEditParams.A05;
            Integer num3 = mediaEditParams.A04;
            if (num2 != null && num3 != null) {
                r27 = 02y.A00(num2, num3);
            } else if (imagineCreateParams.A04 == ImageAspectRatio.SQUARE) {
                r27 = ImagineNetworkService.A0E;
            } else {
                r27 = ImagineNetworkService.A0D;
            }
        } else if (imagineCreateParams.A04 == ImageAspectRatio.SQUARE) {
            r27 = ImagineNetworkService.A0E;
        } else {
            r27 = ImagineNetworkService.A0D;
        }
        MGL mgl = imagineSuggestion.A03 == MC4.MEMU ? MGL.MEMU : MGL.IMAGINE;
        SuggestionsPromptMetadata suggestionsPromptMetadata = imagineSuggestion.A04;
        if (suggestionsPromptMetadata != null && (str = suggestionsPromptMetadata.A05) != null) {
            PromptSummaryData promptSummaryData2 = new PromptSummaryData();
            promptSummaryData2.A00 = num;
            promptSummaryData2.A03 = str;
            promptSummaryData2.A01 = null;
            promptSummaryData2.A02 = null;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            promptSummaryData = promptSummaryData2;
        }
        return new C5127MhR(null, new ImagineGeneratedMedia(mcf, mgl, promptSummaryData, null, suggestionsPromptMetadata, null, str2, "", str3, null, str4, str5, null, null, null, null, null, imagineSuggestion.A0A, null, 001.A0z(), r27, imagineSuggestion.A0E, false), num, str3);
    }

    public static final void A01(C1746LCy c1746LCy) {
        if (c1746LCy.A0R.isCancelled()) {
            return;
        }
        c1746LCy.A0R.AUe((CancellationException) null);
    }

    public static final void A02(C1746LCy c1746LCy) {
        N4S n4s;
        List list;
        ImagineGenerationImageRepository imagineGenerationImageRepository = c1746LCy.A08;
        Object value = imagineGenerationImageRepository.A0B.getValue();
        if (!(value instanceof N4S) || (n4s = (N4S) value) == null || (list = n4s.A01) == null || !(!list.isEmpty())) {
            A03(c1746LCy);
        }
        A05(c1746LCy, new C3939M5e((NRY) imagineGenerationImageRepository.A0E.getValue(), false), false);
    }

    public static final void A03(C1746LCy c1746LCy) {
        c1746LCy.A0T.AUe((CancellationException) null);
        c1746LCy.A0T = c1746LCy.A08.A07(c1746LCy.A02, c1746LCy.A0m, c1746LCy.A0o, c1746LCy.A0k, !c1746LCy.A0n, c1746LCy.A0l);
    }

    public static final void A04(C1746LCy c1746LCy) {
        Object value;
        Object c3939M5e;
        C3939M5e c3939M5e2;
        if (c1746LCy.A0i) {
            c1746LCy.A0j = true;
        }
        Yoq yoq = c1746LCy.A0X;
        do {
            value = yoq.getValue();
            c3939M5e = (AbstractC4346MLr) value;
            if ((c3939M5e instanceof C3939M5e) && (c3939M5e2 = (C3939M5e) c3939M5e) != null) {
                NRY nry = c3939M5e2.A00;
                csz.A0q(nry, 0);
                c3939M5e = new C3939M5e(nry, false);
            }
        } while (!yoq.AYl(value, c3939M5e));
    }

    public static final void A05(C1746LCy c1746LCy, AbstractC4346MLr abstractC4346MLr, boolean z) {
        C3941M5g c3941M5g;
        C4792Mbj c4792Mbj;
        1Vl r3 = c1746LCy.A0P;
        if (!r3.isEmpty() && r3.A0R().getClass() == abstractC4346MLr.getClass()) {
            r3.removeFirst();
        }
        if (r3.isEmpty() && z) {
            r3.addFirst(new C3939M5e((NRY) c1746LCy.A08.A0E.getValue(), false));
        }
        r3.addFirst(abstractC4346MLr);
        while (!AbstractC1601L6u.A1b(abstractC4346MLr, c1746LCy.A0X)) {
        }
        if (!(abstractC4346MLr instanceof C3941M5g) || (c4792Mbj = (c3941M5g = (C3941M5g) abstractC4346MLr).A00) == null) {
            return;
        }
        A0C(c1746LCy, c4792Mbj.A01, c3941M5g.A01, false, ((C5150Mhp) c1746LCy.A0Z.getValue()).A03);
    }

    public static final void A06(C1746LCy c1746LCy, AbstractC4272MIv abstractC4272MIv) {
        while (!AbstractC1601L6u.A1b(abstractC4272MIv, c1746LCy.A0Y)) {
        }
    }

    public static final void A07(C1746LCy c1746LCy, AbstractC4273MIw abstractC4273MIw) {
        if (c1746LCy.A0m) {
            C3947M5m c3947M5m = new C3947M5m();
            c3947M5m.A00 = abstractC4273MIw;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            A06(c1746LCy, c3947M5m);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:51:0x00e7  */
    public static final void A08(C1746LCy c1746LCy, ImagineSuggestion imagineSuggestion, int i) throws 0Up {
        String str;
        ImagineSuggestion imagineSuggestion2;
        N4S n4s;
        List list;
        int iA07 = 7Br.A07(imagineSuggestion.A00, 0);
        if (iA07 == 1) {
            str = "contextual";
        } else if (iA07 == 3) {
            str = "user_generated";
        } else {
            if (iA07 != 2 && iA07 != 0) {
                throw 18k.A1A();
            }
            str = "suggested";
        }
        c1746LCy.A0M = str;
        C5178MiL c5178MiL = c1746LCy.A05;
        MC4 mc4 = imagineSuggestion.A03;
        boolean zA1W = 001.A1W(mc4, MC4.MEMU);
        boolean z = imagineSuggestion.A0E;
        String strName = mc4.name();
        String str2 = imagineSuggestion.A0A;
        c5178MiL.A09(str, strName, String.valueOf(str2), i, zA1W, false, z);
        C5213Mjp.A00(c1746LCy.A06, "icebreaker_tile_clicked");
        int iOrdinal = mc4.ordinal();
        if (iOrdinal != 8) {
            if (iOrdinal == 16) {
                MMG mmg = (MMG) c1746LCy.A0O.getValue();
                if (mmg != null) {
                    mmg.A00(MHU.ICEBREAKER_CLICK, true);
                }
            } else if (iOrdinal != 9) {
                if (iOrdinal != 3 && iOrdinal != 17) {
                    return;
                }
                if (c1746LCy.A0l) {
                    C3945M5k c3945M5k = new C3945M5k();
                    c3945M5k.A00 = imagineSuggestion;
                    $StoreFenceHelper.DUMMY_VOLATILE = 0;
                    A06(c1746LCy, c3945M5k);
                    return;
                }
            } else if (c1746LCy.A08.A00 == MBY.NOT_CREATED) {
                C3956M5v c3956M5v = new C3956M5v();
                c3956M5v.A01 = imagineSuggestion;
                c3956M5v.A00 = i;
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                A07(c1746LCy, c3956M5v);
                return;
            }
        }
        Object value = c1746LCy.A08.A0E.getValue();
        if ((value instanceof N4S) && (n4s = (N4S) value) != null && (list = n4s.A01) != null) {
            Iterator it = list.iterator();
            while (it.hasNext() && !csz.areEqual(((ImagineSuggestion) it.next()).A0A, str2)) {
            }
            list.size();
        }
        String str3 = imagineSuggestion.A09;
        A0C(c1746LCy, str3, null, false, imagineSuggestion.A0D);
        if (z) {
            imagineSuggestion2 = imagineSuggestion;
            if (c1746LCy.A0D.A0F != 0Rv.A01) {
                imagineSuggestion2 = null;
            }
        } else {
            imagineSuggestion2 = null;
        }
        A09(c1746LCy, imagineSuggestion2, imagineSuggestion.A04, str3, null);
    }

    public static final void A09(C1746LCy c1746LCy, ImagineSuggestion imagineSuggestion, SuggestionsPromptMetadata suggestionsPromptMetadata, String str, String str2) {
        MMG mmg;
        boolean zEquals;
        MHU mhu;
        c1746LCy.A0p = true;
        String strA12 = 4HW.A12(str);
        boolean z = c1746LCy.A0m;
        if (z && Dhi.A1Y(c1746LCy.A0b) && c1746LCy.A08.A00 == MBY.NOT_CREATED) {
            C5213Mjp.A00(c1746LCy.A06, "icebreakers_screen_launch_memu_onboarding");
            A07(c1746LCy, new C3960M5z(suggestionsPromptMetadata, strA12, str2, false));
            return;
        }
        AbstractC4346MLr abstractC4346MLr = c1746LCy.A0B;
        if (abstractC4346MLr instanceof C3939M5e) {
            C5213Mjp.A00(c1746LCy.A06, "icebreakers_screen_prompt_submitted");
            c1746LCy.A05.A06(MHO.ICEBREAKER, c1746LCy.A0M, z && A0D(c1746LCy, strA12));
            if (c1746LCy.A0E == ImagineFeature.STICKER_CREATION && c1746LCy.A0n && (mmg = (MMG) c1746LCy.A0O.getValue()) != null) {
                zEquals = "suggested".equals(c1746LCy.A0M);
                mhu = MHU.GENERATE_BUTTON_CLICK;
                mmg.A00(mhu, Boolean.valueOf(zEquals));
            }
        } else if (abstractC4346MLr instanceof C3941M5g) {
            C5213Mjp.A00(c1746LCy.A06, "result_screen_prompt_submitted");
            c1746LCy.A05.A06(MHO.RESULT, c1746LCy.A0M, z && A0D(c1746LCy, strA12));
            if (c1746LCy.A0E == ImagineFeature.STICKER_CREATION && c1746LCy.A0n && (mmg = (MMG) c1746LCy.A0O.getValue()) != null) {
                zEquals = "suggested".equals(c1746LCy.A0M);
                mhu = MHU.REGENERATE_BUTTON_CLICK;
                mmg.A00(mhu, Boolean.valueOf(zEquals));
            }
        } else if (abstractC4346MLr instanceof C3942M5h) {
            C5213Mjp.A00(c1746LCy.A06, "topical_result_screen_prompt_submitted");
            c1746LCy.A05.A06(MHO.TOPICAL_RESULT, c1746LCy.A0M, z && A0D(c1746LCy, strA12));
        }
        c1746LCy.A0K.As0(null, new NOU(imagineSuggestion, c1746LCy, suggestionsPromptMetadata, str2, strA12, 1), c1746LCy.A00);
    }

    public static final void A0A(C1746LCy c1746LCy, SpotlightItem spotlightItem, int i, int i2) {
        ImagineSuggestion imagineSuggestion;
        boolean z;
        List list = spotlightItem.A02;
        ImagineSuggestion imagineSuggestion2 = (ImagineSuggestion) QJb.A0x(list);
        MC4 mc4 = imagineSuggestion2.A03;
        boolean zA1W = 001.A1W(mc4, MC4.MEMU);
        c1746LCy.A05.A09("suggested", mc4.name(), String.valueOf(imagineSuggestion2.A0A), i, zA1W, true, imagineSuggestion2.A0E);
        C5213Mjp.A00(c1746LCy.A06, "spotlight_tile_clicked");
        if (list.isEmpty()) {
            return;
        }
        if (zA1W && c1746LCy.A08.A00 == MBY.NOT_CREATED) {
            C3957M5w c3957M5w = new C3957M5w();
            c3957M5w.A02 = spotlightItem;
            c3957M5w.A00 = i;
            c3957M5w.A01 = i2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            A07(c1746LCy, c3957M5w);
            return;
        }
        if (!spotlightItem.A00() || !c1746LCy.A0g) {
            if (!list.isEmpty() && (!(list instanceof Collection) || !list.isEmpty())) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((ImagineSuggestion) it.next()).A03 == MC4.IMAGINE_USER_UPLOADED_IMAGE) {
                        if (c1746LCy.A0l) {
                            imagineSuggestion = (ImagineSuggestion) QJb.A0x(list);
                        }
                    }
                }
                imagineSuggestion = (ImagineSuggestion) QJb.A0x(list);
                if (imagineSuggestion.A03 == MC4.EDIT) {
                }
                String str = imagineSuggestion.A09;
                A0C(c1746LCy, str, null, false, imagineSuggestion.A0D);
                A09(c1746LCy, null, imagineSuggestion.A04, str, null);
                return;
            }
            imagineSuggestion = (ImagineSuggestion) QJb.A0x(list);
            if (imagineSuggestion.A03 == MC4.EDIT || !c1746LCy.A0l) {
                String str2 = imagineSuggestion.A09;
                A0C(c1746LCy, str2, null, false, imagineSuggestion.A0D);
                A09(c1746LCy, null, imagineSuggestion.A04, str2, null);
                return;
            }
            C3945M5k c3945M5k = new C3945M5k();
            c3945M5k.A00 = imagineSuggestion;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            A06(c1746LCy, c3945M5k);
            return;
        }
        c1746LCy.A0S.AUe((CancellationException) null);
        A01(c1746LCy);
        ImagineGenerationImageRepository imagineGenerationImageRepository = c1746LCy.A08;
        imagineGenerationImageRepository.A09();
        imagineGenerationImageRepository.A0A();
        String str3 = spotlightItem.A01;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = spotlightItem.A00;
        if (str4 == null) {
            str4 = "";
        }
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : list) {
            if (((ImagineSuggestion) obj).A0E) {
                arrayListA0z.add(obj);
            }
        }
        ArrayList arrayListA0z2 = 001.A0z();
        Iterator it2 = arrayListA0z.iterator();
        while (it2.hasNext()) {
            C5127MhR c5127MhRA00 = A00(c1746LCy, (ImagineSuggestion) it2.next());
            if (c5127MhRA00 != null) {
                arrayListA0z2.add(c5127MhRA00);
            }
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (((ImagineSuggestion) it3.next()).A0D) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        A0C(c1746LCy, null, null, false, z);
        A05(c1746LCy, C3942M5h.A00(str3, str4, arrayListA0z2, !c1746LCy.A0J.A05()), false);
        ImagineGenerationImageRepository imagineGenerationImageRepository2 = c1746LCy.A08;
        imagineGenerationImageRepository2.A09();
        imagineGenerationImageRepository2.A0A();
        ArrayList arrayListA0z3 = 001.A0z();
        for (Object obj2 : list) {
            if (((ImagineSuggestion) obj2).A0E) {
                arrayListA0z3.add(obj2);
            }
        }
        ArrayList arrayListA0z4 = 001.A0z();
        Iterator it4 = arrayListA0z3.iterator();
        while (it4.hasNext()) {
            C5127MhR c5127MhRA01 = A00(c1746LCy, (ImagineSuggestion) it4.next());
            if (c5127MhRA01 != null) {
                arrayListA0z4.add(c5127MhRA01);
            }
        }
        c1746LCy.A0S = ImagineGenerationImageRepository.A04(imagineGenerationImageRepository2, spotlightItem, c1746LCy.A0D.A0E, arrayListA0z4, C5340Mmk.A09(c1746LCy.A03));
    }

    public static final void A0B(C1746LCy c1746LCy, MCP mcp, String str, String str2) {
        1G9.A07(new NHe(mcp, c1746LCy, str, str2, null, 5), ViewModelKt.getViewModelScope(c1746LCy));
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code duplicated, block: B:18:0x003d  */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX WARN: Code duplicated, block: B:24:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x0069  */
    /* JADX WARN: Code duplicated, block: B:33:0x0077  */
    /* JADX WARN: Code duplicated, block: B:34:0x0079  */
    /* JADX WARN: Instruction removed from duplicated block: B:18:0x003d, please report this as an issue */
    public static final void A0C(C1746LCy c1746LCy, String str, String str2, boolean z, boolean z2) {
        String strA15;
        String strA12;
        String strA13;
        PromptParams promptParams;
        boolean z3;
        boolean z4;
        ImagineGenerationImageRepository imagineGenerationImageRepository;
        boolean z5;
        if (str != null) {
            strA15 = 4HW.A15(str);
            if (strA15.length() > 0) {
                strA15 = 0SF.A0P(strA15.substring(1), Character.toUpperCase(strA15.charAt(0)));
            }
            if (strA15 != null) {
                strA12 = 4HW.A12(strA15);
            }
            if (str2 != null) {
                strA13 = 4HW.A12(str2);
            } else {
                strA13 = null;
            }
            String str3 = csz.areEqual(strA12, strA13) ? null : str2;
            promptParams = c1746LCy.A0D.A0A;
            z3 = false;
            if (promptParams != null || !promptParams.A03) {
                z4 = z2;
            }
            if (strA15 != null || QJX.A19(strA15)) {
                c1746LCy.A0b.G16(false);
            }
            imagineGenerationImageRepository = c1746LCy.A08;
            if (imagineGenerationImageRepository.A0G) {
                imagineGenerationImageRepository.A06.A05 = z4;
            }
            Yoq yoq = c1746LCy.A0Z;
            csz.A0q(c1746LCy.A03, 0);
            C3916M4g c3916M4g = C3916M4g.A00;
            if (promptParams != null) {
                z3 = promptParams.A02;
                z5 = promptParams.A04;
            } else {
                z5 = true;
            }
            yoq.G16(new C5150Mhp(strA15, str3, z4, z, true, z3, z5, false));
        }
        strA15 = null;
        strA12 = null;
        if (str2 != null) {
            strA13 = 4HW.A12(str2);
        } else {
            strA13 = null;
        }
        if (csz.areEqual(strA12, strA13)) {
        }
        promptParams = c1746LCy.A0D.A0A;
        z3 = false;
        if (promptParams != null) {
            if (z2) {
            }
        } else {
            if (z2) {
            }
        }
        if (strA15 != null) {
            c1746LCy.A0b.G16(false);
        } else {
            c1746LCy.A0b.G16(false);
        }
        imagineGenerationImageRepository = c1746LCy.A08;
        if (imagineGenerationImageRepository.A0G) {
            imagineGenerationImageRepository.A06.A05 = z4;
        }
        Yoq yoq2 = c1746LCy.A0Z;
        csz.A0q(c1746LCy.A03, 0);
        C3916M4g c3916M4g2 = C3916M4g.A00;
        if (promptParams != null) {
            z3 = promptParams.A02;
            z5 = promptParams.A04;
        } else {
            z5 = true;
        }
        yoq2.G16(new C5150Mhp(strA15, str3, z4, z, true, z3, z5, false));
    }

    public static final boolean A0D(C1746LCy c1746LCy, String str) {
        if (str != null) {
            List list = c1746LCy.A0N;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((19A) it.next()).A0A(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void A0E() {
        String str;
        String str2;
        C5127MhR c5127MhR;
        ImagineGeneratedMedia imagineGeneratedMedia;
        if (this.A0D.A0d) {
            ImagineGenerationImageRepository imagineGenerationImageRepository = this.A08;
            C4330MLb c4330MLb = imagineGenerationImageRepository.A06;
            if (c4330MLb.A02 != null || c4330MLb.A03 != null) {
                if (001.A1T(c4330MLb.A01)) {
                    A06(this, new C3955M5u(null, false));
                    imagineGenerationImageRepository.A06.A01 = null;
                    return;
                }
                A06(this, C3952M5r.A00);
                C4330MLb c4330MLb2 = imagineGenerationImageRepository.A06;
                if (c4330MLb2.A02 != null) {
                    C4792Mbj c4792Mbj = (C4792Mbj) imagineGenerationImageRepository.A0D.getValue();
                    String str3 = (c4792Mbj == null || (c5127MhR = (C5127MhR) QJb.A0y(c4792Mbj.A02)) == null || (imagineGeneratedMedia = c5127MhR.A01) == null) ? null : imagineGeneratedMedia.A07;
                    boolean z = imagineGenerationImageRepository.A0G ? c4330MLb2.A05 : false;
                    A05(this, new C3941M5g(c4792Mbj, str3, false, !C5340Mmk.A09(this.A03)), true);
                    A0C(this, c4792Mbj != null ? c4792Mbj.A01 : null, str3, false, z);
                } else if (c4330MLb2.A03 != null) {
                    Fuk fuk = imagineGenerationImageRepository.A0F;
                    String str4 = ((MNV) fuk.getValue()).A00.A01;
                    if (str4 == null) {
                        str4 = "";
                    }
                    String str5 = ((MNV) fuk.getValue()).A00.A00;
                    A05(this, C3942M5h.A00(str4, str5 != null ? str5 : "", ((MNV) fuk.getValue()).A01, !this.A0J.A05()), false);
                    A0C(this, null, null, false, false);
                }
                imagineGenerationImageRepository.A0A();
                return;
            }
        }
        ImagineFeature imagineFeature = this.A0E;
        switch (imagineFeature.ordinal()) {
            case 0:
            case TonePalette.NEUTRAL_VARIANT /* 2 */:
                C5178MiL c5178MiL = this.A05;
                ImagineCreateParams imagineCreateParams = c5178MiL.A01;
                c5178MiL.A02.EDB(EnumC4237MHm.CREATE, AbstractC5295Mlp.A00(imagineCreateParams.A07), imagineCreateParams.A0L);
                if (AbstractC5295Mlp.A00(c5178MiL.A01.A07) == EnumC4245MHu.A14) {
                    C5178MiL.A01(c5178MiL, "unknown_imagine_source");
                }
                A06(this, C3952M5r.A00);
                A03(this);
                PromptParams promptParams = this.A0D.A0A;
                if (promptParams != null) {
                    str = promptParams.A01;
                    str2 = promptParams.A00;
                } else {
                    str = null;
                    str2 = null;
                }
                if (imagineFeature == ImagineFeature.STICKER_CREATION) {
                    if (str != null && str.length() != 0) {
                        A0C(this, str, str2, false, false);
                    }
                } else if (str != null && str.length() != 0) {
                    A09(this, null, null, str, str2);
                    A0C(this, str, str2, false, false);
                    return;
                }
                A05(this, new C3939M5e(N4U.A00, false), false);
                return;
            case TonePalette.NEUTRAL /* 1 */:
            case 3:
            case 4:
            case 5:
                this.A05.A03();
                MediaEditParams mediaEditParams = this.A0D.A08;
                if (mediaEditParams != null) {
                    A06(this, new C3955M5u(mediaEditParams, mediaEditParams.A0E));
                    return;
                }
                return;
            default:
                throw 18k.A1A();
        }
    }

    /* JADX WARN: Code duplicated, block: B:150:0x0322  */
    /* JADX WARN: Code duplicated, block: B:156:0x0339  */
    /* JADX WARN: Code duplicated, block: B:192:0x040a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0115  */
    /* JADX WARN: Code duplicated, block: B:78:0x01da  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e4  */
    /* JADX WARN: Type inference failed for: r2v23, types: [com.meta.metaai.imagine.service.model.ImagineSuggestion, com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final void A0F(NRK nrk, boolean z) {
        C5213Mjp c5213Mjp;
        String str;
        String string;
        String str2;
        ?? r2;
        Object value;
        Object objA00;
        boolean z2;
        AbstractC4272MIv abstractC4272MIv;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        AbstractC4346MLr c3939M5e;
        C5178MiL c5178MiL;
        String str3;
        boolean z7;
        MHO mho;
        MMG mmg;
        AbstractC4272MIv c3955M5u;
        boolean z8;
        String str4;
        String str5;
        if (nrk instanceof N2V) {
            N2V n2v = (N2V) nrk;
            boolean z9 = n2v.A03;
            int i = n2v.A00;
            boolean z10 = n2v.A04;
            MC4 mc4 = n2v.A01;
            String str6 = n2v.A02;
            C5213Mjp.A00(this.A06, "spotlight_tile_visible");
            this.A05.A08("suggested", mc4.name(), str6, i, z9, true, z10);
            return;
        }
        if (nrk instanceof N2S) {
            N2S n2s = (N2S) nrk;
            A0A(this, n2s.A02, n2s.A00, n2s.A01);
            return;
        }
        if (nrk instanceof N2R) {
            N2R n2r = (N2R) nrk;
            A08(this, n2r.A01, n2r.A00);
            return;
        }
        if (!(nrk instanceof N2Y)) {
            if (nrk instanceof N2X) {
                N2X n2x = (N2X) nrk;
                boolean z11 = n2x.A04;
                int i2 = n2x.A00;
                boolean z12 = n2x.A05;
                EnumC4205MFx enumC4205MFx = n2x.A01;
                MC4 mc5 = n2x.A02;
                String str7 = n2x.A03;
                C5213Mjp.A00(this.A06, "icebreaker_tile_visible");
                C5178MiL c5178MiL2 = this.A05;
                int iA07 = 7Br.A07(enumC4205MFx, 0);
                if (iA07 == 1) {
                    str5 = "contextual";
                } else if (iA07 == 3) {
                    str5 = "user_generated";
                } else {
                    if (iA07 != 2 && iA07 != 0) {
                        throw 18k.A1A();
                    }
                    str5 = "suggested";
                }
                str4 = null;
                c5178MiL2.A08(str5, mc5.name(), str7, i2, z11, false, z12);
            } else if (nrk instanceof N2O) {
                N2O n2o = (N2O) nrk;
                ImagineGeneratedMedia imagineGeneratedMedia = n2o.A01;
                int i3 = n2o.A00;
                C5213Mjp.A00(this.A06, "result_tile_visible");
                C5178MiL c5178MiL3 = this.A05;
                String str8 = this.A0M;
                boolean zA1W = 001.A1W(imagineGeneratedMedia.A01, MGL.MEMU);
                String str9 = imagineGeneratedMedia.A0B;
                str4 = imagineGeneratedMedia.A0C;
                c5178MiL3.A0A(str8, null, str9, str4, imagineGeneratedMedia.A0A, i3, zA1W);
            } else {
                if (!(nrk instanceof N2W)) {
                    if (nrk instanceof N2G) {
                        ImagineGeneratedMedia imagineGeneratedMedia2 = ((N2G) nrk).A00;
                        if (!AbstractC1601L6u.A1Z(imagineGeneratedMedia2)) {
                            return;
                        }
                        if (imagineGeneratedMedia2.A00 == MCF.FLASH_IMAGE) {
                            this.A09.A00();
                        }
                        C5178MiL c5178MiL4 = this.A05;
                        String str10 = this.A0M;
                        if (this.A0m) {
                            z8 = imagineGeneratedMedia2.A01 == MGL.MEMU;
                        }
                        String str11 = imagineGeneratedMedia2.A0C;
                        c5178MiL4.A0E(z8, str10, 0, str11, false);
                        c5178MiL4.A03();
                        String str12 = imagineGeneratedMedia2.A08;
                        String str13 = imagineGeneratedMedia2.A0G;
                        String str14 = imagineGeneratedMedia2.A09;
                        MGL mgl = imagineGeneratedMedia2.A01;
                        int iOrdinal = mgl.ordinal();
                        boolean z13 = this.A0D.A0R;
                        if (iOrdinal != 0) {
                            z13 = z13 && 18k.A1Y(AbstractC1600L6t.A0W(this.A03), 36318887700084792L);
                        }
                        Boolean boolValueOf = Boolean.valueOf(z13);
                        02y r3 = imagineGeneratedMedia2.A0K;
                        c3955M5u = new C3955M5u(new MediaEditParams(null, boolValueOf, (Integer) r3.first, (Integer) r3.second, 0Rv.A0N, mgl.A00() ? 0Rv.A01 : 0Rv.A00, str12, str13, str14, null, null, str11, imagineGeneratedMedia2.A0D, null, null, QJa.A00, false, false), false);
                    } else {
                        if (nrk instanceof N2P) {
                            N2P n2p = (N2P) nrk;
                            CharSequence charSequence = n2p.A00;
                            String str15 = n2p.A01;
                            String strA12 = 4HW.A12(String.valueOf(charSequence));
                            if (csz.areEqual(strA12, 4HW.A12(String.valueOf(((C5150Mhp) this.A0Z.getValue()).A01)))) {
                                return;
                            }
                            PromptParams promptParams = this.A0D.A0A;
                            String str16 = promptParams != null ? promptParams.A01 : null;
                            this.A0q = (str16 == null || !str16.equals(strA12)) && (this.A0q || strA12.length() <= 1);
                            if (!A0D(this, strA12)) {
                                z5 = this.A0n;
                            }
                            Yoq yoq = this.A0b;
                            boolean z14 = this.A0m;
                            if (z14) {
                                z6 = z5;
                            }
                            yoq.G16(Boolean.valueOf(z6));
                            A0C(this, String.valueOf(charSequence), str15, true, false);
                            this.A0M = "user_generated";
                            if (this.A0p) {
                                if (this.A0E == ImagineFeature.STICKER_CREATION && this.A0n && (mmg = (MMG) this.A0O.getValue()) != null) {
                                    mmg.A00(MHU.BEGIN_TYPING, null);
                                }
                                AbstractC4346MLr abstractC4346MLr = this.A0B;
                                if (abstractC4346MLr instanceof C3939M5e) {
                                    C5213Mjp.A00(this.A06, "icebreakers_screen_started_typing");
                                    c5178MiL = this.A05;
                                    str3 = this.A0M;
                                    z7 = z14 && z5;
                                    mho = MHO.ICEBREAKER;
                                } else if (abstractC4346MLr instanceof C3941M5g) {
                                    C5213Mjp.A00(this.A06, "result_screen_started_typing");
                                    c5178MiL = this.A05;
                                    str3 = this.A0M;
                                    z7 = z14 && z5;
                                    mho = MHO.RESULT;
                                } else {
                                    if (abstractC4346MLr instanceof C3942M5h) {
                                        C5213Mjp.A00(this.A06, "topical_result_screen_started_typing");
                                        c5178MiL = this.A05;
                                        str3 = this.A0M;
                                        z7 = z14 && z5;
                                        mho = MHO.TOPICAL_RESULT;
                                    }
                                    this.A0p = false;
                                }
                                csz.A0q(str3, 0);
                                C5178MiL.A00(mho, c5178MiL, "begin_typing", str3, null, -1, false, z7, false, false);
                                this.A0p = false;
                            }
                            if (18k.A1Y(AbstractC1600L6t.A0W(this.A03), 36318887700805698L)) {
                                if (z14) {
                                    if (z5) {
                                        this.A09.A00();
                                        if (!18k.A1Y(AbstractC1600L6t.A0W(this.A03), 36318887700281402L)) {
                                            return;
                                        }
                                        N30 n30 = N30.A00;
                                        C3940M5f c3940M5f = new C3940M5f();
                                        c3940M5f.A00 = n30;
                                        c3940M5f.A01 = null;
                                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c3939M5e = c3940M5f;
                                    }
                                    A05(this, c3939M5e, false);
                                    return;
                                }
                                if (z5) {
                                    return;
                                }
                                if (4HW.A12(strA12).length() >= 7) {
                                    this.A0a.G16(strA12);
                                    return;
                                }
                                if (strA12.length() == 0) {
                                    this.A09.A00();
                                    if (this.A0B instanceof C3940M5f) {
                                        return;
                                    }
                                    c3939M5e = new C3939M5e((NRY) this.A08.A0E.getValue(), false);
                                    A05(this, c3939M5e, false);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (nrk instanceof N2U) {
                            N2U n2u = (N2U) nrk;
                            ImagineGeneratedMedia imagineGeneratedMedia3 = n2u.A01;
                            boolean z15 = n2u.A02;
                            boolean z16 = n2u.A03;
                            int i4 = n2u.A00;
                            if (this.A0D.A0Z && !z) {
                                C5178MiL c5178MiL5 = this.A05;
                                String str17 = this.A0M;
                                if (this.A0m) {
                                    z4 = imagineGeneratedMedia3.A01 == MGL.MEMU;
                                }
                                c5178MiL5.A0E(z4, str17, i4, imagineGeneratedMedia3.A0C, imagineGeneratedMedia3.A0M);
                            }
                            C5178MiL c5178MiL6 = this.A05;
                            String str18 = this.A0M;
                            if (this.A0m) {
                                z3 = imagineGeneratedMedia3.A01 == MGL.MEMU;
                            }
                            c5178MiL6.A0C(str18, imagineGeneratedMedia3.A0A, imagineGeneratedMedia3.A0C, imagineGeneratedMedia3.A0D, imagineGeneratedMedia3.A08, z3, z15);
                            this.A04 = MBX.DONE;
                            1G9.A06(7Mr.A01, new NHs(this, imagineGeneratedMedia3, null, z15, z16), AbstractC1600L6t.A15(this));
                            return;
                        }
                        if (nrk instanceof N2K) {
                            ImagineGeneratedMedia imagineGeneratedMedia4 = ((N2K) nrk).A00;
                            csz.A0q(imagineGeneratedMedia4, 0);
                            C3948M5n c3948M5n = new C3948M5n();
                            c3948M5n.A00 = imagineGeneratedMedia4;
                            abstractC4272MIv = c3948M5n;
                        } else {
                            if (nrk instanceof C6113N2n) {
                                C5178MiL c5178MiL7 = this.A05;
                                InterfaceC6738NTg interfaceC6738NTg = c5178MiL7.A02;
                                ImagineCreateParams imagineCreateParams = c5178MiL7.A01;
                                interfaceC6738NTg.EBy(EnumC4237MHm.CREATE, AbstractC5295Mlp.A00(imagineCreateParams.A07), imagineCreateParams.A0L);
                                return;
                            }
                            if (nrk instanceof N2Z) {
                                N2Z n2z = (N2Z) nrk;
                                if (!n2z.A09) {
                                    this.A05.A0B(this.A0M, n2z.A06, n2z.A07, n2z.A08, n2z.A04, 001.A1W(n2z.A03, MGL.MEMU));
                                }
                                String str19 = n2z.A04;
                                String strA0o = AbstractC1603L6w.A0o(str19, str19);
                                MgP mgP = MgP.A00;
                                Application application = ((AndroidViewModel) this).application;
                                csz.A0t(application, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
                                mgP.A00(application, n2z.A02, strA0o, n2z.A05, 0SF.A0b("Imagine_", strA0o));
                                return;
                            }
                            if (nrk instanceof C6117N2r) {
                                A03(this);
                                return;
                            }
                            if (nrk instanceof N2Q) {
                                N2Q n2q = (N2Q) nrk;
                                String str20 = n2q.A00;
                                String str21 = n2q.A01;
                                this.A05.A05(z ? EnumC4237MHm.EDIT : EnumC4237MHm.CREATE);
                                A0B(this, MCP.GOOD_CHIP, str20, str21);
                                this.A0W.Fpa(C5097Mgx.A00);
                                return;
                            }
                            if (nrk instanceof N2N) {
                                C5178MiL c5178MiL8 = this.A05;
                                String str22 = this.A0M;
                                if (this.A0m) {
                                    z2 = ((N2N) nrk).A01;
                                }
                                c5178MiL8.A0A(str22, String.valueOf(this.A09.A00), null, null, null, 0, z2);
                                C5310MmB c5310MmB = this.A07;
                                int i5 = ((N2N) nrk).A00;
                                C5310MmB.A00(c5310MmB).markerPoint(325725822, i5, "rendered");
                                C5310MmB.A00(c5310MmB).markerEnd(325725822, i5, (short) 2);
                                return;
                            }
                            if (nrk instanceof N2M) {
                                ImagineGenerationImageRepository imagineGenerationImageRepository = this.A08;
                                N2M n2m = (N2M) nrk;
                                String str23 = n2m.A01;
                                Bitmap bitmap = n2m.A00;
                                csz.A0q(str23, 0);
                                csz.A0o(bitmap);
                                imagineGenerationImageRepository.A04.A00.put(str23, bitmap);
                                return;
                            }
                            if (!(nrk instanceof N2T)) {
                                if (nrk instanceof C6119N2t) {
                                    this.A05.A07(MHO.ICEBREAKER, false);
                                    c5213Mjp = this.A06;
                                    str = "icebreaker_list_scrolled";
                                } else if (nrk instanceof C6118N2s) {
                                    this.A05.A07(MHO.ICEBREAKER, true);
                                    c5213Mjp = this.A06;
                                    str = "spotlight_list_scrolled";
                                } else if (nrk instanceof C6116N2q) {
                                    this.A05.A07(MHO.RESULT, false);
                                    c5213Mjp = this.A06;
                                    str = "result_list_scrolled";
                                } else {
                                    if (nrk instanceof C6122N2w) {
                                        C5213Mjp.A00(this.A06, "topical_result_tool_tip_dismissed");
                                        MetaAINuxRepository metaAINuxRepository = this.A0J;
                                        C3916M4g c3916M4g = C3916M4g.A00;
                                        metaAINuxRepository.A00.getSharedPreferences("MetaAINuxImpressionCache", 0).edit().putBoolean("topical_results_long_press_tooltip", true).commit();
                                        Yoq yoq2 = this.A0X;
                                        do {
                                            value = yoq2.getValue();
                                            objA00 = (AbstractC4346MLr) value;
                                            if (objA00 instanceof C3942M5h) {
                                                C3942M5h c3942M5h = (C3942M5h) objA00;
                                                String str24 = c3942M5h.A01;
                                                String str25 = c3942M5h.A00;
                                                List list = c3942M5h.A02;
                                                18m.A1A(str24, str25, list);
                                                objA00 = C3942M5h.A00(str24, str25, list, false);
                                            }
                                        } while (!yoq2.AYl(value, objA00));
                                        return;
                                    }
                                    if (nrk instanceof N2L) {
                                        ImagineGeneratedMedia imagineGeneratedMedia5 = ((N2L) nrk).A00;
                                        C5213Mjp.A00(this.A06, "topical_result_more_results_clicked");
                                        string = imagineGeneratedMedia5.A09;
                                        str2 = imagineGeneratedMedia5.A07;
                                        r2 = 0;
                                    } else if (nrk instanceof C6120N2u) {
                                        this.A05.A07(MHO.TOPICAL_RESULT, false);
                                        c5213Mjp = this.A06;
                                        str = "topical_result_list_scrolled";
                                    } else if (nrk instanceof C6121N2v) {
                                        c5213Mjp = this.A06;
                                        str = "topical_result_long_press";
                                    } else {
                                        if (nrk instanceof C6107N2h) {
                                            return;
                                        }
                                        if (!(nrk instanceof C6108N2i)) {
                                            if (nrk instanceof C6100N2a) {
                                                A04(this);
                                                return;
                                            } else {
                                                if (nrk instanceof C6104N2e) {
                                                    A04(this);
                                                    this.A0Q.invoke();
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                        C3945M5k c3945M5k = new C3945M5k();
                                        c3945M5k.A00 = null;
                                        abstractC4272MIv = c3945M5k;
                                    }
                                }
                                C5213Mjp.A00(c5213Mjp, str);
                                return;
                            }
                            N2T n2t = (N2T) nrk;
                            A0B(this, MCP.BAD_CHIP, n2t.A01, n2t.A02);
                            FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = n2t.A00;
                            this.A05.A04(n2t.A03 ? EnumC4237MHm.EDIT : EnumC4237MHm.CREATE);
                            C3950M5p c3950M5p = new C3950M5p();
                            c3950M5p.A00 = feedbackSuggestionPreviewState;
                            abstractC4272MIv = c3950M5p;
                        }
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c3955M5u = abstractC4272MIv;
                    }
                    A06(this, c3955M5u);
                    return;
                }
                N2W n2w = (N2W) nrk;
                MGL mgl2 = n2w.A01;
                int i6 = n2w.A00;
                String str26 = n2w.A03;
                String str27 = n2w.A04;
                String str28 = n2w.A02;
                C5213Mjp.A00(this.A06, "topical_result_tile_visible");
                str4 = null;
                this.A05.A0A(this.A0M, null, str26, str27, str28, i6, 001.A1W(mgl2, MGL.MEMU));
            }
            this.A07.A07(str4);
            return;
        }
        N2Y n2y = (N2Y) nrk;
        string = n2y.A00.toString();
        str2 = n2y.A01;
        r2 = 0;
        this.A0b.getValue();
        A09(this, r2, r2, string, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
    
        if ((r1 instanceof X.C3942M5h) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0089, code lost:
    
        if (X.ANR.A1Y(r0) == true) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean A0G() {
        /*
            Method dump skipped, instruction units count: 204
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1746LCy.A0G():boolean");
    }
}
