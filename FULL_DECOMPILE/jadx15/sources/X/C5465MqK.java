package X;

import android.widget.SeekBar;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: X.MqK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/ai.antigem/files/usr/tmp/apkwork/all_dex/classes15.dex */
public final class C5465MqK implements SeekBar.OnSeekBarChangeListener {
    public final /* synthetic */ LCK A00;
    public final /* synthetic */ MQQ A01;

    public C5465MqK(LCK lck, MQQ mqq) {
        this.A00 = lck;
        this.A01 = mqq;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
        if (z) {
            LCK lck = this.A00;
            MQQ mqq = this.A01;
            int i2 = mqq.A00;
            int iA01 = mqq.A01;
            if (i2 > iA01 && i > 0) {
                if (i >= 1000000) {
                    iA01 = i2;
                } else {
                    double d = ((double) i) / 1000000.0d;
                    double d2 = iA01;
                    double d3 = i2;
                    double dPow = iA01 > 0 ? d2 * Math.pow(d3 / d2, d) : d2 + ((d3 - d2) * d);
                    int i3 = mqq.A02;
                    iA01 = mqq.A01(20T.A02(dPow / ((double) i3)) * ((long) i3));
                }
            }
            if (lck.A00 != iA01) {
                lck.A00 = iA01;
                lck.A01();
                Function1 function1 = lck.A02;
                if (function1 != null) {
                    Fv3.A1Z(function1, iA01);
                }
            }
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}
