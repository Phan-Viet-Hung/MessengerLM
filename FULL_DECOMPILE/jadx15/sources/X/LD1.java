package X;

import android.app.Application;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.lifecycle.AndroidViewModel;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LD1 extends AndroidViewModel implements TextWatcher {
    public Application A00;
    public InterfaceC6707NSb A01;
    public C5178MiL A02;
    public C5213Mjp A03;
    public C5310MmB A04;
    public ImagineGenerationImageRepository A05;
    public C4693Ma0 A06;
    public ImagineCreateParams A07;
    public Function0 A08;
    public Function1 A09;
    public Function1 A0A;
    public Function1 A0B;
    public Function1 A0C;
    public 5Jf A0D;
    public Yoq A0E;
    public Fuk A0F;
    public boolean A0G;
    public boolean A0H;
    public ImagineSuggestion A0I;

    public static final String A00(LD1 ld1, String str) {
        String str2;
        String strA12 = 4HW.A12(str);
        ImagineSuggestion imagineSuggestion = ld1.A0I;
        return csz.areEqual(strA12, (imagineSuggestion == null || (str2 = imagineSuggestion.A09) == null) ? null : 4HW.A12(str2)) ? "suggested" : "user_generated";
    }

    public final void A01(ImagineGeneratedMedia imagineGeneratedMedia, Integer num, String str) {
        Object value;
        C4833McP c4833McP;
        Integer num2;
        csz.A0q(str, 0);
        ImagineSuggestion imagineSuggestion = this.A0I;
        if (str.equals(imagineSuggestion != null ? imagineSuggestion.A09 : null)) {
            A02(imagineSuggestion, num);
            return;
        }
        if (this.A0D.Dta()) {
            this.A0D.AUe((CancellationException) null);
            this.A05.A09();
        }
        ImagineGenerationImageRepository imagineGenerationImageRepository = this.A05;
        imagineGenerationImageRepository.A04.A00.evictAll();
        imagineGenerationImageRepository.A0A();
        Yoq yoq = this.A0E;
        do {
            value = yoq.getValue();
            c4833McP = (C4833McP) value;
        } while (!yoq.AYl(value, new C4833McP(c4833McP.A01, str.length() > 0 ? 0SF.A0P(str.substring(1), Character.toUpperCase(str.charAt(0))) : str, c4833McP.A02, c4833McP.A04, c4833McP.A00, c4833McP.A06, c4833McP.A09, c4833McP.A08, c4833McP.A05, c4833McP.A0A)));
        int iIntValue = (num != null ? num.intValue() : this.A07.A00) - (imagineGeneratedMedia != null ? 1 : 0);
        boolean z = this.A07.A0W;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        boolean zA09 = C5340Mmk.A09(interfaceC6707NSb);
        boolean zA1Y = 18k.A1Y(AbstractC1600L6t.A0W(interfaceC6707NSb), 36318887700936772L);
        boolean zA1Y2 = 18k.A1Y(1B2.A09(), 36318887701592139L);
        boolean z2 = !this.A0G;
        C5127MhR c5127MhR = imagineGeneratedMedia != null ? new C5127MhR(null, imagineGeneratedMedia, 0Rv.A01, str) : null;
        InterfaceC6707NSb interfaceC6707NSb2 = this.A01;
        ImagineCreateParams imagineCreateParams = this.A07;
        boolean z3 = false;
        if (AbstractC5190Mia.A02(interfaceC6707NSb2, imagineCreateParams) && (num2 = imagineCreateParams.A0E) != 0Rv.A00) {
            if (num2 == 0Rv.A0C) {
                z3 = this.A0H;
            } else if (num2 == 0Rv.A01) {
                z3 = true;
            }
        }
        this.A0D = imagineGenerationImageRepository.A08(c5127MhR, null, str, null, iIntValue, false, z3, z, zA09, zA1Y, zA1Y2, z2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x008d  */
    public final void A02(ImagineSuggestion imagineSuggestion, Integer num) {
        Object value;
        String str;
        String strA0P;
        boolean z;
        List list;
        int i;
        ImageAspectRatio imageAspectRatio;
        boolean z2;
        boolean z3;
        String str2;
        boolean z4;
        boolean z5;
        boolean z6;
        Integer num2;
        String str3;
        csz.A0q(imagineSuggestion, 0);
        this.A0I = imagineSuggestion;
        if (this.A0D.Dta()) {
            this.A0D.AUe((CancellationException) null);
            this.A05.A09();
        }
        ImagineGenerationImageRepository imagineGenerationImageRepository = this.A05;
        imagineGenerationImageRepository.A04.A00.evictAll();
        imagineGenerationImageRepository.A0A();
        Yoq yoq = this.A0E;
        do {
            value = yoq.getValue();
            C4833McP c4833McP = (C4833McP) value;
            str = imagineSuggestion.A09;
            strA0P = str;
            if (str.length() > 0) {
                strA0P = 0SF.A0P(str.substring(1), Character.toUpperCase(str.charAt(0)));
            }
            z = !imagineSuggestion.A0D;
            list = c4833McP.A04;
            i = c4833McP.A00;
            imageAspectRatio = c4833McP.A01;
            z2 = c4833McP.A06;
            z3 = c4833McP.A09;
            str2 = c4833McP.A02;
            z4 = c4833McP.A05;
            z5 = c4833McP.A0A;
            csz.A0j(strA0P);
        } while (!yoq.AYl(value, new C4833McP(imageAspectRatio, strA0P, str2, list, i, z2, z3, z, z4, z5)));
        SuggestionsPromptMetadata suggestionsPromptMetadata = imagineSuggestion.A04;
        if (suggestionsPromptMetadata != null && (str3 = suggestionsPromptMetadata.A01) != null) {
            z6 = QJX.A19(str3);
        }
        boolean z7 = !z6;
        String str4 = imagineSuggestion.A05;
        int iIntValue = num != null ? num.intValue() : this.A07.A00;
        ImagineCreateParams imagineCreateParams = this.A07;
        boolean z8 = imagineCreateParams.A0W;
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        boolean zA09 = C5340Mmk.A09(interfaceC6707NSb);
        boolean zA1Y = 18k.A1Y(AbstractC1600L6t.A0W(interfaceC6707NSb), 36318887700936772L);
        boolean zA1Y2 = 18k.A1Y(1B2.A09(), 36318887701592139L);
        boolean z9 = !this.A0G;
        InterfaceC6707NSb interfaceC6707NSb2 = this.A01;
        ImagineCreateParams imagineCreateParams2 = this.A07;
        boolean zA02 = AbstractC5190Mia.A02(interfaceC6707NSb2, imagineCreateParams2);
        boolean z10 = false;
        if (zA02 && (num2 = imagineCreateParams2.A0E) != 0Rv.A00) {
            if (num2 == 0Rv.A0C) {
                z10 = this.A0H;
            } else if (num2 == 0Rv.A01 && !z7) {
                z10 = true;
            }
        }
        C5127MhR c5127MhRA00 = AbstractC5190Mia.A00(imagineCreateParams.A04, imagineSuggestion);
        if (!imagineSuggestion.A0E || imagineCreateParams.A0F != 0Rv.A01) {
            c5127MhRA00 = null;
        }
        this.A0D = imagineGenerationImageRepository.A08(c5127MhRA00, suggestionsPromptMetadata, str, str4, iIntValue, true, z10, z8, zA09, zA1Y, zA1Y2, z9);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        PromptParams promptParams = this.A07.A0A;
        String str = promptParams != null ? promptParams.A01 : null;
        String strA12 = 4HW.A12(String.valueOf(charSequence));
        boolean z = false;
        if ((str == null || !str.equals(strA12)) && (this.A0H || strA12.length() <= 1)) {
            z = true;
        }
        this.A0H = z;
    }
}
