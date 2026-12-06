package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDr extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public InterfaceC6707NSb A01;
    public C5318MmN A02;
    public ImagineEditCanvasRepository A03;
    public ImagineEditCanvasParams A04;
    public C5081Mge A05;
    public InterfaceC6751NTv A06;
    public Function0 A07;
    public Function0 A08;
    public Function0 A09;
    public Function0 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public Function1 A0D;
    public fum A0E;
    public fum A0F;
    public Scg A0G;

    /* JADX WARN: Code duplicated, block: B:45:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:6:0x008d  */
    public ViewModel create(Class cls) {
        boolean z;
        Object value;
        C5317MmK c5317MmK;
        float f;
        boolean z2;
        csz.A0q(cls, 0);
        Scg scg = this.A0G;
        Application application = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        ImagineEditCanvasParams imagineEditCanvasParams = this.A04;
        ImagineEditCanvasRepository imagineEditCanvasRepository = this.A03;
        C5318MmN c5318MmN = this.A02;
        C5081Mge c5081Mge = this.A05;
        fum fumVar = this.A0F;
        Function1 function1 = this.A0D;
        Function1 function2 = this.A0B;
        Function0 function0 = this.A08;
        fum fumVar2 = this.A0E;
        Function0 function3 = this.A07;
        Function0 function4 = this.A09;
        Function1 function5 = this.A0C;
        InterfaceC6751NTv interfaceC6751NTv = this.A06;
        Function0 function6 = this.A0A;
        csz.A0q(scg, 0);
        7Bs.A17(1, application, interfaceC6707NSb, imagineEditCanvasParams);
        4HX.A1R(imagineEditCanvasRepository, c5318MmN, c5081Mge, fumVar);
        4HX.A1T(function1, function2, function0, fumVar2, function3);
        4HX.A1S(function4, function5, interfaceC6751NTv, function6);
        C1744LCw c1744LCw = new C1744LCw(application);
        c1744LCw.A0K = scg;
        c1744LCw.A00 = application;
        c1744LCw.A01 = interfaceC6707NSb;
        c1744LCw.A04 = imagineEditCanvasParams;
        c1744LCw.A03 = imagineEditCanvasRepository;
        c1744LCw.A02 = c5318MmN;
        c1744LCw.A05 = c5081Mge;
        c1744LCw.A0H = fumVar;
        c1744LCw.A0F = function1;
        c1744LCw.A0D = function2;
        c1744LCw.A0A = function0;
        c1744LCw.A0G = fumVar2;
        c1744LCw.A09 = function3;
        c1744LCw.A0B = function4;
        c1744LCw.A0E = function5;
        c1744LCw.A06 = interfaceC6751NTv;
        c1744LCw.A0C = function6;
        C3916M4g c3916M4g = C3916M4g.A00;
        if (imagineEditCanvasParams.A0I) {
            z = C5340Mmk.A05(interfaceC6707NSb) ? false : true;
        }
        boolean z3 = imagineEditCanvasParams.A0Q;
        boolean zA1O = 18m.A1O(imagineEditCanvasParams.A03, ImagineSource.A0H);
        N2F n2f = N2F.A00;
        Integer num = 0Rv.A01;
        QJa qJa = QJa.A00;
        4NT r5 = 4NS.A0N();
        C5317MmK c5317MmK2 = new C5317MmK();
        c5317MmK2.A03 = null;
        c5317MmK2.A04 = null;
        c5317MmK2.A01 = n2f;
        c5317MmK2.A0I = z3;
        c5317MmK2.A06 = num;
        c5317MmK2.A08 = qJa;
        c5317MmK2.A07 = null;
        c5317MmK2.A05 = null;
        c5317MmK2.A09 = r5;
        c5317MmK2.A00 = 1.0f;
        c5317MmK2.A0K = z3;
        c5317MmK2.A0G = false;
        c5317MmK2.A0E = false;
        c5317MmK2.A0A = true;
        c5317MmK2.A0H = true;
        c5317MmK2.A0B = z;
        c5317MmK2.A0F = false;
        c5317MmK2.A0D = true;
        c5317MmK2.A02 = null;
        c5317MmK2.A0C = zA1O;
        c5317MmK2.A0J = false;
        c5317MmK2.A0L = false;
        3Bf r1 = Dhh.A0y(c5317MmK2);
        c1744LCw.A0N = r1;
        c1744LCw.A0Q = Dhg.A10((5Jf) null, r1);
        Integer num2 = 0Rv.A00;
        1tR r6 = 1wP.A02(num2, 1, 0);
        c1744LCw.A0L = r6;
        c1744LCw.A0O = new 1wQ((5Jf) null, r6);
        3Bf r4 = 3Bd.A00(M62.A00);
        c1744LCw.A0M = r4;
        c1744LCw.A0P = Dhg.A10((5Jf) null, r4);
        c1744LCw.A0S = C5340Mmk.A07(interfaceC6707NSb);
        c1744LCw.A0T = true;
        EditCanvasMediaParams editCanvasMediaParams = imagineEditCanvasParams.A02;
        if (!imagineEditCanvasRepository.A07) {
            ((MKY) 1DJ.A06(imagineEditCanvasRepository.A01, 131282)).A01 = null;
        }
        C5318MmN c5318MmN2 = c1744LCw.A02;
        C5318MmN.A01(c5318MmN2);
        C5318MmN.A04(c5318MmN2, "edit_modal_impression");
        Yoq yoq = c1744LCw.A0N;
        do {
            value = yoq.getValue();
            c5317MmK = (C5317MmK) value;
            EditCanvasMediaParams editCanvasMediaParams2 = c1744LCw.A04.A02;
            ImageAspectRatio imageAspectRatio = editCanvasMediaParams2.A00;
            if (imageAspectRatio != null) {
                f = imageAspectRatio.value;
            } else {
                Integer num3 = editCanvasMediaParams2.A04;
                f = 1.0f;
                if (num3 != null) {
                    float fIntValue = num3.intValue();
                    Integer num4 = editCanvasMediaParams2.A02;
                    if (num4 != null) {
                        float fIntValue2 = num4.intValue();
                        if (fIntValue != 0.0f && fIntValue2 != 0.0f) {
                            f = fIntValue / fIntValue2;
                        }
                    }
                }
            }
        } while (!yoq.AYl(value, C5317MmK.A01(null, null, c5317MmK, null, null, null, null, null, null, null, f, 4193791, false, false, false, false, false, false, false)));
        if (editCanvasMediaParams.A03 != 0Rv.A0j || !((C5106Mh6) c1744LCw.A03.A05.getValue()).A01.isEmpty()) {
            1G9.A03(num2, 1GE.A00, new C6445NHa(c1744LCw.A00, c1744LCw, editCanvasMediaParams.A07, null, 10), ViewModelKt.getViewModelScope(c1744LCw));
        }
        if (((C5106Mh6) c1744LCw.A03.A05.getValue()).A01.isEmpty()) {
            List list = editCanvasMediaParams.A0C;
            if (list.isEmpty()) {
                String str = editCanvasMediaParams.A07;
                String str2 = editCanvasMediaParams.A06;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = editCanvasMediaParams.A08;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = editCanvasMediaParams.A0A;
                String str5 = editCanvasMediaParams.A09;
                MCF mcf = MCF.IMAGE;
                ImagineEditCanvasParams imagineEditCanvasParams2 = c1744LCw.A04;
                EditCanvasMediaParams editCanvasMediaParams3 = imagineEditCanvasParams2.A02;
                Integer num5 = editCanvasMediaParams3.A04;
                Integer num6 = editCanvasMediaParams3.A02;
                02y r33 = (num5 == null || num6 == null) ? ImagineNetworkService.A0E : 02y.A00(num5, num6);
                MGL mgl = MGL.IMAGINE;
                ImagineSource imagineSource = imagineEditCanvasParams2.A03;
                if (imagineSource != ImagineSource.A09) {
                    z2 = imagineSource != ImagineSource.A0K;
                }
                C1744LCw.A02(new C5140Mhf(N4R.A00, null, new ImagineGeneratedMedia(mcf, mgl, null, editCanvasMediaParams3.A01, null, null, str, str2, str3, null, str4, str5, null, null, null, null, null, imagineEditCanvasParams2.A0A, null, 001.A0z(), r33, false, z2), null, null, false), c1744LCw, imagineEditCanvasParams2.A07);
            } else {
                Application application2 = c1744LCw.A00;
                String str6 = c1744LCw.A04.A02.A08;
                if (str6 == null) {
                    str6 = "";
                }
                1G9.A03(num2, 1GE.A00, new C6451NHy(application2, list, c1744LCw, str6, null, 4), ViewModelKt.getViewModelScope(c1744LCw));
            }
        }
        5zU viewModelScope = ViewModelKt.getViewModelScope(c1744LCw);
        NIE nieA04 = NIE.A04(c1744LCw, null, 69);
        1Eu r7 = 1Eu.A00;
        1G9.A03(num2, r7, NIE.A04(c1744LCw, null, 68), Dhj.A0p(c1744LCw, num2, r7, nieA04, viewModelScope));
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1744LCw;
    }
}
