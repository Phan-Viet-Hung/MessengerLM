package X;

import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCQ extends AppCompatCheckBox implements CompoundButton.OnCheckedChangeListener {
    public 5nA A00;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        csz.A0n(compoundButton);
        5nA r1 = this.A00;
        if (r1 != null) {
            MXS mxs = new MXS();
            mxs.A00 = compoundButton;
            mxs.A01 = z;
            r1.A00(mxs);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void toggle() {
        if (this.A00 == null || !isEnabled()) {
            return;
        }
        super/*android.widget.CompoundButton*/.toggle();
    }
}
