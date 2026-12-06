package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.LCj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1738LCj extends AndroidViewModel {
    public Application A00;
    public InterfaceC6707NSb A01;
    public C5178MiL A02;
    public C5213Mjp A03;
    public C5310MmB A04;
    public ImagineGenerationImageRepository A05;
    public ImagineCreateParams A06;
    public MMG A07;
    public Function0 A08;
    public Function1 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public 5Jf A0D;
    public Yoq A0E;
    public Fuk A0F;

    public static final void A00(C1738LCj c1738LCj) {
        if (c1738LCj.A0D.Dta()) {
            c1738LCj.A0D.AUe((CancellationException) null);
        }
        ImagineGenerationImageRepository imagineGenerationImageRepository = c1738LCj.A05;
        ImagineCreateParams imagineCreateParams = c1738LCj.A06;
        boolean z = !imagineCreateParams.A0Y;
        InterfaceC6707NSb interfaceC6707NSb = c1738LCj.A01;
        c1738LCj.A0D = imagineGenerationImageRepository.A07(null, AbstractC5190Mia.A02(interfaceC6707NSb, imagineCreateParams), 18k.A1Y(18k.A0Z(interfaceC6707NSb), 36318887700609087L), 18k.A1Y(AbstractC1600L6t.A0W(interfaceC6707NSb), 36318887700674624L), z, 18k.A1Y(18k.A0Z(interfaceC6707NSb), 36318887701657676L));
    }
}
