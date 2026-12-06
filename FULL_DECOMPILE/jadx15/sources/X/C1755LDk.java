package X;

import android.app.Application;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.PromptParams;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LDk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1755LDk extends ViewModelProvider.AndroidViewModelFactory {
    public Application A00;
    public InterfaceC6707NSb A01;
    public C5178MiL A02;
    public C5213Mjp A03;
    public C5310MmB A04;
    public C4717MaU A05;
    public ImagineCreateParams A06;
    public Function0 A07;
    public fum A08;

    public ViewModel create(Class cls) {
        Application application = this.A00;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        C4717MaU c4717MaU = this.A05;
        ImagineCreateParams imagineCreateParams = this.A06;
        C5178MiL c5178MiL = this.A02;
        C5213Mjp c5213Mjp = this.A03;
        C5310MmB c5310MmB = this.A04;
        fum fumVar = this.A08;
        Function0 function0 = this.A07;
        csz.A0n(application);
        Fv8.A1R(interfaceC6707NSb, c4717MaU, imagineCreateParams, c5178MiL, c5213Mjp);
        ANS.A1H(c5310MmB, fumVar, function0);
        LD0 ld0 = new LD0(application);
        ld0.A00 = application;
        ld0.A01 = interfaceC6707NSb;
        ld0.A05 = c4717MaU;
        ld0.A06 = imagineCreateParams;
        ld0.A02 = c5178MiL;
        ld0.A03 = c5213Mjp;
        ld0.A04 = c5310MmB;
        ld0.A0A = fumVar;
        ld0.A09 = function0;
        ld0.A07 = application.getString(2132029430);
        String[] stringArray = application.getResources().getStringArray(2130903091);
        csz.A0a(stringArray);
        int length = stringArray.length;
        ArrayList arrayListA10 = 001.A10(length);
        for (int i = 0; i < length; i++) {
            AbstractC1604L6x.A1Y(arrayListA10, stringArray, i);
        }
        ld0.A08 = arrayListA10;
        C6125N2z c6125N2z = C6125N2z.A00;
        String strA01 = AbstractC5190Mia.A01(ld0.A00, ld0.A06);
        PromptParams promptParams = ld0.A06.A0A;
        3Bf r0 = Dhh.A0y(C4793Mbk.A00(c6125N2z, strA01, null, promptParams != null ? promptParams.A02 : false));
        ld0.A0B = r0;
        ld0.A0C = Dhg.A10((5Jf) null, r0);
        NIE.A07(ld0, ViewModelKt.getViewModelScope(ld0), 57);
        $StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ld0;
    }
}
