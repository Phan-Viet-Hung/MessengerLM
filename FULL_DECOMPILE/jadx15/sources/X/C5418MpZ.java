package X;

import android.text.Editable;
import android.text.TextWatcher;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: X.MpZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5418MpZ implements TextWatcher {
    public final List A00;

    @NeverInline
    public C5418MpZ(List list) {
        this.A00 = 001.A11(list);
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        csz.A0n(editable);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).afterTextChanged(editable);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        csz.A0n(charSequence);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).beforeTextChanged(charSequence, i, i2, i3);
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        csz.A0n(charSequence);
        Iterator it = this.A00.iterator();
        while (it.hasNext()) {
            ((TextWatcher) it.next()).onTextChanged(charSequence, i, i2, i3);
        }
    }
}
