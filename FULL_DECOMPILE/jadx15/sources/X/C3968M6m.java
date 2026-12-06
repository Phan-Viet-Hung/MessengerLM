package X;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.M6m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C3968M6m extends M8N {
    public static final String __redex_internal_original_name = "EditCanvasLauncherFragment";
    public C5236MkG A00;
    public ImagineGeneratedMedia A01;
    public String A02;
    public Function0 A04;
    public Function1 A05;
    public Function1 A06;
    public boolean A07;
    public NTR A08;
    public final String A0A = __redex_internal_original_name;
    public final 0V3 A0F = C6556NMe.A01(this, 159);
    public final 0V3 A0H = C6556NMe.A01(this, 162);
    public final 0V3 A0B = C6556NMe.A01(this, 152);
    public final 0V3 A0C = MU0.A00(C6564NMm.A05(22));
    public final 0V3 A0E = C6556NMe.A01(this, 156);
    public final C5081Mge A09 = new C5081Mge(LifecycleOwnerKt.getLifecycleScope(this));
    public java.util.Map A03 = 4NS.A0N();
    public final 0V3 A0D = C6556NMe.A01(this, 154);
    public final 0V3 A0I = C6556NMe.A01(this, 157);
    public final 0V3 A0G = C6556NMe.A01(this, 160);

    public static final C3968M6m A01(Fragment fragment) {
        C3968M6m c3968M6m;
        csz.A0n(fragment);
        Fragment fragment2 = fragment.mParentFragment;
        if (!(fragment2 instanceof C3968M6m) || (c3968M6m = (C3968M6m) fragment2) == null) {
            throw 001.A0Q("Parent fragment must be EditLauncherFragment");
        }
        return c3968M6m;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0S4 */
    public static final void A02(C3968M6m c3968M6m, String str) throws 0S4 {
        String strA1C;
        ImagineGeneratedMedia imagineGeneratedMedia = c3968M6m.A01;
        if (imagineGeneratedMedia != null) {
            try {
                ImagineEditCanvasRepository imagineEditCanvasRepository = (ImagineEditCanvasRepository) c3968M6m.A0G.getValue();
                String str2 = imagineGeneratedMedia.A08;
                Bitmap bitmapA00 = imagineEditCanvasRepository.A02.A00(str2);
                strA1C = bitmapA00 != null ? AbstractC5322MmR.A06(imagineEditCanvasRepository.A00, bitmapA00, str2) : null;
            } catch (Throwable th) {
                strA1C = 4HW.A1C(th);
            }
            if (strA1C instanceof 04K) {
                strA1C = null;
            }
            String str3 = strA1C;
            String str4 = AbstractC1600L6t.A0j(c3968M6m.A0E).A06;
            boolean z = c3968M6m.A07;
            String str5 = imagineGeneratedMedia.A08;
            if (str3 == null) {
                str3 = imagineGeneratedMedia.A0G;
            }
            String str6 = imagineGeneratedMedia.A0G;
            02y r0 = imagineGeneratedMedia.A0K;
            int iA0E = AbstractC1602L6v.A0E(r0);
            int iA0D = AbstractC1602L6v.A0D(r0);
            MCF mcf = imagineGeneratedMedia.A00;
            String str7 = imagineGeneratedMedia.A09;
            String str8 = imagineGeneratedMedia.A0C;
            String str9 = imagineGeneratedMedia.A0D;
            String str10 = imagineGeneratedMedia.A0H;
            MGL mgl = MGL.IMAGINE;
            csz.A0i(str4);
            MQC mqc = new MQC();
            mqc.A05 = str5;
            mqc.A07 = str3;
            mqc.A06 = str6;
            mqc.A01 = iA0E;
            mqc.A00 = iA0D;
            mqc.A04 = str4;
            mqc.A02 = mcf;
            mqc.A08 = str7;
            mqc.A09 = str8;
            mqc.A0A = str9;
            mqc.A0B = str10;
            mqc.A0C = z;
            mqc.A03 = mgl;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            Function1 function1 = c3968M6m.A06;
            if (function1 == null) {
                csz.A0x("onResult");
                throw 0S4.createAndThrow();
            }
            java.util.Map map = c3968M6m.A03;
            String str11 = c3968M6m.A02;
            QJa qJa = QJa.A00;
            csz.A0o(map);
            MPP mpp = new MPP();
            mpp.A00 = mqc;
            mpp.A04 = map;
            mpp.A01 = str11;
            mpp.A02 = str;
            mpp.A03 = qJa;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC1601L6u.A1X(function1, mpp);
        }
    }

    public static final void A03(C3968M6m c3968M6m, Function1 function1) {
        View view = ((Fragment) c3968M6m).mView;
        if (view != null) {
            new MZE().A00(null, view, function1);
        }
    }

    @Override // X.AbstractC1735LCe
    public void onDestroy() {
        C6024MzY c6024MzYA0J;
        int iA02 = 05s.A02(1627455145);
        C6024MzY c6024MzYA0J2 = A0J();
        if (c6024MzYA0J2 != null) {
            c6024MzYA0J2.FVu((C6232N7k) this.A0C.getValue());
        }
        C5236MkG c5236MkG = this.A00;
        if (c5236MkG != null) {
            c5236MkG.A03(getContext());
            this.A00 = null;
        }
        NTR ntr = this.A08;
        if (ntr != null && (c6024MzYA0J = A0J()) != null) {
            c6024MzYA0J.FVu(ntr);
        }
        this.A08 = null;
        try {
            1HX.A04(LifecycleOwnerKt.getLifecycleScope(this).getCoroutineContext());
        } catch (Exception unused) {
        }
        Function0 function0 = this.A04;
        if (function0 != null) {
            function0.invoke();
        }
        super.onDestroy();
        05s.A08(-332191014, iA02);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // X.AbstractC3907M3x
    public void onViewCreated(View view, Bundle bundle) throws 0Up {
        csz.A0n(view);
        super.onViewCreated(view, bundle);
        C6024MzY c6024MzYA0J = A0J();
        if (c6024MzYA0J != null) {
            c6024MzYA0J.AAK((C6232N7k) this.A0C.getValue());
        }
        this.A0F.getValue();
        AbstractC5296Mlq.A04(this, M8J.class);
        NIE.A07(this, LifecycleOwnerKt.getLifecycleScope(this), 63);
        if (this.A00 == null) {
            C5236MkG c5236MkGA00 = C5236MkG.A00(this, 23);
            this.A00 = c5236MkGA00;
            c5236MkGA00.A02(getContext());
        }
        C5318MmN c5318MmN = (C5318MmN) this.A0D.getValue();
        InterfaceC6738NTg interfaceC6738NTg = c5318MmN.A04;
        ImagineEditCanvasParams imagineEditCanvasParams = c5318MmN.A03;
        interfaceC6738NTg.EDA(EnumC4237MHm.EDIT, AbstractC5295Mlp.A00(imagineEditCanvasParams.A03), imagineEditCanvasParams.A0E);
        C6024MzY c6024MzYA0J2 = A0J();
        if (c6024MzYA0J2 != null) {
            L9A l9a = new L9A(view, 3);
            this.A08 = l9a;
            c6024MzYA0J2.AAK(l9a);
        }
    }
}
