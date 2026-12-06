package X;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.List;

/* JADX INFO: renamed from: X.Mpa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5419Mpa implements TextWatcher {
    public List A00;
    public int A01;
    public final /* synthetic */ C1723LBq A02;

    public C5419Mpa(C1723LBq c1723LBq) {
        this.A02 = c1723LBq;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        csz.A0n(editable);
        List list = this.A00;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                ((TextWatcher) list.get(i)).afterTextChanged(editable);
            }
        }
        C1723LBq c1723LBq = this.A02;
        5nA r2 = c1723LBq.A02;
        if (r2 != null) {
            String string = editable.toString();
            Uic uic = new Uic();
            uic.A00 = c1723LBq;
            uic.A01 = string;
            r2.A00(uic);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        csz.A0n(charSequence);
        List list = this.A00;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((TextWatcher) list.get(i4)).beforeTextChanged(charSequence, i, i2, i3);
            }
        }
        C1723LBq c1723LBq = this.A02;
        if (c1723LBq.A04 == 0Rv.A0C) {
            this.A01 = c1723LBq.getLineCount();
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        Integer num;
        csz.A0q(charSequence, 0);
        List list = this.A00;
        if (list != null) {
            int size = list.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((TextWatcher) list.get(i4)).onTextChanged(charSequence, i, i2, i3);
            }
        }
        C1723LBq c1723LBq = this.A02;
        if ((c1723LBq.A04 == 0Rv.A0C && this.A01 != c1723LBq.getLineCount()) || (num = c1723LBq.A04) == 0Rv.A0N) {
            1PS r3 = c1723LBq.A00;
            String string = charSequence.toString();
            if (r3.A01 != null) {
                r3.A0S(Fv6.A0I(string, 0), C3764LyN.class, "updateState:EditText.updateInput");
                return;
            }
            return;
        }
        if (num != 0Rv.A00) {
            1PS r2 = c1723LBq.A00;
            String string2 = charSequence.toString();
            if (r2.A01 != null) {
                r2.A0Q(AbstractC1602L6v.A0Y(string2), C3764LyN.class);
            }
        }
    }
}
