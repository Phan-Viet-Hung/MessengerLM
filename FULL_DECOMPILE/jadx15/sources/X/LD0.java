package X;

import android.app.Application;
import android.text.Editable;
import android.text.TextWatcher;
import androidx.lifecycle.AndroidViewModel;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LD0 extends AndroidViewModel implements TextWatcher {
    public Application A00;
    public InterfaceC6707NSb A01;
    public C5178MiL A02;
    public C5213Mjp A03;
    public C5310MmB A04;
    public C4717MaU A05;
    public ImagineCreateParams A06;
    public String A07;
    public List A08;
    public Function0 A09;
    public fum A0A;
    public Yoq A0B;
    public Fuk A0C;

    public static final boolean A00(LD0 ld0, CharSequence charSequence) {
        List list = ld0.A08;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((19A) it.next()).A0A(charSequence)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    public void onCleared() {
        this.A05.A00();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001b  */
    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        String string;
        boolean z;
        Object value;
        C4793Mbk c4793Mbk;
        Object value2;
        C4793Mbk c4793Mbk2;
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        String strA12 = 4HW.A12(string);
        ImagineCreateParams imagineCreateParams = this.A06;
        if (!imagineCreateParams.A0Y) {
            z = A00(this, strA12);
        }
        InterfaceC6707NSb interfaceC6707NSb = this.A01;
        if (AbstractC5190Mia.A02(interfaceC6707NSb, imagineCreateParams) && z) {
            this.A05.A00();
            Yoq yoq = this.A0B;
            do {
                value2 = yoq.getValue();
                c4793Mbk2 = (C4793Mbk) value2;
            } while (!AbstractC1600L6t.A1a(value2, C4793Mbk.A00(N30.A00, c4793Mbk2.A02, null, c4793Mbk2.A03), yoq));
            return;
        }
        if (strA12.length() >= 7 && 18k.A1Y(AbstractC1600L6t.A0W(interfaceC6707NSb), 36318887700805698L) && !18m.A1b(this.A09)) {
            this.A05.A01(strA12, 18m.A0k(AbstractC1600L6t.A0W(interfaceC6707NSb), 36881837654476062L));
            return;
        }
        Yoq yoq2 = this.A0B;
        do {
            value = yoq2.getValue();
            c4793Mbk = (C4793Mbk) value;
        } while (!AbstractC1600L6t.A1a(value, C4793Mbk.A00(C6125N2z.A00, c4793Mbk.A02, null, c4793Mbk.A03), yoq2));
    }
}
