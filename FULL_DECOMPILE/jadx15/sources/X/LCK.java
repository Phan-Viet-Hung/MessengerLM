package X;

import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class LCK extends SeekBar {
    public int A00;
    public MQQ A01;
    public Function1 A02;
    public Function1 A03;

    private final boolean A00(int i) {
        MQQ mqq = this.A01;
        if (mqq == null) {
            return false;
        }
        setProgress(mqq.A00(i));
        if (this.A00 == i) {
            return false;
        }
        this.A00 = i;
        A01();
        Function1 function1 = this.A02;
        if (function1 == null) {
            return true;
        }
        Fv3.A1Z(function1, i);
        return true;
    }

    public final void A01() {
        Function1 function1 = this.A03;
        CharSequence charSequence = function1 != null ? (CharSequence) AbstractC1601L6u.A10(function1, this.A00) : null;
        setContentDescription(charSequence);
        if (Build.VERSION.SDK_INT >= 30) {
            setStateDescription(charSequence);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        csz.A0q(accessibilityNodeInfo, 0);
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        MQQ mqq = this.A01;
        if (mqq != null) {
            Function1 function1 = this.A03;
            CharSequence charSequence = function1 != null ? (CharSequence) AbstractC1601L6u.A10(function1, this.A00) : null;
            accessibilityNodeInfo.setContentDescription(charSequence);
            if (Build.VERSION.SDK_INT >= 30) {
                accessibilityNodeInfo.setStateDescription(charSequence);
            }
            int i = mqq.A01;
            accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(0, i, Math.max(i, mqq.A00), this.A00));
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0035  */
    @Override // android.widget.AbsSeekBar, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        long j;
        long j2;
        csz.A0q(keyEvent, 1);
        MQQ mqq = this.A01;
        if (!isEnabled() || mqq == null) {
            return super.onKeyDown(i, keyEvent);
        }
        boolean z = false;
        if (i != 21) {
            if (i != 22) {
                if (i != 69) {
                    if (i != 70 && i != 81) {
                        return super.onKeyDown(i, keyEvent);
                    }
                    z = true;
                }
            } else if (getLayoutDirection() != 1) {
                z = true;
            }
        } else if (getLayoutDirection() == 1) {
            z = true;
        }
        long j3 = this.A00;
        if (z) {
            j = mqq.A02;
            j2 = (j3 / j) + 1;
        } else {
            long j4 = j3 - 1;
            if (j4 < 0) {
                j4 = 0;
            }
            j = mqq.A02;
            j2 = j4 / j;
        }
        A00(mqq.A01(j2 * j));
        return true;
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, Bundle bundle) {
        long j;
        long j2;
        MQQ mqq = this.A01;
        if (mqq == null) {
            return super.performAccessibilityAction(i, bundle);
        }
        if (i == 4096 || i == 8192) {
            if (!isEnabled()) {
                return false;
            }
            long j3 = this.A00;
            if (i == 4096) {
                j = mqq.A02;
                j2 = (j3 / j) + 1;
            } else {
                long j4 = j3 - 1;
                if (j4 < 0) {
                    j4 = 0;
                }
                j = mqq.A02;
                j2 = j4 / j;
            }
            return A00(mqq.A01(j2 * j));
        }
        if (i != AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS.getId()) {
            return super.performAccessibilityAction(i, bundle);
        }
        if (!isEnabled() || bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
            return false;
        }
        float f = bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE");
        if (Math.abs(f) > Float.MAX_VALUE) {
            return false;
        }
        int iA01 = mqq.A01(20T.A02(f));
        if (iA01 != mqq.A00) {
            int i2 = mqq.A02;
            iA01 = mqq.A01(20T.A02(((double) iA01) / ((double) i2)) * ((long) i2));
        }
        return A00(iA01);
    }
}
