package X;

import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.facebook.widget.SwitchCompat;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class M2X extends SwitchCompat implements CompoundButton.OnCheckedChangeListener {
    public 5nA A00;
    public boolean A01;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        csz.A0n(compoundButton);
        5nA r1 = this.A00;
        if (r1 != null) {
            MXN mxn = new MXN();
            mxn.A00 = compoundButton;
            mxn.A01 = z;
            r1.A00(mxn);
        }
    }

    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        csz.A0n(accessibilityNodeInfo);
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Fv2.A00(8));
    }
}
