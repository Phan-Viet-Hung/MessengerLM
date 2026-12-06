package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.metaai.dropin.repository.DropInRepository;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.unifiedintent.MEmuProfileManager;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDs extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public InterfaceC6707NSb A01;
    public DropInRepository A02;
    public InterfaceC6711NSf A03;
    public NRD A04;
    public C5318MmN A05;
    public ImagineEditCanvasRepository A06;
    public EditCanvasMediaParams A07;
    public ImagineSource A08;
    public C5081Mge A09;
    public MC5 A0A;
    public InterfaceC6751NTv A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public Function0 A0F;
    public Scg A0G;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Code duplicated, block: B:103:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:105:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:107:0x03f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x03f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:115:0x0402  */
    /* JADX WARN: Code duplicated, block: B:116:0x0406  */
    /* JADX WARN: Code duplicated, block: B:58:0x0311  */
    /* JADX WARN: Code duplicated, block: B:61:0x033c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0342  */
    /* JADX WARN: Code duplicated, block: B:65:0x0371  */
    /* JADX WARN: Code duplicated, block: B:69:0x037b A[PHI: r13
      0x037b: PHI (r13v22 boolean) = (r13v20 boolean), (r13v23 boolean), (r13v23 boolean), (r13v23 boolean) binds: [B:68:0x0379, B:93:0x03c2, B:94:0x03c4, B:95:0x03c6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x038a  */
    /* JADX WARN: Instruction removed from duplicated block: B:61:0x033c, please report this as an issue */
    public ViewModel create(Class cls) throws 0Up {
        boolean zA07;
        Float fValueOf;
        String str;
        String str2;
        ImagineSource imagineSource;
        boolean z;
        ImagineGeneratedMedia imagineGeneratedMedia;
        Object value;
        Object value2;
        int iOrdinal;
        int iOrdinal2;
        boolean z2;
        int iOrdinal3;
        csz.A0q(cls, 0);
        Application application = this.A00;
        String str3 = this.A0D;
        ImagineSource imagineSource2 = this.A08;
        EditCanvasMediaParams editCanvasMediaParams = this.A07;
        ImagineEditCanvasRepository imagineEditCanvasRepository = this.A06;
        C5318MmN c5318MmN = this.A05;
        C5081Mge c5081Mge = this.A09;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        Scg scg = this.A0G;
        DropInRepository dropInRepository = this.A02;
        InterfaceC6711NSf interfaceC6711NSf = this.A03;
        NRD nrd = this.A04;
        MC5 mc5 = this.A0A;
        String str4 = this.A0C;
        String str5 = this.A0E;
        InterfaceC6751NTv interfaceC6751NTv = this.A0B;
        Function0 function0 = this.A0F;
        boolean zA1Q = 18m.A1Q(application, str3);
        csz.A0q(imagineSource2, 2);
        csz.A0q(editCanvasMediaParams, 3);
        csz.A0l(scg);
        csz.A0q(str5, 14);
        csz.A0q(interfaceC6751NTv, 15);
        csz.A0q(function0, 16);
        C1743LCt c1743LCt = new C1743LCt(application);
        c1743LCt.A0G = str3;
        c1743LCt.A07 = imagineSource2;
        c1743LCt.A06 = editCanvasMediaParams;
        c1743LCt.A05 = imagineEditCanvasRepository;
        c1743LCt.A04 = c5318MmN;
        c1743LCt.A08 = c5081Mge;
        c1743LCt.A00 = interfaceC6707NSb;
        c1743LCt.A0J = scg;
        c1743LCt.A01 = dropInRepository;
        c1743LCt.A02 = interfaceC6711NSf;
        c1743LCt.A03 = nrd;
        c1743LCt.A0F = str4;
        c1743LCt.A0E = interfaceC6751NTv;
        c1743LCt.A0I = function0;
        String str6 = editCanvasMediaParams.A0B;
        if (str6 == null && ((str6 = editCanvasMediaParams.A06) == null || str6.length() == 0)) {
            str6 = null;
        }
        boolean z3 = false;
        if (interfaceC6707NSb != null) {
            C3916M4g c3916M4g = C3916M4g.A00;
            zA07 = C5340Mmk.A07(interfaceC6707NSb);
        } else {
            zA07 = false;
        }
        EditCanvasMediaParams editCanvasMediaParams2 = c1743LCt.A06;
        Integer num = editCanvasMediaParams2.A04;
        if (num != null) {
            float fIntValue = num.intValue();
            Integer num2 = editCanvasMediaParams2.A02;
            if (num2 != null) {
                float fIntValue2 = num2.intValue();
                if (fIntValue <= 0.0f || fIntValue2 <= 0.0f) {
                    fValueOf = null;
                } else {
                    fValueOf = Float.valueOf(fIntValue / fIntValue2);
                }
            } else {
                fValueOf = null;
            }
        } else {
            fValueOf = null;
        }
        MC5 mc6 = MC5.LANDING;
        QJa qJa = QJa.A00;
        EnumC4208MGa enumC4208MGa = EnumC4208MGa.STYLES;
        4NT r16 = 4NS.A0N();
        Integer num3 = 0Rv.A00;
        C3928M4t c3928M4t = C3928M4t.A00;
        EnumC4147MDq enumC4147MDq = EnumC4147MDq.A03;
        C5344Mmo c5344Mmo = new C5344Mmo();
        c5344Mmo.A0B = str3;
        c5344Mmo.A0A = str6;
        c5344Mmo.A07 = null;
        c5344Mmo.A0M = false;
        c5344Mmo.A0W = false;
        c5344Mmo.A06 = mc6;
        c5344Mmo.A0I = qJa;
        c5344Mmo.A0E = null;
        c5344Mmo.A05 = enumC4208MGa;
        c5344Mmo.A0J = r16;
        c5344Mmo.A0V = false;
        c5344Mmo.A0T = zA1Q;
        c5344Mmo.A0L = false;
        c5344Mmo.A0K = false;
        c5344Mmo.A0U = false;
        c5344Mmo.A0Y = false;
        c5344Mmo.A0Z = false;
        c5344Mmo.A09 = num3;
        c5344Mmo.A0X = false;
        c5344Mmo.A08 = fValueOf;
        c5344Mmo.A0H = qJa;
        c5344Mmo.A0F = null;
        c5344Mmo.A0R = false;
        c5344Mmo.A03 = c3928M4t;
        c5344Mmo.A0G = qJa;
        c5344Mmo.A02 = null;
        c5344Mmo.A0P = false;
        c5344Mmo.A0Q = false;
        c5344Mmo.A0C = null;
        c5344Mmo.A0D = null;
        c5344Mmo.A01 = 0;
        c5344Mmo.A00 = 0;
        c5344Mmo.A0S = zA07;
        c5344Mmo.A0O = false;
        c5344Mmo.A04 = enumC4147MDq;
        c5344Mmo.A0N = false;
        3Bf r4 = Dhh.A0y(c5344Mmo);
        c1743LCt.A0L = r4;
        c1743LCt.A0N = Dhg.A10((5Jf) null, r4);
        3Bf r12 = 3Bd.A00(C3976M6u.A00);
        c1743LCt.A0K = r12;
        c1743LCt.A0M = Dhg.A10((5Jf) null, r12);
        Application application2 = ((AndroidViewModel) c1743LCt).application;
        csz.A0t(application2, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
        5zU viewModelScope = ViewModelKt.getViewModelScope(c1743LCt);
        MEmuProfileManager mEmuProfileManager = new MEmuProfileManager();
        mEmuProfileManager.A00 = application2;
        mEmuProfileManager.A01 = interfaceC6707NSb;
        mEmuProfileManager.A02 = viewModelScope;
        C5129MhT c5129MhT = new C5129MhT();
        c5129MhT.A01 = qJa;
        c5129MhT.A03 = false;
        c5129MhT.A00 = enumC4147MDq;
        c5129MhT.A02 = false;
        3Bf r11 = Dhh.A0y(c5129MhT);
        mEmuProfileManager.A03 = r11;
        mEmuProfileManager.A04 = Dhg.A10((5Jf) null, r11);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1743LCt.A0B = mEmuProfileManager;
        EditCanvasMediaParams editCanvasMediaParams3 = c1743LCt.A06;
        String str7 = editCanvasMediaParams3.A0B;
        if (str7 != null || ((str7 = editCanvasMediaParams3.A06) != null && str7.length() != 0)) {
            String str8 = c1743LCt.A0G;
            str = editCanvasMediaParams3.A08;
            str2 = str;
            if (str == null) {
                str2 = "";
            }
            String str9 = editCanvasMediaParams3.A0A;
            String str10 = editCanvasMediaParams3.A09;
            MCF mcf = MCF.IMAGE;
            02y r46 = 4HX.A0v(Integer.valueOf(4HX.A05(editCanvasMediaParams3.A04)), 4HW.A04(editCanvasMediaParams3.A02, -1));
            MGL mgl = MGL.IMAGINE;
            imagineSource = c1743LCt.A07;
            if (imagineSource != ImagineSource.A09) {
                z = imagineSource != ImagineSource.A0K;
            }
            imagineGeneratedMedia = new ImagineGeneratedMedia(mcf, mgl, null, editCanvasMediaParams3.A01, null, null, str8, str7, str2, null, str9, str10, null, null, null, null, null, null, null, 001.A0z(), r46, false, z);
        } else if (c1743LCt.A07 == ImagineSource.A05 || c1743LCt.A0G.length() > 0) {
            str7 = "";
            String str11 = c1743LCt.A0G;
            str = editCanvasMediaParams3.A08;
            str2 = str;
            if (str == null) {
                str2 = "";
            }
            String str12 = editCanvasMediaParams3.A0A;
            String str13 = editCanvasMediaParams3.A09;
            MCF mcf2 = MCF.IMAGE;
            02y r47 = 4HX.A0v(Integer.valueOf(4HX.A05(editCanvasMediaParams3.A04)), 4HW.A04(editCanvasMediaParams3.A02, -1));
            MGL mgl2 = MGL.IMAGINE;
            imagineSource = c1743LCt.A07;
            if (imagineSource != ImagineSource.A09) {
                if (imagineSource != ImagineSource.A0K) {
                }
            }
            imagineGeneratedMedia = new ImagineGeneratedMedia(mcf2, mgl2, null, editCanvasMediaParams3.A01, null, null, str11, str7, str2, null, str12, str13, null, null, null, null, null, null, null, 001.A0z(), r47, false, z);
        } else {
            imagineGeneratedMedia = null;
        }
        C5145Mhk c5145Mhk = new C5145Mhk(imagineGeneratedMedia, null, null, null, null, null, false);
        MOI moi = new MOI();
        moi.A02 = 3Bc.A0C(new C5145Mhk[]{c5145Mhk});
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1743LCt.A0D = moi;
        Application application3 = ((AndroidViewModel) c1743LCt).application;
        csz.A0t(application3, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
        5zU viewModelScope2 = ViewModelKt.getViewModelScope(c1743LCt);
        MOI moi2 = c1743LCt.A0D;
        NIU niuA14 = AbstractC1600L6t.A14(c1743LCt, 115);
        List listSingletonList = str4 != null ? Collections.singletonList(str4) : null;
        C5330Mma c5330Mma = new C5330Mma();
        c5330Mma.A00 = application3;
        c5330Mma.A0D = viewModelScope2;
        c5330Mma.A03 = imagineEditCanvasRepository;
        c5330Mma.A06 = moi2;
        c5330Mma.A05 = c5081Mge;
        c5330Mma.A0H = r4;
        c5330Mma.A0G = r12;
        c5330Mma.A04 = editCanvasMediaParams;
        c5330Mma.A02 = c5318MmN;
        c5330Mma.A01 = interfaceC6707NSb;
        c5330Mma.A0C = niuA14;
        c5330Mma.A0B = listSingletonList;
        c5330Mma.A08 = interfaceC6751NTv;
        c5330Mma.A0J = zA1Q;
        if (interfaceC6707NSb != null) {
            C3916M4g c3916M4g2 = C3916M4g.A00;
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1743LCt.A0C = c5330Mma;
        Application application4 = ((AndroidViewModel) c1743LCt).application;
        csz.A0t(application4, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
        5zU viewModelScope3 = ViewModelKt.getViewModelScope(c1743LCt);
        MOI moi3 = c1743LCt.A0D;
        NIU niuA15 = AbstractC1600L6t.A14(c1743LCt, 116);
        NIU niuA16 = AbstractC1600L6t.A14(c1743LCt, 117);
        C6558NMg c6558NMgA02 = C6558NMg.A02(c1743LCt, 145);
        C5084Mgi c5084Mgi = new C5084Mgi();
        c5084Mgi.A00 = application4;
        c5084Mgi.A02 = interfaceC6707NSb;
        c5084Mgi.A0G = viewModelScope3;
        c5084Mgi.A03 = interfaceC6711NSf;
        c5084Mgi.A04 = nrd;
        c5084Mgi.A06 = imagineEditCanvasRepository;
        c5084Mgi.A0A = moi3;
        c5084Mgi.A08 = c5081Mge;
        c5084Mgi.A0K = r4;
        c5084Mgi.A0J = r12;
        c5084Mgi.A07 = editCanvasMediaParams;
        c5084Mgi.A05 = c5318MmN;
        c5084Mgi.A09 = mEmuProfileManager;
        c5084Mgi.A0E = niuA15;
        c5084Mgi.A0F = niuA16;
        c5084Mgi.A0D = c6558NMgA02;
        c5084Mgi.A0C = 7Br.A1A();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1743LCt.A0A = c5084Mgi;
        5zU viewModelScope4 = ViewModelKt.getViewModelScope(c1743LCt);
        MOI moi4 = c1743LCt.A0D;
        String strDQF = interfaceC6707NSb != null ? interfaceC6707NSb.DQF() : null;
        NIU niuA17 = AbstractC1600L6t.A14(c1743LCt, 118);
        NIU niuA18 = AbstractC1600L6t.A14(c1743LCt, 119);
        MZ0 mz0 = new MZ0();
        mz0.A0A = viewModelScope4;
        mz0.A00 = dropInRepository;
        mz0.A05 = moi4;
        mz0.A03 = c5081Mge;
        mz0.A0C = r4;
        mz0.A02 = editCanvasMediaParams;
        mz0.A01 = c5318MmN;
        mz0.A04 = mEmuProfileManager;
        mz0.A06 = strDQF;
        mz0.A08 = niuA17;
        mz0.A09 = niuA18;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        c1743LCt.A09 = mz0;
        5zU viewModelScope5 = ViewModelKt.getViewModelScope(c1743LCt);
        NIF nif = new NIF(c1743LCt, null, 19);
        1Eu r8 = 1Eu.A00;
        1G9.A03(num3, r8, new NIF(c1743LCt, null, 15), Dhj.A0p(c1743LCt, num3, r8, nif, viewModelScope5));
        if (((C5344Mmo) r4.getValue()).A0S) {
            if (mc5 == null || (iOrdinal3 = mc5.ordinal()) == -1 || iOrdinal3 == 0 || iOrdinal3 == 3 || iOrdinal3 == 2) {
                z2 = true;
                if (mc5 == null) {
                    z3 = true;
                }
                if (z2 && !mEmuProfileManager.A05) {
                    mEmuProfileManager.A05 = zA1Q;
                    mEmuProfileManager.A01();
                }
                if (z3) {
                    C5084Mgi c5084Mgi2 = c1743LCt.A0A;
                    c5084Mgi2.A0L = zA1Q;
                    C5084Mgi.A01(c5084Mgi2, zA1Q);
                }
            } else {
                if (iOrdinal3 != zA1Q && iOrdinal3 != 4) {
                    throw 18k.A1A();
                }
                z2 = false;
            }
            int iOrdinal4 = mc5.ordinal();
            if (iOrdinal4 == -1 || iOrdinal4 == 0 || iOrdinal4 == 3) {
                z3 = true;
            } else if (iOrdinal4 != 2 && iOrdinal4 != zA1Q && iOrdinal4 != 4) {
                throw 18k.A1A();
            }
            if (z2) {
                mEmuProfileManager.A05 = zA1Q;
                mEmuProfileManager.A01();
            }
            if (z3) {
                C5084Mgi c5084Mgi3 = c1743LCt.A0A;
                c5084Mgi3.A0L = zA1Q;
                C5084Mgi.A01(c5084Mgi3, zA1Q);
            }
        }
        C5330Mma c5330Mma2 = c1743LCt.A0C;
        c5330Mma2.A0I = zA1Q;
        C5330Mma.A02(c5330Mma2);
        C5330Mma.A05(c5330Mma2, c5330Mma2.A07 == MC5.WARDROBE ? "fb_intent_hub_wardrobe" : null);
        if (mc5 == null || (iOrdinal2 = mc5.ordinal()) == -1 || iOrdinal2 == 0 || iOrdinal2 == 3) {
            if (str3.length() > 0) {
                1G9.A03(num3, 7Mr.A01, new NIF(c1743LCt, null, 16), AbstractC1600L6t.A15(c1743LCt));
            }
            if (mc5 != null) {
                iOrdinal = mc5.ordinal();
                if (iOrdinal == 3) {
                    c1743LCt.A0A.A02();
                } else if (iOrdinal == 2) {
                    C1743LCt.A01(c1743LCt);
                } else if (iOrdinal == 4) {
                    C1743LCt.A02(c1743LCt);
                }
            }
        } else if (iOrdinal2 == 2) {
            iOrdinal = mc5.ordinal();
            if (iOrdinal == 3) {
                c1743LCt.A0A.A02();
            } else if (iOrdinal == 2) {
                C1743LCt.A01(c1743LCt);
            } else if (iOrdinal == 4) {
                C1743LCt.A02(c1743LCt);
            }
        } else {
            if (iOrdinal2 != zA1Q && iOrdinal2 != 4) {
                throw 18k.A1A();
            }
            if (str3.length() > 0) {
                1G9.A03(num3, 7Mr.A01, new NIF(c1743LCt, null, 16), AbstractC1600L6t.A15(c1743LCt));
            }
            if (mc5 != null) {
                iOrdinal = mc5.ordinal();
                if (iOrdinal == 3) {
                    c1743LCt.A0A.A02();
                } else if (iOrdinal == 2) {
                    C1743LCt.A01(c1743LCt);
                } else if (iOrdinal == 4) {
                    C1743LCt.A02(c1743LCt);
                }
            }
        }
        if (str5.length() > 0) {
            synchronized (iSc.A00) {
                iSc.A01.remove(str5);
            }
        }
        if (str4 != null) {
            do {
                value2 = r4.getValue();
            } while (!r4.AYl(value2, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value2, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, -3073, 15, false, false, true, false, false, false, false, false, false, false, false, false)));
            1G9.A03(num3, r8, new NIF(c1743LCt, null, 18), ViewModelKt.getViewModelScope(c1743LCt));
        }
        String str14 = c1743LCt.A06.A06;
        String str15 = null;
        if (str14 != null) {
            str15 = str14;
            if (str14.length() == 0) {
                str15 = null;
            }
        }
        if (c1743LCt.A0G.length() == 0 && str15 != null) {
            Yoq yoq = c1743LCt.A0L;
            do {
                value = yoq.getValue();
            } while (!yoq.AYl(value, C5344Mmo.A00(null, null, null, null, null, null, (C5344Mmo) value, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0, -1025, 15, false, false, zA1Q, false, false, false, false, false, false, false, false, false)));
            InterfaceC6707NSb interfaceC6707NSb2 = c1743LCt.A00;
            if (interfaceC6707NSb2 == null) {
                0sS.A0F("UnifiedIntentVM", "fetchMediaUrlFromId: session is null, falling back to GENAI query");
                1G9.A06(r8, new NHX(c1743LCt, str15, null, 27), ViewModelKt.getViewModelScope(c1743LCt));
            } else {
                csz.A0t(((AndroidViewModel) c1743LCt).application, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
                NOZ noz = new NOZ(str15, c1743LCt, 24);
                try {
                    5tF r5 = 1dJ.A00(interfaceC6707NSb2);
                    GraphQlQueryParamSet graphQlQueryParamSetA0Q = 7Br.A0Q();
                    graphQlQueryParamSetA0Q.A06("id", str15);
                    r5.Ank(new KGW(str15, noz, 6), new C5648MtI(noz, 11), 7Br.A0O(graphQlQueryParamSetA0Q, new 1cj(LYN.class, "PhotoImageByIdQuery", (String) null, "fbandroid", NKC.A00, 1745958711, 0, 220638500L, 220638500L, false)), 1Ip.A01);
                } catch (Exception e) {
                    0sS.A0H("MsgrMediaImageLoader", 0SF.A0b("fetchImageUrl failed: mediaId=", str15), e);
                    noz.invoke(null);
                }
            }
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1743LCt;
    }
}
