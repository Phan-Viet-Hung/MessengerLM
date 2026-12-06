package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.$StoreFenceHelper;

/* JADX INFO: renamed from: X.LCh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C1736LCh extends AndroidViewModel {
    public Application A00;
    public InterfaceC6707NSb A01;
    public C5178MiL A02;
    public C5213Mjp A03;
    public C5310MmB A04;
    public ImagineGenerationImageRepository A05;
    public C4693Ma0 A06;
    public ImagineCreateParams A07;
    public SpotlightItem A08;
    public MetaAINuxRepository A09;
    public Function0 A0A;
    public Function0 A0B;
    public Function1 A0C;
    public Function1 A0D;
    public Function1 A0E;
    public Function1 A0F;
    public Function1 A0G;
    public Function1 A0H;
    public 5Jf A0I;
    public Yoq A0J;
    public Fuk A0K;

    public final void A00(SpotlightItem spotlightItem, Integer num) {
        Object value;
        C4442MPr c4442MPr;
        List listA1S;
        this.A08 = spotlightItem;
        if (this.A0I.Dta()) {
            this.A0I.AUe((CancellationException) null);
            C5310MmB c5310MmB = this.A04;
            C5310MmB.A00(c5310MmB).markerEnd(325715894, (short) 4);
            C5310MmB.A00(c5310MmB).markerEnd(325725822, (short) 4);
            c5310MmB.A00 = null;
        }
        ImagineGenerationImageRepository imagineGenerationImageRepository = this.A05;
        imagineGenerationImageRepository.A09();
        imagineGenerationImageRepository.A0A();
        Yoq yoq = this.A0J;
        do {
            value = yoq.getValue();
            C4442MPr c4442MPr2 = (C4442MPr) value;
            String str = spotlightItem.A01;
            if (str == null) {
                str = "";
            }
            String str2 = spotlightItem.A00;
            String str3 = str2 != null ? str2 : "";
            List list = c4442MPr2.A04;
            ImageAspectRatio imageAspectRatio = c4442MPr2.A00;
            String str4 = c4442MPr2.A01;
            boolean z = c4442MPr2.A05;
            boolean z2 = c4442MPr2.A06;
            18n.A1B(str, str3, list, imageAspectRatio);
            csz.A0h(str4);
            c4442MPr = new C4442MPr();
            c4442MPr.A03 = str;
            c4442MPr.A02 = str3;
            c4442MPr.A04 = list;
            c4442MPr.A00 = imageAspectRatio;
            c4442MPr.A01 = str4;
            c4442MPr.A05 = z;
            c4442MPr.A06 = z2;
            $StoreFenceHelper.DUMMY_VOLATILE = 0;
        } while (!yoq.AYl(value, c4442MPr));
        List list2 = spotlightItem.A02;
        ArrayList arrayListA0z = 001.A0z();
        for (Object obj : list2) {
            if (((ImagineSuggestion) obj).A0E) {
                arrayListA0z.add(obj);
            }
        }
        ArrayList arrayListA0z2 = 001.A0z();
        Iterator it = arrayListA0z.iterator();
        while (it.hasNext()) {
            C5127MhR c5127MhRA00 = AbstractC5190Mia.A00(this.A07.A04, (ImagineSuggestion) it.next());
            if (c5127MhRA00 != null) {
                arrayListA0z2.add(c5127MhRA00);
            }
        }
        if (num == null || (listA1S = QJb.A1S(arrayListA0z2, num.intValue())) == null) {
            listA1S = arrayListA0z2;
        }
        this.A0I = ImagineGenerationImageRepository.A04(imagineGenerationImageRepository, spotlightItem, this.A07.A0E, listA1S, C5340Mmk.A09(this.A01));
    }
}
