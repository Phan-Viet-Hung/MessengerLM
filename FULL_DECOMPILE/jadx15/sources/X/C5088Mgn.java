package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.meta.foa.linklauncher.FoaLinkLauncher;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.Mgn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5088Mgn {
    public InterfaceC6689NRj A00;
    public final Context A01;
    public final Application A02;
    public final InterfaceC6707NSb A03;

    public C5088Mgn(Application application, Context context, InterfaceC6707NSb interfaceC6707NSb) {
        csz.A0o(interfaceC6707NSb);
        csz.A0f(context);
        this.A02 = application;
        this.A03 = interfaceC6707NSb;
        this.A01 = context;
    }

    public static final void A00(View view, C5088Mgn c5088Mgn, InterfaceC6689NRj interfaceC6689NRj, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        String string;
        EnumC4097MBr enumC4097MBr;
        csz.A0n(interfaceC6689NRj);
        if (!(interfaceC6689NRj instanceof C6202N6g) && !(interfaceC6689NRj instanceof C6201N6f)) {
            if (interfaceC6689NRj instanceof C6200N6e) {
                function0.invoke();
                return;
            }
            if (!(interfaceC6689NRj instanceof C6196N6a)) {
                if (interfaceC6689NRj instanceof C6198N6c) {
                    function2.invoke();
                    return;
                } else {
                    if (interfaceC6689NRj instanceof C6199N6d) {
                        function3.invoke();
                        return;
                    }
                    return;
                }
            }
            function1.invoke();
            InterfaceC6689NRj interfaceC6689NRj2 = c5088Mgn.A00;
            if (interfaceC6689NRj2 == null) {
                return;
            }
            if (view == null) {
                Context context = c5088Mgn.A01;
                view = null;
                if (context instanceof Activity) {
                    view = HqA.A04((Activity) context);
                }
            }
            if (interfaceC6689NRj2 instanceof C6202N6g) {
                string = c5088Mgn.A01.getString(2132029705);
                enumC4097MBr = EnumC4097MBr.PositiveFeedback;
            } else {
                if (interfaceC6689NRj2 instanceof C6201N6f) {
                    string = c5088Mgn.A01.getString(2132029620);
                    enumC4097MBr = EnumC4097MBr.NegativeFeedback;
                }
                interfaceC6689NRj = null;
            }
            if (view != null) {
                new MZE().A00(null, view, new NOQ(enumC4097MBr, string));
            }
            interfaceC6689NRj = null;
        }
        c5088Mgn.A00 = interfaceC6689NRj;
    }

    public final LDQ A01(ViewModelStoreOwner viewModelStoreOwner, C4667MYp c4667MYp, boolean z) {
        csz.A0o(c4667MYp);
        Application application = this.A02;
        InterfaceC6707NSb interfaceC6707NSb = this.A03;
        MJ9 mj9 = c4667MYp.A01;
        String str = c4667MYp.A07;
        MetaAILoggingParams metaAILoggingParams = c4667MYp.A02;
        Integer num = c4667MYp.A04;
        FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = c4667MYp.A00;
        C5511Mr4 c5511Mr4 = new C5511Mr4();
        c5511Mr4.A07 = z;
        c5511Mr4.A00 = application;
        c5511Mr4.A01 = interfaceC6707NSb;
        c5511Mr4.A04 = metaAILoggingParams;
        c5511Mr4.A03 = mj9;
        c5511Mr4.A06 = str;
        c5511Mr4.A05 = num;
        c5511Mr4.A02 = feedbackSuggestionPreviewState;
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return (LDQ) new ViewModelProvider(viewModelStoreOwner, c5511Mr4).get(LDQ.class);
    }

    public final void A02(String str) {
        FoaLinkLauncher.A00.A00(Dhg.A08(this.A02), this.A03, 0Rv.A0j, 0Rv.A00, str);
    }
}
