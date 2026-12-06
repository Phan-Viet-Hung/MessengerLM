package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LDt extends ViewModelProvider.AndroidViewModelFactory {
    public final /* synthetic */ Application A00;
    public final /* synthetic */ M8K A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LDt(Application application, M8K m8k) {
        super(application);
        this.A00 = application;
        this.A01 = m8k;
        csz.A0p(application);
    }

    public ViewModel create(Class cls) {
        csz.A0n(cls);
        M8K m8k = this.A01;
        if (AbstractC1602L6v.A0v(m8k).A03 instanceof ImagineVideoParams.StartingAsset.UserImage) {
            if (cls.isAssignableFrom(M6w.class)) {
                Application application = this.A00;
                csz.A0p(application);
                ImagineVideoParams imagineVideoParamsA0v = AbstractC1602L6v.A0v(m8k);
                InterfaceC6707NSb interfaceC6707NSbA0o = AbstractC1601L6u.A0o(m8k);
                Function1 function1 = C3965M6j.A01(m8k).A00;
                NIY niyA13 = AbstractC1600L6t.A13(m8k, 96);
                NKX nkx = new NKX(m8k, 1);
                InterfaceC6751NTv interfaceC6751NTv = (InterfaceC6751NTv) C3965M6j.A01(m8k).A03.getValue();
                C6087N1l c6087N1lA03 = AbstractC5255Mkh.A03(interfaceC6707NSbA0o);
                csz.A0o(imagineVideoParamsA0v);
                csz.A0g(function1);
                csz.A0j(interfaceC6751NTv);
                M6w m6w = new M6w(application, interfaceC6707NSbA0o, c6087N1lA03, imagineVideoParamsA0v, interfaceC6751NTv, function1, niyA13, nkx);
                m6w.A00 = application;
                m6w.A04 = imagineVideoParamsA0v;
                m6w.A02 = interfaceC6707NSbA0o;
                m6w.A07 = function1;
                m6w.A06 = niyA13;
                m6w.A08 = nkx;
                m6w.A03 = c6087N1lA03;
                m6w.A05 = new C5109Mh9(application, imagineVideoParamsA0v.A01);
                $StoreFenceHelper.DUMMY_VOLATILE = 0;
                return m6w;
            }
        } else if (cls.isAssignableFrom(ImagineVideoViewModel.class)) {
            Application application2 = this.A00;
            csz.A0p(application2);
            ImagineVideoParams imagineVideoParamsA0v2 = AbstractC1602L6v.A0v(m8k);
            InterfaceC6707NSb interfaceC6707NSbA0o2 = AbstractC1601L6u.A0o(m8k);
            Function1 function2 = C3965M6j.A01(m8k).A00;
            NIY niyA14 = AbstractC1600L6t.A13(m8k, 97);
            NKX nkx2 = new NKX(m8k, 2);
            return new ImagineVideoViewModel(application2, interfaceC6707NSbA0o2, AbstractC5255Mkh.A03(interfaceC6707NSbA0o2), imagineVideoParamsA0v2, (InterfaceC6751NTv) C3965M6j.A01(m8k).A03.getValue(), function2, niyA14, nkx2);
        }
        throw 18n.A0L(cls, "Unknown ViewModel class: ");
    }
}
