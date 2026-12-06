package X;

import android.R;
import android.widget.CompoundButton;
import androidx.appcompat.widget.SwitchCompat;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCT extends SwitchCompat implements CompoundButton.OnCheckedChangeListener {
    public static final int[][] A01 = {new int[]{R.attr.state_checked}, new int[0]};
    public fum A00;

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) throws 0Up {
        csz.A0n(compoundButton);
        fum fumVar = this.A00;
        if (fumVar != null) {
            fumVar.invoke(compoundButton, Boolean.valueOf(z));
            if (compoundButton.isEnabled() && 18k.A1Y(AbstractC1603L6w.A0S(), 72340658152938125L)) {
                AbstractC5180MiP.A02(compoundButton, z ? MDZ.TOGGLE_ON : MDZ.TOGGLE_OFF);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X.0Up */
    /* JADX WARN: Multi-variable type inference failed */
    public void setChecked(boolean z) throws 0Up {
        boolean zIsChecked = isChecked();
        super.setChecked(z);
        if (zIsChecked == z || !isEnabled() || isClickable() || !18k.A1Y(AbstractC1603L6w.A0S(), 72340658152938125L)) {
            return;
        }
        AbstractC5180MiP.A02(this, z ? MDZ.TOGGLE_ON : MDZ.TOGGLE_OFF);
    }
}
