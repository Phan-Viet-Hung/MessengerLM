package com.meta.metaai.imagine.video.viewmodel;

import X.001;
import X.02y;
import X.04M;
import X.072;
import X.09E;
import X.0OC;
import X.0Rv;
import X.0Uz;
import X.0V3;
import X.0qG;
import X.0sS;
import X.18k;
import X.18m;
import X.1B2;
import X.1Eu;
import X.1G9;
import X.1GE;
import X.1HI;
import X.1P6;
import X.1Xx;
import X.1Y8;
import X.1dJ;
import X.1fT;
import X.1qe;
import X.1tR;
import X.1vc;
import X.1wP;
import X.1wQ;
import X.1wR;
import X.1wa;
import X.2Cx;
import X.39C;
import X.3Bd;
import X.3Bf;
import X.3CK;
import X.3CN;
import X.4HU;
import X.4HW;
import X.4NS;
import X.5Bx;
import X.5Jf;
import X.5Mf;
import X.5k2;
import X.5zU;
import X.6Ca;
import X.7Br;
import X.7Mr;
import X.ANS;
import X.AbstractC1600L6t;
import X.AbstractC1601L6u;
import X.AbstractC1602L6v;
import X.AbstractC1604L6x;
import X.AbstractC5295Mlp;
import X.AlD;
import X.AlE;
import X.C4369MMv;
import X.C4810Mc2;
import X.C4852Mcj;
import X.C4899MdU;
import X.C5109Mh9;
import X.C5236MkG;
import X.C5314MmH;
import X.C5339Mmj;
import X.C5670Mte;
import X.C5751Mux;
import X.C6351NCa;
import X.C6436NGe;
import X.C6449NHw;
import X.C6553NMb;
import X.C6563NMl;
import X.C6564NMm;
import X.C6570NMs;
import X.C6607NOe;
import X.C6612NOj;
import X.C6615NOm;
import X.Dhg;
import X.Dhh;
import X.EnumC4097MBr;
import X.EnumC4135MDe;
import X.EyS;
import X.Fe4;
import X.Fuj;
import X.Fuk;
import X.InterfaceC6680NRa;
import X.InterfaceC6707NSb;
import X.InterfaceC6751NTv;
import X.JvN;
import X.JvQ;
import X.KGu;
import X.KGv;
import X.LCn;
import X.M6w;
import X.MLH;
import X.MNZ;
import X.MTU;
import X.MTV;
import X.N09;
import X.N0A;
import X.N4W;
import X.N4X;
import X.NH4;
import X.NHo;
import X.NHr;
import X.NIF;
import X.NIK;
import X.NIL;
import X.NIT;
import X.NKE;
import X.NTH;
import X.QJX;
import X.QJb;
import X.SUA;
import X.Scg;
import X.Yod;
import X.Yoq;
import X.Yor;
import X.acp;
import X.ao8;
import X.apV;
import X.b0N;
import X.b7D;
import X.bBB;
import X.bDO;
import X.bDP;
import X.bJd;
import X.bJx;
import X.bK2;
import X.bK3;
import X.bKS;
import X.bLM;
import X.bLa;
import X.bLu;
import X.bMd;
import X.bfR;
import X.bmv;
import X.bn5;
import X.bn7;
import X.btP;
import X.c5s;
import X.cHs;
import X.crj;
import X.csz;
import X.fv3;
import X.fvE;
import X.hrL;
import X.huj;
import X.iN7;
import X.iVo;
import X.idm;
import X.idn;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.ImagineSharedNetworkService;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.model.ImagineVideoPromptPiece;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public class ImagineVideoViewModel extends AndroidViewModel {
    public C5236MkG A00;
    public ImagineVideoGeneration A01;
    public File A02;
    public 5Jf A03;
    public 5Jf A04;
    public boolean A05;
    public boolean A06;
    public File A07;
    public 5Jf A08;
    public boolean A09;
    public boolean A0A;
    public final Application A0B;
    public final InterfaceC6707NSb A0C;
    public final NTH A0D;
    public final ImagineVideoRepository A0E;
    public final C4852Mcj A0F;
    public final ImagineVideoParams A0G;
    public final C5109Mh9 A0H;
    public final InterfaceC6751NTv A0I;
    public final 0V3 A0J;
    public final 0V3 A0K;
    public final Function1 A0L;
    public final Function1 A0M;
    public final Function3 A0N;
    public final Fuj A0O;
    public final Yoq A0P;
    public final 4HU A0Q;
    public final Fuk A0R;
    public final boolean A0S;
    public final boolean A0T;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:17:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:27:0x0140  */
    /* JADX WARN: Code duplicated, block: B:75:0x0372 A[PHI: r1 r4
      0x0372: PHI (r1v36 java.lang.String) = (r1v32 java.lang.String), (r1v38 java.lang.String) binds: [B:74:0x0370, B:68:0x0360] A[DONT_GENERATE, DONT_INLINE]
      0x0372: PHI (r4v7 com.meta.metaai.imagine.video.model.ImagineVideoResponse$Success) = 
      (r4v6 com.meta.metaai.imagine.video.model.ImagineVideoResponse$Success)
      (r4v8 com.meta.metaai.imagine.video.model.ImagineVideoResponse$Success)
     binds: [B:74:0x0370, B:68:0x0360] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x037f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0387  */
    public ImagineVideoViewModel(Application application, InterfaceC6707NSb interfaceC6707NSb, NTH nth, ImagineVideoParams imagineVideoParams, InterfaceC6751NTv interfaceC6751NTv, Function1 function1, Function1 function2, Function3 function3) throws Exception {
        boolean z;
        boolean z2;
        Object value;
        C5339Mmj c5339Mmj;
        Float fValueOf;
        ImagineVideoResponse.Success success;
        Uri uriFromFile;
        String str;
        InterfaceC6680NRa interfaceC6680NRa;
        super(application);
        csz.A0q(imagineVideoParams, 1);
        csz.A0g(function1);
        csz.A0j(interfaceC6751NTv);
        this.A0B = application;
        this.A0G = imagineVideoParams;
        this.A0C = interfaceC6707NSb;
        this.A0M = function1;
        this.A0L = function2;
        this.A0N = function3;
        this.A0I = interfaceC6751NTv;
        this.A0D = nth;
        b0N b0n = ImagineVideoRepository.A0K;
        5zU viewModelScope = ViewModelKt.getViewModelScope(this);
        ImagineSource imagineSource = imagineVideoParams.A02;
        String str2 = imagineVideoParams.A0F;
        ImagineSharedNetworkService imagineSharedNetworkService = new ImagineSharedNetworkService();
        imagineSharedNetworkService.A00 = application;
        imagineSharedNetworkService.A02 = interfaceC6707NSb;
        imagineSharedNetworkService.A03 = imagineSource;
        imagineSharedNetworkService.A04 = str2;
        imagineSharedNetworkService.A01 = 1dJ.A00(interfaceC6707NSb);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z3 = imagineVideoParams.A0P;
        boolean z4 = imagineVideoParams.A0Q;
        ImagineVideoRepository imagineVideoRepository = new ImagineVideoRepository();
        imagineVideoRepository.A00 = application;
        imagineVideoRepository.A03 = interfaceC6707NSb;
        imagineVideoRepository.A07 = viewModelScope;
        imagineVideoRepository.A05 = imagineSharedNetworkService;
        imagineVideoRepository.A04 = imagineSource;
        imagineVideoRepository.A06 = str2;
        imagineVideoRepository.A0I = z3;
        imagineVideoRepository.A0J = z4;
        Integer num = 0Rv.A00;
        imagineVideoRepository.A02 = 1dJ.A00(interfaceC6707NSb);
        imagineVideoRepository.A01 = new 0OC(new 0qG() { // from class: X.Mrh
            public final long now() {
                return SystemClock.uptimeMillis();
            }
        });
        3Bf r0 = 3Bd.A00(idm.A00);
        imagineVideoRepository.A0B = r0;
        imagineVideoRepository.A0G = Dhg.A10((5Jf) null, r0);
        idn idnVar = idn.A00;
        3Bf r1 = 3Bd.A00(idnVar);
        imagineVideoRepository.A09 = r1;
        imagineVideoRepository.A0E = Dhg.A10((5Jf) null, r1);
        3Bf r2 = 3Bd.A00(idnVar);
        imagineVideoRepository.A0C = r2;
        imagineVideoRepository.A0H = Dhg.A10((5Jf) null, r2);
        3Bf r3 = 3Bd.A00(idnVar);
        imagineVideoRepository.A0A = r3;
        imagineVideoRepository.A0F = Dhg.A10((5Jf) null, r3);
        3Bf r4 = 3Bd.A00((Object) null);
        imagineVideoRepository.A08 = r4;
        imagineVideoRepository.A0D = Dhg.A10((5Jf) null, r4);
        if (imagineVideoRepository.A0J && (interfaceC6680NRa = MTV.A00(imagineVideoRepository.A03).A01) != null) {
            while (!AbstractC1601L6u.A1b(interfaceC6680NRa, imagineVideoRepository.A0B)) {
            }
        }
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0E = imagineVideoRepository;
        this.A0H = new C5109Mh9(application, imagineVideoParams.A01);
        String str3 = imagineVideoParams.A0D;
        if (str3 != null && !QJX.A19(str3) && (str = imagineVideoParams.A07) != null) {
            z = QJX.A19(str);
        }
        this.A0T = z;
        Integer num2 = 0Rv.A0C;
        this.A0J = 0Uz.A00(num2, C6564NMm.A05(79));
        boolean z5 = imagineVideoParams.A0O;
        5k2 r9 = 1B2.A09();
        this.A0S = !z5 ? !18k.A1Y(r9, 36318887701919824L) : !18k.A1Y(r9, 36318887701985361L);
        this.A0K = C6563NMl.A01(num2, this, 12);
        int iA00 = (int) AbstractC1602L6v.A00(18m.A0A(this.A0J));
        String string = application.getString(2132029498);
        String str4 = imagineVideoParams.A0B;
        if (str4 != null) {
            z2 = QJX.A19(str4);
        }
        boolean z6 = imagineVideoParams.A0N;
        huj hujVar = huj.A01;
        ArrayList arrayListA10 = 001.A10(4);
        int i = 0;
        do {
            arrayListA10.add(null);
            i++;
        } while (i < 4);
        Yod yodA02 = EyS.A02(arrayListA10);
        ArrayList arrayListA11 = 001.A10(8);
        int i2 = 0;
        do {
            arrayListA11.add(null);
            i2++;
        } while (i2 < 8);
        Yod yodA03 = EyS.A02(arrayListA11);
        AbstractC1602L6v.A1N(yodA02, 12, yodA03);
        C5339Mmj c5339Mmj2 = new C5339Mmj();
        c5339Mmj2.A0I = null;
        c5339Mmj2.A0J = null;
        c5339Mmj2.A0U = true;
        c5339Mmj2.A03 = 0L;
        c5339Mmj2.A01 = 0.0f;
        c5339Mmj2.A0h = false;
        c5339Mmj2.A00 = 0.0f;
        c5339Mmj2.A0K = hujVar;
        c5339Mmj2.A02 = iA00;
        c5339Mmj2.A0f = false;
        c5339Mmj2.A0g = false;
        c5339Mmj2.A0H = str4;
        c5339Mmj2.A0M = yodA02;
        c5339Mmj2.A06 = null;
        c5339Mmj2.A0L = yodA03;
        c5339Mmj2.A04 = null;
        c5339Mmj2.A0Q = true;
        c5339Mmj2.A0S = z2;
        c5339Mmj2.A07 = string;
        c5339Mmj2.A0C = num;
        c5339Mmj2.A0O = false;
        c5339Mmj2.A09 = "";
        c5339Mmj2.A08 = "";
        c5339Mmj2.A0F = "";
        c5339Mmj2.A0i = false;
        c5339Mmj2.A0B = null;
        c5339Mmj2.A0D = null;
        c5339Mmj2.A0E = null;
        c5339Mmj2.A0e = false;
        c5339Mmj2.A0X = true;
        c5339Mmj2.A0P = false;
        c5339Mmj2.A0W = true;
        c5339Mmj2.A0T = false;
        c5339Mmj2.A0R = false;
        c5339Mmj2.A0d = false;
        c5339Mmj2.A0a = false;
        c5339Mmj2.A0Z = false;
        c5339Mmj2.A0b = false;
        c5339Mmj2.A0Y = true;
        c5339Mmj2.A0G = null;
        c5339Mmj2.A0V = false;
        c5339Mmj2.A05 = null;
        c5339Mmj2.A0c = false;
        c5339Mmj2.A0A = null;
        c5339Mmj2.A0N = z6;
        3Bf r5 = Dhh.A0y(c5339Mmj2);
        this.A0P = r5;
        1fT r10 = Dhg.A10((5Jf) null, r5);
        this.A0R = r10;
        1tR r6 = 1wP.A02(num, 1, 0);
        this.A0O = r6;
        this.A0Q = new 1wQ((5Jf) null, r6);
        this.A08 = new 3CN((5Jf) null);
        this.A04 = new 3CN((5Jf) null);
        this.A03 = new 3CN((5Jf) null);
        this.A0F = new C4852Mcj();
        if (!this.A0G.A0Q) {
            MLH mlhA00 = MTV.A00(this.A0C);
            mlhA00.A03 = null;
            mlhA00.A02 = null;
            mlhA00.A01 = null;
        }
        A03(this, imagineVideoRepository.A0G, 3);
        1wa.A03(ViewModelKt.getViewModelScope(this), new 6Ca(new NIT(this, 4), imagineVideoRepository.A0D, 4));
        A03(this, r10, 5);
        ImagineVideoParams.StartingAsset startingAsset = imagineVideoParams.A03;
        if (startingAsset instanceof ImagineVideoParams.StartingAsset.UserVideo) {
            1G9.A03(num, 1Eu.A00, new NHo(startingAsset, this, null, 5), ViewModelKt.getViewModelScope(this));
        } else if (startingAsset instanceof ImagineVideoParams.StartingAsset.VideoGenEnt) {
            A0D(this, ((ImagineVideoParams.StartingAsset.VideoGenEnt) startingAsset).A00);
        } else {
            if (!(startingAsset instanceof ImagineVideoParams.StartingAsset.UserImage)) {
                throw 18k.A1A();
            }
            ImagineVideoParams.StartingAsset.UserImage userImage = (ImagineVideoParams.StartingAsset.UserImage) startingAsset;
            Integer num3 = imagineVideoParams.A05;
            Integer num4 = imagineVideoParams.A04;
            if (this instanceof M6w) {
                M6w m6w = (M6w) this;
                Uri uri = userImage.A00;
                m6w.A01 = uri;
                Yoq yoq = m6w.A0P;
                do {
                    value = yoq.getValue();
                    c5339Mmj = (C5339Mmj) value;
                    fValueOf = null;
                    if (num3 != null) {
                        int iIntValue = num3.intValue();
                        if (num4 != null) {
                            fValueOf = Float.valueOf(iIntValue / num4.intValue());
                        }
                    }
                } while (!yoq.AYl(value, C5339Mmj.A00(null, null, null, c5339Mmj, null, null, null, application.getString(2132029470), fValueOf, null, null, null, null, null, null, uri.toString(), null, null, null, 0.0f, 0.0f, 0, -33619969, 4895, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, true, true)));
                ImagineVideoParams imagineVideoParams2 = m6w.A0G;
                if (imagineVideoParams2.A0Q && (m6w.A0E.A0G.getValue() instanceof N4X)) {
                    InterfaceC6707NSb interfaceC6707NSb2 = m6w.A0C;
                    List list = MTV.A00(interfaceC6707NSb2).A03;
                    if (list != null) {
                        int iA04 = 4HW.A04(MTV.A00(interfaceC6707NSb2).A02, 0);
                        C4852Mcj c4852Mcj = m6w.A0F;
                        List list2 = c4852Mcj.A01;
                        list2.clear();
                        list2.addAll(list);
                        c4852Mcj.A00 = iA04;
                        ImagineVideoResponse imagineVideoResponseA00 = c4852Mcj.A00();
                        if (imagineVideoResponseA00 instanceof ImagineVideoResponse.Success) {
                            success = (ImagineVideoResponse.Success) imagineVideoResponseA00;
                            if (success == null || (string = success.A00.A05) == null) {
                            }
                            A0E(m6w, str, string);
                        } else {
                            success = null;
                        }
                        File file = ((ImagineVideoViewModel) m6w).A02;
                        String string2 = (file == null || (uriFromFile = Uri.fromFile(file)) == null) ? null : uriFromFile.toString();
                        String str5 = success != null ? success.A00.A06 : null;
                        A0E(m6w, str5, string2);
                    } else {
                        if (!imagineVideoParams2.A0J.isEmpty()) {
                            NIF.A06(m6w, 1GE.A00, ViewModelKt.getViewModelScope(m6w), 26);
                        }
                        ((ImagineVideoViewModel) m6w).A03 = 1G9.A04(1GE.A00, new NHr(application, m6w, null, 1), ViewModelKt.getViewModelScope(m6w));
                    }
                } else {
                    if (!imagineVideoParams2.A0J.isEmpty()) {
                        NIF.A06(m6w, 1GE.A00, ViewModelKt.getViewModelScope(m6w), 26);
                    }
                    ((ImagineVideoViewModel) m6w).A03 = 1G9.A04(1GE.A00, new NHr(application, m6w, null, 1), ViewModelKt.getViewModelScope(m6w));
                }
            } else {
                A09(this);
            }
        }
        A07(this);
        ImagineVideoRepository imagineVideoRepository2 = this.A0E;
        ImagineVideoRepository.A00();
        A03(this, imagineVideoRepository2.A0F, 6);
        A03(this, imagineVideoRepository2.A0E, 7);
        A03(this, imagineVideoRepository2.A0H, 8);
        A0F(this, true);
    }

    public static LCn A00(ImagineVideoViewModel imagineVideoViewModel) {
        return (LCn) imagineVideoViewModel.A0K.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0097 A[PHI: r1 r11
      0x0097: PHI (r1v1 java.lang.Object) = (r1v0 java.lang.Object), (r1v45 java.lang.Object) binds: [B:25:0x0062, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r11v6 java.io.File) = (r11v1 java.io.File), (r11v8 java.io.File) binds: [B:25:0x0062, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:6:0x0012  */
    /* JADX WARN: Code duplicated, block: B:74:0x0226  */
    /* JADX WARN: Code duplicated, block: B:75:0x0229  */
    /* JADX WARN: Code duplicated, block: B:78:0x0238  */
    /* JADX WARN: Code duplicated, block: B:82:0x0252  */
    /* JADX WARN: Code duplicated, block: B:83:0x0254  */
    /* JADX WARN: Code duplicated, block: B:98:? A[SYNTHETIC] */
    public static final Object A01(Uri uri, ImagineVideoViewModel imagineVideoViewModel, 5Bx r24) {
        boolean z;
        C6436NGe c6436NGeA00;
        File file;
        bK3 bk3A00;
        long j;
        Float f;
        Yoq yoq;
        Object value;
        Object value2;
        C5339Mmj c5339Mmj;
        File file2;
        Uri uriFromFile;
        Object value3;
        C4810Mc2 c4810Mc2;
        Object value4;
        C5339Mmj c5339Mmj2;
        File file3;
        Object obj = uri;
        if (r24 instanceof C6436NGe) {
            z = ((C6436NGe) r24).$t == 15;
        }
        if (z) {
            c6436NGeA00 = (C6436NGe) r24;
            int i = c6436NGeA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6436NGeA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c6436NGeA00 = C6436NGe.A00(imagineVideoViewModel, r24, 15);
            }
        } else {
            c6436NGeA00 = C6436NGe.A00(imagineVideoViewModel, r24, 15);
        }
        Object objA00 = c6436NGeA00.A02;
        1HI r4 = 1HI.A02;
        int i2 = c6436NGeA00.A00;
        if (i2 == 0) {
            04M.A01(objA00);
            imagineVideoViewModel.A0A = true;
            file = imagineVideoViewModel.A07;
            if (file == null) {
                Application application = imagineVideoViewModel.A0B;
                String strA0w = 18k.A0w(obj);
                c6436NGeA00.A01 = obj;
                c6436NGeA00.A00 = 1;
                iVo ivo = new iVo();
                ivo.A00 = 1P6.A00(application);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                Uri uriA04 = null;
                try {
                    uriA04 = 09E.A04(strA0w);
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                if (uriA04 == null) {
                    objA00 = null;
                } else {
                    3CK r3 = 1GE.A00;
                    objA00 = 1G9.A00(c6436NGeA00, 7Mr.A01, new SUA(application, uriA04, ivo, strA0w, (5Bx) null, 7));
                }
                if (objA00 == r4) {
                    return r4;
                }
            } else {
                imagineVideoViewModel.A07 = file;
                bk3A00 = bBB.A00(imagineVideoViewModel.A0B, file);
                if (!A0G(bk3A00, imagineVideoViewModel, 18k.A0w(Uri.fromFile(file)))) {
                    if (bk3A00 != null) {
                        j = bk3A00.A08;
                    } else {
                        j = 0;
                    }
                    if (bk3A00 != null) {
                        f = new Float(18k.A02(bBB.A01(bk3A00).first) / AbstractC1602L6v.A0D(bBB.A01(bk3A00)));
                    } else {
                        f = null;
                    }
                    yoq = imagineVideoViewModel.A0P;
                    do {
                        value = yoq.getValue();
                    } while (!yoq.AYl(value, C5339Mmj.A00(null, null, null, (C5339Mmj) value, null, null, null, null, f, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -33619969, 8191, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                    if (j == 0) {
                        0sS.A0F("ImagineVideoViewModel", "Got video duration of 0");
                    }
                    if (j > 18m.A0A(imagineVideoViewModel.A0J) || !imagineVideoViewModel.A0T || imagineVideoViewModel.A0G.A0R) {
                        do {
                            value2 = yoq.getValue();
                            c5339Mmj = (C5339Mmj) value2;
                            file2 = imagineVideoViewModel.A07;
                            if (file2 != null) {
                                uriFromFile = Uri.fromFile(file2);
                            } else {
                                uriFromFile = null;
                            }
                        } while (!yoq.AYl(value2, C5339Mmj.A00(null, null, null, c5339Mmj, null, null, null, null, null, null, null, null, null, String.valueOf(uriFromFile), null, null, null, null, null, 0.0f, 0.0f, 0, -7, 8191, 0L, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                        A0C(imagineVideoViewModel, imagineVideoViewModel.A07, false);
                    } else {
                        0V3 r2 = imagineVideoViewModel.A0K;
                        LCn lCn = (LCn) r2.getValue();
                        C6615NOm c6615NOmA04 = C6615NOm.A04(obj, imagineVideoViewModel, 87);
                        lCn.A05 = file;
                        lCn.A02 = j;
                        if (j == 0) {
                            0sS.A0E("VideoTrimmerViewModel", "Video duration is 0");
                            c6615NOmA04.invoke(null);
                        } else {
                            long j2 = lCn.A03;
                            float fCeil = (float) Math.ceil((j2 / 1000.0f) * 1.0f);
                            lCn.A01 = 0L;
                            lCn.A00 = Math.min(j, j2);
                            Yoq yoq2 = lCn.A09;
                            do {
                                value3 = yoq2.getValue();
                                c4810Mc2 = (C4810Mc2) value3;
                            } while (!yoq2.AYl(value3, C4810Mc2.A00(c4810Mc2.A04, c4810Mc2.A01, fCeil, c4810Mc2.A02, c4810Mc2.A03, false)));
                            5Jf r1 = lCn.A07;
                            if (r1 != null) {
                                r1.AUe((CancellationException) null);
                            }
                            5zU r5 = lCn.A06;
                            3CK r6 = 1GE.A00;
                            lCn.A07 = 1G9.A04(7Mr.A01, new NHr(c6615NOmA04, lCn, file, null, 3), r5);
                        }
                        1wa.A03(ViewModelKt.getViewModelScope(imagineVideoViewModel), AbstractC1601L6u.A0g(new NHo(imagineVideoViewModel, (5Bx) null, 7), ((LCn) r2.getValue()).A0A));
                        NIF.A07(imagineVideoViewModel, ViewModelKt.getViewModelScope(imagineVideoViewModel), 28);
                        do {
                            value4 = yoq.getValue();
                            c5339Mmj2 = (C5339Mmj) value4;
                            file3 = imagineVideoViewModel.A07;
                        } while (!yoq.AYl(value4, C5339Mmj.A00(null, null, null, c5339Mmj2, null, null, null, null, null, null, null, null, null, String.valueOf(file3 != null ? Uri.fromFile(file3) : null), null, null, null, null, null, 0.0f, 0.0f, 0, -65539, 8191, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                        ImagineVideoRepository imagineVideoRepository = imagineVideoViewModel.A0E;
                        b0N b0n = ImagineVideoRepository.A0K;
                        InterfaceC6707NSb interfaceC6707NSb = imagineVideoRepository.A03;
                        csz.A0q(interfaceC6707NSb, 0);
                        boolean zA0l = 1Y8.A0l(interfaceC6707NSb, "imagine_video_has_seen_trimmer_nux");
                        1Xx.A05(interfaceC6707NSb, "imagine_video_has_seen_trimmer_nux", true);
                        if (!zA0l) {
                            C5109Mh9 c5109Mh9 = imagineVideoViewModel.A0H;
                            EnumC4097MBr enumC4097MBr = EnumC4097MBr.Success;
                            Context context = c5109Mh9.A00;
                            Integer numValueOf = Integer.valueOf((int) Math.floor(10000.0d / 1000.0d));
                            imagineVideoViewModel.A0I(C5109Mh9.A00(enumC4097MBr, N0A.A00, c5109Mh9, 4HW.A0x(context, numValueOf, 2132029478), 4HW.A0x(context, numValueOf, 2132029479), null, null));
                        }
                        A0F(imagineVideoViewModel, false);
                    }
                }
            }
            return Unit.INSTANCE;
        }
        if (i2 != 1) {
            throw 18k.A0i();
        }
        obj = c6436NGeA00.A01;
        04M.A01(objA00);
        file = (File) objA00;
        if (file == null) {
            0sS.A0E("ImagineVideoViewModel", "Failed to get input video file");
            while (!C5339Mmj.A0A(imagineVideoViewModel.A0P)) {
            }
            imagineVideoViewModel.A0I(imagineVideoViewModel.A0H.A02(new Fe4(obj, imagineVideoViewModel, 134)));
        } else {
            imagineVideoViewModel.A07 = file;
            bk3A00 = bBB.A00(imagineVideoViewModel.A0B, file);
            if (!A0G(bk3A00, imagineVideoViewModel, 18k.A0w(Uri.fromFile(file)))) {
                if (bk3A00 != null) {
                    j = bk3A00.A08;
                } else {
                    j = 0;
                }
                if (bk3A00 != null) {
                    f = new Float(18k.A02(bBB.A01(bk3A00).first) / AbstractC1602L6v.A0D(bBB.A01(bk3A00)));
                } else {
                    f = null;
                }
                yoq = imagineVideoViewModel.A0P;
                do {
                    value = yoq.getValue();
                } while (!yoq.AYl(value, C5339Mmj.A00(null, null, null, (C5339Mmj) value, null, null, null, null, f, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -33619969, 8191, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                if (j == 0) {
                    0sS.A0F("ImagineVideoViewModel", "Got video duration of 0");
                }
                if (j > 18m.A0A(imagineVideoViewModel.A0J)) {
                    do {
                        value2 = yoq.getValue();
                        c5339Mmj = (C5339Mmj) value2;
                        file2 = imagineVideoViewModel.A07;
                        if (file2 != null) {
                            uriFromFile = Uri.fromFile(file2);
                        } else {
                            uriFromFile = null;
                        }
                    } while (!yoq.AYl(value2, C5339Mmj.A00(null, null, null, c5339Mmj, null, null, null, null, null, null, null, null, null, String.valueOf(uriFromFile), null, null, null, null, null, 0.0f, 0.0f, 0, -7, 8191, 0L, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                    A0C(imagineVideoViewModel, imagineVideoViewModel.A07, false);
                } else {
                    do {
                        value2 = yoq.getValue();
                        c5339Mmj = (C5339Mmj) value2;
                        file2 = imagineVideoViewModel.A07;
                        if (file2 != null) {
                            uriFromFile = Uri.fromFile(file2);
                        } else {
                            uriFromFile = null;
                        }
                    } while (!yoq.AYl(value2, C5339Mmj.A00(null, null, null, c5339Mmj, null, null, null, null, null, null, null, null, null, String.valueOf(uriFromFile), null, null, null, null, null, 0.0f, 0.0f, 0, -7, 8191, 0L, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
                    A0C(imagineVideoViewModel, imagineVideoViewModel.A07, false);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final LinkedHashMap A02(ImagineVideoViewModel imagineVideoViewModel, Map map) {
        String str;
        int size;
        Map mapA0N = map;
        Fuk fuk = imagineVideoViewModel.A0R;
        if (((C5339Mmj) fuk.getValue()).A0h) {
            str = "video_clip_trim";
        } else if (((C5339Mmj) fuk.getValue()).A0J == null || imagineVideoViewModel.A0F.A02()) {
            str = imagineVideoViewModel.A01 != null ? "video_generation_progress_screen" : "imagine_video_editor";
        } else {
            str = "video_response_view_screen";
        }
        EnumC4135MDe enumC4135MDe = EnumC4135MDe.ExternalConversationId;
        ImagineVideoParams imagineVideoParams = imagineVideoViewModel.A0G;
        02y r9 = 02y.A00(enumC4135MDe, imagineVideoParams.A09);
        EnumC4135MDe enumC4135MDe2 = EnumC4135MDe.Referrer;
        ImagineSource imagineSource = imagineVideoParams.A02;
        String str2 = imagineVideoParams.A08;
        int iOrdinal = imagineSource.ordinal();
        02y r10 = 02y.A00(enumC4135MDe2, ((iOrdinal == 83 || iOrdinal == 88) && str2 != null) ? str2 : imagineSource.name());
        EnumC4135MDe enumC4135MDe3 = EnumC4135MDe.DeeplinkEntrypoint;
        if (str2 == null) {
            str2 = "";
        }
        02y r11 = 02y.A00(enumC4135MDe3, str2);
        EnumC4135MDe enumC4135MDe4 = EnumC4135MDe.PromptPieceId;
        String str3 = imagineVideoParams.A0C;
        if (str3 == null) {
            str3 = "";
        }
        02y r12 = 02y.A00(enumC4135MDe4, str3);
        02y r13 = 02y.A00(EnumC4135MDe.BottomSheetSessionId, imagineVideoParams.A06);
        02y r14 = 02y.A00(EnumC4135MDe.SurfaceSessionId, imagineVideoParams.A0G);
        02y r15 = ANS.A10(EnumC4135MDe.IsLaunchedInMetaAiThread, imagineVideoParams.A0O);
        02y r16 = 02y.A00(EnumC4135MDe.Screen, str);
        EnumC4135MDe enumC4135MDe5 = EnumC4135MDe.NavChain;
        String str4 = imagineVideoParams.A0A;
        02y r17 = 02y.A00(enumC4135MDe5, str4 != null ? str4 : "");
        EnumC4135MDe enumC4135MDe6 = EnumC4135MDe.ItemsCountInHistoryList;
        C4852Mcj c4852Mcj = imagineVideoViewModel.A0F;
        synchronized (c4852Mcj) {
            size = c4852Mcj.A01.size();
        }
        Map mapA0M = 4NS.A0M(new 02y[]{r9, r10, r11, r12, r13, r14, r15, r16, r17, 02y.A00(enumC4135MDe6, String.valueOf(size))});
        if (mapA0N == null) {
            mapA0N = 4NS.A0N();
        }
        return 4NS.A0B(mapA0M, mapA0N);
    }

    public static void A03(ViewModel viewModel, Scg scg, int i) {
        1wa.A03(ViewModelKt.getViewModelScope(viewModel), new 6Ca(new NIT(viewModel, i), scg, 4));
    }

    public static final void A04(iN7 in7, ImagineVideoViewModel imagineVideoViewModel) {
        if (in7 != null) {
            NTH nth = imagineVideoViewModel.A0D;
            boolean z = in7.A02;
            LinkedHashMap linkedHashMapA02 = A02(imagineVideoViewModel, in7.A01);
            ImagineVideoParams imagineVideoParams = imagineVideoViewModel.A0G;
            nth.EEK("VIDEO_UPLOAD", imagineVideoParams.A07, imagineVideoParams.A09, MTU.A00(imagineVideoParams), imagineVideoParams.A0C, linkedHashMapA02, z);
        }
    }

    public static final void A05(ImagineVideoPromptPiece imagineVideoPromptPiece, ImagineVideoViewModel imagineVideoViewModel, String str, String str2, String str3) {
        Object value;
        if (str == null && imagineVideoPromptPiece == null) {
            throw 001.A0O("Either prompt or promptPiece must be non-null");
        }
        Yoq yoq = imagineVideoViewModel.A0P;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5339Mmj.A00(null, imagineVideoPromptPiece, null, (C5339Mmj) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -1342242820, 7551, 0L, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false)));
        1G9.A06(7Mr.A01, new NH4(imagineVideoPromptPiece, imagineVideoViewModel, str3, str, str2, null, 1), AbstractC1600L6t.A15(imagineVideoViewModel));
    }

    public static final void A06(ImagineVideoResponse imagineVideoResponse, ImagineVideoViewModel imagineVideoViewModel, Throwable th, Function0 function0) {
        if (imagineVideoResponse == null) {
            imagineVideoResponse = 4HW.A1C(th);
        }
        1G9.A06(1vc.A00, new NHr(function0, imagineVideoViewModel, imagineVideoResponse, null, 2), AbstractC1600L6t.A15(imagineVideoViewModel));
    }

    public static final void A07(ImagineVideoViewModel imagineVideoViewModel) throws Exception {
        fvE fveA0h;
        NHo nHo;
        imagineVideoViewModel.A08.AUe((CancellationException) null);
        boolean z = imagineVideoViewModel.A0G.A03 instanceof ImagineVideoParams.StartingAsset.UserImage;
        ImagineVideoRepository imagineVideoRepository = imagineVideoViewModel.A0E;
        Yoq yoq = imagineVideoRepository.A09;
        if (z) {
            while (!yoq.AYl(yoq.getValue(), idn.A00)) {
            }
            072 r4 = 7Br.A0K(GraphQlCallInput.A02, "I2V", "surface");
            ImagineSource imagineSource = imagineVideoRepository.A04;
            072.A00(r4, imagineSource != null ? AbstractC5295Mlp.A01(imagineSource) : null, fv3.A00(208));
            072.A00(r4, imagineVideoRepository.A06, "platform_surface_string_override");
            try {
                Object objA13 = AbstractC1602L6v.A13(JvN.class);
                csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.imagine.video.data.graphql.GenAIImagineVideoI2VSectionsQuery.BuilderForParams");
                KGu kGu = (KGu) objA13;
                GraphQlQueryParamSet.A00(r4, kGu.A01, "params");
                fveA0h = AbstractC1601L6u.A0h(new NIL(15, (5Bx) null), new hrL(new 1wR(new ImagineVideoRepository.retry.1((5Bx) null, C6570NMs.A00(kGu.ASe(), imagineVideoRepository, 117), 5, 1500L)), 6));
                nHo = new NHo(imagineVideoRepository, (5Bx) null, 1);
            } catch (Exception e) {
                if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                    throw e;
                }
                throw 001.A0Y(e);
            }
        } else {
            while (!yoq.AYl(yoq.getValue(), idn.A00)) {
            }
            072 r5 = 7Br.A0K(GraphQlCallInput.A02, (Object) null, "surface");
            072.A00(r5, "VIDEO", "surface");
            try {
                Object objA14 = AbstractC1602L6v.A13(JvQ.class);
                csz.A0t(objA14, "null cannot be cast to non-null type com.meta.metaai.imagine.video.data.graphql.GenAIImagineVideoSectionsQuery.BuilderForParams");
                KGv kGv = (KGv) objA14;
                GraphQlQueryParamSet.A00(r5, kGv.A01, "params");
                fveA0h = AbstractC1601L6u.A0h(new NIL(16, (5Bx) null), new hrL(new 1wR(new ImagineVideoRepository.retry.1((5Bx) null, C6570NMs.A00(kGv.ASe(), imagineVideoRepository, 118), 5, 1500L)), 7));
                nHo = new NHo(imagineVideoRepository, (5Bx) null, 2);
            } catch (Exception e2) {
                if (!(e2 instanceof ClassNotFoundException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InstantiationException) && !(e2 instanceof InvocationTargetException) && !(e2 instanceof NoSuchMethodException)) {
                    throw e2;
                }
                throw 001.A0Y(e2);
            }
        }
        imagineVideoViewModel.A08 = 1wa.A03(imagineVideoRepository.A07, AbstractC1601L6u.A0g(nHo, fveA0h));
    }

    public static final void A08(ImagineVideoViewModel imagineVideoViewModel) {
        ImagineVideoParams imagineVideoParams;
        String str;
        Object next;
        if (imagineVideoViewModel.A09 || (str = (imagineVideoParams = imagineVideoViewModel.A0G).A0C) == null) {
            return;
        }
        Fuk fuk = imagineVideoViewModel.A0R;
        if (((C5339Mmj) fuk.getValue()).A0h) {
            return;
        }
        Yod yod = ((C5339Mmj) fuk.getValue()).A0M;
        if (!(yod instanceof Collection) || !yod.isEmpty()) {
            Iterator it = yod.iterator();
            while (it.hasNext()) {
                if (it.next() == null) {
                    return;
                }
            }
        }
        if (imagineVideoViewModel.A0A) {
            return;
        }
        AlE alE = new AlE(new AlD(C6607NOe.A02(14), NKE.A00, 1qe.A0I(C6607NOe.A02(13), QJb.A0h(((C5339Mmj) fuk.getValue()).A0M))));
        do {
            if (!alE.hasNext()) {
                next = null;
                break;
            }
            next = alE.next();
        } while (!csz.areEqual(((ImagineVideoPromptPiece) ((02y) next).second).A02, str));
        02y r1 = (02y) next;
        if (r1 != null) {
            MNZ mnz = (MNZ) r1.first;
            ImagineVideoPromptPiece imagineVideoPromptPiece = (ImagineVideoPromptPiece) r1.second;
            imagineVideoViewModel.A0L(mnz);
            imagineVideoViewModel.A0K(imagineVideoPromptPiece, true);
            imagineVideoViewModel.A09 = true;
            return;
        }
        if (imagineVideoParams.A0E != null) {
            C5109Mh9 c5109Mh9 = imagineVideoViewModel.A0H;
            EnumC4097MBr enumC4097MBr = EnumC4097MBr.Error;
            Context context = c5109Mh9.A00;
            imagineVideoViewModel.A0I(C5109Mh9.A00(enumC4097MBr, N0A.A00, c5109Mh9, context.getString(2132029511), context.getString(2132029510), null, null));
        }
    }

    public static final void A09(ImagineVideoViewModel imagineVideoViewModel) {
        Object value;
        C5339Mmj c5339Mmj;
        String str;
        String string;
        Uri uriFromFile;
        imagineVideoViewModel.A01 = null;
        ImagineVideoResponse imagineVideoResponseA00 = imagineVideoViewModel.A0F.A00();
        ImagineVideoResponse.Success success = imagineVideoResponseA00 instanceof ImagineVideoResponse.Success ? (ImagineVideoResponse.Success) imagineVideoResponseA00 : null;
        Yoq yoq = imagineVideoViewModel.A0P;
        do {
            value = yoq.getValue();
            c5339Mmj = (C5339Mmj) value;
            if (success != null) {
                ImagineVideoGeneration imagineVideoGeneration = success.A00;
                str = imagineVideoGeneration.A06;
                string = imagineVideoGeneration.A05;
                if (string == null) {
                }
            } else {
                str = null;
            }
            File file = imagineVideoViewModel.A02;
            string = (file == null || (uriFromFile = Uri.fromFile(file)) == null) ? null : uriFromFile.toString();
        } while (!yoq.AYl(value, C5339Mmj.A00(null, null, null, c5339Mmj, null, null, null, null, null, null, null, null, str, string, null, null, null, null, null, 0.0f, 0.0f, 0, -201392132, 8191, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
        imagineVideoViewModel.A0I(imagineVideoViewModel.A0H.A01(null));
    }

    public static final void A0A(ImagineVideoViewModel imagineVideoViewModel) {
        Object value;
        C4810Mc2 c4810Mc2;
        Object objA0O;
        LCn lCnA00 = A00(imagineVideoViewModel);
        C6607NOe c6607NOeA02 = C6607NOe.A02(15);
        C6612NOj c6612NOjA03 = C6612NOj.A03(imagineVideoViewModel, 23);
        C6612NOj c6612NOjA04 = C6612NOj.A03(imagineVideoViewModel, 24);
        long j = lCnA00.A01;
        long j2 = lCnA00.A00;
        File file = lCnA00.A05;
        if (file == null) {
            0sS.A0E("VideoTrimmerViewModel", "Failed to get untrimmed video file");
            c6612NOjA04.invoke(null);
            return;
        }
        Yoq yoq = lCnA00.A09;
        do {
            value = yoq.getValue();
            c4810Mc2 = (C4810Mc2) value;
        } while (!yoq.AYl(value, C4810Mc2.A00(c4810Mc2.A04, c4810Mc2.A01, c4810Mc2.A00, c4810Mc2.A02, c4810Mc2.A03, true)));
        Application application = ((AndroidViewModel) lCnA00).application;
        csz.A0t(application, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
        C6615NOm c6615NOm = new C6615NOm(lCnA00, (Function1) c6612NOjA04, 89);
        C6615NOm c6615NOm2 = new C6615NOm(lCnA00, (Function1) c6612NOjA03, 90);
        iVo ivo = new iVo();
        ivo.A00 = 1P6.A00(application);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        bn5 bn5Var = new bn5();
        bmv bmvVar = new bmv((cHs) null, (crj) null);
        bn7 bn7Var = new bn7();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        Integer num = 0Rv.A0C;
        c5s c5sVar = new c5s();
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        ThreadPoolExecutor threadPoolExecutorA00 = bDP.A00(apV.A00(num), c5sVar, 2, -1);
        bfR bfr = new bfR();
        bK3 bk3A00 = bBB.A00(application, file);
        if (bk3A00 == null) {
            objA0O = 001.A0Q(Yor.A00(286));
        } else {
            02y r0 = bBB.A01(bk3A00);
            int iA0E = AbstractC1602L6v.A0E(r0);
            int iA0D = AbstractC1602L6v.A0D(r0);
            if (j < 0 || j2 <= 0) {
                objA0O = 001.A0O("Start and end times must be non-negative");
            } else if (j >= j2) {
                objA0O = 001.A0O("Start time must be before end time");
            } else {
                if (j == 0 && j2 >= bk3A00.A08) {
                    c6615NOm2.invoke(file);
                    return;
                }
                long j3 = bk3A00.A08;
                if (j >= j3 || j2 > j3) {
                    objA0O = 001.A0O("Start and end times must be within the duration of the video");
                } else {
                    bK2 bk2A03 = bLu.A03(application, file, iA0E, iA0D, true);
                    if (bk2A03 != null) {
                        bJd bjd = new bJd(file);
                        bjd.A03 = new btP(TimeUnit.MILLISECONDS, j, j2);
                        ao8 ao8VarA00 = bjd.A00();
                        bJx bjx = new bJx();
                        bLa bla = new bLa(acp.A05);
                        bla.A04(ao8VarA00);
                        bjx.A03(new bKS(bla));
                        if (bk3A00.A0N) {
                            bLa bla2 = new bLa(acp.A02);
                            bla2.A04(ao8VarA00);
                            bjx.A03(new bKS(bla2));
                        }
                        bMd bmd = new bMd(bjx);
                        bDO bdo = new bDO();
                        bdo.A08 = bmd;
                        C5751Mux c5751Mux = new C5751Mux();
                        c5751Mux.A01 = c6615NOm;
                        c5751Mux.A02 = c6607NOeA02;
                        c5751Mux.A00 = c6615NOm2;
                        $StoreFenceHelper.DUMMY_VOLATILE = 0;
                        bdo.A07 = c5751Mux;
                        bdo.A06 = bk2A03;
                        bLM blm = new bLM(bdo);
                        b7D b7d = new b7D();
                        b7d.A00 = application;
                        b7d.A0C = blm;
                        b7d.A05 = ivo;
                        b7d.A0A = bn5Var;
                        b7d.A09 = bmvVar;
                        b7d.A0B = bn7Var;
                        b7d.A0E = threadPoolExecutorA00;
                        b7d.A07 = bfr;
                        bLu.A00(b7d.A00());
                        return;
                    }
                    objA0O = 001.A0Q("Failed to get media transcode params");
                }
            }
        }
        c6615NOm.invoke(objA0O);
    }

    public static final void A0B(ImagineVideoViewModel imagineVideoViewModel, File file) {
        if (file == null) {
            imagineVideoViewModel.A0I(imagineVideoViewModel.A0H.A02(AbstractC1600L6t.A14(imagineVideoViewModel, 130)));
            return;
        }
        if (file.length() >= 409600000) {
            imagineVideoViewModel.A05 = true;
            C5109Mh9 c5109Mh9 = imagineVideoViewModel.A0H;
            EnumC4097MBr enumC4097MBr = EnumC4097MBr.Error;
            Context context = c5109Mh9.A00;
            imagineVideoViewModel.A0I(C5109Mh9.A00(enumC4097MBr, N0A.A00, c5109Mh9, context.getString(2132029489), 4HW.A0x(context, Integer.valueOf((int) Math.floor(4.096E8d / 1000000.0d)), 2132029484), null, null));
            while (!C5339Mmj.A0A(imagineVideoViewModel.A0P)) {
            }
            return;
        }
        if (file.exists()) {
            imagineVideoViewModel.A03 = 1G9.A04(7Mr.A01, new NHo(file, imagineVideoViewModel, null, 9), AbstractC1600L6t.A15(imagineVideoViewModel));
            return;
        }
        Integer num = 0Rv.A00;
        Map mapA03 = 39C.A03(EnumC4135MDe.UploadExceptionMessage, "Could not start upload. Video file does not exist");
        csz.A0f(mapA03);
        iN7 in7 = new iN7();
        in7.A00 = num;
        in7.A02 = false;
        in7.A01 = mapA03;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04(in7, imagineVideoViewModel);
        A06(null, imagineVideoViewModel, new FileNotFoundException("Video file does not exist"), null);
    }

    public static final void A0C(ImagineVideoViewModel imagineVideoViewModel, File file, boolean z) {
        Object value;
        C5339Mmj c5339Mmj;
        ImagineVideoParams imagineVideoParams;
        Object value2;
        C5339Mmj c5339Mmj2;
        File file2;
        Uri uriFromFile;
        imagineVideoViewModel.A0A = false;
        imagineVideoViewModel.A02 = file;
        Yoq yoq = imagineVideoViewModel.A0P;
        do {
            value = yoq.getValue();
            c5339Mmj = (C5339Mmj) value;
            imagineVideoParams = imagineVideoViewModel.A0G;
            String str = imagineVideoParams.A0B;
            if (str != null) {
                QJX.A19(str);
            }
        } while (!yoq.AYl(value, C5339Mmj.A00(null, null, null, c5339Mmj, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -1025, 8191, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
        if (z || imagineVideoParams.A0I == null) {
            A0B(imagineVideoViewModel, imagineVideoViewModel.A02);
            if (csz.areEqual(file, imagineVideoViewModel.A07) || file == null) {
                return;
            }
            1G9.A07(new NHo(file, imagineVideoViewModel, null, 6), ViewModelKt.getViewModelScope(imagineVideoViewModel));
            return;
        }
        do {
            value2 = yoq.getValue();
            c5339Mmj2 = (C5339Mmj) value2;
            file2 = imagineVideoViewModel.A02;
        } while (!yoq.AYl(value2, C5339Mmj.A00(null, null, null, c5339Mmj2, null, null, null, null, null, null, null, null, null, (file2 == null || (uriFromFile = Uri.fromFile(file2)) == null) ? null : uriFromFile.toString(), null, null, null, null, null, 0.0f, 0.0f, 0, -65575, 8191, 0L, true, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
        A00(imagineVideoViewModel).A01();
    }

    public static final void A0D(ImagineVideoViewModel imagineVideoViewModel, String str) throws Exception {
        imagineVideoViewModel.A04.AUe((CancellationException) null);
        ImagineVideoRepository imagineVideoRepository = imagineVideoViewModel.A0E;
        csz.A0n(str);
        try {
            Object objA13 = AbstractC1602L6v.A13(C4899MdU.class);
            csz.A0t(objA13, "null cannot be cast to non-null type com.meta.metaai.imagine.video.data.graphql.GenAIImagineVideoGenerationStatusQuery.BuilderForVideoId");
            C5670Mte c5670Mte = (C5670Mte) objA13;
            c5670Mte.A01.A06("videoId", str);
            5Mf r2 = c5670Mte.ASe();
            r2.setFreshCacheAgeMs(0L);
            r2.setMaxToleratedCacheAgeMs(0L);
            imagineVideoViewModel.A04 = 1wa.A03(imagineVideoRepository.A07, new 6Ca(new NHo(imagineVideoRepository, (5Bx) null, 3), AbstractC1601L6u.A0h(new NIL(17, (5Bx) null), new 6Ca(new NIF(21, null), AbstractC1604L6x.A0P(new NIK(16, null), new C6351NCa(2Cx.A01(new C6449NHw(null, C6570NMs.A00(r2, imagineVideoRepository, 119))), 4)), 4)), 4));
            ImagineVideoRepository.A00();
        } catch (Exception e) {
            if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                throw e;
            }
            throw 001.A0Y(e);
        }
    }

    public static final void A0E(ImagineVideoViewModel imagineVideoViewModel, String str, String str2) {
        Object value;
        C4852Mcj c4852Mcj;
        Uri uri;
        ImagineVideoParams.StartingAsset startingAsset = imagineVideoViewModel.A0G.A03;
        String string = null;
        if ((startingAsset instanceof ImagineVideoParams.StartingAsset.UserImage) && (uri = ((ImagineVideoParams.StartingAsset.UserImage) startingAsset).A00) != null) {
            string = uri.toString();
        }
        Yoq yoq = imagineVideoViewModel.A0P;
        do {
            value = yoq.getValue();
            c4852Mcj = imagineVideoViewModel.A0F;
        } while (!yoq.AYl(value, C5339Mmj.A00(null, null, null, (C5339Mmj) value, null, null, null, null, null, null, null, null, str, str2, null, string, null, null, null, 0.0f, 0.0f, 0, -1543569412, 8032, 0L, false, false, false, false, false, false, true, true, false, c4852Mcj.A02(), c4852Mcj.A03(), true, true, true, false, false)));
    }

    public static final void A0F(ImagineVideoViewModel imagineVideoViewModel, boolean z) {
        NTH nth = imagineVideoViewModel.A0D;
        ImagineVideoParams imagineVideoParams = imagineVideoViewModel.A0G;
        nth.ECx(MTU.A00(imagineVideoParams), imagineVideoParams.A0C, imagineVideoParams.A09, A02(imagineVideoViewModel, null), z);
    }

    public static final boolean A0G(bK3 bk3, ImagineVideoViewModel imagineVideoViewModel, String str) {
        Object value;
        if (bk3 == null || bk3.A07 != 0) {
            return false;
        }
        0sS.A0F("ImagineVideoViewModel", "Got video bitrate of 0");
        imagineVideoViewModel.A03.AUe((CancellationException) null);
        Yoq yoq = imagineVideoViewModel.A0P;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5339Mmj.A00(null, null, null, (C5339Mmj) value, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, 0.0f, 0.0f, 0, -65539, 8191, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
        C5109Mh9 c5109Mh9 = imagineVideoViewModel.A0H;
        EnumC4097MBr enumC4097MBr = EnumC4097MBr.Error;
        Context context = c5109Mh9.A00;
        imagineVideoViewModel.A0I(C5109Mh9.A00(enumC4097MBr, N09.A00, c5109Mh9, context.getString(2132029489), context.getString(2132029488), null, null));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    public final void A0H() {
        Application application;
        int i;
        String string;
        boolean z;
        Object value;
        ImagineVideoRepository imagineVideoRepository = this.A0E;
        Object value2 = imagineVideoRepository.A0G.getValue();
        Object value3 = imagineVideoRepository.A0F.getValue();
        if ((value3 instanceof N4X) && value3 != null) {
            throw 001.A0U("quotaRemaining");
        }
        InterfaceC6680NRa interfaceC6680NRa = (InterfaceC6680NRa) imagineVideoRepository.A0G.getValue();
        if (this.A05) {
            application = this.A0B;
            string = 4HW.A0x(application, Integer.valueOf((int) Math.floor(4.096E8d / 1000000.0d)), 2132029505);
        } else {
            if (interfaceC6680NRa instanceof N4W) {
                application = this.A0B;
                i = 2132029496;
            } else if ((this.A0T && (interfaceC6680NRa instanceof idn)) || ((interfaceC6680NRa instanceof N4X) && QJX.A19((CharSequence) ((N4X) interfaceC6680NRa).A00))) {
                application = this.A0B;
                i = 2132029504;
            } else {
                application = this.A0B;
                i = 2132029506;
            }
            string = application.getString(i);
        }
        if (!(value2 instanceof N4W)) {
            z = value2 instanceof idn ? false : true;
        }
        application.getString(2132029498);
        String string2 = value2 instanceof idn ? application.getString(2132029507) : application.getString(2132029498);
        Yoq yoq = this.A0P;
        do {
            value = yoq.getValue();
        } while (!yoq.AYl(value, C5339Mmj.A00(null, null, null, (C5339Mmj) value, string2, "", string, null, null, 0Rv.A0C, null, null, null, null, "", null, null, null, null, 0.0f, 0.0f, 0, -33292289, 8191, 0L, false, false, false, false, false, z, false, false, false, false, false, false, false, false, false, false)));
    }

    public final void A0I(C5314MmH c5314MmH) {
        Fuj fuj = this.A0O;
        C4369MMv c4369MMv = new C4369MMv();
        c4369MMv.A00 = c5314MmH;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        fuj.G16(c4369MMv);
    }

    public final void A0J(ImagineVideoPromptPiece imagineVideoPromptPiece, String str) {
        if (str == null && imagineVideoPromptPiece == null) {
            throw 001.A0O("Either prompt or promptPiece must be non-null");
        }
        this.A0I.Arz(new C6553NMb(imagineVideoPromptPiece, this, str, 24));
    }

    public void A0K(ImagineVideoPromptPiece imagineVideoPromptPiece, boolean z) {
        Object value;
        Object value2;
        C5339Mmj c5339Mmj;
        ImagineVideoPromptPiece imagineVideoPromptPiece2;
        if (this instanceof M6w) {
            csz.A0q(imagineVideoPromptPiece, 0);
            if (!(this.A0E.A0G.getValue() instanceof idn)) {
                A0J(imagineVideoPromptPiece, null);
                return;
            }
            Yoq yoq = this.A0P;
            do {
                value2 = yoq.getValue();
                c5339Mmj = (C5339Mmj) value2;
                imagineVideoPromptPiece2 = null;
                if (z) {
                    imagineVideoPromptPiece2 = imagineVideoPromptPiece;
                }
            } while (!yoq.AYl(value2, C5339Mmj.A00(imagineVideoPromptPiece2, imagineVideoPromptPiece, null, c5339Mmj, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -98305, 7679, 0L, false, false, false, true, false, false, false, false, false, false, false, false, false, false, false, false)));
            return;
        }
        csz.A0q(imagineVideoPromptPiece, 0);
        ImagineVideoParams imagineVideoParams = this.A0G;
        if (imagineVideoParams.A0R) {
            String str = imagineVideoPromptPiece.A02;
            String str2 = imagineVideoPromptPiece.A01;
            csz.A0q(str, 0);
            csz.A0o(str2);
            ImagineVideoResponse.SelectPromptPieceResult selectPromptPieceResult = new ImagineVideoResponse.SelectPromptPieceResult();
            selectPromptPieceResult.A01 = str;
            selectPromptPieceResult.A00 = str2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            A06(selectPromptPieceResult, this, new CancellationException("Finish without response"), null);
            return;
        }
        ImagineVideoRepository.A00();
        1G9.A07(new NHo(imagineVideoPromptPiece, this, null, 8), ViewModelKt.getViewModelScope(this));
        if (z) {
            Yoq yoq2 = this.A0P;
            do {
                value = yoq2.getValue();
            } while (!yoq2.AYl(value, C5339Mmj.A00(imagineVideoPromptPiece, null, null, (C5339Mmj) value, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, 0, -32769, 8191, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
        }
        NTH nth = this.A0D;
        Integer num = 0Rv.A0N;
        String str3 = imagineVideoParams.A07;
        if (str3 == null) {
            str3 = imagineVideoParams.A09;
        }
        nth.EBT(num, num, str3, null, imagineVideoParams.A09, imagineVideoPromptPiece.A02, null, "ImagineVideoViewModel", MTU.A00(imagineVideoParams), imagineVideoParams.A0C, A02(this, null), false, true);
    }

    public final void A0L(MNZ mnz) {
        Object value;
        C5339Mmj c5339Mmj;
        csz.A0q(mnz, 0);
        Yoq yoq = this.A0P;
        do {
            value = yoq.getValue();
            c5339Mmj = (C5339Mmj) value;
            c5339Mmj.A0M.indexOf(mnz);
        } while (!yoq.AYl(value, C5339Mmj.A00(null, null, mnz, c5339Mmj, null, null, null, null, null, null, null, null, null, null, null, null, null, null, EyS.A02(mnz.A01), 0.0f, 0.0f, 0, -25089, 8191, 0L, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false)));
    }

    public final void A0M(Function0 function0) {
        C4852Mcj c4852Mcj = this.A0F;
        c4852Mcj.A00();
        ImagineVideoResponse imagineVideoResponseA00 = null;
        NTH nth = this.A0D;
        Integer num = 0Rv.A01;
        ImagineVideoParams imagineVideoParams = this.A0G;
        String str = imagineVideoParams.A09;
        nth.EBT(num, num, str, null, str, null, null, "ImagineVideoViewModel", MTU.A00(imagineVideoParams), imagineVideoParams.A0C, A02(this, null), false, true);
        if (imagineVideoParams.A0P) {
            ImagineVideoRepository imagineVideoRepository = this.A0E;
            if (imagineVideoRepository.A0I) {
                MTV.A00(imagineVideoRepository.A03).A01 = (InterfaceC6680NRa) imagineVideoRepository.A0B.getValue();
            }
            InterfaceC6707NSb interfaceC6707NSb = this.A0C;
            MTV.A00(interfaceC6707NSb).A03 = c4852Mcj.A01;
            MTV.A00(interfaceC6707NSb).A02 = Integer.valueOf(c4852Mcj.A00);
        }
        if (c4852Mcj.A00() != null) {
            imagineVideoResponseA00 = c4852Mcj.A00();
        } else if (!c4852Mcj.A02()) {
            ImagineVideoParams.StartingAsset startingAsset = imagineVideoParams.A03;
            ImagineVideoResponse.StartingAsset startingAsset2 = new ImagineVideoResponse.StartingAsset();
            startingAsset2.A00 = startingAsset;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            imagineVideoResponseA00 = startingAsset2;
        }
        A06(imagineVideoResponseA00, this, new CancellationException("Finish without response"), function0);
    }

    public void onCleared() {
        LCn lCnA00 = A00(this);
        5Jf r0 = lCnA00.A07;
        if (r0 != null) {
            r0.AUe((CancellationException) null);
        }
        lCnA00.A07 = null;
        lCnA00.A05 = null;
        C5236MkG c5236MkG = this.A00;
        if (c5236MkG != null) {
            c5236MkG.A03(this.A0B);
        }
        this.A00 = null;
    }
}
